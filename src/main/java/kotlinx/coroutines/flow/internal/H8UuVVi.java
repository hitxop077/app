package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class H8UuVVi {
    public static final Function3 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function3, SuspendFunction {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(3, kotlinx.coroutines.flow.JQAVH.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Object obj, Continuation<? super Unit> continuation) {
            return jqavh.emit(obj, continuation);
        }
    }

    static {
        MY3jR mY3jR = MY3jR.INSTANCE;
        Intrinsics.checkNotNull(mY3jR, "null cannot be cast to non-null type kotlin.Function3<kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>, kotlin.Any?, kotlin.coroutines.Continuation<kotlin.Unit>, kotlin.Any?>");
        eszJ2B0a = (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(mY3jR, 3);
    }
}
