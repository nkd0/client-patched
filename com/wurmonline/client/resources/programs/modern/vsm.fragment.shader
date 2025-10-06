#version 330
in vec2 _texcoord;
in vec3 _viewpos;

layout (location = 0) out vec4 colorOut;

uniform sampler2D tex0; // texture
uniform vec4 fog;

uniform vec4 shadowparams;

vec2 ComputeMoments( float depth )
{
    // Compute first few moments of depth
    vec2 moments;
    moments.x = depth;
    moments.y = depth * depth;
    
    // Ajust the variance distribution to include the whole pixel if requested
    // NOTE: Disabled right now as a min variance clamp takes care of all problems
    // and doesn't risk screwy hardware derivatives.
    //float dx = ddx( depth );
    //float dy = ddy( depth );
    //float delta = 0.25 * ( dx*dx + dy*dy );
    // Perhaps clamp maximum Delta here
    //moments.y += delta;

    return moments;
}

void main()
{
    // 0.025 is depth bias to avoid selfshadowing acne
    float depth = ( length( _viewpos ) + 0.025 ) * shadowparams.w;

    vec2 moments = ComputeMoments( depth );

	vec4 texColor = texture(tex0, _texcoord);
	if (texColor.a < 0.5)
		discard;	
    colorOut = vec4( moments.x, moments.y, 0, 1 );
}
