package androidx.datastore.core;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class EY5bX {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(3, continuation);
        }

        public final Object invoke(LksRT6 lksRT6, boolean z10, Continuation<Object> continuation) {
            MY3jR mY3jR = new MY3jR(continuation);
            mY3jR.L$0 = lksRT6;
            return mY3jR.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            LksRT6 lksRT6 = (LksRT6) this.L$0;
            this.label = 1;
            Object objZDWsfFRp = lksRT6.zDWsfFRp(this);
            return objZDWsfFRp == coroutine_suspended ? coroutine_suspended : objZDWsfFRp;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((LksRT6) obj, ((Boolean) obj2).booleanValue(), (Continuation<Object>) obj3);
        }
    }

    public static final Object eszJ2B0a(ZKBAd zKBAd, Continuation continuation) {
        return zKBAd.ivfTYNl(new MY3jR(null), continuation);
    }
}
