package kotlinx.coroutines.flow;

import kotlin.ExceptionsKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.InlineMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class JmXmcSi {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements HicDZW {
        public final /* synthetic */ HicDZW njNibPNp;
        public final /* synthetic */ Function3 vo5p9AUA;

        public static final class MY3jR extends ContinuationImpl {
            Object L$0;
            Object L$1;
            int label;
            /* synthetic */ Object result;

            public MY3jR(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AAnYcst.this.collect(null, this);
            }
        }

        public AAnYcst(HicDZW hicDZW, Function3 function3) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = function3;
        }

        /* JADX WARN: Code duplicated, block: B:35:0x0088  */
        /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(JQAVH jqavh, Continuation continuation) throws Throwable {
            MY3jR mY3jR;
            AAnYcst aAnYcst;
            ZQB7k zQB7k;
            Function3 function3;
            kotlinx.coroutines.flow.internal.XR9Xco xR9Xco;
            Throwable th2;
            kotlinx.coroutines.flow.internal.XR9Xco xR9Xco2;
            Object objInvoke;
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
                try {
                    HicDZW hicDZW = this.njNibPNp;
                    mY3jR.L$0 = this;
                    mY3jR.L$1 = jqavh;
                    mY3jR.label = 1;
                    if (hicDZW.collect(jqavh, mY3jR) != coroutine_suspended) {
                        aAnYcst = this;
                        xR9Xco = new kotlinx.coroutines.flow.internal.XR9Xco(jqavh, mY3jR.get$context());
                        Function3 function4 = aAnYcst.vo5p9AUA;
                        mY3jR.L$0 = xR9Xco;
                        mY3jR.L$1 = null;
                        mY3jR.label = 3;
                        InlineMarker.mark(6);
                        objInvoke = function4.invoke(xR9Xco, null, mY3jR);
                        InlineMarker.mark(7);
                        if (objInvoke != coroutine_suspended) {
                            xR9Xco2 = xR9Xco;
                            xR9Xco2.releaseIntercepted();
                            return Unit.INSTANCE;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    aAnYcst = this;
                    zQB7k = new ZQB7k(th);
                    function3 = aAnYcst.vo5p9AUA;
                    mY3jR.L$0 = th;
                    mY3jR.L$1 = null;
                    mY3jR.label = 2;
                    if (JmXmcSi.eLbhX59K(zQB7k, function3, th, mY3jR) == coroutine_suspended) {
                        throw th;
                    }
                }
                return coroutine_suspended;
            }
            if (i11 != 1) {
                if (i11 == 2) {
                    Throwable th4 = (Throwable) mY3jR.L$0;
                    ResultKt.throwOnFailure(obj);
                    throw th4;
                }
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xR9Xco2 = (kotlinx.coroutines.flow.internal.XR9Xco) mY3jR.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    xR9Xco2.releaseIntercepted();
                    return Unit.INSTANCE;
                } catch (Throwable th5) {
                    th2 = th5;
                    xR9Xco2.releaseIntercepted();
                    throw th2;
                }
            }
            jqavh = (JQAVH) mY3jR.L$1;
            aAnYcst = (AAnYcst) mY3jR.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                xR9Xco = new kotlinx.coroutines.flow.internal.XR9Xco(jqavh, mY3jR.get$context());
                try {
                    Function3 function5 = aAnYcst.vo5p9AUA;
                    mY3jR.L$0 = xR9Xco;
                    mY3jR.L$1 = null;
                    mY3jR.label = 3;
                    InlineMarker.mark(6);
                    objInvoke = function5.invoke(xR9Xco, null, mY3jR);
                    InlineMarker.mark(7);
                    if (objInvoke != coroutine_suspended) {
                        xR9Xco2 = xR9Xco;
                        xR9Xco2.releaseIntercepted();
                        return Unit.INSTANCE;
                    }
                } catch (Throwable th6) {
                    th2 = th6;
                    xR9Xco2 = xR9Xco;
                    xR9Xco2.releaseIntercepted();
                    throw th2;
                }
            } catch (Throwable th7) {
                th = th7;
                zQB7k = new ZQB7k(th);
                function3 = aAnYcst.vo5p9AUA;
                mY3jR.L$0 = th;
                mY3jR.L$1 = null;
                mY3jR.label = 2;
                if (JmXmcSi.eLbhX59K(zQB7k, function3, th, mY3jR) == coroutine_suspended) {
                    throw th;
                }
            }
            return coroutine_suspended;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JmXmcSi.eLbhX59K(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements HicDZW {
        public final /* synthetic */ Function2 njNibPNp;
        public final /* synthetic */ HicDZW vo5p9AUA;

        public static final class MY3jR extends ContinuationImpl {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            /* synthetic */ Object result;

            public MY3jR(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return RFQ3AA8.this.collect(null, this);
            }
        }

        public RFQ3AA8(Function2 function2, HicDZW hicDZW) {
            this.njNibPNp = function2;
            this.vo5p9AUA = hicDZW;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0080, code lost:
        
            if (r7.collect(r2, r0) == r1) goto L27;
         */
        @Override // kotlinx.coroutines.flow.HicDZW
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object collect(kotlinx.coroutines.flow.JQAVH r7, kotlin.coroutines.Continuation r8) throws java.lang.Throwable {
            /*
                r6 = this;
                boolean r0 = r8 instanceof kotlinx.coroutines.flow.JmXmcSi.RFQ3AA8.MY3jR
                if (r0 == 0) goto L13
                r0 = r8
                kotlinx.coroutines.flow.JmXmcSi$RFQ3AA8$MY3jR r0 = (kotlinx.coroutines.flow.JmXmcSi.RFQ3AA8.MY3jR) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                kotlinx.coroutines.flow.JmXmcSi$RFQ3AA8$MY3jR r0 = new kotlinx.coroutines.flow.JmXmcSi$RFQ3AA8$MY3jR
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L46
                if (r2 == r4) goto L34
                if (r2 != r3) goto L2c
                kotlin.ResultKt.throwOnFailure(r8)
                goto L83
            L2c:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L34:
                java.lang.Object r7 = r0.L$2
                kotlinx.coroutines.flow.internal.XR9Xco r7 = (kotlinx.coroutines.flow.internal.XR9Xco) r7
                java.lang.Object r2 = r0.L$1
                kotlinx.coroutines.flow.JQAVH r2 = (kotlinx.coroutines.flow.JQAVH) r2
                java.lang.Object r4 = r0.L$0
                kotlinx.coroutines.flow.JmXmcSi$RFQ3AA8 r4 = (kotlinx.coroutines.flow.JmXmcSi.RFQ3AA8) r4
                kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L44
                goto L6e
            L44:
                r8 = move-exception
                goto L8a
            L46:
                kotlin.ResultKt.throwOnFailure(r8)
                kotlinx.coroutines.flow.internal.XR9Xco r8 = new kotlinx.coroutines.flow.internal.XR9Xco
                kotlin.coroutines.CoroutineContext r2 = r0.get$context()
                r8.<init>(r7, r2)
                kotlin.jvm.functions.Function2 r2 = r6.njNibPNp     // Catch: java.lang.Throwable -> L86
                r0.L$0 = r6     // Catch: java.lang.Throwable -> L86
                r0.L$1 = r7     // Catch: java.lang.Throwable -> L86
                r0.L$2 = r8     // Catch: java.lang.Throwable -> L86
                r0.label = r4     // Catch: java.lang.Throwable -> L86
                r4 = 6
                kotlin.jvm.internal.InlineMarker.mark(r4)     // Catch: java.lang.Throwable -> L86
                java.lang.Object r2 = r2.invoke(r8, r0)     // Catch: java.lang.Throwable -> L86
                r4 = 7
                kotlin.jvm.internal.InlineMarker.mark(r4)     // Catch: java.lang.Throwable -> L86
                if (r2 != r1) goto L6b
                goto L82
            L6b:
                r4 = r6
                r2 = r7
                r7 = r8
            L6e:
                r7.releaseIntercepted()
                kotlinx.coroutines.flow.HicDZW r7 = r4.vo5p9AUA
                r8 = 0
                r0.L$0 = r8
                r0.L$1 = r8
                r0.L$2 = r8
                r0.label = r3
                java.lang.Object r7 = r7.collect(r2, r0)
                if (r7 != r1) goto L83
            L82:
                return r1
            L83:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            L86:
                r7 = move-exception
                r5 = r8
                r8 = r7
                r7 = r5
            L8a:
                r7.releaseIntercepted()
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.JmXmcSi.RFQ3AA8.collect(kotlinx.coroutines.flow.JQAVH, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public static final void aXYSYCVY(JQAVH jqavh) {
        if (jqavh instanceof ZQB7k) {
            throw ((ZQB7k) jqavh).njNibPNp;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object eLbhX59K(JQAVH jqavh, Function3 function3, Throwable th2, Continuation continuation) {
        MY3jR mY3jR;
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
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                mY3jR.L$0 = th2;
                mY3jR.label = 1;
                if (function3.invoke(jqavh, th2, mY3jR) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th2 = (Throwable) mY3jR.L$0;
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        } catch (Throwable th3) {
            if (th2 != null && th2 != th3) {
                ExceptionsKt.addSuppressed(th3, th2);
            }
            throw th3;
        }
    }

    public static final HicDZW ivfTYNl(HicDZW hicDZW, Function2 function2) {
        return new RFQ3AA8(function2, hicDZW);
    }

    public static final HicDZW zDWsfFRp(HicDZW hicDZW, Function3 function3) {
        return new AAnYcst(hicDZW, function3);
    }
}
