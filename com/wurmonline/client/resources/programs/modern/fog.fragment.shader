#version 110
uniform sampler2D tex0; // diffuse
uniform sampler2D tex1; // depth

varying vec2 _texcoord;

uniform vec4 fog;
uniform vec4 playerpos;

uniform mat4 invProjView;

vec3 getWorldPos(float depth)
{
    vec4 screenSpacePosition = vec4(_texcoord * 2.0 - 1.0, depth * 2.0 - 1.0, 1);
    vec4 worldSpacePosition = invProjView  * screenSpacePosition;
    vec3 finalPosition = worldSpacePosition.xyz / worldSpacePosition.w;
    return finalPosition;
}

void main() 
{
    vec4 tex = texture2D(tex0, _texcoord).xyzw;
    float depth = texture2D(tex1, _texcoord).x;

    vec3 worldpos = getWorldPos(depth);
    
    float fogFactor = 1.0 / exp(fog.w * length(playerpos.xyz - worldpos.xyz));
    fogFactor = clamp((1.0 - fogFactor) * (1.0 - tex.a), 0.0, 1.0);
    tex.xyz = mix(tex.xyz, fog.xyz, fogFactor);
   
    gl_FragColor = tex;
}
