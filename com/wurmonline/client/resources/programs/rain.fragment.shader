
uniform sampler2D tex0;
uniform sampler2D tex1;

varying vec2 _texcoord;
varying vec4 _mapcoord;
varying vec4 _worldpos;
varying vec4 _color;
varying vec4 _fog;

void main()
{
	vec3 coordDW = _mapcoord.xyz / _mapcoord.w;

    float distanceFromLight = texture2D(tex1, coordDW.xy).r;

    float a = 1.0;
	if(coordDW.x > 0.0 && coordDW.x < 1.0 && coordDW.y > 0.0 && coordDW.y < 1.0 && distanceFromLight < coordDW.z)
		a = 0.0;

	vec4 texColor = texture2D(tex0, _texcoord);
	gl_FragColor = clamp(vec4(mix( _fog.xyz, texColor.xyz * _color.xyz, _fog.w), texColor.w * _color.w), 0.0, 1.0) * a;
}
