
uniform sampler2D tex0;

varying vec2 _texcoord;
varying vec4 _fog;
varying vec4 _color;
varying vec4 _colorsec;

void main()
{
	vec4 finalColor = clamp( texture2D( tex0, _texcoord ) * ( _color + _colorsec ), 0.0, 1.0 );

	gl_FragColor = vec4( finalColor.xyz * _fog.w, finalColor.w);
}
