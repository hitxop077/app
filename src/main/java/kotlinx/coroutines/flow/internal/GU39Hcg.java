package kotlinx.coroutines.flow.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.RNKsLmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class GU39Hcg extends N1vNRFSd {
    public final kotlinx.coroutines.flow.HicDZW zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = GU39Hcg.this.new MY3jR(continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.JQAVH jqavh = (kotlinx.coroutines.flow.JQAVH) this.L$0;
                GU39Hcg gU39Hcg = GU39Hcg.this;
                this.label = 1;
                if (gU39Hcg.rJCQt16(jqavh, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public GU39Hcg(kotlinx.coroutines.flow.HicDZW hicDZW, CoroutineContext coroutineContext, int i10, kotlinx.coroutines.channels.MY3jR mY3jR) {
        super(coroutineContext, i10, mY3jR);
        this.zYD7SXW6 = hicDZW;
    }

    public static /* synthetic */ Object uYRSwDm(GU39Hcg gU39Hcg, kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
        if (gU39Hcg.vo5p9AUA == -3) {
            CoroutineContext coroutineContext = continuation.get$context();
            CoroutineContext coroutineContextZPJpxWz = RNKsLmd.zPJpxWz(coroutineContext, gU39Hcg.njNibPNp);
            if (Intrinsics.areEqual(coroutineContextZPJpxWz, coroutineContext)) {
                Object objRJCQt16 = gU39Hcg.rJCQt16(jqavh, continuation);
                return objRJCQt16 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRJCQt16 : Unit.INSTANCE;
            }
            ContinuationInterceptor.Companion companion = ContinuationInterceptor.INSTANCE;
            if (Intrinsics.areEqual(coroutineContextZPJpxWz.get(companion), coroutineContext.get(companion))) {
                Object objMTWLV = gU39Hcg.mTWLV(jqavh, coroutineContextZPJpxWz, continuation);
                return objMTWLV == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMTWLV : Unit.INSTANCE;
            }
        }
        Object objCollect = super.collect(jqavh, continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public static /* synthetic */ Object yxejkub(GU39Hcg gU39Hcg, kotlinx.coroutines.channels.JmXmcSi jmXmcSi, Continuation continuation) {
        Object objRJCQt16 = gU39Hcg.rJCQt16(new IMpOqqn(jmXmcSi), continuation);
        return objRJCQt16 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRJCQt16 : Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.flow.internal.N1vNRFSd, kotlinx.coroutines.flow.HicDZW
    public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
        return uYRSwDm(this, jqavh, continuation);
    }

    public final Object mTWLV(kotlinx.coroutines.flow.JQAVH jqavh, CoroutineContext coroutineContext, Continuation continuation) {
        return XbU7b.eLbhX59K(coroutineContext, XbU7b.zDWsfFRp(jqavh, continuation.get$context()), null, new MY3jR(null), continuation, 4, null);
    }

    @Override // kotlinx.coroutines.flow.internal.N1vNRFSd
    public Object oZ7qYn(kotlinx.coroutines.channels.JmXmcSi jmXmcSi, Continuation continuation) {
        return yxejkub(this, jmXmcSi, continuation);
    }

    public abstract Object rJCQt16(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation);

    @Override // kotlinx.coroutines.flow.internal.N1vNRFSd
    public String toString() {
        return this.zYD7SXW6 + " -> " + super.toString();
    }
}
