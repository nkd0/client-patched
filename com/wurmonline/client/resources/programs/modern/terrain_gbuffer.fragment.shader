#version 330

in vec2 _texcoord;
in vec3 _normal;
in vec3 _worldpos;
in vec4 _color;

layout (location = 0) out vec4 DiffuseOut;
layout (location = 1) out vec4 NormalOut;
layout (location = 2) out vec4 sseOut;

uniform sampler2D tex0;
uniform sampler2D tex3;
uniform vec4 playerpos;
uniform int normalmap;

uniform vec4 sse;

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

vec3 perturb_normal( vec3 N, vec3 V, vec2 texcoord, vec3 nmap )
{
    // assume N, the interpolated vertex normal and 
    // V, the view vector (vertex to eye)
    vec3 map = nmap;
    map = map * 255.0/127.0 - 128.0/127.0;
    map.z = sqrt( 1. - dot( map.xy, map.xy ) );
    
    vec3 Tp = vec3(1.0, 0.0, 0.0);
    vec3 B = cross(Tp, N);
    vec3 T = cross(N, B);
    mat3 TBN = mat3(normalize(T), normalize(B), normalize(N));
    
    return normalize( TBN * map );
}

void main() 
{ 
    vec4 tex = texture(tex0, _texcoord).xyzw;

    vec4 sse = vec4(0, sse.g, 0, 0);
    vec3 normal = _normal;
    
    #ifdef USE_NORMAL_MAPS
    if (normalmap > 0)
    {
        vec4 nmap = texture(tex3, _texcoord);
        vec3 newNormal = perturb_normal(_normal, normalize(playerpos.xyz - _worldpos.xyz), _texcoord, nmap.xyz);
        
        float dst = max(abs(_worldpos.x - playerpos.x), abs(_worldpos.z - playerpos.z));
        const float blendEnd = 60.0;
        const float blendWidth = 10.0;
        normal = mix(newNormal, normal, min(1.0, max(0.0, (dst - (blendEnd - blendWidth)) / blendWidth)));
        float normalAlpha = mix(nmap.a, 0.0, min(1.0, max(0.0, (dst - (blendEnd - blendWidth)) / blendWidth)));
        sse.r = normalAlpha;
    }
	#endif
	
    float d = min(0.0, _worldpos.y * 5.0);
    vec4 color = _color;
    //depth modifier
    color.xyz *= min(1.0, 1.0 / ((-d + 7.0) / 7.0));
    color.xyz *= 0.9 + ((snoise(vec3(_worldpos.x, 0.0, _worldpos.z) * 0.05) + 0.5) * 0.1);
    
    color = clamp(color, 0.0, 1.0);
    
    DiffuseOut = vec4(tex.xyz * color.xyz, 1);
    NormalOut = vec4(normalize(normal), 1); 
    sseOut = sse;
}