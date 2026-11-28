package net.one97.paytm.passbook.common.compose;

import android.content.Context;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import easypay.manager.Constants;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.utility.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class UvR31Td {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Context context, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            net.one97.paytm.passbook.v2.util.JQAVH.uTIfLNK0(this.$context, "zero_txn_red_carpet_box_visible", null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Unit dUI84(Context context) {
        net.one97.paytm.passbook.v2.util.JQAVH.eszJ2B0a(GTMLoader.eszJ2B0a.bsO5Vo(), context);
        net.one97.paytm.passbook.v2.util.JQAVH.uTIfLNK0(context, "zero_txn_red_carpet_box_clicked", null);
        return Unit.INSTANCE;
    }

    public static final void ivfTYNl(androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1926861669);
        if (i10 == 0 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1926861669, i10, -1, "net.one97.paytm.passbook.common.compose.PaymentHistoryNoDataView (PaymentHistoryNoDataView.kt:40)");
            }
            final Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            Unit unit = Unit.INSTANCE;
            sFMiYaMK94T.rJCQt16(1478625605);
            boolean zANB31q = sFMiYaMK94T.aNB31q(context);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new MY3jR(context, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(unit, (Function2) objSgXstV, sFMiYaMK94T, 6);
            sFMiYaMK94T.rJCQt16(1478630200);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            androidx.compose.foundation.interaction.VVpVRy vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1478632278);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = GTMLoader.eszJ2B0a.rE2D9ww();
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            String str = (String) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_unlock_reward_action, sFMiYaMK94T, 0);
            final String strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_empty_state_unlock, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f10 = 24;
            androidx.compose.ui.JQAVH jqavhZPJpxWz = androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10));
            sFMiYaMK94T.rJCQt16(1478648113);
            boolean zANB31q2 = sFMiYaMK94T.aNB31q(context);
            Object objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (zANB31q2 || objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.RNKsLmd
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UvR31Td.dUI84(context);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhZPJpxWz, vVpVRy, null, false, strAXYSYCVY, null, (Function0) objSgXstV4, 20, null);
            sFMiYaMK94T.rJCQt16(1478656932);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(strAXYSYCVY2);
            Object objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV5 == mY3jR.eszJ2B0a()) {
                objSgXstV5 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.I1KGSb0S
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UvR31Td.oZ7qYn(strAXYSYCVY2, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY, false, (Function1) objSgXstV5, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84(), sFMiYaMK94T, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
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
            com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a.oZ7qYn(str, null, null, yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_empty_state, sFMiYaMK94T, 0), androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(Constants.ACTION_NB_PREVIOUS_BTN_CLICKED)), null, null, null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl(), 0.0f, null, null, sFMiYaMK94T, 100687878, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 3814);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYaMK94T, 6);
            androidx.compose.material.HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_unlock_reward, sFMiYaMK94T, 0), null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).wtGiK9b(), sFMiYaMK94T, 0, 0, 65018);
            sFMiYaMK94T = sFMiYaMK94T;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYaMK94T, 6);
            sFMiYaMK94T.rJCQt16(-279846224);
            boolean zANB31q3 = sFMiYaMK94T.aNB31q(context);
            Object objSgXstV6 = sFMiYaMK94T.sgXstV();
            if (zANB31q3 || objSgXstV6 == mY3jR.eszJ2B0a()) {
                objSgXstV6 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.UjGBKKw
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UvR31Td.rjljd6i(context);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.material3.GU39Hcg.eszJ2B0a((Function0) objSgXstV6, null, false, r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10)), androidx.compose.material3.XbU7b.eszJ2B0a.aXYSYCVY(net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.backgroundPrimaryStrong, sFMiYaMK94T, 0), 0L, 0L, 0L, sFMiYaMK94T, androidx.compose.material3.XbU7b.yxejkub << 12, 14), null, null, androidx.compose.foundation.layout.Db8eU7XV.aXYSYCVY(fxz8mb.GU39Hcg.qLLw0g(32), fxz8mb.GU39Hcg.qLLw0g(8)), null, AAnYcst.eszJ2B0a.eszJ2B0a(), sFMiYaMK94T, 817889280, 358);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.QChIE25g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UvR31Td.osx7Pl0E(i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit oZ7qYn(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }

    public static final Unit osx7Pl0E(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        ivfTYNl(sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit rjljd6i(Context context) {
        net.one97.paytm.passbook.v2.util.JQAVH.eszJ2B0a(GTMLoader.eszJ2B0a.bsO5Vo(), context);
        net.one97.paytm.passbook.v2.util.JQAVH.uTIfLNK0(context, "zero_txn_red_carpet_box_clicked", null);
        return Unit.INSTANCE;
    }
}
