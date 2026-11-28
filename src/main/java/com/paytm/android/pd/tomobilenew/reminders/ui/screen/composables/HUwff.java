package com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.platform.S9Hj6Bxi;
import com.paytm.android.pd.tobank.states.ComposeList;
import com.paytm.network.utils.RedirectTrail;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class HUwff {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $animate$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(androidx.compose.runtime.FjjWA4N fjjWA4N, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$animate$delegate = fjjWA4N;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$animate$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            HUwff.q1ORKN(this.$animate$delegate, true);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $showTitle$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.compose.runtime.FjjWA4N fjjWA4N, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$showTitle$delegate = fjjWA4N;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$showTitle$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(500L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            HUwff.oZ7qYn(this.$showTitle$delegate, true);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final boolean dUI84(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    public static final Unit ivfTYNl(String str, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        zDWsfFRp(str, jqavh, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final void oZ7qYn(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    public static final void osx7Pl0E(final p674w4.HicDZW hicDZW, final float f10, final Function0 function0, final Function2 function2, final Function2 function3, final Function1 function1, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        Function0 function4;
        androidx.compose.animation.core.ItX6BnZf itX6BnZf;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1580355134);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(hicDZW) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.oyaOvpOs(f10) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            function4 = function0;
            i11 |= sFMiYaMK94T.aNB31q(function4) ? 256 : 128;
        } else {
            function4 = function0;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function2) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i10 & 24576) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function3) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function1) ? 131072 : 65536;
        }
        if ((74899 & i11) == 74898 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1580355134, i11, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.SuggestedReminders (ZeroStateScreen.kt:211)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f11 = 20;
            float f12 = 16;
            androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.animation.Bv3FS.aXYSYCVY(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), null, false, 3, null), null, null, 3, null), r11p5ikb.GU39Hcg.dUI84(fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 0.0f, 12, null)), yse280u.AAnYcst.eszJ2B0a(com.paytm.android.pd.tomobile.W7Cnq5.ivfTYNl(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), sFMiYaMK94T, 0), null, 2, null), 0.0f, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f12), 7, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84(), sFMiYaMK94T, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(1522340008);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR3 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR3.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            Unit unit = Unit.INSTANCE;
            sFMiYaMK94T.rJCQt16(1522342085);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR3.eszJ2B0a()) {
                itX6BnZf = null;
                objSgXstV2 = new MY3jR(fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                itX6BnZf = null;
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(unit, (Function2) objSgXstV2, sFMiYaMK94T, 6);
            androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt6, dUI84(fjjWA4N), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(androidx.compose.animation.core.JQAVH.uYRSwDm(800, 1000, itX6BnZf, 4, itX6BnZf), 0.0f, 2, itX6BnZf), null, null, LNd998w.eszJ2B0a.eszJ2B0a(), sFMiYaMK94T, 1575942, 26);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f12)), sFMiYaMK94T, 6);
            ZTkvew3.qLLw0g(fxz8mb.GU39Hcg.qLLw0g((float) (((double) f10) * 0.7d)), hicDZW.osx7Pl0E(), androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, itX6BnZf), 0.0f, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(((Boolean) sFMiYaMK94T.gA0EO(com.paytm.android.pd.tobank.ui.IMpOqqn.osx7Pl0E())).booleanValue() ? 0 : 40), 7, null), function4, function2, function3, function1, sFMiYaMK94T, (i11 << 3) & 4193280, 0);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.MCUSO
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HUwff.rjljd6i(hicDZW, f10, function0, function2, function3, function1, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void q1ORKN(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    public static final boolean qLLw0g(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    public static final Unit rjljd6i(p674w4.HicDZW hicDZW, float f10, Function0 function0, Function2 function2, Function2 function3, Function1 function1, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        osx7Pl0E(hicDZW, f10, function0, function2, function3, function1, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final boolean uTIfLNK0(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    public static final Unit uYRSwDm(p674w4.HicDZW hicDZW, androidx.compose.ui.JQAVH jqavh, Function1 function1, Function2 function2, Function2 function3, Function1 function4, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        zPJpxWz(hicDZW, jqavh, function1, function2, function3, function4, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x005b  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x008e  */
    /* JADX WARN: Code duplicated, block: B:41:0x009a  */
    /* JADX WARN: Code duplicated, block: B:42:0x009e  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:50:0x0127  */
    /* JADX WARN: Code duplicated, block: B:53:0x0133  */
    /* JADX WARN: Code duplicated, block: B:54:0x0137  */
    /* JADX WARN: Code duplicated, block: B:57:0x0156  */
    /* JADX WARN: Code duplicated, block: B:59:0x0164  */
    /* JADX WARN: Code duplicated, block: B:62:0x018d  */
    /* JADX WARN: Code duplicated, block: B:65:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:66:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:69:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:73:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    public static final void zDWsfFRp(final String str, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        final androidx.compose.ui.JQAVH jqavh2;
        androidx.compose.ui.JQAVH jqavh3;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        Object objSgXstV;
        String strELbhX59K;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-63630175);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(str) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 == 0) {
            if ((i10 & 48) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            if ((i12 & 19) == 18 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i13 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-63630175, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.GradientText (ZeroStateScreen.kt:264)");
                }
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR.ivfTYNl(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                function2AXYSYCVY = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.animation.Bv3FS.aXYSYCVY(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, androidx.compose.animation.core.ZKBAd.osx7Pl0E(), 2, null), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(25), 0.0f, 2, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), mY3jR.dUI84(), sFMiYaMK94T, 48);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN);
                function0EszJ2B0a2 = mY3jR2.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a, mY3jR2.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR2.dUI84());
                function2AXYSYCVY2 = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-334910395);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(androidx.compose.ui.graphics.BcXKTU.Companion, CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4282504672L)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4284749282L))}), 0L, 0L, 0, 14, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.ui.graphics.BcXKTU bcXKTU = (androidx.compose.ui.graphics.BcXKTU) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(androidx.compose.animation.Bv3FS.aXYSYCVY(mY3jR3, androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, androidx.compose.animation.core.ZKBAd.osx7Pl0E(), 2, null), null, 2, null), "zeroStateTitle");
                sFMiYaMK94T.rJCQt16(-334893423);
                if (str.length() > 0) {
                    strELbhX59K = yse280u.JQAVH.eLbhX59K(p760z3.VI3TfJlk.pd_reminder_zero_state_name, new Object[]{str}, sFMiYaMK94T, 0);
                } else {
                    strELbhX59K = "";
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavh4 = jqavh3;
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(strELbhX59K, jqavhEszJ2B0a, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.eLbhX59K(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).nyeBEo(), bcXKTU, 0.0f, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 33554430, null), sFMiYa2, 0, 0, 65532);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(4)), sFMiYa2, 6);
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_reminder_zero_state_subtext, sFMiYa2, 0), S9Hj6Bxi.eszJ2B0a(mY3jR3, "zeroStateSubtitle"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.eLbhX59K(((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).eImdmIyv(), bcXKTU, 0.0f, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a(), 0, 0L, null, null, null, 0, 0, null, 33488894, null), sFMiYa2, 48, 0, 65532);
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh2 = jqavh4;
            } else {
                sFMiYaMK94T.qLLw0g();
                sFMiYa2 = sFMiYaMK94T;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.OhhnIqrf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return HUwff.ivfTYNl(str, jqavh2, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        jqavh2 = jqavh;
        if ((i12 & 19) == 18) {
            if (i13 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-63630175, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.GradientText (ZeroStateScreen.kt:264)");
            }
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR4 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR4.ivfTYNl(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR5.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn2, mY3jR5.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR5.dUI84());
            function2AXYSYCVY = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR5.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.ui.JQAVH.MY3jR mY3jR6 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhQ1ORKN2 = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.animation.Bv3FS.aXYSYCVY(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR6, 0.0f, 1, null), androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, androidx.compose.animation.core.ZKBAd.osx7Pl0E(), 2, null), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(25), 0.0f, 2, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), mY3jR4.dUI84(), sFMiYaMK94T, 48);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN2);
            function0EszJ2B0a2 = mY3jR5.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a2, mY3jR5.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp4, mY3jR5.dUI84());
            function2AXYSYCVY2 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E4, mY3jR5.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-334910395);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(androidx.compose.ui.graphics.BcXKTU.Companion, CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4282504672L)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4284749282L))}), 0L, 0L, 0, 14, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.ui.graphics.BcXKTU bcXKTU2 = (androidx.compose.ui.graphics.BcXKTU) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = S9Hj6Bxi.eszJ2B0a(androidx.compose.animation.Bv3FS.aXYSYCVY(mY3jR6, androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, androidx.compose.animation.core.ZKBAd.osx7Pl0E(), 2, null), null, 2, null), "zeroStateTitle");
            sFMiYaMK94T.rJCQt16(-334893423);
            if (str.length() > 0) {
                strELbhX59K = yse280u.JQAVH.eLbhX59K(p760z3.VI3TfJlk.pd_reminder_zero_state_name, new Object[]{str}, sFMiYaMK94T, 0);
            } else {
                strELbhX59K = "";
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavh5 = jqavh3;
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(strELbhX59K, jqavhEszJ2B0a2, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.eLbhX59K(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).nyeBEo(), bcXKTU2, 0.0f, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 33554430, null), sFMiYa2, 0, 0, 65532);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(4)), sFMiYa2, 6);
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_reminder_zero_state_subtext, sFMiYa2, 0), S9Hj6Bxi.eszJ2B0a(mY3jR6, "zeroStateSubtitle"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.eLbhX59K(((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).eImdmIyv(), bcXKTU2, 0.0f, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a(), 0, 0L, null, null, null, 0, 0, null, 33488894, null), sFMiYa2, 48, 0, 65532);
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh2 = jqavh5;
        } else {
            if (i13 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-63630175, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.GradientText (ZeroStateScreen.kt:264)");
            }
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR7 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR7.ivfTYNl(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR8 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR8.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn3, mY3jR8.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR8.dUI84());
            function2AXYSYCVY = mY3jR8.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR8.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.ui.JQAVH.MY3jR mY3jR9 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhQ1ORKN3 = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.animation.Bv3FS.aXYSYCVY(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR9, 0.0f, 1, null), androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, androidx.compose.animation.core.ZKBAd.osx7Pl0E(), 2, null), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(25), 0.0f, 2, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), mY3jR7.dUI84(), sFMiYaMK94T, 48);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN3);
            function0EszJ2B0a2 = mY3jR8.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a3, mY3jR8.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp6, mY3jR8.dUI84());
            function2AXYSYCVY2 = mY3jR8.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E6, mY3jR8.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-334910395);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(androidx.compose.ui.graphics.BcXKTU.Companion, CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4282504672L)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4284749282L))}), 0L, 0L, 0, 14, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.ui.graphics.BcXKTU bcXKTU3 = (androidx.compose.ui.graphics.BcXKTU) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = S9Hj6Bxi.eszJ2B0a(androidx.compose.animation.Bv3FS.aXYSYCVY(mY3jR9, androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, androidx.compose.animation.core.ZKBAd.osx7Pl0E(), 2, null), null, 2, null), "zeroStateTitle");
            sFMiYaMK94T.rJCQt16(-334893423);
            if (str.length() > 0) {
                strELbhX59K = yse280u.JQAVH.eLbhX59K(p760z3.VI3TfJlk.pd_reminder_zero_state_name, new Object[]{str}, sFMiYaMK94T, 0);
            } else {
                strELbhX59K = "";
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavh6 = jqavh3;
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(strELbhX59K, jqavhEszJ2B0a3, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.eLbhX59K(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).nyeBEo(), bcXKTU3, 0.0f, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 33554430, null), sFMiYa2, 0, 0, 65532);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR9, fxz8mb.GU39Hcg.qLLw0g(4)), sFMiYa2, 6);
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_reminder_zero_state_subtext, sFMiYa2, 0), S9Hj6Bxi.eszJ2B0a(mY3jR9, "zeroStateSubtitle"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.eLbhX59K(((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).eImdmIyv(), bcXKTU3, 0.0f, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a(), 0, 0L, null, null, null, 0, 0, null, 33488894, null), sFMiYa2, 48, 0, 65532);
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh2 = jqavh6;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.OhhnIqrf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HUwff.ivfTYNl(str, jqavh2, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0065  */
    /* JADX WARN: Code duplicated, block: B:27:0x0068  */
    /* JADX WARN: Code duplicated, block: B:29:0x006c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0072  */
    /* JADX WARN: Code duplicated, block: B:32:0x0075  */
    /* JADX WARN: Code duplicated, block: B:36:0x007c  */
    /* JADX WARN: Code duplicated, block: B:37:0x007f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0083  */
    /* JADX WARN: Code duplicated, block: B:41:0x0089  */
    /* JADX WARN: Code duplicated, block: B:42:0x008c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0093  */
    /* JADX WARN: Code duplicated, block: B:47:0x0096  */
    /* JADX WARN: Code duplicated, block: B:49:0x009a  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00db  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:78:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:81:0x011e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0124  */
    /* JADX WARN: Code duplicated, block: B:85:0x012e  */
    /* JADX WARN: Code duplicated, block: B:86:0x0130  */
    /* JADX WARN: Code duplicated, block: B:90:0x0152  */
    /* JADX WARN: Code duplicated, block: B:91:0x0158  */
    /* JADX WARN: Code duplicated, block: B:94:0x016f  */
    /* JADX WARN: Code duplicated, block: B:97:0x01a6  */
    public static final void zPJpxWz(final p674w4.HicDZW state, androidx.compose.ui.JQAVH jqavh, final Function1 onCreateNewReminderClicked, final Function2 onSetReminderClicked, final Function2 onRemoveSuggestedReminder, final Function1 onSuggestedReminderCardClicked, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        int i14;
        int i15;
        int i16;
        androidx.compose.ui.JQAVH jqavh3;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        androidx.compose.runtime.FjjWA4N fjjWA4N;
        boolean zMTWLV;
        Object objSgXstV2;
        boolean z10;
        double d10;
        Object objSgXstV3;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh4;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onCreateNewReminderClicked, "onCreateNewReminderClicked");
        Intrinsics.checkNotNullParameter(onSetReminderClicked, "onSetReminderClicked");
        Intrinsics.checkNotNullParameter(onRemoveSuggestedReminder, "onRemoveSuggestedReminder");
        Intrinsics.checkNotNullParameter(onSuggestedReminderCardClicked, "onSuggestedReminderCardClicked");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1969739697);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(state) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i17 = i11 & 2;
        if (i17 == 0) {
            if ((i10 & 48) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            if ((i11 & 4) != 0) {
                i12 |= 384;
            } else if ((i10 & 384) == 0) {
                if (sFMiYaMK94T.aNB31q(onCreateNewReminderClicked)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i12 |= i13;
            }
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (sFMiYaMK94T.aNB31q(onSetReminderClicked)) {
                    i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i14;
            }
            if ((i11 & 16) != 0) {
                i12 |= 24576;
            } else if ((i10 & 24576) == 0) {
                if (sFMiYaMK94T.aNB31q(onRemoveSuggestedReminder)) {
                    i15 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i15 = 8192;
                }
                i12 |= i15;
            }
            if ((i11 & 32) != 0) {
                i12 |= 196608;
            } else if ((i10 & 196608) == 0) {
                if (sFMiYaMK94T.aNB31q(onSuggestedReminderCardClicked)) {
                    i16 = 131072;
                } else {
                    i16 = 65536;
                }
                i12 |= i16;
            }
            if ((74899 & i12) == 74898 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1969739697, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ZeroStateScreen (ZeroStateScreen.kt:67)");
                }
                sFMiYaMK94T.rJCQt16(1753245326);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                ComposeList composeListOsx7Pl0E = state.osx7Pl0E();
                sFMiYaMK94T.rJCQt16(1753247356);
                zMTWLV = sFMiYaMK94T.mTWLV(composeListOsx7Pl0E);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV || objSgXstV2 == mY3jR.eszJ2B0a()) {
                    if (state.osx7Pl0E().size() > 1) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objSgXstV2 = AWBQ0Hz.ivfTYNl(Boolean.valueOf(z10), null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                androidx.compose.runtime.FjjWA4N fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                if (((Boolean) sFMiYaMK94T.gA0EO(com.paytm.android.pd.tobank.ui.IMpOqqn.osx7Pl0E())).booleanValue()) {
                    d10 = 0.8d;
                } else {
                    d10 = 0.7d;
                }
                Unit unit = Unit.INSTANCE;
                sFMiYaMK94T.rJCQt16(1753254058);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new AAnYcst(fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(unit, (Function2) objSgXstV3, sFMiYaMK94T, 6);
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null);
                androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(977608249, true, new RFQ3AA8(state, d10, fjjWA4N, fjjWA4N2, onCreateNewReminderClicked, onSetReminderClicked, onRemoveSuggestedReminder, onSuggestedReminderCardClicked), sFMiYaMK94T, 54);
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(jqavhOsx7Pl0E, null, false, mY3jRIvfTYNl, sFMiYa2, 3072, 6);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
            } else {
                sFMiYaMK94T.qLLw0g();
                jqavh4 = jqavh2;
                sFMiYa2 = sFMiYaMK94T;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Ctz0A
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return HUwff.uYRSwDm(state, jqavh4, onCreateNewReminderClicked, onSetReminderClicked, onRemoveSuggestedReminder, onSuggestedReminderCardClicked, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        jqavh2 = jqavh;
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            if (sFMiYaMK94T.aNB31q(onCreateNewReminderClicked)) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i12 |= i13;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            if (sFMiYaMK94T.aNB31q(onSetReminderClicked)) {
                i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
            } else {
                i14 = RedirectTrail.MAX_SERIALIZED_LEN;
            }
            i12 |= i14;
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            if (sFMiYaMK94T.aNB31q(onRemoveSuggestedReminder)) {
                i15 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
            } else {
                i15 = 8192;
            }
            i12 |= i15;
        }
        if ((i11 & 32) != 0) {
            i12 |= 196608;
        } else if ((i10 & 196608) == 0) {
            if (sFMiYaMK94T.aNB31q(onSuggestedReminderCardClicked)) {
                i16 = 131072;
            } else {
                i16 = 65536;
            }
            i12 |= i16;
        }
        if ((74899 & i12) == 74898) {
            if (i17 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1969739697, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ZeroStateScreen (ZeroStateScreen.kt:67)");
            }
            sFMiYaMK94T.rJCQt16(1753245326);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            ComposeList composeListOsx7Pl0E2 = state.osx7Pl0E();
            sFMiYaMK94T.rJCQt16(1753247356);
            zMTWLV = sFMiYaMK94T.mTWLV(composeListOsx7Pl0E2);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                if (state.osx7Pl0E().size() > 1) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objSgXstV2 = AWBQ0Hz.ivfTYNl(Boolean.valueOf(z10), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                if (state.osx7Pl0E().size() > 1) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objSgXstV2 = AWBQ0Hz.ivfTYNl(Boolean.valueOf(z10), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            if (((Boolean) sFMiYaMK94T.gA0EO(com.paytm.android.pd.tobank.ui.IMpOqqn.osx7Pl0E())).booleanValue()) {
                d10 = 0.8d;
            } else {
                d10 = 0.7d;
            }
            Unit unit2 = Unit.INSTANCE;
            sFMiYaMK94T.rJCQt16(1753254058);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new AAnYcst(fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(unit2, (Function2) objSgXstV3, sFMiYaMK94T, 6);
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null);
            androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl2 = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(977608249, true, new RFQ3AA8(state, d10, fjjWA4N, fjjWA4N3, onCreateNewReminderClicked, onSetReminderClicked, onRemoveSuggestedReminder, onSuggestedReminderCardClicked), sFMiYaMK94T, 54);
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(jqavhOsx7Pl0E2, null, false, mY3jRIvfTYNl2, sFMiYa2, 3072, 6);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh3;
        } else {
            if (i17 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1969739697, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ZeroStateScreen (ZeroStateScreen.kt:67)");
            }
            sFMiYaMK94T.rJCQt16(1753245326);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            ComposeList composeListOsx7Pl0E3 = state.osx7Pl0E();
            sFMiYaMK94T.rJCQt16(1753247356);
            zMTWLV = sFMiYaMK94T.mTWLV(composeListOsx7Pl0E3);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                if (state.osx7Pl0E().size() > 1) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objSgXstV2 = AWBQ0Hz.ivfTYNl(Boolean.valueOf(z10), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                if (state.osx7Pl0E().size() > 1) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objSgXstV2 = AWBQ0Hz.ivfTYNl(Boolean.valueOf(z10), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N4 = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            if (((Boolean) sFMiYaMK94T.gA0EO(com.paytm.android.pd.tobank.ui.IMpOqqn.osx7Pl0E())).booleanValue()) {
                d10 = 0.8d;
            } else {
                d10 = 0.7d;
            }
            Unit unit3 = Unit.INSTANCE;
            sFMiYaMK94T.rJCQt16(1753254058);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new AAnYcst(fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(unit3, (Function2) objSgXstV3, sFMiYaMK94T, 6);
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null);
            androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl3 = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(977608249, true, new RFQ3AA8(state, d10, fjjWA4N, fjjWA4N4, onCreateNewReminderClicked, onSetReminderClicked, onRemoveSuggestedReminder, onSuggestedReminderCardClicked), sFMiYaMK94T, 54);
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(jqavhOsx7Pl0E3, null, false, mY3jRIvfTYNl3, sFMiYa2, 3072, 6);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh3;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Ctz0A
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HUwff.uYRSwDm(state, jqavh4, onCreateNewReminderClicked, onSetReminderClicked, onRemoveSuggestedReminder, onSuggestedReminderCardClicked, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Function3 {
        public final /* synthetic */ Function2 fdmP9GD;
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N gmzPK;
        public final /* synthetic */ p674w4.HicDZW njNibPNp;
        public final /* synthetic */ Function1 pz7TsV;
        public final /* synthetic */ double vo5p9AUA;
        public final /* synthetic */ Function2 vskcqLTQ;
        public final /* synthetic */ Function1 xINpNt2d;
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements Function3 {
            public final /* synthetic */ Function1 fdmP9GD;
            public final /* synthetic */ Function1 gmzPK;
            public final /* synthetic */ p674w4.HicDZW njNibPNp;
            public final /* synthetic */ float vo5p9AUA;
            public final /* synthetic */ Function2 xINpNt2d;
            public final /* synthetic */ Function2 zYD7SXW6;

            public AAnYcst(p674w4.HicDZW hicDZW, float f10, Function1 function1, Function2 function2, Function2 function3, Function1 function4) {
                this.njNibPNp = hicDZW;
                this.vo5p9AUA = f10;
                this.gmzPK = function1;
                this.zYD7SXW6 = function2;
                this.xINpNt2d = function3;
                this.fdmP9GD = function4;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit eLbhX59K(Function1 function1) {
                function1.invoke(p615u4.MY3jR.SUGGESTION_LIST);
                return Unit.INSTANCE;
            }

            public final void aXYSYCVY(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(219411274, i10, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ZeroStateScreen.<anonymous>.<anonymous> (ZeroStateScreen.kt:169)");
                }
                p674w4.HicDZW hicDZW = this.njNibPNp;
                float f10 = this.vo5p9AUA;
                sFMiYa.rJCQt16(-987037841);
                boolean zMTWLV = sFMiYa.mTWLV(this.gmzPK);
                final Function1 function1 = this.gmzPK;
                Object objSgXstV = sFMiYa.sgXstV();
                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.PI2oT3rO
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return HUwff.RFQ3AA8.AAnYcst.eLbhX59K(function1);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                sFMiYa.uYRSwDm();
                HUwff.osx7Pl0E(hicDZW, f10, (Function0) objSgXstV, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, sFMiYa, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                aXYSYCVY((androidx.compose.animation.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function3 {
            public final /* synthetic */ p674w4.HicDZW njNibPNp;
            public final /* synthetic */ Function1 vo5p9AUA;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class AAnYcst implements Function3 {
                public final /* synthetic */ Function1 njNibPNp;

                public AAnYcst(Function1 function1) {
                    this.njNibPNp = function1;
                }

                public static final Unit eLbhX59K(Function1 function1) {
                    function1.invoke(p615u4.MY3jR.NO_SUGGESTION_PLACE_HOLDER);
                    return Unit.INSTANCE;
                }

                public final void aXYSYCVY(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1341697965, i10, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ZeroStateScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ZeroStateScreen.kt:148)");
                    }
                    androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstDUI84 = androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84();
                    final Function1 function1 = this.njNibPNp;
                    androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), aAnYcstDUI84, sFMiYa, 48);
                    int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, mY3jR);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                    if (sFMiYa.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYa.rjljd6i();
                    if (sFMiYa.eImdmIyv()) {
                        sFMiYa.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYa.ivfTYNl();
                    }
                    androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR2.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                    Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(40)), sFMiYa, 6);
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR, fxz8mb.GU39Hcg.qLLw0g(16), 0.0f, 2, null), "zeroStateAddReminder");
                    sFMiYa.rJCQt16(1256610999);
                    boolean zMTWLV = sFMiYa.mTWLV(function1);
                    Object objSgXstV = sFMiYa.sgXstV();
                    if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.IDClkQ0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HUwff.RFQ3AA8.MY3jR.AAnYcst.eLbhX59K(function1);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV);
                    }
                    sFMiYa.uYRSwDm();
                    com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.AAnYcst.aXYSYCVY(jqavhEszJ2B0a, (Function0) objSgXstV, sFMiYa, 6, 0);
                    sFMiYa.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    aXYSYCVY((androidx.compose.animation.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.HUwff$RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1131MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ androidx.compose.runtime.FjjWA4N $animateCta$delegate;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1131MY3jR(androidx.compose.runtime.FjjWA4N fjjWA4N, Continuation<? super C1131MY3jR> continuation) {
                    super(2, continuation);
                    this.$animateCta$delegate = fjjWA4N;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C1131MY3jR(this.$animateCta$delegate, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    MY3jR.zDWsfFRp(this.$animateCta$delegate, true);
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((C1131MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            public MY3jR(p674w4.HicDZW hicDZW, Function1 function1) {
                this.njNibPNp = hicDZW;
                this.vo5p9AUA = function1;
            }

            public static final boolean eLbhX59K(androidx.compose.runtime.FjjWA4N fjjWA4N) {
                return ((Boolean) fjjWA4N.getValue()).booleanValue();
            }

            public static final void zDWsfFRp(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
                fjjWA4N.setValue(Boolean.valueOf(z10));
            }

            public final void aXYSYCVY(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1300419999, i10, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ZeroStateScreen.<anonymous>.<anonymous> (ZeroStateScreen.kt:131)");
                }
                androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(70), 7, null);
                p674w4.HicDZW hicDZW = this.njNibPNp;
                Function1 function1 = this.vo5p9AUA;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYa, 0);
                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhUYRSwDm);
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
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                TPlO3.rjljd6i(hicDZW.ivfTYNl(), null, sFMiYa, 0, 2);
                sFMiYa.rJCQt16(675006027);
                Object objSgXstV = sFMiYa.sgXstV();
                androidx.compose.runtime.SFMiYa.MY3jR mY3jR2 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR2.eszJ2B0a()) {
                    objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYa.z3luKc(objSgXstV);
                }
                androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYa.uYRSwDm();
                Unit unit = Unit.INSTANCE;
                sFMiYa.rJCQt16(675008318);
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (objSgXstV2 == mY3jR2.eszJ2B0a()) {
                    objSgXstV2 = new C1131MY3jR(fjjWA4N, null);
                    sFMiYa.z3luKc(objSgXstV2);
                }
                sFMiYa.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(unit, (Function2) objSgXstV2, sFMiYa, 6);
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt6, eLbhX59K(fjjWA4N), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(androidx.compose.animation.core.JQAVH.uYRSwDm(500, 500, null, 4, null), 0.0f, 2, null), null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1341697965, true, new AAnYcst(function1), sFMiYa, 54), sFMiYa, 1575942, 26);
                sFMiYa.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                aXYSYCVY((androidx.compose.animation.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.HUwff$RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1132RFQ3AA8 implements Function3 {
            public final /* synthetic */ float njNibPNp;

            public C1132RFQ3AA8(float f10) {
                this.njNibPNp = f10;
            }

            public final void eszJ2B0a(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(704048105, i10, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ZeroStateScreen.<anonymous>.<anonymous> (ZeroStateScreen.kt:186)");
                }
                androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhRjljd6i = androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(this.njNibPNp * 0.5f));
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhRjljd6i);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
                if (sFMiYa.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa.rjljd6i();
                if (sFMiYa.eImdmIyv()) {
                    sFMiYa.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYa.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                com.paytm.android.pd.tobank.ui.AfGFIA.rjljd6i(null, null, ((Boolean) sFMiYa.gA0EO(com.paytm.android.pd.tobank.ui.IMpOqqn.ivfTYNl())).booleanValue() ? "paytm_loader_inverse.lottie" : "paytm_loader_brand.lottie", false, false, 0, false, IntCompanionObject.MAX_VALUE, androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(androidx.compose.foundation.layout.Bv3FS.eszJ2B0a.dUI84(mY3jR, mY3jR2.ivfTYNl()), fxz8mb.GU39Hcg.qLLw0g(240), fxz8mb.GU39Hcg.qLLw0g(40)), sFMiYa, 12582912, 123);
                sFMiYa.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                eszJ2B0a((androidx.compose.animation.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        public RFQ3AA8(p674w4.HicDZW hicDZW, double d10, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.FjjWA4N fjjWA4N2, Function1 function1, Function2 function2, Function2 function3, Function1 function4) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = d10;
            this.gmzPK = fjjWA4N;
            this.zYD7SXW6 = fjjWA4N2;
            this.xINpNt2d = function1;
            this.fdmP9GD = function2;
            this.vskcqLTQ = function3;
            this.pz7TsV = function4;
        }

        public static final int dUI84(int i10) {
            return i10 / 2;
        }

        public static final boolean oZ7qYn(float f10, QwG7ExJ qwG7ExJ) {
            return fxz8mb.GU39Hcg.zPJpxWz(osx7Pl0E(qwG7ExJ), fxz8mb.GU39Hcg.qLLw0g(-fxz8mb.GU39Hcg.qLLw0g((float) (((double) f10) * 0.6d)))) <= 0;
        }

        public static final float osx7Pl0E(QwG7ExJ qwG7ExJ) {
            return ((fxz8mb.GU39Hcg) qwG7ExJ.getValue()).rJCQt16();
        }

        public static final boolean rjljd6i(QwG7ExJ qwG7ExJ) {
            return ((Boolean) qwG7ExJ.getValue()).booleanValue();
        }

        public static final fxz8mb.SFMiYa zPJpxWz(QwG7ExJ qwG7ExJ, fxz8mb.LNd998w offset) {
            Intrinsics.checkNotNullParameter(offset, "$this$offset");
            return fxz8mb.SFMiYa.aXYSYCVY(fxz8mb.U080F.eszJ2B0a(0, MathKt.roundToInt(osx7Pl0E(qwG7ExJ))));
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            ivfTYNl((androidx.compose.foundation.layout.SFMiYa) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }

        public final void ivfTYNl(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            int i11;
            final QwG7ExJ qwG7ExJELbhX59K;
            androidx.compose.runtime.SFMiYa sFMiYa2 = sFMiYa;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i10 & 6) == 0) {
                i11 = i10 | (sFMiYa2.mTWLV(BoxWithConstraints) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if ((i11 & 19) == 18 && sFMiYa2.aXYSYCVY()) {
                sFMiYa2.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(977608249, i11, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ZeroStateScreen.<anonymous> (ZeroStateScreen.kt:80)");
            }
            float fIvfTYNl = BoxWithConstraints.ivfTYNl();
            final float fOZ7qYn = BoxWithConstraints.oZ7qYn();
            if (this.njNibPNp.eLbhX59K()) {
                sFMiYa2.rJCQt16(-1306731198);
                qwG7ExJELbhX59K = androidx.compose.animation.core.RFQ3AA8.eLbhX59K(HUwff.qLLw0g(this.gmzPK) ? fxz8mb.GU39Hcg.qLLw0g(-fxz8mb.GU39Hcg.qLLw0g((float) (((double) fOZ7qYn) * this.vo5p9AUA))) : fxz8mb.GU39Hcg.qLLw0g(0), androidx.compose.animation.core.JQAVH.uTIfLNK0(1000, 500, androidx.compose.animation.core.ZKBAd.osx7Pl0E()), "GradientTextOffset", null, sFMiYa, 384, 8);
                sFMiYa2 = sFMiYa;
                sFMiYa2.uYRSwDm();
            } else {
                sFMiYa2.rJCQt16(-1306333127);
                sFMiYa2.rJCQt16(-734876015);
                double d10 = this.vo5p9AUA;
                Object objSgXstV = sFMiYa2.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = AWBQ0Hz.ivfTYNl(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(-fxz8mb.GU39Hcg.qLLw0g((float) (((double) fOZ7qYn) * d10)))), null, 2, null);
                    sFMiYa2.z3luKc(objSgXstV);
                }
                qwG7ExJELbhX59K = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYa2.uYRSwDm();
                sFMiYa2.uYRSwDm();
            }
            sFMiYa2.rJCQt16(-734872251);
            Object objSgXstV2 = sFMiYa2.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = SvaBAkIt.ivfTYNl(new Function0() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.LzHtV
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(HUwff.RFQ3AA8.oZ7qYn(fOZ7qYn, qwG7ExJELbhX59K));
                    }
                });
                sFMiYa2.z3luKc(objSgXstV2);
            }
            QwG7ExJ qwG7ExJ = (QwG7ExJ) objSgXstV2;
            sFMiYa2.uYRSwDm();
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhDUI84 = BoxWithConstraints.dUI84(mY3jR2, mY3jR3.ivfTYNl());
            sFMiYa2.rJCQt16(-734864371);
            boolean zMTWLV = sFMiYa2.mTWLV(qwG7ExJELbhX59K);
            Object objSgXstV3 = sFMiYa2.sgXstV();
            if (zMTWLV || objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ANa7XE
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HUwff.RFQ3AA8.zPJpxWz(qwG7ExJELbhX59K, (fxz8mb.LNd998w) obj);
                    }
                };
                sFMiYa2.z3luKc(objSgXstV3);
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.foundation.layout.VX4rr.eszJ2B0a(jqavhDUI84, (Function1) objSgXstV3);
            androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl = mY3jR3.ivfTYNl();
            p674w4.HicDZW hicDZW = this.njNibPNp;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8IvfTYNl, false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhEszJ2B0a);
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
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            com.paytm.android.pd.tobank.ui.AfGFIA.rjljd6i(Integer.valueOf(p760z3.U080F.reminder_zero_state_stars), null, null, rjljd6i(qwG7ExJ), false, 0, false, 0, androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), sFMiYa, 113246208, 118);
            HUwff.zDWsfFRp(hicDZW.zDWsfFRp(), androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), sFMiYa, 48, 0);
            sFMiYa.dUI84();
            androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.layout.VX4rr.eLbhX59K(BoxWithConstraints.dUI84(mY3jR2, mY3jR3.ivfTYNl()), 0.0f, fxz8mb.GU39Hcg.qLLw0g(fOZ7qYn * 0.15f), 1, null);
            boolean z10 = (!rjljd6i(qwG7ExJ) || HUwff.uTIfLNK0(this.zYD7SXW6) || this.njNibPNp.dUI84()) ? false : true;
            androidx.compose.animation.H8UuVVi h8UuVViYxejkub = androidx.compose.animation.Jg4Z0Io9.yxejkub(androidx.compose.animation.core.JQAVH.uYRSwDm(700, 500, null, 4, null), 0.0f, 2, null);
            sFMiYa.rJCQt16(-734833167);
            Object objSgXstV4 = sFMiYa.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.CpUzy
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(HUwff.RFQ3AA8.qLLw0g(((Integer) obj).intValue()));
                    }
                };
                sFMiYa.z3luKc(objSgXstV4);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.animation.HicDZW.osx7Pl0E(z10, jqavhELbhX59K, h8UuVViYxejkub.eLbhX59K(androidx.compose.animation.Jg4Z0Io9.fk0tr(null, (Function1) objSgXstV4, 1, null)).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.rtsRj(null, 0.0f, 0L, 7, null)), null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1300419999, true, new MY3jR(this.njNibPNp, this.xINpNt2d), sFMiYa, 54), sFMiYa, 196992, 24);
            androidx.compose.ui.JQAVH jqavhDUI85 = BoxWithConstraints.dUI84(mY3jR2, mY3jR3.aXYSYCVY());
            boolean zUTIfLNK0 = HUwff.uTIfLNK0(this.zYD7SXW6);
            androidx.compose.animation.H8UuVVi h8UuVViYxejkub2 = androidx.compose.animation.Jg4Z0Io9.yxejkub(androidx.compose.animation.core.JQAVH.uYRSwDm(500, 1000, null, 4, null), 0.0f, 2, null);
            androidx.compose.animation.core.AjKBk ajKBkUYRSwDm = androidx.compose.animation.core.JQAVH.uYRSwDm(0, 500, null, 5, null);
            sFMiYa.rJCQt16(-734782635);
            Object objSgXstV5 = sFMiYa.sgXstV();
            if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                objSgXstV5 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.IvVqPzQ
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(HUwff.RFQ3AA8.dUI84(((Integer) obj).intValue()));
                    }
                };
                sFMiYa.z3luKc(objSgXstV5);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.animation.HicDZW.osx7Pl0E(zUTIfLNK0, jqavhDUI85, h8UuVViYxejkub2.eLbhX59K(androidx.compose.animation.Jg4Z0Io9.gA0EO(ajKBkUYRSwDm, (Function1) objSgXstV5)), null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(219411274, true, new AAnYcst(this.njNibPNp, fIvfTYNl, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ, this.pz7TsV), sFMiYa, 54), sFMiYa, 196608, 24);
            androidx.compose.animation.HicDZW.osx7Pl0E(this.njNibPNp.dUI84(), BoxWithConstraints.dUI84(mY3jR2, mY3jR3.aXYSYCVY()), androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null), androidx.compose.animation.Jg4Z0Io9.rJCQt16(androidx.compose.animation.core.JQAVH.uYRSwDm(0, 0, null, 7, null), 0.0f, 2, null), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(704048105, true, new C1132RFQ3AA8(fOZ7qYn), sFMiYa, 54), sFMiYa, 200064, 16);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        public static final int qLLw0g(int i10) {
            return i10;
        }
    }
}
