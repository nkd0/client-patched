
varying   vec2  _texcoord;
varying   vec4  _worldpos;
varying   vec4  _fog;
varying   vec3  _normal;
varying   vec4  _color;
varying   vec3  _eyedir;

uniform int numlights;

varying   vec4  _lightvec[MAX_LIGHTS];

uniform vec4 playerpos;

void main()
{
	//Copy over texture coordinates
	_texcoord = gl_MultiTexCoord0.xy;

	//Transform normal into view space
	_normal = normalize( gl_NormalMatrix * gl_Normal.xyz );

	vec4 viewPos = gl_ModelViewMatrix * gl_Vertex;

	_eyedir = normalize( -viewPos.xyz );
	float dst = max(abs(_worldpos.x - playerpos.x), abs(_worldpos.z - playerpos.z));

	float distortEnd = 60.0;
    float distortBlend = 10.0;
    float noiseWidth = 0.3;
    
    // don't displace near water to avoid ugly lod transitions
    float depthMod = max(0.0, min(1.0, (_worldpos.y) * 2.0));

    float ns = _color.r - 0.5;

    ns = mix(ns, 0.0, min(1.0, max(0.0, (dst - (distortEnd - distortBlend)) / distortBlend)));
    _worldpos.y += ns * depthMod; //mix(0.0, ns, ns * depthMod);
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

#ifdef USE_CLIP_VERTEX
	gl_ClipVertex = viewPos;
#endif
#ifdef USE_CLIP_DISTANCE
	gl_ClipDistance[0] = dot( viewPos, gl_ClipPlane[0] );
#endif

	gl_Position = gl_ModelViewProjectionMatrix * _worldpos;
}
