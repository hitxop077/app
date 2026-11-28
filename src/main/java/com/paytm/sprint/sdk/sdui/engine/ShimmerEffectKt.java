package com.paytm.sprint.sdk.sdui.engine;

import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a-\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a+\u0010\u000f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012²\u0006\f\u0010\u0011\u001a\u00020\u00108\nX\u008a\u0084\u0002"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/ShimmerConfig;", "config", "Landroidx/compose/ui/JQAVH;", "modifier", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "bindValue", "", "ShimmerEffect", "(Lcom/paytm/sprint/sdk/sdui/engine/ShimmerConfig;Landroidx/compose/ui/JQAVH;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;Landroidx/compose/runtime/SFMiYa;II)V", "", "raw", "Landroidx/compose/ui/graphics/ANa7XE;", "fallback", "resolveShimmerColor-mxwnekA", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;J)J", "resolveShimmerColor", "", "translateAnim", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ShimmerEffectKt {
    /* JADX WARN: Code duplicated, block: B:101:0x0309  */
    /* JADX WARN: Code duplicated, block: B:104:0x0315  */
    /* JADX WARN: Code duplicated, block: B:105:0x0319  */
    /* JADX WARN: Code duplicated, block: B:108:0x0338  */
    /* JADX WARN: Code duplicated, block: B:110:0x0346  */
    /* JADX WARN: Code duplicated, block: B:113:0x036a  */
    /* JADX WARN: Code duplicated, block: B:115:0x039d  */
    /* JADX WARN: Code duplicated, block: B:116:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:121:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:125:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:129:0x02b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0052  */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0061  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0078 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:43:0x007e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0082  */
    /* JADX WARN: Code duplicated, block: B:47:0x0084  */
    /* JADX WARN: Code duplicated, block: B:50:0x008b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0127  */
    /* JADX WARN: Code duplicated, block: B:56:0x0132  */
    /* JADX WARN: Code duplicated, block: B:59:0x0154  */
    /* JADX WARN: Code duplicated, block: B:61:0x0160  */
    /* JADX WARN: Code duplicated, block: B:64:0x016b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0192  */
    /* JADX WARN: Code duplicated, block: B:68:0x019a  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:76:0x0207  */
    /* JADX WARN: Code duplicated, block: B:79:0x0213  */
    /* JADX WARN: Code duplicated, block: B:80:0x0217  */
    /* JADX WARN: Code duplicated, block: B:83:0x0236  */
    /* JADX WARN: Code duplicated, block: B:85:0x0244  */
    /* JADX WARN: Code duplicated, block: B:88:0x0268  */
    /* JADX WARN: Code duplicated, block: B:90:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:93:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:95:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:98:0x02df  */
    public static final void ShimmerEffect(final ShimmerConfig config, androidx.compose.ui.JQAVH jqavh, BindsValue bindsValue, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        BindsValue bindsValue2;
        int i14;
        androidx.compose.ui.JQAVH jqavh3;
        BindsValue bindsValue3;
        androidx.compose.ui.graphics.BcXKTU bcXKTUDUI84;
        String borderRadius;
        int iIntValue;
        r11p5ikb.W7Cnq5 w7Cnq5IvfTYNl;
        String lowerCase;
        int i15;
        String height;
        int iIntValue2;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        int lines;
        int i16;
        androidx.compose.ui.JQAVH.MY3jR mY3jR;
        Integer intOrNull;
        String height2;
        int iIntValue3;
        List listListOf;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        int lines2;
        int i17;
        androidx.compose.ui.JQAVH.MY3jR mY3jR2;
        Integer intOrNull2;
        final BindsValue bindsValue4;
        final androidx.compose.ui.JQAVH jqavh4;
        String height3;
        int iIntValue4;
        Integer intOrNull3;
        Integer intOrNull4;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(config, "config");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-880231926);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(config) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i18 = i11 & 2;
        if (i18 == 0) {
            if ((i10 & 48) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & 384) == 0) {
                    bindsValue2 = bindsValue;
                    if (sFMiYaMK94T.aNB31q(bindsValue2)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                if ((i12 & 147) == 146 || !sFMiYaMK94T.aXYSYCVY()) {
                    if (i18 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        bindsValue3 = null;
                    } else {
                        bindsValue3 = bindsValue2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-880231926, i12, -1, "com.paytm.sprint.sdk.sdui.engine.ShimmerEffect (ShimmerEffect.kt:27)");
                    }
                    androidx.compose.runtime.QwG7ExJ qwG7ExJEszJ2B0a = androidx.compose.animation.core.O0DWnU.eszJ2B0a(androidx.compose.animation.core.O0DWnU.eLbhX59K("shimmer", sFMiYaMK94T, 6, 0), 0.0f, 1000.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(1200, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), androidx.compose.animation.core.VX4rr.Restart, 0L, 4, null), "shimmerTranslate", sFMiYaMK94T, androidx.compose.animation.core.UvR31Td.osx7Pl0E | 25008 | (androidx.compose.animation.core.QChIE25g.zDWsfFRp << 9), 0);
                    long jM372resolveShimmerColormxwnekA = m372resolveShimmerColormxwnekA(config.getBaseColor(), bindsValue3, androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4292927712L));
                    bcXKTUDUI84 = androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(androidx.compose.ui.graphics.BcXKTU.Companion, CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(jM372resolveShimmerColormxwnekA), androidx.compose.ui.graphics.ANa7XE.rjljd6i(m372resolveShimmerColormxwnekA(config.getHighlightColor(), bindsValue3, androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4294309365L))), androidx.compose.ui.graphics.ANa7XE.rjljd6i(jM372resolveShimmerColormxwnekA)}), fu36n3.GU39Hcg.eszJ2B0a(ShimmerEffect$lambda$0(qwG7ExJEszJ2B0a) - 200.0f, 0.0f), fu36n3.GU39Hcg.eszJ2B0a(ShimmerEffect$lambda$0(qwG7ExJEszJ2B0a) + 200.0f, 0.0f), 0, 8, null);
                    borderRadius = config.getBorderRadius();
                    if (borderRadius != null || (intOrNull4 = StringsKt.toIntOrNull(borderRadius)) == null) {
                        iIntValue = 8;
                    } else {
                        iIntValue = intOrNull4.intValue();
                    }
                    w7Cnq5IvfTYNl = r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(iIntValue));
                    lowerCase = config.getType().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (Intrinsics.areEqual(lowerCase, p497q7.SFMiYa.FILTER_TYPE_CIRCULAR)) {
                        sFMiYaMK94T.rJCQt16(310990472);
                        height3 = config.getHeight();
                        if (height3 != null || (intOrNull3 = StringsKt.toIntOrNull(height3)) == null) {
                            iIntValue4 = 48;
                        } else {
                            iIntValue4 = intOrNull3.intValue();
                        }
                        androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(jqavh3, fxz8mb.GU39Hcg.qLLw0g(iIntValue4)), r11p5ikb.GU39Hcg.oZ7qYn()), bcXKTUDUI84, null, 0.0f, 6, null), sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    } else if (Intrinsics.areEqual(lowerCase, "text")) {
                        sFMiYaMK94T.rJCQt16(311271673);
                        height2 = config.getHeight();
                        if (height2 != null || (intOrNull2 = StringsKt.toIntOrNull(height2)) == null) {
                            iIntValue3 = 14;
                        } else {
                            iIntValue3 = intOrNull2.intValue();
                        }
                        listListOf = CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(1.0f), Float.valueOf(0.85f), Float.valueOf(0.7f), Float.valueOf(0.9f), Float.valueOf(0.6f)});
                        androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                        iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                        function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                        if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                        androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                        sFMiYaMK94T.rJCQt16(-1104157899);
                        lines2 = config.getLines();
                        for (i17 = 0; i17 < lines2; i17++) {
                            float fFloatValue = ((Number) listListOf.get(i17 % listListOf.size())).floatValue();
                            mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.dUI84(mY3jR2, fFloatValue), fxz8mb.GU39Hcg.qLLw0g(iIntValue3)), w7Cnq5IvfTYNl), bcXKTUDUI84, null, 0.0f, 6, null), sFMiYaMK94T, 0);
                            sFMiYaMK94T.rJCQt16(-1104145610);
                            if (i17 < config.getLines() - 1) {
                                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(6)), sFMiYaMK94T, 6);
                            }
                            sFMiYaMK94T.uYRSwDm();
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.dUI84();
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        i15 = 1;
                        sFMiYaMK94T.rJCQt16(312022431);
                        height = config.getHeight();
                        if (height != null || (intOrNull = StringsKt.toIntOrNull(height)) == null) {
                            iIntValue2 = 20;
                        } else {
                            iIntValue2 = intOrNull.intValue();
                        }
                        androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR4.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR4.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
                        function2AXYSYCVY = mY3jR4.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
                        androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                        sFMiYaMK94T.rJCQt16(-1104135634);
                        lines = config.getLines();
                        i16 = 0;
                        while (i16 < lines) {
                            mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, i15, null), fxz8mb.GU39Hcg.qLLw0g(iIntValue2)), w7Cnq5IvfTYNl), bcXKTUDUI84, null, 0.0f, 6, null), sFMiYaMK94T, 0);
                            sFMiYaMK94T.rJCQt16(-1104125546);
                            if (i16 < config.getLines() - 1) {
                                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(8)), sFMiYaMK94T, 6);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            i16++;
                            i15 = 1;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.dUI84();
                        sFMiYaMK94T.uYRSwDm();
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    bindsValue4 = bindsValue3;
                    jqavh4 = jqavh3;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    jqavh4 = jqavh2;
                    bindsValue4 = bindsValue2;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.sprint.sdk.sdui.engine.YPuLKyXn
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ShimmerEffectKt.ShimmerEffect$lambda$5(config, jqavh4, bindsValue4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 384;
            bindsValue2 = bindsValue;
            if ((i12 & 147) == 146) {
                if (i18 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    bindsValue3 = null;
                } else {
                    bindsValue3 = bindsValue2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-880231926, i12, -1, "com.paytm.sprint.sdk.sdui.engine.ShimmerEffect (ShimmerEffect.kt:27)");
                }
                androidx.compose.runtime.QwG7ExJ qwG7ExJEszJ2B0a2 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(androidx.compose.animation.core.O0DWnU.eLbhX59K("shimmer", sFMiYaMK94T, 6, 0), 0.0f, 1000.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(1200, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), androidx.compose.animation.core.VX4rr.Restart, 0L, 4, null), "shimmerTranslate", sFMiYaMK94T, androidx.compose.animation.core.UvR31Td.osx7Pl0E | 25008 | (androidx.compose.animation.core.QChIE25g.zDWsfFRp << 9), 0);
                long jM372resolveShimmerColormxwnekA2 = m372resolveShimmerColormxwnekA(config.getBaseColor(), bindsValue3, androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4292927712L));
                bcXKTUDUI84 = androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(androidx.compose.ui.graphics.BcXKTU.Companion, CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(jM372resolveShimmerColormxwnekA2), androidx.compose.ui.graphics.ANa7XE.rjljd6i(m372resolveShimmerColormxwnekA(config.getHighlightColor(), bindsValue3, androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4294309365L))), androidx.compose.ui.graphics.ANa7XE.rjljd6i(jM372resolveShimmerColormxwnekA2)}), fu36n3.GU39Hcg.eszJ2B0a(ShimmerEffect$lambda$0(qwG7ExJEszJ2B0a2) - 200.0f, 0.0f), fu36n3.GU39Hcg.eszJ2B0a(ShimmerEffect$lambda$0(qwG7ExJEszJ2B0a2) + 200.0f, 0.0f), 0, 8, null);
                borderRadius = config.getBorderRadius();
                if (borderRadius != null) {
                    iIntValue = 8;
                } else {
                    iIntValue = 8;
                }
                w7Cnq5IvfTYNl = r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(iIntValue));
                lowerCase = config.getType().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase, p497q7.SFMiYa.FILTER_TYPE_CIRCULAR)) {
                    sFMiYaMK94T.rJCQt16(310990472);
                    height3 = config.getHeight();
                    if (height3 != null) {
                        iIntValue4 = 48;
                    } else {
                        iIntValue4 = 48;
                    }
                    androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(jqavh3, fxz8mb.GU39Hcg.qLLw0g(iIntValue4)), r11p5ikb.GU39Hcg.oZ7qYn()), bcXKTUDUI84, null, 0.0f, 6, null), sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else if (Intrinsics.areEqual(lowerCase, "text")) {
                    sFMiYaMK94T.rJCQt16(311271673);
                    height2 = config.getHeight();
                    if (height2 != null) {
                        iIntValue3 = 14;
                    } else {
                        iIntValue3 = 14;
                    }
                    listListOf = CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(1.0f), Float.valueOf(0.85f), Float.valueOf(0.7f), Float.valueOf(0.9f), Float.valueOf(0.6f)});
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a2 = mY3jR5.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a3, mY3jR5.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp3, mY3jR5.dUI84());
                    function2AXYSYCVY2 = mY3jR5.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E3, mY3jR5.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(-1104157899);
                    lines2 = config.getLines();
                    while (i17 < lines2) {
                        float fFloatValue2 = ((Number) listListOf.get(i17 % listListOf.size())).floatValue();
                        mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.dUI84(mY3jR2, fFloatValue2), fxz8mb.GU39Hcg.qLLw0g(iIntValue3)), w7Cnq5IvfTYNl), bcXKTUDUI84, null, 0.0f, 6, null), sFMiYaMK94T, 0);
                        sFMiYaMK94T.rJCQt16(-1104145610);
                        if (i17 < config.getLines() - 1) {
                            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(6)), sFMiYaMK94T, 6);
                        }
                        sFMiYaMK94T.uYRSwDm();
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    i15 = 1;
                    sFMiYaMK94T.rJCQt16(312022431);
                    height = config.getHeight();
                    if (height != null) {
                        iIntValue2 = 20;
                    } else {
                        iIntValue2 = 20;
                    }
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a4 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR6 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR6.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a4, mY3jR6.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp4, mY3jR6.dUI84());
                    function2AXYSYCVY = mY3jR6.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E4, mY3jR6.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt9 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(-1104135634);
                    lines = config.getLines();
                    i16 = 0;
                    while (i16 < lines) {
                        mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, i15, null), fxz8mb.GU39Hcg.qLLw0g(iIntValue2)), w7Cnq5IvfTYNl), bcXKTUDUI84, null, 0.0f, 6, null), sFMiYaMK94T, 0);
                        sFMiYaMK94T.rJCQt16(-1104125546);
                        if (i16 < config.getLines() - 1) {
                            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(8)), sFMiYaMK94T, 6);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        i16++;
                        i15 = 1;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.uYRSwDm();
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                bindsValue4 = bindsValue3;
                jqavh4 = jqavh3;
            } else {
                if (i18 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    bindsValue3 = null;
                } else {
                    bindsValue3 = bindsValue2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-880231926, i12, -1, "com.paytm.sprint.sdk.sdui.engine.ShimmerEffect (ShimmerEffect.kt:27)");
                }
                androidx.compose.runtime.QwG7ExJ qwG7ExJEszJ2B0a3 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(androidx.compose.animation.core.O0DWnU.eLbhX59K("shimmer", sFMiYaMK94T, 6, 0), 0.0f, 1000.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(1200, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), androidx.compose.animation.core.VX4rr.Restart, 0L, 4, null), "shimmerTranslate", sFMiYaMK94T, androidx.compose.animation.core.UvR31Td.osx7Pl0E | 25008 | (androidx.compose.animation.core.QChIE25g.zDWsfFRp << 9), 0);
                long jM372resolveShimmerColormxwnekA3 = m372resolveShimmerColormxwnekA(config.getBaseColor(), bindsValue3, androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4292927712L));
                bcXKTUDUI84 = androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(androidx.compose.ui.graphics.BcXKTU.Companion, CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(jM372resolveShimmerColormxwnekA3), androidx.compose.ui.graphics.ANa7XE.rjljd6i(m372resolveShimmerColormxwnekA(config.getHighlightColor(), bindsValue3, androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4294309365L))), androidx.compose.ui.graphics.ANa7XE.rjljd6i(jM372resolveShimmerColormxwnekA3)}), fu36n3.GU39Hcg.eszJ2B0a(ShimmerEffect$lambda$0(qwG7ExJEszJ2B0a3) - 200.0f, 0.0f), fu36n3.GU39Hcg.eszJ2B0a(ShimmerEffect$lambda$0(qwG7ExJEszJ2B0a3) + 200.0f, 0.0f), 0, 8, null);
                borderRadius = config.getBorderRadius();
                if (borderRadius != null) {
                    iIntValue = 8;
                } else {
                    iIntValue = 8;
                }
                w7Cnq5IvfTYNl = r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(iIntValue));
                lowerCase = config.getType().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase, p497q7.SFMiYa.FILTER_TYPE_CIRCULAR)) {
                    sFMiYaMK94T.rJCQt16(310990472);
                    height3 = config.getHeight();
                    if (height3 != null) {
                        iIntValue4 = 48;
                    } else {
                        iIntValue4 = 48;
                    }
                    androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(jqavh3, fxz8mb.GU39Hcg.qLLw0g(iIntValue4)), r11p5ikb.GU39Hcg.oZ7qYn()), bcXKTUDUI84, null, 0.0f, 6, null), sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else if (Intrinsics.areEqual(lowerCase, "text")) {
                    sFMiYaMK94T.rJCQt16(311271673);
                    height2 = config.getHeight();
                    if (height2 != null) {
                        iIntValue3 = 14;
                    } else {
                        iIntValue3 = 14;
                    }
                    listListOf = CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(1.0f), Float.valueOf(0.85f), Float.valueOf(0.7f), Float.valueOf(0.9f), Float.valueOf(0.6f)});
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a5 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR7 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a2 = mY3jR7.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a5, mY3jR7.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp5, mY3jR7.dUI84());
                    function2AXYSYCVY2 = mY3jR7.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E5, mY3jR7.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt10 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(-1104157899);
                    lines2 = config.getLines();
                    while (i17 < lines2) {
                        float fFloatValue3 = ((Number) listListOf.get(i17 % listListOf.size())).floatValue();
                        mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.dUI84(mY3jR2, fFloatValue3), fxz8mb.GU39Hcg.qLLw0g(iIntValue3)), w7Cnq5IvfTYNl), bcXKTUDUI84, null, 0.0f, 6, null), sFMiYaMK94T, 0);
                        sFMiYaMK94T.rJCQt16(-1104145610);
                        if (i17 < config.getLines() - 1) {
                            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(6)), sFMiYaMK94T, 6);
                        }
                        sFMiYaMK94T.uYRSwDm();
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    i15 = 1;
                    sFMiYaMK94T.rJCQt16(312022431);
                    height = config.getHeight();
                    if (height != null) {
                        iIntValue2 = 20;
                    } else {
                        iIntValue2 = 20;
                    }
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a6 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR8 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR8.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a6, mY3jR8.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp6, mY3jR8.dUI84());
                    function2AXYSYCVY = mY3jR8.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E6, mY3jR8.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt11 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(-1104135634);
                    lines = config.getLines();
                    i16 = 0;
                    while (i16 < lines) {
                        mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, i15, null), fxz8mb.GU39Hcg.qLLw0g(iIntValue2)), w7Cnq5IvfTYNl), bcXKTUDUI84, null, 0.0f, 6, null), sFMiYaMK94T, 0);
                        sFMiYaMK94T.rJCQt16(-1104125546);
                        if (i16 < config.getLines() - 1) {
                            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(8)), sFMiYaMK94T, 6);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        i16++;
                        i15 = 1;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.uYRSwDm();
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                bindsValue4 = bindsValue3;
                jqavh4 = jqavh3;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.sprint.sdk.sdui.engine.YPuLKyXn
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ShimmerEffectKt.ShimmerEffect$lambda$5(config, jqavh4, bindsValue4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        jqavh2 = jqavh;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & 384) == 0) {
                bindsValue2 = bindsValue;
                if (sFMiYaMK94T.aNB31q(bindsValue2)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            if ((i12 & 147) == 146) {
                if (i18 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    bindsValue3 = null;
                } else {
                    bindsValue3 = bindsValue2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-880231926, i12, -1, "com.paytm.sprint.sdk.sdui.engine.ShimmerEffect (ShimmerEffect.kt:27)");
                }
                androidx.compose.runtime.QwG7ExJ qwG7ExJEszJ2B0a4 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(androidx.compose.animation.core.O0DWnU.eLbhX59K("shimmer", sFMiYaMK94T, 6, 0), 0.0f, 1000.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(1200, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), androidx.compose.animation.core.VX4rr.Restart, 0L, 4, null), "shimmerTranslate", sFMiYaMK94T, androidx.compose.animation.core.UvR31Td.osx7Pl0E | 25008 | (androidx.compose.animation.core.QChIE25g.zDWsfFRp << 9), 0);
                long jM372resolveShimmerColormxwnekA4 = m372resolveShimmerColormxwnekA(config.getBaseColor(), bindsValue3, androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4292927712L));
                bcXKTUDUI84 = androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(androidx.compose.ui.graphics.BcXKTU.Companion, CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(jM372resolveShimmerColormxwnekA4), androidx.compose.ui.graphics.ANa7XE.rjljd6i(m372resolveShimmerColormxwnekA(config.getHighlightColor(), bindsValue3, androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4294309365L))), androidx.compose.ui.graphics.ANa7XE.rjljd6i(jM372resolveShimmerColormxwnekA4)}), fu36n3.GU39Hcg.eszJ2B0a(ShimmerEffect$lambda$0(qwG7ExJEszJ2B0a4) - 200.0f, 0.0f), fu36n3.GU39Hcg.eszJ2B0a(ShimmerEffect$lambda$0(qwG7ExJEszJ2B0a4) + 200.0f, 0.0f), 0, 8, null);
                borderRadius = config.getBorderRadius();
                if (borderRadius != null) {
                    iIntValue = 8;
                } else {
                    iIntValue = 8;
                }
                w7Cnq5IvfTYNl = r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(iIntValue));
                lowerCase = config.getType().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase, p497q7.SFMiYa.FILTER_TYPE_CIRCULAR)) {
                    sFMiYaMK94T.rJCQt16(310990472);
                    height3 = config.getHeight();
                    if (height3 != null) {
                        iIntValue4 = 48;
                    } else {
                        iIntValue4 = 48;
                    }
                    androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(jqavh3, fxz8mb.GU39Hcg.qLLw0g(iIntValue4)), r11p5ikb.GU39Hcg.oZ7qYn()), bcXKTUDUI84, null, 0.0f, 6, null), sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else if (Intrinsics.areEqual(lowerCase, "text")) {
                    sFMiYaMK94T.rJCQt16(311271673);
                    height2 = config.getHeight();
                    if (height2 != null) {
                        iIntValue3 = 14;
                    } else {
                        iIntValue3 = 14;
                    }
                    listListOf = CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(1.0f), Float.valueOf(0.85f), Float.valueOf(0.7f), Float.valueOf(0.9f), Float.valueOf(0.6f)});
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a7 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR9 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a2 = mY3jR9.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a7, mY3jR9.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp7, mY3jR9.dUI84());
                    function2AXYSYCVY2 = mY3jR9.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E7, mY3jR9.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt12 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(-1104157899);
                    lines2 = config.getLines();
                    while (i17 < lines2) {
                        float fFloatValue4 = ((Number) listListOf.get(i17 % listListOf.size())).floatValue();
                        mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.dUI84(mY3jR2, fFloatValue4), fxz8mb.GU39Hcg.qLLw0g(iIntValue3)), w7Cnq5IvfTYNl), bcXKTUDUI84, null, 0.0f, 6, null), sFMiYaMK94T, 0);
                        sFMiYaMK94T.rJCQt16(-1104145610);
                        if (i17 < config.getLines() - 1) {
                            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(6)), sFMiYaMK94T, 6);
                        }
                        sFMiYaMK94T.uYRSwDm();
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    i15 = 1;
                    sFMiYaMK94T.rJCQt16(312022431);
                    height = config.getHeight();
                    if (height != null) {
                        iIntValue2 = 20;
                    } else {
                        iIntValue2 = 20;
                    }
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a8 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp8 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR10 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR10.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a8, mY3jR10.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp8, mY3jR10.dUI84());
                    function2AXYSYCVY = mY3jR10.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E8, mY3jR10.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt13 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(-1104135634);
                    lines = config.getLines();
                    i16 = 0;
                    while (i16 < lines) {
                        mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, i15, null), fxz8mb.GU39Hcg.qLLw0g(iIntValue2)), w7Cnq5IvfTYNl), bcXKTUDUI84, null, 0.0f, 6, null), sFMiYaMK94T, 0);
                        sFMiYaMK94T.rJCQt16(-1104125546);
                        if (i16 < config.getLines() - 1) {
                            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(8)), sFMiYaMK94T, 6);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        i16++;
                        i15 = 1;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.uYRSwDm();
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                bindsValue4 = bindsValue3;
                jqavh4 = jqavh3;
            } else {
                if (i18 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    bindsValue3 = null;
                } else {
                    bindsValue3 = bindsValue2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-880231926, i12, -1, "com.paytm.sprint.sdk.sdui.engine.ShimmerEffect (ShimmerEffect.kt:27)");
                }
                androidx.compose.runtime.QwG7ExJ qwG7ExJEszJ2B0a5 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(androidx.compose.animation.core.O0DWnU.eLbhX59K("shimmer", sFMiYaMK94T, 6, 0), 0.0f, 1000.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(1200, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), androidx.compose.animation.core.VX4rr.Restart, 0L, 4, null), "shimmerTranslate", sFMiYaMK94T, androidx.compose.animation.core.UvR31Td.osx7Pl0E | 25008 | (androidx.compose.animation.core.QChIE25g.zDWsfFRp << 9), 0);
                long jM372resolveShimmerColormxwnekA5 = m372resolveShimmerColormxwnekA(config.getBaseColor(), bindsValue3, androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4292927712L));
                bcXKTUDUI84 = androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(androidx.compose.ui.graphics.BcXKTU.Companion, CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(jM372resolveShimmerColormxwnekA5), androidx.compose.ui.graphics.ANa7XE.rjljd6i(m372resolveShimmerColormxwnekA(config.getHighlightColor(), bindsValue3, androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4294309365L))), androidx.compose.ui.graphics.ANa7XE.rjljd6i(jM372resolveShimmerColormxwnekA5)}), fu36n3.GU39Hcg.eszJ2B0a(ShimmerEffect$lambda$0(qwG7ExJEszJ2B0a5) - 200.0f, 0.0f), fu36n3.GU39Hcg.eszJ2B0a(ShimmerEffect$lambda$0(qwG7ExJEszJ2B0a5) + 200.0f, 0.0f), 0, 8, null);
                borderRadius = config.getBorderRadius();
                if (borderRadius != null) {
                    iIntValue = 8;
                } else {
                    iIntValue = 8;
                }
                w7Cnq5IvfTYNl = r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(iIntValue));
                lowerCase = config.getType().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase, p497q7.SFMiYa.FILTER_TYPE_CIRCULAR)) {
                    sFMiYaMK94T.rJCQt16(310990472);
                    height3 = config.getHeight();
                    if (height3 != null) {
                        iIntValue4 = 48;
                    } else {
                        iIntValue4 = 48;
                    }
                    androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(jqavh3, fxz8mb.GU39Hcg.qLLw0g(iIntValue4)), r11p5ikb.GU39Hcg.oZ7qYn()), bcXKTUDUI84, null, 0.0f, 6, null), sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else if (Intrinsics.areEqual(lowerCase, "text")) {
                    sFMiYaMK94T.rJCQt16(311271673);
                    height2 = config.getHeight();
                    if (height2 != null) {
                        iIntValue3 = 14;
                    } else {
                        iIntValue3 = 14;
                    }
                    listListOf = CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(1.0f), Float.valueOf(0.85f), Float.valueOf(0.7f), Float.valueOf(0.9f), Float.valueOf(0.6f)});
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a9 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp9 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a2 = mY3jR11.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a9, mY3jR11.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp9, mY3jR11.dUI84());
                    function2AXYSYCVY2 = mY3jR11.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E9, mY3jR11.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt14 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(-1104157899);
                    lines2 = config.getLines();
                    while (i17 < lines2) {
                        float fFloatValue5 = ((Number) listListOf.get(i17 % listListOf.size())).floatValue();
                        mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.dUI84(mY3jR2, fFloatValue5), fxz8mb.GU39Hcg.qLLw0g(iIntValue3)), w7Cnq5IvfTYNl), bcXKTUDUI84, null, 0.0f, 6, null), sFMiYaMK94T, 0);
                        sFMiYaMK94T.rJCQt16(-1104145610);
                        if (i17 < config.getLines() - 1) {
                            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(6)), sFMiYaMK94T, 6);
                        }
                        sFMiYaMK94T.uYRSwDm();
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    i15 = 1;
                    sFMiYaMK94T.rJCQt16(312022431);
                    height = config.getHeight();
                    if (height != null) {
                        iIntValue2 = 20;
                    } else {
                        iIntValue2 = 20;
                    }
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a10 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp10 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR12 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR12.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a10, mY3jR12.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp10, mY3jR12.dUI84());
                    function2AXYSYCVY = mY3jR12.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E10, mY3jR12.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt15 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(-1104135634);
                    lines = config.getLines();
                    i16 = 0;
                    while (i16 < lines) {
                        mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, i15, null), fxz8mb.GU39Hcg.qLLw0g(iIntValue2)), w7Cnq5IvfTYNl), bcXKTUDUI84, null, 0.0f, 6, null), sFMiYaMK94T, 0);
                        sFMiYaMK94T.rJCQt16(-1104125546);
                        if (i16 < config.getLines() - 1) {
                            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(8)), sFMiYaMK94T, 6);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        i16++;
                        i15 = 1;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.uYRSwDm();
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                bindsValue4 = bindsValue3;
                jqavh4 = jqavh3;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.sprint.sdk.sdui.engine.YPuLKyXn
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ShimmerEffectKt.ShimmerEffect$lambda$5(config, jqavh4, bindsValue4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        bindsValue2 = bindsValue;
        if ((i12 & 147) == 146) {
            if (i18 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i13 != 0) {
                bindsValue3 = null;
            } else {
                bindsValue3 = bindsValue2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-880231926, i12, -1, "com.paytm.sprint.sdk.sdui.engine.ShimmerEffect (ShimmerEffect.kt:27)");
            }
            androidx.compose.runtime.QwG7ExJ qwG7ExJEszJ2B0a6 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(androidx.compose.animation.core.O0DWnU.eLbhX59K("shimmer", sFMiYaMK94T, 6, 0), 0.0f, 1000.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(1200, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), androidx.compose.animation.core.VX4rr.Restart, 0L, 4, null), "shimmerTranslate", sFMiYaMK94T, androidx.compose.animation.core.UvR31Td.osx7Pl0E | 25008 | (androidx.compose.animation.core.QChIE25g.zDWsfFRp << 9), 0);
            long jM372resolveShimmerColormxwnekA6 = m372resolveShimmerColormxwnekA(config.getBaseColor(), bindsValue3, androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4292927712L));
            bcXKTUDUI84 = androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(androidx.compose.ui.graphics.BcXKTU.Companion, CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(jM372resolveShimmerColormxwnekA6), androidx.compose.ui.graphics.ANa7XE.rjljd6i(m372resolveShimmerColormxwnekA(config.getHighlightColor(), bindsValue3, androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4294309365L))), androidx.compose.ui.graphics.ANa7XE.rjljd6i(jM372resolveShimmerColormxwnekA6)}), fu36n3.GU39Hcg.eszJ2B0a(ShimmerEffect$lambda$0(qwG7ExJEszJ2B0a6) - 200.0f, 0.0f), fu36n3.GU39Hcg.eszJ2B0a(ShimmerEffect$lambda$0(qwG7ExJEszJ2B0a6) + 200.0f, 0.0f), 0, 8, null);
            borderRadius = config.getBorderRadius();
            if (borderRadius != null) {
                iIntValue = 8;
            } else {
                iIntValue = 8;
            }
            w7Cnq5IvfTYNl = r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(iIntValue));
            lowerCase = config.getType().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, p497q7.SFMiYa.FILTER_TYPE_CIRCULAR)) {
                sFMiYaMK94T.rJCQt16(310990472);
                height3 = config.getHeight();
                if (height3 != null) {
                    iIntValue4 = 48;
                } else {
                    iIntValue4 = 48;
                }
                androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(jqavh3, fxz8mb.GU39Hcg.qLLw0g(iIntValue4)), r11p5ikb.GU39Hcg.oZ7qYn()), bcXKTUDUI84, null, 0.0f, 6, null), sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            } else if (Intrinsics.areEqual(lowerCase, "text")) {
                sFMiYaMK94T.rJCQt16(311271673);
                height2 = config.getHeight();
                if (height2 != null) {
                    iIntValue3 = 14;
                } else {
                    iIntValue3 = 14;
                }
                listListOf = CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(1.0f), Float.valueOf(0.85f), Float.valueOf(0.7f), Float.valueOf(0.9f), Float.valueOf(0.6f)});
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a11 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR13 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a2 = mY3jR13.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a11, mY3jR13.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp11, mY3jR13.dUI84());
                function2AXYSYCVY2 = mY3jR13.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E11, mY3jR13.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt16 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-1104157899);
                lines2 = config.getLines();
                while (i17 < lines2) {
                    float fFloatValue6 = ((Number) listListOf.get(i17 % listListOf.size())).floatValue();
                    mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.dUI84(mY3jR2, fFloatValue6), fxz8mb.GU39Hcg.qLLw0g(iIntValue3)), w7Cnq5IvfTYNl), bcXKTUDUI84, null, 0.0f, 6, null), sFMiYaMK94T, 0);
                    sFMiYaMK94T.rJCQt16(-1104145610);
                    if (i17 < config.getLines() - 1) {
                        androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(6)), sFMiYaMK94T, 6);
                    }
                    sFMiYaMK94T.uYRSwDm();
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.uYRSwDm();
            } else {
                i15 = 1;
                sFMiYaMK94T.rJCQt16(312022431);
                height = config.getHeight();
                if (height != null) {
                    iIntValue2 = 20;
                } else {
                    iIntValue2 = 20;
                }
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a12 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp12 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E12 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR14 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR14.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a12, mY3jR14.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp12, mY3jR14.dUI84());
                function2AXYSYCVY = mY3jR14.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E12, mY3jR14.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt17 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-1104135634);
                lines = config.getLines();
                i16 = 0;
                while (i16 < lines) {
                    mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, i15, null), fxz8mb.GU39Hcg.qLLw0g(iIntValue2)), w7Cnq5IvfTYNl), bcXKTUDUI84, null, 0.0f, 6, null), sFMiYaMK94T, 0);
                    sFMiYaMK94T.rJCQt16(-1104125546);
                    if (i16 < config.getLines() - 1) {
                        androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(8)), sFMiYaMK94T, 6);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    i16++;
                    i15 = 1;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            bindsValue4 = bindsValue3;
            jqavh4 = jqavh3;
        } else {
            if (i18 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i13 != 0) {
                bindsValue3 = null;
            } else {
                bindsValue3 = bindsValue2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-880231926, i12, -1, "com.paytm.sprint.sdk.sdui.engine.ShimmerEffect (ShimmerEffect.kt:27)");
            }
            androidx.compose.runtime.QwG7ExJ qwG7ExJEszJ2B0a7 = androidx.compose.animation.core.O0DWnU.eszJ2B0a(androidx.compose.animation.core.O0DWnU.eLbhX59K("shimmer", sFMiYaMK94T, 6, 0), 0.0f, 1000.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(1200, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), androidx.compose.animation.core.VX4rr.Restart, 0L, 4, null), "shimmerTranslate", sFMiYaMK94T, androidx.compose.animation.core.UvR31Td.osx7Pl0E | 25008 | (androidx.compose.animation.core.QChIE25g.zDWsfFRp << 9), 0);
            long jM372resolveShimmerColormxwnekA7 = m372resolveShimmerColormxwnekA(config.getBaseColor(), bindsValue3, androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4292927712L));
            bcXKTUDUI84 = androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(androidx.compose.ui.graphics.BcXKTU.Companion, CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(jM372resolveShimmerColormxwnekA7), androidx.compose.ui.graphics.ANa7XE.rjljd6i(m372resolveShimmerColormxwnekA(config.getHighlightColor(), bindsValue3, androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4294309365L))), androidx.compose.ui.graphics.ANa7XE.rjljd6i(jM372resolveShimmerColormxwnekA7)}), fu36n3.GU39Hcg.eszJ2B0a(ShimmerEffect$lambda$0(qwG7ExJEszJ2B0a7) - 200.0f, 0.0f), fu36n3.GU39Hcg.eszJ2B0a(ShimmerEffect$lambda$0(qwG7ExJEszJ2B0a7) + 200.0f, 0.0f), 0, 8, null);
            borderRadius = config.getBorderRadius();
            if (borderRadius != null) {
                iIntValue = 8;
            } else {
                iIntValue = 8;
            }
            w7Cnq5IvfTYNl = r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(iIntValue));
            lowerCase = config.getType().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, p497q7.SFMiYa.FILTER_TYPE_CIRCULAR)) {
                sFMiYaMK94T.rJCQt16(310990472);
                height3 = config.getHeight();
                if (height3 != null) {
                    iIntValue4 = 48;
                } else {
                    iIntValue4 = 48;
                }
                androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(jqavh3, fxz8mb.GU39Hcg.qLLw0g(iIntValue4)), r11p5ikb.GU39Hcg.oZ7qYn()), bcXKTUDUI84, null, 0.0f, 6, null), sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            } else if (Intrinsics.areEqual(lowerCase, "text")) {
                sFMiYaMK94T.rJCQt16(311271673);
                height2 = config.getHeight();
                if (height2 != null) {
                    iIntValue3 = 14;
                } else {
                    iIntValue3 = 14;
                }
                listListOf = CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(1.0f), Float.valueOf(0.85f), Float.valueOf(0.7f), Float.valueOf(0.9f), Float.valueOf(0.6f)});
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a13 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp13 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E13 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR15 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a2 = mY3jR15.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a13, mY3jR15.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp13, mY3jR15.dUI84());
                function2AXYSYCVY2 = mY3jR15.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E13, mY3jR15.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt18 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-1104157899);
                lines2 = config.getLines();
                while (i17 < lines2) {
                    float fFloatValue7 = ((Number) listListOf.get(i17 % listListOf.size())).floatValue();
                    mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.dUI84(mY3jR2, fFloatValue7), fxz8mb.GU39Hcg.qLLw0g(iIntValue3)), w7Cnq5IvfTYNl), bcXKTUDUI84, null, 0.0f, 6, null), sFMiYaMK94T, 0);
                    sFMiYaMK94T.rJCQt16(-1104145610);
                    if (i17 < config.getLines() - 1) {
                        androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(6)), sFMiYaMK94T, 6);
                    }
                    sFMiYaMK94T.uYRSwDm();
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.uYRSwDm();
            } else {
                i15 = 1;
                sFMiYaMK94T.rJCQt16(312022431);
                height = config.getHeight();
                if (height != null) {
                    iIntValue2 = 20;
                } else {
                    iIntValue2 = 20;
                }
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a14 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp14 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E14 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR16 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR16.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a14, mY3jR16.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp14, mY3jR16.dUI84());
                function2AXYSYCVY = mY3jR16.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E14, mY3jR16.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt19 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-1104135634);
                lines = config.getLines();
                i16 = 0;
                while (i16 < lines) {
                    mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, i15, null), fxz8mb.GU39Hcg.qLLw0g(iIntValue2)), w7Cnq5IvfTYNl), bcXKTUDUI84, null, 0.0f, 6, null), sFMiYaMK94T, 0);
                    sFMiYaMK94T.rJCQt16(-1104125546);
                    if (i16 < config.getLines() - 1) {
                        androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(8)), sFMiYaMK94T, 6);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    i16++;
                    i15 = 1;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            bindsValue4 = bindsValue3;
            jqavh4 = jqavh3;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.sprint.sdk.sdui.engine.YPuLKyXn
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ShimmerEffectKt.ShimmerEffect$lambda$5(config, jqavh4, bindsValue4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float ShimmerEffect$lambda$0(androidx.compose.runtime.QwG7ExJ qwG7ExJ) {
        return ((Number) qwG7ExJ.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShimmerEffect$lambda$5(ShimmerConfig shimmerConfig, androidx.compose.ui.JQAVH jqavh, BindsValue bindsValue, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        ShimmerEffect(shimmerConfig, jqavh, bindsValue, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: resolveShimmerColor-mxwnekA, reason: not valid java name */
    private static final long m372resolveShimmerColormxwnekA(String str, BindsValue bindsValue, long j10) {
        if (str != null && !StringsKt.isBlank(str)) {
            if (bindsValue != null) {
                return DynamicLayoutKt.m367resolveColormxwnekA(bindsValue, str, j10);
            }
            androidx.compose.ui.graphics.ANa7XE hexColor = AnimationEngineKt.parseHexColor(str);
            if (hexColor != null) {
                return hexColor.sMxPLer();
            }
        }
        return j10;
    }
}
