
varying   vec2  _texcoord;
varying   vec4  _worldpos;
varying   vec4  _shadowmapvar;
varying   vec4  _fog;
varying   vec3  _normal;
varying   vec4  _color;
varying   vec3  _eyedir;

uniform int numlights;

varying   vec4  _lightvec[MAX_LIGHTS];

uniform mat4 shadowview;
uniform mat4 shadowproj;
uniform vec4 playerpos;
/*
vec3 random3(vec3 c) {
    float j = 4096.0*sin(dot(c,vec3(17.0, 59.4, 15.0)));
    vec3 r;
    r.z = fract(512.0*j);
    j *= .125;
    r.x = fract(512.0*j);
    j *= .125;
    r.y = fract(512.0*j);
    return r-0.5;
}

const float F3 =  0.3333333;
const float G3 =  0.1666667;
float snoise(vec3 p) {

    vec3 s = floor(p + dot(p, vec3(F3)));
    vec3 x = p - s + dot(s, vec3(G3));
     
    vec3 e = step(vec3(0.0), x - x.yzx);
    vec3 i1 = e*(1.0 - e.zxy);
    vec3 i2 = 1.0 - e.zxy*(1.0 - e);
        
    vec3 x1 = x - i1 + G3;
    vec3 x2 = x - i2 + 2.0*G3;
    vec3 x3 = x - 1.0 + 3.0*G3;
     
    vec4 w, d;
     
    w.x = dot(x, x);
    w.y = dot(x1, x1);
    w.z = dot(x2, x2);
    w.w = dot(x3, x3);
     
    w = max(0.6 - w, 0.0);
     
    d.x = dot(random3(s), x);
    d.y = dot(random3(s + i1), x1);
    d.z = dot(random3(s + i2), x2);
    d.w = dot(random3(s + 1.0), x3);
     
    w *= w;
    w *= w;
    d *= w;
     
    return dot(d, vec4(52.0));
}

float snoiseFractal(vec3 m) {
    return   0.5333333* snoise(m)
                +0.2666667* snoise(2.0*m)
                +0.1333333* snoise(4.0*m)
                +0.0666667* snoise(8.0*m);
}
*/
void main()
{
	//Copy over texture coordinates
	_texcoord = gl_MultiTexCoord0.xy;

	//Transform normal into view space
	_normal = gl_Normal.xyz;
    _worldpos = gl_Vertex;
    _color = gl_Color;
    float dst = max(abs(_worldpos.x - playerpos.x), abs(_worldpos.z - playerpos.z));
    float distortEnd = 60.0;
    float distortBlend = 10.0;
    float noiseWidth = 0.3;
    
    // don't displace near water to avoid ugly lod transitions
    float depthMod = max(0.0, min(1.0, (_worldpos.y) * 2.0));

    float ns = _color.r - 0.5;

    ns = mix(ns, 0.0, min(1.0, max(0.0, (dst - (distortEnd - distortBlend)) / distortBlend)));
    _worldpos.y += ns * depthMod; //mix(0.0, ns, ns * depthMod);
    
    _normal = normalize( gl_NormalMatrix * _normal.xyz);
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


#ifdef USE_CLIP_VERTEX
	gl_ClipVertex = viewPos;
#endif
#ifdef USE_CLIP_DISTANCE
	gl_ClipDistance[0] = dot( viewPos, gl_ClipPlane[0] );
#endif

	_shadowmapvar = shadowproj * (shadowview * gl_Vertex);
	_shadowmapvar.z = max((playerpos.y - _worldpos.y - 100.0) / 100.0, 0.0);

	gl_Position = gl_ModelViewProjectionMatrix * _worldpos;
}
