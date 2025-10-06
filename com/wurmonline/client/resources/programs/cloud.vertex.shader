varying vec4 diffuse,ambient;
varying vec3 normal,upsidedownNormal,lightDir;

void main()
{	
//	normal = normalize(gl_NormalMatrix * (gl_Normal*vec3(1.0,1.0,1.0)));
	normal = normalize(gl_NormalMatrix * gl_Normal);
	upsidedownNormal = normalize(gl_NormalMatrix * (gl_Normal*vec3(1.0,1.0,-1.0)));
	
//	vec4 ecPos = gl_ModelViewMatrix * gl_Vertex;
//	vec3 aux = vec3(gl_LightSource[0].position*100.0-ecPos);
//	lightDir = normalize(aux);

	vec4 lightPos = gl_LightSource[0].position;
	lightDir = normalize(vec3(lightPos));

//	halfVector = normalize(gl_LightSource[0].halfVector.xyz);
	
	diffuse = gl_FrontMaterial.diffuse * gl_LightSource[0].diffuse;
	ambient = gl_FrontMaterial.ambient * gl_LightSource[0].ambient;
//	ambientGlobal = gl_LightModel.ambient * gl_FrontMaterial.ambient;
	gl_TexCoord[0] = gl_TextureMatrix[0] * gl_MultiTexCoord0;
		
	gl_Position = ftransform();
}