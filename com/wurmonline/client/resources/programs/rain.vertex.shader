
varying   vec4  _mapcoord;
varying   vec4  _worldpos;
varying   vec4  _fog;
varying   vec4  _color;
varying   vec2 _texcoord;

uniform mat4 modelMatrix;
uniform mat4 rainproj;
uniform mat4 rainview;

void main()
{
	vec4 viewPos = gl_ModelViewMatrix * gl_Vertex;

	//Exp fog
	float fogFactor = clamp( exp2( -gl_Fog.density * abs(viewPos.z) * 1.442695 ), 0.0, 1.0 );

	_fog = vec4( gl_Fog.color.xyz, fogFactor );

	_color = gl_Color;

	_worldpos = modelMatrix * gl_Vertex;

	mat4 biasMatrix = mat4(
		vec4(0.5, 0.0, 0.0, 0.0),
		vec4(0.0, 0.5, 0.0, 0.0),
		vec4(0.0, 0.0, 0.5, 0.0),
		vec4(0.5, 0.5, 0.5, 1.0));

	mat4 biased = biasMatrix * (rainproj * rainview);
	_mapcoord = biased * vec4(_worldpos.xyz, 1.0);
	
	_texcoord = gl_MultiTexCoord0.xy;
	
	gl_Position = gl_ModelViewProjectionMatrix * gl_Vertex;
}
