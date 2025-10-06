
uniform sampler2D tex0;

uniform vec4 targetDim;
uniform vec4 blurOffset[9];

void main()
{
	vec2 screencoord = gl_FragCoord.xy * targetDim.zw; //zw holds 1/width, 1/height

	vec4 c0 = texture2D( tex0, screencoord + blurOffset[0].xy ) * blurOffset[0].z;
	vec4 c1 = texture2D( tex0, screencoord + blurOffset[1].xy ) * blurOffset[1].z;
	vec4 c2 = texture2D( tex0, screencoord + blurOffset[2].xy ) * blurOffset[2].z;
	vec4 c3 = texture2D( tex0, screencoord + blurOffset[3].xy ) * blurOffset[3].z;
	vec4 c4 = texture2D( tex0, screencoord + blurOffset[4].xy ) * blurOffset[4].z;
	vec4 c5 = texture2D( tex0, screencoord + blurOffset[5].xy ) * blurOffset[5].z;
	vec4 c6 = texture2D( tex0, screencoord + blurOffset[6].xy ) * blurOffset[6].z;
	vec4 c7 = texture2D( tex0, screencoord + blurOffset[7].xy ) * blurOffset[7].z;
	vec4 c8 = texture2D( tex0, screencoord + blurOffset[8].xy ) * blurOffset[8].z;

	vec4 col = ( c0 + c1 + c2 + c3 + c4 + c5 + c6 + c7 + c8 );

	gl_FragColor = col * blurOffset[8].w;
}