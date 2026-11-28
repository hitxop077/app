package androidx.room.coroutines;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CWlPQz9u;
import kotlinx.coroutines.H8UuVVi;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.RkdvoZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class SFMiYa {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<QLaNltKD, Continuation<Object>, Object> $block;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes7.dex */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ H8UuVVi $deferred;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(H8UuVVi h8UuVVi, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.$deferred = h8UuVVi;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(this.$deferred, continuation);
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
                H8UuVVi h8UuVVi = this.$deferred;
                this.label = 1;
                Object objRjljd6i = h8UuVVi.rjljd6i(this);
                return objRjljd6i == coroutine_suspended ? coroutine_suspended : objRjljd6i;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<Object> continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: androidx.room.coroutines.SFMiYa$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0698MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Function2<QLaNltKD, Continuation<Object>, Object> $block;
            final /* synthetic */ H8UuVVi $deferred;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0698MY3jR(H8UuVVi h8UuVVi, Function2<? super QLaNltKD, ? super Continuation<Object>, ? extends Object> function2, Continuation<? super C0698MY3jR> continuation) {
                super(2, continuation);
                this.$deferred = h8UuVVi;
                this.$block = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0698MY3jR c0698MY3jR = new C0698MY3jR(this.$deferred, this.$block, continuation);
                c0698MY3jR.L$0 = obj;
                return c0698MY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                H8UuVVi h8UuVVi;
                Object objM429constructorimpl;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
                    H8UuVVi h8UuVVi2 = this.$deferred;
                    Function2<QLaNltKD, Continuation<Object>, Object> function2 = this.$block;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        this.L$0 = h8UuVVi2;
                        this.label = 1;
                        obj = function2.invoke(qLaNltKD, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        h8UuVVi = h8UuVVi2;
                    } catch (Throwable th2) {
                        th = th2;
                        h8UuVVi = h8UuVVi2;
                        Result.Companion companion2 = Result.INSTANCE;
                        objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th));
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    h8UuVVi = (H8UuVVi) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        Result.Companion companion3 = Result.INSTANCE;
                        objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th));
                    }
                }
                objM429constructorimpl = Result.m429constructorimpl(obj);
                RkdvoZ.eLbhX59K(h8UuVVi, objM429constructorimpl);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C0698MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Function2<? super QLaNltKD, ? super Continuation<Object>, ? extends Object> function2, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$block, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CoroutineContext.Element element = ((QLaNltKD) this.L$0).getCoroutineContext().get(ContinuationInterceptor.INSTANCE);
            Intrinsics.checkNotNull(element);
            ContinuationInterceptor continuationInterceptor = (ContinuationInterceptor) element;
            H8UuVVi h8UuVViAXYSYCVY = RkdvoZ.aXYSYCVY(null, 1, null);
            kotlinx.coroutines.HicDZW.eLbhX59K(OhhnIqrf.njNibPNp, continuationInterceptor, CWlPQz9u.UNDISPATCHED, new C0698MY3jR(h8UuVViAXYSYCVY, this.$block, null));
            while (!h8UuVViAXYSYCVY.yxejkub()) {
                try {
                    return kotlinx.coroutines.HicDZW.ivfTYNl(continuationInterceptor, new AAnYcst(h8UuVViAXYSYCVY, null));
                } catch (InterruptedException unused) {
                }
            }
            return h8UuVViAXYSYCVY.oZ7qYn();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<Object> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Object eszJ2B0a(Function2 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Thread.interrupted();
        return kotlinx.coroutines.JQAVH.aXYSYCVY(null, new MY3jR(block, null), 1, null);
    }
}
