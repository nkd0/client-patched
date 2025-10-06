
uniform sampler2D tex0;
uniform sampler2D tex1;

varying vec2 texCoords;

void main()
{
	vec4 base = texture2D(tex0, texCoords);
	vec3 blend = texture2D(tex1, texCoords).xyz;	
        
    gl_FragColor = vec4(mix(vec3(1.0) - vec3(2.0) * (1.0 - base.xyz) * (vec3(1.0) - blend), vec3(2.0) * base.xyz * blend, step(base.xyz, vec3(0.5))), base.w);
}
