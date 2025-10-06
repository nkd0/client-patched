uniform sampler2D tex0;
uniform vec4 shadowparams;

//centroid varying vec4 _viewpos;
varying vec4 _viewpos;
varying vec2 _texcoord;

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
    vec4 texcolor = texture2D( tex0, _texcoord.xy );

    // 0.025 is depth bias to avoid selfshadowing acne
    float depth = ( length( _viewpos.xyz ) + 0.025 ) * shadowparams.w;

    vec2 moments = ComputeMoments( depth );

    gl_FragColor = vec4( moments.x, moments.y, 0, texcolor.a );
}
