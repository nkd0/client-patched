uniform vec4 shadowparams;

uniform sampler2D tex0;
uniform sampler2D tex1;

uniform sampler2D tex3;

varying vec2 _texcoord;
varying vec4 _worldpos;
varying vec4 _shadowmapvar;
varying vec4 _fog;
varying vec3 _normal;
varying vec4 _color;
varying vec3 _eyedir;

uniform vec4 playerpos;

uniform int numlights;

#ifdef USE_NORMAL_MAPS
uniform int normalmap;
#endif

varying vec4 _lightvec[MAX_LIGHTS];

float chebyshevUpperBound( float distance, vec4 moments )
{
	// Surface is fully lit. as the current fragment is before the light occluder
	if (distance <= moments.x)
		return 1.0;

	// The fragment is either in shadow or penumbra. We now use chebyshev's upperBound to check
	// How likely this pixel is to be lit (p_max)
	float variance = moments.y - (moments.x*moments.x);
	variance = max(variance,0.00002);

	float d = distance - moments.x;
	float p_max = variance / (variance + d*d);

	return p_max;
}

vec3 random3(vec3 c) {
    float j = 4096.0*sin(dot(c,vec3(17.0, 59.4, 15.0)));
    vec3 r;
    r.z = fract(512.0*j);
    j *= .125;
    r.x = fract(512.0*j);
    j *= .125;
    r.y = fract(512.0*j);
    return r-0.5;
}

