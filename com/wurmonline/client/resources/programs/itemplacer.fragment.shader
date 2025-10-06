
varying vec2 _texcoord;
varying vec3 _normal;

void main()
{
	vec3 normal = (normalize(_normal) + vec3(1.0)) / 2.0;
	gl_FragColor = vec4(normal, 1.0);
}
