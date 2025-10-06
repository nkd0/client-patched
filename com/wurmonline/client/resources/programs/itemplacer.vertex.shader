
varying vec2 _texcoord;
varying vec3 _normal;

void main()
{
	_normal = gl_Normal;
	_texcoord = gl_MultiTexCoord0.xy;
	gl_Position = ftransform();
}
