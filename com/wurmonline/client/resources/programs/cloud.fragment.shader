varying vec4 diffuse,ambient;
varying vec3 normal,upsidedownNormal,lightDir;
uniform sampler2D tex;

void main()
{
	vec3 n,n2,l;
	vec4 color = vec4(0.0, 0.0, 0.0, 1.0);
	
	n = normalize(normal);
	n2 = normalize(upsidedownNormal);
	l = normalize(lightDir);
	
	vec4 texCol = texture2D(tex, gl_TexCoord[0].st);

	float NdotL0 = max(dot(n,l),0.0);
	float f0 = (1.0-texCol.w);
	float NdotL1 = max(dot(n2,l),0.0)*f0;
//	float NdotL = max(NdotL0, NdotL1);
	float NdotL = NdotL0+NdotL1;
	color += (diffuse * NdotL+ambient);
		
	color*=texCol;
	
//	gl_FragColor = (color)*1.0*(1-fog)+vec4(0.0, 0.0, 0.0, 1.0)*(fog);
//	gl_FragColor = texture2D(tex, gl_TexCoord[0].st);
//  gl_FragColor = vec4(n.xyz*0.5+0.5, 1.0);
    gl_FragColor = color;
//	gl_FragColor = vec4(NdotL, NdotL, NdotL, 1.0);
}