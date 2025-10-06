#version 110
varying vec2 _texcoord;
void main()
{
    gl_Position = ftransform();
    _texcoord = gl_MultiTexCoord0.xy;
}
