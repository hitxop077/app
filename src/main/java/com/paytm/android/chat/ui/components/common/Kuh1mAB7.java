package com.paytm.android.chat.ui.components.common;

import androidx.compose.foundation.layout.CPitRVD;
import androidx.compose.material.Ctz0A;
import androidx.compose.material.HTDmd;
import androidx.compose.material.LzHtV;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.ui.graphics.H2DWl;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class Kuh1mAB7 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function2 {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ long njNibPNp;
        public final /* synthetic */ Function0 vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function3 {
            public final /* synthetic */ String njNibPNp;

            public MY3jR(String str) {
                this.njNibPNp = str;
            }

            public final void eszJ2B0a(CPitRVD TextButton, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1703050033, i10, -1, "com.paytm.android.chat.ui.components.common.FullWidthSnackBar.<anonymous>.<anonymous> (SnackBar.kt:42)");
                }
                HTDmd.aXYSYCVY(this.njNibPNp, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa, 0, 0, 131070);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                eszJ2B0a((CPitRVD) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        public AAnYcst(long j10, Function0 function0, String str) {
            this.njNibPNp = j10;
            this.vo5p9AUA = function0;
            this.gmzPK = str;
        }

        public static final Unit eLbhX59K(Function0 function0) {
            function0.invoke();
            return Unit.INSTANCE;
        }

        public final void aXYSYCVY(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1903140268, i10, -1, "com.paytm.android.chat.ui.components.common.FullWidthSnackBar.<anonymous> (SnackBar.kt:39)");
            }
            androidx.compose.material.N1vNRFSd n1vNRFSdRjljd6i = androidx.compose.material.XbU7b.eszJ2B0a.rjljd6i(0L, this.njNibPNp, 0L, sFMiYa, androidx.compose.material.XbU7b.q1ORKN << 9, 5);
            sFMiYa.rJCQt16(5004770);
            boolean zMTWLV = sFMiYa.mTWLV(this.vo5p9AUA);
            final Function0 function0 = this.vo5p9AUA;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.components.common.ECK8f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Kuh1mAB7.AAnYcst.eLbhX59K(function0);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.material.GU39Hcg.zDWsfFRp((Function0) objSgXstV, null, false, null, null, null, null, n1vNRFSdRjljd6i, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1703050033, true, new MY3jR(this.gmzPK), sFMiYa, 54), sFMiYa, 805306368, 382);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            aXYSYCVY((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function2 {
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ androidx.compose.ui.JQAVH vo5p9AUA;

        public MY3jR(String str, androidx.compose.ui.JQAVH jqavh) {
            this.njNibPNp = str;
            this.vo5p9AUA = jqavh;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1885374115, i10, -1, "com.paytm.android.chat.ui.components.common.FullWidthSnackBar.<anonymous> (SnackBar.kt:51)");
            }
            HTDmd.aXYSYCVY(this.njNibPNp, this.vo5p9AUA, 0L, 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 0, 0, null, null, sFMiYa, 0, 0, 130556);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[com.paytm.android.chat.utils.UjGBKKw.values().length];
            try {
                iArr[com.paytm.android.chat.utils.UjGBKKw.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.paytm.android.chat.utils.UjGBKKw.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[com.paytm.android.chat.utils.UjGBKKw.WARNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0114  */
    /* JADX WARN: Code duplicated, block: B:101:0x0117  */
    /* JADX WARN: Code duplicated, block: B:103:0x011b  */
    /* JADX WARN: Code duplicated, block: B:105:0x0121  */
    /* JADX WARN: Code duplicated, block: B:106:0x0124  */
    /* JADX WARN: Code duplicated, block: B:110:0x0130  */
    /* JADX WARN: Code duplicated, block: B:114:0x014a  */
    /* JADX WARN: Code duplicated, block: B:116:0x0157  */
    /* JADX WARN: Code duplicated, block: B:132:0x018b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:133:0x018d  */
    /* JADX WARN: Code duplicated, block: B:134:0x0190  */
    /* JADX WARN: Code duplicated, block: B:136:0x0194  */
    /* JADX WARN: Code duplicated, block: B:137:0x0196  */
    /* JADX WARN: Code duplicated, block: B:140:0x019b  */
    /* JADX WARN: Code duplicated, block: B:141:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:144:0x01af  */
    /* JADX WARN: Code duplicated, block: B:145:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:148:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:149:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:152:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:153:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:155:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:156:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:159:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:161:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:164:0x0212  */
    /* JADX WARN: Code duplicated, block: B:167:0x0226  */
    /* JADX WARN: Code duplicated, block: B:168:0x0233  */
    /* JADX WARN: Code duplicated, block: B:171:0x026e  */
    /* JADX WARN: Code duplicated, block: B:175:0x0285  */
    /* JADX WARN: Code duplicated, block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0052  */
    /* JADX WARN: Code duplicated, block: B:30:0x005a  */
    /* JADX WARN: Code duplicated, block: B:31:0x005d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0063  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:39:0x006d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:45:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0084  */
    /* JADX WARN: Code duplicated, block: B:53:0x0095  */
    /* JADX WARN: Code duplicated, block: B:55:0x0099  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:95:0x0107  */
    /* JADX WARN: Code duplicated, block: B:96:0x010a  */
    public static final void eLbhX59K(androidx.compose.ui.JQAVH jqavh, boolean z10, H2DWl h2DWl, long j10, long j11, long j12, float f10, final String str, String str2, final Function0 function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        boolean z11;
        H2DWl h2DWl2;
        long j13;
        int i13;
        float f11;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        androidx.compose.ui.JQAVH jqavh2;
        boolean z12;
        H2DWl h2DWlELbhX59K;
        long jEszJ2B0a;
        long jUYRSwDm;
        long jAXYSYCVY;
        float fQLLw0g;
        float f12;
        String str3;
        long j14;
        androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final long j15;
        final String str4;
        final androidx.compose.ui.JQAVH jqavh3;
        final boolean z13;
        final H2DWl h2DWl3;
        final long j16;
        final long j17;
        final float f13;
        OTtpwH oTtpwHNyeBEo;
        int i19;
        int i20;
        int i21;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1003688374);
        int i22 = i11 & 1;
        if (i22 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i23 = i11 & 2;
        if (i23 == 0) {
            if ((i10 & 48) == 0) {
                z11 = z10;
                i12 |= sFMiYaMK94T.rtsRj(z11) ? 32 : 16;
            }
            if ((i10 & 384) == 0) {
                if ((i11 & 4) == 0) {
                    h2DWl2 = h2DWl;
                    int i24 = sFMiYaMK94T.mTWLV(h2DWl2) ? 256 : 128;
                    i12 |= i24;
                } else {
                    h2DWl2 = h2DWl;
                }
                i12 |= i24;
            } else {
                h2DWl2 = h2DWl;
            }
            if ((i10 & 3072) == 0) {
                if ((i11 & 8) == 0) {
                    j13 = j10;
                    if (sFMiYaMK94T.bsO5Vo(j13)) {
                        i21 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    }
                    i12 |= i21;
                } else {
                    j13 = j10;
                }
                i21 = RedirectTrail.MAX_SERIALIZED_LEN;
                i12 |= i21;
            } else {
                j13 = j10;
            }
            if ((i10 & 24576) != 0) {
                if ((i11 & 16) == 0 || !sFMiYaMK94T.bsO5Vo(j11)) {
                    i20 = 8192;
                } else {
                    i20 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                }
                i12 |= i20;
            }
            if ((196608 & i10) != 0) {
                if ((i11 & 32) == 0 || !sFMiYaMK94T.bsO5Vo(j12)) {
                    i19 = 65536;
                } else {
                    i19 = 131072;
                }
                i12 |= i19;
            }
            i13 = i11 & 64;
            if (i13 != 0) {
                if ((1572864 & i10) == 0) {
                    f11 = f10;
                    if (sFMiYaMK94T.oyaOvpOs(f11)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i12 |= i14;
                }
                if ((i11 & 128) != 0) {
                    i12 |= 12582912;
                } else if ((i10 & 12582912) == 0) {
                    if (sFMiYaMK94T.mTWLV(str)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i12 |= i15;
                }
                i16 = i11 & 256;
                if (i16 != 0) {
                    if ((i10 & 100663296) == 0) {
                        if (sFMiYaMK94T.mTWLV(str2)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i12 |= i17;
                    }
                    if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        i12 |= 805306368;
                    } else if ((i10 & 805306368) == 0) {
                        if (sFMiYaMK94T.aNB31q(function0)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i12 |= i18;
                    }
                    if ((306783379 & i12) == 306783378 || !sFMiYaMK94T.aXYSYCVY()) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                            if (i22 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh2 = jqavh;
                            }
                            if (i23 != 0) {
                                z12 = false;
                            } else {
                                z12 = z11;
                            }
                            if ((i11 & 4) != 0) {
                                h2DWlELbhX59K = androidx.compose.material.AL02fFI.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).eLbhX59K();
                                i12 &= -897;
                            } else {
                                h2DWlELbhX59K = h2DWl2;
                            }
                            if ((i11 & 8) != 0) {
                                jEszJ2B0a = Ctz0A.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                                i12 &= -7169;
                            } else {
                                jEszJ2B0a = j13;
                            }
                            if ((i11 & 16) != 0) {
                                jUYRSwDm = androidx.compose.material.AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).uYRSwDm();
                                i12 &= -57345;
                            } else {
                                jUYRSwDm = j11;
                            }
                            if ((i11 & 32) != 0) {
                                jAXYSYCVY = Ctz0A.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                                i12 &= -458753;
                            } else {
                                jAXYSYCVY = j12;
                            }
                            if (i13 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(6);
                            } else {
                                fQLLw0g = f11;
                            }
                            f12 = fQLLw0g;
                            if (i16 != 0) {
                                str3 = null;
                            } else {
                                str3 = str2;
                            }
                            j14 = jEszJ2B0a;
                        } else {
                            sFMiYaMK94T.qLLw0g();
                            if ((i11 & 4) != 0) {
                                i12 &= -897;
                            }
                            if ((i11 & 8) != 0) {
                                i12 &= -7169;
                            }
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                i12 &= -458753;
                            }
                            jqavh2 = jqavh;
                            jUYRSwDm = j11;
                            jAXYSYCVY = j12;
                            i12 = i12;
                            z12 = z11;
                            h2DWlELbhX59K = h2DWl2;
                            j14 = j13;
                            f12 = f11;
                            str3 = str2;
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-1003688374, i12, -1, "com.paytm.android.chat.ui.components.common.FullWidthSnackBar (SnackBar.kt:36)");
                        }
                        sFMiYaMK94T.rJCQt16(1823130714);
                        if (str3 != null) {
                            mY3jRIvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1903140268, true, new AAnYcst(jAXYSYCVY, function0, str3), sFMiYaMK94T, 54);
                        } else {
                            mY3jRIvfTYNl = null;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i25 = i12 << 3;
                        androidx.compose.ui.JQAVH jqavh4 = jqavh2;
                        sFMiYa2 = sFMiYaMK94T;
                        LzHtV.eLbhX59K(jqavh4, mY3jRIvfTYNl, z12, h2DWlELbhX59K, j14, jUYRSwDm, f12, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1885374115, true, new MY3jR(str, jqavh2), sFMiYaMK94T, 54), sFMiYa2, (i12 & 14) | 12582912 | (i25 & 896) | (i25 & 7168) | (57344 & i25) | (i25 & 458752) | (i12 & 3670016), 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        j15 = jAXYSYCVY;
                        str4 = str3;
                        jqavh3 = jqavh4;
                        z13 = z12;
                        h2DWl3 = h2DWlELbhX59K;
                        j16 = j14;
                        j17 = jUYRSwDm;
                        f13 = f12;
                    } else {
                        sFMiYaMK94T.qLLw0g();
                        sFMiYa2 = sFMiYaMK94T;
                        z13 = z11;
                        h2DWl3 = h2DWl2;
                        j16 = j13;
                        f13 = f11;
                        jqavh3 = jqavh;
                        j17 = j11;
                        j15 = j12;
                        str4 = str2;
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.FsJiNjAN
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return Kuh1mAB7.osx7Pl0E(jqavh3, z13, h2DWl3, j16, j17, j15, f13, str, str4, function0, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 100663296;
                if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    i12 |= 805306368;
                } else if ((i10 & 805306368) == 0) {
                    if (sFMiYaMK94T.aNB31q(function0)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i12 |= i18;
                }
                if ((306783379 & i12) == 306783378) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i22 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i23 != 0) {
                            z12 = false;
                        } else {
                            z12 = z11;
                        }
                        if ((i11 & 4) != 0) {
                            h2DWlELbhX59K = androidx.compose.material.AL02fFI.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).eLbhX59K();
                            i12 &= -897;
                        } else {
                            h2DWlELbhX59K = h2DWl2;
                        }
                        if ((i11 & 8) != 0) {
                            jEszJ2B0a = Ctz0A.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                            i12 &= -7169;
                        } else {
                            jEszJ2B0a = j13;
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = androidx.compose.material.AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).uYRSwDm();
                            i12 &= -57345;
                        } else {
                            jUYRSwDm = j11;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Ctz0A.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                            i12 &= -458753;
                        } else {
                            jAXYSYCVY = j12;
                        }
                        if (i13 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(6);
                        } else {
                            fQLLw0g = f11;
                        }
                        f12 = fQLLw0g;
                        if (i16 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        j14 = jEszJ2B0a;
                    } else {
                        if (i22 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i23 != 0) {
                            z12 = false;
                        } else {
                            z12 = z11;
                        }
                        if ((i11 & 4) != 0) {
                            h2DWlELbhX59K = androidx.compose.material.AL02fFI.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).eLbhX59K();
                            i12 &= -897;
                        } else {
                            h2DWlELbhX59K = h2DWl2;
                        }
                        if ((i11 & 8) != 0) {
                            jEszJ2B0a = Ctz0A.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                            i12 &= -7169;
                        } else {
                            jEszJ2B0a = j13;
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = androidx.compose.material.AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).uYRSwDm();
                            i12 &= -57345;
                        } else {
                            jUYRSwDm = j11;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Ctz0A.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                            i12 &= -458753;
                        } else {
                            jAXYSYCVY = j12;
                        }
                        if (i13 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(6);
                        } else {
                            fQLLw0g = f11;
                        }
                        f12 = fQLLw0g;
                        if (i16 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        j14 = jEszJ2B0a;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1003688374, i12, -1, "com.paytm.android.chat.ui.components.common.FullWidthSnackBar (SnackBar.kt:36)");
                    }
                    sFMiYaMK94T.rJCQt16(1823130714);
                    if (str3 != null) {
                        mY3jRIvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1903140268, true, new AAnYcst(jAXYSYCVY, function0, str3), sFMiYaMK94T, 54);
                    } else {
                        mY3jRIvfTYNl = null;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i26 = i12 << 3;
                    androidx.compose.ui.JQAVH jqavh5 = jqavh2;
                    sFMiYa2 = sFMiYaMK94T;
                    LzHtV.eLbhX59K(jqavh5, mY3jRIvfTYNl, z12, h2DWlELbhX59K, j14, jUYRSwDm, f12, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1885374115, true, new MY3jR(str, jqavh2), sFMiYaMK94T, 54), sFMiYa2, (i12 & 14) | 12582912 | (i26 & 896) | (i26 & 7168) | (57344 & i26) | (i26 & 458752) | (i12 & 3670016), 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j15 = jAXYSYCVY;
                    str4 = str3;
                    jqavh3 = jqavh5;
                    z13 = z12;
                    h2DWl3 = h2DWlELbhX59K;
                    j16 = j14;
                    j17 = jUYRSwDm;
                    f13 = f12;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i22 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i23 != 0) {
                            z12 = false;
                        } else {
                            z12 = z11;
                        }
                        if ((i11 & 4) != 0) {
                            h2DWlELbhX59K = androidx.compose.material.AL02fFI.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).eLbhX59K();
                            i12 &= -897;
                        } else {
                            h2DWlELbhX59K = h2DWl2;
                        }
                        if ((i11 & 8) != 0) {
                            jEszJ2B0a = Ctz0A.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                            i12 &= -7169;
                        } else {
                            jEszJ2B0a = j13;
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = androidx.compose.material.AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).uYRSwDm();
                            i12 &= -57345;
                        } else {
                            jUYRSwDm = j11;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Ctz0A.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                            i12 &= -458753;
                        } else {
                            jAXYSYCVY = j12;
                        }
                        if (i13 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(6);
                        } else {
                            fQLLw0g = f11;
                        }
                        f12 = fQLLw0g;
                        if (i16 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        j14 = jEszJ2B0a;
                    } else {
                        if (i22 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i23 != 0) {
                            z12 = false;
                        } else {
                            z12 = z11;
                        }
                        if ((i11 & 4) != 0) {
                            h2DWlELbhX59K = androidx.compose.material.AL02fFI.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).eLbhX59K();
                            i12 &= -897;
                        } else {
                            h2DWlELbhX59K = h2DWl2;
                        }
                        if ((i11 & 8) != 0) {
                            jEszJ2B0a = Ctz0A.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                            i12 &= -7169;
                        } else {
                            jEszJ2B0a = j13;
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = androidx.compose.material.AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).uYRSwDm();
                            i12 &= -57345;
                        } else {
                            jUYRSwDm = j11;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Ctz0A.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                            i12 &= -458753;
                        } else {
                            jAXYSYCVY = j12;
                        }
                        if (i13 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(6);
                        } else {
                            fQLLw0g = f11;
                        }
                        f12 = fQLLw0g;
                        if (i16 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        j14 = jEszJ2B0a;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1003688374, i12, -1, "com.paytm.android.chat.ui.components.common.FullWidthSnackBar (SnackBar.kt:36)");
                    }
                    sFMiYaMK94T.rJCQt16(1823130714);
                    if (str3 != null) {
                        mY3jRIvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1903140268, true, new AAnYcst(jAXYSYCVY, function0, str3), sFMiYaMK94T, 54);
                    } else {
                        mY3jRIvfTYNl = null;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i27 = i12 << 3;
                    androidx.compose.ui.JQAVH jqavh6 = jqavh2;
                    sFMiYa2 = sFMiYaMK94T;
                    LzHtV.eLbhX59K(jqavh6, mY3jRIvfTYNl, z12, h2DWlELbhX59K, j14, jUYRSwDm, f12, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1885374115, true, new MY3jR(str, jqavh2), sFMiYaMK94T, 54), sFMiYa2, (i12 & 14) | 12582912 | (i27 & 896) | (i27 & 7168) | (57344 & i27) | (i27 & 458752) | (i12 & 3670016), 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j15 = jAXYSYCVY;
                    str4 = str3;
                    jqavh3 = jqavh6;
                    z13 = z12;
                    h2DWl3 = h2DWlELbhX59K;
                    j16 = j14;
                    j17 = jUYRSwDm;
                    f13 = f12;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.FsJiNjAN
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return Kuh1mAB7.osx7Pl0E(jqavh3, z13, h2DWl3, j16, j17, j15, f13, str, str4, function0, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 1572864;
            f11 = f10;
            if ((i11 & 128) != 0) {
                i12 |= 12582912;
            } else if ((i10 & 12582912) == 0) {
                if (sFMiYaMK94T.mTWLV(str)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i12 |= i15;
            }
            i16 = i11 & 256;
            if (i16 != 0) {
                if ((i10 & 100663296) == 0) {
                    if (sFMiYaMK94T.mTWLV(str2)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i12 |= i17;
                }
                if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    i12 |= 805306368;
                } else if ((i10 & 805306368) == 0) {
                    if (sFMiYaMK94T.aNB31q(function0)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i12 |= i18;
                }
                if ((306783379 & i12) == 306783378) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i22 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i23 != 0) {
                            z12 = false;
                        } else {
                            z12 = z11;
                        }
                        if ((i11 & 4) != 0) {
                            h2DWlELbhX59K = androidx.compose.material.AL02fFI.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).eLbhX59K();
                            i12 &= -897;
                        } else {
                            h2DWlELbhX59K = h2DWl2;
                        }
                        if ((i11 & 8) != 0) {
                            jEszJ2B0a = Ctz0A.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                            i12 &= -7169;
                        } else {
                            jEszJ2B0a = j13;
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = androidx.compose.material.AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).uYRSwDm();
                            i12 &= -57345;
                        } else {
                            jUYRSwDm = j11;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Ctz0A.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                            i12 &= -458753;
                        } else {
                            jAXYSYCVY = j12;
                        }
                        if (i13 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(6);
                        } else {
                            fQLLw0g = f11;
                        }
                        f12 = fQLLw0g;
                        if (i16 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        j14 = jEszJ2B0a;
                    } else {
                        if (i22 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i23 != 0) {
                            z12 = false;
                        } else {
                            z12 = z11;
                        }
                        if ((i11 & 4) != 0) {
                            h2DWlELbhX59K = androidx.compose.material.AL02fFI.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).eLbhX59K();
                            i12 &= -897;
                        } else {
                            h2DWlELbhX59K = h2DWl2;
                        }
                        if ((i11 & 8) != 0) {
                            jEszJ2B0a = Ctz0A.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                            i12 &= -7169;
                        } else {
                            jEszJ2B0a = j13;
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = androidx.compose.material.AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).uYRSwDm();
                            i12 &= -57345;
                        } else {
                            jUYRSwDm = j11;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Ctz0A.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                            i12 &= -458753;
                        } else {
                            jAXYSYCVY = j12;
                        }
                        if (i13 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(6);
                        } else {
                            fQLLw0g = f11;
                        }
                        f12 = fQLLw0g;
                        if (i16 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        j14 = jEszJ2B0a;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1003688374, i12, -1, "com.paytm.android.chat.ui.components.common.FullWidthSnackBar (SnackBar.kt:36)");
                    }
                    sFMiYaMK94T.rJCQt16(1823130714);
                    if (str3 != null) {
                        mY3jRIvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1903140268, true, new AAnYcst(jAXYSYCVY, function0, str3), sFMiYaMK94T, 54);
                    } else {
                        mY3jRIvfTYNl = null;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i28 = i12 << 3;
                    androidx.compose.ui.JQAVH jqavh7 = jqavh2;
                    sFMiYa2 = sFMiYaMK94T;
                    LzHtV.eLbhX59K(jqavh7, mY3jRIvfTYNl, z12, h2DWlELbhX59K, j14, jUYRSwDm, f12, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1885374115, true, new MY3jR(str, jqavh2), sFMiYaMK94T, 54), sFMiYa2, (i12 & 14) | 12582912 | (i28 & 896) | (i28 & 7168) | (57344 & i28) | (i28 & 458752) | (i12 & 3670016), 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j15 = jAXYSYCVY;
                    str4 = str3;
                    jqavh3 = jqavh7;
                    z13 = z12;
                    h2DWl3 = h2DWlELbhX59K;
                    j16 = j14;
                    j17 = jUYRSwDm;
                    f13 = f12;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i22 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i23 != 0) {
                            z12 = false;
                        } else {
                            z12 = z11;
                        }
                        if ((i11 & 4) != 0) {
                            h2DWlELbhX59K = androidx.compose.material.AL02fFI.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).eLbhX59K();
                            i12 &= -897;
                        } else {
                            h2DWlELbhX59K = h2DWl2;
                        }
                        if ((i11 & 8) != 0) {
                            jEszJ2B0a = Ctz0A.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                            i12 &= -7169;
                        } else {
                            jEszJ2B0a = j13;
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = androidx.compose.material.AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).uYRSwDm();
                            i12 &= -57345;
                        } else {
                            jUYRSwDm = j11;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Ctz0A.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                            i12 &= -458753;
                        } else {
                            jAXYSYCVY = j12;
                        }
                        if (i13 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(6);
                        } else {
                            fQLLw0g = f11;
                        }
                        f12 = fQLLw0g;
                        if (i16 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        j14 = jEszJ2B0a;
                    } else {
                        if (i22 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i23 != 0) {
                            z12 = false;
                        } else {
                            z12 = z11;
                        }
                        if ((i11 & 4) != 0) {
                            h2DWlELbhX59K = androidx.compose.material.AL02fFI.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).eLbhX59K();
                            i12 &= -897;
                        } else {
                            h2DWlELbhX59K = h2DWl2;
                        }
                        if ((i11 & 8) != 0) {
                            jEszJ2B0a = Ctz0A.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                            i12 &= -7169;
                        } else {
                            jEszJ2B0a = j13;
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = androidx.compose.material.AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).uYRSwDm();
                            i12 &= -57345;
                        } else {
                            jUYRSwDm = j11;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Ctz0A.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                            i12 &= -458753;
                        } else {
                            jAXYSYCVY = j12;
                        }
                        if (i13 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(6);
                        } else {
                            fQLLw0g = f11;
                        }
                        f12 = fQLLw0g;
                        if (i16 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        j14 = jEszJ2B0a;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1003688374, i12, -1, "com.paytm.android.chat.ui.components.common.FullWidthSnackBar (SnackBar.kt:36)");
                    }
                    sFMiYaMK94T.rJCQt16(1823130714);
                    if (str3 != null) {
                        mY3jRIvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1903140268, true, new AAnYcst(jAXYSYCVY, function0, str3), sFMiYaMK94T, 54);
                    } else {
                        mY3jRIvfTYNl = null;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i29 = i12 << 3;
                    androidx.compose.ui.JQAVH jqavh8 = jqavh2;
                    sFMiYa2 = sFMiYaMK94T;
                    LzHtV.eLbhX59K(jqavh8, mY3jRIvfTYNl, z12, h2DWlELbhX59K, j14, jUYRSwDm, f12, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1885374115, true, new MY3jR(str, jqavh2), sFMiYaMK94T, 54), sFMiYa2, (i12 & 14) | 12582912 | (i29 & 896) | (i29 & 7168) | (57344 & i29) | (i29 & 458752) | (i12 & 3670016), 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j15 = jAXYSYCVY;
                    str4 = str3;
                    jqavh3 = jqavh8;
                    z13 = z12;
                    h2DWl3 = h2DWlELbhX59K;
                    j16 = j14;
                    j17 = jUYRSwDm;
                    f13 = f12;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.FsJiNjAN
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return Kuh1mAB7.osx7Pl0E(jqavh3, z13, h2DWl3, j16, j17, j15, f13, str, str4, function0, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 100663296;
            if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                i12 |= 805306368;
            } else if ((i10 & 805306368) == 0) {
                if (sFMiYaMK94T.aNB31q(function0)) {
                    i18 = 536870912;
                } else {
                    i18 = 268435456;
                }
                i12 |= i18;
            }
            if ((306783379 & i12) == 306783378) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i22 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i23 != 0) {
                        z12 = false;
                    } else {
                        z12 = z11;
                    }
                    if ((i11 & 4) != 0) {
                        h2DWlELbhX59K = androidx.compose.material.AL02fFI.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).eLbhX59K();
                        i12 &= -897;
                    } else {
                        h2DWlELbhX59K = h2DWl2;
                    }
                    if ((i11 & 8) != 0) {
                        jEszJ2B0a = Ctz0A.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                        i12 &= -7169;
                    } else {
                        jEszJ2B0a = j13;
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = androidx.compose.material.AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).uYRSwDm();
                        i12 &= -57345;
                    } else {
                        jUYRSwDm = j11;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Ctz0A.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                        i12 &= -458753;
                    } else {
                        jAXYSYCVY = j12;
                    }
                    if (i13 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(6);
                    } else {
                        fQLLw0g = f11;
                    }
                    f12 = fQLLw0g;
                    if (i16 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    j14 = jEszJ2B0a;
                } else {
                    if (i22 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i23 != 0) {
                        z12 = false;
                    } else {
                        z12 = z11;
                    }
                    if ((i11 & 4) != 0) {
                        h2DWlELbhX59K = androidx.compose.material.AL02fFI.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).eLbhX59K();
                        i12 &= -897;
                    } else {
                        h2DWlELbhX59K = h2DWl2;
                    }
                    if ((i11 & 8) != 0) {
                        jEszJ2B0a = Ctz0A.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                        i12 &= -7169;
                    } else {
                        jEszJ2B0a = j13;
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = androidx.compose.material.AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).uYRSwDm();
                        i12 &= -57345;
                    } else {
                        jUYRSwDm = j11;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Ctz0A.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                        i12 &= -458753;
                    } else {
                        jAXYSYCVY = j12;
                    }
                    if (i13 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(6);
                    } else {
                        fQLLw0g = f11;
                    }
                    f12 = fQLLw0g;
                    if (i16 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    j14 = jEszJ2B0a;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1003688374, i12, -1, "com.paytm.android.chat.ui.components.common.FullWidthSnackBar (SnackBar.kt:36)");
                }
                sFMiYaMK94T.rJCQt16(1823130714);
                if (str3 != null) {
                    mY3jRIvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1903140268, true, new AAnYcst(jAXYSYCVY, function0, str3), sFMiYaMK94T, 54);
                } else {
                    mY3jRIvfTYNl = null;
                }
                sFMiYaMK94T.uYRSwDm();
                int i210 = i12 << 3;
                androidx.compose.ui.JQAVH jqavh9 = jqavh2;
                sFMiYa2 = sFMiYaMK94T;
                LzHtV.eLbhX59K(jqavh9, mY3jRIvfTYNl, z12, h2DWlELbhX59K, j14, jUYRSwDm, f12, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1885374115, true, new MY3jR(str, jqavh2), sFMiYaMK94T, 54), sFMiYa2, (i12 & 14) | 12582912 | (i210 & 896) | (i210 & 7168) | (57344 & i210) | (i210 & 458752) | (i12 & 3670016), 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                j15 = jAXYSYCVY;
                str4 = str3;
                jqavh3 = jqavh9;
                z13 = z12;
                h2DWl3 = h2DWlELbhX59K;
                j16 = j14;
                j17 = jUYRSwDm;
                f13 = f12;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i22 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i23 != 0) {
                        z12 = false;
                    } else {
                        z12 = z11;
                    }
                    if ((i11 & 4) != 0) {
                        h2DWlELbhX59K = androidx.compose.material.AL02fFI.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).eLbhX59K();
                        i12 &= -897;
                    } else {
                        h2DWlELbhX59K = h2DWl2;
                    }
                    if ((i11 & 8) != 0) {
                        jEszJ2B0a = Ctz0A.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                        i12 &= -7169;
                    } else {
                        jEszJ2B0a = j13;
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = androidx.compose.material.AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).uYRSwDm();
                        i12 &= -57345;
                    } else {
                        jUYRSwDm = j11;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Ctz0A.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                        i12 &= -458753;
                    } else {
                        jAXYSYCVY = j12;
                    }
                    if (i13 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(6);
                    } else {
                        fQLLw0g = f11;
                    }
                    f12 = fQLLw0g;
                    if (i16 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    j14 = jEszJ2B0a;
                } else {
                    if (i22 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i23 != 0) {
                        z12 = false;
                    } else {
                        z12 = z11;
                    }
                    if ((i11 & 4) != 0) {
                        h2DWlELbhX59K = androidx.compose.material.AL02fFI.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).eLbhX59K();
                        i12 &= -897;
                    } else {
                        h2DWlELbhX59K = h2DWl2;
                    }
                    if ((i11 & 8) != 0) {
                        jEszJ2B0a = Ctz0A.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                        i12 &= -7169;
                    } else {
                        jEszJ2B0a = j13;
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = androidx.compose.material.AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).uYRSwDm();
                        i12 &= -57345;
                    } else {
                        jUYRSwDm = j11;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Ctz0A.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                        i12 &= -458753;
                    } else {
                        jAXYSYCVY = j12;
                    }
                    if (i13 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(6);
                    } else {
                        fQLLw0g = f11;
                    }
                    f12 = fQLLw0g;
                    if (i16 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    j14 = jEszJ2B0a;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1003688374, i12, -1, "com.paytm.android.chat.ui.components.common.FullWidthSnackBar (SnackBar.kt:36)");
                }
                sFMiYaMK94T.rJCQt16(1823130714);
                if (str3 != null) {
                    mY3jRIvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1903140268, true, new AAnYcst(jAXYSYCVY, function0, str3), sFMiYaMK94T, 54);
                } else {
                    mY3jRIvfTYNl = null;
                }
                sFMiYaMK94T.uYRSwDm();
                int i211 = i12 << 3;
                androidx.compose.ui.JQAVH jqavh10 = jqavh2;
                sFMiYa2 = sFMiYaMK94T;
                LzHtV.eLbhX59K(jqavh10, mY3jRIvfTYNl, z12, h2DWlELbhX59K, j14, jUYRSwDm, f12, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1885374115, true, new MY3jR(str, jqavh2), sFMiYaMK94T, 54), sFMiYa2, (i12 & 14) | 12582912 | (i211 & 896) | (i211 & 7168) | (57344 & i211) | (i211 & 458752) | (i12 & 3670016), 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                j15 = jAXYSYCVY;
                str4 = str3;
                jqavh3 = jqavh10;
                z13 = z12;
                h2DWl3 = h2DWlELbhX59K;
                j16 = j14;
                j17 = jUYRSwDm;
                f13 = f12;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.FsJiNjAN
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Kuh1mAB7.osx7Pl0E(jqavh3, z13, h2DWl3, j16, j17, j15, f13, str, str4, function0, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        z11 = z10;
        if ((i10 & 384) == 0) {
            if ((i11 & 4) == 0) {
                h2DWl2 = h2DWl;
                if (sFMiYaMK94T.mTWLV(h2DWl2)) {
                }
                i12 |= i24;
            } else {
                h2DWl2 = h2DWl;
            }
            i12 |= i24;
        } else {
            h2DWl2 = h2DWl;
        }
        if ((i10 & 3072) == 0) {
            if ((i11 & 8) == 0) {
                j13 = j10;
                if (sFMiYaMK94T.bsO5Vo(j13)) {
                    i21 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                }
                i12 |= i21;
            } else {
                j13 = j10;
            }
            i21 = RedirectTrail.MAX_SERIALIZED_LEN;
            i12 |= i21;
        } else {
            j13 = j10;
        }
        if ((i10 & 24576) != 0) {
            if ((i11 & 16) == 0) {
                i20 = 8192;
            } else {
                i20 = 8192;
            }
            i12 |= i20;
        }
        if ((196608 & i10) != 0) {
            if ((i11 & 32) == 0) {
                i19 = 65536;
            } else {
                i19 = 65536;
            }
            i12 |= i19;
        }
        i13 = i11 & 64;
        if (i13 != 0) {
            if ((1572864 & i10) == 0) {
                f11 = f10;
                if (sFMiYaMK94T.oyaOvpOs(f11)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i12 |= i14;
            }
            if ((i11 & 128) != 0) {
                i12 |= 12582912;
            } else if ((i10 & 12582912) == 0) {
                if (sFMiYaMK94T.mTWLV(str)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i12 |= i15;
            }
            i16 = i11 & 256;
            if (i16 != 0) {
                if ((i10 & 100663296) == 0) {
                    if (sFMiYaMK94T.mTWLV(str2)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i12 |= i17;
                }
                if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    i12 |= 805306368;
                } else if ((i10 & 805306368) == 0) {
                    if (sFMiYaMK94T.aNB31q(function0)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i12 |= i18;
                }
                if ((306783379 & i12) == 306783378) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i22 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i23 != 0) {
                            z12 = false;
                        } else {
                            z12 = z11;
                        }
                        if ((i11 & 4) != 0) {
                            h2DWlELbhX59K = androidx.compose.material.AL02fFI.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).eLbhX59K();
                            i12 &= -897;
                        } else {
                            h2DWlELbhX59K = h2DWl2;
                        }
                        if ((i11 & 8) != 0) {
                            jEszJ2B0a = Ctz0A.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                            i12 &= -7169;
                        } else {
                            jEszJ2B0a = j13;
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = androidx.compose.material.AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).uYRSwDm();
                            i12 &= -57345;
                        } else {
                            jUYRSwDm = j11;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Ctz0A.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                            i12 &= -458753;
                        } else {
                            jAXYSYCVY = j12;
                        }
                        if (i13 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(6);
                        } else {
                            fQLLw0g = f11;
                        }
                        f12 = fQLLw0g;
                        if (i16 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        j14 = jEszJ2B0a;
                    } else {
                        if (i22 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i23 != 0) {
                            z12 = false;
                        } else {
                            z12 = z11;
                        }
                        if ((i11 & 4) != 0) {
                            h2DWlELbhX59K = androidx.compose.material.AL02fFI.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).eLbhX59K();
                            i12 &= -897;
                        } else {
                            h2DWlELbhX59K = h2DWl2;
                        }
                        if ((i11 & 8) != 0) {
                            jEszJ2B0a = Ctz0A.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                            i12 &= -7169;
                        } else {
                            jEszJ2B0a = j13;
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = androidx.compose.material.AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).uYRSwDm();
                            i12 &= -57345;
                        } else {
                            jUYRSwDm = j11;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Ctz0A.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                            i12 &= -458753;
                        } else {
                            jAXYSYCVY = j12;
                        }
                        if (i13 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(6);
                        } else {
                            fQLLw0g = f11;
                        }
                        f12 = fQLLw0g;
                        if (i16 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        j14 = jEszJ2B0a;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1003688374, i12, -1, "com.paytm.android.chat.ui.components.common.FullWidthSnackBar (SnackBar.kt:36)");
                    }
                    sFMiYaMK94T.rJCQt16(1823130714);
                    if (str3 != null) {
                        mY3jRIvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1903140268, true, new AAnYcst(jAXYSYCVY, function0, str3), sFMiYaMK94T, 54);
                    } else {
                        mY3jRIvfTYNl = null;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i212 = i12 << 3;
                    androidx.compose.ui.JQAVH jqavh11 = jqavh2;
                    sFMiYa2 = sFMiYaMK94T;
                    LzHtV.eLbhX59K(jqavh11, mY3jRIvfTYNl, z12, h2DWlELbhX59K, j14, jUYRSwDm, f12, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1885374115, true, new MY3jR(str, jqavh2), sFMiYaMK94T, 54), sFMiYa2, (i12 & 14) | 12582912 | (i212 & 896) | (i212 & 7168) | (57344 & i212) | (i212 & 458752) | (i12 & 3670016), 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j15 = jAXYSYCVY;
                    str4 = str3;
                    jqavh3 = jqavh11;
                    z13 = z12;
                    h2DWl3 = h2DWlELbhX59K;
                    j16 = j14;
                    j17 = jUYRSwDm;
                    f13 = f12;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i22 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i23 != 0) {
                            z12 = false;
                        } else {
                            z12 = z11;
                        }
                        if ((i11 & 4) != 0) {
                            h2DWlELbhX59K = androidx.compose.material.AL02fFI.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).eLbhX59K();
                            i12 &= -897;
                        } else {
                            h2DWlELbhX59K = h2DWl2;
                        }
                        if ((i11 & 8) != 0) {
                            jEszJ2B0a = Ctz0A.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                            i12 &= -7169;
                        } else {
                            jEszJ2B0a = j13;
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = androidx.compose.material.AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).uYRSwDm();
                            i12 &= -57345;
                        } else {
                            jUYRSwDm = j11;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Ctz0A.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                            i12 &= -458753;
                        } else {
                            jAXYSYCVY = j12;
                        }
                        if (i13 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(6);
                        } else {
                            fQLLw0g = f11;
                        }
                        f12 = fQLLw0g;
                        if (i16 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        j14 = jEszJ2B0a;
                    } else {
                        if (i22 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i23 != 0) {
                            z12 = false;
                        } else {
                            z12 = z11;
                        }
                        if ((i11 & 4) != 0) {
                            h2DWlELbhX59K = androidx.compose.material.AL02fFI.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).eLbhX59K();
                            i12 &= -897;
                        } else {
                            h2DWlELbhX59K = h2DWl2;
                        }
                        if ((i11 & 8) != 0) {
                            jEszJ2B0a = Ctz0A.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                            i12 &= -7169;
                        } else {
                            jEszJ2B0a = j13;
                        }
                        if ((i11 & 16) != 0) {
                            jUYRSwDm = androidx.compose.material.AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).uYRSwDm();
                            i12 &= -57345;
                        } else {
                            jUYRSwDm = j11;
                        }
                        if ((i11 & 32) != 0) {
                            jAXYSYCVY = Ctz0A.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                            i12 &= -458753;
                        } else {
                            jAXYSYCVY = j12;
                        }
                        if (i13 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(6);
                        } else {
                            fQLLw0g = f11;
                        }
                        f12 = fQLLw0g;
                        if (i16 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        j14 = jEszJ2B0a;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1003688374, i12, -1, "com.paytm.android.chat.ui.components.common.FullWidthSnackBar (SnackBar.kt:36)");
                    }
                    sFMiYaMK94T.rJCQt16(1823130714);
                    if (str3 != null) {
                        mY3jRIvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1903140268, true, new AAnYcst(jAXYSYCVY, function0, str3), sFMiYaMK94T, 54);
                    } else {
                        mY3jRIvfTYNl = null;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i213 = i12 << 3;
                    androidx.compose.ui.JQAVH jqavh12 = jqavh2;
                    sFMiYa2 = sFMiYaMK94T;
                    LzHtV.eLbhX59K(jqavh12, mY3jRIvfTYNl, z12, h2DWlELbhX59K, j14, jUYRSwDm, f12, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1885374115, true, new MY3jR(str, jqavh2), sFMiYaMK94T, 54), sFMiYa2, (i12 & 14) | 12582912 | (i213 & 896) | (i213 & 7168) | (57344 & i213) | (i213 & 458752) | (i12 & 3670016), 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j15 = jAXYSYCVY;
                    str4 = str3;
                    jqavh3 = jqavh12;
                    z13 = z12;
                    h2DWl3 = h2DWlELbhX59K;
                    j16 = j14;
                    j17 = jUYRSwDm;
                    f13 = f12;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.FsJiNjAN
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return Kuh1mAB7.osx7Pl0E(jqavh3, z13, h2DWl3, j16, j17, j15, f13, str, str4, function0, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 100663296;
            if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                i12 |= 805306368;
            } else if ((i10 & 805306368) == 0) {
                if (sFMiYaMK94T.aNB31q(function0)) {
                    i18 = 536870912;
                } else {
                    i18 = 268435456;
                }
                i12 |= i18;
            }
            if ((306783379 & i12) == 306783378) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i22 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i23 != 0) {
                        z12 = false;
                    } else {
                        z12 = z11;
                    }
                    if ((i11 & 4) != 0) {
                        h2DWlELbhX59K = androidx.compose.material.AL02fFI.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).eLbhX59K();
                        i12 &= -897;
                    } else {
                        h2DWlELbhX59K = h2DWl2;
                    }
                    if ((i11 & 8) != 0) {
                        jEszJ2B0a = Ctz0A.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                        i12 &= -7169;
                    } else {
                        jEszJ2B0a = j13;
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = androidx.compose.material.AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).uYRSwDm();
                        i12 &= -57345;
                    } else {
                        jUYRSwDm = j11;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Ctz0A.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                        i12 &= -458753;
                    } else {
                        jAXYSYCVY = j12;
                    }
                    if (i13 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(6);
                    } else {
                        fQLLw0g = f11;
                    }
                    f12 = fQLLw0g;
                    if (i16 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    j14 = jEszJ2B0a;
                } else {
                    if (i22 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i23 != 0) {
                        z12 = false;
                    } else {
                        z12 = z11;
                    }
                    if ((i11 & 4) != 0) {
                        h2DWlELbhX59K = androidx.compose.material.AL02fFI.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).eLbhX59K();
                        i12 &= -897;
                    } else {
                        h2DWlELbhX59K = h2DWl2;
                    }
                    if ((i11 & 8) != 0) {
                        jEszJ2B0a = Ctz0A.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                        i12 &= -7169;
                    } else {
                        jEszJ2B0a = j13;
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = androidx.compose.material.AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).uYRSwDm();
                        i12 &= -57345;
                    } else {
                        jUYRSwDm = j11;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Ctz0A.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                        i12 &= -458753;
                    } else {
                        jAXYSYCVY = j12;
                    }
                    if (i13 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(6);
                    } else {
                        fQLLw0g = f11;
                    }
                    f12 = fQLLw0g;
                    if (i16 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    j14 = jEszJ2B0a;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1003688374, i12, -1, "com.paytm.android.chat.ui.components.common.FullWidthSnackBar (SnackBar.kt:36)");
                }
                sFMiYaMK94T.rJCQt16(1823130714);
                if (str3 != null) {
                    mY3jRIvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1903140268, true, new AAnYcst(jAXYSYCVY, function0, str3), sFMiYaMK94T, 54);
                } else {
                    mY3jRIvfTYNl = null;
                }
                sFMiYaMK94T.uYRSwDm();
                int i214 = i12 << 3;
                androidx.compose.ui.JQAVH jqavh13 = jqavh2;
                sFMiYa2 = sFMiYaMK94T;
                LzHtV.eLbhX59K(jqavh13, mY3jRIvfTYNl, z12, h2DWlELbhX59K, j14, jUYRSwDm, f12, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1885374115, true, new MY3jR(str, jqavh2), sFMiYaMK94T, 54), sFMiYa2, (i12 & 14) | 12582912 | (i214 & 896) | (i214 & 7168) | (57344 & i214) | (i214 & 458752) | (i12 & 3670016), 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                j15 = jAXYSYCVY;
                str4 = str3;
                jqavh3 = jqavh13;
                z13 = z12;
                h2DWl3 = h2DWlELbhX59K;
                j16 = j14;
                j17 = jUYRSwDm;
                f13 = f12;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i22 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i23 != 0) {
                        z12 = false;
                    } else {
                        z12 = z11;
                    }
                    if ((i11 & 4) != 0) {
                        h2DWlELbhX59K = androidx.compose.material.AL02fFI.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).eLbhX59K();
                        i12 &= -897;
                    } else {
                        h2DWlELbhX59K = h2DWl2;
                    }
                    if ((i11 & 8) != 0) {
                        jEszJ2B0a = Ctz0A.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                        i12 &= -7169;
                    } else {
                        jEszJ2B0a = j13;
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = androidx.compose.material.AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).uYRSwDm();
                        i12 &= -57345;
                    } else {
                        jUYRSwDm = j11;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Ctz0A.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                        i12 &= -458753;
                    } else {
                        jAXYSYCVY = j12;
                    }
                    if (i13 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(6);
                    } else {
                        fQLLw0g = f11;
                    }
                    f12 = fQLLw0g;
                    if (i16 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    j14 = jEszJ2B0a;
                } else {
                    if (i22 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i23 != 0) {
                        z12 = false;
                    } else {
                        z12 = z11;
                    }
                    if ((i11 & 4) != 0) {
                        h2DWlELbhX59K = androidx.compose.material.AL02fFI.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).eLbhX59K();
                        i12 &= -897;
                    } else {
                        h2DWlELbhX59K = h2DWl2;
                    }
                    if ((i11 & 8) != 0) {
                        jEszJ2B0a = Ctz0A.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                        i12 &= -7169;
                    } else {
                        jEszJ2B0a = j13;
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = androidx.compose.material.AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).uYRSwDm();
                        i12 &= -57345;
                    } else {
                        jUYRSwDm = j11;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Ctz0A.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                        i12 &= -458753;
                    } else {
                        jAXYSYCVY = j12;
                    }
                    if (i13 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(6);
                    } else {
                        fQLLw0g = f11;
                    }
                    f12 = fQLLw0g;
                    if (i16 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    j14 = jEszJ2B0a;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1003688374, i12, -1, "com.paytm.android.chat.ui.components.common.FullWidthSnackBar (SnackBar.kt:36)");
                }
                sFMiYaMK94T.rJCQt16(1823130714);
                if (str3 != null) {
                    mY3jRIvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1903140268, true, new AAnYcst(jAXYSYCVY, function0, str3), sFMiYaMK94T, 54);
                } else {
                    mY3jRIvfTYNl = null;
                }
                sFMiYaMK94T.uYRSwDm();
                int i215 = i12 << 3;
                androidx.compose.ui.JQAVH jqavh14 = jqavh2;
                sFMiYa2 = sFMiYaMK94T;
                LzHtV.eLbhX59K(jqavh14, mY3jRIvfTYNl, z12, h2DWlELbhX59K, j14, jUYRSwDm, f12, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1885374115, true, new MY3jR(str, jqavh2), sFMiYaMK94T, 54), sFMiYa2, (i12 & 14) | 12582912 | (i215 & 896) | (i215 & 7168) | (57344 & i215) | (i215 & 458752) | (i12 & 3670016), 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                j15 = jAXYSYCVY;
                str4 = str3;
                jqavh3 = jqavh14;
                z13 = z12;
                h2DWl3 = h2DWlELbhX59K;
                j16 = j14;
                j17 = jUYRSwDm;
                f13 = f12;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.FsJiNjAN
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Kuh1mAB7.osx7Pl0E(jqavh3, z13, h2DWl3, j16, j17, j15, f13, str, str4, function0, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 1572864;
        f11 = f10;
        if ((i11 & 128) != 0) {
            i12 |= 12582912;
        } else if ((i10 & 12582912) == 0) {
            if (sFMiYaMK94T.mTWLV(str)) {
                i15 = 8388608;
            } else {
                i15 = 4194304;
            }
            i12 |= i15;
        }
        i16 = i11 & 256;
        if (i16 != 0) {
            if ((i10 & 100663296) == 0) {
                if (sFMiYaMK94T.mTWLV(str2)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i12 |= i17;
            }
            if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                i12 |= 805306368;
            } else if ((i10 & 805306368) == 0) {
                if (sFMiYaMK94T.aNB31q(function0)) {
                    i18 = 536870912;
                } else {
                    i18 = 268435456;
                }
                i12 |= i18;
            }
            if ((306783379 & i12) == 306783378) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i22 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i23 != 0) {
                        z12 = false;
                    } else {
                        z12 = z11;
                    }
                    if ((i11 & 4) != 0) {
                        h2DWlELbhX59K = androidx.compose.material.AL02fFI.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).eLbhX59K();
                        i12 &= -897;
                    } else {
                        h2DWlELbhX59K = h2DWl2;
                    }
                    if ((i11 & 8) != 0) {
                        jEszJ2B0a = Ctz0A.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                        i12 &= -7169;
                    } else {
                        jEszJ2B0a = j13;
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = androidx.compose.material.AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).uYRSwDm();
                        i12 &= -57345;
                    } else {
                        jUYRSwDm = j11;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Ctz0A.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                        i12 &= -458753;
                    } else {
                        jAXYSYCVY = j12;
                    }
                    if (i13 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(6);
                    } else {
                        fQLLw0g = f11;
                    }
                    f12 = fQLLw0g;
                    if (i16 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    j14 = jEszJ2B0a;
                } else {
                    if (i22 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i23 != 0) {
                        z12 = false;
                    } else {
                        z12 = z11;
                    }
                    if ((i11 & 4) != 0) {
                        h2DWlELbhX59K = androidx.compose.material.AL02fFI.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).eLbhX59K();
                        i12 &= -897;
                    } else {
                        h2DWlELbhX59K = h2DWl2;
                    }
                    if ((i11 & 8) != 0) {
                        jEszJ2B0a = Ctz0A.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                        i12 &= -7169;
                    } else {
                        jEszJ2B0a = j13;
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = androidx.compose.material.AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).uYRSwDm();
                        i12 &= -57345;
                    } else {
                        jUYRSwDm = j11;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Ctz0A.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                        i12 &= -458753;
                    } else {
                        jAXYSYCVY = j12;
                    }
                    if (i13 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(6);
                    } else {
                        fQLLw0g = f11;
                    }
                    f12 = fQLLw0g;
                    if (i16 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    j14 = jEszJ2B0a;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1003688374, i12, -1, "com.paytm.android.chat.ui.components.common.FullWidthSnackBar (SnackBar.kt:36)");
                }
                sFMiYaMK94T.rJCQt16(1823130714);
                if (str3 != null) {
                    mY3jRIvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1903140268, true, new AAnYcst(jAXYSYCVY, function0, str3), sFMiYaMK94T, 54);
                } else {
                    mY3jRIvfTYNl = null;
                }
                sFMiYaMK94T.uYRSwDm();
                int i216 = i12 << 3;
                androidx.compose.ui.JQAVH jqavh15 = jqavh2;
                sFMiYa2 = sFMiYaMK94T;
                LzHtV.eLbhX59K(jqavh15, mY3jRIvfTYNl, z12, h2DWlELbhX59K, j14, jUYRSwDm, f12, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1885374115, true, new MY3jR(str, jqavh2), sFMiYaMK94T, 54), sFMiYa2, (i12 & 14) | 12582912 | (i216 & 896) | (i216 & 7168) | (57344 & i216) | (i216 & 458752) | (i12 & 3670016), 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                j15 = jAXYSYCVY;
                str4 = str3;
                jqavh3 = jqavh15;
                z13 = z12;
                h2DWl3 = h2DWlELbhX59K;
                j16 = j14;
                j17 = jUYRSwDm;
                f13 = f12;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i22 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i23 != 0) {
                        z12 = false;
                    } else {
                        z12 = z11;
                    }
                    if ((i11 & 4) != 0) {
                        h2DWlELbhX59K = androidx.compose.material.AL02fFI.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).eLbhX59K();
                        i12 &= -897;
                    } else {
                        h2DWlELbhX59K = h2DWl2;
                    }
                    if ((i11 & 8) != 0) {
                        jEszJ2B0a = Ctz0A.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                        i12 &= -7169;
                    } else {
                        jEszJ2B0a = j13;
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = androidx.compose.material.AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).uYRSwDm();
                        i12 &= -57345;
                    } else {
                        jUYRSwDm = j11;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Ctz0A.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                        i12 &= -458753;
                    } else {
                        jAXYSYCVY = j12;
                    }
                    if (i13 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(6);
                    } else {
                        fQLLw0g = f11;
                    }
                    f12 = fQLLw0g;
                    if (i16 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    j14 = jEszJ2B0a;
                } else {
                    if (i22 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i23 != 0) {
                        z12 = false;
                    } else {
                        z12 = z11;
                    }
                    if ((i11 & 4) != 0) {
                        h2DWlELbhX59K = androidx.compose.material.AL02fFI.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).eLbhX59K();
                        i12 &= -897;
                    } else {
                        h2DWlELbhX59K = h2DWl2;
                    }
                    if ((i11 & 8) != 0) {
                        jEszJ2B0a = Ctz0A.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                        i12 &= -7169;
                    } else {
                        jEszJ2B0a = j13;
                    }
                    if ((i11 & 16) != 0) {
                        jUYRSwDm = androidx.compose.material.AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).uYRSwDm();
                        i12 &= -57345;
                    } else {
                        jUYRSwDm = j11;
                    }
                    if ((i11 & 32) != 0) {
                        jAXYSYCVY = Ctz0A.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                        i12 &= -458753;
                    } else {
                        jAXYSYCVY = j12;
                    }
                    if (i13 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(6);
                    } else {
                        fQLLw0g = f11;
                    }
                    f12 = fQLLw0g;
                    if (i16 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    j14 = jEszJ2B0a;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1003688374, i12, -1, "com.paytm.android.chat.ui.components.common.FullWidthSnackBar (SnackBar.kt:36)");
                }
                sFMiYaMK94T.rJCQt16(1823130714);
                if (str3 != null) {
                    mY3jRIvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1903140268, true, new AAnYcst(jAXYSYCVY, function0, str3), sFMiYaMK94T, 54);
                } else {
                    mY3jRIvfTYNl = null;
                }
                sFMiYaMK94T.uYRSwDm();
                int i217 = i12 << 3;
                androidx.compose.ui.JQAVH jqavh16 = jqavh2;
                sFMiYa2 = sFMiYaMK94T;
                LzHtV.eLbhX59K(jqavh16, mY3jRIvfTYNl, z12, h2DWlELbhX59K, j14, jUYRSwDm, f12, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1885374115, true, new MY3jR(str, jqavh2), sFMiYaMK94T, 54), sFMiYa2, (i12 & 14) | 12582912 | (i217 & 896) | (i217 & 7168) | (57344 & i217) | (i217 & 458752) | (i12 & 3670016), 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                j15 = jAXYSYCVY;
                str4 = str3;
                jqavh3 = jqavh16;
                z13 = z12;
                h2DWl3 = h2DWlELbhX59K;
                j16 = j14;
                j17 = jUYRSwDm;
                f13 = f12;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.FsJiNjAN
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Kuh1mAB7.osx7Pl0E(jqavh3, z13, h2DWl3, j16, j17, j15, f13, str, str4, function0, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 100663296;
        if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            i12 |= 805306368;
        } else if ((i10 & 805306368) == 0) {
            if (sFMiYaMK94T.aNB31q(function0)) {
                i18 = 536870912;
            } else {
                i18 = 268435456;
            }
            i12 |= i18;
        }
        if ((306783379 & i12) == 306783378) {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i22 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (i23 != 0) {
                    z12 = false;
                } else {
                    z12 = z11;
                }
                if ((i11 & 4) != 0) {
                    h2DWlELbhX59K = androidx.compose.material.AL02fFI.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).eLbhX59K();
                    i12 &= -897;
                } else {
                    h2DWlELbhX59K = h2DWl2;
                }
                if ((i11 & 8) != 0) {
                    jEszJ2B0a = Ctz0A.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                    i12 &= -7169;
                } else {
                    jEszJ2B0a = j13;
                }
                if ((i11 & 16) != 0) {
                    jUYRSwDm = androidx.compose.material.AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).uYRSwDm();
                    i12 &= -57345;
                } else {
                    jUYRSwDm = j11;
                }
                if ((i11 & 32) != 0) {
                    jAXYSYCVY = Ctz0A.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                    i12 &= -458753;
                } else {
                    jAXYSYCVY = j12;
                }
                if (i13 != 0) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(6);
                } else {
                    fQLLw0g = f11;
                }
                f12 = fQLLw0g;
                if (i16 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                j14 = jEszJ2B0a;
            } else {
                if (i22 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (i23 != 0) {
                    z12 = false;
                } else {
                    z12 = z11;
                }
                if ((i11 & 4) != 0) {
                    h2DWlELbhX59K = androidx.compose.material.AL02fFI.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).eLbhX59K();
                    i12 &= -897;
                } else {
                    h2DWlELbhX59K = h2DWl2;
                }
                if ((i11 & 8) != 0) {
                    jEszJ2B0a = Ctz0A.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                    i12 &= -7169;
                } else {
                    jEszJ2B0a = j13;
                }
                if ((i11 & 16) != 0) {
                    jUYRSwDm = androidx.compose.material.AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).uYRSwDm();
                    i12 &= -57345;
                } else {
                    jUYRSwDm = j11;
                }
                if ((i11 & 32) != 0) {
                    jAXYSYCVY = Ctz0A.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                    i12 &= -458753;
                } else {
                    jAXYSYCVY = j12;
                }
                if (i13 != 0) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(6);
                } else {
                    fQLLw0g = f11;
                }
                f12 = fQLLw0g;
                if (i16 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                j14 = jEszJ2B0a;
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1003688374, i12, -1, "com.paytm.android.chat.ui.components.common.FullWidthSnackBar (SnackBar.kt:36)");
            }
            sFMiYaMK94T.rJCQt16(1823130714);
            if (str3 != null) {
                mY3jRIvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1903140268, true, new AAnYcst(jAXYSYCVY, function0, str3), sFMiYaMK94T, 54);
            } else {
                mY3jRIvfTYNl = null;
            }
            sFMiYaMK94T.uYRSwDm();
            int i218 = i12 << 3;
            androidx.compose.ui.JQAVH jqavh17 = jqavh2;
            sFMiYa2 = sFMiYaMK94T;
            LzHtV.eLbhX59K(jqavh17, mY3jRIvfTYNl, z12, h2DWlELbhX59K, j14, jUYRSwDm, f12, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1885374115, true, new MY3jR(str, jqavh2), sFMiYaMK94T, 54), sFMiYa2, (i12 & 14) | 12582912 | (i218 & 896) | (i218 & 7168) | (57344 & i218) | (i218 & 458752) | (i12 & 3670016), 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            j15 = jAXYSYCVY;
            str4 = str3;
            jqavh3 = jqavh17;
            z13 = z12;
            h2DWl3 = h2DWlELbhX59K;
            j16 = j14;
            j17 = jUYRSwDm;
            f13 = f12;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i22 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (i23 != 0) {
                    z12 = false;
                } else {
                    z12 = z11;
                }
                if ((i11 & 4) != 0) {
                    h2DWlELbhX59K = androidx.compose.material.AL02fFI.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).eLbhX59K();
                    i12 &= -897;
                } else {
                    h2DWlELbhX59K = h2DWl2;
                }
                if ((i11 & 8) != 0) {
                    jEszJ2B0a = Ctz0A.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                    i12 &= -7169;
                } else {
                    jEszJ2B0a = j13;
                }
                if ((i11 & 16) != 0) {
                    jUYRSwDm = androidx.compose.material.AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).uYRSwDm();
                    i12 &= -57345;
                } else {
                    jUYRSwDm = j11;
                }
                if ((i11 & 32) != 0) {
                    jAXYSYCVY = Ctz0A.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                    i12 &= -458753;
                } else {
                    jAXYSYCVY = j12;
                }
                if (i13 != 0) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(6);
                } else {
                    fQLLw0g = f11;
                }
                f12 = fQLLw0g;
                if (i16 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                j14 = jEszJ2B0a;
            } else {
                if (i22 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (i23 != 0) {
                    z12 = false;
                } else {
                    z12 = z11;
                }
                if ((i11 & 4) != 0) {
                    h2DWlELbhX59K = androidx.compose.material.AL02fFI.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).eLbhX59K();
                    i12 &= -897;
                } else {
                    h2DWlELbhX59K = h2DWl2;
                }
                if ((i11 & 8) != 0) {
                    jEszJ2B0a = Ctz0A.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                    i12 &= -7169;
                } else {
                    jEszJ2B0a = j13;
                }
                if ((i11 & 16) != 0) {
                    jUYRSwDm = androidx.compose.material.AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).uYRSwDm();
                    i12 &= -57345;
                } else {
                    jUYRSwDm = j11;
                }
                if ((i11 & 32) != 0) {
                    jAXYSYCVY = Ctz0A.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                    i12 &= -458753;
                } else {
                    jAXYSYCVY = j12;
                }
                if (i13 != 0) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(6);
                } else {
                    fQLLw0g = f11;
                }
                f12 = fQLLw0g;
                if (i16 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                j14 = jEszJ2B0a;
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1003688374, i12, -1, "com.paytm.android.chat.ui.components.common.FullWidthSnackBar (SnackBar.kt:36)");
            }
            sFMiYaMK94T.rJCQt16(1823130714);
            if (str3 != null) {
                mY3jRIvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1903140268, true, new AAnYcst(jAXYSYCVY, function0, str3), sFMiYaMK94T, 54);
            } else {
                mY3jRIvfTYNl = null;
            }
            sFMiYaMK94T.uYRSwDm();
            int i219 = i12 << 3;
            androidx.compose.ui.JQAVH jqavh18 = jqavh2;
            sFMiYa2 = sFMiYaMK94T;
            LzHtV.eLbhX59K(jqavh18, mY3jRIvfTYNl, z12, h2DWlELbhX59K, j14, jUYRSwDm, f12, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1885374115, true, new MY3jR(str, jqavh2), sFMiYaMK94T, 54), sFMiYa2, (i12 & 14) | 12582912 | (i219 & 896) | (i219 & 7168) | (57344 & i219) | (i219 & 458752) | (i12 & 3670016), 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            j15 = jAXYSYCVY;
            str4 = str3;
            jqavh3 = jqavh18;
            z13 = z12;
            h2DWl3 = h2DWlELbhX59K;
            j16 = j14;
            j17 = jUYRSwDm;
            f13 = f12;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.FsJiNjAN
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Kuh1mAB7.osx7Pl0E(jqavh3, z13, h2DWl3, j16, j17, j15, f13, str, str4, function0, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit ivfTYNl(androidx.compose.ui.JQAVH jqavh, com.paytm.android.chat.utils.UjGBKKw ujGBKKw, String str, String str2, Function0 function0, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        zDWsfFRp(jqavh, ujGBKKw, str, str2, function0, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit osx7Pl0E(androidx.compose.ui.JQAVH jqavh, boolean z10, H2DWl h2DWl, long j10, long j11, long j12, float f10, String str, String str2, Function0 function0, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        eLbhX59K(jqavh, z10, h2DWl, j10, j11, j12, f10, str, str2, function0, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0090  */
    /* JADX WARN: Code duplicated, block: B:47:0x0093  */
    /* JADX WARN: Code duplicated, block: B:49:0x0097  */
    /* JADX WARN: Code duplicated, block: B:51:0x009d  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:74:0x0113  */
    /* JADX WARN: Code duplicated, block: B:77:0x014a  */
    /* JADX WARN: Code duplicated, block: B:81:0x0154  */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    public static final void zDWsfFRp(final androidx.compose.ui.JQAVH modifier, final com.paytm.android.chat.utils.UjGBKKw variant, final String message, String str, final Function0 onAction, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        String str2;
        int i13;
        String str3;
        int i14;
        long jEszJ2B0a;
        final String str4;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(variant, "variant");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(34270529);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(modifier) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.n84TFkA9(variant.ordinal()) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(message) ? 256 : 128;
        }
        int i15 = i11 & 8;
        if (i15 == 0) {
            if ((i10 & 3072) == 0) {
                str2 = str;
                i12 |= sFMiYaMK94T.mTWLV(str2) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
            }
            if ((i11 & 16) != 0) {
                i12 |= 24576;
            } else if ((i10 & 24576) == 0) {
                if (sFMiYaMK94T.aNB31q(onAction)) {
                    i13 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i13 = 8192;
                }
                i12 |= i13;
            }
            if ((i12 & 9363) == 9362 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i15 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(34270529, i12, -1, "com.paytm.android.chat.ui.components.common.FullWidthSnackBarContent (SnackBar.kt:73)");
                }
                i14 = RFQ3AA8.eszJ2B0a[variant.ordinal()];
                if (i14 == 1) {
                    sFMiYaMK94T.rJCQt16(-1425749945);
                    jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.backgroundNegativeStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else if (i14 == 2) {
                    sFMiYaMK94T.rJCQt16(-1425745401);
                    jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.backgroundPositiveStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else if (i14 != 3) {
                    sFMiYaMK94T.rJCQt16(-1425736528);
                    jEszJ2B0a = Ctz0A.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(-1425740859);
                    jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.backgroundNoticeStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                }
                int i16 = i12 & 14;
                int i17 = i12 << 15;
                eLbhX59K(modifier, false, null, jEszJ2B0a, 0L, 0L, 0.0f, message, str3, onAction, sFMiYaMK94T, i16 | (29360128 & i17) | (234881024 & i17) | (i17 & 1879048192), 118);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str4 = str3;
            } else {
                sFMiYaMK94T.qLLw0g();
                str4 = str2;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.BgOcqi
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Kuh1mAB7.ivfTYNl(modifier, variant, message, str4, onAction, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 3072;
        str2 = str;
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            if (sFMiYaMK94T.aNB31q(onAction)) {
                i13 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
            } else {
                i13 = 8192;
            }
            i12 |= i13;
        }
        if ((i12 & 9363) == 9362) {
            if (i15 != 0) {
                str3 = null;
            } else {
                str3 = str2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(34270529, i12, -1, "com.paytm.android.chat.ui.components.common.FullWidthSnackBarContent (SnackBar.kt:73)");
            }
            i14 = RFQ3AA8.eszJ2B0a[variant.ordinal()];
            if (i14 == 1) {
                sFMiYaMK94T.rJCQt16(-1425749945);
                jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.backgroundNegativeStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            } else if (i14 == 2) {
                sFMiYaMK94T.rJCQt16(-1425745401);
                jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.backgroundPositiveStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            } else if (i14 != 3) {
                sFMiYaMK94T.rJCQt16(-1425736528);
                jEszJ2B0a = Ctz0A.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(-1425740859);
                jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.backgroundNoticeStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            }
            int i18 = i12 & 14;
            int i19 = i12 << 15;
            eLbhX59K(modifier, false, null, jEszJ2B0a, 0L, 0L, 0.0f, message, str3, onAction, sFMiYaMK94T, i18 | (29360128 & i19) | (234881024 & i19) | (i19 & 1879048192), 118);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            str4 = str3;
        } else {
            if (i15 != 0) {
                str3 = null;
            } else {
                str3 = str2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(34270529, i12, -1, "com.paytm.android.chat.ui.components.common.FullWidthSnackBarContent (SnackBar.kt:73)");
            }
            i14 = RFQ3AA8.eszJ2B0a[variant.ordinal()];
            if (i14 == 1) {
                sFMiYaMK94T.rJCQt16(-1425749945);
                jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.backgroundNegativeStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            } else if (i14 == 2) {
                sFMiYaMK94T.rJCQt16(-1425745401);
                jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.backgroundPositiveStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            } else if (i14 != 3) {
                sFMiYaMK94T.rJCQt16(-1425736528);
                jEszJ2B0a = Ctz0A.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, Ctz0A.aXYSYCVY);
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(-1425740859);
                jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.backgroundNoticeStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            }
            int i110 = i12 & 14;
            int i111 = i12 << 15;
            eLbhX59K(modifier, false, null, jEszJ2B0a, 0L, 0L, 0.0f, message, str3, onAction, sFMiYaMK94T, i110 | (29360128 & i111) | (234881024 & i111) | (i111 & 1879048192), 118);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            str4 = str3;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.BgOcqi
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Kuh1mAB7.ivfTYNl(modifier, variant, message, str4, onAction, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
