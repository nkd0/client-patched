
uniform   vec4  bones[200]; //100 bones max

attribute vec4  vWeight;
attribute vec4  vIndex;

varying   vec2  _texcoord;
varying   vec4  _fog;
varying   vec3  _normal;
varying   vec4  _color;
varying   vec4  _worldpos;
varying   vec4  _shadowmapcoord;
varying   vec3  _eyedir;

uniform mat4 modelMatrix;
uniform mat4 shadowview;
uniform mat4 shadowproj;

uniform int numlights;

varying   vec4  _lightvec[MAX_LIGHTS];

void main()
{
	//Copy over texture coordinates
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
	vec3 pos = gl_Vertex.xyz + 2.0 * cross( dq0N.xyz, cross( dq0N.xyz, gl_Vertex.xyz ) + dq0N.w * gl_Vertex.xyz );
	vec3 norm = gl_Normal.xyz + 2.0 * cross( dq0N.xyz, cross( dq0N.xyz, gl_Normal.xyz ) + dq0N.w * gl_Normal.xyz );

	//Translate position with blended dual quaternion transformation
	pos += 2.0 * ( dq0N.w * dq0D.xyz - dq0D.w * dq0N.xyz + cross( dq0N.xyz, dq0D.xyz ) );

	//Transform normal into view space
	_normal = normalize( gl_NormalMatrix * norm.xyz );

	vec4 viewPos = gl_ModelViewMatrix * vec4( pos, 1.0 );
	_eyedir = normalize( -viewPos.xyz );

	for (int i=0; i<numlights; i++)
   	{	
   		vec3 lightdir = gl_LightSource[i].position.xyz - ( gl_LightSource[i].position.w != 0.0 ? viewPos.xyz : vec3( 0.0 ) );

   		float d = length( lightdir );
   		float attenuation = gl_LightSource[i].constantAttenuation + gl_LightSource[i].linearAttenuation * d + gl_LightSource[i].quadraticAttenuation * d * d;

		_lightvec[i].xyz = lightdir / d;
		_lightvec[i].w = min( gl_LightSource[i].position.w != 0.0 ? 1.0 / attenuation : 1.0, 1.0 );
	}

	//Exp fog
	fvar = clamp( exp2( -gl_Fog.density * abs(viewPos.z) * 1.442695 ), 0.0, 1.0 );

	_fog = vec4( gl_Fog.color.xyz, fvar );

	_color = gl_Color;

	_worldpos = modelMatrix * vec4( pos, 1.0 );
	_shadowmapcoord = shadowproj * (shadowview * _worldpos);

#ifdef USE_CLIP_VERTEX
	gl_ClipVertex = viewPos;
#endif
#ifdef USE_CLIP_DISTANCE
	gl_ClipDistance[0] = dot( viewPos, gl_ClipPlane[0] );
#endif

	gl_Position = gl_ModelViewProjectionMatrix * vec4( pos, 1.0 );
}

