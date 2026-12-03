#version 150

uniform sampler2D DiffuseSampler;
uniform vec2 OutSize;
uniform float Time;
uniform float Strength;
uniform float Mode;

in vec2 texCoord;
out vec4 fragColor;

vec2 rotatePoint(vec2 point, float angle) {
    float sine = sin(angle);
    float cosine = cos(angle);
    return vec2(point.x * cosine - point.y * sine,
                point.x * sine + point.y * cosine);
}

vec2 gravityLens(vec2 uv, vec2 center, float time, float strength) {
    vec2 aspect = vec2(OutSize.x / max(OutSize.y, 1.0), 1.0);
    vec2 p = (uv - center) * aspect;
    float radius = max(length(p), 0.001);
    vec2 radial = p / radius;
    float field = 1.0 - smoothstep(0.05, 0.82, radius);
    float twist = strength * field * (0.21 / (radius + 0.055));
    vec2 bent = rotatePoint(p, twist);
    float pull = strength * field * (0.105 / (radius * radius + 0.045));
    bent *= 1.0 + pull;
    bent += radial * sin(radius * 40.0 - time * 1.4) * 0.0025 * strength;
    return center + bent / aspect;
}

vec2 ribbonTear(vec2 uv, float time, float strength) {
    float bandsA = 1.0 - smoothstep(0.012, 0.075,
            abs(sin(uv.y * 14.0 + time * 0.19)));
    float bandsB = 1.0 - smoothstep(0.008, 0.045,
            abs(sin(uv.y * 5.0 - time * 0.11 + 1.7)));
    float tear = sin(uv.y * 115.0 + time * 2.2) * 0.012
            + sin(uv.y * 37.0 - time * 1.1) * 0.009;
    tear *= bandsA * 0.72 + bandsB * 0.45 + 0.12;
    float vertical = sin(uv.x * 9.0 + time * 0.65) * 0.003;
    return uv + vec2(tear, vertical) * strength;
}

vec2 vortexFold(vec2 uv, vec2 center, float time, float strength) {
    vec2 aspect = vec2(OutSize.x / max(OutSize.y, 1.0), 1.0);
    vec2 p = (uv - center) * aspect;
    float radius = max(length(p), 0.001);
    float angle = atan(p.y, p.x);
    float influence = 1.0 - smoothstep(0.08, 0.78, radius);
    angle += sin(time * 0.31 + radius * 9.0) * strength * 0.16 * influence;
    angle += strength * 0.42 / (radius + 0.12) * influence;
    float folded = mod(angle + 3.14159265, 1.5707963) - 0.7853981;
    float foldMix = smoothstep(0.16, 0.58, influence) * strength * 0.42;
    angle = mix(angle, folded, foldMix);
    vec2 warped = vec2(cos(angle), sin(angle)) * radius;
    warped *= 1.0 + influence * strength * 0.075;
    return center + warped / aspect;
}

vec2 waveReality(vec2 uv, float time, float strength) {
    float xWave = sin(uv.y * 18.0 + time * 0.72)
            + 0.45 * sin(uv.y * 43.0 - time * 0.39);
    float yWave = cos(uv.x * 13.0 - time * 0.57)
            + 0.35 * cos(uv.x * 31.0 + time * 0.48);
    float seam = 1.0 - smoothstep(0.02, 0.20,
            abs(sin(uv.y * 9.0 + time * 0.08)));
    return uv + vec2(xWave * 0.006, yWave * 0.004) * strength * (0.24 + seam);
}

vec2 applyMode(vec2 uv, vec2 center, float mode, float time, float strength) {
    if (mode < 0.5) return gravityLens(uv, center, time, strength);
    if (mode < 1.5) return ribbonTear(uv, time, strength);
    if (mode < 2.5) return vortexFold(uv, center, time, strength);
    return waveReality(uv, time, strength);
}

void main() {
    float strength = clamp(Strength, 0.0, 1.15);
    float time = Time;
    vec2 aspect = vec2(OutSize.x / max(OutSize.y, 1.0), 1.0);

    vec2 center = vec2(0.5);
    center += vec2(sin(time * 0.19) * 0.075,
                   cos(time * 0.14) * 0.052) * strength;
    vec2 secondaryCenter = vec2(0.5)
            + vec2(cos(time * 0.11 + 2.1) * 0.24,
                   sin(time * 0.16 + 0.8) * 0.17);

    float modeIndex = mod(floor(Mode), 4.0);
    float nextMode = mod(modeIndex + 1.0, 4.0);
    float modeBlend = smoothstep(0.66, 0.94, fract(Mode));
    vec2 firstWarp = applyMode(texCoord, center, modeIndex, time, strength);
    vec2 secondWarp = applyMode(texCoord, secondaryCenter, nextMode, time + 3.0, strength);
    vec2 warpedUv = mix(firstWarp, secondWarp, modeBlend * 0.58);

    vec2 p = (texCoord - center) * aspect;
    float radius = length(p);
    vec2 radial = p / max(radius, 0.001);
    float secondaryRipple = sin(length((texCoord - secondaryCenter) * aspect) * 54.0 - time * 1.7);
    warpedUv += radial / aspect * secondaryRipple * strength * 0.0018;

    float chromaticAmount = strength * (0.0024 + 0.0022 * abs(sin(time * 0.23)));
    vec2 chromatic = radial / aspect * chromaticAmount;
    vec2 redUv = clamp(warpedUv + chromatic, vec2(0.002), vec2(0.998));
    vec2 greenUv = clamp(warpedUv, vec2(0.002), vec2(0.998));
    vec2 blueUv = clamp(warpedUv - chromatic, vec2(0.002), vec2(0.998));

    vec4 baseColor = texture(DiffuseSampler, greenUv);
    vec3 color = vec3(texture(DiffuseSampler, redUv).r,
                      baseColor.g,
                      texture(DiffuseSampler, blueUv).b);

    float horizonA = 1.0 - smoothstep(0.0, 0.009, abs(radius - 0.145));
    float horizonB = 1.0 - smoothstep(0.0, 0.013, abs(radius - 0.205));
    float arcs = 0.5 + 0.5 * sin(atan(p.y, p.x) * 9.0 + time * 0.7);
    color *= 1.0 - horizonA * strength * (0.26 + 0.10 * arcs);
    color += vec3(0.10, 0.035, 0.17) * horizonB * strength * 0.22;

    float vignette = smoothstep(0.48, 1.0, radius);
    color *= 1.0 - vignette * 0.25 * strength;

    float scan = 0.5 + 0.5 * sin(texCoord.y * OutSize.y * 0.42 + time * 1.4);
    color *= 1.0 - scan * strength * 0.018;

    float chromaDrift = 0.5 + 0.5 * sin(time * 0.31 + texCoord.x * 5.0);
    color.r += strength * chromaDrift * 0.025;
    color.b += strength * (1.0 - chromaDrift) * 0.038;

    float colorPhase = 0.5 + 0.5 * sin(time * 0.12);
    color = mix(color, color.gbr * vec3(0.82, 1.05, 1.13),
                colorPhase * strength * 0.12);

    fragColor = vec4(clamp(color, 0.0, 1.0), baseColor.a);
}
