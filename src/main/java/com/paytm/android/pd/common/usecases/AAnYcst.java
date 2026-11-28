package com.paytm.android.pd.common.usecases;

import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst implements com.paytm.android.pd.common.usecases.MY3jR {
    public final com.paytm.android.pd.common.repo.MY3jR eszJ2B0a;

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
            return AAnYcst.this.eszJ2B0a(null, null, this);
        }
    }

    public AAnYcst(com.paytm.android.pd.common.repo.MY3jR repo) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        this.eszJ2B0a = repo;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.android.pd.common.usecases.MY3jR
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
        Object objAXYSYCVY = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objAXYSYCVY);
            com.paytm.android.pd.common.repo.MY3jR mY3jR2 = this.eszJ2B0a;
            mY3jR.L$0 = str;
            mY3jR.label = 1;
            objAXYSYCVY = mY3jR2.aXYSYCVY(str, str2, mY3jR);
            if (objAXYSYCVY == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) mY3jR.L$0;
            ResultKt.throwOnFailure(objAXYSYCVY);
        }
        p280j4.MY3jR mY3jR3 = (p280j4.MY3jR) objAXYSYCVY;
        if (mY3jR3 instanceof p280j4.MY3jR.C1467MY3jR) {
            return new W7Cnq5.MY3jR(((p280j4.MY3jR.C1467MY3jR) mY3jR3).eszJ2B0a());
        }
        if (!(mY3jR3 instanceof j4.MY3jR.AAnYcst)) {
            throw new NoWhenBranchMatchedException();
        }
        p219h4.AAnYcst aAnYcst = (p219h4.AAnYcst) ((j4.MY3jR.AAnYcst) mY3jR3).eszJ2B0a().getSecond();
        return new W7Cnq5.AAnYcst(new Pair(str, new p219h4.MY3jR(aAnYcst.getStatus(), aAnYcst.getRequestId(), aAnYcst.getRespMessage(), aAnYcst.getRespCode(), aAnYcst.getReceiverMobileMapperResponse())));
    }
}
