
// depth texture
uniform sampler2D tex0;

varying vec2 texCoords;

float linearDepth(float depthSample)
{
	// for tweaking
    return depthSample;
}

vec3 normal_from_depth(float depth, vec2 texcoords) {
  
  vec2 offset1 = vec2(0.0,0.001);
  vec2 offset2 = vec2(0.001,0.0);
  
  float depth1 = linearDepth(texture2D(tex0, texcoords + offset1).r);
  float depth2 = linearDepth(texture2D(tex0, texcoords + offset2).r);
  
  vec3 p1 = vec3(offset1, depth1 - depth);
  vec3 p2 = vec3(offset2, depth2 - depth);
  
  vec3 normal = cross(p1, p2);
  normal.z = -normal.z;
  
  return normalize(normal);
}

vec3 rand(vec2 coord)
{
	return normalize(vec3(fract(sin(dot(coord.xy, vec2(12.9898,78.233))) * 43758.5453),
		fract(sin(dot(coord.xy + vec2(1, 1), vec2(12.9898,78.233))) * 53758.5453),
		fract(sin(dot(coord.xy + vec2(2, 2), vec2(12.9898,78.233))) * 63758.5453)));
}

void main()
{ 
	float total_strength = 1.0;
	float base = 0.2;
	
	float area = 0.295;
	float falloff = 0.00001;
	
	float radius = 0.02;
	
	const int samples = 16;
	const float fSamples = 16.0;
	const vec3 sample_sphere[samples] = vec3[samples](
	    vec3( 0.5381, 0.1856,-0.4319), vec3( 0.1379, 0.2486, 0.4430),
	    vec3( 0.3371, 0.5679,-0.0057), vec3(-0.6999,-0.0451,-0.0019),
	    vec3( 0.0689,-0.1598,-0.8547), vec3( 0.0560, 0.0069,-0.1843),
	    vec3(-0.0146, 0.1402, 0.0762), vec3( 0.0100,-0.1924,-0.0344),
	    vec3(-0.3577,-0.5301,-0.4358), vec3(-0.3169, 0.1063, 0.0158),
	    vec3( 0.0103,-0.5869, 0.0046), vec3(-0.0897,-0.4940, 0.3287),
	    vec3( 0.7119,-0.0154,-0.0918), vec3(-0.0533, 0.0596,-0.5411),
	    vec3( 0.0352,-0.0631, 0.5460), vec3(-0.4776, 0.2847,-0.0271)
	);
	
	vec3 random = rand(texCoords * 4.0);
	
	float depth = linearDepth(texture2D(tex0, texCoords).r);
	
	vec3 position = vec3(texCoords, depth);
	vec3 normal = normal_from_depth(depth, texCoords);
	
	float radius_depth = radius/depth;
	float occlusion = 0.0;
	for(int i = 0; i < samples; i++) {
	
	  vec3 ray = radius_depth * reflect(sample_sphere[i], random);
	  vec3 hemi_ray = position + sign(dot(ray, normal)) * ray;
	  
	  float occ_depth = linearDepth(texture2D(tex0, clamp(hemi_ray.xy, 0.0, 1.0)).r);
	  float difference = depth - occ_depth;
	  
	  occlusion += step(falloff, difference) * (1.0 - smoothstep(falloff, area, difference));
	}
	
	float ao = 1.0 - total_strength * occlusion * (1.0 / fSamples);

	ao *= 2.0;
	float aob = clamp(ao + base, 0.0, 1.0);

	gl_FragColor = vec4(0.0, 0.0, 0.0, 1.0 - aob);
}