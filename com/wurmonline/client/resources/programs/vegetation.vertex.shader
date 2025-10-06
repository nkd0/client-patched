
varying   vec2  _texcoord;
varying   vec4  _worldpos;
varying   vec4  _shadowmapcoord;
varying   vec4  _fog;
varying   vec4  _color;

uniform mat4 modelMatrix;
uniform mat4 shadowview;
uniform mat4 shadowproj;

uniform int numlights;

void main()
{
	//Copy over texture coordinates
	_texcoord = gl_MultiTexCoord0.xy;

	//Transform normal into view space
	vec3 normal = normalize( gl_NormalMatrix * gl_Normal.xyz );

	//Reference normal
	vec3 refnormal = normalize( gl_NormalMatrix * vec3( 0.0, 1.0, 0.0 ) );

	vec4 finalLight = vec4(0.0);

	vec4 viewPos = gl_ModelViewMatrix * gl_Vertex;
	vec3 eyeDir = normalize( -viewPos.xyz );

	for (int i=0; i<numlights; i++)
   	{	
   		vec3 lightdir = gl_LightSource[i].position.xyz - ( gl_LightSource[i].position.w != 0.0 ? viewPos.xyz : vec3( 0.0 ) );

   		float d = length( lightdir );
   		float attenuation = gl_LightSource[i].constantAttenuation + gl_LightSource[i].linearAttenuation * d + gl_LightSource[i].quadraticAttenuation * d * d;

   		vec3 lightvec = lightdir / d;

		attenuation = min( gl_LightSource[i].position.w != 0.0 ? 1.0 / attenuation : 1.0, 1.0 );

		vec4 ambient = gl_FrontLightProduct[i].ambient;

		//Dot product with light vector

		//Vegetation special - detect stem with dot(normal,up) < 0.05
		//Apply reference normal lighting to leaves (simulate lighting of upwards normal)
		float refdiffuse = abs( dot( gl_Normal.xyz, vec3( 0.0, 1.0, 0.0 ) ) ) - 0.05 < 0.0 ? 0.0 : dot( refnormal, lightvec );
		float ndotl = max( dot( normal, lightvec ), refdiffuse );
		vec4 diffuse = max( ndotl, 0.0 ) * gl_FrontLightProduct[i].diffuse;

		finalLight += ( ambient + diffuse ) * attenuation;
	}

	//Add material emission and light model ambient (gl_FrontMaterial.emission + gl_FrontMaterial.ambient * gl_LightModel.ambient)
	finalLight += gl_FrontLightModelProduct.sceneColor;

	//Exp fog
	float fogFactor = clamp( exp2( -gl_Fog.density * abs(viewPos.z) * 1.442695 ), 0.0, 1.0 );

	_fog = vec4(gl_Fog.color.xyz, fogFactor);

	_color = vec4(clamp(finalLight.xyz * gl_Color.xyz, 0.0, 1.0), 1.0);

	_worldpos = modelMatrix * gl_Vertex;
	_shadowmapcoord = shadowproj * (shadowview * gl_Vertex);

#ifdef __GLSL_CG_DATA_TYPES
	gl_ClipVertex = viewPos;
#endif
	gl_Position = gl_ModelViewProjectionMatrix * gl_Vertex;
}
