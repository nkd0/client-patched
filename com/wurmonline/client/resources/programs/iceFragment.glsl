vec3 refract(vec3 i, vec3 n, float eta)
{
    float cosi = dot(-i, n);
    float cost2 = 1.0 - eta * eta * (1.0 - cosi*cosi);
    vec3 t = eta*i + ((eta*cosi - sqrt(abs(cost2))) * n);
    return t * vec3(cost2 > 0.0);
}
	
//
// fresnel approximation
// F(a) = F(0) + (1- cos(a))^5 * (1- F(0))
//
// Calculate fresnel term. You can approximate it with 1.0-dot(normal, viewpos).	
//
float fast_fresnel(vec3 I, vec3 N, vec3 fresnelValues)
{
    float bias = fresnelValues.x;
    float power = fresnelValues.y;
    float scale = 1.0 - bias;
	
    return bias + pow(1.0 - dot(I, N), power) * scale;
}

uniform vec3 fresnelValues = vec3(0.15, 2.0, 0.0);
uniform vec3 IoR_Values = vec3(1.14, 1.12, 1.10);
uniform sampler2D environmentMap;
//uniform samplerCube environmentMap;
varying vec3 N;
varying vec3 E;
	
void main(void)
{
	
	vec3 normal = normalize(N);
	vec3 incident = normalize(E);
	
   	//Find the reflection   
	vec3 reflVec = normalize(reflect(incident, normal));
   	//vec3 reflectColor = textureCube(environmentMap, reflVec).xyz;
	vec3 reflectColor = texture2D(environmentMap, reflVec).xyz;
  	
	// Find the refraction   	
	vec3 refractColor = vec3(0, 0, 0);
	refractColor.x = texture2D(environmentMap, refract(incident, normal, IoR_Values.x)).x;
	refractColor.y = texture2D(environmentMap, refract(incident, normal, IoR_Values.y)).y;
	refractColor.z = texture2D(environmentMap, refract(incident, normal, IoR_Values.z)).z;
	//refractColor.x = textureCube(environmentMap, refract(incident, normal, IoR_Values.x)).x;
	//refractColor.y = textureCube(environmentMap, refract(incident, normal, IoR_Values.y)).y;
	//refractColor.z = textureCube(environmentMap, refract(incident, normal, IoR_Values.z)).z;
		
	    
   	//Find the Fresnel term
	float fresnelTerm = fast_fresnel(-incident, normal, fresnelValues);
	//float fresnelTerm = very_fast_fresnel(-incident, normal);
	
	vec4 color = vec4(mix(refractColor, reflectColor, fresnelTerm), 0.93);
	color.a *= 0.9f;
	
	gl_FragColor = color;
}