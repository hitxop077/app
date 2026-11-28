package net.one97.paytm.passbook.v2.home.ui;

import androidx.compose.foundation.layout.FjjWA4N;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.utility.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class GU39Hcg {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function2 {
        public final /* synthetic */ VVpVRy njNibPNp;

        public MY3jR(VVpVRy vVpVRy) {
            this.njNibPNp = vVpVRy;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1860052576, i10, -1, "net.one97.paytm.passbook.v2.home.ui.PBAccountsContent.<anonymous> (PBAccountContent.kt:29)");
            }
            GU39Hcg.rjljd6i(this.njNibPNp, sFMiYa, 0);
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

    public static final void dUI84(final VVpVRy state, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(state, "state");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-203934372);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(state) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-203934372, i11, -1, "net.one97.paytm.passbook.v2.home.ui.PBAccountsContent (PBAccountContent.kt:27)");
            }
            net.one97.paytm.passbook.base.N1vNRFSd.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1860052576, true, new MY3jR(state), sFMiYaMK94T, 54), sFMiYaMK94T, 6);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.LNd998w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GU39Hcg.oZ7qYn(state, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void ivfTYNl(final VVpVRy state, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.ui.JQAVH.MY3jR mY3jR;
        Intrinsics.checkNotNullParameter(state, "state");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1272632979);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(state) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1272632979, i11, -1, "net.one97.paytm.passbook.v2.home.ui.PBAccountsColumn (PBAccountContent.kt:50)");
            }
            float fEszJ2B0a = yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_12dp, sFMiYaMK94T, 0);
            sFMiYaMK94T.rJCQt16(2116559532);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = Boolean.valueOf(GTMLoader.eszJ2B0a.ouycaSm());
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            boolean zBooleanValue = ((Boolean) objSgXstV).booleanValue();
            sFMiYaMK94T.uYRSwDm();
            Function2 function2IvfTYNl = net.one97.paytm.passbook.v2.home.ui.component.O5Z56VT6.ivfTYNl(sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR2, 0.0f, fEszJ2B0a, 0.0f, fEszJ2B0a, 5, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            List listOZ7qYn = state.oZ7qYn();
            p658vi.MY3jR mY3jR4 = listOZ7qYn != null ? (p658vi.MY3jR) CollectionsKt.getOrNull(listOZ7qYn, 0) : null;
            sFMiYaMK94T.rJCQt16(-1095694049);
            if (mY3jR4 == null) {
                mY3jR = mY3jR2;
            } else {
                mY3jR = mY3jR2;
                net.one97.paytm.passbook.v2.home.ui.cardlist.LNd998w.zDWsfFRp(mY3jR4, state.rjljd6i(), state.q1ORKN(), state.dUI84(), state.uYRSwDm(), state.qLLw0g(), function2IvfTYNl, sFMiYaMK94T, 0, 0);
                FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR, fEszJ2B0a), sFMiYaMK94T, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            List listOZ7qYn2 = state.oZ7qYn();
            p658vi.MY3jR mY3jR5 = listOZ7qYn2 != null ? (p658vi.MY3jR) CollectionsKt.getOrNull(listOZ7qYn2, 1) : null;
            sFMiYaMK94T.rJCQt16(-1095678216);
            if (mY3jR5 != null) {
                sFMiYaMK94T.rJCQt16(-1095677668);
                List listZDWsfFRp = mY3jR5.zDWsfFRp();
                if (listZDWsfFRp != null && !listZDWsfFRp.isEmpty()) {
                    FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR, fEszJ2B0a), sFMiYaMK94T, 0);
                    net.one97.paytm.passbook.v2.util.AAnYcst.MY3jR mY3jR6 = net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA;
                    net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstEszJ2B0a = mY3jR6.eszJ2B0a(mY3jR5.zDWsfFRp());
                    List listELbhX59K = mY3jR5.eLbhX59K();
                    if (listELbhX59K == null) {
                        listELbhX59K = CollectionsKt.emptyList();
                    }
                    net.one97.paytm.passbook.v2.home.ui.cardlist.PGzD6265.oZ7qYn(aAnYcstEszJ2B0a, mY3jR6.eszJ2B0a(listELbhX59K), mY3jR5.zDWsfFRp().size() < 2 && zBooleanValue, sFMiYaMK94T, 0);
                }
                sFMiYaMK94T.uYRSwDm();
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.W7Cnq5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GU39Hcg.osx7Pl0E(state, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit oZ7qYn(VVpVRy vVpVRy, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        dUI84(vVpVRy, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit osx7Pl0E(VVpVRy vVpVRy, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        ivfTYNl(vVpVRy, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit qLLw0g(VVpVRy vVpVRy, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        rjljd6i(vVpVRy, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void rjljd6i(final VVpVRy state, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(state, "state");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1282079144);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(state) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1282079144, i11, -1, "net.one97.paytm.passbook.v2.home.ui.PBAccountsSurface (PBAccountContent.kt:35)");
            }
            long jZDWsfFRp = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface4, sFMiYaMK94T, 0);
            sFMiYaMK94T.rJCQt16(493542785);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.JQAVH.eszJ2B0a, jZDWsfFRp, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.ui.JQAVH jqavh = (androidx.compose.ui.JQAVH) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(493545955);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.N1vNRFSd
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return GU39Hcg.zPJpxWz((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh, false, (Function1) objSgXstV2, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            if (state.uTIfLNK0()) {
                sFMiYaMK94T.rJCQt16(-1525137426);
                net.one97.paytm.passbook.v2.home.ui.cardlist.XR9Xco.osx7Pl0E(sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            } else {
                List listOZ7qYn = state.oZ7qYn();
                if (listOZ7qYn != null && !listOZ7qYn.isEmpty()) {
                    sFMiYaMK94T.rJCQt16(-1525135238);
                    ivfTYNl(state, sFMiYaMK94T, i11 & 14);
                    sFMiYaMK94T.uYRSwDm();
                } else if (state.zPJpxWz() != null) {
                    sFMiYaMK94T.rJCQt16(-1525133311);
                    net.one97.paytm.passbook.v2.home.ui.cardlist.Gyx10a.zDWsfFRp(state.zPJpxWz().eszJ2B0a(), state.q1ORKN(), sFMiYaMK94T, 0, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(-34422881);
                    sFMiYaMK94T.uYRSwDm();
                }
            }
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.XbU7b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GU39Hcg.qLLw0g(state, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit zPJpxWz(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.JmXmcSi.eszJ2B0a(semantics, true);
        return Unit.INSTANCE;
    }
}
