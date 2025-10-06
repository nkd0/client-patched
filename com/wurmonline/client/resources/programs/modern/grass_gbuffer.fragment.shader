#version 330

in vec2 _texcoord;
in vec3 _normal;
in vec3 _worldpos;
in vec4 _color;

uniform vec4 playerpos;
uniform float stippleMap[16];

layout (location = 0) out vec4 diffuseOut; 
layout (location = 1) out vec4 normalOut; 
layout (location = 2) out vec4 sseOut;

uniform sampler2D tex0;

void main() 
{ 
    vec4 tex = texture(tex0, _texcoord).xyzw;

    if (tex.a < 0.5)
        discard;
    
    float dist = max(abs(playerpos.x - _worldpos.x), abs(playerpos.z - _worldpos.z));
    float start = 24;
    float width = 4;
    float alpha = clamp((dist - start) / width, 0.0, 1.0);
    
    vec2 pos = vec2(gl_FragCoord.xy);
    
    if (alpha > stippleMap[int(pos.x) % 4 + 4 * (int(pos.y) % 4)])
        discard;
        
    diffuseOut = vec4(tex.xyz * _color.xyz, 1);
    sseOut = vec4(0.0);
    vec3 normal = _normal;
    normalOut = vec4(normalize(normal), 1); 
}