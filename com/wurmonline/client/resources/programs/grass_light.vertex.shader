
varying   vec2  _texcoord;
varying   vec4  _worldpos;
varying   vec4  _shadowmapcoord;
varying   vec4  _fog;
varying   vec4  _color;
varying   vec4  _colorsec;

uniform mat4 modelMatrix;
uniform mat4 shadowview;
uniform mat4 shadowproj;

uniform int numlights;

uniform   vec4  wind;
uniform   vec4  time;

void main()
{
	//Copy over texture coordinates
	_texcoord = gl_MultiTexCoord0.xy;

	//Transform normal into view space
	vec3 normal = normalize( gl_NormalMatrix * gl_Normal.xyz );

	vec4 finalLight = vec4(0.0);

	vec4 viewPos = gl_ModelViewMatrix * gl_Vertex;

	vec3 lightdir = gl_LightSource[0].position.xyz - ( gl_LightSource[0].position.w != 0.0 ? viewPos.xyz : vec3( 0.0 ) );

	float d = length( lightdir );
	float attenuation = gl_LightSource[0].constantAttenuation + gl_LightSource[0].linearAttenuation * d + gl_LightSource[0].quadraticAttenuation * d * d;

	vec3 lightvec = lightdir / d;

	attenuation = min( gl_LightSource[0].position.w != 0.0 ? 1.0 / attenuation : 1.0, 1.0 );

	//Dot product with light vector
	float ndotl = dot( normal, lightvec );
	vec4 diffuse = max( ndotl, 0.0 ) * ( gl_FrontMaterial.diffuse * gl_LightSource[0].diffuse );

	_color = vec4( diffuse.xyz, 1.0 ) * attenuation;

	vec4 ambient = gl_FrontLightProduct[0].ambient;
	finalLight = ambient * attenuation;

	for (int i=1; i<numlights; i++)
   	{	
   		lightdir = gl_LightSource[i].position.xyz - ( gl_LightSource[i].position.w != 0.0 ? viewPos.xyz : vec3( 0.0 ) );

   		d = length( lightdir );
   		attenuation = gl_LightSource[i].constantAttenuation + gl_LightSource[i].linearAttenuation * d + gl_LightSource[i].quadraticAttenuation * d * d;

   		lightvec = lightdir / d;

		attenuation = min( gl_LightSource[i].position.w != 0.0 ? 1.0 / attenuation : 1.0, 1.0 );

		ambient = gl_FrontLightProduct[i].ambient;

		//Dot product with light vector
		float ndotl = dot( normal, lightvec );
		diffuse = max( ndotl, 0.0 ) * ( gl_FrontMaterial.diffuse * gl_LightSource[i].diffuse );

		finalLight += ( ambient + diffuse ) * attenuation;
	}

	//Add material emission and light model ambient (gl_FrontMaterial.emission + gl_FrontMaterial.ambient * gl_LightModel.ambient)
	finalLight += gl_FrontLightModelProduct.sceneColor;

	//Exp fog
	float fogFactor = clamp( exp2( -gl_Fog.density * abs(viewPos.z) * 1.442695 ), 0.0, 1.0 );

	_fog = vec4(gl_Fog.color.xyz, fogFactor);

	_colorsec = vec4( finalLight.xyz, 1.0 );

	vec4 srcpos = gl_Vertex;
	vec4 modpos = gl_Vertex;

	float timeMod = time.x*(6.28318530718*0.5);
	float sinTime = sin(timeMod+(modpos.x+modpos.z));
	float cosTime = cos(timeMod+(modpos.x-modpos.z));
	float cosAddTime = cos(timeMod + 0.75 + modpos.x);
	float factor = (sinTime*sinTime * cosTime*cosAddTime) * wind.w;

	srcpos.x += wind.x * gl_MultiTexCoord1.x * factor;
	srcpos.z += wind.z * gl_MultiTexCoord1.y * factor;

	_worldpos = modelMatrix * srcpos;
	_shadowmapcoord = shadowproj * (shadowview * _worldpos);

	gl_Position = gl_ModelViewProjectionMatrix * srcpos;
}