const float F3 =  0.3333333;
const float G3 =  0.1666667;
float snoise(vec3 p) {

    vec3 s = floor(p + dot(p, vec3(F3)));
    vec3 x = p - s + dot(s, vec3(G3));
     
    vec3 e = step(vec3(0.0), x - x.yzx);
    vec3 i1 = e*(1.0 - e.zxy);
    vec3 i2 = 1.0 - e.zxy*(1.0 - e);
        
    vec3 x1 = x - i1 + G3;
    vec3 x2 = x - i2 + 2.0*G3;
    vec3 x3 = x - 1.0 + 3.0*G3;
     
    vec4 w, d;
     
    w.x = dot(x, x);
    w.y = dot(x1, x1);
    w.z = dot(x2, x2);
    w.w = dot(x3, x3);
     
    w = max(0.6 - w, 0.0);
     
    d.x = dot(random3(s), x);
    d.y = dot(random3(s + i1), x1);
    d.z = dot(random3(s + i2), x2);
    d.w = dot(random3(s + 1.0), x3);
     
    w *= w;
    w *= w;
    d *= w;
     
    return dot(d, vec4(52.0));
}
float snoiseFractal(vec3 m) {
    return   0.5333333* snoise(m)
                +0.2666667* snoise(2.0*m)
                +0.1333333* snoise(4.0*m)
                +0.0666667* snoise(8.0*m);
}
#ifdef USE_NORMAL_MAPS
vec3 perturb_normal( vec3 N, vec3 V, vec2 texcoord, vec3 nmap )
{
    // assume N, the interpolated vertex normal and 
    // V, the view vector (vertex to eye)
    vec3 map = nmap;
    map = map * 255.0/127.0 - 128.0/127.0;
    map.z = sqrt( 1. - dot( map.xy, map.xy ) );
    
    vec3 Tp = gl_NormalMatrix * vec3(1.0, 0.0, 0.0);
    vec3 B = cross(Tp, N);
    vec3 T = cross(N, B);
    mat3 TBN = mat3(normalize(T), normalize(B), normalize(N));
    
    return normalize( TBN * map );
}
/*
float heightmap(vec2 texcoords)
{
return 1.0 - texture(tex3, texcoords).b;
}

vec2 parallaxMapping(vec2 texCoords, vec3 viewDir, float height)
{ 
    float height_scale = 0.03;  
    
    // number of depth layers
    const float numLayers = 300;
    // calculate the size of each layer
    float layerDepth = 1.0 / numLayers;
    // depth of current layer
    float currentLayerDepth = 0.0;
    // the amount to shift the texture coordinates per layer (from vector P)
    vec2 P = viewDir.xy * height_scale; 
    //return texCoords - P * height;
    vec2 deltaTexCoords = P / numLayers;
    vec2  currentTexCoords     = texCoords;
float currentDepthMapValue = heightmap(currentTexCoords);
  
while(currentLayerDepth < currentDepthMapValue)
{
    // shift texture coordinates along direction of P
    currentTexCoords -= deltaTexCoords;
    // get depthmap value at current texture coordinates
    currentDepthMapValue =  heightmap(currentTexCoords);
    // get depth of next layer
    currentLayerDepth += layerDepth;  
}
vec2 prevTexCoords = currentTexCoords + deltaTexCoords;

// get depth after and before collision for linear interpolation
float afterDepth  = currentDepthMapValue - currentLayerDepth;
float beforeDepth = heightmap(prevTexCoords) - currentLayerDepth + layerDepth;
 
// interpolation of texture coordinates
float weight = afterDepth / (afterDepth - beforeDepth);
vec2 finalTexCoords = prevTexCoords * weight + currentTexCoords * (1.0 - weight);

return finalTexCoords; 
} */
#endif
void main()
{
	vec3 normal = normalize( _normal );

	//Sample shadow map
	vec2 shadowUV = (_shadowmapvar.xy / _shadowmapvar.w) * 0.5 + 0.5;
	vec4 shadowColor = texture2D( tex1, shadowUV.xy );
    float shadowDepth = min(length(shadowparams.xyz - _worldpos.xyz) * shadowparams.w, 1.0);
	float shadowFactor = chebyshevUpperBound( shadowDepth, shadowColor );

	vec2 uvFactor = (shadowUV.xy - 0.5) * 2.0;
	float uvDistSqr = dot(uvFactor, uvFactor);
	float fadeFactor = min(uvDistSqr, 1.0);
	float shadow = max(max(shadowFactor, fadeFactor * fadeFactor * fadeFactor), _shadowmapvar.z);
	shadow = clamp(shadow, 0.0, 1.0);
	vec2 texcoord = _texcoord;
    float shininessModifier = 1.0;
    float normalAlpha = 0.0;
    //vec3 normalWorld = transpose(gl_NormalMatrix) * normal;
    #ifdef USE_NORMAL_MAPS
    if (normalmap > 0)
    {
        vec4 nmap = texture2D(tex3, _texcoord);
        /*
        vec3 N = normalWorld;
        vec3 Tp = vec3(1, 0, 0);
        vec3 B = cross(Tp, N);
        vec3 T = cross(N, B);
        mat3 TBN = mat3(normalize(T), normalize(B), normalize(N));
        vec3 tangentViewPos = TBN * playerpos.xyz;
        vec3 tangentFragPos = TBN * _worldpos.xyz;
        vec3 viewdir = tangentViewPos - tangentFragPos;
        
        texcoord = parallaxMapping(_texcoord, normalize(viewdir), nmap.b);
        nmap = texture2D(tex3, texcoord);
        normal = perturb_normal(normalWorld, normalize(playerpos.xyz - _worldpos.xyz), texcoord, nmap.xyz);
        */
        vec3 newNormal = perturb_normal(normal, -normalize(_eyedir), texcoord, nmap.xyz);
        float dst = max(abs(_worldpos.x - playerpos.x), abs(_worldpos.z - playerpos.z));
        const float blendEnd = 60.0;
        const float blendWidth = 10.0;
        normal = mix(newNormal, normal, min(1.0, max(0.0, (dst - (blendEnd - blendWidth)) / blendWidth)));
        normalAlpha = mix(nmap.a, 0.0, min(1.0, max(0.0, (dst - (blendEnd - blendWidth)) / blendWidth)));
        
        //normal = normalize(gl_NormalMatrix * normal.xyz);
    }
    #endif
    
    vec3 lightdir = normalize( _lightvec[0].xyz );
	float attenuation = _lightvec[0].w;
    //normal = normalize( gl_NormalMatrix * normal.xyz);
	vec4 ambient = gl_FrontLightProduct[0].ambient;

	//Dot product with light vector
	float ndotl = dot( normal, lightdir );
	vec4 diffuse = max( ndotl, 0.0 ) * (gl_FrontMaterial.diffuse * gl_LightSource[0].diffuse);
	
	float facing = ( ndotl > 0.0 ? 1.0 : 0.0 );
    vec3 halfvec = normalize( lightdir + _eyedir ); //For improved precision pre-normalize _eyedir since it is interpolated

    float ndoth = dot( halfvec, normal );
    vec4 specular = vec4( facing * pow( clamp( ndoth, 0.0, 1.0 ), clamp( gl_FrontMaterial.shininess, 8.0, 64.0 ) ) ) * gl_FrontLightProduct[0].diffuse * normalAlpha;
    
    vec4 color = vec4(1.0);
    
    float d = min(0.0, _worldpos.y * 5.0);
    
    //depth modifier
    color.xyz *= min(1.0, 1.0 / ((-d + 7.0) / 7.0));
    
    color.xyz *= 0.9 + ((snoise(vec3(_worldpos.x, 0.0, _worldpos.z) * 0.05) + 0.5) * 0.1);
	vec4 finalColor = (ambient + ( (diffuse + max( specular, vec4( 0.0 ) ))  * shadow )) * attenuation;

	for (int i=1; i<numlights; i++)
   	{	
   		lightdir = normalize( _lightvec[i].xyz );
   		attenuation = _lightvec[i].w;

   		ambient = gl_FrontLightProduct[i].ambient;

		//Dot product with light vector
		ndotl = dot( normal, lightdir );
		diffuse = max( ndotl, 0.0 ) * (gl_FrontMaterial.diffuse * gl_LightSource[i].diffuse);

	    facing = ( ndotl > 0.0 ? 1.0 : 0.0 );
        halfvec = normalize( lightdir + _eyedir );
        
        ndoth = dot( halfvec, normal );
        specular = vec4( facing * pow( clamp( ndoth, 0.0, 1.0 ), clamp( gl_FrontMaterial.shininess, 8.0, 64.0 ) ) ) * gl_FrontLightProduct[i].diffuse * normalAlpha;

        finalColor += ( ambient + diffuse + max( specular, vec4( 0.0 ) ) ) * attenuation;
	}

	//Add material emission and light model ambient (gl_FrontMaterial.emission + gl_FrontMaterial.ambient * gl_LightModel.ambient)
	finalColor += gl_FrontLightModelProduct.sceneColor;
	finalColor.w = 1.0;

	finalColor = clamp( 
    texture2D(tex0, _texcoord) * finalColor * color, 0.0, 1.0 );
	gl_FragColor = vec4( mix( _fog.xyz, finalColor.xyz, _fog.w ), finalColor.w);
}
