package kotlinx.coroutines.flow.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p257ib.UvR31Td;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ItX6BnZf implements kotlinx.coroutines.flow.JQAVH {
    public final Function2 gmzPK;
    public final CoroutineContext njNibPNp;
    public final Object vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ kotlinx.coroutines.flow.JQAVH $downstream;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$downstream = jqavh;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$downstream, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Object obj2 = this.L$0;
                kotlinx.coroutines.flow.JQAVH jqavh = this.$downstream;
                this.label = 1;
                if (jqavh.emit(obj2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public ItX6BnZf(kotlinx.coroutines.flow.JQAVH jqavh, CoroutineContext coroutineContext) {
        this.njNibPNp = coroutineContext;
        this.vo5p9AUA = UvR31Td.dUI84(coroutineContext);
        this.gmzPK = new MY3jR(jqavh, null);
    }

    @Override // kotlinx.coroutines.flow.JQAVH
    public Object emit(Object obj, Continuation continuation) {
        Object objAXYSYCVY = XbU7b.aXYSYCVY(this.njNibPNp, obj, this.vo5p9AUA, this.gmzPK, continuation);
        return objAXYSYCVY == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAXYSYCVY : Unit.INSTANCE;
    }
}
