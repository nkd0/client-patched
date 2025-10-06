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

out vec2 _texcoord; 
out vec3 _normal; 
out vec4 _worldpos;
out vec4 _color;
out float _distance;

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
	dsign = sign( dot(dq0N,dq1N) ); dq1N *= dsign; dq1D *= dsign;
	dsign = sign( dot(dq0N,dq2N) ); dq2N *= dsign; dq2D *= dsign;
	dsign = sign( dot(dq0N,dq3N) ); dq3N *= dsign; dq3D *= dsign;

	//Blend quaternions (DLB - Dual Quaternion Linear Blending)
	//Not constant speed interpolation, but close enough
	vec4 blendDQN = vWeight.x*dq0N;
	blendDQN += vWeight.y*dq1N;
	blendDQN += vWeight.z*dq2N;
	blendDQN += vWeight.w*dq3N;

	vec4 blendDQD = vWeight.x*dq0D;
	blendDQD += vWeight.y*dq1D;
	blendDQD += vWeight.z*dq2D;
	blendDQD += vWeight.w*dq3D;
					
	float len = length(blendDQN);
	float invlen = len > 0.0 ? 1.0 / len : 1.0;
	blendDQN *= invlen;
	blendDQD *= invlen;

    //Rotate vectors with blended dual quaternion transformation
    vec3 pos = Position.xyz + 2.0 * cross( blendDQN.xyz, cross( blendDQN.xyz, Position.xyz ) + blendDQN.w * Position.xyz );
    
	//Translate position with blended dual quaternion transformation
	pos += 2.0 * ( blendDQN.w * blendDQD.xyz - blendDQD.w * blendDQN.xyz + cross( blendDQN.xyz, blendDQD.xyz ) );
    
	vec4 ppos = vec4(pos, 1.0);
    _texcoord = TexCoord;
    _color = color * vColor;
    _worldpos = modelMatrix * ppos;
    
    gl_Position = mvp * ppos;
    _distance = length(gl_Position.xyz);
}