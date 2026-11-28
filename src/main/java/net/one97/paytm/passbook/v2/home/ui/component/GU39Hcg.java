package net.one97.paytm.passbook.v2.home.ui.component;

import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.material.HTDmd;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.platform.S9Hj6Bxi;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class GU39Hcg {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ String $logoUrl$inlined;
        final /* synthetic */ Function0 $onHelpersChanged;
        final /* synthetic */ androidx.constraintlayout.compose.Bv3FS $scope;
        final /* synthetic */ String $subtitle$inlined;
        final /* synthetic */ String $title$inlined;
        final /* synthetic */ int $titleMaxLines$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(androidx.constraintlayout.compose.Bv3FS bv3FS, int i10, Function0 function0, String str, int i11, String str2, String str3) {
            super(2);
            this.$scope = bv3FS;
            this.$onHelpersChanged = function0;
            this.$title$inlined = str;
            this.$titleMaxLines$inlined = i11;
            this.$subtitle$inlined = str2;
            this.$logoUrl$inlined = str3;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            androidx.compose.ui.JQAVH.MY3jR mY3jR;
            androidx.constraintlayout.compose.Bv3FS bv3FS;
            androidx.constraintlayout.compose.XbU7b xbU7b;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a;
            if (((i10 & 11) ^ 2) == 0 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            int iRjljd6i = this.$scope.rjljd6i();
            this.$scope.zPJpxWz();
            androidx.constraintlayout.compose.Bv3FS bv3FS2 = this.$scope;
            sFMiYa.rJCQt16(430109582);
            androidx.constraintlayout.compose.Bv3FS.AAnYcst aAnYcstUYRSwDm = bv3FS2.uYRSwDm();
            androidx.constraintlayout.compose.XbU7b xbU7bEszJ2B0a = aAnYcstUYRSwDm.eszJ2B0a();
            androidx.constraintlayout.compose.XbU7b xbU7bZDWsfFRp = aAnYcstUYRSwDm.zDWsfFRp();
            androidx.constraintlayout.compose.XbU7b xbU7bIvfTYNl = aAnYcstUYRSwDm.ivfTYNl();
            net.one97.paytm.passbook.v2.util.VVpVRy vVpVRy = net.one97.paytm.passbook.v2.util.VVpVRy.eszJ2B0a;
            String strIvfTYNl = vVpVRy.ivfTYNl(this.$title$inlined);
            androidx.compose.ui.text.style.AXWzg4r.MY3jR mY3jR2 = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a;
            int iAXYSYCVY = mY3jR2.aXYSYCVY();
            long jZDWsfFRp = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.textNeutralStrong, sFMiYa, 0);
            androidx.compose.ui.text.ZTkvew3 zTkvew3Z3luKc = ((Xc.W7Cnq5) sFMiYa.gA0EO(Xc.XbU7b.uYRSwDm())).z3luKc();
            androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            sFMiYa.rJCQt16(-1648676903);
            boolean zMTWLV = sFMiYa.mTWLV(xbU7bIvfTYNl);
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new RFQ3AA8(xbU7bIvfTYNl);
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = S9Hj6Bxi.eszJ2B0a(bv3FS2.q1ORKN(mY3jR3, xbU7bEszJ2B0a, (Function1) objSgXstV), "net.one97.paytm:id/account-section-card-item-title");
            sFMiYa.rJCQt16(-1648665172);
            boolean zMTWLV2 = sFMiYa.mTWLV(strIvfTYNl);
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (zMTWLV2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new LNd998w(strIvfTYNl);
                sFMiYa.z3luKc(objSgXstV2);
            }
            sFMiYa.uYRSwDm();
            androidx.constraintlayout.compose.XbU7b xbU7b2 = xbU7bEszJ2B0a;
            HTDmd.aXYSYCVY(this.$title$inlined, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a2, false, (Function1) objSgXstV2, 1, null), jZDWsfFRp, 0L, null, null, null, 0L, null, null, 0L, iAXYSYCVY, false, this.$titleMaxLines$inlined, 0, null, zTkvew3Z3luKc, sFMiYa, 0, 48, 55288);
            androidx.compose.runtime.SFMiYa sFMiYa2 = sFMiYa;
            sFMiYa2.rJCQt16(-1648661210);
            String str = this.$subtitle$inlined;
            if (str == null || str.length() == 0) {
                mY3jR = mY3jR3;
                bv3FS = bv3FS2;
                xbU7b = xbU7bIvfTYNl;
            } else {
                String strAXYSYCVY = vVpVRy.aXYSYCVY(this.$subtitle$inlined);
                int iAXYSYCVY2 = mY3jR2.aXYSYCVY();
                long jZDWsfFRp2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.textNeutralModerate, sFMiYa2, 0);
                androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl = ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).ivfTYNl();
                sFMiYa2.rJCQt16(-1648642825);
                boolean zMTWLV3 = sFMiYa2.mTWLV(xbU7b2) | sFMiYa2.mTWLV(xbU7bIvfTYNl);
                Object objSgXstV3 = sFMiYa2.sgXstV();
                if (zMTWLV3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = new N1vNRFSd(xbU7b2, xbU7bIvfTYNl);
                    sFMiYa2.z3luKc(objSgXstV3);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = S9Hj6Bxi.eszJ2B0a(bv3FS2.q1ORKN(mY3jR3, xbU7bZDWsfFRp, (Function1) objSgXstV3), "net.one97.paytm:id/account-section-card-item-subtitle");
                sFMiYa2.rJCQt16(-1648629801);
                boolean zMTWLV4 = sFMiYa2.mTWLV(strAXYSYCVY);
                Object objSgXstV4 = sFMiYa2.sgXstV();
                if (zMTWLV4 || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV4 = new XbU7b(strAXYSYCVY);
                    sFMiYa2.z3luKc(objSgXstV4);
                }
                sFMiYa2.uYRSwDm();
                xbU7b2 = xbU7b2;
                mY3jR = mY3jR3;
                bv3FS = bv3FS2;
                xbU7b = xbU7bIvfTYNl;
                HTDmd.aXYSYCVY(this.$subtitle$inlined, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a3, false, (Function1) objSgXstV4, 1, null), jZDWsfFRp2, 0L, null, null, null, 0L, null, null, 0L, iAXYSYCVY2, false, 1, 0, null, zTkvew3IvfTYNl, sFMiYa, 0, 3120, 55288);
                sFMiYa2 = sFMiYa;
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhJAM6dcNA = Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(22));
            sFMiYa2.rJCQt16(-1648620499);
            androidx.constraintlayout.compose.XbU7b xbU7b3 = xbU7b2;
            boolean zMTWLV5 = sFMiYa2.mTWLV(xbU7b3);
            Object objSgXstV5 = sFMiYa2.sgXstV();
            if (zMTWLV5 || objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV5 = new W7Cnq5(xbU7b3);
                sFMiYa2.z3luKc(objSgXstV5);
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a4 = S9Hj6Bxi.eszJ2B0a(bv3FS.q1ORKN(jqavhJAM6dcNA, xbU7b, (Function1) objSgXstV5), "net.one97.paytm:id/account-section-card-item-logo");
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhEszJ2B0a4);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR4.eszJ2B0a();
            if (sFMiYa2.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa2.rjljd6i();
            if (sFMiYa2.eImdmIyv()) {
                sFMiYa2.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa2.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa2);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR4.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR4.dUI84());
            Function2 function2AXYSYCVY = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR4.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            com.paytm.utility.imagelib.compose.HicDZW hicDZW = com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhZPJpxWz = Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.osx7Pl0E(mY3jR, 0.0f, 1, null), r11p5ikb.GU39Hcg.oZ7qYn()), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.backgroundUniversalLight, sFMiYa2, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(2));
            sFMiYa2.rJCQt16(2060012555);
            if (StringsKt.isBlank(this.$title$inlined)) {
                jqavhEszJ2B0a = mY3jR;
            } else {
                sFMiYa2.rJCQt16(2060014215);
                Object objSgXstV6 = sFMiYa2.sgXstV();
                if (objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV6 = C1807GU39Hcg.njNibPNp;
                    sFMiYa2.z3luKc(objSgXstV6);
                }
                sFMiYa2.uYRSwDm();
                jqavhEszJ2B0a = androidx.compose.ui.semantics.VVpVRy.eszJ2B0a(mY3jR, (Function1) objSgXstV6);
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhIvfTYNl = jqavhZPJpxWz.ivfTYNl(jqavhEszJ2B0a);
            androidx.compose.ui.layout.Lx1jI lx1jIEszJ2B0a = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a();
            sFMiYa2.rJCQt16(2060019637);
            String strAXYSYCVY2 = !StringsKt.isBlank(this.$title$inlined) ? "" : yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, sFMiYa2, 0);
            sFMiYa2.uYRSwDm();
            hicDZW.oZ7qYn(this.$logoUrl$inlined, null, null, strAXYSYCVY2, jqavhIvfTYNl, null, net.one97.paytm.passbook.v2.home.ui.component.N1vNRFSd.eszJ2B0a.eszJ2B0a(), null, lx1jIEszJ2B0a, 0.0f, null, null, sFMiYa2, 102236160, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 3750);
            sFMiYa.dUI84();
            sFMiYa.uYRSwDm();
            if (this.$scope.rjljd6i() != iRjljd6i) {
                this.$onHelpersChanged.invoke();
            }
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.passbook.v2.home.ui.component.GU39Hcg$GU39Hcg, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1807GU39Hcg implements Function1 {
        public static final C1807GU39Hcg njNibPNp = new C1807GU39Hcg();

        public final void eszJ2B0a(androidx.compose.ui.semantics.XR9Xco clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.compose.ui.semantics.XR9Xco) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Function1 {
        public final /* synthetic */ String njNibPNp;

        public LNd998w(String str) {
            this.njNibPNp = str;
        }

        public final void eszJ2B0a(androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, this.njNibPNp);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.compose.ui.semantics.XR9Xco) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ androidx.constraintlayout.compose.XR9Xco $measurer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.constraintlayout.compose.XR9Xco xR9Xco) {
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
    public static final class N1vNRFSd implements Function1 {
        public final /* synthetic */ androidx.constraintlayout.compose.XbU7b njNibPNp;
        public final /* synthetic */ androidx.constraintlayout.compose.XbU7b vo5p9AUA;

        public N1vNRFSd(androidx.constraintlayout.compose.XbU7b xbU7b, androidx.constraintlayout.compose.XbU7b xbU7b2) {
            this.njNibPNp = xbU7b;
            this.vo5p9AUA = xbU7b2;
        }

        public final void eszJ2B0a(androidx.constraintlayout.compose.N1vNRFSd constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            androidx.constraintlayout.compose.RkdvoZ.MY3jR.eszJ2B0a(constrainAs.oZ7qYn(), constrainAs.dUI84().zDWsfFRp(), 0.0f, 0.0f, 6, null);
            androidx.constraintlayout.compose.JmXmcSi.MY3jR.eszJ2B0a(constrainAs.rjljd6i(), this.njNibPNp.eszJ2B0a(), fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 4, null);
            androidx.constraintlayout.compose.RkdvoZ.MY3jR.eszJ2B0a(constrainAs.ivfTYNl(), this.vo5p9AUA.aXYSYCVY(), 0.0f, 0.0f, 6, null);
            constrainAs.mTWLV(androidx.constraintlayout.compose.O5Z56VT6.eszJ2B0a.eszJ2B0a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.constraintlayout.compose.N1vNRFSd) obj);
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
            androidx.constraintlayout.compose.RkdvoZ.MY3jR.eszJ2B0a(constrainAs.oZ7qYn(), constrainAs.dUI84().zDWsfFRp(), 0.0f, 0.0f, 6, null);
            androidx.constraintlayout.compose.JmXmcSi.MY3jR.eszJ2B0a(constrainAs.rjljd6i(), constrainAs.dUI84().ivfTYNl(), 0.0f, 0.0f, 6, null);
            androidx.constraintlayout.compose.RkdvoZ.MY3jR.eszJ2B0a(constrainAs.ivfTYNl(), this.njNibPNp.zDWsfFRp(), fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 4, null);
            constrainAs.mTWLV(androidx.constraintlayout.compose.O5Z56VT6.eszJ2B0a.eszJ2B0a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.constraintlayout.compose.N1vNRFSd) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements Function1 {
        public final /* synthetic */ androidx.constraintlayout.compose.XbU7b njNibPNp;

        public W7Cnq5(androidx.constraintlayout.compose.XbU7b xbU7b) {
            this.njNibPNp = xbU7b;
        }

        public final void eszJ2B0a(androidx.constraintlayout.compose.N1vNRFSd constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            androidx.constraintlayout.compose.RkdvoZ.MY3jR.eszJ2B0a(constrainAs.ivfTYNl(), constrainAs.dUI84().aXYSYCVY(), 0.0f, 0.0f, 6, null);
            androidx.constraintlayout.compose.JmXmcSi.MY3jR.eszJ2B0a(constrainAs.rjljd6i(), this.njNibPNp.ivfTYNl(), 0.0f, 0.0f, 6, null);
            androidx.constraintlayout.compose.JmXmcSi.MY3jR.eszJ2B0a(constrainAs.zDWsfFRp(), this.njNibPNp.eszJ2B0a(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.constraintlayout.compose.N1vNRFSd) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements Function1 {
        public final /* synthetic */ String njNibPNp;

        public XbU7b(String str) {
            this.njNibPNp = str;
        }

        public final void eszJ2B0a(androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, this.njNibPNp);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.compose.ui.semantics.XR9Xco) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    /* JADX WARN: Code duplicated, block: B:29:0x0057  */
    /* JADX WARN: Code duplicated, block: B:31:0x005d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0060  */
    /* JADX WARN: Code duplicated, block: B:36:0x0067  */
    /* JADX WARN: Code duplicated, block: B:38:0x006c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:43:0x007b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0084  */
    /* JADX WARN: Code duplicated, block: B:51:0x0092  */
    /* JADX WARN: Code duplicated, block: B:53:0x0095  */
    /* JADX WARN: Code duplicated, block: B:56:0x0099  */
    /* JADX WARN: Code duplicated, block: B:57:0x009b  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:72:0x0154  */
    /* JADX WARN: Code duplicated, block: B:76:0x015f  */
    /* JADX WARN: Code duplicated, block: B:78:? A[RETURN, SYNTHETIC] */
    public static final void aXYSYCVY(final String title, String str, final String logoUrl, int i10, androidx.compose.runtime.SFMiYa sFMiYa, final int i11, final int i12) {
        int i13;
        String str2;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        Object objSgXstV2;
        Object objSgXstV3;
        final int i19;
        final String str3;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(logoUrl, "logoUrl");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-707027960);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (sFMiYaMK94T.mTWLV(title) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i20 = i12 & 2;
        if (i20 == 0) {
            if ((i11 & 48) == 0) {
                str2 = str;
                i13 |= sFMiYaMK94T.mTWLV(str2) ? 32 : 16;
            }
            if ((i12 & 4) != 0) {
                i13 |= 384;
            } else if ((i11 & 384) == 0) {
                if (sFMiYaMK94T.mTWLV(logoUrl)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i13 |= i14;
            }
            i15 = i12 & 8;
            if (i15 != 0) {
                if ((i11 & 3072) == 0) {
                    i16 = i10;
                    if (sFMiYaMK94T.n84TFkA9(i16)) {
                        i17 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i17 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i13 |= i17;
                }
                if ((i13 & 1171) == 1170 || !sFMiYaMK94T.aXYSYCVY()) {
                    if (i20 != 0) {
                        str2 = null;
                    }
                    if (i15 != 0) {
                        i18 = 1;
                    } else {
                        i18 = i16;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-707027960, i13, -1, "net.one97.paytm.passbook.v2.home.ui.component.PBCardAccountHeadV4 (PBAccountHeadV4.kt:34)");
                    }
                    androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
                    sFMiYaMK94T.myMyVU(-270267587);
                    sFMiYaMK94T.myMyVU(-3687241);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = new androidx.constraintlayout.compose.XR9Xco();
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.bzHsCEa();
                    androidx.constraintlayout.compose.XR9Xco xR9Xco = (androidx.constraintlayout.compose.XR9Xco) objSgXstV;
                    sFMiYaMK94T.myMyVU(-3687241);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new androidx.constraintlayout.compose.Bv3FS();
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.bzHsCEa();
                    androidx.constraintlayout.compose.Bv3FS bv3FS = (androidx.constraintlayout.compose.Bv3FS) objSgXstV2;
                    sFMiYaMK94T.myMyVU(-3687241);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.bzHsCEa();
                    Pair pairOsx7Pl0E = androidx.constraintlayout.compose.JQAVH.osx7Pl0E(257, bv3FS, (FjjWA4N) objSgXstV3, xR9Xco, sFMiYaMK94T, 4544);
                    int i21 = i18;
                    String str4 = str2;
                    androidx.compose.ui.layout.PGzD6265.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhOZ7qYn, false, new MY3jR(xR9Xco), 1, null), androidx.compose.runtime.internal.RFQ3AA8.aXYSYCVY(sFMiYaMK94T, -819894182, true, new AAnYcst(bv3FS, 6, (Function0) pairOsx7Pl0E.component2(), title, i21, str2, logoUrl)), (androidx.compose.ui.layout.UvR31Td) pairOsx7Pl0E.component1(), sFMiYaMK94T, 48, 0);
                    sFMiYaMK94T.bzHsCEa();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i19 = i21;
                    str3 = str4;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    str3 = str2;
                    i19 = i16;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.component.W7Cnq5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return GU39Hcg.eLbhX59K(title, str3, logoUrl, i19, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 3072;
            i16 = i10;
            if ((i13 & 1171) == 1170) {
                if (i20 != 0) {
                    str2 = null;
                }
                if (i15 != 0) {
                    i18 = 1;
                } else {
                    i18 = i16;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-707027960, i13, -1, "net.one97.paytm.passbook.v2.home.ui.component.PBCardAccountHeadV4 (PBAccountHeadV4.kt:34)");
                }
                androidx.compose.ui.JQAVH jqavhOZ7qYn2 = Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
                sFMiYaMK94T.myMyVU(-270267587);
                sFMiYaMK94T.myMyVU(-3687241);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new androidx.constraintlayout.compose.XR9Xco();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.bzHsCEa();
                androidx.constraintlayout.compose.XR9Xco xR9Xco2 = (androidx.constraintlayout.compose.XR9Xco) objSgXstV;
                sFMiYaMK94T.myMyVU(-3687241);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new androidx.constraintlayout.compose.Bv3FS();
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.bzHsCEa();
                androidx.constraintlayout.compose.Bv3FS bv3FS2 = (androidx.constraintlayout.compose.Bv3FS) objSgXstV2;
                sFMiYaMK94T.myMyVU(-3687241);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.bzHsCEa();
                Pair pairOsx7Pl0E2 = androidx.constraintlayout.compose.JQAVH.osx7Pl0E(257, bv3FS2, (FjjWA4N) objSgXstV3, xR9Xco2, sFMiYaMK94T, 4544);
                int i22 = i18;
                String str5 = str2;
                androidx.compose.ui.layout.PGzD6265.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhOZ7qYn2, false, new MY3jR(xR9Xco2), 1, null), androidx.compose.runtime.internal.RFQ3AA8.aXYSYCVY(sFMiYaMK94T, -819894182, true, new AAnYcst(bv3FS2, 6, (Function0) pairOsx7Pl0E2.component2(), title, i22, str2, logoUrl)), (androidx.compose.ui.layout.UvR31Td) pairOsx7Pl0E2.component1(), sFMiYaMK94T, 48, 0);
                sFMiYaMK94T.bzHsCEa();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i19 = i22;
                str3 = str5;
            } else {
                if (i20 != 0) {
                    str2 = null;
                }
                if (i15 != 0) {
                    i18 = 1;
                } else {
                    i18 = i16;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-707027960, i13, -1, "net.one97.paytm.passbook.v2.home.ui.component.PBCardAccountHeadV4 (PBAccountHeadV4.kt:34)");
                }
                androidx.compose.ui.JQAVH jqavhOZ7qYn3 = Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
                sFMiYaMK94T.myMyVU(-270267587);
                sFMiYaMK94T.myMyVU(-3687241);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new androidx.constraintlayout.compose.XR9Xco();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.bzHsCEa();
                androidx.constraintlayout.compose.XR9Xco xR9Xco3 = (androidx.constraintlayout.compose.XR9Xco) objSgXstV;
                sFMiYaMK94T.myMyVU(-3687241);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new androidx.constraintlayout.compose.Bv3FS();
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.bzHsCEa();
                androidx.constraintlayout.compose.Bv3FS bv3FS3 = (androidx.constraintlayout.compose.Bv3FS) objSgXstV2;
                sFMiYaMK94T.myMyVU(-3687241);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.bzHsCEa();
                Pair pairOsx7Pl0E3 = androidx.constraintlayout.compose.JQAVH.osx7Pl0E(257, bv3FS3, (FjjWA4N) objSgXstV3, xR9Xco3, sFMiYaMK94T, 4544);
                int i23 = i18;
                String str6 = str2;
                androidx.compose.ui.layout.PGzD6265.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhOZ7qYn3, false, new MY3jR(xR9Xco3), 1, null), androidx.compose.runtime.internal.RFQ3AA8.aXYSYCVY(sFMiYaMK94T, -819894182, true, new AAnYcst(bv3FS3, 6, (Function0) pairOsx7Pl0E3.component2(), title, i23, str2, logoUrl)), (androidx.compose.ui.layout.UvR31Td) pairOsx7Pl0E3.component1(), sFMiYaMK94T, 48, 0);
                sFMiYaMK94T.bzHsCEa();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i19 = i23;
                str3 = str6;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.component.W7Cnq5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return GU39Hcg.eLbhX59K(title, str3, logoUrl, i19, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 48;
        str2 = str;
        if ((i12 & 4) != 0) {
            i13 |= 384;
        } else if ((i11 & 384) == 0) {
            if (sFMiYaMK94T.mTWLV(logoUrl)) {
                i14 = 256;
            } else {
                i14 = 128;
            }
            i13 |= i14;
        }
        i15 = i12 & 8;
        if (i15 != 0) {
            if ((i11 & 3072) == 0) {
                i16 = i10;
                if (sFMiYaMK94T.n84TFkA9(i16)) {
                    i17 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i17 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i13 |= i17;
            }
            if ((i13 & 1171) == 1170) {
                if (i20 != 0) {
                    str2 = null;
                }
                if (i15 != 0) {
                    i18 = 1;
                } else {
                    i18 = i16;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-707027960, i13, -1, "net.one97.paytm.passbook.v2.home.ui.component.PBCardAccountHeadV4 (PBAccountHeadV4.kt:34)");
                }
                androidx.compose.ui.JQAVH jqavhOZ7qYn4 = Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
                sFMiYaMK94T.myMyVU(-270267587);
                sFMiYaMK94T.myMyVU(-3687241);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new androidx.constraintlayout.compose.XR9Xco();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.bzHsCEa();
                androidx.constraintlayout.compose.XR9Xco xR9Xco4 = (androidx.constraintlayout.compose.XR9Xco) objSgXstV;
                sFMiYaMK94T.myMyVU(-3687241);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new androidx.constraintlayout.compose.Bv3FS();
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.bzHsCEa();
                androidx.constraintlayout.compose.Bv3FS bv3FS4 = (androidx.constraintlayout.compose.Bv3FS) objSgXstV2;
                sFMiYaMK94T.myMyVU(-3687241);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.bzHsCEa();
                Pair pairOsx7Pl0E4 = androidx.constraintlayout.compose.JQAVH.osx7Pl0E(257, bv3FS4, (FjjWA4N) objSgXstV3, xR9Xco4, sFMiYaMK94T, 4544);
                int i24 = i18;
                String str7 = str2;
                androidx.compose.ui.layout.PGzD6265.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhOZ7qYn4, false, new MY3jR(xR9Xco4), 1, null), androidx.compose.runtime.internal.RFQ3AA8.aXYSYCVY(sFMiYaMK94T, -819894182, true, new AAnYcst(bv3FS4, 6, (Function0) pairOsx7Pl0E4.component2(), title, i24, str2, logoUrl)), (androidx.compose.ui.layout.UvR31Td) pairOsx7Pl0E4.component1(), sFMiYaMK94T, 48, 0);
                sFMiYaMK94T.bzHsCEa();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i19 = i24;
                str3 = str7;
            } else {
                if (i20 != 0) {
                    str2 = null;
                }
                if (i15 != 0) {
                    i18 = 1;
                } else {
                    i18 = i16;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-707027960, i13, -1, "net.one97.paytm.passbook.v2.home.ui.component.PBCardAccountHeadV4 (PBAccountHeadV4.kt:34)");
                }
                androidx.compose.ui.JQAVH jqavhOZ7qYn5 = Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
                sFMiYaMK94T.myMyVU(-270267587);
                sFMiYaMK94T.myMyVU(-3687241);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new androidx.constraintlayout.compose.XR9Xco();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.bzHsCEa();
                androidx.constraintlayout.compose.XR9Xco xR9Xco5 = (androidx.constraintlayout.compose.XR9Xco) objSgXstV;
                sFMiYaMK94T.myMyVU(-3687241);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new androidx.constraintlayout.compose.Bv3FS();
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.bzHsCEa();
                androidx.constraintlayout.compose.Bv3FS bv3FS5 = (androidx.constraintlayout.compose.Bv3FS) objSgXstV2;
                sFMiYaMK94T.myMyVU(-3687241);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.bzHsCEa();
                Pair pairOsx7Pl0E5 = androidx.constraintlayout.compose.JQAVH.osx7Pl0E(257, bv3FS5, (FjjWA4N) objSgXstV3, xR9Xco5, sFMiYaMK94T, 4544);
                int i25 = i18;
                String str8 = str2;
                androidx.compose.ui.layout.PGzD6265.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhOZ7qYn5, false, new MY3jR(xR9Xco5), 1, null), androidx.compose.runtime.internal.RFQ3AA8.aXYSYCVY(sFMiYaMK94T, -819894182, true, new AAnYcst(bv3FS5, 6, (Function0) pairOsx7Pl0E5.component2(), title, i25, str2, logoUrl)), (androidx.compose.ui.layout.UvR31Td) pairOsx7Pl0E5.component1(), sFMiYaMK94T, 48, 0);
                sFMiYaMK94T.bzHsCEa();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i19 = i25;
                str3 = str8;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.component.W7Cnq5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return GU39Hcg.eLbhX59K(title, str3, logoUrl, i19, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 3072;
        i16 = i10;
        if ((i13 & 1171) == 1170) {
            if (i20 != 0) {
                str2 = null;
            }
            if (i15 != 0) {
                i18 = 1;
            } else {
                i18 = i16;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-707027960, i13, -1, "net.one97.paytm.passbook.v2.home.ui.component.PBCardAccountHeadV4 (PBAccountHeadV4.kt:34)");
            }
            androidx.compose.ui.JQAVH jqavhOZ7qYn6 = Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
            sFMiYaMK94T.myMyVU(-270267587);
            sFMiYaMK94T.myMyVU(-3687241);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new androidx.constraintlayout.compose.XR9Xco();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.bzHsCEa();
            androidx.constraintlayout.compose.XR9Xco xR9Xco6 = (androidx.constraintlayout.compose.XR9Xco) objSgXstV;
            sFMiYaMK94T.myMyVU(-3687241);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new androidx.constraintlayout.compose.Bv3FS();
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.bzHsCEa();
            androidx.constraintlayout.compose.Bv3FS bv3FS6 = (androidx.constraintlayout.compose.Bv3FS) objSgXstV2;
            sFMiYaMK94T.myMyVU(-3687241);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.bzHsCEa();
            Pair pairOsx7Pl0E6 = androidx.constraintlayout.compose.JQAVH.osx7Pl0E(257, bv3FS6, (FjjWA4N) objSgXstV3, xR9Xco6, sFMiYaMK94T, 4544);
            int i26 = i18;
            String str9 = str2;
            androidx.compose.ui.layout.PGzD6265.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhOZ7qYn6, false, new MY3jR(xR9Xco6), 1, null), androidx.compose.runtime.internal.RFQ3AA8.aXYSYCVY(sFMiYaMK94T, -819894182, true, new AAnYcst(bv3FS6, 6, (Function0) pairOsx7Pl0E6.component2(), title, i26, str2, logoUrl)), (androidx.compose.ui.layout.UvR31Td) pairOsx7Pl0E6.component1(), sFMiYaMK94T, 48, 0);
            sFMiYaMK94T.bzHsCEa();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            i19 = i26;
            str3 = str9;
        } else {
            if (i20 != 0) {
                str2 = null;
            }
            if (i15 != 0) {
                i18 = 1;
            } else {
                i18 = i16;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-707027960, i13, -1, "net.one97.paytm.passbook.v2.home.ui.component.PBCardAccountHeadV4 (PBAccountHeadV4.kt:34)");
            }
            androidx.compose.ui.JQAVH jqavhOZ7qYn7 = Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
            sFMiYaMK94T.myMyVU(-270267587);
            sFMiYaMK94T.myMyVU(-3687241);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new androidx.constraintlayout.compose.XR9Xco();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.bzHsCEa();
            androidx.constraintlayout.compose.XR9Xco xR9Xco7 = (androidx.constraintlayout.compose.XR9Xco) objSgXstV;
            sFMiYaMK94T.myMyVU(-3687241);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new androidx.constraintlayout.compose.Bv3FS();
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.bzHsCEa();
            androidx.constraintlayout.compose.Bv3FS bv3FS7 = (androidx.constraintlayout.compose.Bv3FS) objSgXstV2;
            sFMiYaMK94T.myMyVU(-3687241);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.bzHsCEa();
            Pair pairOsx7Pl0E7 = androidx.constraintlayout.compose.JQAVH.osx7Pl0E(257, bv3FS7, (FjjWA4N) objSgXstV3, xR9Xco7, sFMiYaMK94T, 4544);
            int i27 = i18;
            String str10 = str2;
            androidx.compose.ui.layout.PGzD6265.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhOZ7qYn7, false, new MY3jR(xR9Xco7), 1, null), androidx.compose.runtime.internal.RFQ3AA8.aXYSYCVY(sFMiYaMK94T, -819894182, true, new AAnYcst(bv3FS7, 6, (Function0) pairOsx7Pl0E7.component2(), title, i27, str2, logoUrl)), (androidx.compose.ui.layout.UvR31Td) pairOsx7Pl0E7.component1(), sFMiYaMK94T, 48, 0);
            sFMiYaMK94T.bzHsCEa();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            i19 = i27;
            str3 = str10;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.component.W7Cnq5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GU39Hcg.eLbhX59K(title, str3, logoUrl, i19, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit eLbhX59K(String str, String str2, String str3, int i10, int i11, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
        aXYSYCVY(str, str2, str3, i10, sFMiYa, FOuNY.eszJ2B0a(i11 | 1), i12);
        return Unit.INSTANCE;
    }
}
