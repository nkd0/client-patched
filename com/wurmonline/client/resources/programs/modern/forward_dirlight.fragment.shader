#version 330
in vec2 _texcoord;
in vec4 _worldpos;
in vec4 _color;
in vec3 _normal;

uniform vec4 playerpos;

layout (location = 0) out vec4 colorOut;

uniform sampler2D tex0; // texture

uniform vec4 sunLight[5];

void main() 
{
	#ifdef PLANE_REFLECTION
	if (_worldpos.y < 0)
		discard;
	#endif
	vec4 col = texture(tex0, _texcoord) * _color;
	
	if (col.a < 0.8)
		discard;
	
	vec4 lightvec = sunLight[0];
    vec4 lightColor = sunLight[1];
    vec3 lightdir = lightvec.xyz;
    vec3 odir = lightdir;
    float d = length(lightdir);
    float attenuation = 1.0;
    lightdir = lightdir / d;
    //Dot product with light vector
    float ndotl = dot( _normal, lightdir );

    vec4 diffuse = vec4(max( ndotl, 0.0 ));
    vec4 ambient = vec4(sunLight[2].xyz, 1.0);
    
    vec4 finalColor = (diffuse) * lightColor + ambient;
    finalColor *= col * _color;
    
    vec4 fog = sunLight[4];
    float fogFactor = 1.0 / exp(fog.w * length(playerpos.xyz - _worldpos.xyz));
    fogFactor = clamp((1.0 - fogFactor) * (1.0 - 0.0), 0.0, 1.0);
    finalColor.xyz = mix(finalColor.xyz, fog.xyz, fogFactor);
    finalColor.a = mix (finalColor.a, 0.0, fogFactor);
	
    colorOut = finalColor;
}