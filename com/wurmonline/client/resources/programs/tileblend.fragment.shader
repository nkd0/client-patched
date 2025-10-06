uniform sampler2D tex0;
uniform sampler2D tex1;
uniform sampler2D tex2;
uniform sampler2D tex3;

uniform vec4 specularBottom;
uniform vec4 specularRange;

varying vec2 _texcoord;

varying vec4 _color;

void main()
{
	vec4 NW = texture2D(tex0, _texcoord);
	vec4 NE = texture2D(tex1, _texcoord);
	vec4 SW = texture2D(tex2, _texcoord);
	vec4 SE = texture2D(tex3, _texcoord);
	NW.a = NW.a * specularRange.x + specularBottom.x;
	NE.a = NE.a * specularRange.y + specularBottom.y;
    SW.a = SW.a * specularRange.z + specularBottom.z;
    SE.a = SE.a * specularRange.w + specularBottom.w;
    
	
	vec4 top = mix(NW, NE, clamp(_color.x, 0.0, 1.0));
	vec4 bottom = mix(SW, SE, clamp(_color.x, 0.0, 1.0));
	vec4 final = mix(top, bottom, clamp(_color.y, 0.0, 1.0));
	gl_FragColor = final;
}
