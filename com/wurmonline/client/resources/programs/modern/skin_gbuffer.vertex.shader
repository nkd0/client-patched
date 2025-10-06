#version 330
layout (location = 0) in vec3 Position; 
layout (location = 8) in vec2 TexCoord; 
layout (location = 2) in vec3 Normal;
layout (location = 3) in vec4 vColor;
layout (location = 1) in vec4 vWeight;
layout (location = 7) in vec4 vIndex;

uniform mat4 mvp;
uniform mat4 modelMatrix;
uniform vec4 bones[200];
uniform vec4 color;
uniform vec4 playerpos;

out vec2 _texcoord;
out vec3 _normal;
out vec3 _worldpos;
out vec4 _color;
out vec3 _viewpos;

void main()
{ 
    //Grab the dual quaternion transformation for all four influencing bones
    vec4 dq0N = bones[int(vIndex.x)*2];
    vec4 dq1N = bones[int(vIndex.y)*2];
    vec4 dq2N = bones[int(vIndex.z)*2];
    vec4 dq3N = bones[int(vIndex.w)*2];

    vec4 dq0D = bones[int(vIndex.x)*2+1];
    vec4 dq1D = bones[int(vIndex.y)*2+1];
    vec4 dq2D = bones[int(vIndex.z)*2+1];
    vec4 dq3D = bones[int(vIndex.w)*2+1];

    //Antipodality handling (per vertex)
    float
    fvar = sign( dot(dq0N,dq1N) ); dq1N *= fvar; dq1D *= fvar;
    fvar = sign( dot(dq0N,dq2N) ); dq2N *= fvar; dq2D *= fvar;
    fvar = sign( dot(dq0N,dq3N) ); dq3N *= fvar; dq3D *= fvar;

    //Blend quaternions (DLB - Dual Quaternion Linear Blending)
    //Not constant speed interpolation, but close enough
    dq0N = vWeight.x*dq0N;
    dq0N += vWeight.y*dq1N;
    dq0N += vWeight.z*dq2N;
    dq0N += vWeight.w*dq3N;

    dq0D = vWeight.x*dq0D;
    dq0D += vWeight.y*dq1D;
    dq0D += vWeight.z*dq2D;
    dq0D += vWeight.w*dq3D;

    fvar = length(dq0N);
    fvar = fvar > 0.0 ? 1.0 / fvar : 1.0;
    dq0N *= fvar;
    dq0D *= fvar;

    //Rotate vectors with blended dual quaternion transformation
    vec3 pos = Position.xyz + 2.0 * cross( dq0N.xyz, cross( dq0N.xyz, Position.xyz ) + dq0N.w * Position.xyz );
    vec3 norm = Normal.xyz + 2.0 * cross( dq0N.xyz, cross( dq0N.xyz, Normal.xyz ) + dq0N.w * Normal.xyz );

    //Translate position with blended dual quaternion transformation
    pos += 2.0 * ( dq0N.w * dq0D.xyz - dq0D.w * dq0N.xyz + cross( dq0N.xyz, dq0D.xyz ) );

    gl_Position = mvp * vec4(pos, 1.0);
    _color = color * vColor;
    _texcoord = TexCoord; 
    _normal = (modelMatrix * vec4(norm, 0.0)).xyz;
    _worldpos = (modelMatrix * vec4(pos, 1.0)).xyz;
    _viewpos = normalize(playerpos.xyz - _worldpos.xyz);
}