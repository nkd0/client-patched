
varying vec4 _viewpos;

void main()
{
    _viewpos    = ( gl_ModelViewMatrix * gl_Vertex );
    gl_Position = ( gl_ModelViewProjectionMatrix * gl_Vertex );
}
