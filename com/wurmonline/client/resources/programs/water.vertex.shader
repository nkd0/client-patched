varying vec3 coord;
varying vec3 eyeDir;
varying vec3 realEyeDir;

uniform vec4 eyeCoord;

void main()
{
	//vec4 playerFlatPos = eyeCoord.xwzw;
	vec4 playerFlatPos = eyeCoord;
	playerFlatPos.y = 0.1;

	coord = gl_Vertex.xyz + playerFlatPos.xyz;
	
	eyeDir = -(gl_ModelViewMatrix*gl_Vertex).xyz;
	eyeDir.x = -eyeDir.x;
	
	realEyeDir.xyz = (gl_Vertex.xyz + playerFlatPos.xyz) - eyeCoord.xyz;
	
	//next line multiplies all vertices with modelview and projection matix in an optimized way
	gl_Position = ftransform();
} 