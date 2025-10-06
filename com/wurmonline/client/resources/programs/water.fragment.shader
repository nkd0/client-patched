varying vec3 coord;
varying vec3 eyeDir;
varying vec3 realEyeDir;

uniform vec4 windDirAndForce;
vec2 windDir = windDirAndForce.xy;
float windForce = windDirAndForce.z;

uniform sampler2D reflectionTex;
uniform sampler2D normalTex;

float getHeight(vec2 coord)
{
	float h = texture2D(normalTex, coord/32.0 + windDir/360.0).b;
	return h * windForce * 4.0;
}

void main()
{
	float e = 1.0/20.0;
	
	float F0 = getHeight(vec2(coord.x, coord.z));
	float Fx = getHeight(vec2(coord.x+e, coord.z));
	float Fy = getHeight(vec2(coord.x, coord.z+e));
	
	vec3 normal = normalize(cross(vec3(1.0, Fx-F0, 1.0), vec3(1.0, Fy-F0, -1.0)));
	vec3 angle = reflect(normalize(eyeDir), normal);
	
	float fv = 1.0+dot(normalize(realEyeDir), normal.xyz*vec3(8.0, 1.0, 8.0));
	
	fv = fv*fv*fv*fv;
	fv = fv*fv*fv*fv;
	
	float fresnel = 0.4+0.8*fv;
	
	//Pixel Color stuff
	// This was for cubemap, no longer using it
	//vec3 texCol = textureCube(tex, angle).rgb;
	
	// These are cubemap to 2D translation eqs
    // see http://developer.nvidia.com/object/cube_map_ogl_tutorial.html	
	// direction     target                              sc     tc    ma
	// -----------------------------------------------------------------
	// +rz          GL_TEXTURE_CUBE_MAP_POSITIVE_Z_EXT   +rx    -ry   rz
	//
	// s   =   ( sc/|ma| + 1 ) / 2 
	// t   =   ( tc/|ma| + 1 ) / 2
	vec2 texPos = vec2(
		( angle.x / abs(angle.z) + 1.0 ) / 2.0,
		( -angle.y / abs(angle.z) + 1.0 ) / 2.0
	); 
	vec3 texCol = texture2D(reflectionTex, texPos).rgb;

	float bright = (texCol.r+texCol.g+texCol.b)/3.0;
	bright=bright*bright*bright*bright;
	bright=bright*bright*bright*bright;
	
	gl_FragColor = vec4(texCol, fresnel+bright);
}