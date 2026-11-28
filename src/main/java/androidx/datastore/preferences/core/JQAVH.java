package androidx.datastore.preferences.core;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class JQAVH {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<RFQ3AA8, Continuation<? super Unit>, Object> $transform;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Function2<? super RFQ3AA8, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$transform = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$transform, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(XbU7b xbU7b, Continuation<? super XbU7b> continuation) {
            return ((MY3jR) create(xbU7b, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.L$0;
                ResultKt.throwOnFailure(obj);
                return rfq3aa8;
            }
            ResultKt.throwOnFailure(obj);
            RFQ3AA8 rfq3aa8ELbhX59K = ((XbU7b) this.L$0).eLbhX59K();
            Function2<RFQ3AA8, Continuation<? super Unit>, Object> function2 = this.$transform;
            this.L$0 = rfq3aa8ELbhX59K;
            this.label = 1;
            return function2.invoke(rfq3aa8ELbhX59K, this) == coroutine_suspended ? coroutine_suspended : rfq3aa8ELbhX59K;
        }
    }

    public static final Object eszJ2B0a(androidx.datastore.core.HicDZW hicDZW, Function2 function2, Continuation continuation) {
        return hicDZW.eszJ2B0a(new MY3jR(function2, null), continuation);
    }
}
