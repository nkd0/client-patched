
uniform sampler2D tex0;
uniform sampler2D tex1;
uniform sampler2D tex2;
uniform sampler2D tex3;

uniform vec4 shadowparams;

varying vec2 _texcoord;
varying vec4 _worldpos;
varying vec4 _shadowmapcoord;
varying vec4 _fog;
varying vec3 _normal;
varying vec4 _color;
varying vec3 _eyedir;

uniform vec4 secondarycolor;
uniform vec4 materialcolor;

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
#ifdef USE_NORMAL_MAPS
// http://www.thetenthplanet.de/archives/1180
mat3 cotangent_frame(vec3 N, vec3 p, vec2 uv)
{
	// get edge vectors of the pixel triangle
	vec3 dp1 = dFdx( p );
	vec3 dp2 = dFdy( p );
	vec2 duv1 = dFdx( uv );
	vec2 duv2 = dFdy( uv );
 
	// solve the linear system
	vec3 dp2perp = cross( dp2, N );
	vec3 dp1perp = cross( N, dp1 );
	vec3 T = dp2perp * duv1.x + dp1perp * duv2.x;
	vec3 B = dp2perp * duv1.y + dp1perp * duv2.y;
 
	// construct a scale-invariant frame 
	float invmax = inversesqrt( max( dot(T,T), dot(B,B) ) );
	return mat3( T * invmax, B * invmax, N );
}

vec3 perturb_normal( vec3 N, vec3 V, vec2 texcoord, vec3 nmap )
{
	// assume N, the interpolated vertex normal and 
	// V, the view vector (vertex to eye)
	vec3 map = nmap;
	
	map = map * 255.0/127.0 - 128.0/127.0;
    map.z = sqrt( 1. - dot( map.xy, map.xy ) );
	mat3 TBN = cotangent_frame( N, -V, texcoord );
	return normalize( TBN * map );
}
#endif
void main()
{
	//Sample shadow map
	vec3 shadowUV = (_shadowmapcoord.xyz / _shadowmapcoord.w) * 0.5 + 0.5;
	vec4 shadowColor = texture2D( tex1, shadowUV.xy );

	float shadowDepth = min(length(shadowparams.xyz - _worldpos.xyz) * shadowparams.w, 1.0);
    float shadow = chebyshevUpperBound( shadowDepth, shadowColor );
	shadow = clamp(shadow, 0.0, 1.0);

	vec3 normal = normalize( _normal );
	float shininessModifier = 1.0;
	#ifdef USE_NORMAL_MAPS
	if (normalmap > 0)
	{
		vec4 nmap = texture2D(tex3, _texcoord);
		shininessModifier = nmap.w;
		normal = perturb_normal(normal, _eyedir, _texcoord, nmap.xyz);
	}
	#endif
	vec3 lightdir = normalize( _lightvec[0].xyz );
	float attenuation = _lightvec[0].w;

	vec4 ambient = gl_FrontLightProduct[0].ambient;

	//Dot product with light vector
	float ndotl = dot( normal, lightdir );
	vec4 diffuse = max( ndotl, 0.0 ) * gl_FrontLightProduct[0].diffuse;

	float facing = ( ndotl > 0.0 ? 1.0 : 0.0 );
	vec3 halfvec = normalize( lightdir + _eyedir ); //For improved precision pre-normalize _eyedir since it is interpolated

	float ndoth = dot( halfvec, normal );
	vec4 specular = vec4( facing * pow( clamp( ndoth, 0.0, 1.0 ), clamp( gl_FrontMaterial.shininess, 8.0, 64.0 ) ) ) * gl_FrontLightProduct[0].specular;
	specular *= shininessModifier;
	vec4 finalColor = ( ambient + ( diffuse + max( specular, vec4( 0.0 ) ) ) * shadow ) * attenuation;

	for (int i=1; i<numlights; i++)
   	{	
   		lightdir = normalize( _lightvec[i].xyz );
   		attenuation = _lightvec[i].w;

		ambient = gl_FrontLightProduct[i].ambient;

		//Dot product with light vector
		ndotl = dot( normal, lightdir );
		diffuse = max( ndotl, 0.0 ) * gl_FrontLightProduct[i].diffuse;

		facing = ( ndotl > 0.0 ? 1.0 : 0.0 );
		halfvec = normalize( lightdir + _eyedir ); //For improved precision pre-normalize _eyedir since it is interpolated

		ndoth = dot( halfvec, normal );
		specular = vec4( facing * pow( clamp( ndoth, 0.0, 1.0 ), clamp( gl_FrontMaterial.shininess, 8.0, 64.0 ) ) ) * gl_FrontLightProduct[i].specular;
		specular *= shininessModifier;
		finalColor += ( ambient + diffuse + max( specular, vec4( 0.0 ) ) ) * attenuation;
	}

	//Add material emission and light model ambient (gl_FrontMaterial.emission + gl_FrontMaterial.ambient * gl_LightModel.ambient)
	finalColor += gl_FrontLightModelProduct.sceneColor;
	finalColor.w = 1.0;
	
	vec4 texC = texture2D(tex0, _texcoord);
	
	vec4 mask = texture2D(tex2, _texcoord);
	vec4 recolored = texC * materialcolor;
	vec4 finalTex = mix(texC, recolored, mask.g);
	
    vec4 actualColor = mix(vec4(1.0), _color, mask.r);
    actualColor = mix(actualColor, secondarycolor, mask.b);

	finalColor = clamp( finalTex * finalColor * actualColor, 0.0, 1.0 );

	gl_FragColor = vec4( mix( _fog.xyz, finalColor.xyz, _fog.w ), finalColor.w);
}

