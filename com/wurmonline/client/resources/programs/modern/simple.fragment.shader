#version 330
in vec2 _texcoord;
in vec4 _worldpos;
in vec4 _shadowmapcoord;
in vec4 _color;
in float _distance;

layout (location = 0) out vec4 colorOut;

uniform sampler2D tex0; // texture

uniform vec4 sunLight[5];
uniform vec4 playerpos;

void main() 
{
	vec4 col = texture(tex0, _texcoord) * _color;
	
	vec4 fog = sunLight[4];
	float fogFactor = 1.0 / exp(fog.w * 10.0);

	fogFactor = clamp((1.0 - fogFactor) * (1.0 - 0.0), 0.0, 1.0);
    
    col.a = mix (col.a, 0.0, fogFactor);
    
    colorOut = col;
}