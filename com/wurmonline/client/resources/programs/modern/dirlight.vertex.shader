#version 330

layout (location = 0) in vec3 Position;
layout (location = 8) in vec2 TexCoord; 

out vec2 _texcoord;

uniform mat4 mvp;

void main()
{
    gl_Position = mvp * vec4(Position, 1.0);
    _texcoord = TexCoord;
}
