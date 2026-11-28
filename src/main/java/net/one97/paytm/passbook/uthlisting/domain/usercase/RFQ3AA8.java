package net.one97.paytm.passbook.uthlisting.domain.usercase;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class RFQ3AA8 {
    public final net.one97.paytm.passbook.caching.db.uthListing.AAnYcst eszJ2B0a;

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
            return RFQ3AA8.this.aXYSYCVY(this);
        }
    }

    public RFQ3AA8(net.one97.paytm.passbook.caching.db.uthListing.AAnYcst uthListingCacheRules) {
        Intrinsics.checkNotNullParameter(uthListingCacheRules, "uthListingCacheRules");
        this.eszJ2B0a = uthListingCacheRules;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object aXYSYCVY(Continuation continuation) {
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
        Object objEszJ2B0a = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objEszJ2B0a);
            mY3jR.label = 1;
            objEszJ2B0a = eszJ2B0a(mY3jR);
            if (objEszJ2B0a == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objEszJ2B0a);
        }
        String str = (String) objEszJ2B0a;
        if (str.length() == 0) {
            return Unit.INSTANCE;
        }
        net.one97.paytm.passbook.AAnYcst.aXYSYCVY().offlinePendingStatusCheck(str, "PassbookLanding");
        return Unit.INSTANCE;
    }

    public final Object eszJ2B0a(Continuation continuation) {
        return this.eszJ2B0a.eImdmIyv(continuation);
    }
}
