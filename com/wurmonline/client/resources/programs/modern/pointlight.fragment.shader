#version 330

out vec4 diffuseOut;

uniform sampler2D tex0; // diffuse
uniform sampler2D tex1; // normals
uniform sampler2D tex2; // depth
uniform sampler2D tex3; // sse map

#ifdef BATCH_LIGHTS
uniform vec4 lightsInfo[32];
uniform int numLight;
#elif defined USE_INSTANCING
in vec4 lightPos;
in vec4 lightColor;
#else
uniform vec4 lightInfo[2];
#endif

uniform vec4 playerpos;

uniform mat4 invProjView;

uniform vec2 resolution;

vec3 getWorldPos(float depth, vec2 texcoord)
{
    vec4 screenSpacePosition = vec4(texcoord * 2.0 - 1.0, depth * 2.0 - 1.0, 1);
    vec4 worldSpacePosition = invProjView  * screenSpacePosition;
    vec3 finalPosition = worldSpacePosition.xyz / worldSpacePosition.w;
    return finalPosition;
}

vec3 calcPointLight(vec4 lightPos, vec4 lightColor, vec3 worldPos, vec3 normal, float specularValue, float shininess, vec3 tex)
{
    vec3 lightdir = lightPos.xyz - worldPos.xyz;
    float d = length(lightdir);
    lightdir = lightdir / d;
    float attenuation = smoothstep(lightColor.a, 0.0, d);
    
    float ndotl = dot( normal, lightdir );
    float diffuse = max( ndotl, 0.0 );
    
    vec3 _eyedir = normalize(playerpos.xyz - worldPos.xyz);
    vec3 halfvec = normalize( lightdir + _eyedir );
    float ndoth = dot( halfvec, normal );
    float facing = ( ndotl > 0.0 ? 1.0 : 0.0 );
    float specular = facing * pow( clamp( ndoth, 0.0, 1.0 ), clamp( shininess * 128.0, 8.0, 64.0 ) ) * specularValue * 0.5;
    
    return diffuse * lightColor.xyz * tex.xyz * attenuation + lightColor.xyz * max(specular, 0.0) * attenuation;
}

void main()
{
    vec2 texcoord = (gl_FragCoord.xy) / resolution;
    vec4 tex = texture2D(tex0, texcoord);
    vec3 normal = texture2D(tex1, texcoord).xyz;
    vec3 sse = texture2D(tex3, texcoord).xyz;
    float depth = texture2D(tex2, texcoord).x;
    
    normal = normalize(normal);
    
    vec3 worldpos = getWorldPos(depth, texcoord);

    #ifdef BATCH_LIGHTS
    vec3 finalColor = vec3(0.0, 0.0, 0.0);
    for (int i = 0; i < numLight; i++)
    {
        finalColor += calcPointLight(lightsInfo[i * 2], lightsInfo[i * 2 + 1], worldpos, normal, sse.x, sse.y, tex.xyz);
    }
    #elif defined USE_INSTANCING
    vec3 finalColor = calcPointLight(lightPos, lightColor, worldpos, normal, sse.x, sse.y, tex.xyz);
    #else
    vec3 finalColor = calcPointLight(lightInfo[0], lightInfo[1], worldpos, normal, sse.x, sse.y, tex.xyz);
    #endif
    diffuseOut = vec4(finalColor, 0);
}
