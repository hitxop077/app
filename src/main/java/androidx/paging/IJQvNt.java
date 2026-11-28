package androidx.paging;

import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class IJQvNt {
    public static final AAnYcst aXYSYCVY = new AAnYcst(null);
    public final RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IJQvNt.this.aXYSYCVY(0, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends CancellationException {
        private final IJQvNt runner;

        public MY3jR(IJQvNt runner) {
            Intrinsics.checkNotNullParameter(runner, "runner");
            this.runner = runner;
        }

        public final IJQvNt getRunner() {
            return this.runner;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> $block;
        final /* synthetic */ int $priority;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public N1vNRFSd(int i10, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$priority = i10;
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            N1vNRFSd n1vNRFSd = IJQvNt.this.new N1vNRFSd(this.$priority, this.$block, continuation);
            n1vNRFSd.L$0 = obj;
            return n1vNRFSd;
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x008b, code lost:
        
            if (r9.eszJ2B0a(r1, r8) == r0) goto L34;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [kotlinx.coroutines.IDClkQ0] */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v15 */
        /* JADX WARN: Type inference failed for: r1v9, types: [kotlinx.coroutines.IDClkQ0] */
        /* JADX WARN: Type inference failed for: r3v2, types: [androidx.paging.IJQvNt$RFQ3AA8] */
        /* JADX WARN: Type inference failed for: r9v15, types: [androidx.paging.IJQvNt$RFQ3AA8] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L3c
                if (r1 == r5) goto L34
                if (r1 == r4) goto L2a
                if (r1 == r3) goto L25
                if (r1 == r2) goto L1c
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L1c:
                java.lang.Object r0 = r8.L$0
                java.lang.Throwable r0 = (java.lang.Throwable) r0
                kotlin.ResultKt.throwOnFailure(r9)
                goto La0
            L25:
                kotlin.ResultKt.throwOnFailure(r9)
                goto La1
            L2a:
                java.lang.Object r1 = r8.L$0
                kotlinx.coroutines.IDClkQ0 r1 = (kotlinx.coroutines.IDClkQ0) r1
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L32
                goto L7c
            L32:
                r9 = move-exception
                goto L8e
            L34:
                java.lang.Object r1 = r8.L$0
                kotlinx.coroutines.IDClkQ0 r1 = (kotlinx.coroutines.IDClkQ0) r1
                kotlin.ResultKt.throwOnFailure(r9)
                goto L67
            L3c:
                kotlin.ResultKt.throwOnFailure(r9)
                java.lang.Object r9 = r8.L$0
                kotlinx.coroutines.QLaNltKD r9 = (kotlinx.coroutines.QLaNltKD) r9
                kotlin.coroutines.CoroutineContext r9 = r9.getCoroutineContext()
                kotlinx.coroutines.IDClkQ0$AAnYcst r1 = kotlinx.coroutines.IDClkQ0.eTQUrp
                kotlin.coroutines.CoroutineContext$Element r9 = r9.get(r1)
                if (r9 == 0) goto La4
                kotlinx.coroutines.IDClkQ0 r9 = (kotlinx.coroutines.IDClkQ0) r9
                androidx.paging.IJQvNt r1 = androidx.paging.IJQvNt.this
                androidx.paging.IJQvNt$RFQ3AA8 r1 = androidx.paging.IJQvNt.eszJ2B0a(r1)
                int r6 = r8.$priority
                r8.L$0 = r9
                r8.label = r5
                java.lang.Object r1 = r1.aXYSYCVY(r6, r9, r8)
                if (r1 != r0) goto L64
                goto L9e
            L64:
                r7 = r1
                r1 = r9
                r9 = r7
            L67:
                java.lang.Boolean r9 = (java.lang.Boolean) r9
                boolean r9 = r9.booleanValue()
                if (r9 == 0) goto La1
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r9 = r8.$block     // Catch: java.lang.Throwable -> L32
                r8.L$0 = r1     // Catch: java.lang.Throwable -> L32
                r8.label = r4     // Catch: java.lang.Throwable -> L32
                java.lang.Object r9 = r9.invoke(r8)     // Catch: java.lang.Throwable -> L32
                if (r9 != r0) goto L7c
                goto L9e
            L7c:
                androidx.paging.IJQvNt r9 = androidx.paging.IJQvNt.this
                androidx.paging.IJQvNt$RFQ3AA8 r9 = androidx.paging.IJQvNt.eszJ2B0a(r9)
                r2 = 0
                r8.L$0 = r2
                r8.label = r3
                java.lang.Object r9 = r9.eszJ2B0a(r1, r8)
                if (r9 != r0) goto La1
                goto L9e
            L8e:
                androidx.paging.IJQvNt r3 = androidx.paging.IJQvNt.this
                androidx.paging.IJQvNt$RFQ3AA8 r3 = androidx.paging.IJQvNt.eszJ2B0a(r3)
                r8.L$0 = r9
                r8.label = r2
                java.lang.Object r1 = r3.eszJ2B0a(r1, r8)
                if (r1 != r0) goto L9f
            L9e:
                return r0
            L9f:
                r0 = r9
            La0:
                throw r0
            La1:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            La4:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "Internal error. coroutineScope should've created a job."
                r9.<init>(r0)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.IJQvNt.N1vNRFSd.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public final boolean aXYSYCVY;
        public final p349lb.MY3jR eLbhX59K;
        public final IJQvNt eszJ2B0a;
        public int ivfTYNl;
        public IDClkQ0 zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends ContinuationImpl {
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            /* synthetic */ Object result;

            public AAnYcst(Continuation<? super AAnYcst> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return RFQ3AA8.this.aXYSYCVY(0, null, this);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends ContinuationImpl {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            /* synthetic */ Object result;

            public MY3jR(Continuation<? super MY3jR> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return RFQ3AA8.this.eszJ2B0a(null, this);
            }
        }

        public RFQ3AA8(IJQvNt singleRunner, boolean z10) {
            Intrinsics.checkNotNullParameter(singleRunner, "singleRunner");
            this.eszJ2B0a = singleRunner;
            this.aXYSYCVY = z10;
            this.eLbhX59K = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, kotlinx.coroutines.IDClkQ0] */
        /* JADX WARN: Type inference failed for: r11v1, types: [lb.MY3jR] */
        /* JADX WARN: Type inference failed for: r11v14 */
        /* JADX WARN: Type inference failed for: r11v15 */
        /* JADX WARN: Type inference failed for: r11v4, types: [lb.MY3jR] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r2v2 */
        /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v4, types: [kotlinx.coroutines.IDClkQ0] */
        /* JADX WARN: Type inference failed for: r2v5 */
        /* JADX WARN: Type inference failed for: r2v8 */
        public final Object aXYSYCVY(int i10, IDClkQ0 iDClkQ0, Continuation continuation) {
            AAnYcst aAnYcst;
            RFQ3AA8 rfq3aa8;
            ?? r10;
            p349lb.MY3jR mY3jR;
            ?? r11;
            RFQ3AA8 rfq3aa9;
            int i11;
            if (continuation instanceof AAnYcst) {
                aAnYcst = (AAnYcst) continuation;
                int i12 = aAnYcst.label;
                if ((i12 & Integer.MIN_VALUE) != 0) {
                    aAnYcst.label = i12 - Integer.MIN_VALUE;
                } else {
                    aAnYcst = new AAnYcst(continuation);
                }
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
            Object obj = aAnYcst.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i13 = aAnYcst.label;
            boolean z10 = true;
            try {
                if (i13 == 0) {
                    ResultKt.throwOnFailure(obj);
                    p349lb.MY3jR mY3jR2 = this.eLbhX59K;
                    aAnYcst.L$0 = this;
                    aAnYcst.L$1 = iDClkQ0;
                    aAnYcst.L$2 = mY3jR2;
                    aAnYcst.I$0 = i10;
                    aAnYcst.label = 1;
                    if (mY3jR2.osx7Pl0E(null, aAnYcst) != coroutine_suspended) {
                        rfq3aa8 = this;
                        r10 = iDClkQ0;
                        mY3jR = mY3jR2;
                    }
                    return coroutine_suspended;
                }
                if (i13 == 1) {
                    i10 = aAnYcst.I$0;
                    p349lb.MY3jR mY3jR3 = (p349lb.MY3jR) aAnYcst.L$2;
                    IDClkQ0 iDClkQ1 = (IDClkQ0) aAnYcst.L$1;
                    rfq3aa8 = (RFQ3AA8) aAnYcst.L$0;
                    ResultKt.throwOnFailure(obj);
                    r10 = iDClkQ1;
                    mY3jR = mY3jR3;
                } else {
                    if (i13 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = aAnYcst.I$0;
                    p349lb.MY3jR mY3jR4 = (p349lb.MY3jR) aAnYcst.L$2;
                    IDClkQ0 iDClkQ2 = (IDClkQ0) aAnYcst.L$1;
                    rfq3aa9 = (RFQ3AA8) aAnYcst.L$0;
                    ResultKt.throwOnFailure(obj);
                    r11 = iDClkQ2;
                    mY3jR = mY3jR4;
                }
                rfq3aa8 = rfq3aa9;
                r10 = r11;
                rfq3aa8.zDWsfFRp = r10;
                rfq3aa8.ivfTYNl = i10;
                iDClkQ0 = mY3jR;
                Boolean boolBoxBoolean = Boxing.boxBoolean(z10);
                iDClkQ0.dUI84(null);
                return boolBoxBoolean;
                IDClkQ0 iDClkQ3 = rfq3aa8.zDWsfFRp;
                if (iDClkQ3 == null || !iDClkQ3.isActive() || (i11 = rfq3aa8.ivfTYNl) < i10 || (i11 == i10 && rfq3aa8.aXYSYCVY)) {
                    if (iDClkQ3 != null) {
                        iDClkQ3.dUI84(new MY3jR(rfq3aa8.eszJ2B0a));
                    }
                    if (iDClkQ3 != null) {
                        aAnYcst.L$0 = rfq3aa8;
                        aAnYcst.L$1 = r10;
                        aAnYcst.L$2 = mY3jR;
                        aAnYcst.I$0 = i10;
                        aAnYcst.label = 2;
                        if (iDClkQ3.rrOpSI(aAnYcst) != coroutine_suspended) {
                            r11 = r10;
                            rfq3aa9 = rfq3aa8;
                            mY3jR = mY3jR;
                            rfq3aa8 = rfq3aa9;
                            r10 = r11;
                        }
                        return coroutine_suspended;
                    }
                    rfq3aa8.zDWsfFRp = r10;
                    rfq3aa8.ivfTYNl = i10;
                    iDClkQ0 = mY3jR;
                } else {
                    z10 = false;
                    iDClkQ0 = mY3jR;
                }
                Boolean boolBoxBoolean2 = Boxing.boxBoolean(z10);
                iDClkQ0.dUI84(null);
                return boolBoxBoolean2;
            } catch (Throwable th2) {
                iDClkQ0.dUI84(null);
                throw th2;
            }
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public final Object eszJ2B0a(IDClkQ0 iDClkQ0, Continuation continuation) {
            MY3jR mY3jR;
            p349lb.MY3jR mY3jR2;
            RFQ3AA8 rfq3aa8;
            if (continuation instanceof MY3jR) {
                mY3jR = (MY3jR) continuation;
                int i10 = mY3jR.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    mY3jR.label = i10 - Integer.MIN_VALUE;
                } else {
                    mY3jR = new MY3jR(continuation);
                }
            } else {
                mY3jR = new MY3jR(continuation);
            }
            Object obj = mY3jR.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = mY3jR.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                mY3jR2 = this.eLbhX59K;
                mY3jR.L$0 = this;
                mY3jR.L$1 = iDClkQ0;
                mY3jR.L$2 = mY3jR2;
                mY3jR.label = 1;
                if (mY3jR2.osx7Pl0E(null, mY3jR) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                rfq3aa8 = this;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p349lb.MY3jR mY3jR3 = (p349lb.MY3jR) mY3jR.L$2;
                IDClkQ0 iDClkQ1 = (IDClkQ0) mY3jR.L$1;
                rfq3aa8 = (RFQ3AA8) mY3jR.L$0;
                ResultKt.throwOnFailure(obj);
                mY3jR2 = mY3jR3;
                iDClkQ0 = iDClkQ1;
            }
            try {
                if (iDClkQ0 == rfq3aa8.zDWsfFRp) {
                    rfq3aa8.zDWsfFRp = null;
                }
                Unit unit = Unit.INSTANCE;
                return Unit.INSTANCE;
            } finally {
                mY3jR2.dUI84(null);
            }
        }
    }

    public IJQvNt(boolean z10) {
        this.eszJ2B0a = new RFQ3AA8(this, z10);
    }

    public static /* synthetic */ Object eLbhX59K(IJQvNt iJQvNt, int i10, Function1 function1, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return iJQvNt.aXYSYCVY(i10, function1, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object aXYSYCVY(int i10, Function1 function1, Continuation continuation) {
        LNd998w lNd998w;
        IJQvNt iJQvNt;
        if (continuation instanceof LNd998w) {
            lNd998w = (LNd998w) continuation;
            int i11 = lNd998w.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                lNd998w.label = i11 - Integer.MIN_VALUE;
            } else {
                lNd998w = new LNd998w(continuation);
            }
        } else {
            lNd998w = new LNd998w(continuation);
        }
        Object obj = lNd998w.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = lNd998w.label;
        if (i12 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                N1vNRFSd n1vNRFSd = new N1vNRFSd(i10, function1, null);
                lNd998w.L$0 = this;
                lNd998w.label = 1;
                if (kotlinx.coroutines.YcaGN.dUI84(n1vNRFSd, lNd998w) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (MY3jR e10) {
                e = e10;
                iJQvNt = this;
                if (e.getRunner() != iJQvNt) {
                    throw e;
                }
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            iJQvNt = (IJQvNt) lNd998w.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (MY3jR e11) {
                e = e11;
                if (e.getRunner() != iJQvNt) {
                    throw e;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ IJQvNt(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? true : z10);
    }
}
