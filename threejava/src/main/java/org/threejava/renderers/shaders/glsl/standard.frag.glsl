uniform vec3 color;
uniform sampler2D map;
uniform vec3 emissive;
uniform float metalness;
uniform float roughness;
uniform vec3 lightPosition;
varying vec3 vNormal;
varying vec2 vUv;
varying vec3 vViewPosition;
void main() {
    vec4 texColor = texture2D(map, vUv);
    vec3 normal = normalize(vNormal);
    vec3 lightDirection = normalize(lightPosition - vViewPosition);
    vec3 viewDirection = normalize(-vViewPosition);
    // 简化的PBR计算
    vec3 finalColor = color * texColor.rgb + emissive;
    gl_FragColor = vec4(finalColor, 1.0);
}