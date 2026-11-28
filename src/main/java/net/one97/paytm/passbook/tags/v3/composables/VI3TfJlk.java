package net.one97.paytm.passbook.tags.v3.composables;

import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.platform.S9Hj6Bxi;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class VI3TfJlk {
    public static final Unit dUI84(String str, int i10, androidx.compose.ui.JQAVH jqavh, Function0 function0, Function0 function1, int i11, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
        ivfTYNl(str, i10, jqavh, function0, function1, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i11 | 1), i12);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:102:0x020d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0283  */
    /* JADX WARN: Code duplicated, block: B:106:0x0285  */
    /* JADX WARN: Code duplicated, block: B:109:0x028c  */
    /* JADX WARN: Code duplicated, block: B:110:0x028e  */
    /* JADX WARN: Code duplicated, block: B:113:0x0296  */
    /* JADX WARN: Code duplicated, block: B:115:0x029e  */
    /* JADX WARN: Code duplicated, block: B:118:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:121:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0068  */
    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0079  */
    /* JADX WARN: Code duplicated, block: B:43:0x007c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0083  */
    /* JADX WARN: Code duplicated, block: B:49:0x0087  */
    /* JADX WARN: Code duplicated, block: B:51:0x008b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0091  */
    /* JADX WARN: Code duplicated, block: B:54:0x0094  */
    /* JADX WARN: Code duplicated, block: B:58:0x009e  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:81:0x0149  */
    /* JADX WARN: Code duplicated, block: B:84:0x0155  */
    /* JADX WARN: Code duplicated, block: B:85:0x0159  */
    /* JADX WARN: Code duplicated, block: B:88:0x0178  */
    /* JADX WARN: Code duplicated, block: B:90:0x0186  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:96:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:97:0x01e0  */
    public static final void ivfTYNl(final String str, final int i10, androidx.compose.ui.JQAVH jqavh, Function0 function0, final Function0 onCreateNewTag, androidx.compose.runtime.SFMiYa sFMiYa, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.JQAVH jqavh2;
        int i14;
        Function0 function1;
        int i15;
        int i16;
        int i17;
        final androidx.compose.ui.JQAVH jqavh3;
        String str2;
        boolean z10;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        final Function0 function2;
        boolean z11;
        boolean z12;
        boolean z13;
        Object objSgXstV;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(onCreateNewTag, "onCreateNewTag");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1329484661);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (sFMiYaMK94T.mTWLV(str) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else if ((i11 & 48) == 0) {
            i13 |= sFMiYaMK94T.n84TFkA9(i10) ? 32 : 16;
        }
        int i18 = i12 & 4;
        if (i18 == 0) {
            if ((i11 & 384) == 0) {
                jqavh2 = jqavh;
                i13 |= sFMiYaMK94T.mTWLV(jqavh2) ? 256 : 128;
            }
            i14 = i12 & 8;
            if (i14 != 0) {
                if ((i11 & 3072) == 0) {
                    function1 = function0;
                    if (sFMiYaMK94T.aNB31q(function1)) {
                        i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i13 |= i15;
                }
                if ((i12 & 16) != 0) {
                    i13 |= 24576;
                } else if ((i11 & 24576) == 0) {
                    if (sFMiYaMK94T.aNB31q(onCreateNewTag)) {
                        i16 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i16 = 8192;
                    }
                    i13 |= i16;
                }
                i17 = i13;
                if ((i17 & 9363) == 9362 || !sFMiYaMK94T.aXYSYCVY()) {
                    if (i18 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i14 != 0) {
                        function1 = null;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1329484661, i17, -1, "net.one97.paytm.passbook.tags.v3.composables.CreateNewTagNudge (CreateNewTagNudge.kt:41)");
                    }
                    Wc.MY3jR mY3jR = (Wc.MY3jR) sFMiYaMK94T.gA0EO(Xc.XbU7b.uTIfLNK0());
                    if (str == null) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (StringsKt.trim((CharSequence) str2).toString().length() >= i10) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = mY3jR2.rjljd6i();
                    float f10 = 12;
                    boolean z14 = z10;
                    androidx.compose.ui.JQAVH jqavhQLLw0g = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(S9Hj6Bxi.eszJ2B0a(jqavh3, "net.one97.paytm:id/select-tag-add-container"), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 1, null), yse280u.AAnYcst.eszJ2B0a(net.one97.paytm.passbook.v2.util.JQAVH.eLbhX59K(Kc.AAnYcst.backgroundOffset1Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10));
                    androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYaMK94T, 48);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR3.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                    function2AXYSYCVY = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                    androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR4, 1.0f, false, 2, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl);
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
                    sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
                    function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    function2 = function1;
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_didn_t_find_the_right_tag, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(mY3jR4, "net.one97.paytm:id/select-tag-didnt-find-right-tag"), mY3jR.gbFHS2(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).zDWsfFRp(), sFMiYaMK94T, 48, 0, 65528);
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.rJCQt16(680845685);
                    if ((i17 & 7168) == 2048) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if ((i17 & 57344) == 16384) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = z12 | z11;
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z13 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.Bv3FS
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return VI3TfJlk.osx7Pl0E(function2, onCreateNewTag);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    oZ7qYn(z14, (Function0) objSgXstV, sFMiYaMK94T, 0);
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                } else {
                    sFMiYaMK94T.qLLw0g();
                    jqavh3 = jqavh2;
                    function2 = function1;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.tags.v3.composables.VVpVRy
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VI3TfJlk.dUI84(str, i10, jqavh3, function2, onCreateNewTag, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 3072;
            function1 = function0;
            if ((i12 & 16) != 0) {
                i13 |= 24576;
            } else if ((i11 & 24576) == 0) {
                if (sFMiYaMK94T.aNB31q(onCreateNewTag)) {
                    i16 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i16 = 8192;
                }
                i13 |= i16;
            }
            i17 = i13;
            if ((i17 & 9363) == 9362) {
                if (i18 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i14 != 0) {
                    function1 = null;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1329484661, i17, -1, "net.one97.paytm.passbook.tags.v3.composables.CreateNewTagNudge (CreateNewTagNudge.kt:41)");
                }
                Wc.MY3jR mY3jR5 = (Wc.MY3jR) sFMiYaMK94T.gA0EO(Xc.XbU7b.uTIfLNK0());
                if (str == null) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                if (StringsKt.trim((CharSequence) str2).toString().length() >= i10) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR6 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i2 = mY3jR6.rjljd6i();
                float f11 = 12;
                boolean z15 = z10;
                androidx.compose.ui.JQAVH jqavhQLLw0g2 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(S9Hj6Bxi.eszJ2B0a(jqavh3, "net.one97.paytm:id/select-tag-add-container"), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), 1, null), yse280u.AAnYcst.eszJ2B0a(net.one97.paytm.passbook.v2.util.JQAVH.eLbhX59K(Kc.AAnYcst.backgroundOffset1Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f11))), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f11));
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd2.dUI84(), interfaceC0503RFQ3AA8Rjljd6i2, sFMiYaMK94T, 48);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g2);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR7 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR7.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY2, mY3jR7.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR7.dUI84());
                function2AXYSYCVY = mY3jR7.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR7.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU2 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                androidx.compose.ui.JQAVH.MY3jR mY3jR8 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhIvfTYNl2 = androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU2, mY3jR8, 1.0f, false, 2, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd2.oZ7qYn(), mY3jR6.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl2);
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
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a2, mY3jR7.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp4, mY3jR7.dUI84());
                function2AXYSYCVY2 = mY3jR7.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E4, mY3jR7.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                function2 = function1;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_didn_t_find_the_right_tag, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(mY3jR8, "net.one97.paytm:id/select-tag-didnt-find-right-tag"), mY3jR5.gbFHS2(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).zDWsfFRp(), sFMiYaMK94T, 48, 0, 65528);
                sFMiYaMK94T = sFMiYaMK94T;
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.rJCQt16(680845685);
                if ((i17 & 7168) == 2048) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if ((i17 & 57344) == 16384) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z12 | z11;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z13) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.Bv3FS
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VI3TfJlk.osx7Pl0E(function2, onCreateNewTag);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.Bv3FS
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VI3TfJlk.osx7Pl0E(function2, onCreateNewTag);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                oZ7qYn(z15, (Function0) objSgXstV, sFMiYaMK94T, 0);
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                if (i18 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i14 != 0) {
                    function1 = null;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1329484661, i17, -1, "net.one97.paytm.passbook.tags.v3.composables.CreateNewTagNudge (CreateNewTagNudge.kt:41)");
                }
                Wc.MY3jR mY3jR9 = (Wc.MY3jR) sFMiYaMK94T.gA0EO(Xc.XbU7b.uTIfLNK0());
                if (str == null) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                if (StringsKt.trim((CharSequence) str2).toString().length() >= i10) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR10 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i3 = mY3jR10.rjljd6i();
                float f12 = 12;
                boolean z16 = z10;
                androidx.compose.ui.JQAVH jqavhQLLw0g3 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(S9Hj6Bxi.eszJ2B0a(jqavh3, "net.one97.paytm:id/select-tag-add-container"), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f12), 1, null), yse280u.AAnYcst.eszJ2B0a(net.one97.paytm.passbook.v2.util.JQAVH.eLbhX59K(Kc.AAnYcst.backgroundOffset1Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f12))), fxz8mb.GU39Hcg.qLLw0g(f12), fxz8mb.GU39Hcg.qLLw0g(f12));
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd3 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd3.dUI84(), interfaceC0503RFQ3AA8Rjljd6i3, sFMiYaMK94T, 48);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g3);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR11.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY3, mY3jR11.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR11.dUI84());
                function2AXYSYCVY = mY3jR11.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR11.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU3 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                androidx.compose.ui.JQAVH.MY3jR mY3jR12 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhIvfTYNl3 = androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU3, mY3jR12, 1.0f, false, 2, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd3.oZ7qYn(), mY3jR10.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl3);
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
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a3, mY3jR11.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp6, mY3jR11.dUI84());
                function2AXYSYCVY2 = mY3jR11.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E6, mY3jR11.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                function2 = function1;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_didn_t_find_the_right_tag, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(mY3jR12, "net.one97.paytm:id/select-tag-didnt-find-right-tag"), mY3jR9.gbFHS2(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).zDWsfFRp(), sFMiYaMK94T, 48, 0, 65528);
                sFMiYaMK94T = sFMiYaMK94T;
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.rJCQt16(680845685);
                if ((i17 & 7168) == 2048) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if ((i17 & 57344) == 16384) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z12 | z11;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z13) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.Bv3FS
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VI3TfJlk.osx7Pl0E(function2, onCreateNewTag);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.Bv3FS
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VI3TfJlk.osx7Pl0E(function2, onCreateNewTag);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                oZ7qYn(z16, (Function0) objSgXstV, sFMiYaMK94T, 0);
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.tags.v3.composables.VVpVRy
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VI3TfJlk.dUI84(str, i10, jqavh3, function2, onCreateNewTag, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 384;
        jqavh2 = jqavh;
        i14 = i12 & 8;
        if (i14 != 0) {
            if ((i11 & 3072) == 0) {
                function1 = function0;
                if (sFMiYaMK94T.aNB31q(function1)) {
                    i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i13 |= i15;
            }
            if ((i12 & 16) != 0) {
                i13 |= 24576;
            } else if ((i11 & 24576) == 0) {
                if (sFMiYaMK94T.aNB31q(onCreateNewTag)) {
                    i16 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i16 = 8192;
                }
                i13 |= i16;
            }
            i17 = i13;
            if ((i17 & 9363) == 9362) {
                if (i18 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i14 != 0) {
                    function1 = null;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1329484661, i17, -1, "net.one97.paytm.passbook.tags.v3.composables.CreateNewTagNudge (CreateNewTagNudge.kt:41)");
                }
                Wc.MY3jR mY3jR13 = (Wc.MY3jR) sFMiYaMK94T.gA0EO(Xc.XbU7b.uTIfLNK0());
                if (str == null) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                if (StringsKt.trim((CharSequence) str2).toString().length() >= i10) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR14 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i4 = mY3jR14.rjljd6i();
                float f13 = 12;
                boolean z17 = z10;
                androidx.compose.ui.JQAVH jqavhQLLw0g4 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(S9Hj6Bxi.eszJ2B0a(jqavh3, "net.one97.paytm:id/select-tag-add-container"), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f13), 1, null), yse280u.AAnYcst.eszJ2B0a(net.one97.paytm.passbook.v2.util.JQAVH.eLbhX59K(Kc.AAnYcst.backgroundOffset1Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f13))), fxz8mb.GU39Hcg.qLLw0g(f13), fxz8mb.GU39Hcg.qLLw0g(f13));
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd4 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY4 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd4.dUI84(), interfaceC0503RFQ3AA8Rjljd6i4, sFMiYaMK94T, 48);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g4);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR15 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR15.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY4, mY3jR15.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR15.dUI84());
                function2AXYSYCVY = mY3jR15.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E7, mY3jR15.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU4 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                androidx.compose.ui.JQAVH.MY3jR mY3jR16 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhIvfTYNl4 = androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU4, mY3jR16, 1.0f, false, 2, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a4 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd4.oZ7qYn(), mY3jR14.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp8 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl4);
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
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a4, mY3jR15.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp8, mY3jR15.dUI84());
                function2AXYSYCVY2 = mY3jR15.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E8, mY3jR15.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt9 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                function2 = function1;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_didn_t_find_the_right_tag, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(mY3jR16, "net.one97.paytm:id/select-tag-didnt-find-right-tag"), mY3jR13.gbFHS2(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).zDWsfFRp(), sFMiYaMK94T, 48, 0, 65528);
                sFMiYaMK94T = sFMiYaMK94T;
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.rJCQt16(680845685);
                if ((i17 & 7168) == 2048) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if ((i17 & 57344) == 16384) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z12 | z11;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z13) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.Bv3FS
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VI3TfJlk.osx7Pl0E(function2, onCreateNewTag);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.Bv3FS
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VI3TfJlk.osx7Pl0E(function2, onCreateNewTag);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                oZ7qYn(z17, (Function0) objSgXstV, sFMiYaMK94T, 0);
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                if (i18 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i14 != 0) {
                    function1 = null;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1329484661, i17, -1, "net.one97.paytm.passbook.tags.v3.composables.CreateNewTagNudge (CreateNewTagNudge.kt:41)");
                }
                Wc.MY3jR mY3jR17 = (Wc.MY3jR) sFMiYaMK94T.gA0EO(Xc.XbU7b.uTIfLNK0());
                if (str == null) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                if (StringsKt.trim((CharSequence) str2).toString().length() >= i10) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR18 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i5 = mY3jR18.rjljd6i();
                float f14 = 12;
                boolean z18 = z10;
                androidx.compose.ui.JQAVH jqavhQLLw0g5 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(S9Hj6Bxi.eszJ2B0a(jqavh3, "net.one97.paytm:id/select-tag-add-container"), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f14), 1, null), yse280u.AAnYcst.eszJ2B0a(net.one97.paytm.passbook.v2.util.JQAVH.eLbhX59K(Kc.AAnYcst.backgroundOffset1Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f14))), fxz8mb.GU39Hcg.qLLw0g(f14), fxz8mb.GU39Hcg.qLLw0g(f14));
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd5 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY5 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd5.dUI84(), interfaceC0503RFQ3AA8Rjljd6i5, sFMiYaMK94T, 48);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp9 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g5);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR19 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR19.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY5, mY3jR19.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp9, mY3jR19.dUI84());
                function2AXYSYCVY = mY3jR19.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E9, mY3jR19.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU5 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                androidx.compose.ui.JQAVH.MY3jR mY3jR110 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhIvfTYNl5 = androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU5, mY3jR110, 1.0f, false, 2, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a5 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd5.oZ7qYn(), mY3jR18.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp10 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl5);
                function0EszJ2B0a2 = mY3jR19.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a5, mY3jR19.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp10, mY3jR19.dUI84());
                function2AXYSYCVY2 = mY3jR19.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E10, mY3jR19.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt10 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                function2 = function1;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_didn_t_find_the_right_tag, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(mY3jR110, "net.one97.paytm:id/select-tag-didnt-find-right-tag"), mY3jR17.gbFHS2(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).zDWsfFRp(), sFMiYaMK94T, 48, 0, 65528);
                sFMiYaMK94T = sFMiYaMK94T;
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.rJCQt16(680845685);
                if ((i17 & 7168) == 2048) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if ((i17 & 57344) == 16384) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z12 | z11;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z13) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.Bv3FS
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VI3TfJlk.osx7Pl0E(function2, onCreateNewTag);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.Bv3FS
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VI3TfJlk.osx7Pl0E(function2, onCreateNewTag);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                oZ7qYn(z18, (Function0) objSgXstV, sFMiYaMK94T, 0);
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.tags.v3.composables.VVpVRy
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VI3TfJlk.dUI84(str, i10, jqavh3, function2, onCreateNewTag, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 3072;
        function1 = function0;
        if ((i12 & 16) != 0) {
            i13 |= 24576;
        } else if ((i11 & 24576) == 0) {
            if (sFMiYaMK94T.aNB31q(onCreateNewTag)) {
                i16 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
            } else {
                i16 = 8192;
            }
            i13 |= i16;
        }
        i17 = i13;
        if ((i17 & 9363) == 9362) {
            if (i18 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i14 != 0) {
                function1 = null;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1329484661, i17, -1, "net.one97.paytm.passbook.tags.v3.composables.CreateNewTagNudge (CreateNewTagNudge.kt:41)");
            }
            Wc.MY3jR mY3jR111 = (Wc.MY3jR) sFMiYaMK94T.gA0EO(Xc.XbU7b.uTIfLNK0());
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            if (StringsKt.trim((CharSequence) str2).toString().length() >= i10) {
                z10 = true;
            } else {
                z10 = false;
            }
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR112 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i6 = mY3jR112.rjljd6i();
            float f15 = 12;
            boolean z19 = z10;
            androidx.compose.ui.JQAVH jqavhQLLw0g6 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(S9Hj6Bxi.eszJ2B0a(jqavh3, "net.one97.paytm:id/select-tag-add-container"), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f15), 1, null), yse280u.AAnYcst.eszJ2B0a(net.one97.paytm.passbook.v2.util.JQAVH.eLbhX59K(Kc.AAnYcst.backgroundOffset1Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f15))), fxz8mb.GU39Hcg.qLLw0g(f15), fxz8mb.GU39Hcg.qLLw0g(f15));
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd6 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY6 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd6.dUI84(), interfaceC0503RFQ3AA8Rjljd6i6, sFMiYaMK94T, 48);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E11 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g6);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR113 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR113.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY6, mY3jR113.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp11, mY3jR113.dUI84());
            function2AXYSYCVY = mY3jR113.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11, mY3jR113.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU6 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            androidx.compose.ui.JQAVH.MY3jR mY3jR114 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhIvfTYNl6 = androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU6, mY3jR114, 1.0f, false, 2, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a6 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd6.oZ7qYn(), mY3jR112.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp12 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E12 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl6);
            function0EszJ2B0a2 = mY3jR113.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a6, mY3jR113.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp12, mY3jR113.dUI84());
            function2AXYSYCVY2 = mY3jR113.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E12, mY3jR113.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt11 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            function2 = function1;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_didn_t_find_the_right_tag, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(mY3jR114, "net.one97.paytm:id/select-tag-didnt-find-right-tag"), mY3jR111.gbFHS2(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).zDWsfFRp(), sFMiYaMK94T, 48, 0, 65528);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.rJCQt16(680845685);
            if ((i17 & 7168) == 2048) {
                z11 = true;
            } else {
                z11 = false;
            }
            if ((i17 & 57344) == 16384) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = z12 | z11;
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z13) {
                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.Bv3FS
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VI3TfJlk.osx7Pl0E(function2, onCreateNewTag);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.Bv3FS
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VI3TfJlk.osx7Pl0E(function2, onCreateNewTag);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            oZ7qYn(z19, (Function0) objSgXstV, sFMiYaMK94T, 0);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        } else {
            if (i18 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i14 != 0) {
                function1 = null;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1329484661, i17, -1, "net.one97.paytm.passbook.tags.v3.composables.CreateNewTagNudge (CreateNewTagNudge.kt:41)");
            }
            Wc.MY3jR mY3jR115 = (Wc.MY3jR) sFMiYaMK94T.gA0EO(Xc.XbU7b.uTIfLNK0());
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            if (StringsKt.trim((CharSequence) str2).toString().length() >= i10) {
                z10 = true;
            } else {
                z10 = false;
            }
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR116 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i7 = mY3jR116.rjljd6i();
            float f16 = 12;
            boolean z110 = z10;
            androidx.compose.ui.JQAVH jqavhQLLw0g7 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(S9Hj6Bxi.eszJ2B0a(jqavh3, "net.one97.paytm:id/select-tag-add-container"), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f16), 1, null), yse280u.AAnYcst.eszJ2B0a(net.one97.paytm.passbook.v2.util.JQAVH.eLbhX59K(Kc.AAnYcst.backgroundOffset1Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f16))), fxz8mb.GU39Hcg.qLLw0g(f16), fxz8mb.GU39Hcg.qLLw0g(f16));
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd7 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY7 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd7.dUI84(), interfaceC0503RFQ3AA8Rjljd6i7, sFMiYaMK94T, 48);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp13 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E13 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g7);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR117 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR117.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY7, mY3jR117.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp13, mY3jR117.dUI84());
            function2AXYSYCVY = mY3jR117.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E13, mY3jR117.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU7 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            androidx.compose.ui.JQAVH.MY3jR mY3jR118 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhIvfTYNl7 = androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU7, mY3jR118, 1.0f, false, 2, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a7 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd7.oZ7qYn(), mY3jR116.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp14 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E14 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl7);
            function0EszJ2B0a2 = mY3jR117.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a7, mY3jR117.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp14, mY3jR117.dUI84());
            function2AXYSYCVY2 = mY3jR117.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E14, mY3jR117.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt12 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            function2 = function1;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_didn_t_find_the_right_tag, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(mY3jR118, "net.one97.paytm:id/select-tag-didnt-find-right-tag"), mY3jR115.gbFHS2(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).zDWsfFRp(), sFMiYaMK94T, 48, 0, 65528);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.rJCQt16(680845685);
            if ((i17 & 7168) == 2048) {
                z11 = true;
            } else {
                z11 = false;
            }
            if ((i17 & 57344) == 16384) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = z12 | z11;
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z13) {
                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.Bv3FS
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VI3TfJlk.osx7Pl0E(function2, onCreateNewTag);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.Bv3FS
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VI3TfJlk.osx7Pl0E(function2, onCreateNewTag);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            oZ7qYn(z110, (Function0) objSgXstV, sFMiYaMK94T, 0);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.tags.v3.composables.VVpVRy
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VI3TfJlk.dUI84(str, i10, jqavh3, function2, onCreateNewTag, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void oZ7qYn(final boolean z10, final Function0 function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        long jEszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(2009389450);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.rtsRj(z10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function0) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2009389450, i11, -1, "net.one97.paytm.passbook.tags.v3.composables.CreateNewTagNudgeButton (CreateNewTagNudge.kt:76)");
            }
            sFMiYaMK94T.rJCQt16(1016559406);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.foundation.interaction.VVpVRy vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            Wc.MY3jR mY3jR2 = (Wc.MY3jR) sFMiYaMK94T.gA0EO(Xc.XbU7b.uTIfLNK0());
            long jZDWsfFRp = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.borderPrimaryStrong, sFMiYaMK94T, 0);
            if (z10) {
                sFMiYaMK94T.rJCQt16(1448744984);
                jEszJ2B0a = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.backgroundNeutralInverse, sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(1448818702);
                jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(net.one97.paytm.passbook.v2.util.JQAVH.eLbhX59K(Kc.AAnYcst.backgroundOffset2Strong, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            }
            long j10 = jEszJ2B0a;
            sFMiYaMK94T.rJCQt16(1016571580);
            long jZDWsfFRp2 = z10 ? net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textPrimaryStrong, sFMiYaMK94T, 0) : mY3jR2.supclA();
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f10 = 40;
            androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.GU39Hcg.ivfTYNl(S9Hj6Bxi.eszJ2B0a(mY3jR3, "net.one97.paytm:id/select-tag-create-new-button"), androidx.compose.foundation.Lx1jI.eszJ2B0a(fxz8mb.GU39Hcg.qLLw0g(1), jZDWsfFRp), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), j10, r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10)));
            sFMiYaMK94T.rJCQt16(1016586484);
            boolean z11 = (i11 & 112) == 32;
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z11 || objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.SFMiYa
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VI3TfJlk.rjljd6i(function0);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhQLLw0g = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhELbhX59K, vVpVRy, null, z10, null, null, (Function0) objSgXstV2, 24, null), fxz8mb.GU39Hcg.qLLw0g(12), fxz8mb.GU39Hcg.qLLw0g(10));
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR4.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR4.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR4.dUI84());
            Function2 function2AXYSYCVY = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR4.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(ku.XbU7b.ANY_NON_NULL_MARKER, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo(), jZDWsfFRp2, fxz8mb.XR9Xco.rjljd6i(14), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), sFMiYa2, 6, 0, 65534);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(6)), sFMiYa2, 6);
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_create_new_tag, sFMiYa2, 0), S9Hj6Bxi.eszJ2B0a(mY3jR3, "net.one97.paytm:id/select-tag-create-new-button-text"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo(), jZDWsfFRp2, fxz8mb.XR9Xco.rjljd6i(14), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), sFMiYa2, 48, 0, 65532);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.tags.v3.composables.U080F
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VI3TfJlk.zPJpxWz(z10, function0, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit osx7Pl0E(Function0 function0, Function0 function1) {
        if (function0 != null) {
            function0.invoke();
        }
        function1.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit rjljd6i(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit zPJpxWz(boolean z10, Function0 function0, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        oZ7qYn(z10, function0, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }
}
