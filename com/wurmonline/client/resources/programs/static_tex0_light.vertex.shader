
varying   vec2  _texcoord;
varying   vec4  _worldpos;
varying   vec4  _shadowmapcoord;
varying   vec4  _fog;
varying   vec3  _normal;
varying   vec4  _color;
varying   vec3  _eyedir;

uniform mat4 modelMatrix;
uniform mat4 shadowview;
uniform mat4 shadowproj;

uniform int numlights;

varying   vec4  _lightvec[MAX_LIGHTS];

void main()
{
	//Copy over texture coordinates
	_texcoord = gl_MultiTexCoord0.xy;

	//Transform normal into view space
	_normal = normalize( gl_NormalMatrix * gl_Normal.xyz );

	vec4 viewPos = gl_ModelViewMatrix * gl_Vertex;
	_eyedir = normalize( -viewPos.xyz );

	for (int i=0; i<numlights; i++)
   	{	
   		vec3 lightdir = gl_LightSource[i].position.xyz - ( gl_LightSource[i].position.w != 0.0 ? viewPos.xyz : vec3( 0.0 ) );

   		float d = length( lightdir );
   		float attenuation = gl_LightSource[i].constantAttenuation + gl_LightSource[i].linearAttenuation * d + gl_LightSource[i].quadraticAttenuation * d * d;

		_lightvec[i].xyz = lightdir / d;
		_lightvec[i].w = min( gl_LightSource[i].position.w != 0.0 ? 1.0 / attenuation : 1.0, 1.0 );
	}

	//Exp fog
	float fogFactor = clamp( exp2( -gl_Fog.density * abs(viewPos.z) * 1.442695 ), 0.0, 1.0 );

	_fog = vec4( gl_Fog.color.xyz, fogFactor );

	_color = gl_Color;

	_worldpos = modelMatrix * gl_Vertex;
	_shadowmapcoord = shadowproj * (shadowview * _worldpos);

#ifdef USE_CLIP_VERTEX
	gl_ClipVertex = viewPos;
#endif
#ifdef USE_CLIP_DISTANCE
	gl_ClipDistance[0] = dot( viewPos, gl_ClipPlane[0] );
#endif

	gl_Position = gl_ModelViewProjectionMatrix * gl_Vertex;
}
