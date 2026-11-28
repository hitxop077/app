package com.paytm.android.chat.ui.components.message;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.view.ShimmerTextView;
import com.paytm.network.utils.RedirectTrail;
import easypay.manager.Constants;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class VX4rr {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function1 {
        public static final AAnYcst njNibPNp = new AAnYcst();

        public final void eszJ2B0a(androidx.constraintlayout.compose.N1vNRFSd constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            androidx.constraintlayout.compose.RkdvoZ.MY3jR.eszJ2B0a(constrainAs.oZ7qYn(), constrainAs.dUI84().zDWsfFRp(), 0.0f, 0.0f, 6, null);
            androidx.constraintlayout.compose.JmXmcSi.MY3jR.eszJ2B0a(constrainAs.rjljd6i(), constrainAs.dUI84().ivfTYNl(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.constraintlayout.compose.N1vNRFSd) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements Function0 {
        public final /* synthetic */ ECK8f gmzPK;
        public final /* synthetic */ Function2 njNibPNp;
        public final /* synthetic */ com.paytm.android.chat.data.models.messages.H8UuVVi vo5p9AUA;

        public GU39Hcg(Function2 function2, com.paytm.android.chat.data.models.messages.H8UuVVi h8UuVVi, ECK8f eCK8f) {
            this.njNibPNp = function2;
            this.vo5p9AUA = h8UuVVi;
            this.gmzPK = eCK8f;
        }

        public final void eszJ2B0a() {
            Function2 function2 = this.njNibPNp;
            String strELbhX59K = this.vo5p9AUA.eLbhX59K();
            if (strELbhX59K == null) {
                strELbhX59K = "";
            }
            function2.invoke(strELbhX59K, this.gmzPK);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            eszJ2B0a();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends Lambda implements Function1 {
        final /* synthetic */ androidx.constraintlayout.compose.XR9Xco $measurer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(androidx.constraintlayout.compose.XR9Xco xR9Xco) {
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
    public static final class JQAVH extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ ZnYtB8l $genericMessageParams$inlined;
        final /* synthetic */ com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd $message$inlined;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier$inlined;
        final /* synthetic */ Function2 $onCTAClick$inlined;
        final /* synthetic */ Function0 $onHelpersChanged;
        final /* synthetic */ androidx.constraintlayout.compose.Bv3FS $scope;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(androidx.constraintlayout.compose.Bv3FS bv3FS, int i10, Function0 function0, com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd n1vNRFSd, ZnYtB8l znYtB8l, androidx.compose.ui.JQAVH jqavh, Function2 function2) {
            super(2);
            this.$scope = bv3FS;
            this.$onHelpersChanged = function0;
            this.$message$inlined = n1vNRFSd;
            this.$genericMessageParams$inlined = znYtB8l;
            this.$modifier$inlined = jqavh;
            this.$onCTAClick$inlined = function2;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            int i11;
            float f10;
            int i12;
            float f11;
            Object obj;
            int i13;
            int i14;
            int i15;
            int i16;
            ECK8f aAnYcst;
            int i17;
            String str;
            JQAVH jqavh = this;
            androidx.compose.runtime.SFMiYa sFMiYa2 = sFMiYa;
            int i18 = 2;
            if (((i10 & 11) ^ 2) == 0 && sFMiYa2.aXYSYCVY()) {
                sFMiYa2.qLLw0g();
                return;
            }
            int iRjljd6i = jqavh.$scope.rjljd6i();
            jqavh.$scope.zPJpxWz();
            androidx.constraintlayout.compose.Bv3FS bv3FS = jqavh.$scope;
            sFMiYa2.rJCQt16(-1962790962);
            androidx.constraintlayout.compose.Bv3FS.AAnYcst aAnYcstUYRSwDm = bv3FS.uYRSwDm();
            androidx.constraintlayout.compose.XbU7b xbU7bEszJ2B0a = aAnYcstUYRSwDm.eszJ2B0a();
            aAnYcstUYRSwDm.zDWsfFRp();
            int iUTIfLNK0 = jqavh.$message$inlined.uTIfLNK0();
            boolean z10 = iUTIfLNK0 == 2;
            float f12 = 0.0f;
            Object obj2 = null;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
            int i19 = 1849434622;
            sFMiYa2.rJCQt16(1849434622);
            Object objSgXstV = sFMiYa2.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = AAnYcst.njNibPNp;
                sFMiYa2.z3luKc(objSgXstV);
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhQ1ORKN = bv3FS.q1ORKN(jqavhOZ7qYn, xbU7bEszJ2B0a, (Function1) objSgXstV);
            float f13 = 8;
            androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(jqavhQ1ORKN, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f13), 0.0f, 0.0f, 13, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYa2, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhUYRSwDm);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            int i20 = 1;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
            if (sFMiYa2.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa2.rjljd6i();
            if (sFMiYa2.eImdmIyv()) {
                sFMiYa2.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa2.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            sFMiYa2.rJCQt16(1812068021);
            int i21 = 0;
            for (Object obj3 : jqavh.$genericMessageParams$inlined.eLbhX59K()) {
                int i22 = i21 + 1;
                if (i21 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                com.paytm.android.chat.data.models.messages.H8UuVVi h8UuVVi = (com.paytm.android.chat.data.models.messages.H8UuVVi) obj3;
                String strEszJ2B0a = h8UuVVi.eszJ2B0a();
                sFMiYa2.rJCQt16(1812070346);
                if (strEszJ2B0a == null) {
                    i11 = iRjljd6i;
                    f10 = f13;
                    i12 = iUTIfLNK0;
                    f11 = f12;
                    obj = obj2;
                    i14 = i19;
                    i13 = i20;
                    i15 = i18;
                } else {
                    if (jqavh.$message$inlined.rtsRj()) {
                        sFMiYa2.rJCQt16(-1178401113);
                        androidx.compose.ui.JQAVH jqavhQLLw0g = androidx.compose.foundation.layout.Wg91SLQ.qLLw0g(jqavh.$modifier$inlined, fxz8mb.GU39Hcg.qLLw0g(32), f12, i18, obj2);
                        sFMiYa2.rJCQt16(i19);
                        Object objSgXstV2 = sFMiYa2.sgXstV();
                        androidx.compose.runtime.SFMiYa.MY3jR mY3jR2 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV2 == mY3jR2.eszJ2B0a()) {
                            objSgXstV2 = RFQ3AA8.njNibPNp;
                            sFMiYa2.z3luKc(objSgXstV2);
                        }
                        sFMiYa2.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQLLw0g, false, (Function1) objSgXstV2, i20, obj2);
                        sFMiYa2.rJCQt16(-1224400529);
                        boolean zMTWLV = sFMiYa2.mTWLV(jqavh.$onCTAClick$inlined) | sFMiYa2.mTWLV(h8UuVVi) | sFMiYa2.n84TFkA9(i21) | sFMiYa2.mTWLV(strEszJ2B0a) | sFMiYa2.mTWLV(jqavh.$message$inlined);
                        Object objSgXstV3 = sFMiYa2.sgXstV();
                        if (zMTWLV || objSgXstV3 == mY3jR2.eszJ2B0a()) {
                            objSgXstV3 = new LNd998w(jqavh.$onCTAClick$inlined, h8UuVVi, i21, strEszJ2B0a, jqavh.$message$inlined);
                            str = strEszJ2B0a;
                            sFMiYa2.z3luKc(objSgXstV3);
                        } else {
                            str = strEszJ2B0a;
                        }
                        sFMiYa2.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(jqavhZDWsfFRp, false, null, (Function0) objSgXstV3, 3, null), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.backgroundPrimaryStrong, sFMiYa2, 0), sFMiYa2, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(16)));
                        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
                        int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa2.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhELbhX59K);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        Function0 function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                        if (sFMiYa2.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYa2.rjljd6i();
                        if (sFMiYa2.eImdmIyv()) {
                            sFMiYa2.rrOpSI(function0EszJ2B0a2);
                        } else {
                            sFMiYa2.ivfTYNl();
                        }
                        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
                        Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                        if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo(), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textUniversalStrong, sFMiYa2, 0), sFMiYa2, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
                        androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        f10 = f13;
                        f11 = 0.0f;
                        i11 = iRjljd6i;
                        i12 = iUTIfLNK0;
                        androidx.compose.material.HTDmd.aXYSYCVY(str, androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(12), fxz8mb.GU39Hcg.qLLw0g(4)), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl, sFMiYa, 0, 0, 65532);
                        sFMiYa.dUI84();
                        androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYa, 6);
                        sFMiYa.uYRSwDm();
                        i15 = 2;
                        i14 = 1849434622;
                        obj = null;
                        i13 = 1;
                        jqavh = this;
                    } else {
                        int i23 = i21;
                        i11 = iRjljd6i;
                        f10 = f13;
                        i12 = iUTIfLNK0;
                        String str2 = strEszJ2B0a;
                        f11 = f12;
                        sFMiYa2.rJCQt16(-1175838839);
                        if (z10 && this.$message$inlined.rJCQt16()) {
                            sFMiYa2.rJCQt16(-1175882611);
                            if (i23 == 0) {
                                aAnYcst = this.$message$inlined.oyaOvpOs() ? new ECK8f.AAnYcst(str2, this.$message$inlined.osx7Pl0E()) : new ECK8f.MY3jR(1, str2, this.$message$inlined.osx7Pl0E(), false, null, 24, null);
                                i16 = i22;
                            } else {
                                ECK8f.MY3jR mY3jR5 = new ECK8f.MY3jR(i22, str2, this.$message$inlined.osx7Pl0E(), false, null, 24, null);
                                i16 = i22;
                                str2 = str2;
                                aAnYcst = mY3jR5;
                            }
                            sFMiYa2.rJCQt16(-1224400529);
                            boolean zMTWLV2 = sFMiYa2.mTWLV(this.$message$inlined) | sFMiYa2.mTWLV(str2) | sFMiYa2.mTWLV(this.$onCTAClick$inlined) | sFMiYa2.mTWLV(h8UuVVi) | sFMiYa2.aNB31q(aAnYcst);
                            Object objSgXstV4 = sFMiYa2.sgXstV();
                            if (zMTWLV2 || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV4 = new N1vNRFSd(this.$message$inlined, str2, this.$onCTAClick$inlined, h8UuVVi, aAnYcst);
                                sFMiYa2.z3luKc(objSgXstV4);
                            }
                            sFMiYa2.uYRSwDm();
                            androidx.compose.ui.JQAVH.MY3jR mY3jR6 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            androidx.compose.ui.viewinterop.LNd998w.eszJ2B0a((Function1) objSgXstV4, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR6, "mlp-chat-generic-message-cta-" + i16), null, sFMiYa2, 0, 4);
                            if (i23 < this.$genericMessageParams$inlined.eLbhX59K().size()) {
                                float f14 = 6;
                                i17 = 2;
                                androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.chevron_right, sFMiYa2, 0), null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(f14), fxz8mb.GU39Hcg.qLLw0g(2), fxz8mb.GU39Hcg.qLLw0g(f14), 0.0f, 8, null), fxz8mb.GU39Hcg.qLLw0g(14)), null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.iconPrimaryStrong, sFMiYa2, 0), sFMiYa2, 0), 0, 2, null), sFMiYa, 48, 56);
                                sFMiYa2 = sFMiYa;
                            } else {
                                i17 = 2;
                            }
                            sFMiYa2.uYRSwDm();
                            jqavh = this;
                            i22 = i16;
                            i15 = i17;
                            i14 = 1849434622;
                            obj = null;
                            i13 = 1;
                        } else {
                            sFMiYa2.rJCQt16(-1173048312);
                            ECK8f aAnYcst2 = this.$message$inlined.oyaOvpOs() ? new ECK8f.AAnYcst(str2, this.$message$inlined.osx7Pl0E()) : new ECK8f.MY3jR(1, str2, this.$message$inlined.osx7Pl0E(), false, null, 24, null);
                            i12 = i12;
                            if (i23 == 0 && i12 == 1 && this.$message$inlined.rJCQt16()) {
                                sFMiYa2.rJCQt16(-1172524784);
                                sFMiYa2.rJCQt16(-1224400529);
                                boolean zMTWLV3 = sFMiYa2.mTWLV(this.$message$inlined) | sFMiYa2.mTWLV(str2) | sFMiYa2.mTWLV(this.$onCTAClick$inlined) | sFMiYa2.mTWLV(h8UuVVi) | sFMiYa2.aNB31q(aAnYcst2);
                                Object objSgXstV5 = sFMiYa2.sgXstV();
                                if (zMTWLV3 || objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV5 = new XbU7b(this.$message$inlined, str2, this.$onCTAClick$inlined, h8UuVVi, aAnYcst2);
                                    sFMiYa2.z3luKc(objSgXstV5);
                                }
                                sFMiYa2.uYRSwDm();
                                androidx.compose.ui.viewinterop.LNd998w.eszJ2B0a((Function1) objSgXstV5, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.JQAVH.eszJ2B0a, "mlp-chat-generic-message-cta-" + i22), null, sFMiYa2, 0, 4);
                                sFMiYa2.uYRSwDm();
                                i13 = 1;
                                jqavh = this;
                                i22 = i22;
                                i14 = 1849434622;
                                obj = null;
                            } else {
                                sFMiYa2.rJCQt16(-1171375087);
                                androidx.compose.ui.JQAVH.MY3jR mY3jR7 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                sFMiYa2.rJCQt16(1849434622);
                                Object objSgXstV6 = sFMiYa2.sgXstV();
                                androidx.compose.runtime.SFMiYa.MY3jR mY3jR8 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                                if (objSgXstV6 == mY3jR8.eszJ2B0a()) {
                                    objSgXstV6 = W7Cnq5.njNibPNp;
                                    sFMiYa2.z3luKc(objSgXstV6);
                                }
                                sFMiYa2.uYRSwDm();
                                androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR7, false, (Function1) objSgXstV6, 1, null);
                                sFMiYa2.rJCQt16(5004770);
                                boolean zMTWLV4 = sFMiYa2.mTWLV(this.$message$inlined);
                                Object objSgXstV7 = sFMiYa2.sgXstV();
                                if (zMTWLV4 || objSgXstV7 == mY3jR8.eszJ2B0a()) {
                                    objSgXstV7 = new GU39Hcg(this.$onCTAClick$inlined, h8UuVVi, aAnYcst2);
                                    sFMiYa2.z3luKc(objSgXstV7);
                                }
                                sFMiYa2.uYRSwDm();
                                obj = null;
                                i13 = 1;
                                i22 = i22;
                                i14 = 1849434622;
                                jqavh = this;
                                androidx.compose.material.HTDmd.aXYSYCVY(str2, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(jqavhZDWsfFRp2, false, null, (Function0) objSgXstV7, 3, null), "mlp-chat-generic-message-cta-" + i22), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYa2, 0), sFMiYa2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).zDWsfFRp(), sFMiYa, 0, 0, 65528);
                                sFMiYa2 = sFMiYa;
                                sFMiYa2.uYRSwDm();
                            }
                            if (i23 < jqavh.$genericMessageParams$inlined.eLbhX59K().size()) {
                                float f15 = 6;
                                i15 = 2;
                                androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.chevron_right, sFMiYa2, 0), null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(f15), fxz8mb.GU39Hcg.qLLw0g(2), fxz8mb.GU39Hcg.qLLw0g(f15), 0.0f, 8, null), fxz8mb.GU39Hcg.qLLw0g(14)), null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.iconPrimaryStrong, sFMiYa2, 0), sFMiYa2, 0), 0, 2, null), sFMiYa, 48, 56);
                            } else {
                                i15 = 2;
                            }
                            sFMiYa.uYRSwDm();
                        }
                        sFMiYa.uYRSwDm();
                    }
                    Unit unit = Unit.INSTANCE;
                }
                sFMiYa.uYRSwDm();
                sFMiYa2 = sFMiYa;
                i18 = i15;
                i21 = i22;
                i19 = i14;
                f13 = f10;
                f12 = f11;
                iRjljd6i = i11;
                iUTIfLNK0 = i12;
                obj2 = obj;
                i20 = i13;
            }
            int i24 = iRjljd6i;
            sFMiYa.uYRSwDm();
            sFMiYa.dUI84();
            sFMiYa.uYRSwDm();
            if (jqavh.$scope.rjljd6i() != i24) {
                jqavh.$onHelpersChanged.invoke();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Function0 {
        public final /* synthetic */ int gmzPK;
        public final /* synthetic */ Function2 njNibPNp;
        public final /* synthetic */ com.paytm.android.chat.data.models.messages.H8UuVVi vo5p9AUA;
        public final /* synthetic */ com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd xINpNt2d;
        public final /* synthetic */ String zYD7SXW6;

        public LNd998w(Function2 function2, com.paytm.android.chat.data.models.messages.H8UuVVi h8UuVVi, int i10, String str, com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd n1vNRFSd) {
            this.njNibPNp = function2;
            this.vo5p9AUA = h8UuVVi;
            this.gmzPK = i10;
            this.zYD7SXW6 = str;
            this.xINpNt2d = n1vNRFSd;
        }

        public final void eszJ2B0a() {
            Function2 function2 = this.njNibPNp;
            String strELbhX59K = this.vo5p9AUA.eLbhX59K();
            if (strELbhX59K == null) {
                strELbhX59K = "";
            }
            function2.invoke(strELbhX59K, new ECK8f.MY3jR(this.gmzPK + 1, this.zYD7SXW6, this.xINpNt2d.osx7Pl0E(), true, this.xINpNt2d.uYRSwDm()));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            eszJ2B0a();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function2 {
        public final /* synthetic */ Context gmzPK;
        public final /* synthetic */ com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd njNibPNp;
        public final /* synthetic */ ZnYtB8l vo5p9AUA;
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N zYD7SXW6;

        /* JADX INFO: renamed from: com.paytm.android.chat.ui.components.message.VX4rr$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1004MY3jR implements B7.RFQ3AA8 {
            public final /* synthetic */ androidx.compose.runtime.FjjWA4N eszJ2B0a;

            public C1004MY3jR(androidx.compose.runtime.FjjWA4N fjjWA4N) {
                this.eszJ2B0a = fjjWA4N;
            }

            @Override // B7.RFQ3AA8
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
                this.eszJ2B0a.setValue(Boolean.FALSE);
            }

            @Override // B7.RFQ3AA8
            public void onError(Exception exc) {
                this.eszJ2B0a.setValue(Boolean.FALSE);
            }
        }

        public MY3jR(com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd n1vNRFSd, ZnYtB8l znYtB8l, Context context, androidx.compose.runtime.FjjWA4N fjjWA4N) {
            this.njNibPNp = n1vNRFSd;
            this.vo5p9AUA = znYtB8l;
            this.gmzPK = context;
            this.zYD7SXW6 = fjjWA4N;
        }

        public static final Unit eLbhX59K(Context context, ZnYtB8l znYtB8l, C1004MY3jR c1004MY3jR, com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR PaytmNetworkImage) {
            Intrinsics.checkNotNullParameter(PaytmNetworkImage, "$this$PaytmNetworkImage");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), znYtB8l.ivfTYNl(), null, 2, null).gbFHS2(null, c1004MY3jR);
            return Unit.INSTANCE;
        }

        public final void aXYSYCVY(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-947661032, i10, -1, "com.paytm.android.chat.ui.components.message.GenericMessage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (GenericMessage.kt:179)");
            }
            if (this.njNibPNp.rtsRj()) {
                sFMiYa.rJCQt16(-949683165);
                com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a.oZ7qYn(this.vo5p9AUA.ivfTYNl(), null, null, yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_message_image, sFMiYa, 0), androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(265), fxz8mb.GU39Hcg.qLLw0g(Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN)), "mlp-chat-generic-message-image"), LksRT6.eszJ2B0a.eszJ2B0a(), null, null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a(), 0.0f, null, null, sFMiYa, 100884480, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 3782);
                sFMiYa.uYRSwDm();
            } else {
                sFMiYa.rJCQt16(-948916380);
                final C1004MY3jR c1004MY3jR = new C1004MY3jR(this.zYD7SXW6);
                String strIvfTYNl = this.vo5p9AUA.ivfTYNl();
                String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_message_image, sFMiYa, 0);
                androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), null, false, 3, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(500), 1, null), "mlp-chat-generic-message-image");
                sFMiYa.rJCQt16(-1746271574);
                boolean zANB31q = sFMiYa.aNB31q(this.gmzPK) | sFMiYa.mTWLV(this.vo5p9AUA) | sFMiYa.mTWLV(c1004MY3jR);
                final Context context = this.gmzPK;
                final ZnYtB8l znYtB8l = this.vo5p9AUA;
                Object objSgXstV = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.message.AL02fFI
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VX4rr.MY3jR.eLbhX59K(context, znYtB8l, c1004MY3jR, (com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                sFMiYa.uYRSwDm();
                com.paytm.android.chat.ui.components.common.RkdvoZ.eLbhX59K(strIvfTYNl, null, strAXYSYCVY, jqavhEszJ2B0a, (Function1) objSgXstV, null, null, 0.0f, null, sFMiYa, 3072, 482);
                if (((Boolean) this.zYD7SXW6.getValue()).booleanValue()) {
                    VX4rr.ivfTYNl(androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(mY3jR, null, false, 3, null), sFMiYa, 6, 0);
                }
                sFMiYa.uYRSwDm();
            }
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
    public static final class N1vNRFSd implements Function1 {
        public final /* synthetic */ Function2 gmzPK;
        public final /* synthetic */ com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ ECK8f xINpNt2d;
        public final /* synthetic */ com.paytm.android.chat.data.models.messages.H8UuVVi zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function1 {
            public final /* synthetic */ ECK8f gmzPK;
            public final /* synthetic */ Function2 njNibPNp;
            public final /* synthetic */ com.paytm.android.chat.data.models.messages.H8UuVVi vo5p9AUA;

            public MY3jR(Function2 function2, com.paytm.android.chat.data.models.messages.H8UuVVi h8UuVVi, ECK8f eCK8f) {
                this.njNibPNp = function2;
                this.vo5p9AUA = h8UuVVi;
                this.gmzPK = eCK8f;
            }

            public final void eszJ2B0a(View it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                Function2 function2 = this.njNibPNp;
                String strELbhX59K = this.vo5p9AUA.eLbhX59K();
                if (strELbhX59K == null) {
                    strELbhX59K = "";
                }
                function2.invoke(strELbhX59K, this.gmzPK);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                eszJ2B0a((View) obj);
                return Unit.INSTANCE;
            }
        }

        public N1vNRFSd(com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd n1vNRFSd, String str, Function2 function2, com.paytm.android.chat.data.models.messages.H8UuVVi h8UuVVi, ECK8f eCK8f) {
            this.njNibPNp = n1vNRFSd;
            this.vo5p9AUA = str;
            this.gmzPK = function2;
            this.zYD7SXW6 = h8UuVVi;
            this.xINpNt2d = eCK8f;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final ShimmerTextView invoke(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            ShimmerTextView shimmerTextView = new ShimmerTextView(context);
            com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd n1vNRFSd = this.njNibPNp;
            String str = this.vo5p9AUA;
            Function2 function2 = this.gmzPK;
            com.paytm.android.chat.data.models.messages.H8UuVVi h8UuVVi = this.zYD7SXW6;
            ECK8f eCK8f = this.xINpNt2d;
            shimmerTextView.setShimmer(n1vNRFSd.mTWLV());
            shimmerTextView.setText(str);
            shimmerTextView.uTIfLNK0();
            shimmerTextView.setOnClickListener(new MY3jR(function2, h8UuVVi, eCK8f));
            return shimmerTextView;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Function1 {
        public static final RFQ3AA8 njNibPNp = new RFQ3AA8();

        public final void eszJ2B0a(androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.compose.ui.semantics.XR9Xco) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements Function1 {
        public static final W7Cnq5 njNibPNp = new W7Cnq5();

        public final void eszJ2B0a(androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((androidx.compose.ui.semantics.XR9Xco) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements Function1 {
        public final /* synthetic */ Function2 gmzPK;
        public final /* synthetic */ com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ ECK8f xINpNt2d;
        public final /* synthetic */ com.paytm.android.chat.data.models.messages.H8UuVVi zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function1 {
            public final /* synthetic */ ECK8f gmzPK;
            public final /* synthetic */ Function2 njNibPNp;
            public final /* synthetic */ com.paytm.android.chat.data.models.messages.H8UuVVi vo5p9AUA;

            public MY3jR(Function2 function2, com.paytm.android.chat.data.models.messages.H8UuVVi h8UuVVi, ECK8f eCK8f) {
                this.njNibPNp = function2;
                this.vo5p9AUA = h8UuVVi;
                this.gmzPK = eCK8f;
            }

            public final void eszJ2B0a(View it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                Function2 function2 = this.njNibPNp;
                String strELbhX59K = this.vo5p9AUA.eLbhX59K();
                if (strELbhX59K == null) {
                    strELbhX59K = "";
                }
                function2.invoke(strELbhX59K, this.gmzPK);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                eszJ2B0a((View) obj);
                return Unit.INSTANCE;
            }
        }

        public XbU7b(com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd n1vNRFSd, String str, Function2 function2, com.paytm.android.chat.data.models.messages.H8UuVVi h8UuVVi, ECK8f eCK8f) {
            this.njNibPNp = n1vNRFSd;
            this.vo5p9AUA = str;
            this.gmzPK = function2;
            this.zYD7SXW6 = h8UuVVi;
            this.xINpNt2d = eCK8f;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final ShimmerTextView invoke(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            ShimmerTextView shimmerTextView = new ShimmerTextView(context);
            com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd n1vNRFSd = this.njNibPNp;
            String str = this.vo5p9AUA;
            Function2 function2 = this.gmzPK;
            com.paytm.android.chat.data.models.messages.H8UuVVi h8UuVVi = this.zYD7SXW6;
            ECK8f eCK8f = this.xINpNt2d;
            shimmerTextView.setShimmer(n1vNRFSd.mTWLV());
            shimmerTextView.setText(str);
            shimmerTextView.uTIfLNK0();
            shimmerTextView.setOnClickListener(new MY3jR(function2, h8UuVVi, eCK8f));
            return shimmerTextView;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v4, types: [boolean, int] */
    public static final void eLbhX59K(androidx.compose.ui.JQAVH jqavh, final com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd message, final boolean z10, final Function2 onCTAClick, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        float fEszJ2B0a;
        float fEszJ2B0a2;
        int i13;
        long jEszJ2B0a;
        androidx.compose.ui.JQAVH jqavh3;
        boolean z11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.ui.JQAVH jqavhEszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYa3;
        int i14;
        ZnYtB8l znYtB8l;
        androidx.compose.ui.JQAVH.MY3jR mY3jR;
        int i15;
        float f10;
        com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd n1vNRFSd;
        int i16;
        ?? r10;
        final androidx.compose.ui.JQAVH jqavh4;
        int i17;
        String strIvfTYNl;
        int i18;
        float fQLLw0g;
        String strOsx7Pl0E;
        String strDUI84;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(onCTAClick, "onCTAClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-799689807);
        int i19 = i11 & 1;
        if (i19 != 0) {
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
            i12 |= sFMiYaMK94T.mTWLV(message) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z10) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onCTAClick) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i12 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa3 = sFMiYaMK94T;
            jqavh4 = jqavh2;
        } else {
            androidx.compose.ui.JQAVH jqavh5 = i19 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-799689807, i12, -1, "com.paytm.android.chat.ui.components.message.GenericMessage (GenericMessage.kt:83)");
            }
            sFMiYaMK94T.rJCQt16(297249675);
            fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
            int i20 = com.paytm.android.chat.O5Z56VT6.dimen_16;
            float fWsnPLH = lNd998w.wsnPLH(yse280u.XbU7b.eszJ2B0a(i20, sFMiYaMK94T, 0));
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(297253247);
            fxz8mb.LNd998w lNd998w2 = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
            int i21 = com.paytm.android.chat.O5Z56VT6.dimen_08;
            float fWsnPLH2 = lNd998w2.wsnPLH(yse280u.XbU7b.eszJ2B0a(i21, sFMiYaMK94T, 0));
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(297256479);
            fxz8mb.LNd998w lNd998w3 = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
            int i22 = com.paytm.android.chat.O5Z56VT6.dimen_12;
            float fWsnPLH3 = lNd998w3.wsnPLH(yse280u.XbU7b.eszJ2B0a(i22, sFMiYaMK94T, 0));
            sFMiYaMK94T.uYRSwDm();
            if (message.eLbhX59K()) {
                sFMiYaMK94T.rJCQt16(297260667);
                fEszJ2B0a = yse280u.XbU7b.eszJ2B0a(com.paytm.android.chat.O5Z56VT6.dimen_80dp, sFMiYaMK94T, 0);
            } else {
                sFMiYaMK94T.rJCQt16(297262201);
                fEszJ2B0a = yse280u.XbU7b.eszJ2B0a(i20, sFMiYaMK94T, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            if (message.eLbhX59K()) {
                sFMiYaMK94T.rJCQt16(297265145);
                fEszJ2B0a2 = yse280u.XbU7b.eszJ2B0a(i20, sFMiYaMK94T, 0);
            } else {
                sFMiYaMK94T.rJCQt16(297266619);
                fEszJ2B0a2 = yse280u.XbU7b.eszJ2B0a(com.paytm.android.chat.O5Z56VT6.dimen_80dp, sFMiYaMK94T, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            float fEszJ2B0a3 = yse280u.XbU7b.eszJ2B0a(com.paytm.android.chat.O5Z56VT6.dimen_02, sFMiYaMK94T, 0);
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR2 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR2.eszJ2B0a()) {
                androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl);
                objSgXstV = fjjWA4NIvfTYNl;
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            ZnYtB8l znYtB8lYxejkub = message.yxejkub();
            androidx.compose.ui.JQAVH jqavhUTIfLNK0 = androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh5, 0.0f, 1, null), null, false, 3, null), fEszJ2B0a, z10 ? fxz8mb.GU39Hcg.qLLw0g(8) : fEszJ2B0a3, fEszJ2B0a2, fEszJ2B0a3);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstQLLw0g = mY3jR3.qLLw0g();
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd2.oZ7qYn(), aAnYcstQLLw0g, sFMiYaMK94T, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUTIfLNK0);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR4.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR4.dUI84());
            Function2 function2AXYSYCVY = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR4.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH.MY3jR mY3jR5 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.layout.CWlPQz9u.aXYSYCVY(mY3jR5, androidx.compose.foundation.layout.FsJiNjAN.Min);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR3.osx7Pl0E(), false);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY);
            Function0 function0EszJ2B0a2 = mY3jR4.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn, mY3jR4.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhETQUrp = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.eImdmIyv(androidx.compose.foundation.layout.CWlPQz9u.aXYSYCVY(mY3jR5, androidx.compose.foundation.layout.FsJiNjAN.Max), fxz8mb.GU39Hcg.qLLw0g(231), 0.0f, 2, null), null, false, 3, null);
            if (message.oyaOvpOs()) {
                sFMiYaMK94T.rJCQt16(-470205517);
                jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(com.paytm.android.chat.utils.compose.LNd998w.zDWsfFRp(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(1), fxz8mb.GU39Hcg.qLLw0g(24), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.borderOffset1Strong, sFMiYaMK94T, 0), sFMiYaMK94T, 0)), "mlp-chat-generic-message-referral-container");
                sFMiYaMK94T.uYRSwDm();
                jqavh3 = jqavh5;
                sFMiYa2 = sFMiYaMK94T;
                z11 = 0;
            } else {
                sFMiYaMK94T.rJCQt16(-469729543);
                androidx.compose.ui.JQAVH jqavh6 = jqavh5;
                boolean zELbhX59K = message.eLbhX59K();
                if (!message.eLbhX59K() || message.rtsRj()) {
                    i13 = 0;
                    sFMiYaMK94T.rJCQt16(-1123516893);
                    jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.surface2, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(-1123524270);
                    i13 = 0;
                    jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.dim, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                }
                jqavh3 = jqavh6;
                z11 = i13;
                sFMiYa2 = sFMiYaMK94T;
                jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(com.paytm.android.chat.utils.compose.LNd998w.osx7Pl0E(mY3jR5, zELbhX59K, z10, jEszJ2B0a, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, i13), sFMiYaMK94T, i13), fWsnPLH, fWsnPLH2, fWsnPLH3, fxz8mb.GU39Hcg.qLLw0g(1), message.rtsRj()), "mlp-chat-generic-message-container");
                sFMiYa2.uYRSwDm();
            }
            androidx.compose.ui.JQAVH jqavhZPJpxWz = androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(jqavhETQUrp.ivfTYNl(jqavhEszJ2B0a), yse280u.XbU7b.eszJ2B0a(i22, sFMiYa2, z11 ? 1 : 0));
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd2.oZ7qYn(), mY3jR3.qLLw0g(), sFMiYa2, 48);
            int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, z11 ? 1 : 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhZPJpxWz);
            Function0 function0EszJ2B0a3 = mY3jR4.eszJ2B0a();
            if (sFMiYa2.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa2.rjljd6i();
            if (sFMiYa2.eImdmIyv()) {
                sFMiYa2.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYa2.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a2, mY3jR4.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR4.dUI84());
            Function2 function2AXYSYCVY3 = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR4.osx7Pl0E());
            sFMiYa2.rJCQt16(976927559);
            if (message.eLbhX59K() || (strOsx7Pl0E = znYtB8lYxejkub.osx7Pl0E()) == null || strOsx7Pl0E.length() == 0 || (strDUI84 = znYtB8lYxejkub.dUI84()) == null) {
                sFMiYa3 = sFMiYa2;
                i14 = 3;
            } else {
                i14 = 3;
                androidx.compose.runtime.SFMiYa sFMiYa4 = sFMiYa2;
                androidx.compose.material.HTDmd.aXYSYCVY(strDUI84, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR5, null, z11, 3, null), "mlp-chat-message_sender-name"), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralStrong, sFMiYa2, z11 ? 1 : 0), sFMiYa2, z11 ? 1 : 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).gA0EO(), sFMiYa4, 48, 0, 65528);
                sFMiYa3 = sFMiYa4;
                Unit unit = Unit.INSTANCE;
            }
            sFMiYa3.uYRSwDm();
            sFMiYa3.rJCQt16(976954353);
            String strIvfTYNl2 = znYtB8lYxejkub.ivfTYNl();
            if (strIvfTYNl2 == null || StringsKt.isBlank(strIvfTYNl2)) {
                znYtB8l = znYtB8lYxejkub;
                mY3jR = mY3jR5;
                i15 = i21;
                f10 = 0.0f;
                n1vNRFSd = message;
            } else {
                sFMiYa3.rJCQt16(976955137);
                String strDUI85 = znYtB8lYxejkub.dUI84();
                if (strDUI85 == null || strDUI85.length() == 0) {
                    i15 = i21;
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(z11 ? 1.0f : 0.0f);
                } else {
                    i15 = i21;
                    fQLLw0g = yse280u.XbU7b.eszJ2B0a(i15, sFMiYa3, z11 ? 1 : 0);
                }
                float f11 = fQLLw0g;
                sFMiYa3.uYRSwDm();
                mY3jR = mY3jR5;
                f10 = 0.0f;
                znYtB8l = znYtB8lYxejkub;
                n1vNRFSd = message;
                androidx.compose.material.HicDZW.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR5, 0.0f, f11, 0.0f, 0.0f, 13, null), 0.0f, 1, null), r11p5ikb.GU39Hcg.ivfTYNl(yse280u.XbU7b.eszJ2B0a(com.paytm.android.chat.O5Z56VT6.dimen_10, sFMiYa3, z11 ? 1 : 0)), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.surface2, sFMiYa3, z11 ? 1 : 0), sFMiYa3, z11 ? 1 : 0), 0L, null, 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-947661032, true, new MY3jR(n1vNRFSd, znYtB8l, context, fjjWA4N), sFMiYa3, 54), sFMiYa3, 1572864, 56);
            }
            sFMiYa3.uYRSwDm();
            String strOZ7qYn = znYtB8l.oZ7qYn();
            sFMiYa3.rJCQt16(977054012);
            if (strOZ7qYn != null && strOZ7qYn.length() != 0) {
                sFMiYa3.rJCQt16(977055334);
                String strDUI86 = znYtB8l.dUI84();
                float fQLLw0g2 = ((strDUI86 == null || strDUI86.length() == 0) && ((strIvfTYNl = znYtB8l.ivfTYNl()) == null || StringsKt.isBlank(strIvfTYNl))) ? fxz8mb.GU39Hcg.qLLw0g(z11 ? 1.0f : 0.0f) : yse280u.XbU7b.eszJ2B0a(i15, sFMiYa3, z11 ? 1 : 0);
                sFMiYa3.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(mY3jR, null, z11, i14, null), 0.0f, fQLLw0g2, 0.0f, 0.0f, 13, null), "mlp-chat-generic-message-title");
                androidx.compose.ui.text.ZTkvew3 zTkvew3EgsKh = ((Xc.W7Cnq5) sFMiYa3.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh();
                if (!n1vNRFSd.eLbhX59K() || n1vNRFSd.rtsRj()) {
                    sFMiYa3.rJCQt16(977079298);
                    i18 = Kc.AAnYcst.textNeutralStrong;
                } else {
                    sFMiYa3.rJCQt16(977075787);
                    i18 = Kc.AAnYcst.textUniversalInverseStrong;
                }
                long jEszJ2B0a2 = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(i18, sFMiYa3, z11 ? 1 : 0), sFMiYa3, z11 ? 1 : 0);
                sFMiYa3.uYRSwDm();
                androidx.compose.material.HTDmd.aXYSYCVY(strOZ7qYn, jqavhEszJ2B0a2, jEszJ2B0a2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3EgsKh, sFMiYa3, 0, 0, 65528);
            }
            sFMiYa3.uYRSwDm();
            String strZDWsfFRp = znYtB8l.zDWsfFRp();
            sFMiYa3.rJCQt16(977087913);
            if (strZDWsfFRp != null) {
                sFMiYa3.rJCQt16(977089339);
                String strOZ7qYn2 = znYtB8l.oZ7qYn();
                float fQLLw0g3 = (strOZ7qYn2 == null || strOZ7qYn2.length() == 0) ? fxz8mb.GU39Hcg.qLLw0g(z11 ? 1.0f : 0.0f) : yse280u.XbU7b.eszJ2B0a(i15, sFMiYa3, z11 ? 1 : 0);
                sFMiYa3.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(mY3jR, null, z11, i14, null), 0.0f, fQLLw0g3, 0.0f, 0.0f, 13, null), "mlp-chat-generic-message-description");
                androidx.compose.ui.text.LNd998w lNd998w4 = new androidx.compose.ui.text.LNd998w(strZDWsfFRp, null, null, 6, null);
                androidx.compose.ui.text.ZTkvew3 zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYa3.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                if (!n1vNRFSd.eLbhX59K() || n1vNRFSd.rtsRj()) {
                    sFMiYa3.rJCQt16(-2125109340);
                    i17 = Kc.AAnYcst.textNeutralStrong;
                } else {
                    sFMiYa3.rJCQt16(-2125112851);
                    i17 = Kc.AAnYcst.textUniversalInverseStrong;
                }
                long jEszJ2B0a3 = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(i17, sFMiYa3, z11 ? 1 : 0), sFMiYa3, z11 ? 1 : 0);
                sFMiYa3.uYRSwDm();
                androidx.compose.material.HTDmd.eLbhX59K(lNd998w4, jqavhEszJ2B0a3, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3EszJ2B0a, jEszJ2B0a3, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYa3, 0, 0, 131068);
                Unit unit2 = Unit.INSTANCE;
            }
            sFMiYa3.uYRSwDm();
            sFMiYa3.rJCQt16(977131006);
            List listELbhX59K = znYtB8l.eLbhX59K();
            if (listELbhX59K == null || listELbhX59K.isEmpty()) {
                i16 = 1;
                r10 = z11;
            } else {
                sFMiYa3.myMyVU(-270267587);
                sFMiYa3.myMyVU(-3687241);
                Object objSgXstV2 = sFMiYa3.sgXstV();
                if (objSgXstV2 == mY3jR2.eszJ2B0a()) {
                    objSgXstV2 = new androidx.constraintlayout.compose.XR9Xco();
                    sFMiYa3.z3luKc(objSgXstV2);
                }
                sFMiYa3.bzHsCEa();
                androidx.constraintlayout.compose.XR9Xco xR9Xco = (androidx.constraintlayout.compose.XR9Xco) objSgXstV2;
                sFMiYa3.myMyVU(-3687241);
                Object objSgXstV3 = sFMiYa3.sgXstV();
                if (objSgXstV3 == mY3jR2.eszJ2B0a()) {
                    objSgXstV3 = new androidx.constraintlayout.compose.Bv3FS();
                    sFMiYa3.z3luKc(objSgXstV3);
                }
                sFMiYa3.bzHsCEa();
                androidx.constraintlayout.compose.Bv3FS bv3FS2 = (androidx.constraintlayout.compose.Bv3FS) objSgXstV3;
                sFMiYa3.myMyVU(-3687241);
                Object objSgXstV4 = sFMiYa3.sgXstV();
                if (objSgXstV4 == mY3jR2.eszJ2B0a()) {
                    objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYa3.z3luKc(objSgXstV4);
                }
                sFMiYa3.bzHsCEa();
                androidx.compose.runtime.SFMiYa sFMiYa5 = sFMiYa3;
                Pair pairOsx7Pl0E = androidx.constraintlayout.compose.JQAVH.osx7Pl0E(257, bv3FS2, (androidx.compose.runtime.FjjWA4N) objSgXstV4, xR9Xco, sFMiYa5, 4544);
                sFMiYa3 = sFMiYa5;
                androidx.compose.ui.layout.UvR31Td uvR31Td = (androidx.compose.ui.layout.UvR31Td) pairOsx7Pl0E.component1();
                Function0 function0 = (Function0) pairOsx7Pl0E.component2();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR, z11, new HicDZW(xR9Xco), 1, null);
                boolean z12 = z11 ? 1 : 0;
                i16 = 1;
                androidx.compose.runtime.internal.MY3jR mY3jRAXYSYCVY = androidx.compose.runtime.internal.RFQ3AA8.aXYSYCVY(sFMiYa3, -819894182, true, new JQAVH(bv3FS2, 6, function0, n1vNRFSd, znYtB8l, jqavh3, onCTAClick));
                r10 = z12 ? 1 : 0;
                f10 = f10;
                androidx.compose.ui.layout.PGzD6265.eszJ2B0a(jqavhZDWsfFRp, mY3jRAXYSYCVY, uvR31Td, sFMiYa3, 48, 0);
                sFMiYa3.bzHsCEa();
            }
            sFMiYa3.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhETQUrp2 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, f10, i16, null), null, r10, i14, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR3.eLbhX59K(), r10);
            int iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, r10);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYa3.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhETQUrp2);
            Function0 function0EszJ2B0a4 = mY3jR4.eszJ2B0a();
            if (sFMiYa3.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa3.rjljd6i();
            if (sFMiYa3.eImdmIyv()) {
                sFMiYa3.rrOpSI(function0EszJ2B0a4);
            } else {
                sFMiYa3.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a4 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa3);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn2, mY3jR4.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR4.dUI84());
            Function2 function2AXYSYCVY4 = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E4, mY3jR4.osx7Pl0E());
            JmXmcSi.uYRSwDm(mY3jR, message.jAM6dcNA(), null, message.eLbhX59K(), false, 0L, sFMiYa3, 390, 48);
            sFMiYa3.dUI84();
            sFMiYa3.dUI84();
            sFMiYa3.dUI84();
            sFMiYa3.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh3;
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa3.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.ZQB7k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VX4rr.zDWsfFRp(jqavh4, message, z10, onCTAClick, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void ivfTYNl(final androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-249327443);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i12 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (i13 != 0) {
                jqavh = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-249327443, i12, -1, "com.paytm.android.chat.ui.components.message.LoadingAnimation (GenericMessage.kt:427)");
            }
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84(), sFMiYaMK94T, 54);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh);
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
            com.paytm.android.chat.ui.components.common.NUIvmoc.zDWsfFRp(com.paytm.android.chat.H8UuVVi.paytm_loader, false, false, 0, false, IntCompanionObject.MAX_VALUE, androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(com.paytm.android.chat.O5Z56VT6.dimen_20, sFMiYaMK94T, 0)), sFMiYaMK94T, 196608, 30);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.ZTkvew3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VX4rr.osx7Pl0E(jqavh, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit osx7Pl0E(androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        ivfTYNl(jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit zDWsfFRp(androidx.compose.ui.JQAVH jqavh, com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd n1vNRFSd, boolean z10, Function2 function2, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        eLbhX59K(jqavh, n1vNRFSd, z10, function2, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }
}
