package androidx.compose.material;

import androidx.compose.runtime.AWBQ0Hz;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HUwff {
    public final p349lb.MY3jR eszJ2B0a = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);
    public final androidx.compose.runtime.FjjWA4N aXYSYCVY = AWBQ0Hz.ivfTYNl(null, null, 2, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HUwff.this.zDWsfFRp(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements FjjWA4N {
        public final String aXYSYCVY;
        public final OhhnIqrf eLbhX59K;
        public final String eszJ2B0a;
        public final kotlinx.coroutines.SFMiYa zDWsfFRp;

        public MY3jR(String str, String str2, OhhnIqrf ohhnIqrf, kotlinx.coroutines.SFMiYa sFMiYa) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = str2;
            this.eLbhX59K = ohhnIqrf;
            this.zDWsfFRp = sFMiYa;
        }

        @Override // androidx.compose.material.FjjWA4N
        public OhhnIqrf aXYSYCVY() {
            return this.eLbhX59K;
        }

        @Override // androidx.compose.material.FjjWA4N
        public void dismiss() {
            if (this.zDWsfFRp.isActive()) {
                kotlinx.coroutines.SFMiYa sFMiYa = this.zDWsfFRp;
                Result.Companion companion = Result.INSTANCE;
                sFMiYa.resumeWith(Result.m429constructorimpl(ANa7XE.Dismissed));
            }
        }

        @Override // androidx.compose.material.FjjWA4N
        public String eLbhX59K() {
            return this.eszJ2B0a;
        }

        @Override // androidx.compose.material.FjjWA4N
        public String ivfTYNl() {
            return this.aXYSYCVY;
        }

        @Override // androidx.compose.material.FjjWA4N
        public void zDWsfFRp() {
            if (this.zDWsfFRp.isActive()) {
                kotlinx.coroutines.SFMiYa sFMiYa = this.zDWsfFRp;
                Result.Companion companion = Result.INSTANCE;
                sFMiYa.resumeWith(Result.m429constructorimpl(ANa7XE.ActionPerformed));
            }
        }
    }

    public final FjjWA4N aXYSYCVY() {
        return (FjjWA4N) this.aXYSYCVY.getValue();
    }

    public final void eLbhX59K(FjjWA4N fjjWA4N) {
        this.aXYSYCVY.setValue(fjjWA4N);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object zDWsfFRp(String str, String str2, OhhnIqrf ohhnIqrf, Continuation continuation) {
        AAnYcst aAnYcst;
        p349lb.MY3jR mY3jR;
        OhhnIqrf ohhnIqrf2;
        String str3;
        HUwff hUwff;
        String str4;
        p349lb.MY3jR mY3jR2;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object obj = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        try {
            try {
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj);
                    mY3jR = this.eszJ2B0a;
                    aAnYcst.L$0 = this;
                    aAnYcst.L$1 = str;
                    aAnYcst.L$2 = str2;
                    aAnYcst.L$3 = ohhnIqrf;
                    aAnYcst.L$4 = mY3jR;
                    aAnYcst.label = 1;
                    if (mY3jR.osx7Pl0E(null, aAnYcst) != coroutine_suspended) {
                        ohhnIqrf2 = ohhnIqrf;
                        str3 = str2;
                        hUwff = this;
                        str4 = str;
                    }
                    return coroutine_suspended;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mY3jR2 = (p349lb.MY3jR) aAnYcst.L$4;
                    hUwff = (HUwff) aAnYcst.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        hUwff.eLbhX59K(null);
                        mY3jR2.dUI84(null);
                        return obj;
                    } catch (Throwable th2) {
                        th = th2;
                        hUwff.eLbhX59K(null);
                        throw th;
                    }
                }
                p349lb.MY3jR mY3jR3 = (p349lb.MY3jR) aAnYcst.L$4;
                OhhnIqrf ohhnIqrf3 = (OhhnIqrf) aAnYcst.L$3;
                String str5 = (String) aAnYcst.L$2;
                String str6 = (String) aAnYcst.L$1;
                HUwff hUwff2 = (HUwff) aAnYcst.L$0;
                ResultKt.throwOnFailure(obj);
                mY3jR = mY3jR3;
                str4 = str6;
                ohhnIqrf2 = ohhnIqrf3;
                str3 = str5;
                hUwff = hUwff2;
                aAnYcst.L$0 = hUwff;
                aAnYcst.L$1 = str4;
                aAnYcst.L$2 = str3;
                aAnYcst.L$3 = ohhnIqrf2;
                aAnYcst.L$4 = mY3jR;
                aAnYcst.L$5 = aAnYcst;
                aAnYcst.label = 2;
                kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(aAnYcst), 1);
                vI3TfJlk.z3luKc();
                hUwff.eLbhX59K(new MY3jR(str4, str3, ohhnIqrf2, vI3TfJlk));
                Object objSMxPLer = vI3TfJlk.sMxPLer();
                if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(aAnYcst);
                }
                if (objSMxPLer != coroutine_suspended) {
                    p349lb.MY3jR mY3jR4 = mY3jR;
                    obj = objSMxPLer;
                    mY3jR2 = mY3jR4;
                    hUwff.eLbhX59K(null);
                    mY3jR2.dUI84(null);
                    return obj;
                }
                return coroutine_suspended;
            } catch (Throwable th3) {
                th = th3;
                hUwff.eLbhX59K(null);
                throw th;
            }
        } catch (Throwable th4) {
            str.dUI84(null);
            throw th4;
        }
    }
}
