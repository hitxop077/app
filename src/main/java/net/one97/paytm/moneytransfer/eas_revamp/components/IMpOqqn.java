package net.one97.paytm.moneytransfer.eas_revamp.components;

import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class IMpOqqn {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function1 {
        public static final AAnYcst njNibPNp = new AAnYcst();

        public final void eszJ2B0a(androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "breakup-key");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.compose.ui.semantics.XR9Xco) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Function1 {
        public static final LNd998w njNibPNp = new LNd998w();

        public final void eszJ2B0a(androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "breakup-value");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.compose.ui.semantics.XR9Xco) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function1 {
        public final /* synthetic */ androidx.constraintlayout.compose.XbU7b njNibPNp;

        public MY3jR(androidx.constraintlayout.compose.XbU7b xbU7b) {
            this.njNibPNp = xbU7b;
        }

        public final void eszJ2B0a(androidx.constraintlayout.compose.N1vNRFSd constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            androidx.constraintlayout.compose.N1vNRFSd.uTIfLNK0(constrainAs, constrainAs.dUI84().zDWsfFRp(), this.njNibPNp.zDWsfFRp(), 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 0.0f, 0.0f, 52, null);
            androidx.constraintlayout.compose.JmXmcSi.MY3jR.eszJ2B0a(constrainAs.rjljd6i(), constrainAs.dUI84().ivfTYNl(), 0.0f, 0.0f, 6, null);
            androidx.constraintlayout.compose.JmXmcSi.MY3jR.eszJ2B0a(constrainAs.zDWsfFRp(), constrainAs.dUI84().eszJ2B0a(), 0.0f, 0.0f, 6, null);
            constrainAs.mTWLV(androidx.constraintlayout.compose.O5Z56VT6.eszJ2B0a.eLbhX59K());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.constraintlayout.compose.N1vNRFSd) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function1 {
        final /* synthetic */ androidx.constraintlayout.compose.XR9Xco $measurer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(androidx.constraintlayout.compose.XR9Xco xR9Xco) {
            super(1);
            this.$measurer = xR9Xco;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.semantics.XR9Xco) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.constraintlayout.compose.LksRT6.eszJ2B0a(semantics, this.$measurer);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Function1 {
        public static final RFQ3AA8 njNibPNp = new RFQ3AA8();

        public final void eszJ2B0a(androidx.constraintlayout.compose.N1vNRFSd constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            androidx.constraintlayout.compose.RkdvoZ.MY3jR.eszJ2B0a(constrainAs.ivfTYNl(), constrainAs.dUI84().aXYSYCVY(), 0.0f, 0.0f, 6, null);
            androidx.constraintlayout.compose.JmXmcSi.MY3jR.eszJ2B0a(constrainAs.rjljd6i(), constrainAs.dUI84().ivfTYNl(), 0.0f, 0.0f, 6, null);
            androidx.constraintlayout.compose.JmXmcSi.MY3jR.eszJ2B0a(constrainAs.zDWsfFRp(), constrainAs.dUI84().eszJ2B0a(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.constraintlayout.compose.N1vNRFSd) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ p291jf.MY3jR $it$inlined;
        final /* synthetic */ Function0 $onHelpersChanged;
        final /* synthetic */ androidx.constraintlayout.compose.Bv3FS $scope;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(androidx.constraintlayout.compose.Bv3FS bv3FS, int i10, Function0 function0, p291jf.MY3jR mY3jR) {
            super(2);
            this.$scope = bv3FS;
            this.$onHelpersChanged = function0;
            this.$it$inlined = mY3jR;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if (((i10 & 11) ^ 2) == 0 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            int iRjljd6i = this.$scope.rjljd6i();
            this.$scope.zPJpxWz();
            androidx.constraintlayout.compose.Bv3FS bv3FS = this.$scope;
            sFMiYa.rJCQt16(1890965316);
            androidx.constraintlayout.compose.Bv3FS.AAnYcst aAnYcstUYRSwDm = bv3FS.uYRSwDm();
            androidx.constraintlayout.compose.XbU7b xbU7bEszJ2B0a = aAnYcstUYRSwDm.eszJ2B0a();
            androidx.constraintlayout.compose.XbU7b xbU7bZDWsfFRp = aAnYcstUYRSwDm.zDWsfFRp();
            String strEszJ2B0a = this.$it$inlined.eszJ2B0a();
            androidx.compose.ui.text.style.JQAVH.MY3jR mY3jR = androidx.compose.ui.text.style.JQAVH.aXYSYCVY;
            int iOsx7Pl0E = mY3jR.osx7Pl0E();
            int iAXYSYCVY = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY();
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            sFMiYa.rJCQt16(2139216864);
            boolean zMTWLV = sFMiYa.mTWLV(xbU7bZDWsfFRp);
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new MY3jR(xbU7bZDWsfFRp);
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhQ1ORKN = bv3FS.q1ORKN(mY3jR2, xbU7bEszJ2B0a, (Function1) objSgXstV);
            sFMiYa.rJCQt16(2139226140);
            Object objSgXstV2 = sFMiYa.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR3 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV2 == mY3jR3.eszJ2B0a()) {
                objSgXstV2 = AAnYcst.njNibPNp;
                sFMiYa.z3luKc(objSgXstV2);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN, false, (Function1) objSgXstV2, 1, null);
            androidx.compose.ui.text.ZTkvew3 zTkvew3RtsRj = ((Xc.W7Cnq5) sFMiYa.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj();
            int i11 = Kc.AAnYcst.textNeutralStrong;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(strEszJ2B0a, jqavhZDWsfFRp, C7hy1o.uYRSwDm(i11, sFMiYa, 0), 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iOsx7Pl0E), 0L, iAXYSYCVY, false, 1, 0, null, zTkvew3RtsRj, sFMiYa, 0, 3120, 54776);
            String strAXYSYCVY = this.$it$inlined.aXYSYCVY();
            int iAXYSYCVY2 = mY3jR.aXYSYCVY();
            sFMiYa.rJCQt16(2139237675);
            Object objSgXstV3 = sFMiYa.sgXstV();
            if (objSgXstV3 == mY3jR3.eszJ2B0a()) {
                objSgXstV3 = RFQ3AA8.njNibPNp;
                sFMiYa.z3luKc(objSgXstV3);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhQ1ORKN2 = bv3FS.q1ORKN(mY3jR2, xbU7bZDWsfFRp, (Function1) objSgXstV3);
            sFMiYa.rJCQt16(2139243326);
            Object objSgXstV4 = sFMiYa.sgXstV();
            if (objSgXstV4 == mY3jR3.eszJ2B0a()) {
                objSgXstV4 = LNd998w.njNibPNp;
                sFMiYa.z3luKc(objSgXstV4);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(strAXYSYCVY, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN2, false, (Function1) objSgXstV4, 1, null), C7hy1o.uYRSwDm(i11, sFMiYa, 0), 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iAXYSYCVY2), 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), sFMiYa, 0, 0, 65016);
            sFMiYa.uYRSwDm();
            if (this.$scope.rjljd6i() != iRjljd6i) {
                this.$onHelpersChanged.invoke();
            }
        }
    }

    public static final void aXYSYCVY(androidx.compose.ui.JQAVH jqavh, final List listOfBreakup, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        final androidx.compose.ui.JQAVH jqavh3;
        Intrinsics.checkNotNullParameter(listOfBreakup, "listOfBreakup");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1078437349);
        int i13 = 1;
        int i14 = i11 & 1;
        int i15 = 2;
        if (i14 != 0) {
            i12 = i10 | 6;
            jqavh2 = jqavh;
        } else if ((i10 & 6) == 0) {
            jqavh2 = jqavh;
            i12 = (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) | i10;
        } else {
            jqavh2 = jqavh;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(listOfBreakup) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            jqavh3 = jqavh2;
        } else {
            jqavh3 = i14 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1078437349, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.AmountBreakup (AmountBreakup.kt:22)");
            }
            float f10 = 0.0f;
            androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(12), 0.0f, 0.0f, 13, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-549549749);
            Iterator it2 = listOfBreakup.iterator();
            while (it2.hasNext()) {
                p291jf.MY3jR mY3jR2 = (p291jf.MY3jR) it2.next();
                androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, f10, i13, null);
                sFMiYaMK94T.myMyVU(-270267587);
                sFMiYaMK94T.myMyVU(-3687241);
                Object objSgXstV = sFMiYaMK94T.sgXstV();
                androidx.compose.runtime.SFMiYa.MY3jR mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR4.eszJ2B0a()) {
                    objSgXstV = new androidx.constraintlayout.compose.XR9Xco();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.bzHsCEa();
                androidx.constraintlayout.compose.XR9Xco xR9Xco = (androidx.constraintlayout.compose.XR9Xco) objSgXstV;
                sFMiYaMK94T.myMyVU(-3687241);
                Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR4.eszJ2B0a()) {
                    objSgXstV2 = new androidx.constraintlayout.compose.Bv3FS();
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.bzHsCEa();
                androidx.constraintlayout.compose.Bv3FS bv3FS = (androidx.constraintlayout.compose.Bv3FS) objSgXstV2;
                sFMiYaMK94T.myMyVU(-3687241);
                Object objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR4.eszJ2B0a()) {
                    objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, i15, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.bzHsCEa();
                androidx.compose.runtime.SFMiYa sFMiYa2 = sFMiYaMK94T;
                Pair pairOsx7Pl0E = androidx.constraintlayout.compose.JQAVH.osx7Pl0E(257, bv3FS, (androidx.compose.runtime.FjjWA4N) objSgXstV3, xR9Xco, sFMiYa2, 4544);
                sFMiYaMK94T = sFMiYa2;
                androidx.compose.ui.layout.PGzD6265.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhOZ7qYn, false, new N1vNRFSd(xR9Xco), 1, null), androidx.compose.runtime.internal.RFQ3AA8.aXYSYCVY(sFMiYaMK94T, -819894182, true, new XbU7b(bv3FS, 6, (Function0) pairOsx7Pl0E.component2(), mY3jR2)), (androidx.compose.ui.layout.UvR31Td) pairOsx7Pl0E.component1(), sFMiYaMK94T, 48, 0);
                sFMiYaMK94T.bzHsCEa();
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(8)), sFMiYaMK94T, 6);
                i13 = 1;
                f10 = 0.0f;
                i15 = 2;
            }
            sFMiYaMK94T.uYRSwDm();
            Sk4GIh.eLbhX59K(sFMiYaMK94T, 0);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.RkdvoZ
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return IMpOqqn.eLbhX59K(jqavh3, listOfBreakup, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit eLbhX59K(androidx.compose.ui.JQAVH jqavh, List list, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        aXYSYCVY(jqavh, list, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }
}
