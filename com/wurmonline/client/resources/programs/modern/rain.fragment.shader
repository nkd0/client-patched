#version 330
uniform sampler2D tex0;
uniform sampler2D tex1;
 
layout (location = 0) out vec4 colorOut;

in vec2 _texcoord;
in vec4 _mapcoord;
in vec4 _color;
in vec4 _worldpos;
in float _fogfactor;

void main()
{
	vec3 coordDW = _mapcoord.xyz / _mapcoord.w;

    float distanceFromLight = texture2D(tex1, coordDW.xy).r;

    float a = 1.0;
	if(coordDW.x > 0.0 && coordDW.x < 1.0 && coordDW.y > 0.0 && coordDW.y < 1.0 && distanceFromLight < coordDW.z)
		a = 0.0;

	vec4 texColor = texture2D(tex0, _texcoord);
	colorOut = texColor * _color * a * _fogfactor;
}
