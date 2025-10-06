#version 330
in vec2 _texcoord;
in vec4 _worldpos;
in vec4 _shadowmapcoord;
in vec4 _color;

layout (location = 0) out vec4 colorOut;

uniform vec4 fog;

void main() 
{
	vec4 col = _color;
	
    colorOut = col;
}