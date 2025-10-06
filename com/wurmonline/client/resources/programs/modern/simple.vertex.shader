#version 330
layout (location = 0) in vec3 Position; 
layout (location = 8) in vec2 TexCoord; 
layout (location = 2) in vec3 Normal;
layout (location = 3) in vec4 vColor;

uniform mat4 mvp;
uniform mat4 modelMatrix;

uniform vec4 color;

out vec2 _texcoord; 
out vec3 _normal; 
out vec4 _worldpos;
out vec4 _color;
out float _distance;

void main()
{
    vec4 pos = vec4(Position, 1.0);
    _texcoord = TexCoord;
    _color = color * vColor;
    _worldpos = modelMatrix * pos;
    
    gl_Position = mvp * pos;
    _distance = length(gl_Position.xyz);
}