uniform sampler2D dist;
uniform sampler2D tex;

void main()
{
	vec4 distort = texture2D(dist, gl_TexCoord[1].st);
	vec4 color = texture2D(tex, gl_TexCoord[0].st+(distort.rg-vec2(0.5, 0.5))*0.05);
	gl_FragColor = color;
}