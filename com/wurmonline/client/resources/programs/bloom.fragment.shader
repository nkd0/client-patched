
uniform sampler2D tex0;

varying vec2 texCoords;

void main()
{
	vec4 frag = texture2D(tex0, texCoords);
	gl_FragColor = vec4(0, 0, 0, 0);
	float brightness = dot(frag.rgb, vec3(0.2126, 0.7152, 0.0722));
    if(brightness > 0.98) // bloom threshold
        gl_FragColor = vec4(frag.rgb, 1.0);
}
