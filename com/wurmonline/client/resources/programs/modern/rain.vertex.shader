#version 330
layout (location = 0) in vec3 Position; 
layout (location = 8) in vec2 TexCoord; 
layout (location = 2) in vec3 Normal;
layout (location = 3) in vec4 vColor;

uniform mat4 mvp;
uniform mat4 modelMatrix;

uniform mat4 rainproj;
uniform mat4 rainview;

uniform vec4 color;

uniform vec4 playerpos;

out vec4 _worldpos;
out vec4 _mapcoord;
out vec4 _color;
out vec2 _texcoord;
out float _fogfactor;

void main()
{
	_worldpos = modelMatrix * vec4(Position, 1.0);

	float depth = length(playerpos.xyz - _worldpos.xyz);
	_fogfactor = 1.0 - clamp(depth / 50.0f, 0.0, 1.0); 

	mat4 biasMatrix = mat4(
		vec4(0.5, 0.0, 0.0, 0.0),
		vec4(0.0, 0.5, 0.0, 0.0),
		vec4(0.0, 0.0, 0.5, 0.0),
		vec4(0.5, 0.5, 0.5, 1.0));

	mat4 biased = biasMatrix * (rainproj * rainview);
	_mapcoord = biased * vec4(_worldpos.xyz, 1.0);
	_texcoord = TexCoord;
	_color = color;
	
	gl_Position = mvp * vec4(Position, 1.0);
}
