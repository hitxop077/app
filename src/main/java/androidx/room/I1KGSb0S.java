package androidx.room;

import java.util.concurrent.RejectedExecutionException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.MHwrO;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class I1KGSb0S {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function1 {
        final /* synthetic */ Function1<Continuation<Object>, Object> $block;
        final /* synthetic */ Qq2TyU2J $this_withTransaction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Qq2TyU2J qq2TyU2J, Function1<? super Continuation<Object>, ? extends Object> function1, Continuation<? super AAnYcst> continuation) {
            super(1, continuation);
            this.$this_withTransaction = qq2TyU2J;
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AAnYcst(this.$this_withTransaction, this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.$this_withTransaction.beginTransaction();
                    Function1<Continuation<Object>, Object> function1 = this.$block;
                    this.label = 1;
                    obj = function1.invoke(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.$this_withTransaction.setTransactionSuccessful();
                this.$this_withTransaction.endTransaction();
                return obj;
            } catch (Throwable th2) {
                this.$this_withTransaction.endTransaction();
                throw th2;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<Object> continuation) {
            return ((AAnYcst) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Runnable {
        public final /* synthetic */ Qq2TyU2J gmzPK;
        public final /* synthetic */ CoroutineContext njNibPNp;
        public final /* synthetic */ kotlinx.coroutines.SFMiYa vo5p9AUA;
        public final /* synthetic */ Function2 zYD7SXW6;

        /* JADX INFO: renamed from: androidx.room.I1KGSb0S$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0687MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ kotlinx.coroutines.SFMiYa $continuation;
            final /* synthetic */ Qq2TyU2J $this_startTransactionCoroutine;
            final /* synthetic */ Function2<kotlinx.coroutines.QLaNltKD, Continuation<Object>, Object> $transactionBlock;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0687MY3jR(Qq2TyU2J qq2TyU2J, kotlinx.coroutines.SFMiYa sFMiYa, Function2<? super kotlinx.coroutines.QLaNltKD, ? super Continuation<Object>, ? extends Object> function2, Continuation<? super C0687MY3jR> continuation) {
                super(2, continuation);
                this.$this_startTransactionCoroutine = qq2TyU2J;
                this.$continuation = sFMiYa;
                this.$transactionBlock = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0687MY3jR c0687MY3jR = new C0687MY3jR(this.$this_startTransactionCoroutine, this.$continuation, this.$transactionBlock, continuation);
                c0687MY3jR.L$0 = obj;
                return c0687MY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Continuation continuation;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineContext.Element element = ((kotlinx.coroutines.QLaNltKD) this.L$0).getCoroutineContext().get(ContinuationInterceptor.INSTANCE);
                    Intrinsics.checkNotNull(element);
                    CoroutineContext coroutineContextAXYSYCVY = I1KGSb0S.aXYSYCVY(this.$this_startTransactionCoroutine, (ContinuationInterceptor) element);
                    kotlinx.coroutines.SFMiYa sFMiYa = this.$continuation;
                    Result.Companion companion = Result.INSTANCE;
                    Function2<kotlinx.coroutines.QLaNltKD, Continuation<Object>, Object> function2 = this.$transactionBlock;
                    this.L$0 = sFMiYa;
                    this.label = 1;
                    obj = kotlinx.coroutines.HicDZW.dUI84(coroutineContextAXYSYCVY, function2, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    continuation = sFMiYa;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    continuation = (Continuation) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                continuation.resumeWith(Result.m429constructorimpl(obj));
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C0687MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public MY3jR(CoroutineContext coroutineContext, kotlinx.coroutines.SFMiYa sFMiYa, Qq2TyU2J qq2TyU2J, Function2 function2) {
            this.njNibPNp = coroutineContext;
            this.vo5p9AUA = sFMiYa;
            this.gmzPK = qq2TyU2J;
            this.zYD7SXW6 = function2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                kotlinx.coroutines.HicDZW.ivfTYNl(this.njNibPNp.minusKey(ContinuationInterceptor.INSTANCE), new C0687MY3jR(this.gmzPK, this.vo5p9AUA, this.zYD7SXW6, null));
            } catch (Throwable th2) {
                this.vo5p9AUA.osx7Pl0E(th2);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<Continuation<Object>, Object> $block;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(Function1<? super Continuation<Object>, ? extends Object> function1, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.$block, continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            AL02fFI aL02fFI;
            Throwable th2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aL02fFI = (AL02fFI) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    aL02fFI.zDWsfFRp();
                    return obj;
                } catch (Throwable th3) {
                    th2 = th3;
                    aL02fFI.zDWsfFRp();
                    throw th2;
                }
            }
            ResultKt.throwOnFailure(obj);
            CoroutineContext.Element element = ((kotlinx.coroutines.QLaNltKD) this.L$0).getCoroutineContext().get(AL02fFI.gmzPK);
            Intrinsics.checkNotNull(element);
            AL02fFI aL02fFI2 = (AL02fFI) element;
            aL02fFI2.aXYSYCVY();
            try {
                Function1<Continuation<Object>, Object> function1 = this.$block;
                this.L$0 = aL02fFI2;
                this.label = 1;
                Object objInvoke = function1.invoke(this);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                aL02fFI = aL02fFI2;
                obj = objInvoke;
                aL02fFI.zDWsfFRp();
                return obj;
            } catch (Throwable th4) {
                aL02fFI = aL02fFI2;
                th2 = th4;
                aL02fFI.zDWsfFRp();
                throw th2;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<Object> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final CoroutineContext aXYSYCVY(Qq2TyU2J qq2TyU2J, ContinuationInterceptor continuationInterceptor) {
        AL02fFI aL02fFI = new AL02fFI(continuationInterceptor);
        return continuationInterceptor.plus(aL02fFI).plus(MHwrO.eszJ2B0a(qq2TyU2J.getSuspendingTransactionId(), Integer.valueOf(System.identityHashCode(aL02fFI))));
    }

    public static final Object eLbhX59K(Qq2TyU2J qq2TyU2J, CoroutineContext coroutineContext, Function2 function2, Continuation continuation) throws Throwable {
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        try {
            qq2TyU2J.getTransactionExecutor().execute(new MY3jR(coroutineContext, vI3TfJlk, qq2TyU2J, function2));
        } catch (RejectedExecutionException e10) {
            vI3TfJlk.osx7Pl0E(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e10));
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public static final Object ivfTYNl(Qq2TyU2J qq2TyU2J, Function1 function1, Continuation continuation) {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(function1, null);
        AL02fFI aL02fFI = (AL02fFI) continuation.get$context().get(AL02fFI.gmzPK);
        ContinuationInterceptor continuationInterceptorELbhX59K = aL02fFI != null ? aL02fFI.eLbhX59K() : null;
        return continuationInterceptorELbhX59K != null ? kotlinx.coroutines.HicDZW.dUI84(continuationInterceptorELbhX59K, rfq3aa8, continuation) : eLbhX59K(qq2TyU2J, continuation.get$context(), rfq3aa8, continuation);
    }

    public static final Object zDWsfFRp(Qq2TyU2J qq2TyU2J, Function1 function1, Continuation continuation) {
        return AfGFIA.osx7Pl0E(qq2TyU2J, new AAnYcst(qq2TyU2J, function1, null), continuation);
    }
}
