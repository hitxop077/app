package androidx.compose.material3;

import androidx.compose.runtime.OTtpwH;
import androidx.compose.ui.graphics.H2DWl;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();
    public static final float aXYSYCVY = hxbkw.AXWzg4r.eszJ2B0a.osx7Pl0E();
    public static final float eLbhX59K = fxz8mb.GU39Hcg.qLLw0g(56);
    public static final float zDWsfFRp = fxz8mb.GU39Hcg.qLLw0g(640);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        final /* synthetic */ float $height;
        final /* synthetic */ float $width;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(float f10, float f11) {
            super(2);
            this.$width = f10;
            this.$height = f11;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1039573072, i10, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle.<anonymous> (SheetDefaults.kt:336)");
            }
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(androidx.compose.ui.JQAVH.eszJ2B0a, this.$width, this.$height), sFMiYa, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ String $dragHandleDescription;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str) {
            super(1);
            this.$dragHandleDescription = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.semantics.XR9Xco) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.semantics.XR9Xco xR9Xco) {
            androidx.compose.ui.semantics.AXWzg4r.akPTh9t(xR9Xco, this.$dragHandleDescription);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ long $color;
        final /* synthetic */ float $height;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ H2DWl $shape;
        final /* synthetic */ float $width;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(androidx.compose.ui.JQAVH jqavh, float f10, float f11, H2DWl h2DWl, long j10, int i10, int i11) {
            super(2);
            this.$modifier = jqavh;
            this.$width = f10;
            this.$height = f11;
            this.$shape = h2DWl;
            this.$color = j10;
            this.$$changed = i10;
            this.$$default = i11;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            LNd998w.this.eszJ2B0a(this.$modifier, this.$width, this.$height, this.$shape, this.$color, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    public final long aXYSYCVY(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(433375448, i10, -1, "androidx.compose.material3.BottomSheetDefaults.<get-ContainerColor> (SheetDefaults.kt:299)");
        }
        long jOZ7qYn = O5Z56VT6.oZ7qYn(hxbkw.AXWzg4r.eszJ2B0a.eszJ2B0a(), sFMiYa, 6);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return jOZ7qYn;
    }

    public final androidx.compose.foundation.layout.ANa7XE dUI84(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-511309409, i10, -1, "androidx.compose.material3.BottomSheetDefaults.<get-windowInsets> (SheetDefaults.kt:316)");
        }
        androidx.compose.foundation.layout.ANa7XE aNa7XEOZ7qYn = androidx.compose.foundation.layout.IvVqPzQ.oZ7qYn(androidx.compose.foundation.layout.FtzTzIH2.zDWsfFRp(androidx.compose.foundation.layout.ANa7XE.eszJ2B0a, sFMiYa, 6), androidx.compose.foundation.layout.IGmZk.eszJ2B0a.ivfTYNl());
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return aNa7XEOZ7qYn;
    }

    public final float eLbhX59K() {
        return aXYSYCVY;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0052  */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0061  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0074  */
    /* JADX WARN: Code duplicated, block: B:42:0x0077  */
    /* JADX WARN: Code duplicated, block: B:45:0x007d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0092  */
    /* JADX WARN: Code duplicated, block: B:56:0x0099  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d7 A[PHI: r9 r10 r11 r12 r13
  0x00d7: PHI (r9v10 androidx.compose.ui.JQAVH) = (r9v4 androidx.compose.ui.JQAVH), (r9v3 androidx.compose.ui.JQAVH), (r9v3 androidx.compose.ui.JQAVH) binds: [B:85:0x0108, B:72:0x00d4, B:73:0x00d6] A[DONT_GENERATE, DONT_INLINE]
  0x00d7: PHI (r10v18 int) = (r10v13 int), (r10v20 int), (r10v21 int) binds: [B:85:0x0108, B:72:0x00d4, B:73:0x00d6] A[DONT_GENERATE, DONT_INLINE]
  0x00d7: PHI (r11v7 float) = (r11v3 float), (r11v2 float), (r11v2 float) binds: [B:85:0x0108, B:72:0x00d4, B:73:0x00d6] A[DONT_GENERATE, DONT_INLINE]
  0x00d7: PHI (r12v9 float) = (r12v7 float), (r12v6 float), (r12v6 float) binds: [B:85:0x0108, B:72:0x00d4, B:73:0x00d6] A[DONT_GENERATE, DONT_INLINE]
  0x00d7: PHI (r13v15 androidx.compose.ui.graphics.H2DWl) = 
  (r13v7 androidx.compose.ui.graphics.H2DWl)
  (r13v6 androidx.compose.ui.graphics.H2DWl)
  (r13v6 androidx.compose.ui.graphics.H2DWl)
 binds: [B:85:0x0108, B:72:0x00d4, B:73:0x00d6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:75:0x00de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:86:0x010a  */
    /* JADX WARN: Code duplicated, block: B:89:0x0127  */
    /* JADX WARN: Code duplicated, block: B:92:0x0150  */
    /* JADX WARN: Code duplicated, block: B:94:0x0158  */
    /* JADX WARN: Code duplicated, block: B:97:0x0194  */
    public final void eszJ2B0a(androidx.compose.ui.JQAVH jqavh, float f10, float f11, H2DWl h2DWl, long j10, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        float fIvfTYNl;
        int i13;
        float fZDWsfFRp;
        int i14;
        H2DWl h2DWlEszJ2B0a;
        long j11;
        int i15;
        float f12;
        H2DWl h2DWl2;
        androidx.compose.ui.JQAVH jqavh3;
        float f13;
        long jOZ7qYn;
        String strEszJ2B0a;
        boolean zMTWLV;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.ui.JQAVH jqavh4;
        float f14;
        H2DWl h2DWl3;
        long j12;
        float f15;
        OTtpwH oTtpwHNyeBEo;
        int i16;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1364277227);
        int i17 = i11 & 1;
        if (i17 != 0) {
            i12 = i10 | 6;
            jqavh2 = jqavh;
        } else if ((i10 & 6) == 0) {
            jqavh2 = jqavh;
            i12 = (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) | i10;
        } else {
            jqavh2 = jqavh;
            i12 = i10;
        }
        int i18 = i11 & 2;
        if (i18 == 0) {
            if ((i10 & 48) == 0) {
                fIvfTYNl = f10;
                i12 |= sFMiYaMK94T.oyaOvpOs(fIvfTYNl) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & 384) == 0) {
                    fZDWsfFRp = f11;
                    if (sFMiYaMK94T.oyaOvpOs(fZDWsfFRp)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                if ((i10 & 3072) == 0) {
                    if ((i11 & 8) == 0) {
                        h2DWlEszJ2B0a = h2DWl;
                        if (sFMiYaMK94T.mTWLV(h2DWlEszJ2B0a)) {
                            i16 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                        }
                        i12 |= i16;
                    } else {
                        h2DWlEszJ2B0a = h2DWl;
                    }
                    i16 = RedirectTrail.MAX_SERIALIZED_LEN;
                    i12 |= i16;
                } else {
                    h2DWlEszJ2B0a = h2DWl;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        j11 = j10;
                        int i19 = sFMiYaMK94T.bsO5Vo(j11) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
                        i12 |= i19;
                    } else {
                        j11 = j10;
                    }
                    i12 |= i19;
                } else {
                    j11 = j10;
                }
                if ((i12 & 9363) == 9362 || !sFMiYaMK94T.aXYSYCVY()) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                        if (i17 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i18 != 0) {
                            fIvfTYNl = hxbkw.AXWzg4r.eszJ2B0a.ivfTYNl();
                        }
                        if (i13 != 0) {
                            fZDWsfFRp = hxbkw.AXWzg4r.eszJ2B0a.zDWsfFRp();
                        }
                        if ((i11 & 8) != 0) {
                            i12 &= -7169;
                            h2DWlEszJ2B0a = RNKsLmd.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6).eszJ2B0a();
                        }
                        if ((i11 & 16) != 0) {
                            i15 = i12 & (-57345);
                            f12 = fZDWsfFRp;
                            h2DWl2 = h2DWlEszJ2B0a;
                            jqavh3 = jqavh2;
                            f13 = fIvfTYNl;
                            jOZ7qYn = O5Z56VT6.oZ7qYn(hxbkw.AXWzg4r.eszJ2B0a.eLbhX59K(), sFMiYaMK94T, 6);
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-1364277227, i15, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle (SheetDefaults.kt:326)");
                        }
                        androidx.compose.material3.internal.AXWzg4r.MY3jR mY3jR = androidx.compose.material3.internal.AXWzg4r.eszJ2B0a;
                        strEszJ2B0a = androidx.compose.material3.internal.JmXmcSi.eszJ2B0a(androidx.compose.material3.internal.AXWzg4r.eszJ2B0a(AL02fFI.m3c_bottom_sheet_drag_handle_description), sFMiYaMK94T, 0);
                        androidx.compose.ui.JQAVH jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(jqavh3, 0.0f, PNhZ1c.eszJ2B0a, 1, null);
                        zMTWLV = sFMiYaMK94T.mTWLV(strEszJ2B0a);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new MY3jR(strEszJ2B0a);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        int i20 = i15 >> 6;
                        sFMiYa2 = sFMiYaMK94T;
                        CPitRVD.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN, false, (Function1) objSgXstV, 1, null), h2DWl2, jOZ7qYn, 0L, 0.0f, 0.0f, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1039573072, true, new AAnYcst(f13, f12), sFMiYaMK94T, 54), sFMiYa2, (i20 & 112) | 12582912 | (i20 & 896), 120);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh3;
                        f14 = f12;
                        h2DWl3 = h2DWl2;
                        j12 = jOZ7qYn;
                        f15 = f13;
                    } else {
                        sFMiYaMK94T.qLLw0g();
                        if ((i11 & 8) != 0) {
                            i12 &= -7169;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                        }
                    }
                    jqavh3 = jqavh2;
                    i15 = i12;
                    f13 = fIvfTYNl;
                    f12 = fZDWsfFRp;
                    h2DWl2 = h2DWlEszJ2B0a;
                    jOZ7qYn = j11;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1364277227, i15, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle (SheetDefaults.kt:326)");
                    }
                    androidx.compose.material3.internal.AXWzg4r.MY3jR mY3jR2 = androidx.compose.material3.internal.AXWzg4r.eszJ2B0a;
                    strEszJ2B0a = androidx.compose.material3.internal.JmXmcSi.eszJ2B0a(androidx.compose.material3.internal.AXWzg4r.eszJ2B0a(AL02fFI.m3c_bottom_sheet_drag_handle_description), sFMiYaMK94T, 0);
                    androidx.compose.ui.JQAVH jqavhQ1ORKN2 = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(jqavh3, 0.0f, PNhZ1c.eszJ2B0a, 1, null);
                    zMTWLV = sFMiYaMK94T.mTWLV(strEszJ2B0a);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV = new MY3jR(strEszJ2B0a);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new MY3jR(strEszJ2B0a);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    int i21 = i15 >> 6;
                    sFMiYa2 = sFMiYaMK94T;
                    CPitRVD.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN2, false, (Function1) objSgXstV, 1, null), h2DWl2, jOZ7qYn, 0L, 0.0f, 0.0f, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1039573072, true, new AAnYcst(f13, f12), sFMiYaMK94T, 54), sFMiYa2, (i21 & 112) | 12582912 | (i21 & 896), 120);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh3;
                    f14 = f12;
                    h2DWl3 = h2DWl2;
                    j12 = jOZ7qYn;
                    f15 = f13;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    sFMiYa2 = sFMiYaMK94T;
                    jqavh4 = jqavh2;
                    f15 = fIvfTYNl;
                    f14 = fZDWsfFRp;
                    h2DWl3 = h2DWlEszJ2B0a;
                    j12 = j11;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new RFQ3AA8(jqavh4, f15, f14, h2DWl3, j12, i10, i11));
                }
            }
            i12 |= 384;
            fZDWsfFRp = f11;
            if ((i10 & 3072) == 0) {
                if ((i11 & 8) == 0) {
                    h2DWlEszJ2B0a = h2DWl;
                    if (sFMiYaMK94T.mTWLV(h2DWlEszJ2B0a)) {
                        i16 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    }
                    i12 |= i16;
                } else {
                    h2DWlEszJ2B0a = h2DWl;
                }
                i16 = RedirectTrail.MAX_SERIALIZED_LEN;
                i12 |= i16;
            } else {
                h2DWlEszJ2B0a = h2DWl;
            }
            if ((i10 & 24576) == 0) {
                if ((i11 & 16) == 0) {
                    j11 = j10;
                    if (sFMiYaMK94T.bsO5Vo(j11)) {
                    }
                    i12 |= i19;
                } else {
                    j11 = j10;
                }
                i12 |= i19;
            } else {
                j11 = j10;
            }
            if ((i12 & 9363) == 9362) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i17 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i18 != 0) {
                        fIvfTYNl = hxbkw.AXWzg4r.eszJ2B0a.ivfTYNl();
                    }
                    if (i13 != 0) {
                        fZDWsfFRp = hxbkw.AXWzg4r.eszJ2B0a.zDWsfFRp();
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                        h2DWlEszJ2B0a = RNKsLmd.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6).eszJ2B0a();
                    }
                    if ((i11 & 16) != 0) {
                        i15 = i12 & (-57345);
                        f12 = fZDWsfFRp;
                        h2DWl2 = h2DWlEszJ2B0a;
                        jqavh3 = jqavh2;
                        f13 = fIvfTYNl;
                        jOZ7qYn = O5Z56VT6.oZ7qYn(hxbkw.AXWzg4r.eszJ2B0a.eLbhX59K(), sFMiYaMK94T, 6);
                    } else {
                        jqavh3 = jqavh2;
                        i15 = i12;
                        f13 = fIvfTYNl;
                        f12 = fZDWsfFRp;
                        h2DWl2 = h2DWlEszJ2B0a;
                        jOZ7qYn = j11;
                    }
                } else {
                    if (i17 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i18 != 0) {
                        fIvfTYNl = hxbkw.AXWzg4r.eszJ2B0a.ivfTYNl();
                    }
                    if (i13 != 0) {
                        fZDWsfFRp = hxbkw.AXWzg4r.eszJ2B0a.zDWsfFRp();
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                        h2DWlEszJ2B0a = RNKsLmd.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6).eszJ2B0a();
                    }
                    if ((i11 & 16) != 0) {
                        i15 = i12 & (-57345);
                        f12 = fZDWsfFRp;
                        h2DWl2 = h2DWlEszJ2B0a;
                        jqavh3 = jqavh2;
                        f13 = fIvfTYNl;
                        jOZ7qYn = O5Z56VT6.oZ7qYn(hxbkw.AXWzg4r.eszJ2B0a.eLbhX59K(), sFMiYaMK94T, 6);
                    } else {
                        jqavh3 = jqavh2;
                        i15 = i12;
                        f13 = fIvfTYNl;
                        f12 = fZDWsfFRp;
                        h2DWl2 = h2DWlEszJ2B0a;
                        jOZ7qYn = j11;
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1364277227, i15, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle (SheetDefaults.kt:326)");
                }
                androidx.compose.material3.internal.AXWzg4r.MY3jR mY3jR3 = androidx.compose.material3.internal.AXWzg4r.eszJ2B0a;
                strEszJ2B0a = androidx.compose.material3.internal.JmXmcSi.eszJ2B0a(androidx.compose.material3.internal.AXWzg4r.eszJ2B0a(AL02fFI.m3c_bottom_sheet_drag_handle_description), sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhQ1ORKN3 = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(jqavh3, 0.0f, PNhZ1c.eszJ2B0a, 1, null);
                zMTWLV = sFMiYaMK94T.mTWLV(strEszJ2B0a);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV = new MY3jR(strEszJ2B0a);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new MY3jR(strEszJ2B0a);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                int i22 = i15 >> 6;
                sFMiYa2 = sFMiYaMK94T;
                CPitRVD.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN3, false, (Function1) objSgXstV, 1, null), h2DWl2, jOZ7qYn, 0L, 0.0f, 0.0f, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1039573072, true, new AAnYcst(f13, f12), sFMiYaMK94T, 54), sFMiYa2, (i22 & 112) | 12582912 | (i22 & 896), 120);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
                f14 = f12;
                h2DWl3 = h2DWl2;
                j12 = jOZ7qYn;
                f15 = f13;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i17 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i18 != 0) {
                        fIvfTYNl = hxbkw.AXWzg4r.eszJ2B0a.ivfTYNl();
                    }
                    if (i13 != 0) {
                        fZDWsfFRp = hxbkw.AXWzg4r.eszJ2B0a.zDWsfFRp();
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                        h2DWlEszJ2B0a = RNKsLmd.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6).eszJ2B0a();
                    }
                    if ((i11 & 16) != 0) {
                        i15 = i12 & (-57345);
                        f12 = fZDWsfFRp;
                        h2DWl2 = h2DWlEszJ2B0a;
                        jqavh3 = jqavh2;
                        f13 = fIvfTYNl;
                        jOZ7qYn = O5Z56VT6.oZ7qYn(hxbkw.AXWzg4r.eszJ2B0a.eLbhX59K(), sFMiYaMK94T, 6);
                    } else {
                        jqavh3 = jqavh2;
                        i15 = i12;
                        f13 = fIvfTYNl;
                        f12 = fZDWsfFRp;
                        h2DWl2 = h2DWlEszJ2B0a;
                        jOZ7qYn = j11;
                    }
                } else {
                    if (i17 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i18 != 0) {
                        fIvfTYNl = hxbkw.AXWzg4r.eszJ2B0a.ivfTYNl();
                    }
                    if (i13 != 0) {
                        fZDWsfFRp = hxbkw.AXWzg4r.eszJ2B0a.zDWsfFRp();
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                        h2DWlEszJ2B0a = RNKsLmd.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6).eszJ2B0a();
                    }
                    if ((i11 & 16) != 0) {
                        i15 = i12 & (-57345);
                        f12 = fZDWsfFRp;
                        h2DWl2 = h2DWlEszJ2B0a;
                        jqavh3 = jqavh2;
                        f13 = fIvfTYNl;
                        jOZ7qYn = O5Z56VT6.oZ7qYn(hxbkw.AXWzg4r.eszJ2B0a.eLbhX59K(), sFMiYaMK94T, 6);
                    } else {
                        jqavh3 = jqavh2;
                        i15 = i12;
                        f13 = fIvfTYNl;
                        f12 = fZDWsfFRp;
                        h2DWl2 = h2DWlEszJ2B0a;
                        jOZ7qYn = j11;
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1364277227, i15, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle (SheetDefaults.kt:326)");
                }
                androidx.compose.material3.internal.AXWzg4r.MY3jR mY3jR4 = androidx.compose.material3.internal.AXWzg4r.eszJ2B0a;
                strEszJ2B0a = androidx.compose.material3.internal.JmXmcSi.eszJ2B0a(androidx.compose.material3.internal.AXWzg4r.eszJ2B0a(AL02fFI.m3c_bottom_sheet_drag_handle_description), sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhQ1ORKN4 = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(jqavh3, 0.0f, PNhZ1c.eszJ2B0a, 1, null);
                zMTWLV = sFMiYaMK94T.mTWLV(strEszJ2B0a);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV = new MY3jR(strEszJ2B0a);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new MY3jR(strEszJ2B0a);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                int i23 = i15 >> 6;
                sFMiYa2 = sFMiYaMK94T;
                CPitRVD.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN4, false, (Function1) objSgXstV, 1, null), h2DWl2, jOZ7qYn, 0L, 0.0f, 0.0f, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1039573072, true, new AAnYcst(f13, f12), sFMiYaMK94T, 54), sFMiYa2, (i23 & 112) | 12582912 | (i23 & 896), 120);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
                f14 = f12;
                h2DWl3 = h2DWl2;
                j12 = jOZ7qYn;
                f15 = f13;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new RFQ3AA8(jqavh4, f15, f14, h2DWl3, j12, i10, i11));
            }
        }
        i12 |= 48;
        fIvfTYNl = f10;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & 384) == 0) {
                fZDWsfFRp = f11;
                if (sFMiYaMK94T.oyaOvpOs(fZDWsfFRp)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            if ((i10 & 3072) == 0) {
                if ((i11 & 8) == 0) {
                    h2DWlEszJ2B0a = h2DWl;
                    if (sFMiYaMK94T.mTWLV(h2DWlEszJ2B0a)) {
                        i16 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    }
                    i12 |= i16;
                } else {
                    h2DWlEszJ2B0a = h2DWl;
                }
                i16 = RedirectTrail.MAX_SERIALIZED_LEN;
                i12 |= i16;
            } else {
                h2DWlEszJ2B0a = h2DWl;
            }
            if ((i10 & 24576) == 0) {
                if ((i11 & 16) == 0) {
                    j11 = j10;
                    if (sFMiYaMK94T.bsO5Vo(j11)) {
                    }
                    i12 |= i19;
                } else {
                    j11 = j10;
                }
                i12 |= i19;
            } else {
                j11 = j10;
            }
            if ((i12 & 9363) == 9362) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i17 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i18 != 0) {
                        fIvfTYNl = hxbkw.AXWzg4r.eszJ2B0a.ivfTYNl();
                    }
                    if (i13 != 0) {
                        fZDWsfFRp = hxbkw.AXWzg4r.eszJ2B0a.zDWsfFRp();
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                        h2DWlEszJ2B0a = RNKsLmd.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6).eszJ2B0a();
                    }
                    if ((i11 & 16) != 0) {
                        i15 = i12 & (-57345);
                        f12 = fZDWsfFRp;
                        h2DWl2 = h2DWlEszJ2B0a;
                        jqavh3 = jqavh2;
                        f13 = fIvfTYNl;
                        jOZ7qYn = O5Z56VT6.oZ7qYn(hxbkw.AXWzg4r.eszJ2B0a.eLbhX59K(), sFMiYaMK94T, 6);
                    } else {
                        jqavh3 = jqavh2;
                        i15 = i12;
                        f13 = fIvfTYNl;
                        f12 = fZDWsfFRp;
                        h2DWl2 = h2DWlEszJ2B0a;
                        jOZ7qYn = j11;
                    }
                } else {
                    if (i17 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i18 != 0) {
                        fIvfTYNl = hxbkw.AXWzg4r.eszJ2B0a.ivfTYNl();
                    }
                    if (i13 != 0) {
                        fZDWsfFRp = hxbkw.AXWzg4r.eszJ2B0a.zDWsfFRp();
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                        h2DWlEszJ2B0a = RNKsLmd.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6).eszJ2B0a();
                    }
                    if ((i11 & 16) != 0) {
                        i15 = i12 & (-57345);
                        f12 = fZDWsfFRp;
                        h2DWl2 = h2DWlEszJ2B0a;
                        jqavh3 = jqavh2;
                        f13 = fIvfTYNl;
                        jOZ7qYn = O5Z56VT6.oZ7qYn(hxbkw.AXWzg4r.eszJ2B0a.eLbhX59K(), sFMiYaMK94T, 6);
                    } else {
                        jqavh3 = jqavh2;
                        i15 = i12;
                        f13 = fIvfTYNl;
                        f12 = fZDWsfFRp;
                        h2DWl2 = h2DWlEszJ2B0a;
                        jOZ7qYn = j11;
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1364277227, i15, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle (SheetDefaults.kt:326)");
                }
                androidx.compose.material3.internal.AXWzg4r.MY3jR mY3jR5 = androidx.compose.material3.internal.AXWzg4r.eszJ2B0a;
                strEszJ2B0a = androidx.compose.material3.internal.JmXmcSi.eszJ2B0a(androidx.compose.material3.internal.AXWzg4r.eszJ2B0a(AL02fFI.m3c_bottom_sheet_drag_handle_description), sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhQ1ORKN5 = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(jqavh3, 0.0f, PNhZ1c.eszJ2B0a, 1, null);
                zMTWLV = sFMiYaMK94T.mTWLV(strEszJ2B0a);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV = new MY3jR(strEszJ2B0a);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new MY3jR(strEszJ2B0a);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                int i24 = i15 >> 6;
                sFMiYa2 = sFMiYaMK94T;
                CPitRVD.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN5, false, (Function1) objSgXstV, 1, null), h2DWl2, jOZ7qYn, 0L, 0.0f, 0.0f, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1039573072, true, new AAnYcst(f13, f12), sFMiYaMK94T, 54), sFMiYa2, (i24 & 112) | 12582912 | (i24 & 896), 120);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
                f14 = f12;
                h2DWl3 = h2DWl2;
                j12 = jOZ7qYn;
                f15 = f13;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i17 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i18 != 0) {
                        fIvfTYNl = hxbkw.AXWzg4r.eszJ2B0a.ivfTYNl();
                    }
                    if (i13 != 0) {
                        fZDWsfFRp = hxbkw.AXWzg4r.eszJ2B0a.zDWsfFRp();
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                        h2DWlEszJ2B0a = RNKsLmd.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6).eszJ2B0a();
                    }
                    if ((i11 & 16) != 0) {
                        i15 = i12 & (-57345);
                        f12 = fZDWsfFRp;
                        h2DWl2 = h2DWlEszJ2B0a;
                        jqavh3 = jqavh2;
                        f13 = fIvfTYNl;
                        jOZ7qYn = O5Z56VT6.oZ7qYn(hxbkw.AXWzg4r.eszJ2B0a.eLbhX59K(), sFMiYaMK94T, 6);
                    } else {
                        jqavh3 = jqavh2;
                        i15 = i12;
                        f13 = fIvfTYNl;
                        f12 = fZDWsfFRp;
                        h2DWl2 = h2DWlEszJ2B0a;
                        jOZ7qYn = j11;
                    }
                } else {
                    if (i17 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i18 != 0) {
                        fIvfTYNl = hxbkw.AXWzg4r.eszJ2B0a.ivfTYNl();
                    }
                    if (i13 != 0) {
                        fZDWsfFRp = hxbkw.AXWzg4r.eszJ2B0a.zDWsfFRp();
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                        h2DWlEszJ2B0a = RNKsLmd.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6).eszJ2B0a();
                    }
                    if ((i11 & 16) != 0) {
                        i15 = i12 & (-57345);
                        f12 = fZDWsfFRp;
                        h2DWl2 = h2DWlEszJ2B0a;
                        jqavh3 = jqavh2;
                        f13 = fIvfTYNl;
                        jOZ7qYn = O5Z56VT6.oZ7qYn(hxbkw.AXWzg4r.eszJ2B0a.eLbhX59K(), sFMiYaMK94T, 6);
                    } else {
                        jqavh3 = jqavh2;
                        i15 = i12;
                        f13 = fIvfTYNl;
                        f12 = fZDWsfFRp;
                        h2DWl2 = h2DWlEszJ2B0a;
                        jOZ7qYn = j11;
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1364277227, i15, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle (SheetDefaults.kt:326)");
                }
                androidx.compose.material3.internal.AXWzg4r.MY3jR mY3jR6 = androidx.compose.material3.internal.AXWzg4r.eszJ2B0a;
                strEszJ2B0a = androidx.compose.material3.internal.JmXmcSi.eszJ2B0a(androidx.compose.material3.internal.AXWzg4r.eszJ2B0a(AL02fFI.m3c_bottom_sheet_drag_handle_description), sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhQ1ORKN6 = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(jqavh3, 0.0f, PNhZ1c.eszJ2B0a, 1, null);
                zMTWLV = sFMiYaMK94T.mTWLV(strEszJ2B0a);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV = new MY3jR(strEszJ2B0a);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new MY3jR(strEszJ2B0a);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                int i25 = i15 >> 6;
                sFMiYa2 = sFMiYaMK94T;
                CPitRVD.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN6, false, (Function1) objSgXstV, 1, null), h2DWl2, jOZ7qYn, 0L, 0.0f, 0.0f, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1039573072, true, new AAnYcst(f13, f12), sFMiYaMK94T, 54), sFMiYa2, (i25 & 112) | 12582912 | (i25 & 896), 120);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
                f14 = f12;
                h2DWl3 = h2DWl2;
                j12 = jOZ7qYn;
                f15 = f13;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new RFQ3AA8(jqavh4, f15, f14, h2DWl3, j12, i10, i11));
            }
        }
        i12 |= 384;
        fZDWsfFRp = f11;
        if ((i10 & 3072) == 0) {
            if ((i11 & 8) == 0) {
                h2DWlEszJ2B0a = h2DWl;
                if (sFMiYaMK94T.mTWLV(h2DWlEszJ2B0a)) {
                    i16 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                }
                i12 |= i16;
            } else {
                h2DWlEszJ2B0a = h2DWl;
            }
            i16 = RedirectTrail.MAX_SERIALIZED_LEN;
            i12 |= i16;
        } else {
            h2DWlEszJ2B0a = h2DWl;
        }
        if ((i10 & 24576) == 0) {
            if ((i11 & 16) == 0) {
                j11 = j10;
                if (sFMiYaMK94T.bsO5Vo(j11)) {
                }
                i12 |= i19;
            } else {
                j11 = j10;
            }
            i12 |= i19;
        } else {
            j11 = j10;
        }
        if ((i12 & 9363) == 9362) {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i17 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i18 != 0) {
                    fIvfTYNl = hxbkw.AXWzg4r.eszJ2B0a.ivfTYNl();
                }
                if (i13 != 0) {
                    fZDWsfFRp = hxbkw.AXWzg4r.eszJ2B0a.zDWsfFRp();
                }
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                    h2DWlEszJ2B0a = RNKsLmd.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6).eszJ2B0a();
                }
                if ((i11 & 16) != 0) {
                    i15 = i12 & (-57345);
                    f12 = fZDWsfFRp;
                    h2DWl2 = h2DWlEszJ2B0a;
                    jqavh3 = jqavh2;
                    f13 = fIvfTYNl;
                    jOZ7qYn = O5Z56VT6.oZ7qYn(hxbkw.AXWzg4r.eszJ2B0a.eLbhX59K(), sFMiYaMK94T, 6);
                } else {
                    jqavh3 = jqavh2;
                    i15 = i12;
                    f13 = fIvfTYNl;
                    f12 = fZDWsfFRp;
                    h2DWl2 = h2DWlEszJ2B0a;
                    jOZ7qYn = j11;
                }
            } else {
                if (i17 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i18 != 0) {
                    fIvfTYNl = hxbkw.AXWzg4r.eszJ2B0a.ivfTYNl();
                }
                if (i13 != 0) {
                    fZDWsfFRp = hxbkw.AXWzg4r.eszJ2B0a.zDWsfFRp();
                }
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                    h2DWlEszJ2B0a = RNKsLmd.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6).eszJ2B0a();
                }
                if ((i11 & 16) != 0) {
                    i15 = i12 & (-57345);
                    f12 = fZDWsfFRp;
                    h2DWl2 = h2DWlEszJ2B0a;
                    jqavh3 = jqavh2;
                    f13 = fIvfTYNl;
                    jOZ7qYn = O5Z56VT6.oZ7qYn(hxbkw.AXWzg4r.eszJ2B0a.eLbhX59K(), sFMiYaMK94T, 6);
                } else {
                    jqavh3 = jqavh2;
                    i15 = i12;
                    f13 = fIvfTYNl;
                    f12 = fZDWsfFRp;
                    h2DWl2 = h2DWlEszJ2B0a;
                    jOZ7qYn = j11;
                }
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1364277227, i15, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle (SheetDefaults.kt:326)");
            }
            androidx.compose.material3.internal.AXWzg4r.MY3jR mY3jR7 = androidx.compose.material3.internal.AXWzg4r.eszJ2B0a;
            strEszJ2B0a = androidx.compose.material3.internal.JmXmcSi.eszJ2B0a(androidx.compose.material3.internal.AXWzg4r.eszJ2B0a(AL02fFI.m3c_bottom_sheet_drag_handle_description), sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhQ1ORKN7 = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(jqavh3, 0.0f, PNhZ1c.eszJ2B0a, 1, null);
            zMTWLV = sFMiYaMK94T.mTWLV(strEszJ2B0a);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV = new MY3jR(strEszJ2B0a);
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new MY3jR(strEszJ2B0a);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            int i26 = i15 >> 6;
            sFMiYa2 = sFMiYaMK94T;
            CPitRVD.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN7, false, (Function1) objSgXstV, 1, null), h2DWl2, jOZ7qYn, 0L, 0.0f, 0.0f, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1039573072, true, new AAnYcst(f13, f12), sFMiYaMK94T, 54), sFMiYa2, (i26 & 112) | 12582912 | (i26 & 896), 120);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh3;
            f14 = f12;
            h2DWl3 = h2DWl2;
            j12 = jOZ7qYn;
            f15 = f13;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i17 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i18 != 0) {
                    fIvfTYNl = hxbkw.AXWzg4r.eszJ2B0a.ivfTYNl();
                }
                if (i13 != 0) {
                    fZDWsfFRp = hxbkw.AXWzg4r.eszJ2B0a.zDWsfFRp();
                }
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                    h2DWlEszJ2B0a = RNKsLmd.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6).eszJ2B0a();
                }
                if ((i11 & 16) != 0) {
                    i15 = i12 & (-57345);
                    f12 = fZDWsfFRp;
                    h2DWl2 = h2DWlEszJ2B0a;
                    jqavh3 = jqavh2;
                    f13 = fIvfTYNl;
                    jOZ7qYn = O5Z56VT6.oZ7qYn(hxbkw.AXWzg4r.eszJ2B0a.eLbhX59K(), sFMiYaMK94T, 6);
                } else {
                    jqavh3 = jqavh2;
                    i15 = i12;
                    f13 = fIvfTYNl;
                    f12 = fZDWsfFRp;
                    h2DWl2 = h2DWlEszJ2B0a;
                    jOZ7qYn = j11;
                }
            } else {
                if (i17 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i18 != 0) {
                    fIvfTYNl = hxbkw.AXWzg4r.eszJ2B0a.ivfTYNl();
                }
                if (i13 != 0) {
                    fZDWsfFRp = hxbkw.AXWzg4r.eszJ2B0a.zDWsfFRp();
                }
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                    h2DWlEszJ2B0a = RNKsLmd.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6).eszJ2B0a();
                }
                if ((i11 & 16) != 0) {
                    i15 = i12 & (-57345);
                    f12 = fZDWsfFRp;
                    h2DWl2 = h2DWlEszJ2B0a;
                    jqavh3 = jqavh2;
                    f13 = fIvfTYNl;
                    jOZ7qYn = O5Z56VT6.oZ7qYn(hxbkw.AXWzg4r.eszJ2B0a.eLbhX59K(), sFMiYaMK94T, 6);
                } else {
                    jqavh3 = jqavh2;
                    i15 = i12;
                    f13 = fIvfTYNl;
                    f12 = fZDWsfFRp;
                    h2DWl2 = h2DWlEszJ2B0a;
                    jOZ7qYn = j11;
                }
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1364277227, i15, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle (SheetDefaults.kt:326)");
            }
            androidx.compose.material3.internal.AXWzg4r.MY3jR mY3jR8 = androidx.compose.material3.internal.AXWzg4r.eszJ2B0a;
            strEszJ2B0a = androidx.compose.material3.internal.JmXmcSi.eszJ2B0a(androidx.compose.material3.internal.AXWzg4r.eszJ2B0a(AL02fFI.m3c_bottom_sheet_drag_handle_description), sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhQ1ORKN8 = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(jqavh3, 0.0f, PNhZ1c.eszJ2B0a, 1, null);
            zMTWLV = sFMiYaMK94T.mTWLV(strEszJ2B0a);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV = new MY3jR(strEszJ2B0a);
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new MY3jR(strEszJ2B0a);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            int i27 = i15 >> 6;
            sFMiYa2 = sFMiYaMK94T;
            CPitRVD.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN8, false, (Function1) objSgXstV, 1, null), h2DWl2, jOZ7qYn, 0L, 0.0f, 0.0f, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1039573072, true, new AAnYcst(f13, f12), sFMiYaMK94T, 54), sFMiYa2, (i27 & 112) | 12582912 | (i27 & 896), 120);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh3;
            f14 = f12;
            h2DWl3 = h2DWl2;
            j12 = jOZ7qYn;
            f15 = f13;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new RFQ3AA8(jqavh4, f15, f14, h2DWl3, j12, i10, i11));
        }
    }

    public final long ivfTYNl(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-2040719176, i10, -1, "androidx.compose.material3.BottomSheetDefaults.<get-ScrimColor> (SheetDefaults.kt:306)");
        }
        long jUTIfLNK0 = androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(O5Z56VT6.oZ7qYn(hxbkw.Gyx10a.eszJ2B0a.eszJ2B0a(), sFMiYa, 6), 0.32f, 0.0f, 0.0f, 0.0f, 14, null);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return jUTIfLNK0;
    }

    public final float osx7Pl0E() {
        return zDWsfFRp;
    }

    public final H2DWl zDWsfFRp(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1683783414, i10, -1, "androidx.compose.material3.BottomSheetDefaults.<get-ExpandedShape> (SheetDefaults.kt:295)");
        }
        H2DWl h2DWlZDWsfFRp = FtRxP0tp.zDWsfFRp(hxbkw.AXWzg4r.eszJ2B0a.aXYSYCVY(), sFMiYa, 6);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return h2DWlZDWsfFRp;
    }
}
