#version 330
layout (location = 0) in vec3 Position; 
layout (location = 8) in vec2 TexCoord; 
layout (location = 2) in vec3 Normal;
layout (location = 3) in vec3 vColor;

#ifdef USE_INSTANCING
struct InstanceData
{
    mat4 model;
    mat4 mvp;
    vec4 color;
    vec4 materialColor;
    vec4 secondaryColor;
}; // 44 floats

layout(std140) uniform block0
{
    InstanceData instances[MAX_INSTANCES];
}; //
#else
uniform mat4 mvp;
uniform mat4 modelMatrix;
uniform vec4 color;
#endif

uniform vec4 playerpos;

out vec2 _texcoord; 
out vec3 _normal; 
out vec3 _worldpos;
out vec3 _viewpos;
out vec4 _color;

#ifdef USE_INSTANCING
out vec4 _materialColor;
out vec4 _secondaryColor;
#endif

void main()
{
    #ifdef USE_INSTANCING
    gl_Position = instances[gl_InstanceID].mvp * vec4(Position, 1.0);
    _normal = (instances[gl_InstanceID].model * vec4(Normal, 0.0)).xyz;
    _worldpos = (instances[gl_InstanceID].model * vec4(Position, 1.0)).xyz;
    _color = vec4(instances[gl_InstanceID].color.xyz * vColor.xyz, instances[gl_InstanceID].color.a);
    _materialColor = instances[gl_InstanceID].materialColor;
    _secondaryColor = instances[gl_InstanceID].secondaryColor;
    #else
    gl_Position = mvp * vec4(Position, 1.0);
    _normal = (modelMatrix * vec4(Normal, 0.0)).xyz;
    _worldpos = (modelMatrix * vec4(Position, 1.0)).xyz;
    _color = vec4(color.xyz * vColor.xyz, color.a);
    #endif
    _texcoord = TexCoord; 
    _viewpos = normalize(playerpos.xyz - _worldpos.xyz);
}