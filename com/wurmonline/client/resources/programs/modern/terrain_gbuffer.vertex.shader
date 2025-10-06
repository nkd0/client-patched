#version 330
layout (location = 0) in vec3 Position; 
layout (location = 8) in vec2 TexCoord; 
layout (location = 2) in vec3 Normal;
layout (location = 3) in vec3 vColor;

uniform mat4 mvp;
uniform mat4 modelMatrix;
uniform vec4 color;

out vec2 _texcoord; 
out vec3 _normal; 
out vec3 _worldpos; 
out vec4 _color;

void main()
{
    _worldpos = Position;
    float distortEnd = 60.0;
    float distortBlend = 10.0;
    float noiseWidth = 0.3;
    
    // don't displace near water to avoid ugly lod transitions
    float depthMod = max(0.0, min(1.0, (_worldpos.y) * 2.0f));

    float ns = vColor.r - 0.5;

    _worldpos.y += ns * depthMod; //mix(0.0, ns, ns * depthMod);


    gl_Position = mvp * vec4(_worldpos, 1.0);
    _texcoord = TexCoord; 
    _normal = (modelMatrix * vec4(Normal, 0.0)).xyz;
    //_worldpos = (modelMatrix * vec4(Position, 1.0)).xyz;
    _color = color;
}