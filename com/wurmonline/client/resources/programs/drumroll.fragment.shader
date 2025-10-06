uniform vec4 drumrollData;
//x: screenWidth, y: screenHeight, z: timeFraction
void main()
{
	vec2 uv;
	vec2 p = -1.0 + 2.0 * gl_FragCoord.xy / vec2(drumrollData.x, drumrollData.y);
	float dfc = distance(vec2(drumrollData.x/2.0, drumrollData.y/2.0), gl_FragCoord.xy) / sqrt(pow(drumrollData.x/2.0, 2.0) + pow(drumrollData.y/2.0, 2.0));
	dfc = pow(dfc, 3.0);
	float a = atan(p.y,p.x);
	float r = sqrt(dot(p,p));
	uv.x = r - .25*drumrollData.z;
	uv.y = sin(a*10.0 + 2.0*cos(drumrollData.z+3.0*r));
	gl_FragColor = (.5+.5*uv.y)*vec4(uv.x, uv.y, 0.0, dfc*sin(drumrollData.z)*uv.x);
	//gl_FragColor = vec4(p.x, p.y, 1, 0.6);
	
}