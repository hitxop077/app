package net.one97.paytm.moneytransfer.eas_revamp.components;

import com.paytm.network.utils.RedirectTrail;
import easypay.manager.Constants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class B7jyquGm {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function2 {
        public final /* synthetic */ boolean gmzPK;
        public final /* synthetic */ androidx.compose.foundation.layout.CPitRVD njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas_revamp.components.B7jyquGm$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1653MY3jR implements Function2 {
            public final /* synthetic */ androidx.compose.foundation.layout.CPitRVD njNibPNp;
            public final /* synthetic */ boolean vo5p9AUA;

            public C1653MY3jR(androidx.compose.foundation.layout.CPitRVD cPitRVD, boolean z10) {
                this.njNibPNp = cPitRVD;
                this.vo5p9AUA = z10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit eLbhX59K(androidx.compose.ui.semantics.XR9Xco semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "consent-cb");
                return Unit.INSTANCE;
            }

            public final void aXYSYCVY(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1175092826, i10, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.CustomCheckbox.<anonymous>.<anonymous>.<anonymous> (CustomCheckbox.kt:63)");
                }
                androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
                sFMiYa.rJCQt16(1351830057);
                Object objSgXstV = sFMiYa.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.MkXy0K3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return B7jyquGm.MY3jR.C1653MY3jR.eLbhX59K((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                sFMiYa.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhOsx7Pl0E, false, (Function1) objSgXstV, 1, null);
                androidx.compose.foundation.layout.CPitRVD cPitRVD = this.njNibPNp;
                boolean z10 = this.vo5p9AUA;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8IvfTYNl, false);
                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhZDWsfFRp);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
                if (sFMiYa.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa.rjljd6i();
                if (sFMiYa.eImdmIyv()) {
                    sFMiYa.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYa.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.animation.HicDZW.ivfTYNl(cPitRVD, z10, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(androidx.compose.animation.core.JQAVH.uYRSwDm(Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN, 0, null, 6, null), 0.0f, 2, null), androidx.compose.animation.Jg4Z0Io9.rJCQt16(androidx.compose.animation.core.JQAVH.uYRSwDm(Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN, 0, null, 6, null), 0.0f, 2, null), null, ANa7XE.eszJ2B0a.eszJ2B0a(), sFMiYa, 1600512, 18);
                sFMiYa.dUI84();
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

        public MY3jR(androidx.compose.foundation.layout.CPitRVD cPitRVD, String str, boolean z10) {
            this.njNibPNp = cPitRVD;
            this.vo5p9AUA = str;
            this.gmzPK = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit eLbhX59K(androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "consent-cb-text");
            return Unit.INSTANCE;
        }

        public final void aXYSYCVY(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(165849377, i10, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.CustomCheckbox.<anonymous>.<anonymous> (CustomCheckbox.kt:56)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.material3.CPitRVD.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(20)), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(2)), androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl(), 0L, 0.0f, 0.0f, androidx.compose.foundation.Lx1jI.eszJ2B0a(fxz8mb.GU39Hcg.qLLw0g(1), C7hy1o.uYRSwDm(Kc.AAnYcst.borderPrimaryMedium, sFMiYa, 0)), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1175092826, true, new C1653MY3jR(this.njNibPNp, this.gmzPK), sFMiYa, 54), sFMiYa, 12583302, 56);
            androidx.compose.ui.JQAVH jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(this.njNibPNp, mY3jR, 1.0f, false, 2, null), fxz8mb.GU39Hcg.qLLw0g(8), 0.0f, 2, null);
            sFMiYa.rJCQt16(-111590929);
            Object objSgXstV = sFMiYa.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.CadWAic
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return B7jyquGm.MY3jR.eLbhX59K((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(this.vo5p9AUA, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN, false, (Function1) objSgXstV, 1, null), C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralModerate, sFMiYa, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, ((Xc.W7Cnq5) sFMiYa.gA0EO(Xc.XbU7b.uYRSwDm())).n84TFkA9(), sFMiYa, 0, 3072, 57336);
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

    public static final void eLbhX59K(final androidx.compose.ui.JQAVH modifier, final boolean z10, final String checkBoxText, final Function1 onCheckedChange, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(checkBoxText, "checkBoxText");
        Intrinsics.checkNotNullParameter(onCheckedChange, "onCheckedChange");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-163630395);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(modifier) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.rtsRj(z10) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(checkBoxText) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onCheckedChange) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        int i12 = i11;
        if ((i12 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-163630395, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.CustomCheckbox (CustomCheckbox.kt:39)");
            }
            androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.selection.LNd998w.eLbhX59K(modifier, z10, false, androidx.compose.ui.semantics.W7Cnq5.oZ7qYn(androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.aXYSYCVY()), onCheckedChange, 2, null);
            sFMiYaMK94T.rJCQt16(-751934807);
            boolean z11 = ((i12 & 896) == 256) | ((i12 & 112) == 32);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z11 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.XaeRKn
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return B7jyquGm.zDWsfFRp(checkBoxText, z10, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhELbhX59K, false, (Function1) objSgXstV, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.runtime.LksRT6.eszJ2B0a(androidx.compose.material3.AfGFIA.eszJ2B0a().zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(0))), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(165849377, true, new MY3jR(androidx.compose.foundation.layout.BcXKTU.eszJ2B0a, checkBoxText, z10), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.F2eIDhA8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return B7jyquGm.ivfTYNl(modifier, z10, checkBoxText, onCheckedChange, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit ivfTYNl(androidx.compose.ui.JQAVH jqavh, boolean z10, String str, Function1 function1, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        eLbhX59K(jqavh, z10, str, function1, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit zDWsfFRp(String str, boolean z10, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "consent-cb-row");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        androidx.compose.ui.semantics.AXWzg4r.iQPti(semantics, z10 ? "Checked" : "Unchecked");
        return Unit.INSTANCE;
    }
}
