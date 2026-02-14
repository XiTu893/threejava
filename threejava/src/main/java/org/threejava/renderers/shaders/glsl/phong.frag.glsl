uniform vec3 color;
uniform sampler2D map;
uniform vec3 ambient;
uniform vec3 diffuse;
uniform vec3 specular;
uniform float shininess;
uniform vec3 lightPosition;
varying vec3 vNormal;
varying vec2 vUv;
varying vec3 vViewPosition;
void main() {
    vec4 texColor = texture2D(map, vUv);
    vec3 normal = normalize(vNormal);
    vec3 lightDirection = normalize(lightPosition - vViewPosition);
    vec3 viewDirection = normalize(-vViewPosition);
    vec3 reflectDirection = reflect(-lightDirection, normal);
    float diff = max(dot(normal, lightDirection), 0.0);
    float spec = pow(max(dot(viewDirection, reflectDirection), 0.0), shininess);
    vec3 finalColor = ambient + diff * diffuse + spec * specular;
    gl_FragColor = texColor * vec4(color * finalColor, 1.0);
}