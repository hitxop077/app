package net.one97.paytm.passbook.common.compose;

import androidx.compose.ui.graphics.H2DWl;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class Qq2TyU2J {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function3 {
        public final /* synthetic */ Function3 njNibPNp;

        public AAnYcst(Function3 function3) {
            this.njNibPNp = function3;
        }

        public final void eszJ2B0a(androidx.compose.foundation.layout.NUIvmoc ModalBottomSheet, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
            if ((i10 & 6) == 0) {
                i10 |= sFMiYa.mTWLV(ModalBottomSheet) ? 4 : 2;
            }
            if ((i10 & 19) == 18 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2086916824, i10, -1, "net.one97.paytm.passbook.common.compose.PBModalBottomSheet.<anonymous> (PBModalBottomSheet.kt:52)");
            }
            this.njNibPNp.invoke(ModalBottomSheet, sFMiYa, Integer.valueOf(i10 & 14));
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.foundation.layout.NUIvmoc) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function2 {
        public static final MY3jR njNibPNp = new MY3jR();

        public final androidx.compose.foundation.layout.ANa7XE eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            sFMiYa.rJCQt16(1614842400);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1614842400, i10, -1, "net.one97.paytm.passbook.common.compose.PBModalBottomSheet.<anonymous> (PBModalBottomSheet.kt:33)");
            }
            androidx.compose.foundation.layout.ANa7XE aNa7XEDUI84 = androidx.compose.material3.LNd998w.eszJ2B0a.dUI84(sFMiYa, 6);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return aNa7XEDUI84;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0120  */
    /* JADX WARN: Code duplicated, block: B:102:0x0125  */
    /* JADX WARN: Code duplicated, block: B:104:0x012b  */
    /* JADX WARN: Code duplicated, block: B:106:0x0131  */
    /* JADX WARN: Code duplicated, block: B:107:0x0134  */
    /* JADX WARN: Code duplicated, block: B:111:0x013c  */
    /* JADX WARN: Code duplicated, block: B:112:0x013f  */
    /* JADX WARN: Code duplicated, block: B:114:0x0143  */
    /* JADX WARN: Code duplicated, block: B:116:0x0149  */
    /* JADX WARN: Code duplicated, block: B:117:0x014b  */
    /* JADX WARN: Code duplicated, block: B:119:0x014f  */
    /* JADX WARN: Code duplicated, block: B:128:0x017a  */
    /* JADX WARN: Code duplicated, block: B:130:0x0182  */
    /* JADX WARN: Code duplicated, block: B:149:0x01b9 A[PHI: r2 r3 r7 r8 r10 r11 r12 r13 r14
  0x01b9: PHI (r2v11 androidx.compose.ui.JQAVH) = (r2v5 androidx.compose.ui.JQAVH), (r2v18 androidx.compose.ui.JQAVH) binds: [B:178:0x023b, B:148:0x01b0] A[DONT_GENERATE, DONT_INLINE]
  0x01b9: PHI (r3v11 float) = (r3v1 float), (r3v12 float) binds: [B:178:0x023b, B:148:0x01b0] A[DONT_GENERATE, DONT_INLINE]
  0x01b9: PHI (r7v7 int) = (r7v3 int), (r7v8 int) binds: [B:178:0x023b, B:148:0x01b0] A[DONT_GENERATE, DONT_INLINE]
  0x01b9: PHI (r8v7 long) = (r8v2 long), (r8v1 long) binds: [B:178:0x023b, B:148:0x01b0] A[DONT_GENERATE, DONT_INLINE]
  0x01b9: PHI (r10v7 kotlin.jvm.functions.Function2) = (r10v2 kotlin.jvm.functions.Function2), (r10v1 kotlin.jvm.functions.Function2) binds: [B:178:0x023b, B:148:0x01b0] A[DONT_GENERATE, DONT_INLINE]
  0x01b9: PHI (r11v10 androidx.compose.material3.VaiTyLF) = (r11v5 androidx.compose.material3.VaiTyLF), (r11v11 androidx.compose.material3.VaiTyLF) binds: [B:178:0x023b, B:148:0x01b0] A[DONT_GENERATE, DONT_INLINE]
  0x01b9: PHI (r12v15 kotlin.jvm.functions.Function2) = (r12v10 kotlin.jvm.functions.Function2), (r12v16 kotlin.jvm.functions.Function2) binds: [B:178:0x023b, B:148:0x01b0] A[DONT_GENERATE, DONT_INLINE]
  0x01b9: PHI (r13v11 androidx.compose.ui.graphics.H2DWl) = (r13v5 androidx.compose.ui.graphics.H2DWl), (r13v12 androidx.compose.ui.graphics.H2DWl) binds: [B:178:0x023b, B:148:0x01b0] A[DONT_GENERATE, DONT_INLINE]
  0x01b9: PHI (r14v12 androidx.compose.material3.CWlPQz9u) = (r14v6 androidx.compose.material3.CWlPQz9u), (r14v13 androidx.compose.material3.CWlPQz9u) binds: [B:178:0x023b, B:148:0x01b0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:150:0x01bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:152:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:155:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:156:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:159:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:160:0x01df  */
    /* JADX WARN: Code duplicated, block: B:163:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:164:0x0200  */
    /* JADX WARN: Code duplicated, block: B:167:0x0205  */
    /* JADX WARN: Code duplicated, block: B:169:0x0212  */
    /* JADX WARN: Code duplicated, block: B:170:0x0219  */
    /* JADX WARN: Code duplicated, block: B:173:0x021f  */
    /* JADX WARN: Code duplicated, block: B:175:0x0227  */
    /* JADX WARN: Code duplicated, block: B:176:0x0231  */
    /* JADX WARN: Code duplicated, block: B:179:0x023d  */
    /* JADX WARN: Code duplicated, block: B:182:0x0247  */
    /* JADX WARN: Code duplicated, block: B:185:0x025c  */
    /* JADX WARN: Code duplicated, block: B:186:0x025e  */
    /* JADX WARN: Code duplicated, block: B:189:0x0265  */
    /* JADX WARN: Code duplicated, block: B:191:0x026d  */
    /* JADX WARN: Code duplicated, block: B:194:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:198:0x02de  */
    /* JADX WARN: Code duplicated, block: B:200:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0051  */
    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    /* JADX WARN: Code duplicated, block: B:30:0x005d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0060  */
    /* JADX WARN: Code duplicated, block: B:34:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x007b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0081  */
    /* JADX WARN: Code duplicated, block: B:48:0x0087  */
    /* JADX WARN: Code duplicated, block: B:50:0x008b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0093  */
    /* JADX WARN: Code duplicated, block: B:53:0x0096  */
    /* JADX WARN: Code duplicated, block: B:56:0x009c  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:91:0x0100  */
    /* JADX WARN: Code duplicated, block: B:92:0x0105  */
    /* JADX WARN: Code duplicated, block: B:94:0x010b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0111  */
    /* JADX WARN: Code duplicated, block: B:97:0x0114  */
    public static final void eLbhX59K(final Function0 onDismissRequest, androidx.compose.ui.JQAVH jqavh, androidx.compose.material3.VaiTyLF vaiTyLF, float f10, H2DWl h2DWl, long j10, Function2 function2, Function2 function3, androidx.compose.material3.CWlPQz9u cWlPQz9u, String str, final Function3 content, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.JQAVH jqavh2;
        androidx.compose.material3.VaiTyLF vaiTyLF2;
        float f11;
        H2DWl h2DWl2;
        int i14;
        long jZDWsfFRp;
        int i15;
        int i16;
        Function2 function4;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        androidx.compose.ui.JQAVH jqavh3;
        androidx.compose.material3.VaiTyLF vaiTyLFQ1ORKN;
        float fOsx7Pl0E;
        H2DWl h2DWlDUI84;
        Function2 function2EszJ2B0a;
        androidx.compose.material3.CWlPQz9u cWlPQz9u2;
        androidx.compose.ui.JQAVH jqavh4;
        float f12;
        Function2 function5;
        androidx.compose.material3.CWlPQz9u cWlPQz9u3;
        int i23;
        final String str2;
        boolean z10;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final long j11;
        final Function2 function6;
        final Function2 function7;
        final androidx.compose.material3.CWlPQz9u cWlPQz9u4;
        final String str3;
        final H2DWl h2DWl3;
        final float f13;
        final androidx.compose.material3.VaiTyLF vaiTyLF3;
        final androidx.compose.ui.JQAVH jqavh5;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        int i24;
        Intrinsics.checkNotNullParameter(onDismissRequest, "onDismissRequest");
        Intrinsics.checkNotNullParameter(content, "content");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-778320565);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = (sFMiYaMK94T.aNB31q(onDismissRequest) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        int i25 = i12 & 2;
        if (i25 == 0) {
            if ((i10 & 48) == 0) {
                jqavh2 = jqavh;
                i13 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            if ((i10 & 384) == 0) {
                if ((i12 & 4) == 0) {
                    vaiTyLF2 = vaiTyLF;
                    int i26 = sFMiYaMK94T.mTWLV(vaiTyLF2) ? 256 : 128;
                    i13 |= i26;
                } else {
                    vaiTyLF2 = vaiTyLF;
                }
                i13 |= i26;
            } else {
                vaiTyLF2 = vaiTyLF;
            }
            if ((i10 & 3072) == 0) {
                if ((i12 & 8) == 0) {
                    f11 = f10;
                    if (sFMiYaMK94T.oyaOvpOs(f11)) {
                        i24 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    }
                    i13 |= i24;
                } else {
                    f11 = f10;
                }
                i24 = RedirectTrail.MAX_SERIALIZED_LEN;
                i13 |= i24;
            } else {
                f11 = f10;
            }
            if ((i10 & 24576) == 0) {
                if ((i12 & 16) == 0) {
                    h2DWl2 = h2DWl;
                    int i27 = sFMiYaMK94T.mTWLV(h2DWl2) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
                    i13 |= i27;
                } else {
                    h2DWl2 = h2DWl;
                }
                i13 |= i27;
            } else {
                h2DWl2 = h2DWl;
            }
            if ((196608 & i10) == 0) {
                if ((i12 & 32) == 0) {
                    i14 = i25;
                    jZDWsfFRp = j10;
                    int i28 = sFMiYaMK94T.bsO5Vo(jZDWsfFRp) ? 131072 : 65536;
                    i13 |= i28;
                } else {
                    i14 = i25;
                    jZDWsfFRp = j10;
                }
                i13 |= i28;
            } else {
                i14 = i25;
                jZDWsfFRp = j10;
            }
            i15 = i12 & 64;
            if (i15 != 0) {
                i13 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(function2)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i13 |= i16;
            }
            if ((i10 & 12582912) == 0) {
                if ((i12 & 128) == 0) {
                    function4 = function3;
                    int i29 = sFMiYaMK94T.aNB31q(function4) ? 8388608 : 4194304;
                    i13 |= i29;
                } else {
                    function4 = function3;
                }
                i13 |= i29;
            } else {
                function4 = function3;
            }
            i17 = i12 & 256;
            if (i17 != 0) {
                i13 |= 100663296;
            } else if ((i10 & 100663296) == 0) {
                if (sFMiYaMK94T.mTWLV(cWlPQz9u)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i13 |= i18;
            }
            i19 = i12 & ConstantsKt.MINIMUM_BLOCK_SIZE;
            if (i19 != 0) {
                i13 |= 805306368;
            } else if ((i10 & 805306368) == 0) {
                if (sFMiYaMK94T.mTWLV(str)) {
                    i20 = 536870912;
                } else {
                    i20 = 268435456;
                }
                i13 |= i20;
            }
            if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                i21 = i11 | 6;
            } else if ((i11 & 6) == 0) {
                if (sFMiYaMK94T.aNB31q(content)) {
                    i22 = 4;
                } else {
                    i22 = 2;
                }
                i21 = i11 | i22;
            } else {
                i21 = i11;
            }
            if ((i13 & 306783379) != 306783378 && (i21 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
                sFMiYaMK94T.qLLw0g();
                sFMiYa2 = sFMiYaMK94T;
                j11 = jZDWsfFRp;
                function7 = function4;
                jqavh5 = jqavh2;
                vaiTyLF3 = vaiTyLF2;
                f13 = f11;
                h2DWl3 = h2DWl2;
                function6 = function2;
                cWlPQz9u4 = cWlPQz9u;
                str3 = str;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                    if (i14 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i12 & 4) != 0) {
                        vaiTyLFQ1ORKN = androidx.compose.material3.YcaGN.q1ORKN(false, null, sFMiYaMK94T, 0, 3);
                        i13 &= -897;
                    } else {
                        vaiTyLFQ1ORKN = vaiTyLF2;
                    }
                    if ((i12 & 8) != 0) {
                        fOsx7Pl0E = androidx.compose.material3.LNd998w.eszJ2B0a.osx7Pl0E();
                        i13 &= -7169;
                    } else {
                        fOsx7Pl0E = f11;
                    }
                    if ((i12 & 16) != 0) {
                        float f14 = 16;
                        h2DWlDUI84 = r11p5ikb.GU39Hcg.dUI84(fxz8mb.GU39Hcg.qLLw0g(f14), fxz8mb.GU39Hcg.qLLw0g(f14), 0.0f, 0.0f, 12, null);
                        i13 &= -57345;
                    } else {
                        h2DWlDUI84 = h2DWl2;
                    }
                    if ((i12 & 32) != 0) {
                        jZDWsfFRp = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.backgroundNeutralInverse, sFMiYaMK94T, 0);
                        i13 &= -458753;
                    }
                    if (i15 != 0) {
                        function2EszJ2B0a = net.one97.paytm.passbook.common.compose.MY3jR.eszJ2B0a.eszJ2B0a();
                    } else {
                        function2EszJ2B0a = function2;
                    }
                    if ((i12 & 128) != 0) {
                        function4 = MY3jR.njNibPNp;
                        i13 &= -29360129;
                    }
                    if (i17 != 0) {
                        cWlPQz9u2 = new androidx.compose.material3.CWlPQz9u(false, 1, null);
                    } else {
                        cWlPQz9u2 = cWlPQz9u;
                    }
                    jqavh4 = jqavh3;
                    f12 = fOsx7Pl0E;
                    function5 = function2EszJ2B0a;
                    cWlPQz9u3 = cWlPQz9u2;
                    i23 = i13;
                    if (i19 != 0) {
                        str2 = null;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-778320565, i23, i21, "net.one97.paytm.passbook.common.compose.PBModalBottomSheet (PBModalBottomSheet.kt:37)");
                    }
                    sFMiYaMK94T.rJCQt16(-1779811502);
                    if ((1879048192 & i23) == 536870912) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.common.compose.ZKBAd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Qq2TyU2J.zDWsfFRp(str2, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    float f15 = f12;
                    int i30 = i23 >> 21;
                    int i31 = (i30 & 14) | 384 | (i30 & 112);
                    sFMiYa2 = sFMiYaMK94T;
                    String str4 = str2;
                    long j12 = jZDWsfFRp;
                    androidx.compose.ui.JQAVH jqavh6 = jqavh4;
                    androidx.compose.material3.VaiTyLF vaiTyLF4 = vaiTyLFQ1ORKN;
                    H2DWl h2DWl4 = h2DWlDUI84;
                    Function2 function8 = function4;
                    androidx.compose.material3.YcaGN.eszJ2B0a(onDismissRequest, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh4, false, (Function1) objSgXstV, 1, null), vaiTyLF4, f15, h2DWl4, j12, 0L, 0.0f, 0L, function5, function8, cWlPQz9u3, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-2086916824, true, new AAnYcst(content), sFMiYaMK94T, 54), sFMiYa2, (524174 & i23) | ((i23 << 9) & 1879048192), i31, 448);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    j11 = j12;
                    function6 = function5;
                    function7 = function8;
                    cWlPQz9u4 = cWlPQz9u3;
                    str3 = str4;
                    h2DWl3 = h2DWl4;
                    f13 = f15;
                    vaiTyLF3 = vaiTyLF4;
                    jqavh5 = jqavh6;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    if ((i12 & 4) != 0) {
                        i13 &= -897;
                    }
                    if ((i12 & 8) != 0) {
                        i13 &= -7169;
                    }
                    if ((i12 & 16) != 0) {
                        i13 &= -57345;
                    }
                    if ((i12 & 32) != 0) {
                        i13 &= -458753;
                    }
                    if ((i12 & 128) != 0) {
                        i13 &= -29360129;
                    }
                    i23 = i13;
                    jqavh4 = jqavh2;
                    vaiTyLFQ1ORKN = vaiTyLF2;
                    f12 = f11;
                    h2DWlDUI84 = h2DWl2;
                    function5 = function2;
                    cWlPQz9u3 = cWlPQz9u;
                }
                str2 = str;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-778320565, i23, i21, "net.one97.paytm.passbook.common.compose.PBModalBottomSheet (PBModalBottomSheet.kt:37)");
                }
                sFMiYaMK94T.rJCQt16(-1779811502);
                if ((1879048192 & i23) == 536870912) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z10) {
                    objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.common.compose.ZKBAd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Qq2TyU2J.zDWsfFRp(str2, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.common.compose.ZKBAd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Qq2TyU2J.zDWsfFRp(str2, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                float f16 = f12;
                int i32 = i23 >> 21;
                int i33 = (i32 & 14) | 384 | (i32 & 112);
                sFMiYa2 = sFMiYaMK94T;
                String str5 = str2;
                long j13 = jZDWsfFRp;
                androidx.compose.ui.JQAVH jqavh7 = jqavh4;
                androidx.compose.material3.VaiTyLF vaiTyLF5 = vaiTyLFQ1ORKN;
                H2DWl h2DWl5 = h2DWlDUI84;
                Function2 function9 = function4;
                androidx.compose.material3.YcaGN.eszJ2B0a(onDismissRequest, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh4, false, (Function1) objSgXstV, 1, null), vaiTyLF5, f16, h2DWl5, j13, 0L, 0.0f, 0L, function5, function9, cWlPQz9u3, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-2086916824, true, new AAnYcst(content), sFMiYaMK94T, 54), sFMiYa2, (524174 & i23) | ((i23 << 9) & 1879048192), i33, 448);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                j11 = j13;
                function6 = function5;
                function7 = function9;
                cWlPQz9u4 = cWlPQz9u3;
                str3 = str5;
                h2DWl3 = h2DWl5;
                f13 = f16;
                vaiTyLF3 = vaiTyLF5;
                jqavh5 = jqavh7;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.EY5bX
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Qq2TyU2J.ivfTYNl(onDismissRequest, jqavh5, vaiTyLF3, f13, h2DWl3, j11, function6, function7, cWlPQz9u4, str3, content, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 48;
        jqavh2 = jqavh;
        if ((i10 & 384) == 0) {
            if ((i12 & 4) == 0) {
                vaiTyLF2 = vaiTyLF;
                if (sFMiYaMK94T.mTWLV(vaiTyLF2)) {
                }
                i13 |= i26;
            } else {
                vaiTyLF2 = vaiTyLF;
            }
            i13 |= i26;
        } else {
            vaiTyLF2 = vaiTyLF;
        }
        if ((i10 & 3072) == 0) {
            if ((i12 & 8) == 0) {
                f11 = f10;
                if (sFMiYaMK94T.oyaOvpOs(f11)) {
                    i24 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                }
                i13 |= i24;
            } else {
                f11 = f10;
            }
            i24 = RedirectTrail.MAX_SERIALIZED_LEN;
            i13 |= i24;
        } else {
            f11 = f10;
        }
        if ((i10 & 24576) == 0) {
            if ((i12 & 16) == 0) {
                h2DWl2 = h2DWl;
                if (sFMiYaMK94T.mTWLV(h2DWl2)) {
                }
                i13 |= i27;
            } else {
                h2DWl2 = h2DWl;
            }
            i13 |= i27;
        } else {
            h2DWl2 = h2DWl;
        }
        if ((196608 & i10) == 0) {
            if ((i12 & 32) == 0) {
                i14 = i25;
                jZDWsfFRp = j10;
                if (sFMiYaMK94T.bsO5Vo(jZDWsfFRp)) {
                }
                i13 |= i28;
            } else {
                i14 = i25;
                jZDWsfFRp = j10;
            }
            i13 |= i28;
        } else {
            i14 = i25;
            jZDWsfFRp = j10;
        }
        i15 = i12 & 64;
        if (i15 != 0) {
            i13 |= 1572864;
        } else if ((i10 & 1572864) == 0) {
            if (sFMiYaMK94T.aNB31q(function2)) {
                i16 = 1048576;
            } else {
                i16 = 524288;
            }
            i13 |= i16;
        }
        if ((i10 & 12582912) == 0) {
            if ((i12 & 128) == 0) {
                function4 = function3;
                if (sFMiYaMK94T.aNB31q(function4)) {
                }
                i13 |= i29;
            } else {
                function4 = function3;
            }
            i13 |= i29;
        } else {
            function4 = function3;
        }
        i17 = i12 & 256;
        if (i17 != 0) {
            i13 |= 100663296;
        } else if ((i10 & 100663296) == 0) {
            if (sFMiYaMK94T.mTWLV(cWlPQz9u)) {
                i18 = 67108864;
            } else {
                i18 = 33554432;
            }
            i13 |= i18;
        }
        i19 = i12 & ConstantsKt.MINIMUM_BLOCK_SIZE;
        if (i19 != 0) {
            i13 |= 805306368;
        } else if ((i10 & 805306368) == 0) {
            if (sFMiYaMK94T.mTWLV(str)) {
                i20 = 536870912;
            } else {
                i20 = 268435456;
            }
            i13 |= i20;
        }
        if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            i21 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            if (sFMiYaMK94T.aNB31q(content)) {
                i22 = 4;
            } else {
                i22 = 2;
            }
            i21 = i11 | i22;
        } else {
            i21 = i11;
        }
        if ((i13 & 306783379) != 306783378) {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i12 & 4) != 0) {
                    vaiTyLFQ1ORKN = androidx.compose.material3.YcaGN.q1ORKN(false, null, sFMiYaMK94T, 0, 3);
                    i13 &= -897;
                } else {
                    vaiTyLFQ1ORKN = vaiTyLF2;
                }
                if ((i12 & 8) != 0) {
                    fOsx7Pl0E = androidx.compose.material3.LNd998w.eszJ2B0a.osx7Pl0E();
                    i13 &= -7169;
                } else {
                    fOsx7Pl0E = f11;
                }
                if ((i12 & 16) != 0) {
                    float f17 = 16;
                    h2DWlDUI84 = r11p5ikb.GU39Hcg.dUI84(fxz8mb.GU39Hcg.qLLw0g(f17), fxz8mb.GU39Hcg.qLLw0g(f17), 0.0f, 0.0f, 12, null);
                    i13 &= -57345;
                } else {
                    h2DWlDUI84 = h2DWl2;
                }
                if ((i12 & 32) != 0) {
                    jZDWsfFRp = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.backgroundNeutralInverse, sFMiYaMK94T, 0);
                    i13 &= -458753;
                }
                if (i15 != 0) {
                    function2EszJ2B0a = net.one97.paytm.passbook.common.compose.MY3jR.eszJ2B0a.eszJ2B0a();
                } else {
                    function2EszJ2B0a = function2;
                }
                if ((i12 & 128) != 0) {
                    function4 = MY3jR.njNibPNp;
                    i13 &= -29360129;
                }
                if (i17 != 0) {
                    cWlPQz9u2 = new androidx.compose.material3.CWlPQz9u(false, 1, null);
                } else {
                    cWlPQz9u2 = cWlPQz9u;
                }
                jqavh4 = jqavh3;
                f12 = fOsx7Pl0E;
                function5 = function2EszJ2B0a;
                cWlPQz9u3 = cWlPQz9u2;
                i23 = i13;
                if (i19 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
            } else {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i12 & 4) != 0) {
                    vaiTyLFQ1ORKN = androidx.compose.material3.YcaGN.q1ORKN(false, null, sFMiYaMK94T, 0, 3);
                    i13 &= -897;
                } else {
                    vaiTyLFQ1ORKN = vaiTyLF2;
                }
                if ((i12 & 8) != 0) {
                    fOsx7Pl0E = androidx.compose.material3.LNd998w.eszJ2B0a.osx7Pl0E();
                    i13 &= -7169;
                } else {
                    fOsx7Pl0E = f11;
                }
                if ((i12 & 16) != 0) {
                    float f18 = 16;
                    h2DWlDUI84 = r11p5ikb.GU39Hcg.dUI84(fxz8mb.GU39Hcg.qLLw0g(f18), fxz8mb.GU39Hcg.qLLw0g(f18), 0.0f, 0.0f, 12, null);
                    i13 &= -57345;
                } else {
                    h2DWlDUI84 = h2DWl2;
                }
                if ((i12 & 32) != 0) {
                    jZDWsfFRp = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.backgroundNeutralInverse, sFMiYaMK94T, 0);
                    i13 &= -458753;
                }
                if (i15 != 0) {
                    function2EszJ2B0a = net.one97.paytm.passbook.common.compose.MY3jR.eszJ2B0a.eszJ2B0a();
                } else {
                    function2EszJ2B0a = function2;
                }
                if ((i12 & 128) != 0) {
                    function4 = MY3jR.njNibPNp;
                    i13 &= -29360129;
                }
                if (i17 != 0) {
                    cWlPQz9u2 = new androidx.compose.material3.CWlPQz9u(false, 1, null);
                } else {
                    cWlPQz9u2 = cWlPQz9u;
                }
                jqavh4 = jqavh3;
                f12 = fOsx7Pl0E;
                function5 = function2EszJ2B0a;
                cWlPQz9u3 = cWlPQz9u2;
                i23 = i13;
                if (i19 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-778320565, i23, i21, "net.one97.paytm.passbook.common.compose.PBModalBottomSheet (PBModalBottomSheet.kt:37)");
            }
            sFMiYaMK94T.rJCQt16(-1779811502);
            if ((1879048192 & i23) == 536870912) {
                z10 = true;
            } else {
                z10 = false;
            }
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.common.compose.ZKBAd
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Qq2TyU2J.zDWsfFRp(str2, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.common.compose.ZKBAd
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Qq2TyU2J.zDWsfFRp(str2, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            float f19 = f12;
            int i34 = i23 >> 21;
            int i35 = (i34 & 14) | 384 | (i34 & 112);
            sFMiYa2 = sFMiYaMK94T;
            String str6 = str2;
            long j14 = jZDWsfFRp;
            androidx.compose.ui.JQAVH jqavh8 = jqavh4;
            androidx.compose.material3.VaiTyLF vaiTyLF6 = vaiTyLFQ1ORKN;
            H2DWl h2DWl6 = h2DWlDUI84;
            Function2 function10 = function4;
            androidx.compose.material3.YcaGN.eszJ2B0a(onDismissRequest, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh4, false, (Function1) objSgXstV, 1, null), vaiTyLF6, f19, h2DWl6, j14, 0L, 0.0f, 0L, function5, function10, cWlPQz9u3, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-2086916824, true, new AAnYcst(content), sFMiYaMK94T, 54), sFMiYa2, (524174 & i23) | ((i23 << 9) & 1879048192), i35, 448);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            j11 = j14;
            function6 = function5;
            function7 = function10;
            cWlPQz9u4 = cWlPQz9u3;
            str3 = str6;
            h2DWl3 = h2DWl6;
            f13 = f19;
            vaiTyLF3 = vaiTyLF6;
            jqavh5 = jqavh8;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i12 & 4) != 0) {
                    vaiTyLFQ1ORKN = androidx.compose.material3.YcaGN.q1ORKN(false, null, sFMiYaMK94T, 0, 3);
                    i13 &= -897;
                } else {
                    vaiTyLFQ1ORKN = vaiTyLF2;
                }
                if ((i12 & 8) != 0) {
                    fOsx7Pl0E = androidx.compose.material3.LNd998w.eszJ2B0a.osx7Pl0E();
                    i13 &= -7169;
                } else {
                    fOsx7Pl0E = f11;
                }
                if ((i12 & 16) != 0) {
                    float f110 = 16;
                    h2DWlDUI84 = r11p5ikb.GU39Hcg.dUI84(fxz8mb.GU39Hcg.qLLw0g(f110), fxz8mb.GU39Hcg.qLLw0g(f110), 0.0f, 0.0f, 12, null);
                    i13 &= -57345;
                } else {
                    h2DWlDUI84 = h2DWl2;
                }
                if ((i12 & 32) != 0) {
                    jZDWsfFRp = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.backgroundNeutralInverse, sFMiYaMK94T, 0);
                    i13 &= -458753;
                }
                if (i15 != 0) {
                    function2EszJ2B0a = net.one97.paytm.passbook.common.compose.MY3jR.eszJ2B0a.eszJ2B0a();
                } else {
                    function2EszJ2B0a = function2;
                }
                if ((i12 & 128) != 0) {
                    function4 = MY3jR.njNibPNp;
                    i13 &= -29360129;
                }
                if (i17 != 0) {
                    cWlPQz9u2 = new androidx.compose.material3.CWlPQz9u(false, 1, null);
                } else {
                    cWlPQz9u2 = cWlPQz9u;
                }
                jqavh4 = jqavh3;
                f12 = fOsx7Pl0E;
                function5 = function2EszJ2B0a;
                cWlPQz9u3 = cWlPQz9u2;
                i23 = i13;
                if (i19 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
            } else {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i12 & 4) != 0) {
                    vaiTyLFQ1ORKN = androidx.compose.material3.YcaGN.q1ORKN(false, null, sFMiYaMK94T, 0, 3);
                    i13 &= -897;
                } else {
                    vaiTyLFQ1ORKN = vaiTyLF2;
                }
                if ((i12 & 8) != 0) {
                    fOsx7Pl0E = androidx.compose.material3.LNd998w.eszJ2B0a.osx7Pl0E();
                    i13 &= -7169;
                } else {
                    fOsx7Pl0E = f11;
                }
                if ((i12 & 16) != 0) {
                    float f111 = 16;
                    h2DWlDUI84 = r11p5ikb.GU39Hcg.dUI84(fxz8mb.GU39Hcg.qLLw0g(f111), fxz8mb.GU39Hcg.qLLw0g(f111), 0.0f, 0.0f, 12, null);
                    i13 &= -57345;
                } else {
                    h2DWlDUI84 = h2DWl2;
                }
                if ((i12 & 32) != 0) {
                    jZDWsfFRp = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.backgroundNeutralInverse, sFMiYaMK94T, 0);
                    i13 &= -458753;
                }
                if (i15 != 0) {
                    function2EszJ2B0a = net.one97.paytm.passbook.common.compose.MY3jR.eszJ2B0a.eszJ2B0a();
                } else {
                    function2EszJ2B0a = function2;
                }
                if ((i12 & 128) != 0) {
                    function4 = MY3jR.njNibPNp;
                    i13 &= -29360129;
                }
                if (i17 != 0) {
                    cWlPQz9u2 = new androidx.compose.material3.CWlPQz9u(false, 1, null);
                } else {
                    cWlPQz9u2 = cWlPQz9u;
                }
                jqavh4 = jqavh3;
                f12 = fOsx7Pl0E;
                function5 = function2EszJ2B0a;
                cWlPQz9u3 = cWlPQz9u2;
                i23 = i13;
                if (i19 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-778320565, i23, i21, "net.one97.paytm.passbook.common.compose.PBModalBottomSheet (PBModalBottomSheet.kt:37)");
            }
            sFMiYaMK94T.rJCQt16(-1779811502);
            if ((1879048192 & i23) == 536870912) {
                z10 = true;
            } else {
                z10 = false;
            }
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.common.compose.ZKBAd
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Qq2TyU2J.zDWsfFRp(str2, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.common.compose.ZKBAd
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Qq2TyU2J.zDWsfFRp(str2, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            float f112 = f12;
            int i36 = i23 >> 21;
            int i37 = (i36 & 14) | 384 | (i36 & 112);
            sFMiYa2 = sFMiYaMK94T;
            String str7 = str2;
            long j15 = jZDWsfFRp;
            androidx.compose.ui.JQAVH jqavh9 = jqavh4;
            androidx.compose.material3.VaiTyLF vaiTyLF7 = vaiTyLFQ1ORKN;
            H2DWl h2DWl7 = h2DWlDUI84;
            Function2 function11 = function4;
            androidx.compose.material3.YcaGN.eszJ2B0a(onDismissRequest, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh4, false, (Function1) objSgXstV, 1, null), vaiTyLF7, f112, h2DWl7, j15, 0L, 0.0f, 0L, function5, function11, cWlPQz9u3, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-2086916824, true, new AAnYcst(content), sFMiYaMK94T, 54), sFMiYa2, (524174 & i23) | ((i23 << 9) & 1879048192), i37, 448);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            j11 = j15;
            function6 = function5;
            function7 = function11;
            cWlPQz9u4 = cWlPQz9u3;
            str3 = str7;
            h2DWl3 = h2DWl7;
            f13 = f112;
            vaiTyLF3 = vaiTyLF7;
            jqavh5 = jqavh9;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.EY5bX
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Qq2TyU2J.ivfTYNl(onDismissRequest, jqavh5, vaiTyLF3, f13, h2DWl3, j11, function6, function7, cWlPQz9u4, str3, content, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit ivfTYNl(Function0 function0, androidx.compose.ui.JQAVH jqavh, androidx.compose.material3.VaiTyLF vaiTyLF, float f10, H2DWl h2DWl, long j10, Function2 function2, Function2 function3, androidx.compose.material3.CWlPQz9u cWlPQz9u, String str, Function3 function4, int i10, int i11, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
        eLbhX59K(function0, jqavh, vaiTyLF, f10, h2DWl, j10, function2, function3, cWlPQz9u, str, function4, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), androidx.compose.runtime.FOuNY.eszJ2B0a(i11), i12);
        return Unit.INSTANCE;
    }

    public static final Unit zDWsfFRp(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.JmXmcSi.eszJ2B0a(semantics, true);
        if (str != null) {
            androidx.compose.ui.semantics.AXWzg4r.zlPyDfl(semantics, str);
        }
        return Unit.INSTANCE;
    }
}
