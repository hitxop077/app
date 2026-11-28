package coil3.compose;

import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.RkdvoZ;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.CpUzy;
import androidx.compose.ui.layout.UvR31Td;
import coil3.compose.internal.ContentPainterElement;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst {
    public static final void aXYSYCVY(final hz7t3r41.RFQ3AA8 rfq3aa8, final String str, final androidx.compose.ui.JQAVH jqavh, final Function1 function1, final Function1 function2, final androidx.compose.ui.RFQ3AA8 rfq3aa9, final androidx.compose.ui.layout.Lx1jI lx1jI, final float f10, final CpUzy cpUzy, final int i10, final boolean z10, androidx.compose.runtime.SFMiYa sFMiYa, final int i11, final int i12) {
        hz7t3r41.RFQ3AA8 rfq3aa10;
        int i13;
        String str2;
        Function1 function3;
        Function1 function4;
        androidx.compose.ui.RFQ3AA8 rfq3aa11;
        float f11;
        CpUzy cpUzy2;
        int i14;
        int i15;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1236588022);
        if ((i11 & 6) == 0) {
            rfq3aa10 = rfq3aa8;
            i13 = (sFMiYaMK94T.mTWLV(rfq3aa10) ? 4 : 2) | i11;
        } else {
            rfq3aa10 = rfq3aa8;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            str2 = str;
            i13 |= sFMiYaMK94T.mTWLV(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        if ((i11 & 384) == 0) {
            i13 |= sFMiYaMK94T.mTWLV(jqavh) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            function3 = function1;
            i13 |= sFMiYaMK94T.aNB31q(function3) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        } else {
            function3 = function1;
        }
        if ((i11 & 24576) == 0) {
            function4 = function2;
            i13 |= sFMiYaMK94T.aNB31q(function4) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        } else {
            function4 = function2;
        }
        if ((196608 & i11) == 0) {
            rfq3aa11 = rfq3aa9;
            i13 |= sFMiYaMK94T.mTWLV(rfq3aa11) ? 131072 : 65536;
        } else {
            rfq3aa11 = rfq3aa9;
        }
        if ((1572864 & i11) == 0) {
            i13 |= sFMiYaMK94T.mTWLV(lx1jI) ? 1048576 : 524288;
        }
        if ((12582912 & i11) == 0) {
            f11 = f10;
            i13 |= sFMiYaMK94T.oyaOvpOs(f11) ? 8388608 : 4194304;
        } else {
            f11 = f10;
        }
        if ((100663296 & i11) == 0) {
            cpUzy2 = cpUzy;
            i13 |= sFMiYaMK94T.mTWLV(cpUzy2) ? 67108864 : 33554432;
        } else {
            cpUzy2 = cpUzy;
        }
        if ((805306368 & i11) == 0) {
            i14 = i10;
            i13 |= sFMiYaMK94T.n84TFkA9(i14) ? 536870912 : 268435456;
        } else {
            i14 = i10;
        }
        if ((i12 & 6) == 0) {
            i15 = i12 | (sFMiYaMK94T.rtsRj(z10) ? 4 : 2);
        } else {
            i15 = i12;
        }
        if ((i13 & 306783379) == 306783378 && (i15 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1236588022, i13, i15, "coil3.compose.AsyncImage (AsyncImage.kt:152)");
            }
            aa9a0.XbU7b xbU7bRjljd6i = hz7t3r41.Lx1jI.rjljd6i(rfq3aa10.aXYSYCVY(), lx1jI, sFMiYaMK94T, (i13 >> 15) & 112);
            hz7t3r41.Lx1jI.mTWLV(xbU7bRjljd6i);
            int i16 = i14;
            androidx.compose.ui.JQAVH jqavhIvfTYNl = jqavh.ivfTYNl(new ContentPainterElement(xbU7bRjljd6i, rfq3aa10.eszJ2B0a(), rfq3aa10.eLbhX59K(), function3, function4, i16, rfq3aa11, lx1jI, f11, cpUzy2, z10, hz7t3r41.Lx1jI.osx7Pl0E(sFMiYaMK94T, 0), str2, null));
            UvR31Td uvR31TdZDWsfFRp = hz7t3r41.Lx1jI.zDWsfFRp();
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl);
            RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdZDWsfFRp, mY3jR.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: coil3.compose.MY3jR
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AAnYcst.zDWsfFRp(rfq3aa8, str, jqavh, function1, function2, rfq3aa9, lx1jI, f10, cpUzy, i10, z10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void eLbhX59K(Object obj, String str, coil3.NUIvmoc nUIvmoc, androidx.compose.ui.JQAVH jqavh, Function1 function1, Function1 function2, androidx.compose.ui.RFQ3AA8 rfq3aa8, androidx.compose.ui.layout.Lx1jI lx1jI, float f10, CpUzy cpUzy, int i10, boolean z10, androidx.compose.runtime.SFMiYa sFMiYa, int i11, int i12, int i13) {
        androidx.compose.ui.JQAVH jqavh2 = (i13 & 8) != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh;
        Function1 function1EszJ2B0a = (i13 & 16) != 0 ? N1vNRFSd.c7YX1WU9.eszJ2B0a() : function1;
        Function1 function3 = (i13 & 32) != 0 ? null : function2;
        androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl = (i13 & 64) != 0 ? androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl() : rfq3aa8;
        androidx.compose.ui.layout.Lx1jI lx1jIIvfTYNl = (i13 & 128) != 0 ? androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl() : lx1jI;
        float f11 = (i13 & 256) != 0 ? 1.0f : f10;
        CpUzy cpUzy2 = (i13 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : cpUzy;
        int iAXYSYCVY = (i13 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? androidx.compose.ui.graphics.drawscope.XbU7b.osx7Pl0E.aXYSYCVY() : i10;
        boolean z11 = (i13 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? true : z10;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(40041566, i11, i12, "coil3.compose.AsyncImage (AsyncImage.kt:125)");
        }
        int i14 = i11 >> 3;
        aXYSYCVY(new hz7t3r41.RFQ3AA8(obj, (RFQ3AA8) sFMiYa.gA0EO(U080F.eLbhX59K()), nUIvmoc), str, jqavh2, function1EszJ2B0a, function3, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, iAXYSYCVY, z11, sFMiYa, (i11 & 112) | (i14 & 896) | (i14 & 7168) | (57344 & i14) | (458752 & i14) | (3670016 & i14) | (29360128 & i14) | (i14 & 234881024) | ((i12 << 27) & 1879048192), (i12 >> 3) & 14);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
    }

    public static final Unit zDWsfFRp(hz7t3r41.RFQ3AA8 rfq3aa8, String str, androidx.compose.ui.JQAVH jqavh, Function1 function1, Function1 function2, androidx.compose.ui.RFQ3AA8 rfq3aa9, androidx.compose.ui.layout.Lx1jI lx1jI, float f10, CpUzy cpUzy, int i10, boolean z10, int i11, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
        aXYSYCVY(rfq3aa8, str, jqavh, function1, function2, rfq3aa9, lx1jI, f10, cpUzy, i10, z10, sFMiYa, FOuNY.eszJ2B0a(i11 | 1), FOuNY.eszJ2B0a(i12));
        return Unit.INSTANCE;
    }
}
