package androidx.paging;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class W7Cnq5 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<Q5YIo, Continuation<? super Unit>, Object> $block;
        final /* synthetic */ IDClkQ0 $controller;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.paging.W7Cnq5$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0668MY3jR extends Lambda implements Function1 {
            final /* synthetic */ Q5YIo $$this$simpleChannelFlow;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0668MY3jR(Q5YIo q5YIo) {
                super(1);
                this.$$this$simpleChannelFlow = q5YIo;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Throwable th2) {
                kotlinx.coroutines.channels.H8UuVVi.MY3jR.eszJ2B0a(this.$$this$simpleChannelFlow, null, 1, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(IDClkQ0 iDClkQ0, Function2<? super Q5YIo, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$controller = iDClkQ0;
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$controller, this.$block, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Q5YIo q5YIo, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(q5YIo, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Q5YIo q5YIo = (Q5YIo) this.L$0;
                this.$controller.q1ORKN(new C0668MY3jR(q5YIo));
                Function2<Q5YIo, Continuation<? super Unit>, Object> function2 = this.$block;
                this.label = 1;
                if (function2.invoke(q5YIo, this) == coroutine_suspended) {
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
    }

    public static final kotlinx.coroutines.flow.HicDZW eszJ2B0a(IDClkQ0 controller, Function2 block) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(block, "block");
        return TPlO3.eszJ2B0a(new MY3jR(controller, block, null));
    }
}
