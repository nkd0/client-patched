
varying vec4 _color;
varying vec2 _texcoord;

void main()
{
    _color = gl_Color;
	_texcoord = gl_MultiTexCoord0.xy;
	gl_Position = gl_ModelViewProjectionMatrix * gl_Vertex;
}
