uniform sampler2D tex0;
uniform sampler2D tex1;

uniform vec4 shadowparams;

varying vec2 _texcoord;
varying vec4 _worldpos;
varying vec4 _shadowmapcoord;
varying vec4 _fog;
varying vec4 _color;
varying vec4 _colorsec;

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

void main()
{
	//Sample shadow map
	vec2 shadowUV = (_shadowmapcoord.xy / _shadowmapcoord.w) * 0.5 + 0.5;
	vec4 shadowColor = texture2D( tex1, shadowUV.xy );
	float shadowDepth = min(length(shadowparams.xyz - _worldpos.xyz) * shadowparams.w, 1.0);
	float shadowFactor = chebyshevUpperBound( shadowDepth, shadowColor );

	vec2 uvFactor = (shadowUV.xy - 0.5) * 2.0;
	float uvDistSqr = dot(uvFactor, uvFactor);
	float fadeFactor = min(uvDistSqr, 1.0);
	float shadow = max(max(shadowFactor, fadeFactor * fadeFactor * fadeFactor), _shadowmapcoord.z);
    shadow = clamp(shadow, 0.0, 1.0);
    
    vec4 texColor = texture2D( tex0, _texcoord );
	vec4 finalColor = clamp( texColor * ((_color * shadow) + _colorsec), 0.0, 1.0 );

	gl_FragColor = vec4( mix( _fog.xyz, finalColor.xyz, _fog.w ), texColor.w );
}
