uniform   vec4  bones[200]; //100 bones max

attribute vec4  vWeight;
attribute vec4  vIndex;

varying vec4 _viewpos;
varying vec2 _texcoord;

void main()
{
	_texcoord = gl_MultiTexCoord0.xy;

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
	vec3 pos = gl_Vertex.xyz + 2.0 * cross( blendDQN.xyz, cross( blendDQN.xyz, gl_Vertex.xyz ) + blendDQN.w * gl_Vertex.xyz );

	//Translate position with blended dual quaternion transformation
	pos += 2.0 * ( blendDQN.w * blendDQD.xyz - blendDQD.w * blendDQN.xyz + cross( blendDQN.xyz, blendDQD.xyz ) );

    _viewpos    = gl_ModelViewMatrix * vec4( pos.xyz, 1.0 );
    gl_Position = gl_ModelViewProjectionMatrix * vec4( pos.xyz, 1.0 );
}
