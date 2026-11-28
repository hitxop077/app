package androidx.compose.runtime;

import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class FtzTzIH2 implements IGmZk, FjjWA4N {
    public final CoroutineContext njNibPNp;
    public final /* synthetic */ FjjWA4N vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FtzTzIH2.this.mOqPmzTu(null, this);
        }
    }

    public FtzTzIH2(FjjWA4N fjjWA4N, CoroutineContext coroutineContext) {
        this.njNibPNp = coroutineContext;
        this.vo5p9AUA = fjjWA4N;
    }

    @Override // kotlinx.coroutines.QLaNltKD
    public CoroutineContext getCoroutineContext() {
        return this.njNibPNp;
    }

    @Override // androidx.compose.runtime.FjjWA4N, androidx.compose.runtime.QwG7ExJ
    public Object getValue() {
        return this.vo5p9AUA.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.runtime.IGmZk
    public Object mOqPmzTu(Function0 function0, Continuation continuation) {
        MY3jR mY3jR;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i10 = mY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        Object obj = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                mY3jR.L$0 = function0;
                mY3jR.label = 1;
                kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(mY3jR), 1);
                vI3TfJlk.z3luKc();
                Object objSMxPLer = vI3TfJlk.sMxPLer();
                if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(mY3jR);
                }
                if (objSMxPLer == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                function0 = (Function0) mY3jR.L$0;
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        } catch (Throwable th2) {
            function0.invoke();
            throw th2;
        }
    }

    @Override // androidx.compose.runtime.FjjWA4N
    public void setValue(Object obj) {
        this.vo5p9AUA.setValue(obj);
    }
}
