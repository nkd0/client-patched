#version 330

out vec4 diffuseOut; 

uniform sampler2D tex0; // diffuse
uniform sampler2D tex1; // normals
uniform sampler2D tex2; // depth
uniform sampler2D tex3; // sse map
uniform sampler2D tex4; // shadow map
uniform sampler2D tex5; // ssao map
uniform sampler2D tex6; // occlusion map

in vec2 _texcoord;

uniform vec4 sunLight[4];
uniform vec4 playerpos;

uniform mat4 invProjView;

uniform mat4 shadowproj;
uniform mat4 shadowview;
uniform vec4 shadowparams;

uniform mat4 skyProjView;

vec3 getWorldPos(float depth)
{
    vec4 screenSpacePosition = vec4(_texcoord * 2.0 - 1.0, depth * 2.0 - 1.0, 1);
    vec4 worldSpacePosition = invProjView  * screenSpacePosition;
    vec3 finalPosition = worldSpacePosition.xyz / worldSpacePosition.w;
    return finalPosition;
}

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
    vec4 tex = texture2D(tex0, _texcoord).xyzw;
    vec3 normal = texture2D(tex1, _texcoord).xyz;
    vec3 sse = texture2D(tex3, _texcoord).xyz;
    float depth = texture2D(tex2, _texcoord).x;
    
    float specularValue = sse.r;
    float shininess = sse.g;
    float emissive = sse.b;
    
    float ambientocclusion = texture2D(tex5, _texcoord).x;

    vec3 worldpos = getWorldPos(depth);

    vec4 _mapcoord = (skyProjView) * vec4(worldpos.xyz, 1.0);
    _mapcoord.xyz = (_mapcoord.xyz * 0.5 + 0.5) / _mapcoord.w;
    
    float caveOcc = 0.0;
    if (_mapcoord.x > 0.02 && _mapcoord.x < 0.98 && _mapcoord.y > 0.02 && _mapcoord.y < 0.98 && _mapcoord.z < 0.95 && _mapcoord.z > 0.05)
    {
        float caveTex = texture2D(tex6, _mapcoord.xy).r;
        caveOcc = clamp(( _mapcoord.z - caveTex) * 80.0, 0.0, 1.0);
    }
    vec4 shadowmapcoord = shadowproj * (shadowview * vec4(worldpos, 1));

    vec3 shadowUV = (shadowmapcoord.xyz / shadowmapcoord.w) * 0.5 + 0.5;
    vec4 shadowColor = texture2D( tex4, shadowUV.xy );

    float shadowDepth = min(length(shadowparams.xyz - worldpos.xyz) * shadowparams.w, 1.0);
    float shadow = chebyshevUpperBound(shadowDepth, shadowColor );
    shadow = clamp(shadow, 0.0, 1.0);
  
    vec4 lightvec = sunLight[0];
    vec4 lightcolor = sunLight[1];
    vec3 _eyedir = normalize(playerpos.xyz - worldpos.xyz);
    vec3 lightdir = lightvec.xyz;
    vec3 odir = lightdir;
    float d = length(lightdir);
    float attenuation = 1.0;
    lightdir = lightdir / d;
    //Dot product with light vector
    float ndotl = dot( normal, lightdir );
    vec3 halfvec = normalize( lightdir + _eyedir ); //For improved precision pre-normalize _eyedir since it is interpolated

    float ndoth = dot( halfvec, normal );
    float facing = ( ndotl > 0.0 ? 1.0 : 0.0 );
    vec4 specular = vec4( facing * pow( clamp( ndoth, 0.0, 1.0 ), clamp( shininess * 128.0, 8.0, 64.0 ) )  * specularValue);

    vec4 diffuse = vec4(max( ndotl, 0.0 ));
    vec3 ambient = sunLight[2].xyz;
    vec3 caveAmbient = sunLight[3].xyz * tex.xyz;
    
    vec3 finalColor = (diffuse.xyz * lightcolor.xyz) * shadow + ambient;
    finalColor.xyz *= tex.xyz;
    finalColor.xyz += specular.xyz * lightcolor.xyz * shadow * 0.5;
    finalColor.xyz = mix(finalColor, caveAmbient, caveOcc);
    finalColor.xyz += vec3(emissive) * tex.xyz;
   
    diffuseOut = vec4(finalColor.xyz * ambientocclusion, caveOcc);
}
