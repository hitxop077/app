package kotlinx.coroutines.flow.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.FtzTzIH2;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class W7Cnq5 extends N1vNRFSd {
    public final int xINpNt2d;
    public final kotlinx.coroutines.flow.HicDZW zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
        public final /* synthetic */ kotlinx.coroutines.channels.JmXmcSi gmzPK;
        public final /* synthetic */ IDClkQ0 njNibPNp;
        public final /* synthetic */ p349lb.GU39Hcg vo5p9AUA;
        public final /* synthetic */ IMpOqqn zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends ContinuationImpl {
            Object L$0;
            Object L$1;
            int label;
            /* synthetic */ Object result;

            public AAnYcst(Continuation<? super AAnYcst> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return MY3jR.this.emit(null, this);
            }
        }

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.W7Cnq5$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1527MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ IMpOqqn $collector;
            final /* synthetic */ kotlinx.coroutines.flow.HicDZW $inner;
            final /* synthetic */ p349lb.GU39Hcg $semaphore;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1527MY3jR(kotlinx.coroutines.flow.HicDZW hicDZW, IMpOqqn iMpOqqn, p349lb.GU39Hcg gU39Hcg, Continuation<? super C1527MY3jR> continuation) {
                super(2, continuation);
                this.$inner = hicDZW;
                this.$collector = iMpOqqn;
                this.$semaphore = gU39Hcg;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1527MY3jR(this.$inner, this.$collector, this.$semaphore, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                try {
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        kotlinx.coroutines.flow.HicDZW hicDZW = this.$inner;
                        IMpOqqn iMpOqqn = this.$collector;
                        this.label = 1;
                        if (hicDZW.collect(iMpOqqn, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    this.$semaphore.release();
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    this.$semaphore.release();
                    throw th2;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C1527MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public MY3jR(IDClkQ0 iDClkQ0, p349lb.GU39Hcg gU39Hcg, kotlinx.coroutines.channels.JmXmcSi jmXmcSi, IMpOqqn iMpOqqn) {
            this.njNibPNp = iDClkQ0;
            this.vo5p9AUA = gU39Hcg;
            this.gmzPK = jmXmcSi;
            this.zYD7SXW6 = iMpOqqn;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final Object emit(kotlinx.coroutines.flow.HicDZW hicDZW, Continuation continuation) {
            AAnYcst aAnYcst;
            MY3jR mY3jR;
            if (continuation instanceof AAnYcst) {
                aAnYcst = (AAnYcst) continuation;
                int i10 = aAnYcst.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aAnYcst.label = i10 - Integer.MIN_VALUE;
                } else {
                    aAnYcst = new AAnYcst(continuation);
                }
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
            Object obj = aAnYcst.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = aAnYcst.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                IDClkQ0 iDClkQ0 = this.njNibPNp;
                if (iDClkQ0 != null) {
                    FtzTzIH2.uYRSwDm(iDClkQ0);
                }
                p349lb.GU39Hcg gU39Hcg = this.vo5p9AUA;
                aAnYcst.L$0 = this;
                aAnYcst.L$1 = hicDZW;
                aAnYcst.label = 1;
                if (gU39Hcg.eLbhX59K(aAnYcst) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mY3jR = this;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                hicDZW = (kotlinx.coroutines.flow.HicDZW) aAnYcst.L$1;
                mY3jR = (MY3jR) aAnYcst.L$0;
                ResultKt.throwOnFailure(obj);
            }
            kotlinx.coroutines.Lx1jI.zDWsfFRp(mY3jR.gmzPK, null, null, new C1527MY3jR(hicDZW, mY3jR.zYD7SXW6, mY3jR.vo5p9AUA, null), 3, null);
            return Unit.INSTANCE;
        }
    }

    public /* synthetic */ W7Cnq5(kotlinx.coroutines.flow.HicDZW hicDZW, int i10, CoroutineContext coroutineContext, int i11, kotlinx.coroutines.channels.MY3jR mY3jR, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(hicDZW, i10, (i12 & 4) != 0 ? EmptyCoroutineContext.INSTANCE : coroutineContext, (i12 & 8) != 0 ? -2 : i11, (i12 & 16) != 0 ? kotlinx.coroutines.channels.MY3jR.SUSPEND : mY3jR);
    }

    @Override // kotlinx.coroutines.flow.internal.N1vNRFSd
    public Object oZ7qYn(kotlinx.coroutines.channels.JmXmcSi jmXmcSi, Continuation continuation) {
        Object objCollect = this.zYD7SXW6.collect(new MY3jR((IDClkQ0) continuation.get$context().get(IDClkQ0.eTQUrp), p349lb.Bv3FS.aXYSYCVY(this.xINpNt2d, 0, 2, null), jmXmcSi, new IMpOqqn(jmXmcSi)), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.flow.internal.N1vNRFSd
    public String osx7Pl0E() {
        return "concurrency=" + this.xINpNt2d;
    }

    @Override // kotlinx.coroutines.flow.internal.N1vNRFSd
    public N1vNRFSd rjljd6i(CoroutineContext coroutineContext, int i10, kotlinx.coroutines.channels.MY3jR mY3jR) {
        return new W7Cnq5(this.zYD7SXW6, this.xINpNt2d, coroutineContext, i10, mY3jR);
    }

    @Override // kotlinx.coroutines.flow.internal.N1vNRFSd
    public kotlinx.coroutines.channels.XR9Xco uTIfLNK0(QLaNltKD qLaNltKD) {
        return kotlinx.coroutines.channels.O5Z56VT6.ivfTYNl(qLaNltKD, this.njNibPNp, this.vo5p9AUA, qLLw0g());
    }

    public W7Cnq5(kotlinx.coroutines.flow.HicDZW hicDZW, int i10, CoroutineContext coroutineContext, int i11, kotlinx.coroutines.channels.MY3jR mY3jR) {
        super(coroutineContext, i11, mY3jR);
        this.zYD7SXW6 = hicDZW;
        this.xINpNt2d = i10;
    }
}
