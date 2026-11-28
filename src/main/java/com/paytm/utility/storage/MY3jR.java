package com.paytm.utility.storage;

import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR {
    public static final QChIE25g aXYSYCVY;
    public static final QLaNltKD eLbhX59K;
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static final int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends AbstractCoroutineContextElement implements QChIE25g {
        public AAnYcst(QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) throws Throwable {
            Objects.toString(th2);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: com.paytm.utility.storage.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1247MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0<Unit> $function;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1247MY3jR(Function0<Unit> function0, Continuation<? super C1247MY3jR> continuation) {
            super(2, continuation);
            this.$function = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C1247MY3jR(this.$function, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$function.invoke();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C1247MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        AAnYcst aAnYcst = new AAnYcst(QChIE25g.mK94T);
        aXYSYCVY = aAnYcst;
        eLbhX59K = YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY().plus(aAnYcst));
        zDWsfFRp = 8;
    }

    public static final void eszJ2B0a(Function0 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        Lx1jI.zDWsfFRp(eLbhX59K, aXYSYCVY, null, new C1247MY3jR(function, null), 2, null);
    }
}
