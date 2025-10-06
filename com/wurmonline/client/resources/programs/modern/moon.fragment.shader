#version 330
in vec2 _texcoord;
in vec4 _color;
in vec4 _color2;

layout (location = 0) out vec4 colorOut;

uniform sampler2D tex0; // normal map
uniform sampler2D tex1; // texture
uniform sampler2D tex2; // sky color
uniform vec4 fog;

void main() 
{
	vec4 col = texture(tex1, _texcoord);

	if (col.a < 0.5)
		discard;

	vec4 light = _color;
	light.xyz -= vec3(0.5, 0.5, 0.5);
	light.xyz *= 2.0;
	light.xyz = normalize(light.xyz);
	vec4 normal = texture(tex0, _texcoord);
	normal.xyz -= vec3(0.5, 0.5, 0.5);
	normal.xyz *= 2.0;
	normal.xyz = normalize(normal.xyz);
	float dp = clamp(dot(light.xyz, normal.xyz), 0.0, 1.0);
	vec4 skyCol = texture(tex2, _texcoord);
	col.xyz = col.xyz * dp;
	col.xyz *= _color2.xyz;
	col.xyz += skyCol.xyz;
    colorOut = col;
}