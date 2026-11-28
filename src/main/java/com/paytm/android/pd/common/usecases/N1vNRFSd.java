package com.paytm.android.pd.common.usecases;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class N1vNRFSd implements LNd998w {
    public final com.paytm.android.pd.common.repo.MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return N1vNRFSd.this.eszJ2B0a(null, null, this);
        }
    }

    public N1vNRFSd(com.paytm.android.pd.common.repo.MY3jR repo) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        this.eszJ2B0a = repo;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.android.pd.common.usecases.LNd998w
    public Object eszJ2B0a(String str, String str2, Continuation continuation) {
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
        Object objOsx7Pl0E = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objOsx7Pl0E);
            com.paytm.android.pd.common.repo.MY3jR mY3jR2 = this.eszJ2B0a;
            mY3jR.label = 1;
            objOsx7Pl0E = mY3jR2.osx7Pl0E(str, str2, mY3jR);
            if (objOsx7Pl0E == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objOsx7Pl0E);
        }
        p250i4.MY3jR mY3jR3 = (p250i4.MY3jR) objOsx7Pl0E;
        return new p250i4.AAnYcst(mY3jR3.getStatus(), mY3jR3.getRequestId(), mY3jR3.getRespMessage(), mY3jR3.getRespCode(), mY3jR3.getReceiverVpaResponse());
    }
}
