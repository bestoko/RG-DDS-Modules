// SPDX-FileCopyrightText: Copyright 2026 DDS-Tools
// SPDX-License-Identifier: GPL-3.0-or-later
//
// DDS_TextSharpen_D3.fx
// Small-screen (RG DDS 1200x720) Chinese text legibility & stroke enhancement shader
// tuned for Diablo III: Eternal Collection on Eden Duo.
//
// Key features for Diablo III:
// 1. All-color dark-backdrop text detection (supports white, gray, blue, gold, orange,
//    green, and red item tooltips & HUD text on dark panels/drop-shadows).
// 2. Coverage-gated micro-boldness & hue-preserving luminance lift that thickens and
//    brightens thin 1px CJK strokes while keeping dark inner glyph gaps open.
// 3. 9-tap isotropic CAS sharpening with tight anti-ringing clamp.

texture BackBufferTex : COLOR;
sampler BackBuffer { Texture = BackBufferTex; };

uniform float TextSharpness <
    ui_type = "slider";
    ui_label = "Text Sharpness (CAS)";
    ui_min = 0.0; ui_max = 2.0; ui_step = 0.05;
> = 1.35;

uniform float SceneSharpness <
    ui_type = "slider";
    ui_label = "3D Scene Sharpness";
    ui_min = 0.0; ui_max = 1.5; ui_step = 0.05;
> = 0.30;

uniform float StrokeBoldness <
    ui_type = "slider";
    ui_label = "CJK Stroke Reinforcement";
    ui_min = 0.0; ui_max = 0.6; ui_step = 0.02;
> = 0.28;

uniform float TextLift <
    ui_type = "slider";
    ui_label = "Dark-Panel Text Brightness";
    ui_min = 0.0; ui_max = 0.8; ui_step = 0.02;
> = 0.32;

uniform float HaloClamp <
    ui_type = "slider";
    ui_label = "Anti-Ringing Clamp";
    ui_min = 0.0; ui_max = 0.25; ui_step = 0.01;
> = 0.05;

void VS_PostProcess(in uint id : SV_VertexID, out float4 pos : SV_Position, out float2 uv : TEXCOORD)
{
    uv = float2(float(id & 2), float((id & 1) << 1));
    pos = float4(uv * float2(2.0, -2.0) + float2(-1.0, 1.0), 0.0, 1.0);
}

float Luma(float3 c)
{
    return dot(c, float3(0.299, 0.587, 0.114));
}

float4 PS_DDS_TextSharpen_D3(float4 pos : SV_Position, float2 uv : TEXCOORD) : SV_Target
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

    // Diablo III text detector: works for ALL item rarity colors (white, gray, blue,
    // gold, orange, green, red) rendered on dark panels or dark drop-shadows.
    float darkBackdrop = 1.0 - smoothstep(0.14, 0.34, mnFull);
    float strokeEdge   = smoothstep(0.08, 0.30, localContrast);
    float d3TextMask   = darkBackdrop * strokeEdge;

    // 9-tap CAS sharpening
    float sharpAmount = lerp(SceneSharpness, TextSharpness, d3TextMask);
    float blurL = (2.0 * (ln + ls + lw + le) + (lnw + lne + lsw + lse)) / 12.0;
    float detail = lc - blurL;
    float amp = sqrt(saturate(min(mnL, 1.0 - mxL) / max(mxL, 0.001)));
    float casDelta = detail * sharpAmount * lerp(0.60, 1.0, amp);

    // Coverage-gated micro-boldness: only reinforces anti-aliased stroke pixels
    // (lc > mnFull + 0.03), keeping pure dark inner gaps between strokes open!
    float aboveBg       = max(0.0, lc - mnFull);
    float glyphCoverage = smoothstep(0.03, 0.16, aboveBg);
    float strokeCore    = smoothstep(0.05, 0.22, aboveBg);
    float boldDelta     = d3TextMask * StrokeBoldness * glyphCoverage * saturate(mxCross - lc) * 0.55;

    // Clamp CAS + boldness within local dynamic range + tight anti-ringing margin
    float margin = HaloClamp * lerp(0.35, 1.15, d3TextMask);
    float baseTargetL = clamp(lc + casDelta + boldDelta, max(0.0, mnL - margin), min(1.0, mxL + margin));

    // Hue-preserving luminance lift on dark-backdrop text strokes (makes dim gray &
    // colored small CJK glyphs significantly clearer on 4.3" screen)
    float liftDelta = d3TextMask * TextLift * strokeCore * (1.0 - lc * 0.55) * 0.42;
    float targetL = saturate(baseTargetL + liftDelta);

    // Apply luminance delta while preserving item rarity colors (gold/orange/green/blue/red)
    float3 result;
    if (targetL >= lc && lc > 0.02)
    {
        float3 scaled   = c * (targetL / lc);
        float3 additive = c + (targetL - lc).xxx;
        result = saturate(lerp(additive, scaled, 0.75));
    }
    else if (lc > 0.001)
    {
        result = saturate(c * (targetL / lc));
    }
    else
    {
        result = saturate(c + (targetL - lc).xxx);
    }

    return float4(result, 1.0);
}

technique DDS_TextSharpen_D3 <
    ui_label = "DDS Text Sharpen (Diablo III)";
    ui_tooltip = "All-color dark-panel CJK text legibility, stroke reinforcement & CAS sharpening tuned for Diablo III on RG DDS 1200x720.";
>
{
    pass
    {
        VertexShader = VS_PostProcess;
        PixelShader = PS_DDS_TextSharpen_D3;
    }
}
