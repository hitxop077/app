package net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.profile;

import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class RFQ3AA8 {
    public final net.one97.paytm.pluginupi.RFQ3AA8 eszJ2B0a;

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
            Object objEszJ2B0a = RFQ3AA8.this.eszJ2B0a(null, null, null, this);
            return objEszJ2B0a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEszJ2B0a : Result.m428boximpl(objEszJ2B0a);
        }
    }

    public RFQ3AA8(net.one97.paytm.pluginupi.RFQ3AA8 sdk) {
        Intrinsics.checkNotNullParameter(sdk, "sdk");
        this.eszJ2B0a = sdk;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eszJ2B0a(GU39Hcg gU39Hcg, String str, net.one97.paytm.pluginupi.AAnYcst aAnYcst, Continuation continuation) {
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
        Object objIvfTYNl = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objIvfTYNl);
                mY3jR.label = 1;
                objIvfTYNl = gU39Hcg.ivfTYNl(str, aAnYcst, mY3jR);
                if (objIvfTYNl == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objIvfTYNl);
            }
            return Result.m429constructorimpl((List) objIvfTYNl);
        } catch (Exception e10) {
            Result.Companion companion = Result.INSTANCE;
            return Result.m429constructorimpl(ResultKt.createFailure(e10));
        }
    }
}
