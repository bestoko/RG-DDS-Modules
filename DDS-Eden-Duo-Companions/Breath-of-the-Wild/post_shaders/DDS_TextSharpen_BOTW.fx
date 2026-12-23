// SPDX-FileCopyrightText: Copyright 2026 DDS-Tools
// SPDX-License-Identifier: GPL-3.0-or-later
//
// DDS_TextSharpen_BOTW.fx
// Small-screen (RG DDS 1200x720) Chinese text readability & CAS sharpening shader
// tuned for The Legend of Zelda: Breath of the Wild on Eden Duo.

texture BackBufferTex : COLOR;
sampler BackBuffer { Texture = BackBufferTex; };

uniform float TextSharpness <
    ui_type = "slider";
    ui_label = "Text Sharpness (CAS)";
    ui_min = 0.0; ui_max = 2.0; ui_step = 0.05;
> = 1.15;

uniform float SceneSharpness <
    ui_type = "slider";
    ui_label = "3D Scene Sharpness";
    ui_min = 0.0; ui_max = 1.5; ui_step = 0.05;
> = 0.35;

uniform float StrokeContrast <
    ui_type = "slider";
    ui_label = "Chinese Stroke Crispness";
    ui_min = 0.0; ui_max = 0.6; ui_step = 0.02;
> = 0.20;

uniform float HaloClamp <
    ui_type = "slider";
    ui_label = "Anti-Ringing Clamp";
    ui_min = 0.0; ui_max = 0.25; ui_step = 0.01;
> = 0.06;

void VS_PostProcess(in uint id : SV_VertexID, out float4 pos : SV_Position, out float2 uv : TEXCOORD)
{
    uv = float2(float(id & 2), float((id & 1) << 1));
    pos = float4(uv * float2(2.0, -2.0) + float2(-1.0, 1.0), 0.0, 1.0);
}

float Luma(float3 c)
{
    return dot(c, float3(0.299, 0.587, 0.114));
}

float Saturation(float3 c)
{
    float mx = max(c.r, max(c.g, c.b));
    float mn = min(c.r, min(c.g, c.b));
    return (mx > 0.001) ? ((mx - mn) / mx) : 0.0;
}

float4 PS_DDS_TextSharpen_BOTW(float4 pos : SV_Position, float2 uv : TEXCOORD) : SV_Target
{
    float2 t = float2(BUFFER_RCP_WIDTH, BUFFER_RCP_HEIGHT);

    // 9-tap neighborhood for isotropic sharpening (preserves diagonal CJK strokes)
    float3 c  = tex2D(BackBuffer, uv).rgb;
    float3 n  = tex2D(BackBuffer, uv + float2( 0.0, -t.y)).rgb;
    float3 s  = tex2D(BackBuffer, uv + float2( 0.0,  t.y)).rgb;
    float3 w  = tex2D(BackBuffer, uv + float2(-t.x,  0.0)).rgb;
    float3 e  = tex2D(BackBuffer, uv + float2( t.x,  0.0)).rgb;
    float3 nw = tex2D(BackBuffer, uv + float2(-t.x, -t.y)).rgb;
    float3 ne = tex2D(BackBuffer, uv + float2( t.x, -t.y)).rgb;
    float3 sw = tex2D(BackBuffer, uv + float2(-t.x,  t.y)).rgb;
    float3 se = tex2D(BackBuffer, uv + float2( t.x,  t.y)).rgb;

    float lc  = Luma(c);
    float ln  = Luma(n);
    float ls  = Luma(s);
    float lw  = Luma(w);
    float le  = Luma(e);
    float lnw = Luma(nw);
    float lne = Luma(ne);
    float lsw = Luma(sw);
    float lse = Luma(se);

    // Cross min/max and full 3x3 min/max (AMD CAS soft-min/max)
    float mnCross = min(min(min(ln, ls), min(lw, le)), lc);
    float mxCross = max(max(max(ln, ls), max(lw, le)), lc);
    float mnFull  = min(mnCross, min(min(lnw, lne), min(lsw, lse)));
    float mxFull  = max(mxCross, max(max(lnw, lne), max(lsw, lse)));
    float mnL = 0.5 * (mnCross + mnFull);
    float mxL = 0.5 * (mxCross + mxFull);
    float localContrast = mxL - mnL;

    // Detect crisp UI/CJK text strokes:
    // High local luma contrast + low-to-moderate color saturation (white/cream/gold UI text on dark boxes)
    float satC = Saturation(c);
    float avgSat = 0.25 * (Saturation(n) + Saturation(s) + Saturation(w) + Saturation(e));
    float achromatic = 1.0 - smoothstep(0.18, 0.55, max(satC, avgSat * 0.85));
    float highContrast = smoothstep(0.16, 0.45, localContrast);
    float textMask = achromatic * highContrast;

    // Adaptive CAS weight (sharper on text strokes, gentle on 3D cel-shaded world)
    float sharpAmount = lerp(SceneSharpness, TextSharpness, textMask);

    // Weighted blur (cross 2x, diagonals 1x -> 12 total) for clean isotropic CJK strokes
    float blurL = (2.0 * (ln + ls + lw + le) + (lnw + lne + lsw + lse)) / 12.0;
    float detail = lc - blurL;

    // CAS adaptive amplification: attenuates near extreme black/white to avoid clipping
    float amp = sqrt(saturate(min(mnL, 1.0 - mxL) / max(mxL, 0.001)));
    float casWeight = sharpAmount * lerp(0.55, 1.0, amp);

    // Subtle stroke-weight micro-contrast ONLY on detected UI text strokes
    float strokeBoost = textMask * StrokeContrast * clamp(detail * 3.2, -0.35, 0.45);

    float delta = detail * casWeight + strokeBoost;

    // Anti-ringing clamp to local luma bounds (+ small allowed margin on text)
    float margin = HaloClamp * lerp(0.35, 1.25, textMask);
    float targetL = clamp(lc + delta, max(0.0, mnL - margin), min(1.0, mxL + margin));
    float appliedDelta = targetL - lc;

    // Apply sharpening in luma domain to avoid color fringing on CJK glyphs
    float3 result = saturate(c + appliedDelta.xxx);
    return float4(result, 1.0);
}

technique DDS_TextSharpen_BOTW <
    ui_label = "DDS Text Sharpen (BOTW)";
    ui_tooltip = "Contrast-adaptive CJK text sharpening & stroke readability filter tuned for RG DDS 1200x720.";
>
{
    pass
    {
        VertexShader = VS_PostProcess;
        PixelShader = PS_DDS_TextSharpen_BOTW;
    }
}
