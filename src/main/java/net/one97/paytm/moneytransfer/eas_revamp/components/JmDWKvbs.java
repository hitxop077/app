package net.one97.paytm.moneytransfer.eas_revamp.components;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class JmDWKvbs {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function1 {
        public static final AAnYcst njNibPNp = new AAnYcst();

        public final void eszJ2B0a(androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "meta-info-text");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.compose.ui.semantics.XR9Xco) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ p291jf.Lx1jI $instrumentMetaInfo$inlined;
        final /* synthetic */ Function0 $onHelpersChanged;
        final /* synthetic */ Function0 $onMetaCTAClicked$inlined;
        final /* synthetic */ androidx.constraintlayout.compose.Bv3FS $scope;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(androidx.constraintlayout.compose.Bv3FS bv3FS, int i10, Function0 function0, p291jf.Lx1jI lx1jI, Function0 function1) {
            super(2);
            this.$scope = bv3FS;
            this.$onHelpersChanged = function0;
            this.$instrumentMetaInfo$inlined = lx1jI;
            this.$onMetaCTAClicked$inlined = function1;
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
            sFMiYa.rJCQt16(-910523372);
            androidx.constraintlayout.compose.Bv3FS.AAnYcst aAnYcstUYRSwDm = bv3FS.uYRSwDm();
            androidx.constraintlayout.compose.XbU7b xbU7bEszJ2B0a = aAnYcstUYRSwDm.eszJ2B0a();
            androidx.constraintlayout.compose.XbU7b xbU7bZDWsfFRp = aAnYcstUYRSwDm.zDWsfFRp();
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            sFMiYa.rJCQt16(801913746);
            boolean zMTWLV = sFMiYa.mTWLV(xbU7bZDWsfFRp);
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new MY3jR(xbU7bZDWsfFRp);
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhQ1ORKN = bv3FS.q1ORKN(mY3jR, xbU7bEszJ2B0a, (Function1) objSgXstV);
            sFMiYa.rJCQt16(801919305);
            Object objSgXstV2 = sFMiYa.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR2 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV2 == mY3jR2.eszJ2B0a()) {
                objSgXstV2 = AAnYcst.njNibPNp;
                sFMiYa.z3luKc(objSgXstV2);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN, false, (Function1) objSgXstV2, 1, null);
            String strELbhX59K = this.$instrumentMetaInfo$inlined.eLbhX59K();
            if (strELbhX59K == null) {
                strELbhX59K = "";
            }
            androidx.compose.ui.text.ZTkvew3 zTkvew3RtsRj = ((Xc.W7Cnq5) sFMiYa.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj();
            int iAXYSYCVY = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY();
            int i11 = Kc.AAnYcst.textNeutralModerate;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(strELbhX59K, jqavhZDWsfFRp, C7hy1o.uYRSwDm(i11, sFMiYa, 0), 0L, null, null, null, 0L, null, null, 0L, iAXYSYCVY, false, 2, 0, null, zTkvew3RtsRj, sFMiYa, 0, 3120, 55288);
            String strEszJ2B0a = this.$instrumentMetaInfo$inlined.eszJ2B0a();
            if (strEszJ2B0a == null || StringsKt.isBlank(strEszJ2B0a)) {
                strEszJ2B0a = null;
            }
            sFMiYa.rJCQt16(801932979);
            if (strEszJ2B0a != null) {
                long jUYRSwDm = C7hy1o.uYRSwDm(i11, sFMiYa, 0);
                androidx.compose.ui.text.ZTkvew3 zTkvew3N84TFkA9 = ((Xc.W7Cnq5) sFMiYa.gA0EO(Xc.XbU7b.uYRSwDm())).n84TFkA9();
                sFMiYa.rJCQt16(-532376025);
                boolean zMTWLV2 = sFMiYa.mTWLV(xbU7bEszJ2B0a);
                Object objSgXstV3 = sFMiYa.sgXstV();
                if (zMTWLV2 || objSgXstV3 == mY3jR2.eszJ2B0a()) {
                    objSgXstV3 = new RFQ3AA8(xbU7bEszJ2B0a);
                    sFMiYa.z3luKc(objSgXstV3);
                }
                sFMiYa.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhQ1ORKN2 = bv3FS.q1ORKN(mY3jR, xbU7bZDWsfFRp, (Function1) objSgXstV3);
                sFMiYa.rJCQt16(-532367001);
                Object objSgXstV4 = sFMiYa.sgXstV();
                if (objSgXstV4 == mY3jR2.eszJ2B0a()) {
                    objSgXstV4 = LNd998w.njNibPNp;
                    sFMiYa.z3luKc(objSgXstV4);
                }
                sFMiYa.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN2, false, (Function1) objSgXstV4, 1, null);
                sFMiYa.rJCQt16(-532364921);
                boolean zMTWLV3 = sFMiYa.mTWLV(this.$onMetaCTAClicked$inlined);
                Object objSgXstV5 = sFMiYa.sgXstV();
                if (zMTWLV3 || objSgXstV5 == mY3jR2.eszJ2B0a()) {
                    objSgXstV5 = new N1vNRFSd(this.$onMetaCTAClicked$inlined);
                    sFMiYa.z3luKc(objSgXstV5);
                }
                sFMiYa.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp2, false, null, null, (Function0) objSgXstV5, 7, null), fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 0.0f, 0.0f, 14, null);
                sFMiYa.rJCQt16(-532360851);
                boolean zBsO5Vo = sFMiYa.bsO5Vo(jUYRSwDm);
                Object objSgXstV6 = sFMiYa.sgXstV();
                if (zBsO5Vo || objSgXstV6 == mY3jR2.eszJ2B0a()) {
                    objSgXstV6 = new XbU7b(jUYRSwDm);
                    sFMiYa.z3luKc(objSgXstV6);
                }
                sFMiYa.uYRSwDm();
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(strEszJ2B0a, androidx.compose.ui.draw.Lx1jI.aXYSYCVY(jqavhUYRSwDm, (Function1) objSgXstV6), jUYRSwDm, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3N84TFkA9, sFMiYa, 0, 0, 65528);
            }
            sFMiYa.uYRSwDm();
            sFMiYa.uYRSwDm();
            if (this.$scope.rjljd6i() != iRjljd6i) {
                this.$onHelpersChanged.invoke();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Function1 {
        public static final LNd998w njNibPNp = new LNd998w();

        public final void eszJ2B0a(androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "meta-info-cta");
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
            androidx.constraintlayout.compose.RkdvoZ.MY3jR.eszJ2B0a(constrainAs.oZ7qYn(), constrainAs.dUI84().zDWsfFRp(), 0.0f, 0.0f, 6, null);
            androidx.constraintlayout.compose.RkdvoZ.MY3jR.eszJ2B0a(constrainAs.ivfTYNl(), this.njNibPNp.zDWsfFRp(), 0.0f, 0.0f, 6, null);
            constrainAs.mTWLV(androidx.constraintlayout.compose.O5Z56VT6.eszJ2B0a.eLbhX59K());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.constraintlayout.compose.N1vNRFSd) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Function0 {
        public final /* synthetic */ Function0 njNibPNp;

        public N1vNRFSd(Function0 function0) {
            this.njNibPNp = function0;
        }

        public final void eszJ2B0a() {
            this.njNibPNp.invoke();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            eszJ2B0a();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Function1 {
        public final /* synthetic */ androidx.constraintlayout.compose.XbU7b njNibPNp;

        public RFQ3AA8(androidx.constraintlayout.compose.XbU7b xbU7b) {
            this.njNibPNp = xbU7b;
        }

        public final void eszJ2B0a(androidx.constraintlayout.compose.N1vNRFSd constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            androidx.constraintlayout.compose.N1vNRFSd.q1ORKN(constrainAs, constrainAs.dUI84().ivfTYNl(), constrainAs.dUI84().eszJ2B0a(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 124, null);
            androidx.constraintlayout.compose.N1vNRFSd.uTIfLNK0(constrainAs, this.njNibPNp.aXYSYCVY(), constrainAs.dUI84().aXYSYCVY(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 60, null);
            constrainAs.mTWLV(androidx.constraintlayout.compose.O5Z56VT6.eszJ2B0a.eLbhX59K());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.constraintlayout.compose.N1vNRFSd) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function1 {
        final /* synthetic */ androidx.constraintlayout.compose.XR9Xco $measurer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(androidx.constraintlayout.compose.XR9Xco xR9Xco) {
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
    public static final class XbU7b implements Function1 {
        public final /* synthetic */ long njNibPNp;

        public XbU7b(long j10) {
            this.njNibPNp = j10;
        }

        public final void eszJ2B0a(androidx.compose.ui.graphics.drawscope.XbU7b drawBehind) {
            Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
            float f10 = 1;
            float fWsnPLH = drawBehind.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(f10));
            float fDUI84 = fu36n3.VVpVRy.dUI84(drawBehind.eszJ2B0a()) + drawBehind.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(f10));
            androidx.compose.ui.graphics.drawscope.XbU7b.pXVfQS(drawBehind, this.njNibPNp, fu36n3.GU39Hcg.eszJ2B0a(0.0f, fDUI84), fu36n3.GU39Hcg.eszJ2B0a(fu36n3.VVpVRy.rjljd6i(drawBehind.eszJ2B0a()), fDUI84), fWsnPLH, 0, null, 0.0f, null, 0, 496, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.compose.ui.graphics.drawscope.XbU7b) obj);
            return Unit.INSTANCE;
        }
    }

    public static final void aXYSYCVY(final p291jf.Lx1jI instrumentMetaInfo, final Function0 onMetaCTAClicked, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(instrumentMetaInfo, "instrumentMetaInfo");
        Intrinsics.checkNotNullParameter(onMetaCTAClicked, "onMetaCTAClicked");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1359857078);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(instrumentMetaInfo) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onMetaCTAClicked) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1359857078, i11, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.InstrumentMetaInfoSection (InstrumentMetaInfoSection.kt:29)");
            }
            androidx.compose.ui.RFQ3AA8 rfq3aa8OZ7qYn = androidx.compose.ui.RFQ3AA8.eszJ2B0a.oZ7qYn();
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), null, false, 3, null), C7hy1o.uYRSwDm(Kc.AAnYcst.backgroundOffset2Medium, sFMiYaMK94T, 0), null, 2, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8OZ7qYn, false);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhGA0EO = androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR, null, false, 3, null);
            float f10 = 10;
            float f11 = 4;
            androidx.compose.ui.JQAVH jqavhUTIfLNK0 = androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(jqavhGA0EO, fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f11));
            sFMiYaMK94T.myMyVU(-270267587);
            sFMiYaMK94T.myMyVU(-3687241);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR3 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR3.eszJ2B0a()) {
                objSgXstV = new androidx.constraintlayout.compose.XR9Xco();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.bzHsCEa();
            androidx.constraintlayout.compose.XR9Xco xR9Xco = (androidx.constraintlayout.compose.XR9Xco) objSgXstV;
            sFMiYaMK94T.myMyVU(-3687241);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR3.eszJ2B0a()) {
                objSgXstV2 = new androidx.constraintlayout.compose.Bv3FS();
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.bzHsCEa();
            androidx.constraintlayout.compose.Bv3FS bv3FS2 = (androidx.constraintlayout.compose.Bv3FS) objSgXstV2;
            sFMiYaMK94T.myMyVU(-3687241);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR3.eszJ2B0a()) {
                objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.bzHsCEa();
            Pair pairOsx7Pl0E = androidx.constraintlayout.compose.JQAVH.osx7Pl0E(257, bv3FS2, (androidx.compose.runtime.FjjWA4N) objSgXstV3, xR9Xco, sFMiYaMK94T, 4544);
            sFMiYaMK94T = sFMiYaMK94T;
            androidx.compose.ui.layout.PGzD6265.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhUTIfLNK0, false, new W7Cnq5(xR9Xco), 1, null), androidx.compose.runtime.internal.RFQ3AA8.aXYSYCVY(sFMiYaMK94T, -819894182, true, new GU39Hcg(bv3FS2, 0, (Function0) pairOsx7Pl0E.component2(), instrumentMetaInfo, onMetaCTAClicked)), (androidx.compose.ui.layout.UvR31Td) pairOsx7Pl0E.component1(), sFMiYaMK94T, 48, 0);
            sFMiYaMK94T.bzHsCEa();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.WEiZIW
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JmDWKvbs.eLbhX59K(instrumentMetaInfo, onMetaCTAClicked, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit eLbhX59K(p291jf.Lx1jI lx1jI, Function0 function0, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        aXYSYCVY(lx1jI, function0, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }
}
