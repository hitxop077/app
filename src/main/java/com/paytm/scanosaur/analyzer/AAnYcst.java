package com.paytm.scanosaur.analyzer;

import I6.RFQ3AA8;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst implements S6.MY3jR {
    public final UjGBKKw aXYSYCVY;
    public final Set eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ U6.MY3jR $frame;
        int label;

        /* JADX INFO: renamed from: com.paytm.scanosaur.analyzer.AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1215MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ U6.MY3jR $frame;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ AAnYcst this$0;

            /* JADX INFO: renamed from: com.paytm.scanosaur.analyzer.AAnYcst$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1216MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ U6.MY3jR $frame;
                final /* synthetic */ com.paytm.scanosaur.analyzer.MY3jR $it;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1216MY3jR(com.paytm.scanosaur.analyzer.MY3jR mY3jR, U6.MY3jR mY3jR2, Continuation<? super C1216MY3jR> continuation) {
                    super(2, continuation);
                    this.$it = mY3jR;
                    this.$frame = mY3jR2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C1216MY3jR(this.$it, this.$frame, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        com.paytm.scanosaur.analyzer.MY3jR mY3jR = this.$it;
                        U6.MY3jR mY3jR2 = this.$frame;
                        this.label = 1;
                        if (mY3jR.eszJ2B0a(mY3jR2, this) == coroutine_suspended) {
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
                public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((C1216MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1215MY3jR(AAnYcst aAnYcst, U6.MY3jR mY3jR, Continuation<? super C1215MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = aAnYcst;
                this.$frame = mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C1215MY3jR c1215MY3jR = new C1215MY3jR(this.this$0, this.$frame, continuation);
                c1215MY3jR.L$0 = obj;
                return c1215MY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
                Set<com.paytm.scanosaur.analyzer.MY3jR> set = this.this$0.eszJ2B0a;
                U6.MY3jR mY3jR = this.$frame;
                for (com.paytm.scanosaur.analyzer.MY3jR mY3jR2 : set) {
                    if (mY3jR2.eLbhX59K()) {
                        Lx1jI.zDWsfFRp(qLaNltKD, null, null, new C1216MY3jR(mY3jR2, mY3jR, null), 3, null);
                    }
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C1215MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(U6.MY3jR mY3jR, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$frame = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new MY3jR(this.$frame, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                RFQ3AA8.eszJ2B0a().oZ7qYn();
                C1215MY3jR c1215MY3jR = new C1215MY3jR(AAnYcst.this, this.$frame, null);
                this.label = 1;
                if (S104V.eLbhX59K(c1215MY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AAnYcst(Set analyzers, UjGBKKw dispatcher) {
        Intrinsics.checkNotNullParameter(analyzers, "analyzers");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.eszJ2B0a = analyzers;
        this.aXYSYCVY = dispatcher;
    }

    @Override // S6.MY3jR
    public Object eszJ2B0a(U6.MY3jR mY3jR, Continuation continuation) {
        Object objDUI84 = HicDZW.dUI84(this.aXYSYCVY, new MY3jR(mY3jR, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    @Override // S6.MY3jR
    public void onCancel() {
        RFQ3AA8.eszJ2B0a().rjljd6i();
    }
}
