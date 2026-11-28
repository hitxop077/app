package androidx.datastore.preferences.core;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w implements androidx.datastore.core.HicDZW {
    public final androidx.datastore.core.HicDZW eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<XbU7b, Continuation<? super XbU7b>, Object> $transform;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Function2<? super XbU7b, ? super Continuation<? super XbU7b>, ? extends Object> function2, Continuation<? super MY3jR> continuation) {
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
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                XbU7b xbU7b = (XbU7b) this.L$0;
                Function2<XbU7b, Continuation<? super XbU7b>, Object> function2 = this.$transform;
                this.label = 1;
                obj = function2.invoke(xbU7b, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            XbU7b xbU7b2 = (XbU7b) obj;
            Intrinsics.checkNotNull(xbU7b2, "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences");
            ((RFQ3AA8) xbU7b2).dUI84();
            return xbU7b2;
        }
    }

    public LNd998w(androidx.datastore.core.HicDZW delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.eszJ2B0a = delegate;
    }

    @Override // androidx.datastore.core.HicDZW
    public Object eszJ2B0a(Function2 function2, Continuation continuation) {
        return this.eszJ2B0a.eszJ2B0a(new MY3jR(function2, null), continuation);
    }

    @Override // androidx.datastore.core.HicDZW
    public kotlinx.coroutines.flow.HicDZW getData() {
        return this.eszJ2B0a.getData();
    }
}
