package net.one97.paytm.phoenix;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst extends FunctionReferenceImpl implements Function1, SuspendFunction {
        public AAnYcst(Object obj) {
            super(1, obj, Intrinsics.Kotlin.class, "suspendConversion0", "executeMainThread$suspendConversion0(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return MY3jR.ivfTYNl((Function0) this.receiver, continuation);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1815MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> $block;
        final /* synthetic */ long $timeInMillis;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C1815MY3jR(long j10, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super C1815MY3jR> continuation) {
            super(2, continuation);
            this.$timeInMillis = j10;
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C1815MY3jR(this.$timeInMillis, this.$block, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
        
            if (r7.invoke(r6) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r7)
                goto L37
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L2c
            L1e:
                kotlin.ResultKt.throwOnFailure(r7)
                long r4 = r6.$timeInMillis
                r6.label = r3
                java.lang.Object r7 = kotlinx.coroutines.VX4rr.aXYSYCVY(r4, r6)
                if (r7 != r0) goto L2c
                goto L36
            L2c:
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r7 = r6.$block
                r6.label = r2
                java.lang.Object r7 = r7.invoke(r6)
                if (r7 != r0) goto L37
            L36:
                return r0
            L37:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.phoenix.MY3jR.C1815MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C1815MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 extends FunctionReferenceImpl implements Function1, SuspendFunction {
        public RFQ3AA8(Object obj) {
            super(1, obj, Intrinsics.Kotlin.class, "suspendConversion0", "executeOnMainThreadWithDelay$suspendConversion0$0(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return MY3jR.dUI84((Function0) this.receiver, continuation);
        }
    }

    public static final /* synthetic */ Object dUI84(Function0 function0, Continuation continuation) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ Object ivfTYNl(Function0 function0, Continuation continuation) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public final void eLbhX59K(QLaNltKD scope, long j10, UjGBKKw dispatcher, Function1 block) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(block, "block");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(scope, dispatcher, null, new C1815MY3jR(j10, block, null), 2, null);
    }

    public final void osx7Pl0E(long j10, Function0 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        eLbhX59K(YcaGN.eszJ2B0a(Q5YIo.eLbhX59K()), j10, Q5YIo.eLbhX59K(), new RFQ3AA8(block));
    }

    public final void zDWsfFRp(Function0 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        eLbhX59K(YcaGN.eszJ2B0a(Q5YIo.eLbhX59K()), 0L, Q5YIo.eLbhX59K(), new AAnYcst(block));
    }
}
