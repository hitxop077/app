package androidx.lifecycle;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class O5Z56VT6 implements kotlinx.coroutines.QLaNltKD {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Function2<? super kotlinx.coroutines.QLaNltKD, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return O5Z56VT6.this.new AAnYcst(this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                VI3TfJlk vI3TfJlkEszJ2B0a = O5Z56VT6.this.eszJ2B0a();
                Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> function2 = this.$block;
                this.label = 1;
                if (QChIE25g.aXYSYCVY(vI3TfJlkEszJ2B0a, function2, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Function2<? super kotlinx.coroutines.QLaNltKD, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return O5Z56VT6.this.new MY3jR(this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                VI3TfJlk vI3TfJlkEszJ2B0a = O5Z56VT6.this.eszJ2B0a();
                Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> function2 = this.$block;
                this.label = 1;
                if (QChIE25g.eszJ2B0a(vI3TfJlkEszJ2B0a, function2, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(Function2<? super kotlinx.coroutines.QLaNltKD, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return O5Z56VT6.this.new RFQ3AA8(this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                VI3TfJlk vI3TfJlkEszJ2B0a = O5Z56VT6.this.eszJ2B0a();
                Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> function2 = this.$block;
                this.label = 1;
                if (QChIE25g.eLbhX59K(vI3TfJlkEszJ2B0a, function2, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final IDClkQ0 aXYSYCVY(Function2 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return kotlinx.coroutines.Lx1jI.zDWsfFRp(this, null, null, new MY3jR(block, null), 3, null);
    }

    public final IDClkQ0 eLbhX59K(Function2 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return kotlinx.coroutines.Lx1jI.zDWsfFRp(this, null, null, new AAnYcst(block, null), 3, null);
    }

    public abstract VI3TfJlk eszJ2B0a();

    public final IDClkQ0 zDWsfFRp(Function2 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return kotlinx.coroutines.Lx1jI.zDWsfFRp(this, null, null, new RFQ3AA8(block, null), 3, null);
    }
}
