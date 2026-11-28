package androidx.compose.material;

import androidx.compose.runtime.AWBQ0Hz;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Wg91SLQ implements androidx.compose.foundation.gestures.XR9Xco {
    public final Function1 eszJ2B0a;
    public final androidx.compose.runtime.FjjWA4N aXYSYCVY = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
    public final androidx.compose.foundation.gestures.NUIvmoc eLbhX59K = new AAnYcst();
    public final androidx.compose.foundation.VX4rr zDWsfFRp = new androidx.compose.foundation.VX4rr();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements androidx.compose.foundation.gestures.NUIvmoc {
        public AAnYcst() {
        }

        @Override // androidx.compose.foundation.gestures.NUIvmoc
        public void eszJ2B0a(float f10) {
            Wg91SLQ.this.osx7Pl0E().invoke(Float.valueOf(f10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<androidx.compose.foundation.gestures.NUIvmoc, Continuation<? super Unit>, Object> $block;
        final /* synthetic */ androidx.compose.foundation.ZQB7k $dragPriority;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(androidx.compose.foundation.ZQB7k zQB7k, Function2<? super androidx.compose.foundation.gestures.NUIvmoc, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$dragPriority = zQB7k;
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Wg91SLQ.this.new MY3jR(this.$dragPriority, this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Wg91SLQ.this.oZ7qYn(true);
                androidx.compose.foundation.VX4rr vX4rr = Wg91SLQ.this.zDWsfFRp;
                androidx.compose.foundation.gestures.NUIvmoc nUIvmoc = Wg91SLQ.this.eLbhX59K;
                androidx.compose.foundation.ZQB7k zQB7k = this.$dragPriority;
                Function2<androidx.compose.foundation.gestures.NUIvmoc, Continuation<? super Unit>, Object> function2 = this.$block;
                this.label = 1;
                if (vX4rr.osx7Pl0E(nUIvmoc, zQB7k, function2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Wg91SLQ.this.oZ7qYn(false);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public Wg91SLQ(Function1 function1) {
        this.eszJ2B0a = function1;
    }

    @Override // androidx.compose.foundation.gestures.XR9Xco
    public Object aXYSYCVY(androidx.compose.foundation.ZQB7k zQB7k, Function2 function2, Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.YcaGN.dUI84(new MY3jR(zQB7k, function2, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final boolean dUI84() {
        return ((Boolean) this.aXYSYCVY.getValue()).booleanValue();
    }

    public final void oZ7qYn(boolean z10) {
        this.aXYSYCVY.setValue(Boolean.valueOf(z10));
    }

    public final Function1 osx7Pl0E() {
        return this.eszJ2B0a;
    }
}
