#version 330
layout (location = 0) in vec3 Position; 
layout (location = 8) in vec2 TexCoord;

#ifdef USE_INSTANCING
struct InstanceData
{
    mat4 model;
    mat4 mvp;
    vec4 color;
}; // 36 floats

layout(std140) uniform block0
{
    InstanceData instances[MAX_INSTANCES];
};
#else
uniform mat4 mvp;
uniform mat4 modelMatrix;
#endif

uniform vec4 color;

uniform vec4 playerpos;

uniform vec4 shadowparams;

out vec2 _texcoord;
out vec3 _viewpos;

void main()
{
	vec4 pos = vec4(Position, 1.0);
	#ifdef USE_INSTANCING
	gl_Position = instances[gl_InstanceID].mvp * pos;
    vec4 worldpos = instances[gl_InstanceID].model * pos;
	#else
    gl_Position = mvp * pos;
    vec4 worldpos = modelMatrix * pos;
    #endif
    
    _texcoord = TexCoord;
    _viewpos = shadowparams.xyz - worldpos.xyz;
    
    
}