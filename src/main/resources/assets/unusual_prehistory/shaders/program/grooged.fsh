#version 150

uniform sampler2D DiffuseSampler;
uniform vec2 OutSize;
uniform float Time;
uniform float Strength;

in vec2 texCoord;
out vec4 fragColor;

vec2 rotatePoint(vec2 point, float angle) {
    float sine = sin(angle);
    float cosine = cos(angle);
    return vec2(
        point.x * cosine - point.y * sine,
        point.x * sine + point.y * cosine
    );
}

void main() {
    float strength = clamp(Strength, 0.0, 1.15);
    vec2 aspect = vec2(OutSize.x / max(OutSize.y, 1.0), 1.0);
    vec2 center = vec2(0.5);
    center += vec2(
        sin(Time * 0.23) * 0.035,
        cos(Time * 0.19) * 0.026
    ) * strength;

    vec2 offset = (texCoord - center) * aspect;
    float radius = length(offset);
    float safeRadius = max(radius, 0.001);
    vec2 radial = offset / safeRadius;

    float swirl = strength * (0.105 / (radius + 0.045));
    swirl *= 1.0 - smoothstep(0.22, 0.78, radius);
    swirl *= 0.82 + 0.18 * sin(Time * 0.31);

    vec2 rotated = rotatePoint(offset, swirl);
    float lensPull = strength * 0.075 / (radius * radius + 0.055);
    vec2 warped = rotated * (1.0 + lensPull);
    vec2 warpedUv = center + warped / aspect;

    vec2 chromatic = radial / aspect * (strength * 0.0038 / (radius + 0.07));
    vec2 redUv = clamp(warpedUv + chromatic, vec2(0.002), vec2(0.998));
    vec2 greenUv = clamp(warpedUv, vec2(0.002), vec2(0.998));
    vec2 blueUv = clamp(warpedUv - chromatic, vec2(0.002), vec2(0.998));

    vec4 baseColor = texture(DiffuseSampler, greenUv);
    vec3 color = vec3(
        texture(DiffuseSampler, redUv).r,
        baseColor.g,
        texture(DiffuseSampler, blueUv).b
    );

    float ring = 1.0 - smoothstep(0.0, 0.022, abs(radius - 0.165));
    color *= 1.0 - ring * 0.34 * strength;

    float vignette = smoothstep(0.46, 0.98, radius);
    color *= 1.0 - vignette * 0.28 * strength;

    float pulse = 0.5 + 0.5 * sin(Time * 0.41);
    color.r += pulse * strength * 0.018;
    color.b += (1.0 - pulse) * strength * 0.028;

    fragColor = vec4(color, baseColor.a);
}