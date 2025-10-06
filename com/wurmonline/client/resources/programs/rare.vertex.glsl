uniform float time;
varying vec4 rawpos;

void main() {
	vec3 normal;
	vec3 lightDir, lightDir2;
	vec4 diffuse, diffuse2;
	float NdotL, NdotL2;

	normal = normalize(gl_NormalMatrix * gl_Normal);
	
	lightDir = normalize(vec3(gl_LightSource[0].position));
	NdotL = max(dot(normal, lightDir), 0.0);

	lightDir2 = normalize(vec3(gl_LightSource[1].position));
	NdotL2 = max(dot(normal, lightDir2), 0.0);

	diffuse = gl_FrontMaterial.diffuse * gl_LightSource[0].diffuse;
	diffuse2 = gl_FrontMaterial.diffuse * gl_LightSource[1].diffuse;

	vec4 color1 = NdotL * diffuse;
	vec4 color2 = NdotL2 * diffuse2;
	gl_FrontColor =  color1 + color2;
	
	rawpos = gl_Vertex;

	gl_TexCoord[0] = gl_TextureMatrix[0] * gl_MultiTexCoord0;
	gl_Position = ftransform();
}
