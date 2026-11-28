package net.one97.paytm.moneytransfer.eas_revamp.components;

import com.paytm.network.utils.RedirectTrail;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class CkUmZ9 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $animatedOffset$delegate;
        final /* synthetic */ Function0<Unit> $onAnimationComplete;
        final /* synthetic */ boolean $triggerAnimation;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(boolean z10, Function0<Unit> function0, androidx.compose.runtime.FjjWA4N fjjWA4N, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$triggerAnimation = z10;
            this.$onAnimationComplete = function0;
            this.$animatedOffset$delegate = fjjWA4N;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(androidx.compose.runtime.FjjWA4N fjjWA4N, fu36n3.W7Cnq5 w7Cnq5) {
            CkUmZ9.dUI84(fjjWA4N, w7Cnq5.bsO5Vo());
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$triggerAnimation, this.$onAnimationComplete, this.$animatedOffset$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$triggerAnimation) {
                    final androidx.compose.runtime.FjjWA4N fjjWA4N = this.$animatedOffset$delegate;
                    Function1 function1 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Ncz6mJ
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return CkUmZ9.MY3jR.invokeSuspend$lambda$0(fjjWA4N, (fu36n3.W7Cnq5) obj2);
                        }
                    };
                    this.label = 1;
                    if (CkUmZ9.qLLw0g(function1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$onAnimationComplete.invoke();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void dUI84(androidx.compose.runtime.FjjWA4N fjjWA4N, long j10) {
        fjjWA4N.setValue(fu36n3.W7Cnq5.zDWsfFRp(j10));
    }

    public static final Unit ivfTYNl() {
        return Unit.INSTANCE;
    }

    public static final Unit oZ7qYn(androidx.compose.ui.JQAVH jqavh, boolean z10, Function0 function0, Function3 function3, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        zDWsfFRp(jqavh, z10, function0, function3, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final long osx7Pl0E(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((fu36n3.W7Cnq5) fjjWA4N.getValue()).bsO5Vo();
    }

    public static final Unit q1ORKN(Function1 function1, fu36n3.W7Cnq5 w7Cnq5, fu36n3.W7Cnq5 w7Cnq6) {
        function1.invoke(w7Cnq5);
        return Unit.INSTANCE;
    }

    public static final Object qLLw0g(final Function1 function1, Continuation continuation) {
        fu36n3.W7Cnq5.MY3jR mY3jR = fu36n3.W7Cnq5.aXYSYCVY;
        Object objZDWsfFRp = androidx.compose.animation.core.PNhZ1c.zDWsfFRp(androidx.compose.animation.core.FjjWA4N.aXYSYCVY(mY3jR), fu36n3.W7Cnq5.zDWsfFRp(mY3jR.eLbhX59K()), fu36n3.W7Cnq5.zDWsfFRp(mY3jR.eLbhX59K()), fu36n3.W7Cnq5.zDWsfFRp(fu36n3.GU39Hcg.eszJ2B0a(600.0f, 0.0f)), androidx.compose.animation.core.JQAVH.q1ORKN(0.1f, 1500.0f, null, 4, null), new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.IWF8xU2q
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CkUmZ9.q1ORKN(function1, (fu36n3.W7Cnq5) obj, (fu36n3.W7Cnq5) obj2);
            }
        }, continuation);
        return objZDWsfFRp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZDWsfFRp : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    /* JADX WARN: Code duplicated, block: B:37:0x006e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0072  */
    /* JADX WARN: Code duplicated, block: B:41:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0093  */
    /* JADX WARN: Code duplicated, block: B:52:0x0096  */
    /* JADX WARN: Code duplicated, block: B:54:0x0099  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:67:0x0100  */
    /* JADX WARN: Code duplicated, block: B:71:0x0106  */
    /* JADX WARN: Code duplicated, block: B:74:0x010e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0114  */
    /* JADX WARN: Code duplicated, block: B:79:0x0168  */
    /* JADX WARN: Code duplicated, block: B:82:0x0174  */
    /* JADX WARN: Code duplicated, block: B:83:0x0178  */
    /* JADX WARN: Code duplicated, block: B:86:0x0197  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:91:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:94:0x01db  */
    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
    public static final void zDWsfFRp(androidx.compose.ui.JQAVH jqavh, final boolean z10, Function0 function0, final Function3 content, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        Function0 function1;
        int i13;
        androidx.compose.ui.JQAVH jqavh3;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        androidx.compose.runtime.FjjWA4N fjjWA4N;
        boolean z11;
        boolean z12;
        Object objSgXstV2;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        Object objSgXstV3;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(content, "content");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1510427125);
        int i14 = i11 & 1;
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
            i12 |= sFMiYaMK94T.rtsRj(z10) ? 32 : 16;
        }
        int i15 = i11 & 4;
        if (i15 == 0) {
            if ((i10 & 384) == 0) {
                function1 = function0;
                i12 |= sFMiYaMK94T.aNB31q(function1) ? 256 : 128;
            }
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (sFMiYaMK94T.aNB31q(content)) {
                    i13 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i13 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i13;
            }
            if ((i12 & 1171) == 1170 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i15 != 0) {
                    sFMiYaMK94T.rJCQt16(-534448782);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.FgkUs1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CkUmZ9.ivfTYNl();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function1 = (Function0) objSgXstV3;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1510427125, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.ErrorField (ErrorDisplay.kt:37)");
                }
                sFMiYaMK94T.rJCQt16(-534446216);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(fu36n3.W7Cnq5.zDWsfFRp(fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K()), null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                Boolean boolValueOf = Boolean.valueOf(z10);
                sFMiYaMK94T.rJCQt16(-534443548);
                if ((i12 & 112) == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z11 | ((i12 & 896) == 256);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z12 || objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new MY3jR(z10, function1, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf, (Function2) objSgXstV2, sFMiYaMK94T, (i12 >> 3) & 14);
                androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.layout.VX4rr.aXYSYCVY(jqavh3, fxz8mb.GU39Hcg.qLLw0g(fu36n3.W7Cnq5.uTIfLNK0(osx7Pl0E(fjjWA4N))), fxz8mb.GU39Hcg.qLLw0g(fu36n3.W7Cnq5.uYRSwDm(osx7Pl0E(fjjWA4N))));
                int i16 = i12 & 7168;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY);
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
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                function2AXYSYCVY = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                content.invoke(androidx.compose.foundation.layout.Bv3FS.eszJ2B0a, sFMiYaMK94T, Integer.valueOf(((i16 >> 6) & 112) | 6));
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                sFMiYaMK94T.qLLw0g();
                jqavh3 = jqavh2;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                final androidx.compose.ui.JQAVH jqavh4 = jqavh3;
                final Function0 function2 = function1;
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.TEyEX
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CkUmZ9.oZ7qYn(jqavh4, z10, function2, content, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        function1 = function0;
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            if (sFMiYaMK94T.aNB31q(content)) {
                i13 = EmiUtil.EMI_PLAN_REQUEST_CODE;
            } else {
                i13 = RedirectTrail.MAX_SERIALIZED_LEN;
            }
            i12 |= i13;
        }
        if ((i12 & 1171) == 1170) {
            if (i14 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i15 != 0) {
                sFMiYaMK94T.rJCQt16(-534448782);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.FgkUs1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CkUmZ9.ivfTYNl();
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                function1 = (Function0) objSgXstV3;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1510427125, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.ErrorField (ErrorDisplay.kt:37)");
            }
            sFMiYaMK94T.rJCQt16(-534446216);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(fu36n3.W7Cnq5.zDWsfFRp(fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K()), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            Boolean boolValueOf2 = Boolean.valueOf(z10);
            sFMiYaMK94T.rJCQt16(-534443548);
            if ((i12 & 112) == 32) {
                z11 = true;
            } else {
                z11 = false;
            }
            z12 = z11 | ((i12 & 896) == 256);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z12) {
                objSgXstV2 = new MY3jR(z10, function1, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new MY3jR(z10, function1, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf2, (Function2) objSgXstV2, sFMiYaMK94T, (i12 >> 3) & 14);
            androidx.compose.ui.JQAVH jqavhAXYSYCVY2 = androidx.compose.foundation.layout.VX4rr.aXYSYCVY(jqavh3, fxz8mb.GU39Hcg.qLLw0g(fu36n3.W7Cnq5.uTIfLNK0(osx7Pl0E(fjjWA4N))), fxz8mb.GU39Hcg.qLLw0g(fu36n3.W7Cnq5.uYRSwDm(osx7Pl0E(fjjWA4N))));
            int i17 = i12 & 7168;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY2);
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
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn2, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            content.invoke(androidx.compose.foundation.layout.Bv3FS.eszJ2B0a, sFMiYaMK94T, Integer.valueOf(((i17 >> 6) & 112) | 6));
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        } else {
            if (i14 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i15 != 0) {
                sFMiYaMK94T.rJCQt16(-534448782);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.FgkUs1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CkUmZ9.ivfTYNl();
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                function1 = (Function0) objSgXstV3;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1510427125, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.ErrorField (ErrorDisplay.kt:37)");
            }
            sFMiYaMK94T.rJCQt16(-534446216);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(fu36n3.W7Cnq5.zDWsfFRp(fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K()), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            Boolean boolValueOf3 = Boolean.valueOf(z10);
            sFMiYaMK94T.rJCQt16(-534443548);
            if ((i12 & 112) == 32) {
                z11 = true;
            } else {
                z11 = false;
            }
            z12 = z11 | ((i12 & 896) == 256);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z12) {
                objSgXstV2 = new MY3jR(z10, function1, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new MY3jR(z10, function1, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf3, (Function2) objSgXstV2, sFMiYaMK94T, (i12 >> 3) & 14);
            androidx.compose.ui.JQAVH jqavhAXYSYCVY3 = androidx.compose.foundation.layout.VX4rr.aXYSYCVY(jqavh3, fxz8mb.GU39Hcg.qLLw0g(fu36n3.W7Cnq5.uTIfLNK0(osx7Pl0E(fjjWA4N))), fxz8mb.GU39Hcg.qLLw0g(fu36n3.W7Cnq5.uYRSwDm(osx7Pl0E(fjjWA4N))));
            int i18 = i12 & 7168;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY3);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR4.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn3, mY3jR4.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR4.dUI84());
            function2AXYSYCVY = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR4.osx7Pl0E());
            content.invoke(androidx.compose.foundation.layout.Bv3FS.eszJ2B0a, sFMiYaMK94T, Integer.valueOf(((i18 >> 6) & 112) | 6));
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            final androidx.compose.ui.JQAVH jqavh5 = jqavh3;
            final Function0 function3 = function1;
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.TEyEX
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CkUmZ9.oZ7qYn(jqavh5, z10, function3, content, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
