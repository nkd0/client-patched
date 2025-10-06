#version 330
in vec2 _texcoord;
in vec3 _normal;
in vec4 _worldpos;
in vec4 _shadowmapcoord;

layout (location = 0) out vec4 colorOut;

uniform sampler2D tex0; // background color
uniform sampler2D tex1; // background depth
uniform sampler2D tex2; // near water normalmap
uniform sampler2D tex3; // distant water normalmap
uniform sampler2D tex4; // foam texture
uniform sampler2D tex5; // shadow texture
uniform sampler2D tex6; // reflection texture

uniform mat4 shadowproj;
uniform mat4 shadowview;
uniform vec4 shadowparams;

uniform vec4 playerpos;

uniform vec4 resolution;

uniform vec4 texScale;
uniform vec4 backScale;

uniform vec4 sunLight[2];
uniform vec4 color;

uniform mat4 invProjView;
uniform vec4 time;
uniform vec4 waveFade;

#define WAVE_COUNT 4

uniform vec4 waveData0[WAVE_COUNT]; // x - direction x, y - direction y, z - amplitude, w - speed modifier

uniform vec4 fog;

uniform mat4 reflProj;

vec3 getWorldPos(float depth, vec2 texcoord)
{
    vec4 screenSpacePosition = vec4(texcoord * 2.0 - 1.0, depth * 2.0 - 1.0, 1);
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


/*
float wave(vec2 pos, float dist)
{
    float td = time.z;
    
    pos.xy /= texScale.y;
    float result = texScale.y * (0.05 * sin(pos.x + pos.y + td) + 0.1 * sin(pos.y - pos.x + td * 2.0));
   
    float startFade = waveFade.z;
    float endFade = waveFade.w;
    float blendRange = endFade - startFade;
    result = mix(result, 0.0, clamp((dist - startFade) / blendRange, 0.0, 1.0));
    return result;
}
*/

float wave(vec2 pos, float dist)
{
    float td = time.z;
    
    pos.xy /= texScale.y;
    float result = 0.0;
    for (int i = 0; i < WAVE_COUNT; i++)
    {
        float theta = dot(waveData0[i].xy, vec2(pos.x, pos.y));
        result += sin(theta * length(waveData0[i].xy) + td * waveData0[i].w) * waveData0[i].z;
    }
    
    float startFade = waveFade.z;
    float endFade = waveFade.w;
    float blendRange = endFade - startFade;
    result = mix(result, 0.0, clamp((dist - startFade) / blendRange, 0.0, 1.0));
    return result;
}

vec3 perturb_normal( vec3 N, vec3 V, vec2 texcoord, vec3 nmap )
{
    // assume N, the interpolated vertex normal and 
    // V, the view vector (vertex to eye)
    vec3 map = nmap;
    map = map * 255.0/127.0 - 128.0/127.0;
    map.z = sqrt( 1. - dot( map.xy, map.xy ) );
    
    vec3 Tp = vec3(1.0, 0.0, 0.0);
    vec3 B = cross(Tp, N);
    vec3 T = cross(N, B);
    mat3 TBN = mat3(normalize(T), normalize(B), normalize(N));
    
    return normalize( TBN * map );
}

vec3 perturb_normal_remapped( vec3 N, vec3 V, vec2 texcoord, vec3 map )
{
    // assume N, the interpolated vertex normal and 
    // V, the view vector (vertex to eye)
    vec3 Tp = vec3(1.0, 0.0, 0.0);
    vec3 B = cross(Tp, N);
    vec3 T = cross(N, B);
    mat3 TBN = mat3(normalize(T), normalize(B), normalize(N));
    
    return normalize( TBN * map );
}

// Function calculating fresnel term.
// - normal - normalized normal vector
// - eyeVec - normalized eye vector
float fresnelTerm(vec3 normal, vec3 eyeVec)
{
        float refractionStrength = 0.1;
        float R0 = 0.5;
        float angle = 1.0 - clamp(dot(normal, eyeVec), 0.0, 1.0);
        float fresnel = angle * angle;
        fresnel = fresnel * fresnel;
        fresnel = fresnel * angle;
        return clamp(fresnel * (1.0 - clamp(R0, 0.0, 1.0)) + R0 - refractionStrength, 0.0, 1.0);
}
void main() 
{
    vec3 normal = normalize(_normal);
    
    float dist = distance(_worldpos.xyz, playerpos.xyz);
    vec3 off = vec3(1.0, 1.0, 0.0) / 3.0;
    vec3 P = _worldpos.xzy;
    float hL = wave(P.xy - off.xz, dist);
    float hR = wave(P.xy + off.xz, dist);
    float hD = wave(P.xy - off.zy, dist);
    float hU = wave(P.xy + off.zy, dist);
    
    vec3 N;
    N.x = hL - hR;
    N.y = 2.0 / 3.0;
    N.z = hD - hU;
    N = normalize(N);
    
    vec2 mapCoords = (_worldpos.xz - vec2(sin(time.z), cos(-time.z)) * 0.1) * texScale.x;
    vec3 map0a = texture2D(tex2, mapCoords).xyz;
    mapCoords = _worldpos.xz * texScale.xx + waveData0[0].xy * time.z * 0.1;
    vec3 map0b = texture2D(tex2, mapCoords).xyz;
    
    
    vec3 map0 = mix(map0a, map0b, 0.5);
    
    
    mapCoords = _worldpos.xz * texScale.xx * 2.0 + waveData0[0].xy * time.z * 0.15;
    vec3 map1 = texture2D(tex3, mapCoords).xyz;
    map0 = mix(map0, map1, 0.4);
    
    
    map0 = map0 * 255.0/127.0 - 128.0/127.0;
    map0.z = sqrt( 1. - dot( map0.xy, map0.xy ) );
    vec3 nmap = map0;
    
    
    
    // second normalmap in the distance
    vec2 distCoords0 = _worldpos.xz * backScale.xx + time.zz * waveData0[0].xy * waveData0[0].w * 0.002;
    vec2 distCoords1 = _worldpos.xz * backScale.xx + time.zz * waveData0[1].xy * waveData0[1].w * 0.002;
    
    vec3 map2a = texture2D(tex3, distCoords0).xyz;
    map2a = map2a * 255.0/127.0 - 128.0/127.0;
    map2a.z = sqrt( 1. - dot( map2a.xy, map2a.xy ) );
    
    vec3 map2b = texture2D(tex3, distCoords1).xyz;
    map2b = map2b * 255.0/127.0 - 128.0/127.0;
    map2b.z = sqrt( 1. - dot( map2b.xy, map2b.xy ) );
    
    vec3 bNmap = mix(map2a, map2b, 0.5);
    bNmap.z += 4.0;
    bNmap = normalize(bNmap);
     
    float startFade = waveFade.z;
    float endFade = waveFade.w;
    float blendRange = endFade - startFade;
    nmap = mix(nmap, bNmap, clamp((dist - startFade) / blendRange, 0.15, 1.0));
    nmap = normalize(nmap);
    
    normal = perturb_normal_remapped(N, normalize(playerpos.xyz - _worldpos.xyz), mapCoords, nmap);
    
    vec3 shadowUV = (_shadowmapcoord.xyz / _shadowmapcoord.w) * 0.5 + 0.5;
    vec4 shadowColor = texture2D( tex5, shadowUV.xy );

    float shadowDepth = min(length(shadowparams.xyz - _worldpos.xyz) * shadowparams.w, 1.0);
    float shadow = chebyshevUpperBound( shadowDepth, shadowColor );
    shadow = clamp(shadow, 0.0, 1.0);
    
    vec4 colShore = vec4(1, 0, 0, 1);
    vec2 screenCoords = gl_FragCoord.xy / resolution.xy;
    float depth = texture2D(tex1, screenCoords).x;
    vec3 backPos = getWorldPos(depth, screenCoords);
    
    float shore = length(backPos.xyz - _worldpos.xyz) - 0.1;
    
    vec4 col = color;
    
    vec4 back = texture2D(tex0, screenCoords);
    colShore = back;
    
    vec4 lightvec = sunLight[0];
    vec4 lightcolor = sunLight[1];
    vec3 eyedir = normalize(playerpos.xyz - _worldpos.xyz);
    vec3 lightdir = lightvec.xyz;
    vec3 odir = lightdir;
    float d = length(lightdir);
    float attenuation = 1.0;
    lightdir = lightdir / d;
    //Dot product with light vector
    float ndotl = dot( normal, lightdir );
    vec3 halfvec = normalize( lightdir + eyedir ); //For improved precision pre-normalize _eyedir since it is interpolated

    float ndoth = dot( halfvec, normal );
    float facing = ( ndotl > 0.0 ? 1.0 : 0.0 );
    vec4 specular = vec4(pow(max(dot(halfvec, normal), 0.0), 750.0 * 0.3) * 1.0) * lightcolor;
    
    
    specular *= shadow;
    float fresnel = fresnelTerm(normal, eyedir);
    fresnel *= fresnel;
    fresnel = max(fresnel, 0.3);

    float shininess = 0.7;
    
    vec4 diffuse = vec4(max( ndotl, 0.0 ));
        
    vec4 ambient = vec4(0.2, 0.2, 1.0, 1.0);
    
    float refractionScale = 0.03;
    screenCoords.xy += refractionScale * normal.xz;
    vec4 refraction = texture2D(tex0, screenCoords);
    if (gl_FragCoord.z >= texture2D(tex1, screenCoords).r)
        refraction = back;
        
    vec4 depthColor = vec4(0.0, 0.5, 0.70, 1.0) * 0.03;
    
    refraction = mix(refraction, depthColor, clamp((-backPos.y * 0.06), 0.0, 1.0));
    
    float displace = 0.1;
    vec4 reflcoord = reflProj * _worldpos;
    vec3 projUV = (reflcoord.xyz / reflcoord.w) * 0.5 + 0.5;
    projUV.x += displace * normal.x;
    projUV.y += displace * normal.z;
    vec4 reflect = texture2D(tex6, projUV.xy) + specular * 4.0;
    col = mix(refraction, reflect, fresnel);
    
    // Foam
    vec2 foamCoords =  _worldpos.xz * texScale.z + waveData0[0].xy * time.zz * 0.2;
    vec4 foamTex = texture2D(tex4, foamCoords);
    
    vec4 foamShore = col + foamTex * foamTex.a * texScale.w * diffuse;
    col += foamShore * (1.0 - clamp(-backPos.y * 0.5, 0.0, 1.0)) * 0.2;
    
    float shadowM = 0.7;
    col = col * max(shadow, shadowM);
    
    // Soft water edges
    col = mix(back, col, clamp(shore * 5.0, 0.0, 1.0));
    
    vec4 finalColor = col;
    
    float fogFactor = 1.0 / exp(fog.w * length(playerpos.xyz - _worldpos.xyz));
    fogFactor = clamp((1.0 - fogFactor), 0.0, 1.0);
    fogFactor *= 1.0 - back.a;
    finalColor.xyz = mix(finalColor.xyz, fog.xyz, fogFactor);
    
    colorOut = vec4(finalColor.xyz, 1);
}