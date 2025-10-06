uniform sampler2D tex0;

varying vec2 _texcoord;

varying vec4 _color;

void main()
{
	vec4 tile = texture2D(tex0, _texcoord);
	tile.a = tile.a * _color.y + _color.x;
	
	gl_FragColor = tile;
}
