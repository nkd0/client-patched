
varying vec2 texCoords;

void main()
{
	vec2 uv = texCoords;
    uv *= 1.0 - uv.yx; 
    float vig = uv.x * uv.y * 15.0;
    vig = pow(vig, 0.07); // Change this number for different vignette "strength"
    gl_FragColor = vec4(0, 0, 0, 1.0 - vig); 
}