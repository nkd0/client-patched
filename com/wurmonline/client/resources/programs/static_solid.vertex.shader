
varying vec4 _color;

void main()
{
	_color = gl_Color;

	gl_Position = gl_ModelViewProjectionMatrix * gl_Vertex;
}
