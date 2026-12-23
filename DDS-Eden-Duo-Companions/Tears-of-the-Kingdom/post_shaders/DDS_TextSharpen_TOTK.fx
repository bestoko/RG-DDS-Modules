// SPDX-FileCopyrightText: Copyright 2026 DDS-Tools
// SPDX-License-Identifier: GPL-3.0-or-later
//
// DDS_TextSharpen_TOTK.fx
// Small-screen (RG DDS 1200x720) Chinese text readability & CAS sharpening shader
// tuned for The Legend of Zelda: Tears of the Kingdom on Eden Duo.

texture BackBufferTex : COLOR;
sampler BackBuffer { Texture = BackBufferTex; };

uniform float TextSharpness <
    ui_type = "slider";
    ui_label = "Text Sharpness (CAS)";
    ui_min = 0.0; ui_max = 2.0; ui_step = 0.05;
> = 1.20;

uniform float SceneSharpness <
    ui_type = "slider";
    ui_label = "3D Scene Sharpness";
    ui_min = 0.0; ui_max = 1.5; ui_step = 0.05;
> = 0.35;

uniform float StrokeContrast <
    ui_type = "slider";
    ui_label = "Chinese Stroke Crispness";
    ui_min = 0.0; ui_max = 0.6; ui_step = 0.02;
> = 0.22;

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

float4 PS_DDS_TextSharpen_TOTK(float4 pos : SV_Position, float2 uv : TEXCOORD) : SV_Target
{
    float2 t = float2(BUFFER_RCP_WIDTH, BUFFER_RCP_HEIGHT);

    // 9-tap isotropic neighborhood (preserves diagonal CJK strokes cleanly)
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

    float mnCross = min(min(min(ln, ls), min(lw, le)), lc);
    float mxCross = max(max(max(ln, ls), max(lw, le)), lc);
    float mnFull  = min(mnCross, min(min(lnw, lne), min(lsw, lse)));
    float mxFull  = max(mxCross, max(max(lnw, lne), max(lsw, lse)));
    float mnL = 0.5 * (mnCross + mnFull);
    float mxL = 0.5 * (mxCross + mxFull);
    float localContrast = mxL - mnL;

    // Detect crisp UI/CJK text strokes (white/ivory/pale-gold/Zonai-mint UI text on dark panels)
    float satC = Saturation(c);
    float avgSat = 0.25 * (Saturation(n) + Saturation(s) + Saturation(w) + Saturation(e));
    float achromatic = 1.0 - smoothstep(0.20, 0.58, max(satC, avgSat * 0.85));
    float highContrast = smoothstep(0.15, 0.44, localContrast);
    float textMask = achromatic * highContrast;

    float sharpAmount = lerp(SceneSharpness, TextSharpness, textMask);
    float blurL = (2.0 * (ln + ls + lw + le) + (lnw + lne + lsw + lse)) / 12.0;
    float detail = lc - blurL;

    float amp = sqrt(saturate(min(mnL, 1.0 - mxL) / max(mxL, 0.001)));
    float casWeight = sharpAmount * lerp(0.55, 1.0, amp);
    float strokeBoost = textMask * StrokeContrast * clamp(detail * 3.2, -0.35, 0.45);

    float delta = detail * casWeight + strokeBoost;
    float margin = HaloClamp * lerp(0.35, 1.25, textMask);
    float targetL = clamp(lc + delta, max(0.0, mnL - margin), min(1.0, mxL + margin));
    float appliedDelta = targetL - lc;

    float3 result = saturate(c + appliedDelta.xxx);
    return float4(result, 1.0);
}

technique DDS_TextSharpen_TOTK <
    ui_label = "DDS Text Sharpen (TOTK)";
    ui_tooltip = "Contrast-adaptive CJK text sharpening & stroke readability filter tuned for Tears of the Kingdom on RG DDS 1200x720.";
>
{
    pass
    {
        VertexShader = VS_PostProcess;
        PixelShader = PS_DDS_TextSharpen_TOTK;
    }
}
