uniform vec3 color;
uniform sampler2D map;
varying vec2 vUv;
void main() {
    vec4 texColor = texture2D(map, vUv);
    gl_FragColor = texColor * vec4(color, 1.0);
}