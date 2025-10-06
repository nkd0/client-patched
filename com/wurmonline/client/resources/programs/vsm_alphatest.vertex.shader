
varying vec4 _viewpos;
varying vec2 _texcoord;

void main()
{
	_texcoord = gl_MultiTexCoord0.xy;
    _viewpos    = ( gl_ModelViewMatrix * gl_Vertex );
    gl_Position = ( gl_ModelViewProjectionMatrix * gl_Vertex );
}
