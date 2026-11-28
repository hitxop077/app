package net.one97.paytm.passbook.consolidatedtags.presentation.component;

import androidx.compose.foundation.layout.BcXKTU;
import androidx.compose.foundation.layout.CPitRVD;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.VaiTyLF;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.material.HTDmd;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.CpUzy;
import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class H8UuVVi {
    public static final Unit jAM6dcNA(List list, boolean z10, Function2 function2, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        mTWLV(list, z10, function2, jqavh, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0094  */
    /* JADX WARN: Code duplicated, block: B:55:0x009d  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00de  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:65:0x0103  */
    /* JADX WARN: Code duplicated, block: B:67:0x0111  */
    /* JADX WARN: Code duplicated, block: B:71:0x013c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0144  */
    /* JADX WARN: Code duplicated, block: B:76:0x0153  */
    /* JADX WARN: Code duplicated, block: B:77:0x0156  */
    /* JADX WARN: Code duplicated, block: B:80:0x0167  */
    /* JADX WARN: Code duplicated, block: B:82:0x016f  */
    /* JADX WARN: Code duplicated, block: B:85:0x017e  */
    /* JADX WARN: Code duplicated, block: B:87:0x018b  */
    /* JADX WARN: Code duplicated, block: B:91:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    public static final void mTWLV(final List rows, final boolean z10, final Function2 onRowClick, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        final int i13;
        final net.one97.paytm.passbook.consolidatedtags.domain.usecase.LNd998w lNd998w;
        boolean z11;
        boolean zN84TFkA9;
        Object objSgXstV;
        Function0 function0;
        final androidx.compose.ui.JQAVH jqavh3;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(rows, "rows");
        Intrinsics.checkNotNullParameter(onRowClick, "onRowClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-424708328);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(rows) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z10) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onRowClick) ? 256 : 128;
        }
        int i14 = i11 & 8;
        if (i14 == 0) {
            if ((i10 & 3072) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
            }
            if ((i12 & 1171) == 1170 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i14 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-424708328, i12, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.SpendLegendList (SpendLegendList.kt:44)");
                }
                androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                function2AXYSYCVY = mY3jR.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(1553658625);
                i13 = 0;
                for (Object obj : rows) {
                    int i15 = i13 + 1;
                    if (i13 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    lNd998w = (net.one97.paytm.passbook.consolidatedtags.domain.usecase.LNd998w) obj;
                    sFMiYaMK94T.rJCQt16(154380810);
                    if ((i12 & 896) == 256) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zN84TFkA9 = z11 | sFMiYaMK94T.n84TFkA9(i13) | sFMiYaMK94T.mTWLV(lNd998w);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (zN84TFkA9 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.Gyx10a
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return H8UuVVi.rJCQt16(onRowClick, i13, lNd998w);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    function0 = (Function0) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    if (z10) {
                        sFMiYaMK94T.rJCQt16(154382568);
                        uTIfLNK0(lNd998w, function0, sFMiYaMK94T, 0);
                    } else {
                        sFMiYaMK94T.rJCQt16(154383528);
                        zPJpxWz(lNd998w, function0, sFMiYaMK94T, 0);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    i13 = i15;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                sFMiYaMK94T.qLLw0g();
            }
            jqavh3 = jqavh2;
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.NUIvmoc
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return H8UuVVi.jAM6dcNA(rows, z10, onRowClick, jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i12 |= 3072;
        jqavh2 = jqavh;
        if ((i12 & 1171) == 1170) {
            if (i14 != 0) {
                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-424708328, i12, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.SpendLegendList (SpendLegendList.kt:44)");
            }
            androidx.compose.ui.JQAVH jqavhOZ7qYn2 = Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn2);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR2.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR2.dUI84());
            function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(1553658625);
            i13 = 0;
            while (r0.hasNext()) {
                int i16 = i13 + 1;
                if (i13 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                lNd998w = (net.one97.paytm.passbook.consolidatedtags.domain.usecase.LNd998w) obj;
                sFMiYaMK94T.rJCQt16(154380810);
                if ((i12 & 896) == 256) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zN84TFkA9 = z11 | sFMiYaMK94T.n84TFkA9(i13) | sFMiYaMK94T.mTWLV(lNd998w);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (zN84TFkA9) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.Gyx10a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return H8UuVVi.rJCQt16(onRowClick, i13, lNd998w);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.Gyx10a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return H8UuVVi.rJCQt16(onRowClick, i13, lNd998w);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                function0 = (Function0) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                if (z10) {
                    sFMiYaMK94T.rJCQt16(154382568);
                    uTIfLNK0(lNd998w, function0, sFMiYaMK94T, 0);
                } else {
                    sFMiYaMK94T.rJCQt16(154383528);
                    zPJpxWz(lNd998w, function0, sFMiYaMK94T, 0);
                }
                sFMiYaMK94T.uYRSwDm();
                i13 = i16;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        } else {
            if (i14 != 0) {
                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-424708328, i12, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.SpendLegendList (SpendLegendList.kt:44)");
            }
            androidx.compose.ui.JQAVH jqavhOZ7qYn3 = Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn3);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
            function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(1553658625);
            i13 = 0;
            while (r0.hasNext()) {
                int i17 = i13 + 1;
                if (i13 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                lNd998w = (net.one97.paytm.passbook.consolidatedtags.domain.usecase.LNd998w) obj;
                sFMiYaMK94T.rJCQt16(154380810);
                if ((i12 & 896) == 256) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zN84TFkA9 = z11 | sFMiYaMK94T.n84TFkA9(i13) | sFMiYaMK94T.mTWLV(lNd998w);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (zN84TFkA9) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.Gyx10a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return H8UuVVi.rJCQt16(onRowClick, i13, lNd998w);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.Gyx10a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return H8UuVVi.rJCQt16(onRowClick, i13, lNd998w);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                function0 = (Function0) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                if (z10) {
                    sFMiYaMK94T.rJCQt16(154382568);
                    uTIfLNK0(lNd998w, function0, sFMiYaMK94T, 0);
                } else {
                    sFMiYaMK94T.rJCQt16(154383528);
                    zPJpxWz(lNd998w, function0, sFMiYaMK94T, 0);
                }
                sFMiYaMK94T.uYRSwDm();
                i13 = i17;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        jqavh3 = jqavh2;
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.NUIvmoc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return H8UuVVi.jAM6dcNA(rows, z10, onRowClick, jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public static final void oZ7qYn(final net.one97.paytm.passbook.consolidatedtags.domain.usecase.LNd998w lNd998w, final boolean z10, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1565827250);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(lNd998w) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.rtsRj(z10) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1565827250, i11, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.AmountWithChevron (SpendLegendList.kt:131)");
            }
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYaMK94T, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
            HTDmd.aXYSYCVY(AfGFIA.c1pvtY(lNd998w.eszJ2B0a()), null, rtsRj(lNd998w, sFMiYaMK94T, i11 & 14), fxz8mb.XR9Xco.rjljd6i(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 3072, 0, 131058);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.rJCQt16(935367198);
            if (z10) {
                androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(net.one97.paytm.passbook.SFMiYa.chevron_right, sFMiYaMK94T, 0), null, Wg91SLQ.jAM6dcNA(Db8eU7XV.uYRSwDm(mY3jR, fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 0.0f, 0.0f, 14, null), fxz8mb.GU39Hcg.qLLw0g(16)), null, null, 0.0f, CpUzy.MY3jR.aXYSYCVY(CpUzy.aXYSYCVY, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralMedium, sFMiYaMK94T, 0), 0, 2, null), sFMiYaMK94T, 432, 56);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.XR9Xco
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return H8UuVVi.rjljd6i(lNd998w, z10, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit q1ORKN(net.one97.paytm.passbook.consolidatedtags.domain.usecase.LNd998w lNd998w, Function0 function0, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        zPJpxWz(lNd998w, function0, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit qLLw0g(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit rJCQt16(Function2 function2, int i10, net.one97.paytm.passbook.consolidatedtags.domain.usecase.LNd998w lNd998w) {
        function2.invoke(Integer.valueOf(i10), lNd998w);
        return Unit.INSTANCE;
    }

    public static final Unit rjljd6i(net.one97.paytm.passbook.consolidatedtags.domain.usecase.LNd998w lNd998w, boolean z10, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        oZ7qYn(lNd998w, z10, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final long rtsRj(net.one97.paytm.passbook.consolidatedtags.domain.usecase.LNd998w lNd998w, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(710860675);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(710860675, i10, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.amountColor (SpendLegendList.kt:152)");
        }
        long jZDWsfFRp = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(lNd998w.eLbhX59K() == net.one97.paytm.passbook.consolidatedtags.domain.usecase.RFQ3AA8.SPENT ? net.one97.paytm.passbook.Bv3FS.textNeutralStrong : net.one97.paytm.passbook.Bv3FS.textPositiveStrong, sFMiYa, 0);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return jZDWsfFRp;
    }

    public static final void uTIfLNK0(final net.one97.paytm.passbook.consolidatedtags.domain.usecase.LNd998w lNd998w, final Function0 function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1943353538);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(lNd998w) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function0) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1943353538, i11, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.Option2Row (SpendLegendList.kt:94)");
            }
            boolean z10 = lNd998w.eLbhX59K() != net.one97.paytm.passbook.consolidatedtags.domain.usecase.RFQ3AA8.SPENT;
            r11p5ikb.W7Cnq5 w7Cnq5IvfTYNl = r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(12));
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Db8eU7XV.q1ORKN(Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 1, null), w7Cnq5IvfTYNl);
            sFMiYaMK94T.rJCQt16(-1612738806);
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = z10 ? androidx.compose.foundation.GU39Hcg.osx7Pl0E(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(1), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.borderNeutralWeak, sFMiYaMK94T, 0), w7Cnq5IvfTYNl) : androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR, VI3TfJlk.eszJ2B0a.aXYSYCVY(lNd998w.zDWsfFRp()), null, 2, null);
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhIvfTYNl = jqavhEszJ2B0a.ivfTYNl(jqavhOsx7Pl0E);
            sFMiYaMK94T.rJCQt16(-1612727053);
            sFMiYaMK94T.rJCQt16(-1612726044);
            boolean z11 = (i11 & 112) == 32;
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z11 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.O5Z56VT6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return H8UuVVi.uYRSwDm(function0);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.SFMiYa.zDWsfFRp(mY3jR, false, null, null, (Function0) objSgXstV, 7, null);
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(jqavhIvfTYNl.ivfTYNl(jqavhZDWsfFRp), fxz8mb.GU39Hcg.qLLw0g(16), fxz8mb.GU39Hcg.qLLw0g(14));
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.ivfTYNl(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 54);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
            HTDmd.aXYSYCVY(lNd998w.ivfTYNl(), CPitRVD.ivfTYNl(BcXKTU.eszJ2B0a, mY3jR, 1.0f, false, 2, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 3072, 0, 131056);
            sFMiYaMK94T = sFMiYaMK94T;
            oZ7qYn(lNd998w, true, sFMiYaMK94T, (i11 & 14) | 48);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.AXWzg4r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return H8UuVVi.yxejkub(lNd998w, function0, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit uYRSwDm(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit yxejkub(net.one97.paytm.passbook.consolidatedtags.domain.usecase.LNd998w lNd998w, Function0 function0, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        uTIfLNK0(lNd998w, function0, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void zPJpxWz(final net.one97.paytm.passbook.consolidatedtags.domain.usecase.LNd998w lNd998w, final Function0 function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(13122689);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(lNd998w) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function0) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(13122689, i11, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.Option1Row (SpendLegendList.kt:56)");
            }
            boolean z10 = lNd998w.eLbhX59K() != net.one97.paytm.passbook.consolidatedtags.domain.usecase.RFQ3AA8.SPENT;
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            sFMiYaMK94T.rJCQt16(-1641416524);
            sFMiYaMK94T.rJCQt16(-1641415515);
            boolean z11 = (i11 & 112) == 32;
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z11 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.JmXmcSi
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return H8UuVVi.qLLw0g(function0);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.SFMiYa.zDWsfFRp(mY3jR, false, null, null, (Function0) objSgXstV, 7, null);
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhIvfTYNl = jqavhOZ7qYn.ivfTYNl(jqavhZDWsfFRp);
            float f10 = 12;
            androidx.compose.ui.JQAVH jqavhQ1ORKN = Db8eU7XV.q1ORKN(jqavhIvfTYNl, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(6)), r11p5ikb.GU39Hcg.oZ7qYn());
            sFMiYaMK94T.rJCQt16(-208894623);
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = z10 ? androidx.compose.foundation.GU39Hcg.osx7Pl0E(mY3jR, fxz8mb.GU39Hcg.qLLw0g(1), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.borderNeutralMedium, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.oZ7qYn()) : androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR, VI3TfJlk.eszJ2B0a.eszJ2B0a(lNd998w.zDWsfFRp()), null, 2, null);
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(jqavhEszJ2B0a.ivfTYNl(jqavhOsx7Pl0E2), sFMiYaMK94T, 0);
            HTDmd.aXYSYCVY(lNd998w.ivfTYNl(), Db8eU7XV.uYRSwDm(CPitRVD.ivfTYNl(bcXKTU, mY3jR, 1.0f, false, 2, null), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 0.0f, 14, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 3072, 0, 131056);
            sFMiYaMK94T = sFMiYaMK94T;
            oZ7qYn(lNd998w, true, sFMiYaMK94T, (i11 & 14) | 48);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.Jg4Z0Io9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return H8UuVVi.q1ORKN(lNd998w, function0, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
