#version 330
layout (location = 0) in vec3 Position; 
layout (location = 8) in vec2 texcoord0;
layout (location = 9) in vec2 texcoord1;
layout (location = 2) in vec3 Normal;
layout (location = 3) in vec3 vColor;

uniform mat4 mvp;
uniform mat4 modelMatrix;
uniform vec4 color;

uniform   vec4  wind;
uniform   vec4  time;

out vec2 _texcoord; 
out vec3 _normal; 
out vec3 _worldpos; 
out vec4 _color;

void main()
{
    vec3 srcpos = Position;
    vec3 modpos = Position;

    float timeMod = time.x*(6.28318530718*0.5);
    float sinTime = sin(timeMod+(modpos.x+modpos.z));
    float cosTime = cos(timeMod+(modpos.x-modpos.z));
    float cosAddTime = cos(timeMod + 0.75 + modpos.x);
    float factor = (sinTime*sinTime * cosTime*cosAddTime) * wind.w;

    srcpos.x += wind.x * texcoord1.x * factor;
    srcpos.z += wind.z * texcoord1.y * factor;

    _worldpos = (modelMatrix * vec4(srcpos, 1)).xyz;

    gl_Position = mvp * vec4(srcpos, 1.0);
    _texcoord = texcoord0; 
    _normal = (modelMatrix * vec4(Normal, 0.0)).xyz;
    _color = color;
}