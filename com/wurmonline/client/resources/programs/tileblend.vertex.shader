
varying vec2 _texcoord;
varying vec4 _color;

void main()
{
	_color = gl_Color;
	_texcoord = gl_MultiTexCoord0.xy;
	gl_Position = ftransform();
}
