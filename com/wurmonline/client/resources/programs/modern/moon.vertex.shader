#version 330
layout (location = 0) in vec3 Position; 
layout (location = 8) in vec2 TexCoord;

uniform mat4 mvp;

uniform vec4 color;
uniform vec4 materialColor; // cheap way to get a second color in

out vec2 _texcoord; 
out vec4 _color;
out vec4 _color2;

void main()
{
    _texcoord = TexCoord;
    _color = color;
    _color2 = materialColor;
    
    vec4 pos = vec4(Position, 1.0);
    gl_Position = mvp * pos;
}