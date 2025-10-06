#version 330
layout (location = 0) in vec3 Position; 
layout (location = 8) in vec2 TexCoord; 
layout (location = 2) in vec3 Normal;
layout (location = 3) in vec4 vColor;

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
uniform vec4 color;
#endif

uniform mat4 shadowview;
uniform mat4 shadowproj;

out vec2 _texcoord; 
out vec3 _normal; 
out vec4 _worldpos;
out vec4 _color;
out vec4 _shadowmapcoord;

void main()
{
    vec4 pos = vec4(Position, 1.0);
	#ifdef USE_INSTANCING
	gl_Position = instances[gl_InstanceID].mvp * pos;
    _normal = normalize(instances[gl_InstanceID].model * vec4(Normal, 0.0)).xyz;
    _worldpos = (instances[gl_InstanceID].model * pos);
    _color = vec4(instances[gl_InstanceID].color.xyz, instances[gl_InstanceID].color.a);
	#else
    gl_Position = mvp * pos;
    _normal = normalize(modelMatrix * vec4(Normal, 0.0)).xyz;
    _worldpos = modelMatrix * pos;
    _color = color;
   	#endif

    _texcoord = TexCoord;
    
    _shadowmapcoord = shadowproj * (shadowview * _worldpos);
    
}