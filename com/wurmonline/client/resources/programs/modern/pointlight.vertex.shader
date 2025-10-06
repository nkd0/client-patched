#version 330
layout (location = 0) in vec3 Position;

#ifdef USE_INSTANCING
struct InstanceData
{
    mat4 mvp;
    vec4 lightPos;
    vec4 lightColor;
}; // 24 floats
layout(std140) uniform block0
{
    InstanceData instances[MAX_INSTANCES];
};
out vec4 lightPos;
out vec4 lightColor;
#else
uniform mat4 mvp;
#endif

void main()
{
    #ifdef USE_INSTANCING
    gl_Position = instances[gl_InstanceID].mvp * vec4(Position, 1.0);
    lightPos = instances[gl_InstanceID].lightPos;
    lightColor = instances[gl_InstanceID].lightColor;
    #else
    gl_Position = mvp * vec4(Position, 1.0);
    #endif
}
