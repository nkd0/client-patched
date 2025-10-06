uniform sampler2D tex0;

varying vec2 _texcoord;

void main()
{
	gl_FragColor = texture2D( tex0, _texcoord );
}
