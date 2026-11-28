package kotlinx.coroutines.flow;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class SFMiYa {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ HicDZW $this_launchIn;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(HicDZW hicDZW, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$this_launchIn = hicDZW;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$this_launchIn, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                HicDZW hicDZW = this.$this_launchIn;
                this.label = 1;
                if (Lx1jI.zPJpxWz(hicDZW, this) == coroutine_suspended) {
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

    public static final Object aXYSYCVY(HicDZW hicDZW, Function2 function2, Continuation continuation) {
        Object objZPJpxWz = Lx1jI.zPJpxWz(U080F.aXYSYCVY(Lx1jI.aNB31q(hicDZW, function2), 0, null, 2, null), continuation);
        return objZPJpxWz == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZPJpxWz : Unit.INSTANCE;
    }

    public static final Object eLbhX59K(JQAVH jqavh, HicDZW hicDZW, Continuation continuation) {
        Lx1jI.c1pvtY(jqavh);
        Object objCollect = hicDZW.collect(jqavh, continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public static final Object eszJ2B0a(HicDZW hicDZW, Continuation continuation) {
        Object objCollect = hicDZW.collect(kotlinx.coroutines.flow.internal.AXWzg4r.njNibPNp, continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public static final IDClkQ0 zDWsfFRp(HicDZW hicDZW, kotlinx.coroutines.QLaNltKD qLaNltKD) {
        return kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new MY3jR(hicDZW, null), 3, null);
    }
}
