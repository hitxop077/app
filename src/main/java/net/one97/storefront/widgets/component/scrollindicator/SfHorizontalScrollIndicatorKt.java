package net.one97.storefront.widgets.component.scrollindicator;

import androidx.compose.foundation.N1vNRFSd;
import androidx.compose.foundation.layout.Bv3FS;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.HicDZW;
import androidx.compose.foundation.layout.VVpVRy;
import androidx.compose.foundation.layout.VX4rr;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.Lx1jI;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.RkdvoZ;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.JQAVH;
import androidx.compose.ui.RFQ3AA8;
import androidx.compose.ui.layout.UvR31Td;
import com.paytm.network.utils.RedirectTrail;
import fxz8mb.GU39Hcg;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import r11p5ikb.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aw\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a/\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a;\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"", "progressPercent", "Landroidx/compose/ui/graphics/ANa7XE;", "thumbColor", "trackColor", "Landroidx/compose/ui/JQAVH;", "modifier", "Lfxz8mb/GU39Hcg;", "trackWidth", "trackHeight", "trackCornerRadius", "thumbWidth", "thumbHeight", "thumbCornerRadius", "thumbHorizontalInset", "", "SfHorizontalScrollIndicator-6qxQ55A", "(IJJLandroidx/compose/ui/JQAVH;FFFFFFFLandroidx/compose/runtime/SFMiYa;III)V", "SfHorizontalScrollIndicator", "", "trackWidthDp", "thumbWidthDp", "thumbHorizontalInsetDp", "computeHorizontalScrollThumbOffsetDp", "(FFFI)F", "Lkotlin/Pair;", "computeHorizontalScrollThumbEdgeGapsDp", "(FFFI)Lkotlin/Pair;", "storefront_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SfHorizontalScrollIndicatorKt {
    /* JADX WARN: Code duplicated, block: B:101:0x0130  */
    /* JADX WARN: Code duplicated, block: B:103:0x0137  */
    /* JADX WARN: Code duplicated, block: B:105:0x013b  */
    /* JADX WARN: Code duplicated, block: B:107:0x0145  */
    /* JADX WARN: Code duplicated, block: B:108:0x0148  */
    /* JADX WARN: Code duplicated, block: B:110:0x014d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0155  */
    /* JADX WARN: Code duplicated, block: B:115:0x015a  */
    /* JADX WARN: Code duplicated, block: B:117:0x0160  */
    /* JADX WARN: Code duplicated, block: B:119:0x0166  */
    /* JADX WARN: Code duplicated, block: B:120:0x0169  */
    /* JADX WARN: Code duplicated, block: B:122:0x016e  */
    /* JADX WARN: Code duplicated, block: B:125:0x017e  */
    /* JADX WARN: Code duplicated, block: B:132:0x019c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:133:0x019e  */
    /* JADX WARN: Code duplicated, block: B:135:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:136:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:138:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:139:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:141:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:142:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:144:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:146:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:147:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:149:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:150:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:153:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:154:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:157:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:158:0x0203  */
    /* JADX WARN: Code duplicated, block: B:161:0x0243  */
    /* JADX WARN: Code duplicated, block: B:164:0x024f  */
    /* JADX WARN: Code duplicated, block: B:165:0x0253  */
    /* JADX WARN: Code duplicated, block: B:168:0x0274  */
    /* JADX WARN: Code duplicated, block: B:170:0x0282  */
    /* JADX WARN: Code duplicated, block: B:173:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:177:0x030b  */
    /* JADX WARN: Code duplicated, block: B:179:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0091  */
    /* JADX WARN: Code duplicated, block: B:50:0x0098  */
    /* JADX WARN: Code duplicated, block: B:52:0x009e  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00be  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:85:0x0101  */
    /* JADX WARN: Code duplicated, block: B:86:0x0104  */
    /* JADX WARN: Code duplicated, block: B:90:0x010e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0115  */
    /* JADX WARN: Code duplicated, block: B:94:0x0119  */
    /* JADX WARN: Code duplicated, block: B:96:0x0123  */
    /* JADX WARN: Code duplicated, block: B:97:0x0126  */
    /* JADX INFO: renamed from: SfHorizontalScrollIndicator-6qxQ55A, reason: not valid java name */
    public static final void m2114SfHorizontalScrollIndicator6qxQ55A(final int i10, final long j10, final long j11, JQAVH jqavh, float f10, float f11, float f12, float f13, float f14, float f15, float f16, SFMiYa sFMiYa, final int i11, final int i12, final int i13) {
        int i14;
        int i15;
        long j12;
        int i16;
        JQAVH jqavh2;
        int i17;
        int i18;
        float f17;
        int i19;
        int i20;
        float f18;
        int i21;
        int i22;
        int i23;
        int i24;
        float fQLLw0g;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        float fQLLw0g2;
        float fQLLw0g3;
        float fQLLw0g4;
        final float fQLLw0g5;
        float fQLLw0g6;
        float fQLLw0g7;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        SFMiYa sFMiYa2;
        final float f19;
        final float f20;
        final float f21;
        final float f22;
        final float f23;
        final float f24;
        final float f25;
        final JQAVH jqavh3;
        OTtpwH oTtpwHNyeBEo;
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1464429343);
        if ((i13 & 1) != 0) {
            i14 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i14 = (sFMiYaMK94T.n84TFkA9(i10) ? 4 : 2) | i11;
        } else {
            i14 = i11;
        }
        if ((i13 & 2) != 0) {
            i16 = i14 | 48;
            j12 = j10;
        } else {
            if ((i11 & 48) == 0) {
                j12 = j10;
                i15 = i14 | (sFMiYaMK94T.bsO5Vo(j12) ? 32 : 16);
            } else {
                i15 = i14;
                j12 = j10;
            }
            i16 = i15;
        }
        if ((i13 & 4) != 0) {
            i16 |= 384;
        } else if ((i11 & 384) == 0) {
            i16 |= sFMiYaMK94T.bsO5Vo(j11) ? 256 : 128;
        }
        int i34 = i13 & 8;
        if (i34 == 0) {
            if ((i11 & 3072) == 0) {
                jqavh2 = jqavh;
                i16 |= sFMiYaMK94T.mTWLV(jqavh2) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
            }
            i17 = i13 & 16;
            if (i17 != 0) {
                i18 = 6;
                if ((i11 & 24576) == 0) {
                    f17 = f10;
                    if (sFMiYaMK94T.oyaOvpOs(f17)) {
                        i19 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i19 = 8192;
                    }
                    i16 |= i19;
                }
                i20 = i13 & 32;
                if (i20 != 0) {
                    i16 |= 196608;
                    f18 = f11;
                } else {
                    f18 = f11;
                    if ((i11 & 196608) == 0) {
                        if (sFMiYaMK94T.oyaOvpOs(f18)) {
                            i21 = 131072;
                        } else {
                            i21 = 65536;
                        }
                        i16 |= i21;
                    }
                }
                i22 = i13 & 64;
                if (i22 != 0) {
                    i16 |= 1572864;
                } else if ((i11 & 1572864) == 0) {
                    if (sFMiYaMK94T.oyaOvpOs(f12)) {
                        i23 = 1048576;
                    } else {
                        i23 = 524288;
                    }
                    i16 |= i23;
                }
                i24 = 128 & i13;
                if (i24 != 0) {
                    i16 |= 12582912;
                    fQLLw0g = f13;
                } else {
                    fQLLw0g = f13;
                    if ((i11 & 12582912) == 0) {
                        if (sFMiYaMK94T.oyaOvpOs(fQLLw0g)) {
                            i25 = 8388608;
                        } else {
                            i25 = 4194304;
                        }
                        i16 |= i25;
                    }
                }
                i26 = 256 & i13;
                if (i26 != 0) {
                    if ((i11 & 100663296) == 0) {
                        if (sFMiYaMK94T.oyaOvpOs(f14)) {
                            i27 = 67108864;
                        } else {
                            i27 = 33554432;
                        }
                        i16 |= i27;
                    }
                    i28 = i13 & ConstantsKt.MINIMUM_BLOCK_SIZE;
                    if (i28 != 0) {
                        i16 |= 805306368;
                    } else if ((i11 & 805306368) != 0) {
                        if (sFMiYaMK94T.oyaOvpOs(f15)) {
                            i29 = 536870912;
                        } else {
                            i29 = 268435456;
                        }
                        i16 |= i29;
                    }
                    i30 = 1024 & i13;
                    if (i30 != 0) {
                        if ((i12 & 6) == 0) {
                            if (sFMiYaMK94T.oyaOvpOs(f16)) {
                                i32 = 4;
                            } else {
                                i32 = 2;
                            }
                            i33 = i12 | i32;
                        } else {
                            i31 = i12;
                        }
                        if ((i16 & 306783379) != 306783378 && (i31 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
                            sFMiYaMK94T.qLLw0g();
                            f22 = f15;
                            f20 = f16;
                            f25 = fQLLw0g;
                            f19 = f18;
                            f24 = f17;
                            sFMiYa2 = sFMiYaMK94T;
                            f23 = f12;
                            f21 = f14;
                        } else {
                            if (i34 != 0) {
                                jqavh2 = JQAVH.eszJ2B0a;
                            }
                            if (i17 != 0) {
                                fQLLw0g2 = GU39Hcg.qLLw0g(70);
                            } else {
                                fQLLw0g2 = f17;
                            }
                            if (i20 != 0) {
                                fQLLw0g3 = GU39Hcg.qLLw0g(i18);
                            } else {
                                fQLLw0g3 = f18;
                            }
                            if (i22 != 0) {
                                fQLLw0g4 = GU39Hcg.qLLw0g(9);
                            } else {
                                fQLLw0g4 = f12;
                            }
                            if (i24 != 0) {
                                fQLLw0g = GU39Hcg.qLLw0g(12);
                            }
                            if (i26 != 0) {
                                fQLLw0g5 = GU39Hcg.qLLw0g(4);
                            } else {
                                fQLLw0g5 = f14;
                            }
                            if (i28 != 0) {
                                fQLLw0g6 = GU39Hcg.qLLw0g(20);
                            } else {
                                fQLLw0g6 = f15;
                            }
                            final float f26 = fQLLw0g;
                            float f27 = fQLLw0g4;
                            if (i30 != 0) {
                                fQLLw0g7 = GU39Hcg.qLLw0g(2);
                            } else {
                                fQLLw0g7 = f16;
                            }
                            if (Gyx10a.d3penA()) {
                                Gyx10a.rrOpSI(1464429343, i16, i31, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator (SfHorizontalScrollIndicator.kt:38)");
                            }
                            final int iCoerceIn = RangesKt.coerceIn(i10, 0, 100);
                            W7Cnq5 w7Cnq5IvfTYNl = r11p5ikb.GU39Hcg.ivfTYNl(f27);
                            final W7Cnq5 w7Cnq5IvfTYNl2 = r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g6);
                            JQAVH jqavhRjljd6i = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(jqavh2, fQLLw0g2), fQLLw0g3);
                            RFQ3AA8.MY3jR mY3jR = RFQ3AA8.eszJ2B0a;
                            UvR31Td uvR31TdOZ7qYn = HicDZW.oZ7qYn(mY3jR.yxejkub(), false);
                            iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                            RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                            JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i);
                            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                            float f28 = fQLLw0g2;
                            function0EszJ2B0a = mY3jR2.eszJ2B0a();
                            if (sFMiYaMK94T.eTQUrp() == null) {
                                Lx1jI.eLbhX59K();
                            }
                            sFMiYaMK94T.rjljd6i();
                            if (sFMiYaMK94T.eImdmIyv()) {
                                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                            } else {
                                sFMiYaMK94T.ivfTYNl();
                            }
                            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                            function2AXYSYCVY = mY3jR2.aXYSYCVY();
                            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                            Bv3FS bv3FS = Bv3FS.eszJ2B0a;
                            JQAVH.MY3jR mY3jR3 = JQAVH.eszJ2B0a;
                            HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), fQLLw0g3), j11, w7Cnq5IvfTYNl), sFMiYaMK94T, 0);
                            JQAVH jqavhQ1ORKN = Db8eU7XV.q1ORKN(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), 0.0f, 1, null), fQLLw0g7, 0.0f, 2, null);
                            RFQ3AA8 rfq3aa8OZ7qYn = mY3jR.oZ7qYn();
                            final long j13 = j12;
                            Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit> function3 = new Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicatorKt$SfHorizontalScrollIndicator$1$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, SFMiYa sFMiYa4, Integer num) {
                                    invoke(sFMiYa3, sFMiYa4, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, SFMiYa sFMiYa3, int i35) {
                                    Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                    if ((i35 & 6) == 0) {
                                        i35 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                                    }
                                    if ((i35 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                        sFMiYa3.qLLw0g();
                                        return;
                                    }
                                    if (Gyx10a.d3penA()) {
                                        Gyx10a.rrOpSI(1354702075, i35, -1, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator.<anonymous>.<anonymous> (SfHorizontalScrollIndicator.kt:62)");
                                    }
                                    HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(BoxWithConstraints.dUI84(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(VX4rr.eLbhX59K(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(((GU39Hcg) RangesKt.coerceAtLeast(GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(BoxWithConstraints.ivfTYNl() - f26)), GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(0)))).rJCQt16() * (iCoerceIn / 100.0f)), 0.0f, 2, null), f26), fQLLw0g5), RFQ3AA8.eszJ2B0a.oZ7qYn()), j13, w7Cnq5IvfTYNl2), sFMiYa3, 0);
                                    if (Gyx10a.d3penA()) {
                                        Gyx10a.m7KrVcu();
                                    }
                                }
                            };
                            float f29 = fQLLw0g5;
                            VVpVRy.eszJ2B0a(jqavhQ1ORKN, rfq3aa8OZ7qYn, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1354702075, true, function3, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                            sFMiYa2 = sFMiYaMK94T;
                            sFMiYa2.dUI84();
                            if (Gyx10a.d3penA()) {
                                Gyx10a.m7KrVcu();
                            }
                            f19 = fQLLw0g3;
                            f20 = fQLLw0g7;
                            f21 = f29;
                            f22 = fQLLw0g6;
                            f23 = f27;
                            f24 = f28;
                            f25 = f26;
                        }
                        jqavh3 = jqavh2;
                        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.widgets.component.scrollindicator.MY3jR
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return SfHorizontalScrollIndicatorKt.SfHorizontalScrollIndicator_6qxQ55A$lambda$1(i10, j10, j11, jqavh3, f24, f19, f23, f25, f21, f22, f20, i11, i12, i13, (SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i33 = i12 | 6;
                    i31 = i33;
                    if ((i16 & 306783379) != 306783378) {
                        if (i34 != 0) {
                            jqavh2 = JQAVH.eszJ2B0a;
                        }
                        if (i17 != 0) {
                            fQLLw0g2 = GU39Hcg.qLLw0g(70);
                        } else {
                            fQLLw0g2 = f17;
                        }
                        if (i20 != 0) {
                            fQLLw0g3 = GU39Hcg.qLLw0g(i18);
                        } else {
                            fQLLw0g3 = f18;
                        }
                        if (i22 != 0) {
                            fQLLw0g4 = GU39Hcg.qLLw0g(9);
                        } else {
                            fQLLw0g4 = f12;
                        }
                        if (i24 != 0) {
                            fQLLw0g = GU39Hcg.qLLw0g(12);
                        }
                        if (i26 != 0) {
                            fQLLw0g5 = GU39Hcg.qLLw0g(4);
                        } else {
                            fQLLw0g5 = f14;
                        }
                        if (i28 != 0) {
                            fQLLw0g6 = GU39Hcg.qLLw0g(20);
                        } else {
                            fQLLw0g6 = f15;
                        }
                        final float f210 = fQLLw0g;
                        float f211 = fQLLw0g4;
                        if (i30 != 0) {
                            fQLLw0g7 = GU39Hcg.qLLw0g(2);
                        } else {
                            fQLLw0g7 = f16;
                        }
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(1464429343, i16, i31, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator (SfHorizontalScrollIndicator.kt:38)");
                        }
                        final int iCoerceIn2 = RangesKt.coerceIn(i10, 0, 100);
                        W7Cnq5 w7Cnq5IvfTYNl3 = r11p5ikb.GU39Hcg.ivfTYNl(f211);
                        final W7Cnq5 w7Cnq5IvfTYNl4 = r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g6);
                        JQAVH jqavhRjljd6i2 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(jqavh2, fQLLw0g2), fQLLw0g3);
                        RFQ3AA8.MY3jR mY3jR4 = RFQ3AA8.eszJ2B0a;
                        UvR31Td uvR31TdOZ7qYn2 = HicDZW.oZ7qYn(mY3jR4.yxejkub(), false);
                        iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                        JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i2);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        float f212 = fQLLw0g2;
                        function0EszJ2B0a = mY3jR5.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn2, mY3jR5.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR5.dUI84());
                        function2AXYSYCVY = mY3jR5.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR5.osx7Pl0E());
                        Bv3FS bv3FS2 = Bv3FS.eszJ2B0a;
                        JQAVH.MY3jR mY3jR6 = JQAVH.eszJ2B0a;
                        HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR6, 0.0f, 1, null), fQLLw0g3), j11, w7Cnq5IvfTYNl3), sFMiYaMK94T, 0);
                        JQAVH jqavhQ1ORKN2 = Db8eU7XV.q1ORKN(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR6, 0.0f, 1, null), 0.0f, 1, null), fQLLw0g7, 0.0f, 2, null);
                        RFQ3AA8 rfq3aa8OZ7qYn2 = mY3jR4.oZ7qYn();
                        final long j14 = j12;
                        Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit> function4 = new Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicatorKt$SfHorizontalScrollIndicator$1$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, SFMiYa sFMiYa3, int i35) {
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i35 & 6) == 0) {
                                    i35 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                                }
                                if ((i35 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (Gyx10a.d3penA()) {
                                    Gyx10a.rrOpSI(1354702075, i35, -1, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator.<anonymous>.<anonymous> (SfHorizontalScrollIndicator.kt:62)");
                                }
                                HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(BoxWithConstraints.dUI84(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(VX4rr.eLbhX59K(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(((GU39Hcg) RangesKt.coerceAtLeast(GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(BoxWithConstraints.ivfTYNl() - f210)), GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(0)))).rJCQt16() * (iCoerceIn2 / 100.0f)), 0.0f, 2, null), f210), fQLLw0g5), RFQ3AA8.eszJ2B0a.oZ7qYn()), j14, w7Cnq5IvfTYNl4), sFMiYa3, 0);
                                if (Gyx10a.d3penA()) {
                                    Gyx10a.m7KrVcu();
                                }
                            }
                        };
                        float f213 = fQLLw0g5;
                        VVpVRy.eszJ2B0a(jqavhQ1ORKN2, rfq3aa8OZ7qYn2, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1354702075, true, function4, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.dUI84();
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                        f19 = fQLLw0g3;
                        f20 = fQLLw0g7;
                        f21 = f213;
                        f22 = fQLLw0g6;
                        f23 = f211;
                        f24 = f212;
                        f25 = f210;
                    } else {
                        if (i34 != 0) {
                            jqavh2 = JQAVH.eszJ2B0a;
                        }
                        if (i17 != 0) {
                            fQLLw0g2 = GU39Hcg.qLLw0g(70);
                        } else {
                            fQLLw0g2 = f17;
                        }
                        if (i20 != 0) {
                            fQLLw0g3 = GU39Hcg.qLLw0g(i18);
                        } else {
                            fQLLw0g3 = f18;
                        }
                        if (i22 != 0) {
                            fQLLw0g4 = GU39Hcg.qLLw0g(9);
                        } else {
                            fQLLw0g4 = f12;
                        }
                        if (i24 != 0) {
                            fQLLw0g = GU39Hcg.qLLw0g(12);
                        }
                        if (i26 != 0) {
                            fQLLw0g5 = GU39Hcg.qLLw0g(4);
                        } else {
                            fQLLw0g5 = f14;
                        }
                        if (i28 != 0) {
                            fQLLw0g6 = GU39Hcg.qLLw0g(20);
                        } else {
                            fQLLw0g6 = f15;
                        }
                        final float f214 = fQLLw0g;
                        float f215 = fQLLw0g4;
                        if (i30 != 0) {
                            fQLLw0g7 = GU39Hcg.qLLw0g(2);
                        } else {
                            fQLLw0g7 = f16;
                        }
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(1464429343, i16, i31, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator (SfHorizontalScrollIndicator.kt:38)");
                        }
                        final int iCoerceIn3 = RangesKt.coerceIn(i10, 0, 100);
                        W7Cnq5 w7Cnq5IvfTYNl5 = r11p5ikb.GU39Hcg.ivfTYNl(f215);
                        final W7Cnq5 w7Cnq5IvfTYNl6 = r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g6);
                        JQAVH jqavhRjljd6i3 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(jqavh2, fQLLw0g2), fQLLw0g3);
                        RFQ3AA8.MY3jR mY3jR7 = RFQ3AA8.eszJ2B0a;
                        UvR31Td uvR31TdOZ7qYn3 = HicDZW.oZ7qYn(mY3jR7.yxejkub(), false);
                        iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                        JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i3);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR8 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        float f216 = fQLLw0g2;
                        function0EszJ2B0a = mY3jR8.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn3, mY3jR8.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR8.dUI84());
                        function2AXYSYCVY = mY3jR8.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR8.osx7Pl0E());
                        Bv3FS bv3FS3 = Bv3FS.eszJ2B0a;
                        JQAVH.MY3jR mY3jR9 = JQAVH.eszJ2B0a;
                        HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR9, 0.0f, 1, null), fQLLw0g3), j11, w7Cnq5IvfTYNl5), sFMiYaMK94T, 0);
                        JQAVH jqavhQ1ORKN3 = Db8eU7XV.q1ORKN(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR9, 0.0f, 1, null), 0.0f, 1, null), fQLLw0g7, 0.0f, 2, null);
                        RFQ3AA8 rfq3aa8OZ7qYn3 = mY3jR7.oZ7qYn();
                        final long j15 = j12;
                        Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit> function5 = new Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicatorKt$SfHorizontalScrollIndicator$1$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, SFMiYa sFMiYa3, int i35) {
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i35 & 6) == 0) {
                                    i35 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                                }
                                if ((i35 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (Gyx10a.d3penA()) {
                                    Gyx10a.rrOpSI(1354702075, i35, -1, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator.<anonymous>.<anonymous> (SfHorizontalScrollIndicator.kt:62)");
                                }
                                HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(BoxWithConstraints.dUI84(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(VX4rr.eLbhX59K(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(((GU39Hcg) RangesKt.coerceAtLeast(GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(BoxWithConstraints.ivfTYNl() - f214)), GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(0)))).rJCQt16() * (iCoerceIn3 / 100.0f)), 0.0f, 2, null), f214), fQLLw0g5), RFQ3AA8.eszJ2B0a.oZ7qYn()), j15, w7Cnq5IvfTYNl6), sFMiYa3, 0);
                                if (Gyx10a.d3penA()) {
                                    Gyx10a.m7KrVcu();
                                }
                            }
                        };
                        float f217 = fQLLw0g5;
                        VVpVRy.eszJ2B0a(jqavhQ1ORKN3, rfq3aa8OZ7qYn3, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1354702075, true, function5, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.dUI84();
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                        f19 = fQLLw0g3;
                        f20 = fQLLw0g7;
                        f21 = f217;
                        f22 = fQLLw0g6;
                        f23 = f215;
                        f24 = f216;
                        f25 = f214;
                    }
                    jqavh3 = jqavh2;
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.widgets.component.scrollindicator.MY3jR
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return SfHorizontalScrollIndicatorKt.SfHorizontalScrollIndicator_6qxQ55A$lambda$1(i10, j10, j11, jqavh3, f24, f19, f23, f25, f21, f22, f20, i11, i12, i13, (SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i16 |= 100663296;
                i28 = i13 & ConstantsKt.MINIMUM_BLOCK_SIZE;
                if (i28 != 0) {
                    i16 |= 805306368;
                } else if ((i11 & 805306368) != 0) {
                    if (sFMiYaMK94T.oyaOvpOs(f15)) {
                        i29 = 536870912;
                    } else {
                        i29 = 268435456;
                    }
                    i16 |= i29;
                }
                i30 = 1024 & i13;
                if (i30 != 0) {
                    if ((i12 & 6) == 0) {
                        if (sFMiYaMK94T.oyaOvpOs(f16)) {
                            i32 = 4;
                        } else {
                            i32 = 2;
                        }
                        i33 = i12 | i32;
                    } else {
                        i31 = i12;
                    }
                    if ((i16 & 306783379) != 306783378) {
                        if (i34 != 0) {
                            jqavh2 = JQAVH.eszJ2B0a;
                        }
                        if (i17 != 0) {
                            fQLLw0g2 = GU39Hcg.qLLw0g(70);
                        } else {
                            fQLLw0g2 = f17;
                        }
                        if (i20 != 0) {
                            fQLLw0g3 = GU39Hcg.qLLw0g(i18);
                        } else {
                            fQLLw0g3 = f18;
                        }
                        if (i22 != 0) {
                            fQLLw0g4 = GU39Hcg.qLLw0g(9);
                        } else {
                            fQLLw0g4 = f12;
                        }
                        if (i24 != 0) {
                            fQLLw0g = GU39Hcg.qLLw0g(12);
                        }
                        if (i26 != 0) {
                            fQLLw0g5 = GU39Hcg.qLLw0g(4);
                        } else {
                            fQLLw0g5 = f14;
                        }
                        if (i28 != 0) {
                            fQLLw0g6 = GU39Hcg.qLLw0g(20);
                        } else {
                            fQLLw0g6 = f15;
                        }
                        final float f218 = fQLLw0g;
                        float f219 = fQLLw0g4;
                        if (i30 != 0) {
                            fQLLw0g7 = GU39Hcg.qLLw0g(2);
                        } else {
                            fQLLw0g7 = f16;
                        }
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(1464429343, i16, i31, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator (SfHorizontalScrollIndicator.kt:38)");
                        }
                        final int iCoerceIn4 = RangesKt.coerceIn(i10, 0, 100);
                        W7Cnq5 w7Cnq5IvfTYNl7 = r11p5ikb.GU39Hcg.ivfTYNl(f219);
                        final W7Cnq5 w7Cnq5IvfTYNl8 = r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g6);
                        JQAVH jqavhRjljd6i4 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(jqavh2, fQLLw0g2), fQLLw0g3);
                        RFQ3AA8.MY3jR mY3jR10 = RFQ3AA8.eszJ2B0a;
                        UvR31Td uvR31TdOZ7qYn4 = HicDZW.oZ7qYn(mY3jR10.yxejkub(), false);
                        iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                        JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i4);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        float f2110 = fQLLw0g2;
                        function0EszJ2B0a = mY3jR11.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn4, mY3jR11.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp4, mY3jR11.dUI84());
                        function2AXYSYCVY = mY3jR11.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E4, mY3jR11.osx7Pl0E());
                        Bv3FS bv3FS4 = Bv3FS.eszJ2B0a;
                        JQAVH.MY3jR mY3jR12 = JQAVH.eszJ2B0a;
                        HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR12, 0.0f, 1, null), fQLLw0g3), j11, w7Cnq5IvfTYNl7), sFMiYaMK94T, 0);
                        JQAVH jqavhQ1ORKN4 = Db8eU7XV.q1ORKN(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR12, 0.0f, 1, null), 0.0f, 1, null), fQLLw0g7, 0.0f, 2, null);
                        RFQ3AA8 rfq3aa8OZ7qYn4 = mY3jR10.oZ7qYn();
                        final long j16 = j12;
                        Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit> function6 = new Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicatorKt$SfHorizontalScrollIndicator$1$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, SFMiYa sFMiYa3, int i35) {
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i35 & 6) == 0) {
                                    i35 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                                }
                                if ((i35 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (Gyx10a.d3penA()) {
                                    Gyx10a.rrOpSI(1354702075, i35, -1, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator.<anonymous>.<anonymous> (SfHorizontalScrollIndicator.kt:62)");
                                }
                                HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(BoxWithConstraints.dUI84(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(VX4rr.eLbhX59K(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(((GU39Hcg) RangesKt.coerceAtLeast(GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(BoxWithConstraints.ivfTYNl() - f218)), GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(0)))).rJCQt16() * (iCoerceIn4 / 100.0f)), 0.0f, 2, null), f218), fQLLw0g5), RFQ3AA8.eszJ2B0a.oZ7qYn()), j16, w7Cnq5IvfTYNl8), sFMiYa3, 0);
                                if (Gyx10a.d3penA()) {
                                    Gyx10a.m7KrVcu();
                                }
                            }
                        };
                        float f2111 = fQLLw0g5;
                        VVpVRy.eszJ2B0a(jqavhQ1ORKN4, rfq3aa8OZ7qYn4, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1354702075, true, function6, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.dUI84();
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                        f19 = fQLLw0g3;
                        f20 = fQLLw0g7;
                        f21 = f2111;
                        f22 = fQLLw0g6;
                        f23 = f219;
                        f24 = f2110;
                        f25 = f218;
                    } else {
                        if (i34 != 0) {
                            jqavh2 = JQAVH.eszJ2B0a;
                        }
                        if (i17 != 0) {
                            fQLLw0g2 = GU39Hcg.qLLw0g(70);
                        } else {
                            fQLLw0g2 = f17;
                        }
                        if (i20 != 0) {
                            fQLLw0g3 = GU39Hcg.qLLw0g(i18);
                        } else {
                            fQLLw0g3 = f18;
                        }
                        if (i22 != 0) {
                            fQLLw0g4 = GU39Hcg.qLLw0g(9);
                        } else {
                            fQLLw0g4 = f12;
                        }
                        if (i24 != 0) {
                            fQLLw0g = GU39Hcg.qLLw0g(12);
                        }
                        if (i26 != 0) {
                            fQLLw0g5 = GU39Hcg.qLLw0g(4);
                        } else {
                            fQLLw0g5 = f14;
                        }
                        if (i28 != 0) {
                            fQLLw0g6 = GU39Hcg.qLLw0g(20);
                        } else {
                            fQLLw0g6 = f15;
                        }
                        final float f2112 = fQLLw0g;
                        float f2113 = fQLLw0g4;
                        if (i30 != 0) {
                            fQLLw0g7 = GU39Hcg.qLLw0g(2);
                        } else {
                            fQLLw0g7 = f16;
                        }
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(1464429343, i16, i31, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator (SfHorizontalScrollIndicator.kt:38)");
                        }
                        final int iCoerceIn5 = RangesKt.coerceIn(i10, 0, 100);
                        W7Cnq5 w7Cnq5IvfTYNl9 = r11p5ikb.GU39Hcg.ivfTYNl(f2113);
                        final W7Cnq5 w7Cnq5IvfTYNl10 = r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g6);
                        JQAVH jqavhRjljd6i5 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(jqavh2, fQLLw0g2), fQLLw0g3);
                        RFQ3AA8.MY3jR mY3jR13 = RFQ3AA8.eszJ2B0a;
                        UvR31Td uvR31TdOZ7qYn5 = HicDZW.oZ7qYn(mY3jR13.yxejkub(), false);
                        iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                        JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i5);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR14 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        float f2114 = fQLLw0g2;
                        function0EszJ2B0a = mY3jR14.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn5, mY3jR14.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR14.dUI84());
                        function2AXYSYCVY = mY3jR14.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR14.osx7Pl0E());
                        Bv3FS bv3FS5 = Bv3FS.eszJ2B0a;
                        JQAVH.MY3jR mY3jR15 = JQAVH.eszJ2B0a;
                        HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR15, 0.0f, 1, null), fQLLw0g3), j11, w7Cnq5IvfTYNl9), sFMiYaMK94T, 0);
                        JQAVH jqavhQ1ORKN5 = Db8eU7XV.q1ORKN(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR15, 0.0f, 1, null), 0.0f, 1, null), fQLLw0g7, 0.0f, 2, null);
                        RFQ3AA8 rfq3aa8OZ7qYn5 = mY3jR13.oZ7qYn();
                        final long j17 = j12;
                        Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit> function7 = new Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicatorKt$SfHorizontalScrollIndicator$1$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, SFMiYa sFMiYa3, int i35) {
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i35 & 6) == 0) {
                                    i35 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                                }
                                if ((i35 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (Gyx10a.d3penA()) {
                                    Gyx10a.rrOpSI(1354702075, i35, -1, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator.<anonymous>.<anonymous> (SfHorizontalScrollIndicator.kt:62)");
                                }
                                HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(BoxWithConstraints.dUI84(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(VX4rr.eLbhX59K(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(((GU39Hcg) RangesKt.coerceAtLeast(GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(BoxWithConstraints.ivfTYNl() - f2112)), GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(0)))).rJCQt16() * (iCoerceIn5 / 100.0f)), 0.0f, 2, null), f2112), fQLLw0g5), RFQ3AA8.eszJ2B0a.oZ7qYn()), j17, w7Cnq5IvfTYNl10), sFMiYa3, 0);
                                if (Gyx10a.d3penA()) {
                                    Gyx10a.m7KrVcu();
                                }
                            }
                        };
                        float f2115 = fQLLw0g5;
                        VVpVRy.eszJ2B0a(jqavhQ1ORKN5, rfq3aa8OZ7qYn5, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1354702075, true, function7, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.dUI84();
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                        f19 = fQLLw0g3;
                        f20 = fQLLw0g7;
                        f21 = f2115;
                        f22 = fQLLw0g6;
                        f23 = f2113;
                        f24 = f2114;
                        f25 = f2112;
                    }
                    jqavh3 = jqavh2;
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.widgets.component.scrollindicator.MY3jR
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return SfHorizontalScrollIndicatorKt.SfHorizontalScrollIndicator_6qxQ55A$lambda$1(i10, j10, j11, jqavh3, f24, f19, f23, f25, f21, f22, f20, i11, i12, i13, (SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i33 = i12 | 6;
                i31 = i33;
                if ((i16 & 306783379) != 306783378) {
                    if (i34 != 0) {
                        jqavh2 = JQAVH.eszJ2B0a;
                    }
                    if (i17 != 0) {
                        fQLLw0g2 = GU39Hcg.qLLw0g(70);
                    } else {
                        fQLLw0g2 = f17;
                    }
                    if (i20 != 0) {
                        fQLLw0g3 = GU39Hcg.qLLw0g(i18);
                    } else {
                        fQLLw0g3 = f18;
                    }
                    if (i22 != 0) {
                        fQLLw0g4 = GU39Hcg.qLLw0g(9);
                    } else {
                        fQLLw0g4 = f12;
                    }
                    if (i24 != 0) {
                        fQLLw0g = GU39Hcg.qLLw0g(12);
                    }
                    if (i26 != 0) {
                        fQLLw0g5 = GU39Hcg.qLLw0g(4);
                    } else {
                        fQLLw0g5 = f14;
                    }
                    if (i28 != 0) {
                        fQLLw0g6 = GU39Hcg.qLLw0g(20);
                    } else {
                        fQLLw0g6 = f15;
                    }
                    final float f2116 = fQLLw0g;
                    float f2117 = fQLLw0g4;
                    if (i30 != 0) {
                        fQLLw0g7 = GU39Hcg.qLLw0g(2);
                    } else {
                        fQLLw0g7 = f16;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(1464429343, i16, i31, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator (SfHorizontalScrollIndicator.kt:38)");
                    }
                    final int iCoerceIn6 = RangesKt.coerceIn(i10, 0, 100);
                    W7Cnq5 w7Cnq5IvfTYNl11 = r11p5ikb.GU39Hcg.ivfTYNl(f2117);
                    final W7Cnq5 w7Cnq5IvfTYNl12 = r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g6);
                    JQAVH jqavhRjljd6i6 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(jqavh2, fQLLw0g2), fQLLw0g3);
                    RFQ3AA8.MY3jR mY3jR16 = RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdOZ7qYn6 = HicDZW.oZ7qYn(mY3jR16.yxejkub(), false);
                    iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                    JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i6);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR17 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    float f2118 = fQLLw0g2;
                    function0EszJ2B0a = mY3jR17.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn6, mY3jR17.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp6, mY3jR17.dUI84());
                    function2AXYSYCVY = mY3jR17.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E6, mY3jR17.osx7Pl0E());
                    Bv3FS bv3FS6 = Bv3FS.eszJ2B0a;
                    JQAVH.MY3jR mY3jR18 = JQAVH.eszJ2B0a;
                    HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR18, 0.0f, 1, null), fQLLw0g3), j11, w7Cnq5IvfTYNl11), sFMiYaMK94T, 0);
                    JQAVH jqavhQ1ORKN6 = Db8eU7XV.q1ORKN(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR18, 0.0f, 1, null), 0.0f, 1, null), fQLLw0g7, 0.0f, 2, null);
                    RFQ3AA8 rfq3aa8OZ7qYn6 = mY3jR16.oZ7qYn();
                    final long j18 = j12;
                    Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit> function8 = new Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicatorKt$SfHorizontalScrollIndicator$1$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, SFMiYa sFMiYa3, int i35) {
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i35 & 6) == 0) {
                                i35 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                            }
                            if ((i35 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (Gyx10a.d3penA()) {
                                Gyx10a.rrOpSI(1354702075, i35, -1, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator.<anonymous>.<anonymous> (SfHorizontalScrollIndicator.kt:62)");
                            }
                            HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(BoxWithConstraints.dUI84(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(VX4rr.eLbhX59K(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(((GU39Hcg) RangesKt.coerceAtLeast(GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(BoxWithConstraints.ivfTYNl() - f2116)), GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(0)))).rJCQt16() * (iCoerceIn6 / 100.0f)), 0.0f, 2, null), f2116), fQLLw0g5), RFQ3AA8.eszJ2B0a.oZ7qYn()), j18, w7Cnq5IvfTYNl12), sFMiYa3, 0);
                            if (Gyx10a.d3penA()) {
                                Gyx10a.m7KrVcu();
                            }
                        }
                    };
                    float f2119 = fQLLw0g5;
                    VVpVRy.eszJ2B0a(jqavhQ1ORKN6, rfq3aa8OZ7qYn6, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1354702075, true, function8, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.dUI84();
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    f19 = fQLLw0g3;
                    f20 = fQLLw0g7;
                    f21 = f2119;
                    f22 = fQLLw0g6;
                    f23 = f2117;
                    f24 = f2118;
                    f25 = f2116;
                } else {
                    if (i34 != 0) {
                        jqavh2 = JQAVH.eszJ2B0a;
                    }
                    if (i17 != 0) {
                        fQLLw0g2 = GU39Hcg.qLLw0g(70);
                    } else {
                        fQLLw0g2 = f17;
                    }
                    if (i20 != 0) {
                        fQLLw0g3 = GU39Hcg.qLLw0g(i18);
                    } else {
                        fQLLw0g3 = f18;
                    }
                    if (i22 != 0) {
                        fQLLw0g4 = GU39Hcg.qLLw0g(9);
                    } else {
                        fQLLw0g4 = f12;
                    }
                    if (i24 != 0) {
                        fQLLw0g = GU39Hcg.qLLw0g(12);
                    }
                    if (i26 != 0) {
                        fQLLw0g5 = GU39Hcg.qLLw0g(4);
                    } else {
                        fQLLw0g5 = f14;
                    }
                    if (i28 != 0) {
                        fQLLw0g6 = GU39Hcg.qLLw0g(20);
                    } else {
                        fQLLw0g6 = f15;
                    }
                    final float f21110 = fQLLw0g;
                    float f21111 = fQLLw0g4;
                    if (i30 != 0) {
                        fQLLw0g7 = GU39Hcg.qLLw0g(2);
                    } else {
                        fQLLw0g7 = f16;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(1464429343, i16, i31, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator (SfHorizontalScrollIndicator.kt:38)");
                    }
                    final int iCoerceIn7 = RangesKt.coerceIn(i10, 0, 100);
                    W7Cnq5 w7Cnq5IvfTYNl13 = r11p5ikb.GU39Hcg.ivfTYNl(f21111);
                    final W7Cnq5 w7Cnq5IvfTYNl14 = r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g6);
                    JQAVH jqavhRjljd6i7 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(jqavh2, fQLLw0g2), fQLLw0g3);
                    RFQ3AA8.MY3jR mY3jR19 = RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdOZ7qYn7 = HicDZW.oZ7qYn(mY3jR19.yxejkub(), false);
                    iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
                    JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i7);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR110 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    float f21112 = fQLLw0g2;
                    function0EszJ2B0a = mY3jR110.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn7, mY3jR110.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR110.dUI84());
                    function2AXYSYCVY = mY3jR110.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E7, mY3jR110.osx7Pl0E());
                    Bv3FS bv3FS7 = Bv3FS.eszJ2B0a;
                    JQAVH.MY3jR mY3jR111 = JQAVH.eszJ2B0a;
                    HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR111, 0.0f, 1, null), fQLLw0g3), j11, w7Cnq5IvfTYNl13), sFMiYaMK94T, 0);
                    JQAVH jqavhQ1ORKN7 = Db8eU7XV.q1ORKN(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR111, 0.0f, 1, null), 0.0f, 1, null), fQLLw0g7, 0.0f, 2, null);
                    RFQ3AA8 rfq3aa8OZ7qYn7 = mY3jR19.oZ7qYn();
                    final long j19 = j12;
                    Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit> function9 = new Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicatorKt$SfHorizontalScrollIndicator$1$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, SFMiYa sFMiYa3, int i35) {
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i35 & 6) == 0) {
                                i35 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                            }
                            if ((i35 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (Gyx10a.d3penA()) {
                                Gyx10a.rrOpSI(1354702075, i35, -1, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator.<anonymous>.<anonymous> (SfHorizontalScrollIndicator.kt:62)");
                            }
                            HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(BoxWithConstraints.dUI84(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(VX4rr.eLbhX59K(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(((GU39Hcg) RangesKt.coerceAtLeast(GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(BoxWithConstraints.ivfTYNl() - f21110)), GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(0)))).rJCQt16() * (iCoerceIn7 / 100.0f)), 0.0f, 2, null), f21110), fQLLw0g5), RFQ3AA8.eszJ2B0a.oZ7qYn()), j19, w7Cnq5IvfTYNl14), sFMiYa3, 0);
                            if (Gyx10a.d3penA()) {
                                Gyx10a.m7KrVcu();
                            }
                        }
                    };
                    float f21113 = fQLLw0g5;
                    VVpVRy.eszJ2B0a(jqavhQ1ORKN7, rfq3aa8OZ7qYn7, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1354702075, true, function9, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.dUI84();
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    f19 = fQLLw0g3;
                    f20 = fQLLw0g7;
                    f21 = f21113;
                    f22 = fQLLw0g6;
                    f23 = f21111;
                    f24 = f21112;
                    f25 = f21110;
                }
                jqavh3 = jqavh2;
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.widgets.component.scrollindicator.MY3jR
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SfHorizontalScrollIndicatorKt.SfHorizontalScrollIndicator_6qxQ55A$lambda$1(i10, j10, j11, jqavh3, f24, f19, f23, f25, f21, f22, f20, i11, i12, i13, (SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i16 |= 24576;
            i18 = 6;
            f17 = f10;
            i20 = i13 & 32;
            if (i20 != 0) {
                i16 |= 196608;
                f18 = f11;
            } else {
                f18 = f11;
                if ((i11 & 196608) == 0) {
                    if (sFMiYaMK94T.oyaOvpOs(f18)) {
                        i21 = 131072;
                    } else {
                        i21 = 65536;
                    }
                    i16 |= i21;
                }
            }
            i22 = i13 & 64;
            if (i22 != 0) {
                i16 |= 1572864;
            } else if ((i11 & 1572864) == 0) {
                if (sFMiYaMK94T.oyaOvpOs(f12)) {
                    i23 = 1048576;
                } else {
                    i23 = 524288;
                }
                i16 |= i23;
            }
            i24 = 128 & i13;
            if (i24 != 0) {
                i16 |= 12582912;
                fQLLw0g = f13;
            } else {
                fQLLw0g = f13;
                if ((i11 & 12582912) == 0) {
                    if (sFMiYaMK94T.oyaOvpOs(fQLLw0g)) {
                        i25 = 8388608;
                    } else {
                        i25 = 4194304;
                    }
                    i16 |= i25;
                }
            }
            i26 = 256 & i13;
            if (i26 != 0) {
                if ((i11 & 100663296) == 0) {
                    if (sFMiYaMK94T.oyaOvpOs(f14)) {
                        i27 = 67108864;
                    } else {
                        i27 = 33554432;
                    }
                    i16 |= i27;
                }
                i28 = i13 & ConstantsKt.MINIMUM_BLOCK_SIZE;
                if (i28 != 0) {
                    i16 |= 805306368;
                } else if ((i11 & 805306368) != 0) {
                    if (sFMiYaMK94T.oyaOvpOs(f15)) {
                        i29 = 536870912;
                    } else {
                        i29 = 268435456;
                    }
                    i16 |= i29;
                }
                i30 = 1024 & i13;
                if (i30 != 0) {
                    if ((i12 & 6) == 0) {
                        if (sFMiYaMK94T.oyaOvpOs(f16)) {
                            i32 = 4;
                        } else {
                            i32 = 2;
                        }
                        i33 = i12 | i32;
                    } else {
                        i31 = i12;
                    }
                    if ((i16 & 306783379) != 306783378) {
                        if (i34 != 0) {
                            jqavh2 = JQAVH.eszJ2B0a;
                        }
                        if (i17 != 0) {
                            fQLLw0g2 = GU39Hcg.qLLw0g(70);
                        } else {
                            fQLLw0g2 = f17;
                        }
                        if (i20 != 0) {
                            fQLLw0g3 = GU39Hcg.qLLw0g(i18);
                        } else {
                            fQLLw0g3 = f18;
                        }
                        if (i22 != 0) {
                            fQLLw0g4 = GU39Hcg.qLLw0g(9);
                        } else {
                            fQLLw0g4 = f12;
                        }
                        if (i24 != 0) {
                            fQLLw0g = GU39Hcg.qLLw0g(12);
                        }
                        if (i26 != 0) {
                            fQLLw0g5 = GU39Hcg.qLLw0g(4);
                        } else {
                            fQLLw0g5 = f14;
                        }
                        if (i28 != 0) {
                            fQLLw0g6 = GU39Hcg.qLLw0g(20);
                        } else {
                            fQLLw0g6 = f15;
                        }
                        final float f21114 = fQLLw0g;
                        float f21115 = fQLLw0g4;
                        if (i30 != 0) {
                            fQLLw0g7 = GU39Hcg.qLLw0g(2);
                        } else {
                            fQLLw0g7 = f16;
                        }
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(1464429343, i16, i31, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator (SfHorizontalScrollIndicator.kt:38)");
                        }
                        final int iCoerceIn8 = RangesKt.coerceIn(i10, 0, 100);
                        W7Cnq5 w7Cnq5IvfTYNl15 = r11p5ikb.GU39Hcg.ivfTYNl(f21115);
                        final W7Cnq5 w7Cnq5IvfTYNl16 = r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g6);
                        JQAVH jqavhRjljd6i8 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(jqavh2, fQLLw0g2), fQLLw0g3);
                        RFQ3AA8.MY3jR mY3jR112 = RFQ3AA8.eszJ2B0a;
                        UvR31Td uvR31TdOZ7qYn8 = HicDZW.oZ7qYn(mY3jR112.yxejkub(), false);
                        iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        RkdvoZ rkdvoZZDWsfFRp8 = sFMiYaMK94T.zDWsfFRp();
                        JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i8);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR113 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        float f21116 = fQLLw0g2;
                        function0EszJ2B0a = mY3jR113.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn8, mY3jR113.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp8, mY3jR113.dUI84());
                        function2AXYSYCVY = mY3jR113.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E8, mY3jR113.osx7Pl0E());
                        Bv3FS bv3FS8 = Bv3FS.eszJ2B0a;
                        JQAVH.MY3jR mY3jR114 = JQAVH.eszJ2B0a;
                        HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR114, 0.0f, 1, null), fQLLw0g3), j11, w7Cnq5IvfTYNl15), sFMiYaMK94T, 0);
                        JQAVH jqavhQ1ORKN8 = Db8eU7XV.q1ORKN(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR114, 0.0f, 1, null), 0.0f, 1, null), fQLLw0g7, 0.0f, 2, null);
                        RFQ3AA8 rfq3aa8OZ7qYn8 = mY3jR112.oZ7qYn();
                        final long j110 = j12;
                        Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit> function10 = new Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicatorKt$SfHorizontalScrollIndicator$1$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, SFMiYa sFMiYa3, int i35) {
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i35 & 6) == 0) {
                                    i35 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                                }
                                if ((i35 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (Gyx10a.d3penA()) {
                                    Gyx10a.rrOpSI(1354702075, i35, -1, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator.<anonymous>.<anonymous> (SfHorizontalScrollIndicator.kt:62)");
                                }
                                HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(BoxWithConstraints.dUI84(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(VX4rr.eLbhX59K(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(((GU39Hcg) RangesKt.coerceAtLeast(GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(BoxWithConstraints.ivfTYNl() - f21114)), GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(0)))).rJCQt16() * (iCoerceIn8 / 100.0f)), 0.0f, 2, null), f21114), fQLLw0g5), RFQ3AA8.eszJ2B0a.oZ7qYn()), j110, w7Cnq5IvfTYNl16), sFMiYa3, 0);
                                if (Gyx10a.d3penA()) {
                                    Gyx10a.m7KrVcu();
                                }
                            }
                        };
                        float f21117 = fQLLw0g5;
                        VVpVRy.eszJ2B0a(jqavhQ1ORKN8, rfq3aa8OZ7qYn8, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1354702075, true, function10, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.dUI84();
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                        f19 = fQLLw0g3;
                        f20 = fQLLw0g7;
                        f21 = f21117;
                        f22 = fQLLw0g6;
                        f23 = f21115;
                        f24 = f21116;
                        f25 = f21114;
                    } else {
                        if (i34 != 0) {
                            jqavh2 = JQAVH.eszJ2B0a;
                        }
                        if (i17 != 0) {
                            fQLLw0g2 = GU39Hcg.qLLw0g(70);
                        } else {
                            fQLLw0g2 = f17;
                        }
                        if (i20 != 0) {
                            fQLLw0g3 = GU39Hcg.qLLw0g(i18);
                        } else {
                            fQLLw0g3 = f18;
                        }
                        if (i22 != 0) {
                            fQLLw0g4 = GU39Hcg.qLLw0g(9);
                        } else {
                            fQLLw0g4 = f12;
                        }
                        if (i24 != 0) {
                            fQLLw0g = GU39Hcg.qLLw0g(12);
                        }
                        if (i26 != 0) {
                            fQLLw0g5 = GU39Hcg.qLLw0g(4);
                        } else {
                            fQLLw0g5 = f14;
                        }
                        if (i28 != 0) {
                            fQLLw0g6 = GU39Hcg.qLLw0g(20);
                        } else {
                            fQLLw0g6 = f15;
                        }
                        final float f21118 = fQLLw0g;
                        float f21119 = fQLLw0g4;
                        if (i30 != 0) {
                            fQLLw0g7 = GU39Hcg.qLLw0g(2);
                        } else {
                            fQLLw0g7 = f16;
                        }
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(1464429343, i16, i31, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator (SfHorizontalScrollIndicator.kt:38)");
                        }
                        final int iCoerceIn9 = RangesKt.coerceIn(i10, 0, 100);
                        W7Cnq5 w7Cnq5IvfTYNl17 = r11p5ikb.GU39Hcg.ivfTYNl(f21119);
                        final W7Cnq5 w7Cnq5IvfTYNl18 = r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g6);
                        JQAVH jqavhRjljd6i9 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(jqavh2, fQLLw0g2), fQLLw0g3);
                        RFQ3AA8.MY3jR mY3jR115 = RFQ3AA8.eszJ2B0a;
                        UvR31Td uvR31TdOZ7qYn9 = HicDZW.oZ7qYn(mY3jR115.yxejkub(), false);
                        iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        RkdvoZ rkdvoZZDWsfFRp9 = sFMiYaMK94T.zDWsfFRp();
                        JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i9);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR116 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        float f211110 = fQLLw0g2;
                        function0EszJ2B0a = mY3jR116.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn9, mY3jR116.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp9, mY3jR116.dUI84());
                        function2AXYSYCVY = mY3jR116.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E9, mY3jR116.osx7Pl0E());
                        Bv3FS bv3FS9 = Bv3FS.eszJ2B0a;
                        JQAVH.MY3jR mY3jR117 = JQAVH.eszJ2B0a;
                        HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR117, 0.0f, 1, null), fQLLw0g3), j11, w7Cnq5IvfTYNl17), sFMiYaMK94T, 0);
                        JQAVH jqavhQ1ORKN9 = Db8eU7XV.q1ORKN(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR117, 0.0f, 1, null), 0.0f, 1, null), fQLLw0g7, 0.0f, 2, null);
                        RFQ3AA8 rfq3aa8OZ7qYn9 = mY3jR115.oZ7qYn();
                        final long j111 = j12;
                        Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit> function11 = new Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicatorKt$SfHorizontalScrollIndicator$1$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, SFMiYa sFMiYa3, int i35) {
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i35 & 6) == 0) {
                                    i35 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                                }
                                if ((i35 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (Gyx10a.d3penA()) {
                                    Gyx10a.rrOpSI(1354702075, i35, -1, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator.<anonymous>.<anonymous> (SfHorizontalScrollIndicator.kt:62)");
                                }
                                HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(BoxWithConstraints.dUI84(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(VX4rr.eLbhX59K(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(((GU39Hcg) RangesKt.coerceAtLeast(GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(BoxWithConstraints.ivfTYNl() - f21118)), GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(0)))).rJCQt16() * (iCoerceIn9 / 100.0f)), 0.0f, 2, null), f21118), fQLLw0g5), RFQ3AA8.eszJ2B0a.oZ7qYn()), j111, w7Cnq5IvfTYNl18), sFMiYa3, 0);
                                if (Gyx10a.d3penA()) {
                                    Gyx10a.m7KrVcu();
                                }
                            }
                        };
                        float f211111 = fQLLw0g5;
                        VVpVRy.eszJ2B0a(jqavhQ1ORKN9, rfq3aa8OZ7qYn9, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1354702075, true, function11, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.dUI84();
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                        f19 = fQLLw0g3;
                        f20 = fQLLw0g7;
                        f21 = f211111;
                        f22 = fQLLw0g6;
                        f23 = f21119;
                        f24 = f211110;
                        f25 = f21118;
                    }
                    jqavh3 = jqavh2;
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.widgets.component.scrollindicator.MY3jR
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return SfHorizontalScrollIndicatorKt.SfHorizontalScrollIndicator_6qxQ55A$lambda$1(i10, j10, j11, jqavh3, f24, f19, f23, f25, f21, f22, f20, i11, i12, i13, (SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i33 = i12 | 6;
                i31 = i33;
                if ((i16 & 306783379) != 306783378) {
                    if (i34 != 0) {
                        jqavh2 = JQAVH.eszJ2B0a;
                    }
                    if (i17 != 0) {
                        fQLLw0g2 = GU39Hcg.qLLw0g(70);
                    } else {
                        fQLLw0g2 = f17;
                    }
                    if (i20 != 0) {
                        fQLLw0g3 = GU39Hcg.qLLw0g(i18);
                    } else {
                        fQLLw0g3 = f18;
                    }
                    if (i22 != 0) {
                        fQLLw0g4 = GU39Hcg.qLLw0g(9);
                    } else {
                        fQLLw0g4 = f12;
                    }
                    if (i24 != 0) {
                        fQLLw0g = GU39Hcg.qLLw0g(12);
                    }
                    if (i26 != 0) {
                        fQLLw0g5 = GU39Hcg.qLLw0g(4);
                    } else {
                        fQLLw0g5 = f14;
                    }
                    if (i28 != 0) {
                        fQLLw0g6 = GU39Hcg.qLLw0g(20);
                    } else {
                        fQLLw0g6 = f15;
                    }
                    final float f211112 = fQLLw0g;
                    float f211113 = fQLLw0g4;
                    if (i30 != 0) {
                        fQLLw0g7 = GU39Hcg.qLLw0g(2);
                    } else {
                        fQLLw0g7 = f16;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(1464429343, i16, i31, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator (SfHorizontalScrollIndicator.kt:38)");
                    }
                    final int iCoerceIn10 = RangesKt.coerceIn(i10, 0, 100);
                    W7Cnq5 w7Cnq5IvfTYNl19 = r11p5ikb.GU39Hcg.ivfTYNl(f211113);
                    final W7Cnq5 w7Cnq5IvfTYNl110 = r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g6);
                    JQAVH jqavhRjljd6i10 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(jqavh2, fQLLw0g2), fQLLw0g3);
                    RFQ3AA8.MY3jR mY3jR118 = RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdOZ7qYn10 = HicDZW.oZ7qYn(mY3jR118.yxejkub(), false);
                    iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp10 = sFMiYaMK94T.zDWsfFRp();
                    JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i10);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR119 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    float f211114 = fQLLw0g2;
                    function0EszJ2B0a = mY3jR119.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn10, mY3jR119.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp10, mY3jR119.dUI84());
                    function2AXYSYCVY = mY3jR119.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E10, mY3jR119.osx7Pl0E());
                    Bv3FS bv3FS10 = Bv3FS.eszJ2B0a;
                    JQAVH.MY3jR mY3jR1110 = JQAVH.eszJ2B0a;
                    HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR1110, 0.0f, 1, null), fQLLw0g3), j11, w7Cnq5IvfTYNl19), sFMiYaMK94T, 0);
                    JQAVH jqavhQ1ORKN10 = Db8eU7XV.q1ORKN(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR1110, 0.0f, 1, null), 0.0f, 1, null), fQLLw0g7, 0.0f, 2, null);
                    RFQ3AA8 rfq3aa8OZ7qYn10 = mY3jR118.oZ7qYn();
                    final long j112 = j12;
                    Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit> function12 = new Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicatorKt$SfHorizontalScrollIndicator$1$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, SFMiYa sFMiYa3, int i35) {
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i35 & 6) == 0) {
                                i35 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                            }
                            if ((i35 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (Gyx10a.d3penA()) {
                                Gyx10a.rrOpSI(1354702075, i35, -1, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator.<anonymous>.<anonymous> (SfHorizontalScrollIndicator.kt:62)");
                            }
                            HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(BoxWithConstraints.dUI84(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(VX4rr.eLbhX59K(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(((GU39Hcg) RangesKt.coerceAtLeast(GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(BoxWithConstraints.ivfTYNl() - f211112)), GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(0)))).rJCQt16() * (iCoerceIn10 / 100.0f)), 0.0f, 2, null), f211112), fQLLw0g5), RFQ3AA8.eszJ2B0a.oZ7qYn()), j112, w7Cnq5IvfTYNl110), sFMiYa3, 0);
                            if (Gyx10a.d3penA()) {
                                Gyx10a.m7KrVcu();
                            }
                        }
                    };
                    float f211115 = fQLLw0g5;
                    VVpVRy.eszJ2B0a(jqavhQ1ORKN10, rfq3aa8OZ7qYn10, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1354702075, true, function12, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.dUI84();
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    f19 = fQLLw0g3;
                    f20 = fQLLw0g7;
                    f21 = f211115;
                    f22 = fQLLw0g6;
                    f23 = f211113;
                    f24 = f211114;
                    f25 = f211112;
                } else {
                    if (i34 != 0) {
                        jqavh2 = JQAVH.eszJ2B0a;
                    }
                    if (i17 != 0) {
                        fQLLw0g2 = GU39Hcg.qLLw0g(70);
                    } else {
                        fQLLw0g2 = f17;
                    }
                    if (i20 != 0) {
                        fQLLw0g3 = GU39Hcg.qLLw0g(i18);
                    } else {
                        fQLLw0g3 = f18;
                    }
                    if (i22 != 0) {
                        fQLLw0g4 = GU39Hcg.qLLw0g(9);
                    } else {
                        fQLLw0g4 = f12;
                    }
                    if (i24 != 0) {
                        fQLLw0g = GU39Hcg.qLLw0g(12);
                    }
                    if (i26 != 0) {
                        fQLLw0g5 = GU39Hcg.qLLw0g(4);
                    } else {
                        fQLLw0g5 = f14;
                    }
                    if (i28 != 0) {
                        fQLLw0g6 = GU39Hcg.qLLw0g(20);
                    } else {
                        fQLLw0g6 = f15;
                    }
                    final float f211116 = fQLLw0g;
                    float f211117 = fQLLw0g4;
                    if (i30 != 0) {
                        fQLLw0g7 = GU39Hcg.qLLw0g(2);
                    } else {
                        fQLLw0g7 = f16;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(1464429343, i16, i31, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator (SfHorizontalScrollIndicator.kt:38)");
                    }
                    final int iCoerceIn11 = RangesKt.coerceIn(i10, 0, 100);
                    W7Cnq5 w7Cnq5IvfTYNl111 = r11p5ikb.GU39Hcg.ivfTYNl(f211117);
                    final W7Cnq5 w7Cnq5IvfTYNl112 = r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g6);
                    JQAVH jqavhRjljd6i11 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(jqavh2, fQLLw0g2), fQLLw0g3);
                    RFQ3AA8.MY3jR mY3jR1111 = RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdOZ7qYn11 = HicDZW.oZ7qYn(mY3jR1111.yxejkub(), false);
                    iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp11 = sFMiYaMK94T.zDWsfFRp();
                    JQAVH jqavhOsx7Pl0E11 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i11);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1112 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    float f211118 = fQLLw0g2;
                    function0EszJ2B0a = mY3jR1112.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn11, mY3jR1112.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp11, mY3jR1112.dUI84());
                    function2AXYSYCVY = mY3jR1112.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11, mY3jR1112.osx7Pl0E());
                    Bv3FS bv3FS11 = Bv3FS.eszJ2B0a;
                    JQAVH.MY3jR mY3jR1113 = JQAVH.eszJ2B0a;
                    HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR1113, 0.0f, 1, null), fQLLw0g3), j11, w7Cnq5IvfTYNl111), sFMiYaMK94T, 0);
                    JQAVH jqavhQ1ORKN11 = Db8eU7XV.q1ORKN(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR1113, 0.0f, 1, null), 0.0f, 1, null), fQLLw0g7, 0.0f, 2, null);
                    RFQ3AA8 rfq3aa8OZ7qYn11 = mY3jR1111.oZ7qYn();
                    final long j113 = j12;
                    Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit> function13 = new Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicatorKt$SfHorizontalScrollIndicator$1$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, SFMiYa sFMiYa3, int i35) {
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i35 & 6) == 0) {
                                i35 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                            }
                            if ((i35 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (Gyx10a.d3penA()) {
                                Gyx10a.rrOpSI(1354702075, i35, -1, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator.<anonymous>.<anonymous> (SfHorizontalScrollIndicator.kt:62)");
                            }
                            HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(BoxWithConstraints.dUI84(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(VX4rr.eLbhX59K(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(((GU39Hcg) RangesKt.coerceAtLeast(GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(BoxWithConstraints.ivfTYNl() - f211116)), GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(0)))).rJCQt16() * (iCoerceIn11 / 100.0f)), 0.0f, 2, null), f211116), fQLLw0g5), RFQ3AA8.eszJ2B0a.oZ7qYn()), j113, w7Cnq5IvfTYNl112), sFMiYa3, 0);
                            if (Gyx10a.d3penA()) {
                                Gyx10a.m7KrVcu();
                            }
                        }
                    };
                    float f211119 = fQLLw0g5;
                    VVpVRy.eszJ2B0a(jqavhQ1ORKN11, rfq3aa8OZ7qYn11, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1354702075, true, function13, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.dUI84();
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    f19 = fQLLw0g3;
                    f20 = fQLLw0g7;
                    f21 = f211119;
                    f22 = fQLLw0g6;
                    f23 = f211117;
                    f24 = f211118;
                    f25 = f211116;
                }
                jqavh3 = jqavh2;
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.widgets.component.scrollindicator.MY3jR
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SfHorizontalScrollIndicatorKt.SfHorizontalScrollIndicator_6qxQ55A$lambda$1(i10, j10, j11, jqavh3, f24, f19, f23, f25, f21, f22, f20, i11, i12, i13, (SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i16 |= 100663296;
            i28 = i13 & ConstantsKt.MINIMUM_BLOCK_SIZE;
            if (i28 != 0) {
                i16 |= 805306368;
            } else if ((i11 & 805306368) != 0) {
                if (sFMiYaMK94T.oyaOvpOs(f15)) {
                    i29 = 536870912;
                } else {
                    i29 = 268435456;
                }
                i16 |= i29;
            }
            i30 = 1024 & i13;
            if (i30 != 0) {
                if ((i12 & 6) == 0) {
                    if (sFMiYaMK94T.oyaOvpOs(f16)) {
                        i32 = 4;
                    } else {
                        i32 = 2;
                    }
                    i33 = i12 | i32;
                } else {
                    i31 = i12;
                }
                if ((i16 & 306783379) != 306783378) {
                    if (i34 != 0) {
                        jqavh2 = JQAVH.eszJ2B0a;
                    }
                    if (i17 != 0) {
                        fQLLw0g2 = GU39Hcg.qLLw0g(70);
                    } else {
                        fQLLw0g2 = f17;
                    }
                    if (i20 != 0) {
                        fQLLw0g3 = GU39Hcg.qLLw0g(i18);
                    } else {
                        fQLLw0g3 = f18;
                    }
                    if (i22 != 0) {
                        fQLLw0g4 = GU39Hcg.qLLw0g(9);
                    } else {
                        fQLLw0g4 = f12;
                    }
                    if (i24 != 0) {
                        fQLLw0g = GU39Hcg.qLLw0g(12);
                    }
                    if (i26 != 0) {
                        fQLLw0g5 = GU39Hcg.qLLw0g(4);
                    } else {
                        fQLLw0g5 = f14;
                    }
                    if (i28 != 0) {
                        fQLLw0g6 = GU39Hcg.qLLw0g(20);
                    } else {
                        fQLLw0g6 = f15;
                    }
                    final float f2111110 = fQLLw0g;
                    float f2111111 = fQLLw0g4;
                    if (i30 != 0) {
                        fQLLw0g7 = GU39Hcg.qLLw0g(2);
                    } else {
                        fQLLw0g7 = f16;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(1464429343, i16, i31, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator (SfHorizontalScrollIndicator.kt:38)");
                    }
                    final int iCoerceIn12 = RangesKt.coerceIn(i10, 0, 100);
                    W7Cnq5 w7Cnq5IvfTYNl113 = r11p5ikb.GU39Hcg.ivfTYNl(f2111111);
                    final W7Cnq5 w7Cnq5IvfTYNl114 = r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g6);
                    JQAVH jqavhRjljd6i12 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(jqavh2, fQLLw0g2), fQLLw0g3);
                    RFQ3AA8.MY3jR mY3jR1114 = RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdOZ7qYn12 = HicDZW.oZ7qYn(mY3jR1114.yxejkub(), false);
                    iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp12 = sFMiYaMK94T.zDWsfFRp();
                    JQAVH jqavhOsx7Pl0E12 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i12);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1115 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    float f2111112 = fQLLw0g2;
                    function0EszJ2B0a = mY3jR1115.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn12, mY3jR1115.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp12, mY3jR1115.dUI84());
                    function2AXYSYCVY = mY3jR1115.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E12, mY3jR1115.osx7Pl0E());
                    Bv3FS bv3FS12 = Bv3FS.eszJ2B0a;
                    JQAVH.MY3jR mY3jR1116 = JQAVH.eszJ2B0a;
                    HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR1116, 0.0f, 1, null), fQLLw0g3), j11, w7Cnq5IvfTYNl113), sFMiYaMK94T, 0);
                    JQAVH jqavhQ1ORKN12 = Db8eU7XV.q1ORKN(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR1116, 0.0f, 1, null), 0.0f, 1, null), fQLLw0g7, 0.0f, 2, null);
                    RFQ3AA8 rfq3aa8OZ7qYn12 = mY3jR1114.oZ7qYn();
                    final long j114 = j12;
                    Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit> function14 = new Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicatorKt$SfHorizontalScrollIndicator$1$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, SFMiYa sFMiYa3, int i35) {
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i35 & 6) == 0) {
                                i35 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                            }
                            if ((i35 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (Gyx10a.d3penA()) {
                                Gyx10a.rrOpSI(1354702075, i35, -1, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator.<anonymous>.<anonymous> (SfHorizontalScrollIndicator.kt:62)");
                            }
                            HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(BoxWithConstraints.dUI84(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(VX4rr.eLbhX59K(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(((GU39Hcg) RangesKt.coerceAtLeast(GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(BoxWithConstraints.ivfTYNl() - f2111110)), GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(0)))).rJCQt16() * (iCoerceIn12 / 100.0f)), 0.0f, 2, null), f2111110), fQLLw0g5), RFQ3AA8.eszJ2B0a.oZ7qYn()), j114, w7Cnq5IvfTYNl114), sFMiYa3, 0);
                            if (Gyx10a.d3penA()) {
                                Gyx10a.m7KrVcu();
                            }
                        }
                    };
                    float f2111113 = fQLLw0g5;
                    VVpVRy.eszJ2B0a(jqavhQ1ORKN12, rfq3aa8OZ7qYn12, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1354702075, true, function14, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.dUI84();
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    f19 = fQLLw0g3;
                    f20 = fQLLw0g7;
                    f21 = f2111113;
                    f22 = fQLLw0g6;
                    f23 = f2111111;
                    f24 = f2111112;
                    f25 = f2111110;
                } else {
                    if (i34 != 0) {
                        jqavh2 = JQAVH.eszJ2B0a;
                    }
                    if (i17 != 0) {
                        fQLLw0g2 = GU39Hcg.qLLw0g(70);
                    } else {
                        fQLLw0g2 = f17;
                    }
                    if (i20 != 0) {
                        fQLLw0g3 = GU39Hcg.qLLw0g(i18);
                    } else {
                        fQLLw0g3 = f18;
                    }
                    if (i22 != 0) {
                        fQLLw0g4 = GU39Hcg.qLLw0g(9);
                    } else {
                        fQLLw0g4 = f12;
                    }
                    if (i24 != 0) {
                        fQLLw0g = GU39Hcg.qLLw0g(12);
                    }
                    if (i26 != 0) {
                        fQLLw0g5 = GU39Hcg.qLLw0g(4);
                    } else {
                        fQLLw0g5 = f14;
                    }
                    if (i28 != 0) {
                        fQLLw0g6 = GU39Hcg.qLLw0g(20);
                    } else {
                        fQLLw0g6 = f15;
                    }
                    final float f2111114 = fQLLw0g;
                    float f2111115 = fQLLw0g4;
                    if (i30 != 0) {
                        fQLLw0g7 = GU39Hcg.qLLw0g(2);
                    } else {
                        fQLLw0g7 = f16;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(1464429343, i16, i31, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator (SfHorizontalScrollIndicator.kt:38)");
                    }
                    final int iCoerceIn13 = RangesKt.coerceIn(i10, 0, 100);
                    W7Cnq5 w7Cnq5IvfTYNl115 = r11p5ikb.GU39Hcg.ivfTYNl(f2111115);
                    final W7Cnq5 w7Cnq5IvfTYNl116 = r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g6);
                    JQAVH jqavhRjljd6i13 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(jqavh2, fQLLw0g2), fQLLw0g3);
                    RFQ3AA8.MY3jR mY3jR1117 = RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdOZ7qYn13 = HicDZW.oZ7qYn(mY3jR1117.yxejkub(), false);
                    iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp13 = sFMiYaMK94T.zDWsfFRp();
                    JQAVH jqavhOsx7Pl0E13 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i13);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1118 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    float f2111116 = fQLLw0g2;
                    function0EszJ2B0a = mY3jR1118.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn13, mY3jR1118.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp13, mY3jR1118.dUI84());
                    function2AXYSYCVY = mY3jR1118.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E13, mY3jR1118.osx7Pl0E());
                    Bv3FS bv3FS13 = Bv3FS.eszJ2B0a;
                    JQAVH.MY3jR mY3jR1119 = JQAVH.eszJ2B0a;
                    HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR1119, 0.0f, 1, null), fQLLw0g3), j11, w7Cnq5IvfTYNl115), sFMiYaMK94T, 0);
                    JQAVH jqavhQ1ORKN13 = Db8eU7XV.q1ORKN(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR1119, 0.0f, 1, null), 0.0f, 1, null), fQLLw0g7, 0.0f, 2, null);
                    RFQ3AA8 rfq3aa8OZ7qYn13 = mY3jR1117.oZ7qYn();
                    final long j115 = j12;
                    Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit> function15 = new Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicatorKt$SfHorizontalScrollIndicator$1$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, SFMiYa sFMiYa3, int i35) {
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i35 & 6) == 0) {
                                i35 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                            }
                            if ((i35 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (Gyx10a.d3penA()) {
                                Gyx10a.rrOpSI(1354702075, i35, -1, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator.<anonymous>.<anonymous> (SfHorizontalScrollIndicator.kt:62)");
                            }
                            HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(BoxWithConstraints.dUI84(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(VX4rr.eLbhX59K(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(((GU39Hcg) RangesKt.coerceAtLeast(GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(BoxWithConstraints.ivfTYNl() - f2111114)), GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(0)))).rJCQt16() * (iCoerceIn13 / 100.0f)), 0.0f, 2, null), f2111114), fQLLw0g5), RFQ3AA8.eszJ2B0a.oZ7qYn()), j115, w7Cnq5IvfTYNl116), sFMiYa3, 0);
                            if (Gyx10a.d3penA()) {
                                Gyx10a.m7KrVcu();
                            }
                        }
                    };
                    float f2111117 = fQLLw0g5;
                    VVpVRy.eszJ2B0a(jqavhQ1ORKN13, rfq3aa8OZ7qYn13, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1354702075, true, function15, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.dUI84();
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    f19 = fQLLw0g3;
                    f20 = fQLLw0g7;
                    f21 = f2111117;
                    f22 = fQLLw0g6;
                    f23 = f2111115;
                    f24 = f2111116;
                    f25 = f2111114;
                }
                jqavh3 = jqavh2;
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.widgets.component.scrollindicator.MY3jR
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SfHorizontalScrollIndicatorKt.SfHorizontalScrollIndicator_6qxQ55A$lambda$1(i10, j10, j11, jqavh3, f24, f19, f23, f25, f21, f22, f20, i11, i12, i13, (SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i33 = i12 | 6;
            i31 = i33;
            if ((i16 & 306783379) != 306783378) {
                if (i34 != 0) {
                    jqavh2 = JQAVH.eszJ2B0a;
                }
                if (i17 != 0) {
                    fQLLw0g2 = GU39Hcg.qLLw0g(70);
                } else {
                    fQLLw0g2 = f17;
                }
                if (i20 != 0) {
                    fQLLw0g3 = GU39Hcg.qLLw0g(i18);
                } else {
                    fQLLw0g3 = f18;
                }
                if (i22 != 0) {
                    fQLLw0g4 = GU39Hcg.qLLw0g(9);
                } else {
                    fQLLw0g4 = f12;
                }
                if (i24 != 0) {
                    fQLLw0g = GU39Hcg.qLLw0g(12);
                }
                if (i26 != 0) {
                    fQLLw0g5 = GU39Hcg.qLLw0g(4);
                } else {
                    fQLLw0g5 = f14;
                }
                if (i28 != 0) {
                    fQLLw0g6 = GU39Hcg.qLLw0g(20);
                } else {
                    fQLLw0g6 = f15;
                }
                final float f2111118 = fQLLw0g;
                float f2111119 = fQLLw0g4;
                if (i30 != 0) {
                    fQLLw0g7 = GU39Hcg.qLLw0g(2);
                } else {
                    fQLLw0g7 = f16;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(1464429343, i16, i31, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator (SfHorizontalScrollIndicator.kt:38)");
                }
                final int iCoerceIn14 = RangesKt.coerceIn(i10, 0, 100);
                W7Cnq5 w7Cnq5IvfTYNl117 = r11p5ikb.GU39Hcg.ivfTYNl(f2111119);
                final W7Cnq5 w7Cnq5IvfTYNl118 = r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g6);
                JQAVH jqavhRjljd6i14 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(jqavh2, fQLLw0g2), fQLLw0g3);
                RFQ3AA8.MY3jR mY3jR11110 = RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdOZ7qYn14 = HicDZW.oZ7qYn(mY3jR11110.yxejkub(), false);
                iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp14 = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E14 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i14);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11111 = androidx.compose.ui.node.W7Cnq5.dUI84;
                float f21111110 = fQLLw0g2;
                function0EszJ2B0a = mY3jR11111.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn14, mY3jR11111.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp14, mY3jR11111.dUI84());
                function2AXYSYCVY = mY3jR11111.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E14, mY3jR11111.osx7Pl0E());
                Bv3FS bv3FS14 = Bv3FS.eszJ2B0a;
                JQAVH.MY3jR mY3jR11112 = JQAVH.eszJ2B0a;
                HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR11112, 0.0f, 1, null), fQLLw0g3), j11, w7Cnq5IvfTYNl117), sFMiYaMK94T, 0);
                JQAVH jqavhQ1ORKN14 = Db8eU7XV.q1ORKN(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR11112, 0.0f, 1, null), 0.0f, 1, null), fQLLw0g7, 0.0f, 2, null);
                RFQ3AA8 rfq3aa8OZ7qYn14 = mY3jR11110.oZ7qYn();
                final long j116 = j12;
                Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit> function16 = new Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicatorKt$SfHorizontalScrollIndicator$1$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, SFMiYa sFMiYa4, Integer num) {
                        invoke(sFMiYa3, sFMiYa4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, SFMiYa sFMiYa3, int i35) {
                        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i35 & 6) == 0) {
                            i35 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                        }
                        if ((i35 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                            sFMiYa3.qLLw0g();
                            return;
                        }
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(1354702075, i35, -1, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator.<anonymous>.<anonymous> (SfHorizontalScrollIndicator.kt:62)");
                        }
                        HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(BoxWithConstraints.dUI84(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(VX4rr.eLbhX59K(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(((GU39Hcg) RangesKt.coerceAtLeast(GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(BoxWithConstraints.ivfTYNl() - f2111118)), GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(0)))).rJCQt16() * (iCoerceIn14 / 100.0f)), 0.0f, 2, null), f2111118), fQLLw0g5), RFQ3AA8.eszJ2B0a.oZ7qYn()), j116, w7Cnq5IvfTYNl118), sFMiYa3, 0);
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                    }
                };
                float f21111111 = fQLLw0g5;
                VVpVRy.eszJ2B0a(jqavhQ1ORKN14, rfq3aa8OZ7qYn14, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1354702075, true, function16, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.dUI84();
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                f19 = fQLLw0g3;
                f20 = fQLLw0g7;
                f21 = f21111111;
                f22 = fQLLw0g6;
                f23 = f2111119;
                f24 = f21111110;
                f25 = f2111118;
            } else {
                if (i34 != 0) {
                    jqavh2 = JQAVH.eszJ2B0a;
                }
                if (i17 != 0) {
                    fQLLw0g2 = GU39Hcg.qLLw0g(70);
                } else {
                    fQLLw0g2 = f17;
                }
                if (i20 != 0) {
                    fQLLw0g3 = GU39Hcg.qLLw0g(i18);
                } else {
                    fQLLw0g3 = f18;
                }
                if (i22 != 0) {
                    fQLLw0g4 = GU39Hcg.qLLw0g(9);
                } else {
                    fQLLw0g4 = f12;
                }
                if (i24 != 0) {
                    fQLLw0g = GU39Hcg.qLLw0g(12);
                }
                if (i26 != 0) {
                    fQLLw0g5 = GU39Hcg.qLLw0g(4);
                } else {
                    fQLLw0g5 = f14;
                }
                if (i28 != 0) {
                    fQLLw0g6 = GU39Hcg.qLLw0g(20);
                } else {
                    fQLLw0g6 = f15;
                }
                final float f21111112 = fQLLw0g;
                float f21111113 = fQLLw0g4;
                if (i30 != 0) {
                    fQLLw0g7 = GU39Hcg.qLLw0g(2);
                } else {
                    fQLLw0g7 = f16;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(1464429343, i16, i31, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator (SfHorizontalScrollIndicator.kt:38)");
                }
                final int iCoerceIn15 = RangesKt.coerceIn(i10, 0, 100);
                W7Cnq5 w7Cnq5IvfTYNl119 = r11p5ikb.GU39Hcg.ivfTYNl(f21111113);
                final W7Cnq5 w7Cnq5IvfTYNl1110 = r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g6);
                JQAVH jqavhRjljd6i15 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(jqavh2, fQLLw0g2), fQLLw0g3);
                RFQ3AA8.MY3jR mY3jR11113 = RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdOZ7qYn15 = HicDZW.oZ7qYn(mY3jR11113.yxejkub(), false);
                iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp15 = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E15 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i15);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11114 = androidx.compose.ui.node.W7Cnq5.dUI84;
                float f21111114 = fQLLw0g2;
                function0EszJ2B0a = mY3jR11114.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn15, mY3jR11114.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp15, mY3jR11114.dUI84());
                function2AXYSYCVY = mY3jR11114.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E15, mY3jR11114.osx7Pl0E());
                Bv3FS bv3FS15 = Bv3FS.eszJ2B0a;
                JQAVH.MY3jR mY3jR11115 = JQAVH.eszJ2B0a;
                HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR11115, 0.0f, 1, null), fQLLw0g3), j11, w7Cnq5IvfTYNl119), sFMiYaMK94T, 0);
                JQAVH jqavhQ1ORKN15 = Db8eU7XV.q1ORKN(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR11115, 0.0f, 1, null), 0.0f, 1, null), fQLLw0g7, 0.0f, 2, null);
                RFQ3AA8 rfq3aa8OZ7qYn15 = mY3jR11113.oZ7qYn();
                final long j117 = j12;
                Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit> function17 = new Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicatorKt$SfHorizontalScrollIndicator$1$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, SFMiYa sFMiYa4, Integer num) {
                        invoke(sFMiYa3, sFMiYa4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, SFMiYa sFMiYa3, int i35) {
                        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i35 & 6) == 0) {
                            i35 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                        }
                        if ((i35 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                            sFMiYa3.qLLw0g();
                            return;
                        }
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(1354702075, i35, -1, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator.<anonymous>.<anonymous> (SfHorizontalScrollIndicator.kt:62)");
                        }
                        HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(BoxWithConstraints.dUI84(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(VX4rr.eLbhX59K(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(((GU39Hcg) RangesKt.coerceAtLeast(GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(BoxWithConstraints.ivfTYNl() - f21111112)), GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(0)))).rJCQt16() * (iCoerceIn15 / 100.0f)), 0.0f, 2, null), f21111112), fQLLw0g5), RFQ3AA8.eszJ2B0a.oZ7qYn()), j117, w7Cnq5IvfTYNl1110), sFMiYa3, 0);
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                    }
                };
                float f21111115 = fQLLw0g5;
                VVpVRy.eszJ2B0a(jqavhQ1ORKN15, rfq3aa8OZ7qYn15, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1354702075, true, function17, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.dUI84();
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                f19 = fQLLw0g3;
                f20 = fQLLw0g7;
                f21 = f21111115;
                f22 = fQLLw0g6;
                f23 = f21111113;
                f24 = f21111114;
                f25 = f21111112;
            }
            jqavh3 = jqavh2;
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.widgets.component.scrollindicator.MY3jR
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SfHorizontalScrollIndicatorKt.SfHorizontalScrollIndicator_6qxQ55A$lambda$1(i10, j10, j11, jqavh3, f24, f19, f23, f25, f21, f22, f20, i11, i12, i13, (SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i16 |= 3072;
        jqavh2 = jqavh;
        i17 = i13 & 16;
        if (i17 != 0) {
            i18 = 6;
            if ((i11 & 24576) == 0) {
                f17 = f10;
                if (sFMiYaMK94T.oyaOvpOs(f17)) {
                    i19 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i19 = 8192;
                }
                i16 |= i19;
            }
            i20 = i13 & 32;
            if (i20 != 0) {
                i16 |= 196608;
                f18 = f11;
            } else {
                f18 = f11;
                if ((i11 & 196608) == 0) {
                    if (sFMiYaMK94T.oyaOvpOs(f18)) {
                        i21 = 131072;
                    } else {
                        i21 = 65536;
                    }
                    i16 |= i21;
                }
            }
            i22 = i13 & 64;
            if (i22 != 0) {
                i16 |= 1572864;
            } else if ((i11 & 1572864) == 0) {
                if (sFMiYaMK94T.oyaOvpOs(f12)) {
                    i23 = 1048576;
                } else {
                    i23 = 524288;
                }
                i16 |= i23;
            }
            i24 = 128 & i13;
            if (i24 != 0) {
                i16 |= 12582912;
                fQLLw0g = f13;
            } else {
                fQLLw0g = f13;
                if ((i11 & 12582912) == 0) {
                    if (sFMiYaMK94T.oyaOvpOs(fQLLw0g)) {
                        i25 = 8388608;
                    } else {
                        i25 = 4194304;
                    }
                    i16 |= i25;
                }
            }
            i26 = 256 & i13;
            if (i26 != 0) {
                if ((i11 & 100663296) == 0) {
                    if (sFMiYaMK94T.oyaOvpOs(f14)) {
                        i27 = 67108864;
                    } else {
                        i27 = 33554432;
                    }
                    i16 |= i27;
                }
                i28 = i13 & ConstantsKt.MINIMUM_BLOCK_SIZE;
                if (i28 != 0) {
                    i16 |= 805306368;
                } else if ((i11 & 805306368) != 0) {
                    if (sFMiYaMK94T.oyaOvpOs(f15)) {
                        i29 = 536870912;
                    } else {
                        i29 = 268435456;
                    }
                    i16 |= i29;
                }
                i30 = 1024 & i13;
                if (i30 != 0) {
                    if ((i12 & 6) == 0) {
                        if (sFMiYaMK94T.oyaOvpOs(f16)) {
                            i32 = 4;
                        } else {
                            i32 = 2;
                        }
                        i33 = i12 | i32;
                    } else {
                        i31 = i12;
                    }
                    if ((i16 & 306783379) != 306783378) {
                        if (i34 != 0) {
                            jqavh2 = JQAVH.eszJ2B0a;
                        }
                        if (i17 != 0) {
                            fQLLw0g2 = GU39Hcg.qLLw0g(70);
                        } else {
                            fQLLw0g2 = f17;
                        }
                        if (i20 != 0) {
                            fQLLw0g3 = GU39Hcg.qLLw0g(i18);
                        } else {
                            fQLLw0g3 = f18;
                        }
                        if (i22 != 0) {
                            fQLLw0g4 = GU39Hcg.qLLw0g(9);
                        } else {
                            fQLLw0g4 = f12;
                        }
                        if (i24 != 0) {
                            fQLLw0g = GU39Hcg.qLLw0g(12);
                        }
                        if (i26 != 0) {
                            fQLLw0g5 = GU39Hcg.qLLw0g(4);
                        } else {
                            fQLLw0g5 = f14;
                        }
                        if (i28 != 0) {
                            fQLLw0g6 = GU39Hcg.qLLw0g(20);
                        } else {
                            fQLLw0g6 = f15;
                        }
                        final float f21111116 = fQLLw0g;
                        float f21111117 = fQLLw0g4;
                        if (i30 != 0) {
                            fQLLw0g7 = GU39Hcg.qLLw0g(2);
                        } else {
                            fQLLw0g7 = f16;
                        }
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(1464429343, i16, i31, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator (SfHorizontalScrollIndicator.kt:38)");
                        }
                        final int iCoerceIn16 = RangesKt.coerceIn(i10, 0, 100);
                        W7Cnq5 w7Cnq5IvfTYNl1111 = r11p5ikb.GU39Hcg.ivfTYNl(f21111117);
                        final W7Cnq5 w7Cnq5IvfTYNl1112 = r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g6);
                        JQAVH jqavhRjljd6i16 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(jqavh2, fQLLw0g2), fQLLw0g3);
                        RFQ3AA8.MY3jR mY3jR11116 = RFQ3AA8.eszJ2B0a;
                        UvR31Td uvR31TdOZ7qYn16 = HicDZW.oZ7qYn(mY3jR11116.yxejkub(), false);
                        iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        RkdvoZ rkdvoZZDWsfFRp16 = sFMiYaMK94T.zDWsfFRp();
                        JQAVH jqavhOsx7Pl0E16 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i16);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11117 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        float f21111118 = fQLLw0g2;
                        function0EszJ2B0a = mY3jR11117.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn16, mY3jR11117.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp16, mY3jR11117.dUI84());
                        function2AXYSYCVY = mY3jR11117.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E16, mY3jR11117.osx7Pl0E());
                        Bv3FS bv3FS16 = Bv3FS.eszJ2B0a;
                        JQAVH.MY3jR mY3jR11118 = JQAVH.eszJ2B0a;
                        HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR11118, 0.0f, 1, null), fQLLw0g3), j11, w7Cnq5IvfTYNl1111), sFMiYaMK94T, 0);
                        JQAVH jqavhQ1ORKN16 = Db8eU7XV.q1ORKN(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR11118, 0.0f, 1, null), 0.0f, 1, null), fQLLw0g7, 0.0f, 2, null);
                        RFQ3AA8 rfq3aa8OZ7qYn16 = mY3jR11116.oZ7qYn();
                        final long j118 = j12;
                        Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit> function18 = new Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicatorKt$SfHorizontalScrollIndicator$1$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, SFMiYa sFMiYa3, int i35) {
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i35 & 6) == 0) {
                                    i35 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                                }
                                if ((i35 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (Gyx10a.d3penA()) {
                                    Gyx10a.rrOpSI(1354702075, i35, -1, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator.<anonymous>.<anonymous> (SfHorizontalScrollIndicator.kt:62)");
                                }
                                HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(BoxWithConstraints.dUI84(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(VX4rr.eLbhX59K(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(((GU39Hcg) RangesKt.coerceAtLeast(GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(BoxWithConstraints.ivfTYNl() - f21111116)), GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(0)))).rJCQt16() * (iCoerceIn16 / 100.0f)), 0.0f, 2, null), f21111116), fQLLw0g5), RFQ3AA8.eszJ2B0a.oZ7qYn()), j118, w7Cnq5IvfTYNl1112), sFMiYa3, 0);
                                if (Gyx10a.d3penA()) {
                                    Gyx10a.m7KrVcu();
                                }
                            }
                        };
                        float f21111119 = fQLLw0g5;
                        VVpVRy.eszJ2B0a(jqavhQ1ORKN16, rfq3aa8OZ7qYn16, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1354702075, true, function18, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.dUI84();
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                        f19 = fQLLw0g3;
                        f20 = fQLLw0g7;
                        f21 = f21111119;
                        f22 = fQLLw0g6;
                        f23 = f21111117;
                        f24 = f21111118;
                        f25 = f21111116;
                    } else {
                        if (i34 != 0) {
                            jqavh2 = JQAVH.eszJ2B0a;
                        }
                        if (i17 != 0) {
                            fQLLw0g2 = GU39Hcg.qLLw0g(70);
                        } else {
                            fQLLw0g2 = f17;
                        }
                        if (i20 != 0) {
                            fQLLw0g3 = GU39Hcg.qLLw0g(i18);
                        } else {
                            fQLLw0g3 = f18;
                        }
                        if (i22 != 0) {
                            fQLLw0g4 = GU39Hcg.qLLw0g(9);
                        } else {
                            fQLLw0g4 = f12;
                        }
                        if (i24 != 0) {
                            fQLLw0g = GU39Hcg.qLLw0g(12);
                        }
                        if (i26 != 0) {
                            fQLLw0g5 = GU39Hcg.qLLw0g(4);
                        } else {
                            fQLLw0g5 = f14;
                        }
                        if (i28 != 0) {
                            fQLLw0g6 = GU39Hcg.qLLw0g(20);
                        } else {
                            fQLLw0g6 = f15;
                        }
                        final float f211111110 = fQLLw0g;
                        float f211111111 = fQLLw0g4;
                        if (i30 != 0) {
                            fQLLw0g7 = GU39Hcg.qLLw0g(2);
                        } else {
                            fQLLw0g7 = f16;
                        }
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(1464429343, i16, i31, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator (SfHorizontalScrollIndicator.kt:38)");
                        }
                        final int iCoerceIn17 = RangesKt.coerceIn(i10, 0, 100);
                        W7Cnq5 w7Cnq5IvfTYNl1113 = r11p5ikb.GU39Hcg.ivfTYNl(f211111111);
                        final W7Cnq5 w7Cnq5IvfTYNl1114 = r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g6);
                        JQAVH jqavhRjljd6i17 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(jqavh2, fQLLw0g2), fQLLw0g3);
                        RFQ3AA8.MY3jR mY3jR11119 = RFQ3AA8.eszJ2B0a;
                        UvR31Td uvR31TdOZ7qYn17 = HicDZW.oZ7qYn(mY3jR11119.yxejkub(), false);
                        iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        RkdvoZ rkdvoZZDWsfFRp17 = sFMiYaMK94T.zDWsfFRp();
                        JQAVH jqavhOsx7Pl0E17 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i17);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111110 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        float f211111112 = fQLLw0g2;
                        function0EszJ2B0a = mY3jR111110.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn17, mY3jR111110.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp17, mY3jR111110.dUI84());
                        function2AXYSYCVY = mY3jR111110.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E17, mY3jR111110.osx7Pl0E());
                        Bv3FS bv3FS17 = Bv3FS.eszJ2B0a;
                        JQAVH.MY3jR mY3jR111111 = JQAVH.eszJ2B0a;
                        HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR111111, 0.0f, 1, null), fQLLw0g3), j11, w7Cnq5IvfTYNl1113), sFMiYaMK94T, 0);
                        JQAVH jqavhQ1ORKN17 = Db8eU7XV.q1ORKN(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR111111, 0.0f, 1, null), 0.0f, 1, null), fQLLw0g7, 0.0f, 2, null);
                        RFQ3AA8 rfq3aa8OZ7qYn17 = mY3jR11119.oZ7qYn();
                        final long j119 = j12;
                        Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit> function19 = new Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicatorKt$SfHorizontalScrollIndicator$1$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, SFMiYa sFMiYa4, Integer num) {
                                invoke(sFMiYa3, sFMiYa4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, SFMiYa sFMiYa3, int i35) {
                                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i35 & 6) == 0) {
                                    i35 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                                }
                                if ((i35 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                    sFMiYa3.qLLw0g();
                                    return;
                                }
                                if (Gyx10a.d3penA()) {
                                    Gyx10a.rrOpSI(1354702075, i35, -1, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator.<anonymous>.<anonymous> (SfHorizontalScrollIndicator.kt:62)");
                                }
                                HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(BoxWithConstraints.dUI84(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(VX4rr.eLbhX59K(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(((GU39Hcg) RangesKt.coerceAtLeast(GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(BoxWithConstraints.ivfTYNl() - f211111110)), GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(0)))).rJCQt16() * (iCoerceIn17 / 100.0f)), 0.0f, 2, null), f211111110), fQLLw0g5), RFQ3AA8.eszJ2B0a.oZ7qYn()), j119, w7Cnq5IvfTYNl1114), sFMiYa3, 0);
                                if (Gyx10a.d3penA()) {
                                    Gyx10a.m7KrVcu();
                                }
                            }
                        };
                        float f211111113 = fQLLw0g5;
                        VVpVRy.eszJ2B0a(jqavhQ1ORKN17, rfq3aa8OZ7qYn17, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1354702075, true, function19, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.dUI84();
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                        f19 = fQLLw0g3;
                        f20 = fQLLw0g7;
                        f21 = f211111113;
                        f22 = fQLLw0g6;
                        f23 = f211111111;
                        f24 = f211111112;
                        f25 = f211111110;
                    }
                    jqavh3 = jqavh2;
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.widgets.component.scrollindicator.MY3jR
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return SfHorizontalScrollIndicatorKt.SfHorizontalScrollIndicator_6qxQ55A$lambda$1(i10, j10, j11, jqavh3, f24, f19, f23, f25, f21, f22, f20, i11, i12, i13, (SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i33 = i12 | 6;
                i31 = i33;
                if ((i16 & 306783379) != 306783378) {
                    if (i34 != 0) {
                        jqavh2 = JQAVH.eszJ2B0a;
                    }
                    if (i17 != 0) {
                        fQLLw0g2 = GU39Hcg.qLLw0g(70);
                    } else {
                        fQLLw0g2 = f17;
                    }
                    if (i20 != 0) {
                        fQLLw0g3 = GU39Hcg.qLLw0g(i18);
                    } else {
                        fQLLw0g3 = f18;
                    }
                    if (i22 != 0) {
                        fQLLw0g4 = GU39Hcg.qLLw0g(9);
                    } else {
                        fQLLw0g4 = f12;
                    }
                    if (i24 != 0) {
                        fQLLw0g = GU39Hcg.qLLw0g(12);
                    }
                    if (i26 != 0) {
                        fQLLw0g5 = GU39Hcg.qLLw0g(4);
                    } else {
                        fQLLw0g5 = f14;
                    }
                    if (i28 != 0) {
                        fQLLw0g6 = GU39Hcg.qLLw0g(20);
                    } else {
                        fQLLw0g6 = f15;
                    }
                    final float f211111114 = fQLLw0g;
                    float f211111115 = fQLLw0g4;
                    if (i30 != 0) {
                        fQLLw0g7 = GU39Hcg.qLLw0g(2);
                    } else {
                        fQLLw0g7 = f16;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(1464429343, i16, i31, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator (SfHorizontalScrollIndicator.kt:38)");
                    }
                    final int iCoerceIn18 = RangesKt.coerceIn(i10, 0, 100);
                    W7Cnq5 w7Cnq5IvfTYNl1115 = r11p5ikb.GU39Hcg.ivfTYNl(f211111115);
                    final W7Cnq5 w7Cnq5IvfTYNl1116 = r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g6);
                    JQAVH jqavhRjljd6i18 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(jqavh2, fQLLw0g2), fQLLw0g3);
                    RFQ3AA8.MY3jR mY3jR111112 = RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdOZ7qYn18 = HicDZW.oZ7qYn(mY3jR111112.yxejkub(), false);
                    iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp18 = sFMiYaMK94T.zDWsfFRp();
                    JQAVH jqavhOsx7Pl0E18 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i18);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111113 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    float f211111116 = fQLLw0g2;
                    function0EszJ2B0a = mY3jR111113.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn18, mY3jR111113.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp18, mY3jR111113.dUI84());
                    function2AXYSYCVY = mY3jR111113.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E18, mY3jR111113.osx7Pl0E());
                    Bv3FS bv3FS18 = Bv3FS.eszJ2B0a;
                    JQAVH.MY3jR mY3jR111114 = JQAVH.eszJ2B0a;
                    HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR111114, 0.0f, 1, null), fQLLw0g3), j11, w7Cnq5IvfTYNl1115), sFMiYaMK94T, 0);
                    JQAVH jqavhQ1ORKN18 = Db8eU7XV.q1ORKN(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR111114, 0.0f, 1, null), 0.0f, 1, null), fQLLw0g7, 0.0f, 2, null);
                    RFQ3AA8 rfq3aa8OZ7qYn18 = mY3jR111112.oZ7qYn();
                    final long j1110 = j12;
                    Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit> function110 = new Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicatorKt$SfHorizontalScrollIndicator$1$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, SFMiYa sFMiYa3, int i35) {
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i35 & 6) == 0) {
                                i35 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                            }
                            if ((i35 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (Gyx10a.d3penA()) {
                                Gyx10a.rrOpSI(1354702075, i35, -1, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator.<anonymous>.<anonymous> (SfHorizontalScrollIndicator.kt:62)");
                            }
                            HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(BoxWithConstraints.dUI84(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(VX4rr.eLbhX59K(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(((GU39Hcg) RangesKt.coerceAtLeast(GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(BoxWithConstraints.ivfTYNl() - f211111114)), GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(0)))).rJCQt16() * (iCoerceIn18 / 100.0f)), 0.0f, 2, null), f211111114), fQLLw0g5), RFQ3AA8.eszJ2B0a.oZ7qYn()), j1110, w7Cnq5IvfTYNl1116), sFMiYa3, 0);
                            if (Gyx10a.d3penA()) {
                                Gyx10a.m7KrVcu();
                            }
                        }
                    };
                    float f211111117 = fQLLw0g5;
                    VVpVRy.eszJ2B0a(jqavhQ1ORKN18, rfq3aa8OZ7qYn18, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1354702075, true, function110, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.dUI84();
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    f19 = fQLLw0g3;
                    f20 = fQLLw0g7;
                    f21 = f211111117;
                    f22 = fQLLw0g6;
                    f23 = f211111115;
                    f24 = f211111116;
                    f25 = f211111114;
                } else {
                    if (i34 != 0) {
                        jqavh2 = JQAVH.eszJ2B0a;
                    }
                    if (i17 != 0) {
                        fQLLw0g2 = GU39Hcg.qLLw0g(70);
                    } else {
                        fQLLw0g2 = f17;
                    }
                    if (i20 != 0) {
                        fQLLw0g3 = GU39Hcg.qLLw0g(i18);
                    } else {
                        fQLLw0g3 = f18;
                    }
                    if (i22 != 0) {
                        fQLLw0g4 = GU39Hcg.qLLw0g(9);
                    } else {
                        fQLLw0g4 = f12;
                    }
                    if (i24 != 0) {
                        fQLLw0g = GU39Hcg.qLLw0g(12);
                    }
                    if (i26 != 0) {
                        fQLLw0g5 = GU39Hcg.qLLw0g(4);
                    } else {
                        fQLLw0g5 = f14;
                    }
                    if (i28 != 0) {
                        fQLLw0g6 = GU39Hcg.qLLw0g(20);
                    } else {
                        fQLLw0g6 = f15;
                    }
                    final float f211111118 = fQLLw0g;
                    float f211111119 = fQLLw0g4;
                    if (i30 != 0) {
                        fQLLw0g7 = GU39Hcg.qLLw0g(2);
                    } else {
                        fQLLw0g7 = f16;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(1464429343, i16, i31, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator (SfHorizontalScrollIndicator.kt:38)");
                    }
                    final int iCoerceIn19 = RangesKt.coerceIn(i10, 0, 100);
                    W7Cnq5 w7Cnq5IvfTYNl1117 = r11p5ikb.GU39Hcg.ivfTYNl(f211111119);
                    final W7Cnq5 w7Cnq5IvfTYNl1118 = r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g6);
                    JQAVH jqavhRjljd6i19 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(jqavh2, fQLLw0g2), fQLLw0g3);
                    RFQ3AA8.MY3jR mY3jR111115 = RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdOZ7qYn19 = HicDZW.oZ7qYn(mY3jR111115.yxejkub(), false);
                    iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp19 = sFMiYaMK94T.zDWsfFRp();
                    JQAVH jqavhOsx7Pl0E19 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i19);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111116 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    float f2111111110 = fQLLw0g2;
                    function0EszJ2B0a = mY3jR111116.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn19, mY3jR111116.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp19, mY3jR111116.dUI84());
                    function2AXYSYCVY = mY3jR111116.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E19, mY3jR111116.osx7Pl0E());
                    Bv3FS bv3FS19 = Bv3FS.eszJ2B0a;
                    JQAVH.MY3jR mY3jR111117 = JQAVH.eszJ2B0a;
                    HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR111117, 0.0f, 1, null), fQLLw0g3), j11, w7Cnq5IvfTYNl1117), sFMiYaMK94T, 0);
                    JQAVH jqavhQ1ORKN19 = Db8eU7XV.q1ORKN(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR111117, 0.0f, 1, null), 0.0f, 1, null), fQLLw0g7, 0.0f, 2, null);
                    RFQ3AA8 rfq3aa8OZ7qYn19 = mY3jR111115.oZ7qYn();
                    final long j1111 = j12;
                    Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit> function111 = new Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicatorKt$SfHorizontalScrollIndicator$1$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, SFMiYa sFMiYa3, int i35) {
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i35 & 6) == 0) {
                                i35 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                            }
                            if ((i35 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (Gyx10a.d3penA()) {
                                Gyx10a.rrOpSI(1354702075, i35, -1, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator.<anonymous>.<anonymous> (SfHorizontalScrollIndicator.kt:62)");
                            }
                            HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(BoxWithConstraints.dUI84(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(VX4rr.eLbhX59K(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(((GU39Hcg) RangesKt.coerceAtLeast(GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(BoxWithConstraints.ivfTYNl() - f211111118)), GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(0)))).rJCQt16() * (iCoerceIn19 / 100.0f)), 0.0f, 2, null), f211111118), fQLLw0g5), RFQ3AA8.eszJ2B0a.oZ7qYn()), j1111, w7Cnq5IvfTYNl1118), sFMiYa3, 0);
                            if (Gyx10a.d3penA()) {
                                Gyx10a.m7KrVcu();
                            }
                        }
                    };
                    float f2111111111 = fQLLw0g5;
                    VVpVRy.eszJ2B0a(jqavhQ1ORKN19, rfq3aa8OZ7qYn19, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1354702075, true, function111, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.dUI84();
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    f19 = fQLLw0g3;
                    f20 = fQLLw0g7;
                    f21 = f2111111111;
                    f22 = fQLLw0g6;
                    f23 = f211111119;
                    f24 = f2111111110;
                    f25 = f211111118;
                }
                jqavh3 = jqavh2;
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.widgets.component.scrollindicator.MY3jR
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SfHorizontalScrollIndicatorKt.SfHorizontalScrollIndicator_6qxQ55A$lambda$1(i10, j10, j11, jqavh3, f24, f19, f23, f25, f21, f22, f20, i11, i12, i13, (SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i16 |= 100663296;
            i28 = i13 & ConstantsKt.MINIMUM_BLOCK_SIZE;
            if (i28 != 0) {
                i16 |= 805306368;
            } else if ((i11 & 805306368) != 0) {
                if (sFMiYaMK94T.oyaOvpOs(f15)) {
                    i29 = 536870912;
                } else {
                    i29 = 268435456;
                }
                i16 |= i29;
            }
            i30 = 1024 & i13;
            if (i30 != 0) {
                if ((i12 & 6) == 0) {
                    if (sFMiYaMK94T.oyaOvpOs(f16)) {
                        i32 = 4;
                    } else {
                        i32 = 2;
                    }
                    i33 = i12 | i32;
                } else {
                    i31 = i12;
                }
                if ((i16 & 306783379) != 306783378) {
                    if (i34 != 0) {
                        jqavh2 = JQAVH.eszJ2B0a;
                    }
                    if (i17 != 0) {
                        fQLLw0g2 = GU39Hcg.qLLw0g(70);
                    } else {
                        fQLLw0g2 = f17;
                    }
                    if (i20 != 0) {
                        fQLLw0g3 = GU39Hcg.qLLw0g(i18);
                    } else {
                        fQLLw0g3 = f18;
                    }
                    if (i22 != 0) {
                        fQLLw0g4 = GU39Hcg.qLLw0g(9);
                    } else {
                        fQLLw0g4 = f12;
                    }
                    if (i24 != 0) {
                        fQLLw0g = GU39Hcg.qLLw0g(12);
                    }
                    if (i26 != 0) {
                        fQLLw0g5 = GU39Hcg.qLLw0g(4);
                    } else {
                        fQLLw0g5 = f14;
                    }
                    if (i28 != 0) {
                        fQLLw0g6 = GU39Hcg.qLLw0g(20);
                    } else {
                        fQLLw0g6 = f15;
                    }
                    final float f2111111112 = fQLLw0g;
                    float f2111111113 = fQLLw0g4;
                    if (i30 != 0) {
                        fQLLw0g7 = GU39Hcg.qLLw0g(2);
                    } else {
                        fQLLw0g7 = f16;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(1464429343, i16, i31, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator (SfHorizontalScrollIndicator.kt:38)");
                    }
                    final int iCoerceIn110 = RangesKt.coerceIn(i10, 0, 100);
                    W7Cnq5 w7Cnq5IvfTYNl1119 = r11p5ikb.GU39Hcg.ivfTYNl(f2111111113);
                    final W7Cnq5 w7Cnq5IvfTYNl11110 = r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g6);
                    JQAVH jqavhRjljd6i110 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(jqavh2, fQLLw0g2), fQLLw0g3);
                    RFQ3AA8.MY3jR mY3jR111118 = RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdOZ7qYn110 = HicDZW.oZ7qYn(mY3jR111118.yxejkub(), false);
                    iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp110 = sFMiYaMK94T.zDWsfFRp();
                    JQAVH jqavhOsx7Pl0E110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i110);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111119 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    float f2111111114 = fQLLw0g2;
                    function0EszJ2B0a = mY3jR111119.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn110, mY3jR111119.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp110, mY3jR111119.dUI84());
                    function2AXYSYCVY = mY3jR111119.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E110, mY3jR111119.osx7Pl0E());
                    Bv3FS bv3FS110 = Bv3FS.eszJ2B0a;
                    JQAVH.MY3jR mY3jR1111110 = JQAVH.eszJ2B0a;
                    HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR1111110, 0.0f, 1, null), fQLLw0g3), j11, w7Cnq5IvfTYNl1119), sFMiYaMK94T, 0);
                    JQAVH jqavhQ1ORKN110 = Db8eU7XV.q1ORKN(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR1111110, 0.0f, 1, null), 0.0f, 1, null), fQLLw0g7, 0.0f, 2, null);
                    RFQ3AA8 rfq3aa8OZ7qYn110 = mY3jR111118.oZ7qYn();
                    final long j1112 = j12;
                    Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit> function112 = new Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicatorKt$SfHorizontalScrollIndicator$1$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, SFMiYa sFMiYa3, int i35) {
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i35 & 6) == 0) {
                                i35 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                            }
                            if ((i35 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (Gyx10a.d3penA()) {
                                Gyx10a.rrOpSI(1354702075, i35, -1, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator.<anonymous>.<anonymous> (SfHorizontalScrollIndicator.kt:62)");
                            }
                            HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(BoxWithConstraints.dUI84(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(VX4rr.eLbhX59K(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(((GU39Hcg) RangesKt.coerceAtLeast(GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(BoxWithConstraints.ivfTYNl() - f2111111112)), GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(0)))).rJCQt16() * (iCoerceIn110 / 100.0f)), 0.0f, 2, null), f2111111112), fQLLw0g5), RFQ3AA8.eszJ2B0a.oZ7qYn()), j1112, w7Cnq5IvfTYNl11110), sFMiYa3, 0);
                            if (Gyx10a.d3penA()) {
                                Gyx10a.m7KrVcu();
                            }
                        }
                    };
                    float f2111111115 = fQLLw0g5;
                    VVpVRy.eszJ2B0a(jqavhQ1ORKN110, rfq3aa8OZ7qYn110, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1354702075, true, function112, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.dUI84();
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    f19 = fQLLw0g3;
                    f20 = fQLLw0g7;
                    f21 = f2111111115;
                    f22 = fQLLw0g6;
                    f23 = f2111111113;
                    f24 = f2111111114;
                    f25 = f2111111112;
                } else {
                    if (i34 != 0) {
                        jqavh2 = JQAVH.eszJ2B0a;
                    }
                    if (i17 != 0) {
                        fQLLw0g2 = GU39Hcg.qLLw0g(70);
                    } else {
                        fQLLw0g2 = f17;
                    }
                    if (i20 != 0) {
                        fQLLw0g3 = GU39Hcg.qLLw0g(i18);
                    } else {
                        fQLLw0g3 = f18;
                    }
                    if (i22 != 0) {
                        fQLLw0g4 = GU39Hcg.qLLw0g(9);
                    } else {
                        fQLLw0g4 = f12;
                    }
                    if (i24 != 0) {
                        fQLLw0g = GU39Hcg.qLLw0g(12);
                    }
                    if (i26 != 0) {
                        fQLLw0g5 = GU39Hcg.qLLw0g(4);
                    } else {
                        fQLLw0g5 = f14;
                    }
                    if (i28 != 0) {
                        fQLLw0g6 = GU39Hcg.qLLw0g(20);
                    } else {
                        fQLLw0g6 = f15;
                    }
                    final float f2111111116 = fQLLw0g;
                    float f2111111117 = fQLLw0g4;
                    if (i30 != 0) {
                        fQLLw0g7 = GU39Hcg.qLLw0g(2);
                    } else {
                        fQLLw0g7 = f16;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(1464429343, i16, i31, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator (SfHorizontalScrollIndicator.kt:38)");
                    }
                    final int iCoerceIn111 = RangesKt.coerceIn(i10, 0, 100);
                    W7Cnq5 w7Cnq5IvfTYNl11111 = r11p5ikb.GU39Hcg.ivfTYNl(f2111111117);
                    final W7Cnq5 w7Cnq5IvfTYNl11112 = r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g6);
                    JQAVH jqavhRjljd6i111 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(jqavh2, fQLLw0g2), fQLLw0g3);
                    RFQ3AA8.MY3jR mY3jR1111111 = RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdOZ7qYn111 = HicDZW.oZ7qYn(mY3jR1111111.yxejkub(), false);
                    iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp111 = sFMiYaMK94T.zDWsfFRp();
                    JQAVH jqavhOsx7Pl0E111 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i111);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1111112 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    float f2111111118 = fQLLw0g2;
                    function0EszJ2B0a = mY3jR1111112.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn111, mY3jR1111112.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp111, mY3jR1111112.dUI84());
                    function2AXYSYCVY = mY3jR1111112.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E111, mY3jR1111112.osx7Pl0E());
                    Bv3FS bv3FS111 = Bv3FS.eszJ2B0a;
                    JQAVH.MY3jR mY3jR1111113 = JQAVH.eszJ2B0a;
                    HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR1111113, 0.0f, 1, null), fQLLw0g3), j11, w7Cnq5IvfTYNl11111), sFMiYaMK94T, 0);
                    JQAVH jqavhQ1ORKN111 = Db8eU7XV.q1ORKN(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR1111113, 0.0f, 1, null), 0.0f, 1, null), fQLLw0g7, 0.0f, 2, null);
                    RFQ3AA8 rfq3aa8OZ7qYn111 = mY3jR1111111.oZ7qYn();
                    final long j1113 = j12;
                    Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit> function113 = new Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicatorKt$SfHorizontalScrollIndicator$1$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, SFMiYa sFMiYa3, int i35) {
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i35 & 6) == 0) {
                                i35 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                            }
                            if ((i35 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (Gyx10a.d3penA()) {
                                Gyx10a.rrOpSI(1354702075, i35, -1, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator.<anonymous>.<anonymous> (SfHorizontalScrollIndicator.kt:62)");
                            }
                            HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(BoxWithConstraints.dUI84(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(VX4rr.eLbhX59K(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(((GU39Hcg) RangesKt.coerceAtLeast(GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(BoxWithConstraints.ivfTYNl() - f2111111116)), GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(0)))).rJCQt16() * (iCoerceIn111 / 100.0f)), 0.0f, 2, null), f2111111116), fQLLw0g5), RFQ3AA8.eszJ2B0a.oZ7qYn()), j1113, w7Cnq5IvfTYNl11112), sFMiYa3, 0);
                            if (Gyx10a.d3penA()) {
                                Gyx10a.m7KrVcu();
                            }
                        }
                    };
                    float f2111111119 = fQLLw0g5;
                    VVpVRy.eszJ2B0a(jqavhQ1ORKN111, rfq3aa8OZ7qYn111, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1354702075, true, function113, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.dUI84();
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    f19 = fQLLw0g3;
                    f20 = fQLLw0g7;
                    f21 = f2111111119;
                    f22 = fQLLw0g6;
                    f23 = f2111111117;
                    f24 = f2111111118;
                    f25 = f2111111116;
                }
                jqavh3 = jqavh2;
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.widgets.component.scrollindicator.MY3jR
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SfHorizontalScrollIndicatorKt.SfHorizontalScrollIndicator_6qxQ55A$lambda$1(i10, j10, j11, jqavh3, f24, f19, f23, f25, f21, f22, f20, i11, i12, i13, (SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i33 = i12 | 6;
            i31 = i33;
            if ((i16 & 306783379) != 306783378) {
                if (i34 != 0) {
                    jqavh2 = JQAVH.eszJ2B0a;
                }
                if (i17 != 0) {
                    fQLLw0g2 = GU39Hcg.qLLw0g(70);
                } else {
                    fQLLw0g2 = f17;
                }
                if (i20 != 0) {
                    fQLLw0g3 = GU39Hcg.qLLw0g(i18);
                } else {
                    fQLLw0g3 = f18;
                }
                if (i22 != 0) {
                    fQLLw0g4 = GU39Hcg.qLLw0g(9);
                } else {
                    fQLLw0g4 = f12;
                }
                if (i24 != 0) {
                    fQLLw0g = GU39Hcg.qLLw0g(12);
                }
                if (i26 != 0) {
                    fQLLw0g5 = GU39Hcg.qLLw0g(4);
                } else {
                    fQLLw0g5 = f14;
                }
                if (i28 != 0) {
                    fQLLw0g6 = GU39Hcg.qLLw0g(20);
                } else {
                    fQLLw0g6 = f15;
                }
                final float f21111111110 = fQLLw0g;
                float f21111111111 = fQLLw0g4;
                if (i30 != 0) {
                    fQLLw0g7 = GU39Hcg.qLLw0g(2);
                } else {
                    fQLLw0g7 = f16;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(1464429343, i16, i31, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator (SfHorizontalScrollIndicator.kt:38)");
                }
                final int iCoerceIn112 = RangesKt.coerceIn(i10, 0, 100);
                W7Cnq5 w7Cnq5IvfTYNl11113 = r11p5ikb.GU39Hcg.ivfTYNl(f21111111111);
                final W7Cnq5 w7Cnq5IvfTYNl11114 = r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g6);
                JQAVH jqavhRjljd6i112 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(jqavh2, fQLLw0g2), fQLLw0g3);
                RFQ3AA8.MY3jR mY3jR1111114 = RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdOZ7qYn112 = HicDZW.oZ7qYn(mY3jR1111114.yxejkub(), false);
                iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp112 = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E112 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i112);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1111115 = androidx.compose.ui.node.W7Cnq5.dUI84;
                float f21111111112 = fQLLw0g2;
                function0EszJ2B0a = mY3jR1111115.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn112, mY3jR1111115.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp112, mY3jR1111115.dUI84());
                function2AXYSYCVY = mY3jR1111115.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E112, mY3jR1111115.osx7Pl0E());
                Bv3FS bv3FS112 = Bv3FS.eszJ2B0a;
                JQAVH.MY3jR mY3jR1111116 = JQAVH.eszJ2B0a;
                HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR1111116, 0.0f, 1, null), fQLLw0g3), j11, w7Cnq5IvfTYNl11113), sFMiYaMK94T, 0);
                JQAVH jqavhQ1ORKN112 = Db8eU7XV.q1ORKN(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR1111116, 0.0f, 1, null), 0.0f, 1, null), fQLLw0g7, 0.0f, 2, null);
                RFQ3AA8 rfq3aa8OZ7qYn112 = mY3jR1111114.oZ7qYn();
                final long j1114 = j12;
                Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit> function114 = new Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicatorKt$SfHorizontalScrollIndicator$1$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, SFMiYa sFMiYa4, Integer num) {
                        invoke(sFMiYa3, sFMiYa4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, SFMiYa sFMiYa3, int i35) {
                        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i35 & 6) == 0) {
                            i35 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                        }
                        if ((i35 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                            sFMiYa3.qLLw0g();
                            return;
                        }
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(1354702075, i35, -1, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator.<anonymous>.<anonymous> (SfHorizontalScrollIndicator.kt:62)");
                        }
                        HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(BoxWithConstraints.dUI84(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(VX4rr.eLbhX59K(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(((GU39Hcg) RangesKt.coerceAtLeast(GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(BoxWithConstraints.ivfTYNl() - f21111111110)), GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(0)))).rJCQt16() * (iCoerceIn112 / 100.0f)), 0.0f, 2, null), f21111111110), fQLLw0g5), RFQ3AA8.eszJ2B0a.oZ7qYn()), j1114, w7Cnq5IvfTYNl11114), sFMiYa3, 0);
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                    }
                };
                float f21111111113 = fQLLw0g5;
                VVpVRy.eszJ2B0a(jqavhQ1ORKN112, rfq3aa8OZ7qYn112, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1354702075, true, function114, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.dUI84();
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                f19 = fQLLw0g3;
                f20 = fQLLw0g7;
                f21 = f21111111113;
                f22 = fQLLw0g6;
                f23 = f21111111111;
                f24 = f21111111112;
                f25 = f21111111110;
            } else {
                if (i34 != 0) {
                    jqavh2 = JQAVH.eszJ2B0a;
                }
                if (i17 != 0) {
                    fQLLw0g2 = GU39Hcg.qLLw0g(70);
                } else {
                    fQLLw0g2 = f17;
                }
                if (i20 != 0) {
                    fQLLw0g3 = GU39Hcg.qLLw0g(i18);
                } else {
                    fQLLw0g3 = f18;
                }
                if (i22 != 0) {
                    fQLLw0g4 = GU39Hcg.qLLw0g(9);
                } else {
                    fQLLw0g4 = f12;
                }
                if (i24 != 0) {
                    fQLLw0g = GU39Hcg.qLLw0g(12);
                }
                if (i26 != 0) {
                    fQLLw0g5 = GU39Hcg.qLLw0g(4);
                } else {
                    fQLLw0g5 = f14;
                }
                if (i28 != 0) {
                    fQLLw0g6 = GU39Hcg.qLLw0g(20);
                } else {
                    fQLLw0g6 = f15;
                }
                final float f21111111114 = fQLLw0g;
                float f21111111115 = fQLLw0g4;
                if (i30 != 0) {
                    fQLLw0g7 = GU39Hcg.qLLw0g(2);
                } else {
                    fQLLw0g7 = f16;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(1464429343, i16, i31, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator (SfHorizontalScrollIndicator.kt:38)");
                }
                final int iCoerceIn113 = RangesKt.coerceIn(i10, 0, 100);
                W7Cnq5 w7Cnq5IvfTYNl11115 = r11p5ikb.GU39Hcg.ivfTYNl(f21111111115);
                final W7Cnq5 w7Cnq5IvfTYNl11116 = r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g6);
                JQAVH jqavhRjljd6i113 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(jqavh2, fQLLw0g2), fQLLw0g3);
                RFQ3AA8.MY3jR mY3jR1111117 = RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdOZ7qYn113 = HicDZW.oZ7qYn(mY3jR1111117.yxejkub(), false);
                iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp113 = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E113 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i113);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1111118 = androidx.compose.ui.node.W7Cnq5.dUI84;
                float f21111111116 = fQLLw0g2;
                function0EszJ2B0a = mY3jR1111118.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn113, mY3jR1111118.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp113, mY3jR1111118.dUI84());
                function2AXYSYCVY = mY3jR1111118.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E113, mY3jR1111118.osx7Pl0E());
                Bv3FS bv3FS113 = Bv3FS.eszJ2B0a;
                JQAVH.MY3jR mY3jR1111119 = JQAVH.eszJ2B0a;
                HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR1111119, 0.0f, 1, null), fQLLw0g3), j11, w7Cnq5IvfTYNl11115), sFMiYaMK94T, 0);
                JQAVH jqavhQ1ORKN113 = Db8eU7XV.q1ORKN(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR1111119, 0.0f, 1, null), 0.0f, 1, null), fQLLw0g7, 0.0f, 2, null);
                RFQ3AA8 rfq3aa8OZ7qYn113 = mY3jR1111117.oZ7qYn();
                final long j1115 = j12;
                Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit> function115 = new Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicatorKt$SfHorizontalScrollIndicator$1$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, SFMiYa sFMiYa4, Integer num) {
                        invoke(sFMiYa3, sFMiYa4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, SFMiYa sFMiYa3, int i35) {
                        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i35 & 6) == 0) {
                            i35 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                        }
                        if ((i35 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                            sFMiYa3.qLLw0g();
                            return;
                        }
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(1354702075, i35, -1, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator.<anonymous>.<anonymous> (SfHorizontalScrollIndicator.kt:62)");
                        }
                        HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(BoxWithConstraints.dUI84(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(VX4rr.eLbhX59K(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(((GU39Hcg) RangesKt.coerceAtLeast(GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(BoxWithConstraints.ivfTYNl() - f21111111114)), GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(0)))).rJCQt16() * (iCoerceIn113 / 100.0f)), 0.0f, 2, null), f21111111114), fQLLw0g5), RFQ3AA8.eszJ2B0a.oZ7qYn()), j1115, w7Cnq5IvfTYNl11116), sFMiYa3, 0);
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                    }
                };
                float f21111111117 = fQLLw0g5;
                VVpVRy.eszJ2B0a(jqavhQ1ORKN113, rfq3aa8OZ7qYn113, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1354702075, true, function115, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.dUI84();
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                f19 = fQLLw0g3;
                f20 = fQLLw0g7;
                f21 = f21111111117;
                f22 = fQLLw0g6;
                f23 = f21111111115;
                f24 = f21111111116;
                f25 = f21111111114;
            }
            jqavh3 = jqavh2;
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.widgets.component.scrollindicator.MY3jR
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SfHorizontalScrollIndicatorKt.SfHorizontalScrollIndicator_6qxQ55A$lambda$1(i10, j10, j11, jqavh3, f24, f19, f23, f25, f21, f22, f20, i11, i12, i13, (SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i16 |= 24576;
        i18 = 6;
        f17 = f10;
        i20 = i13 & 32;
        if (i20 != 0) {
            i16 |= 196608;
            f18 = f11;
        } else {
            f18 = f11;
            if ((i11 & 196608) == 0) {
                if (sFMiYaMK94T.oyaOvpOs(f18)) {
                    i21 = 131072;
                } else {
                    i21 = 65536;
                }
                i16 |= i21;
            }
        }
        i22 = i13 & 64;
        if (i22 != 0) {
            i16 |= 1572864;
        } else if ((i11 & 1572864) == 0) {
            if (sFMiYaMK94T.oyaOvpOs(f12)) {
                i23 = 1048576;
            } else {
                i23 = 524288;
            }
            i16 |= i23;
        }
        i24 = 128 & i13;
        if (i24 != 0) {
            i16 |= 12582912;
            fQLLw0g = f13;
        } else {
            fQLLw0g = f13;
            if ((i11 & 12582912) == 0) {
                if (sFMiYaMK94T.oyaOvpOs(fQLLw0g)) {
                    i25 = 8388608;
                } else {
                    i25 = 4194304;
                }
                i16 |= i25;
            }
        }
        i26 = 256 & i13;
        if (i26 != 0) {
            if ((i11 & 100663296) == 0) {
                if (sFMiYaMK94T.oyaOvpOs(f14)) {
                    i27 = 67108864;
                } else {
                    i27 = 33554432;
                }
                i16 |= i27;
            }
            i28 = i13 & ConstantsKt.MINIMUM_BLOCK_SIZE;
            if (i28 != 0) {
                i16 |= 805306368;
            } else if ((i11 & 805306368) != 0) {
                if (sFMiYaMK94T.oyaOvpOs(f15)) {
                    i29 = 536870912;
                } else {
                    i29 = 268435456;
                }
                i16 |= i29;
            }
            i30 = 1024 & i13;
            if (i30 != 0) {
                if ((i12 & 6) == 0) {
                    if (sFMiYaMK94T.oyaOvpOs(f16)) {
                        i32 = 4;
                    } else {
                        i32 = 2;
                    }
                    i33 = i12 | i32;
                } else {
                    i31 = i12;
                }
                if ((i16 & 306783379) != 306783378) {
                    if (i34 != 0) {
                        jqavh2 = JQAVH.eszJ2B0a;
                    }
                    if (i17 != 0) {
                        fQLLw0g2 = GU39Hcg.qLLw0g(70);
                    } else {
                        fQLLw0g2 = f17;
                    }
                    if (i20 != 0) {
                        fQLLw0g3 = GU39Hcg.qLLw0g(i18);
                    } else {
                        fQLLw0g3 = f18;
                    }
                    if (i22 != 0) {
                        fQLLw0g4 = GU39Hcg.qLLw0g(9);
                    } else {
                        fQLLw0g4 = f12;
                    }
                    if (i24 != 0) {
                        fQLLw0g = GU39Hcg.qLLw0g(12);
                    }
                    if (i26 != 0) {
                        fQLLw0g5 = GU39Hcg.qLLw0g(4);
                    } else {
                        fQLLw0g5 = f14;
                    }
                    if (i28 != 0) {
                        fQLLw0g6 = GU39Hcg.qLLw0g(20);
                    } else {
                        fQLLw0g6 = f15;
                    }
                    final float f21111111118 = fQLLw0g;
                    float f21111111119 = fQLLw0g4;
                    if (i30 != 0) {
                        fQLLw0g7 = GU39Hcg.qLLw0g(2);
                    } else {
                        fQLLw0g7 = f16;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(1464429343, i16, i31, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator (SfHorizontalScrollIndicator.kt:38)");
                    }
                    final int iCoerceIn114 = RangesKt.coerceIn(i10, 0, 100);
                    W7Cnq5 w7Cnq5IvfTYNl11117 = r11p5ikb.GU39Hcg.ivfTYNl(f21111111119);
                    final W7Cnq5 w7Cnq5IvfTYNl11118 = r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g6);
                    JQAVH jqavhRjljd6i114 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(jqavh2, fQLLw0g2), fQLLw0g3);
                    RFQ3AA8.MY3jR mY3jR11111110 = RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdOZ7qYn114 = HicDZW.oZ7qYn(mY3jR11111110.yxejkub(), false);
                    iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp114 = sFMiYaMK94T.zDWsfFRp();
                    JQAVH jqavhOsx7Pl0E114 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i114);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11111111 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    float f211111111110 = fQLLw0g2;
                    function0EszJ2B0a = mY3jR11111111.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn114, mY3jR11111111.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp114, mY3jR11111111.dUI84());
                    function2AXYSYCVY = mY3jR11111111.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E114, mY3jR11111111.osx7Pl0E());
                    Bv3FS bv3FS114 = Bv3FS.eszJ2B0a;
                    JQAVH.MY3jR mY3jR11111112 = JQAVH.eszJ2B0a;
                    HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR11111112, 0.0f, 1, null), fQLLw0g3), j11, w7Cnq5IvfTYNl11117), sFMiYaMK94T, 0);
                    JQAVH jqavhQ1ORKN114 = Db8eU7XV.q1ORKN(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR11111112, 0.0f, 1, null), 0.0f, 1, null), fQLLw0g7, 0.0f, 2, null);
                    RFQ3AA8 rfq3aa8OZ7qYn114 = mY3jR11111110.oZ7qYn();
                    final long j1116 = j12;
                    Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit> function116 = new Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicatorKt$SfHorizontalScrollIndicator$1$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, SFMiYa sFMiYa3, int i35) {
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i35 & 6) == 0) {
                                i35 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                            }
                            if ((i35 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (Gyx10a.d3penA()) {
                                Gyx10a.rrOpSI(1354702075, i35, -1, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator.<anonymous>.<anonymous> (SfHorizontalScrollIndicator.kt:62)");
                            }
                            HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(BoxWithConstraints.dUI84(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(VX4rr.eLbhX59K(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(((GU39Hcg) RangesKt.coerceAtLeast(GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(BoxWithConstraints.ivfTYNl() - f21111111118)), GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(0)))).rJCQt16() * (iCoerceIn114 / 100.0f)), 0.0f, 2, null), f21111111118), fQLLw0g5), RFQ3AA8.eszJ2B0a.oZ7qYn()), j1116, w7Cnq5IvfTYNl11118), sFMiYa3, 0);
                            if (Gyx10a.d3penA()) {
                                Gyx10a.m7KrVcu();
                            }
                        }
                    };
                    float f211111111111 = fQLLw0g5;
                    VVpVRy.eszJ2B0a(jqavhQ1ORKN114, rfq3aa8OZ7qYn114, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1354702075, true, function116, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.dUI84();
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    f19 = fQLLw0g3;
                    f20 = fQLLw0g7;
                    f21 = f211111111111;
                    f22 = fQLLw0g6;
                    f23 = f21111111119;
                    f24 = f211111111110;
                    f25 = f21111111118;
                } else {
                    if (i34 != 0) {
                        jqavh2 = JQAVH.eszJ2B0a;
                    }
                    if (i17 != 0) {
                        fQLLw0g2 = GU39Hcg.qLLw0g(70);
                    } else {
                        fQLLw0g2 = f17;
                    }
                    if (i20 != 0) {
                        fQLLw0g3 = GU39Hcg.qLLw0g(i18);
                    } else {
                        fQLLw0g3 = f18;
                    }
                    if (i22 != 0) {
                        fQLLw0g4 = GU39Hcg.qLLw0g(9);
                    } else {
                        fQLLw0g4 = f12;
                    }
                    if (i24 != 0) {
                        fQLLw0g = GU39Hcg.qLLw0g(12);
                    }
                    if (i26 != 0) {
                        fQLLw0g5 = GU39Hcg.qLLw0g(4);
                    } else {
                        fQLLw0g5 = f14;
                    }
                    if (i28 != 0) {
                        fQLLw0g6 = GU39Hcg.qLLw0g(20);
                    } else {
                        fQLLw0g6 = f15;
                    }
                    final float f211111111112 = fQLLw0g;
                    float f211111111113 = fQLLw0g4;
                    if (i30 != 0) {
                        fQLLw0g7 = GU39Hcg.qLLw0g(2);
                    } else {
                        fQLLw0g7 = f16;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(1464429343, i16, i31, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator (SfHorizontalScrollIndicator.kt:38)");
                    }
                    final int iCoerceIn115 = RangesKt.coerceIn(i10, 0, 100);
                    W7Cnq5 w7Cnq5IvfTYNl11119 = r11p5ikb.GU39Hcg.ivfTYNl(f211111111113);
                    final W7Cnq5 w7Cnq5IvfTYNl111110 = r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g6);
                    JQAVH jqavhRjljd6i115 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(jqavh2, fQLLw0g2), fQLLw0g3);
                    RFQ3AA8.MY3jR mY3jR11111113 = RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdOZ7qYn115 = HicDZW.oZ7qYn(mY3jR11111113.yxejkub(), false);
                    iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp115 = sFMiYaMK94T.zDWsfFRp();
                    JQAVH jqavhOsx7Pl0E115 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i115);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11111114 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    float f211111111114 = fQLLw0g2;
                    function0EszJ2B0a = mY3jR11111114.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn115, mY3jR11111114.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp115, mY3jR11111114.dUI84());
                    function2AXYSYCVY = mY3jR11111114.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E115, mY3jR11111114.osx7Pl0E());
                    Bv3FS bv3FS115 = Bv3FS.eszJ2B0a;
                    JQAVH.MY3jR mY3jR11111115 = JQAVH.eszJ2B0a;
                    HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR11111115, 0.0f, 1, null), fQLLw0g3), j11, w7Cnq5IvfTYNl11119), sFMiYaMK94T, 0);
                    JQAVH jqavhQ1ORKN115 = Db8eU7XV.q1ORKN(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR11111115, 0.0f, 1, null), 0.0f, 1, null), fQLLw0g7, 0.0f, 2, null);
                    RFQ3AA8 rfq3aa8OZ7qYn115 = mY3jR11111113.oZ7qYn();
                    final long j1117 = j12;
                    Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit> function117 = new Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicatorKt$SfHorizontalScrollIndicator$1$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, SFMiYa sFMiYa4, Integer num) {
                            invoke(sFMiYa3, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, SFMiYa sFMiYa3, int i35) {
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i35 & 6) == 0) {
                                i35 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                            }
                            if ((i35 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                                sFMiYa3.qLLw0g();
                                return;
                            }
                            if (Gyx10a.d3penA()) {
                                Gyx10a.rrOpSI(1354702075, i35, -1, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator.<anonymous>.<anonymous> (SfHorizontalScrollIndicator.kt:62)");
                            }
                            HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(BoxWithConstraints.dUI84(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(VX4rr.eLbhX59K(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(((GU39Hcg) RangesKt.coerceAtLeast(GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(BoxWithConstraints.ivfTYNl() - f211111111112)), GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(0)))).rJCQt16() * (iCoerceIn115 / 100.0f)), 0.0f, 2, null), f211111111112), fQLLw0g5), RFQ3AA8.eszJ2B0a.oZ7qYn()), j1117, w7Cnq5IvfTYNl111110), sFMiYa3, 0);
                            if (Gyx10a.d3penA()) {
                                Gyx10a.m7KrVcu();
                            }
                        }
                    };
                    float f211111111115 = fQLLw0g5;
                    VVpVRy.eszJ2B0a(jqavhQ1ORKN115, rfq3aa8OZ7qYn115, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1354702075, true, function117, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.dUI84();
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    f19 = fQLLw0g3;
                    f20 = fQLLw0g7;
                    f21 = f211111111115;
                    f22 = fQLLw0g6;
                    f23 = f211111111113;
                    f24 = f211111111114;
                    f25 = f211111111112;
                }
                jqavh3 = jqavh2;
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.widgets.component.scrollindicator.MY3jR
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SfHorizontalScrollIndicatorKt.SfHorizontalScrollIndicator_6qxQ55A$lambda$1(i10, j10, j11, jqavh3, f24, f19, f23, f25, f21, f22, f20, i11, i12, i13, (SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i33 = i12 | 6;
            i31 = i33;
            if ((i16 & 306783379) != 306783378) {
                if (i34 != 0) {
                    jqavh2 = JQAVH.eszJ2B0a;
                }
                if (i17 != 0) {
                    fQLLw0g2 = GU39Hcg.qLLw0g(70);
                } else {
                    fQLLw0g2 = f17;
                }
                if (i20 != 0) {
                    fQLLw0g3 = GU39Hcg.qLLw0g(i18);
                } else {
                    fQLLw0g3 = f18;
                }
                if (i22 != 0) {
                    fQLLw0g4 = GU39Hcg.qLLw0g(9);
                } else {
                    fQLLw0g4 = f12;
                }
                if (i24 != 0) {
                    fQLLw0g = GU39Hcg.qLLw0g(12);
                }
                if (i26 != 0) {
                    fQLLw0g5 = GU39Hcg.qLLw0g(4);
                } else {
                    fQLLw0g5 = f14;
                }
                if (i28 != 0) {
                    fQLLw0g6 = GU39Hcg.qLLw0g(20);
                } else {
                    fQLLw0g6 = f15;
                }
                final float f211111111116 = fQLLw0g;
                float f211111111117 = fQLLw0g4;
                if (i30 != 0) {
                    fQLLw0g7 = GU39Hcg.qLLw0g(2);
                } else {
                    fQLLw0g7 = f16;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(1464429343, i16, i31, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator (SfHorizontalScrollIndicator.kt:38)");
                }
                final int iCoerceIn116 = RangesKt.coerceIn(i10, 0, 100);
                W7Cnq5 w7Cnq5IvfTYNl111111 = r11p5ikb.GU39Hcg.ivfTYNl(f211111111117);
                final W7Cnq5 w7Cnq5IvfTYNl111112 = r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g6);
                JQAVH jqavhRjljd6i116 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(jqavh2, fQLLw0g2), fQLLw0g3);
                RFQ3AA8.MY3jR mY3jR11111116 = RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdOZ7qYn116 = HicDZW.oZ7qYn(mY3jR11111116.yxejkub(), false);
                iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp116 = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E116 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i116);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11111117 = androidx.compose.ui.node.W7Cnq5.dUI84;
                float f211111111118 = fQLLw0g2;
                function0EszJ2B0a = mY3jR11111117.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn116, mY3jR11111117.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp116, mY3jR11111117.dUI84());
                function2AXYSYCVY = mY3jR11111117.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E116, mY3jR11111117.osx7Pl0E());
                Bv3FS bv3FS116 = Bv3FS.eszJ2B0a;
                JQAVH.MY3jR mY3jR11111118 = JQAVH.eszJ2B0a;
                HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR11111118, 0.0f, 1, null), fQLLw0g3), j11, w7Cnq5IvfTYNl111111), sFMiYaMK94T, 0);
                JQAVH jqavhQ1ORKN116 = Db8eU7XV.q1ORKN(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR11111118, 0.0f, 1, null), 0.0f, 1, null), fQLLw0g7, 0.0f, 2, null);
                RFQ3AA8 rfq3aa8OZ7qYn116 = mY3jR11111116.oZ7qYn();
                final long j1118 = j12;
                Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit> function118 = new Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicatorKt$SfHorizontalScrollIndicator$1$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, SFMiYa sFMiYa4, Integer num) {
                        invoke(sFMiYa3, sFMiYa4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, SFMiYa sFMiYa3, int i35) {
                        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i35 & 6) == 0) {
                            i35 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                        }
                        if ((i35 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                            sFMiYa3.qLLw0g();
                            return;
                        }
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(1354702075, i35, -1, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator.<anonymous>.<anonymous> (SfHorizontalScrollIndicator.kt:62)");
                        }
                        HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(BoxWithConstraints.dUI84(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(VX4rr.eLbhX59K(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(((GU39Hcg) RangesKt.coerceAtLeast(GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(BoxWithConstraints.ivfTYNl() - f211111111116)), GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(0)))).rJCQt16() * (iCoerceIn116 / 100.0f)), 0.0f, 2, null), f211111111116), fQLLw0g5), RFQ3AA8.eszJ2B0a.oZ7qYn()), j1118, w7Cnq5IvfTYNl111112), sFMiYa3, 0);
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                    }
                };
                float f211111111119 = fQLLw0g5;
                VVpVRy.eszJ2B0a(jqavhQ1ORKN116, rfq3aa8OZ7qYn116, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1354702075, true, function118, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.dUI84();
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                f19 = fQLLw0g3;
                f20 = fQLLw0g7;
                f21 = f211111111119;
                f22 = fQLLw0g6;
                f23 = f211111111117;
                f24 = f211111111118;
                f25 = f211111111116;
            } else {
                if (i34 != 0) {
                    jqavh2 = JQAVH.eszJ2B0a;
                }
                if (i17 != 0) {
                    fQLLw0g2 = GU39Hcg.qLLw0g(70);
                } else {
                    fQLLw0g2 = f17;
                }
                if (i20 != 0) {
                    fQLLw0g3 = GU39Hcg.qLLw0g(i18);
                } else {
                    fQLLw0g3 = f18;
                }
                if (i22 != 0) {
                    fQLLw0g4 = GU39Hcg.qLLw0g(9);
                } else {
                    fQLLw0g4 = f12;
                }
                if (i24 != 0) {
                    fQLLw0g = GU39Hcg.qLLw0g(12);
                }
                if (i26 != 0) {
                    fQLLw0g5 = GU39Hcg.qLLw0g(4);
                } else {
                    fQLLw0g5 = f14;
                }
                if (i28 != 0) {
                    fQLLw0g6 = GU39Hcg.qLLw0g(20);
                } else {
                    fQLLw0g6 = f15;
                }
                final float f2111111111110 = fQLLw0g;
                float f2111111111111 = fQLLw0g4;
                if (i30 != 0) {
                    fQLLw0g7 = GU39Hcg.qLLw0g(2);
                } else {
                    fQLLw0g7 = f16;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(1464429343, i16, i31, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator (SfHorizontalScrollIndicator.kt:38)");
                }
                final int iCoerceIn117 = RangesKt.coerceIn(i10, 0, 100);
                W7Cnq5 w7Cnq5IvfTYNl111113 = r11p5ikb.GU39Hcg.ivfTYNl(f2111111111111);
                final W7Cnq5 w7Cnq5IvfTYNl111114 = r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g6);
                JQAVH jqavhRjljd6i117 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(jqavh2, fQLLw0g2), fQLLw0g3);
                RFQ3AA8.MY3jR mY3jR11111119 = RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdOZ7qYn117 = HicDZW.oZ7qYn(mY3jR11111119.yxejkub(), false);
                iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp117 = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E117 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i117);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111111110 = androidx.compose.ui.node.W7Cnq5.dUI84;
                float f2111111111112 = fQLLw0g2;
                function0EszJ2B0a = mY3jR111111110.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn117, mY3jR111111110.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp117, mY3jR111111110.dUI84());
                function2AXYSYCVY = mY3jR111111110.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E117, mY3jR111111110.osx7Pl0E());
                Bv3FS bv3FS117 = Bv3FS.eszJ2B0a;
                JQAVH.MY3jR mY3jR111111111 = JQAVH.eszJ2B0a;
                HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR111111111, 0.0f, 1, null), fQLLw0g3), j11, w7Cnq5IvfTYNl111113), sFMiYaMK94T, 0);
                JQAVH jqavhQ1ORKN117 = Db8eU7XV.q1ORKN(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR111111111, 0.0f, 1, null), 0.0f, 1, null), fQLLw0g7, 0.0f, 2, null);
                RFQ3AA8 rfq3aa8OZ7qYn117 = mY3jR11111119.oZ7qYn();
                final long j1119 = j12;
                Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit> function119 = new Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicatorKt$SfHorizontalScrollIndicator$1$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, SFMiYa sFMiYa4, Integer num) {
                        invoke(sFMiYa3, sFMiYa4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, SFMiYa sFMiYa3, int i35) {
                        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i35 & 6) == 0) {
                            i35 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                        }
                        if ((i35 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                            sFMiYa3.qLLw0g();
                            return;
                        }
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(1354702075, i35, -1, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator.<anonymous>.<anonymous> (SfHorizontalScrollIndicator.kt:62)");
                        }
                        HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(BoxWithConstraints.dUI84(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(VX4rr.eLbhX59K(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(((GU39Hcg) RangesKt.coerceAtLeast(GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(BoxWithConstraints.ivfTYNl() - f2111111111110)), GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(0)))).rJCQt16() * (iCoerceIn117 / 100.0f)), 0.0f, 2, null), f2111111111110), fQLLw0g5), RFQ3AA8.eszJ2B0a.oZ7qYn()), j1119, w7Cnq5IvfTYNl111114), sFMiYa3, 0);
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                    }
                };
                float f2111111111113 = fQLLw0g5;
                VVpVRy.eszJ2B0a(jqavhQ1ORKN117, rfq3aa8OZ7qYn117, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1354702075, true, function119, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.dUI84();
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                f19 = fQLLw0g3;
                f20 = fQLLw0g7;
                f21 = f2111111111113;
                f22 = fQLLw0g6;
                f23 = f2111111111111;
                f24 = f2111111111112;
                f25 = f2111111111110;
            }
            jqavh3 = jqavh2;
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.widgets.component.scrollindicator.MY3jR
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SfHorizontalScrollIndicatorKt.SfHorizontalScrollIndicator_6qxQ55A$lambda$1(i10, j10, j11, jqavh3, f24, f19, f23, f25, f21, f22, f20, i11, i12, i13, (SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i16 |= 100663296;
        i28 = i13 & ConstantsKt.MINIMUM_BLOCK_SIZE;
        if (i28 != 0) {
            i16 |= 805306368;
        } else if ((i11 & 805306368) != 0) {
            if (sFMiYaMK94T.oyaOvpOs(f15)) {
                i29 = 536870912;
            } else {
                i29 = 268435456;
            }
            i16 |= i29;
        }
        i30 = 1024 & i13;
        if (i30 != 0) {
            if ((i12 & 6) == 0) {
                if (sFMiYaMK94T.oyaOvpOs(f16)) {
                    i32 = 4;
                } else {
                    i32 = 2;
                }
                i33 = i12 | i32;
            } else {
                i31 = i12;
            }
            if ((i16 & 306783379) != 306783378) {
                if (i34 != 0) {
                    jqavh2 = JQAVH.eszJ2B0a;
                }
                if (i17 != 0) {
                    fQLLw0g2 = GU39Hcg.qLLw0g(70);
                } else {
                    fQLLw0g2 = f17;
                }
                if (i20 != 0) {
                    fQLLw0g3 = GU39Hcg.qLLw0g(i18);
                } else {
                    fQLLw0g3 = f18;
                }
                if (i22 != 0) {
                    fQLLw0g4 = GU39Hcg.qLLw0g(9);
                } else {
                    fQLLw0g4 = f12;
                }
                if (i24 != 0) {
                    fQLLw0g = GU39Hcg.qLLw0g(12);
                }
                if (i26 != 0) {
                    fQLLw0g5 = GU39Hcg.qLLw0g(4);
                } else {
                    fQLLw0g5 = f14;
                }
                if (i28 != 0) {
                    fQLLw0g6 = GU39Hcg.qLLw0g(20);
                } else {
                    fQLLw0g6 = f15;
                }
                final float f2111111111114 = fQLLw0g;
                float f2111111111115 = fQLLw0g4;
                if (i30 != 0) {
                    fQLLw0g7 = GU39Hcg.qLLw0g(2);
                } else {
                    fQLLw0g7 = f16;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(1464429343, i16, i31, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator (SfHorizontalScrollIndicator.kt:38)");
                }
                final int iCoerceIn118 = RangesKt.coerceIn(i10, 0, 100);
                W7Cnq5 w7Cnq5IvfTYNl111115 = r11p5ikb.GU39Hcg.ivfTYNl(f2111111111115);
                final W7Cnq5 w7Cnq5IvfTYNl111116 = r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g6);
                JQAVH jqavhRjljd6i118 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(jqavh2, fQLLw0g2), fQLLw0g3);
                RFQ3AA8.MY3jR mY3jR111111112 = RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdOZ7qYn118 = HicDZW.oZ7qYn(mY3jR111111112.yxejkub(), false);
                iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp118 = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E118 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i118);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111111113 = androidx.compose.ui.node.W7Cnq5.dUI84;
                float f2111111111116 = fQLLw0g2;
                function0EszJ2B0a = mY3jR111111113.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn118, mY3jR111111113.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp118, mY3jR111111113.dUI84());
                function2AXYSYCVY = mY3jR111111113.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E118, mY3jR111111113.osx7Pl0E());
                Bv3FS bv3FS118 = Bv3FS.eszJ2B0a;
                JQAVH.MY3jR mY3jR111111114 = JQAVH.eszJ2B0a;
                HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR111111114, 0.0f, 1, null), fQLLw0g3), j11, w7Cnq5IvfTYNl111115), sFMiYaMK94T, 0);
                JQAVH jqavhQ1ORKN118 = Db8eU7XV.q1ORKN(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR111111114, 0.0f, 1, null), 0.0f, 1, null), fQLLw0g7, 0.0f, 2, null);
                RFQ3AA8 rfq3aa8OZ7qYn118 = mY3jR111111112.oZ7qYn();
                final long j11110 = j12;
                Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit> function1110 = new Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicatorKt$SfHorizontalScrollIndicator$1$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, SFMiYa sFMiYa4, Integer num) {
                        invoke(sFMiYa3, sFMiYa4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, SFMiYa sFMiYa3, int i35) {
                        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i35 & 6) == 0) {
                            i35 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                        }
                        if ((i35 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                            sFMiYa3.qLLw0g();
                            return;
                        }
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(1354702075, i35, -1, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator.<anonymous>.<anonymous> (SfHorizontalScrollIndicator.kt:62)");
                        }
                        HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(BoxWithConstraints.dUI84(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(VX4rr.eLbhX59K(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(((GU39Hcg) RangesKt.coerceAtLeast(GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(BoxWithConstraints.ivfTYNl() - f2111111111114)), GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(0)))).rJCQt16() * (iCoerceIn118 / 100.0f)), 0.0f, 2, null), f2111111111114), fQLLw0g5), RFQ3AA8.eszJ2B0a.oZ7qYn()), j11110, w7Cnq5IvfTYNl111116), sFMiYa3, 0);
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                    }
                };
                float f2111111111117 = fQLLw0g5;
                VVpVRy.eszJ2B0a(jqavhQ1ORKN118, rfq3aa8OZ7qYn118, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1354702075, true, function1110, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.dUI84();
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                f19 = fQLLw0g3;
                f20 = fQLLw0g7;
                f21 = f2111111111117;
                f22 = fQLLw0g6;
                f23 = f2111111111115;
                f24 = f2111111111116;
                f25 = f2111111111114;
            } else {
                if (i34 != 0) {
                    jqavh2 = JQAVH.eszJ2B0a;
                }
                if (i17 != 0) {
                    fQLLw0g2 = GU39Hcg.qLLw0g(70);
                } else {
                    fQLLw0g2 = f17;
                }
                if (i20 != 0) {
                    fQLLw0g3 = GU39Hcg.qLLw0g(i18);
                } else {
                    fQLLw0g3 = f18;
                }
                if (i22 != 0) {
                    fQLLw0g4 = GU39Hcg.qLLw0g(9);
                } else {
                    fQLLw0g4 = f12;
                }
                if (i24 != 0) {
                    fQLLw0g = GU39Hcg.qLLw0g(12);
                }
                if (i26 != 0) {
                    fQLLw0g5 = GU39Hcg.qLLw0g(4);
                } else {
                    fQLLw0g5 = f14;
                }
                if (i28 != 0) {
                    fQLLw0g6 = GU39Hcg.qLLw0g(20);
                } else {
                    fQLLw0g6 = f15;
                }
                final float f2111111111118 = fQLLw0g;
                float f2111111111119 = fQLLw0g4;
                if (i30 != 0) {
                    fQLLw0g7 = GU39Hcg.qLLw0g(2);
                } else {
                    fQLLw0g7 = f16;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(1464429343, i16, i31, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator (SfHorizontalScrollIndicator.kt:38)");
                }
                final int iCoerceIn119 = RangesKt.coerceIn(i10, 0, 100);
                W7Cnq5 w7Cnq5IvfTYNl111117 = r11p5ikb.GU39Hcg.ivfTYNl(f2111111111119);
                final W7Cnq5 w7Cnq5IvfTYNl111118 = r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g6);
                JQAVH jqavhRjljd6i119 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(jqavh2, fQLLw0g2), fQLLw0g3);
                RFQ3AA8.MY3jR mY3jR111111115 = RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdOZ7qYn119 = HicDZW.oZ7qYn(mY3jR111111115.yxejkub(), false);
                iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp119 = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E119 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i119);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111111116 = androidx.compose.ui.node.W7Cnq5.dUI84;
                float f21111111111110 = fQLLw0g2;
                function0EszJ2B0a = mY3jR111111116.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn119, mY3jR111111116.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp119, mY3jR111111116.dUI84());
                function2AXYSYCVY = mY3jR111111116.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E119, mY3jR111111116.osx7Pl0E());
                Bv3FS bv3FS119 = Bv3FS.eszJ2B0a;
                JQAVH.MY3jR mY3jR111111117 = JQAVH.eszJ2B0a;
                HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR111111117, 0.0f, 1, null), fQLLw0g3), j11, w7Cnq5IvfTYNl111117), sFMiYaMK94T, 0);
                JQAVH jqavhQ1ORKN119 = Db8eU7XV.q1ORKN(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR111111117, 0.0f, 1, null), 0.0f, 1, null), fQLLw0g7, 0.0f, 2, null);
                RFQ3AA8 rfq3aa8OZ7qYn119 = mY3jR111111115.oZ7qYn();
                final long j11111 = j12;
                Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit> function1111 = new Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicatorKt$SfHorizontalScrollIndicator$1$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, SFMiYa sFMiYa4, Integer num) {
                        invoke(sFMiYa3, sFMiYa4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, SFMiYa sFMiYa3, int i35) {
                        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i35 & 6) == 0) {
                            i35 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                        }
                        if ((i35 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                            sFMiYa3.qLLw0g();
                            return;
                        }
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(1354702075, i35, -1, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator.<anonymous>.<anonymous> (SfHorizontalScrollIndicator.kt:62)");
                        }
                        HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(BoxWithConstraints.dUI84(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(VX4rr.eLbhX59K(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(((GU39Hcg) RangesKt.coerceAtLeast(GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(BoxWithConstraints.ivfTYNl() - f2111111111118)), GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(0)))).rJCQt16() * (iCoerceIn119 / 100.0f)), 0.0f, 2, null), f2111111111118), fQLLw0g5), RFQ3AA8.eszJ2B0a.oZ7qYn()), j11111, w7Cnq5IvfTYNl111118), sFMiYa3, 0);
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                    }
                };
                float f21111111111111 = fQLLw0g5;
                VVpVRy.eszJ2B0a(jqavhQ1ORKN119, rfq3aa8OZ7qYn119, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1354702075, true, function1111, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.dUI84();
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                f19 = fQLLw0g3;
                f20 = fQLLw0g7;
                f21 = f21111111111111;
                f22 = fQLLw0g6;
                f23 = f2111111111119;
                f24 = f21111111111110;
                f25 = f2111111111118;
            }
            jqavh3 = jqavh2;
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.widgets.component.scrollindicator.MY3jR
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SfHorizontalScrollIndicatorKt.SfHorizontalScrollIndicator_6qxQ55A$lambda$1(i10, j10, j11, jqavh3, f24, f19, f23, f25, f21, f22, f20, i11, i12, i13, (SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i33 = i12 | 6;
        i31 = i33;
        if ((i16 & 306783379) != 306783378) {
            if (i34 != 0) {
                jqavh2 = JQAVH.eszJ2B0a;
            }
            if (i17 != 0) {
                fQLLw0g2 = GU39Hcg.qLLw0g(70);
            } else {
                fQLLw0g2 = f17;
            }
            if (i20 != 0) {
                fQLLw0g3 = GU39Hcg.qLLw0g(i18);
            } else {
                fQLLw0g3 = f18;
            }
            if (i22 != 0) {
                fQLLw0g4 = GU39Hcg.qLLw0g(9);
            } else {
                fQLLw0g4 = f12;
            }
            if (i24 != 0) {
                fQLLw0g = GU39Hcg.qLLw0g(12);
            }
            if (i26 != 0) {
                fQLLw0g5 = GU39Hcg.qLLw0g(4);
            } else {
                fQLLw0g5 = f14;
            }
            if (i28 != 0) {
                fQLLw0g6 = GU39Hcg.qLLw0g(20);
            } else {
                fQLLw0g6 = f15;
            }
            final float f21111111111112 = fQLLw0g;
            float f21111111111113 = fQLLw0g4;
            if (i30 != 0) {
                fQLLw0g7 = GU39Hcg.qLLw0g(2);
            } else {
                fQLLw0g7 = f16;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(1464429343, i16, i31, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator (SfHorizontalScrollIndicator.kt:38)");
            }
            final int iCoerceIn1110 = RangesKt.coerceIn(i10, 0, 100);
            W7Cnq5 w7Cnq5IvfTYNl111119 = r11p5ikb.GU39Hcg.ivfTYNl(f21111111111113);
            final W7Cnq5 w7Cnq5IvfTYNl1111110 = r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g6);
            JQAVH jqavhRjljd6i1110 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(jqavh2, fQLLw0g2), fQLLw0g3);
            RFQ3AA8.MY3jR mY3jR111111118 = RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdOZ7qYn1110 = HicDZW.oZ7qYn(mY3jR111111118.yxejkub(), false);
            iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp1110 = sFMiYaMK94T.zDWsfFRp();
            JQAVH jqavhOsx7Pl0E1110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i1110);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111111119 = androidx.compose.ui.node.W7Cnq5.dUI84;
            float f21111111111114 = fQLLw0g2;
            function0EszJ2B0a = mY3jR111111119.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn1110, mY3jR111111119.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp1110, mY3jR111111119.dUI84());
            function2AXYSYCVY = mY3jR111111119.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E1110, mY3jR111111119.osx7Pl0E());
            Bv3FS bv3FS1110 = Bv3FS.eszJ2B0a;
            JQAVH.MY3jR mY3jR1111111110 = JQAVH.eszJ2B0a;
            HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR1111111110, 0.0f, 1, null), fQLLw0g3), j11, w7Cnq5IvfTYNl111119), sFMiYaMK94T, 0);
            JQAVH jqavhQ1ORKN1110 = Db8eU7XV.q1ORKN(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR1111111110, 0.0f, 1, null), 0.0f, 1, null), fQLLw0g7, 0.0f, 2, null);
            RFQ3AA8 rfq3aa8OZ7qYn1110 = mY3jR111111118.oZ7qYn();
            final long j11112 = j12;
            Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit> function1112 = new Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicatorKt$SfHorizontalScrollIndicator$1$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, SFMiYa sFMiYa4, Integer num) {
                    invoke(sFMiYa3, sFMiYa4, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, SFMiYa sFMiYa3, int i35) {
                    Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                    if ((i35 & 6) == 0) {
                        i35 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                    }
                    if ((i35 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                        sFMiYa3.qLLw0g();
                        return;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(1354702075, i35, -1, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator.<anonymous>.<anonymous> (SfHorizontalScrollIndicator.kt:62)");
                    }
                    HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(BoxWithConstraints.dUI84(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(VX4rr.eLbhX59K(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(((GU39Hcg) RangesKt.coerceAtLeast(GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(BoxWithConstraints.ivfTYNl() - f21111111111112)), GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(0)))).rJCQt16() * (iCoerceIn1110 / 100.0f)), 0.0f, 2, null), f21111111111112), fQLLw0g5), RFQ3AA8.eszJ2B0a.oZ7qYn()), j11112, w7Cnq5IvfTYNl1111110), sFMiYa3, 0);
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                }
            };
            float f21111111111115 = fQLLw0g5;
            VVpVRy.eszJ2B0a(jqavhQ1ORKN1110, rfq3aa8OZ7qYn1110, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1354702075, true, function1112, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
            sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.dUI84();
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
            f19 = fQLLw0g3;
            f20 = fQLLw0g7;
            f21 = f21111111111115;
            f22 = fQLLw0g6;
            f23 = f21111111111113;
            f24 = f21111111111114;
            f25 = f21111111111112;
        } else {
            if (i34 != 0) {
                jqavh2 = JQAVH.eszJ2B0a;
            }
            if (i17 != 0) {
                fQLLw0g2 = GU39Hcg.qLLw0g(70);
            } else {
                fQLLw0g2 = f17;
            }
            if (i20 != 0) {
                fQLLw0g3 = GU39Hcg.qLLw0g(i18);
            } else {
                fQLLw0g3 = f18;
            }
            if (i22 != 0) {
                fQLLw0g4 = GU39Hcg.qLLw0g(9);
            } else {
                fQLLw0g4 = f12;
            }
            if (i24 != 0) {
                fQLLw0g = GU39Hcg.qLLw0g(12);
            }
            if (i26 != 0) {
                fQLLw0g5 = GU39Hcg.qLLw0g(4);
            } else {
                fQLLw0g5 = f14;
            }
            if (i28 != 0) {
                fQLLw0g6 = GU39Hcg.qLLw0g(20);
            } else {
                fQLLw0g6 = f15;
            }
            final float f21111111111116 = fQLLw0g;
            float f21111111111117 = fQLLw0g4;
            if (i30 != 0) {
                fQLLw0g7 = GU39Hcg.qLLw0g(2);
            } else {
                fQLLw0g7 = f16;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(1464429343, i16, i31, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator (SfHorizontalScrollIndicator.kt:38)");
            }
            final int iCoerceIn1111 = RangesKt.coerceIn(i10, 0, 100);
            W7Cnq5 w7Cnq5IvfTYNl1111111 = r11p5ikb.GU39Hcg.ivfTYNl(f21111111111117);
            final W7Cnq5 w7Cnq5IvfTYNl1111112 = r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g6);
            JQAVH jqavhRjljd6i1111 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(jqavh2, fQLLw0g2), fQLLw0g3);
            RFQ3AA8.MY3jR mY3jR1111111111 = RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdOZ7qYn1111 = HicDZW.oZ7qYn(mY3jR1111111111.yxejkub(), false);
            iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp1111 = sFMiYaMK94T.zDWsfFRp();
            JQAVH jqavhOsx7Pl0E1111 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i1111);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1111111112 = androidx.compose.ui.node.W7Cnq5.dUI84;
            float f21111111111118 = fQLLw0g2;
            function0EszJ2B0a = mY3jR1111111112.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn1111, mY3jR1111111112.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp1111, mY3jR1111111112.dUI84());
            function2AXYSYCVY = mY3jR1111111112.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E1111, mY3jR1111111112.osx7Pl0E());
            Bv3FS bv3FS1111 = Bv3FS.eszJ2B0a;
            JQAVH.MY3jR mY3jR1111111113 = JQAVH.eszJ2B0a;
            HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR1111111113, 0.0f, 1, null), fQLLw0g3), j11, w7Cnq5IvfTYNl1111111), sFMiYaMK94T, 0);
            JQAVH jqavhQ1ORKN1111 = Db8eU7XV.q1ORKN(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR1111111113, 0.0f, 1, null), 0.0f, 1, null), fQLLw0g7, 0.0f, 2, null);
            RFQ3AA8 rfq3aa8OZ7qYn1111 = mY3jR1111111111.oZ7qYn();
            final long j11113 = j12;
            Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit> function1113 = new Function3<androidx.compose.foundation.layout.SFMiYa, SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicatorKt$SfHorizontalScrollIndicator$1$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, SFMiYa sFMiYa4, Integer num) {
                    invoke(sFMiYa3, sFMiYa4, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, SFMiYa sFMiYa3, int i35) {
                    Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                    if ((i35 & 6) == 0) {
                        i35 |= sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2;
                    }
                    if ((i35 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                        sFMiYa3.qLLw0g();
                        return;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(1354702075, i35, -1, "net.one97.storefront.widgets.component.scrollindicator.SfHorizontalScrollIndicator.<anonymous>.<anonymous> (SfHorizontalScrollIndicator.kt:62)");
                    }
                    HicDZW.eszJ2B0a(N1vNRFSd.eLbhX59K(BoxWithConstraints.dUI84(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(VX4rr.eLbhX59K(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(((GU39Hcg) RangesKt.coerceAtLeast(GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(BoxWithConstraints.ivfTYNl() - f21111111111116)), GU39Hcg.oZ7qYn(GU39Hcg.qLLw0g(0)))).rJCQt16() * (iCoerceIn1111 / 100.0f)), 0.0f, 2, null), f21111111111116), fQLLw0g5), RFQ3AA8.eszJ2B0a.oZ7qYn()), j11113, w7Cnq5IvfTYNl1111112), sFMiYa3, 0);
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                }
            };
            float f21111111111119 = fQLLw0g5;
            VVpVRy.eszJ2B0a(jqavhQ1ORKN1111, rfq3aa8OZ7qYn1111, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1354702075, true, function1113, sFMiYaMK94T, 54), sFMiYaMK94T, 3120, 4);
            sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.dUI84();
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
            f19 = fQLLw0g3;
            f20 = fQLLw0g7;
            f21 = f21111111111119;
            f22 = fQLLw0g6;
            f23 = f21111111111117;
            f24 = f21111111111118;
            f25 = f21111111111116;
        }
        jqavh3 = jqavh2;
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.widgets.component.scrollindicator.MY3jR
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SfHorizontalScrollIndicatorKt.SfHorizontalScrollIndicator_6qxQ55A$lambda$1(i10, j10, j11, jqavh3, f24, f19, f23, f25, f21, f22, f20, i11, i12, i13, (SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SfHorizontalScrollIndicator_6qxQ55A$lambda$1(int i10, long j10, long j11, JQAVH jqavh, float f10, float f11, float f12, float f13, float f14, float f15, float f16, int i11, int i12, int i13, SFMiYa sFMiYa, int i14) {
        m2114SfHorizontalScrollIndicator6qxQ55A(i10, j10, j11, jqavh, f10, f11, f12, f13, f14, f15, f16, sFMiYa, FOuNY.eszJ2B0a(i11 | 1), FOuNY.eszJ2B0a(i12), i13);
        return Unit.INSTANCE;
    }

    public static final Pair<Float, Float> computeHorizontalScrollThumbEdgeGapsDp(float f10, float f11, float f12, int i10) {
        float fComputeHorizontalScrollThumbOffsetDp = computeHorizontalScrollThumbOffsetDp(f10, f11, f12, i10);
        return TuplesKt.to(Float.valueOf(fComputeHorizontalScrollThumbOffsetDp), Float.valueOf((f10 - fComputeHorizontalScrollThumbOffsetDp) - f11));
    }

    public static final float computeHorizontalScrollThumbOffsetDp(float f10, float f11, float f12, int i10) {
        return f12 + (RangesKt.coerceAtLeast(RangesKt.coerceAtLeast(f10 - (2.0f * f12), 0.0f) - f11, 0.0f) * (RangesKt.coerceIn(i10, 0, 100) / 100.0f));
    }
}
