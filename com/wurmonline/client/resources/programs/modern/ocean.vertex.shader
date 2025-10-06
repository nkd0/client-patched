#version 330
layout (location = 0) in vec3 Position; 
layout (location = 8) in vec2 TexCoord; 
layout (location = 2) in vec3 Normal;
layout (location = 3) in vec3 vColor;

uniform sampler2D tex7;

uniform mat4 mvp;
uniform mat4 modelMatrix;

uniform vec4 color;

out vec2 _texcoord; 
out vec3 _normal; 
out vec4 _worldpos; 
out vec4 _shadowmapcoord;

uniform vec4 texScale;
uniform vec4 playerpos;

uniform vec4 time;

uniform mat4 shadowview;
uniform mat4 shadowproj;
uniform vec4 waveFade;

uniform mat4 skyProjView;

#define WAVE_COUNT 4

uniform vec4 waveData0[WAVE_COUNT]; // x - direction x, y - direction y, z - amplitude, w - speed modifier

float wave(vec2 pos, float dist)
{
    float td = time.z;
    
    pos.xy /= texScale.y;
    float result = 0.0;
    for (int i = 0; i < WAVE_COUNT; i++)
    {
        float theta = dot(waveData0[i].xy, vec2(pos.x, pos.y));
        result += sin(theta * length(waveData0[i].xy) + td * waveData0[i].w) * waveData0[i].z;
    }
    
    float startFade = waveFade.x;
    float endFade = waveFade.y;
    float blendRange = endFade - startFade;
    result = mix(result, 0.0, clamp((dist - startFade) / blendRange, 0.0, 1.0));
    return result;
}

void main()
{
    
    vec4 pos = vec4(Position, 1.0);
    vec4 dPos = modelMatrix * pos;
    
    float dist = distance(dPos.xyz, playerpos.xyz);
    
    vec4 _mapcoord = (skyProjView) * vec4(dPos.xyz, 1.0);
    _mapcoord.xyz = (_mapcoord.xyz * 0.5 + 0.5) / _mapcoord.w;
    
    float waveModifier = 1.0;

    float z_b = texture2D(tex7, _mapcoord.xy).r;
    waveModifier = clamp((z_b - _mapcoord.z) * 20.0, 0.1, 1.0);
    
    pos.y += wave(dPos.xz, dist) * waveModifier;
    _worldpos = modelMatrix * pos;
    
    _shadowmapcoord = shadowproj * (shadowview * _worldpos);

    vec3 off = vec3(1.0, 1.0, 0.0);
    off = vec3(1.0, 1.0, 0.0);
    vec3 P = _worldpos.xzy;
    float hL = wave(P.xy - off.xz, dist);
    float hR = wave(P.xy + off.xz, dist);
    float hD = wave(P.xy - off.zy, dist);
    float hU = wave(P.xy + off.zy, dist);
    
    // deduce terrain normal
    vec3 N;
    N.x = hL - hR;
    N.y = 2.0;
    N.z = hD - hU;
    N = normalize(N);
    _normal = N;
    gl_Position = mvp * pos;
}