package p269io.ktor.client.statement;

import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.IMpOqqn;
import p269io.ktor.client.plugins.Bv3FS;
import p269io.ktor.utils.io.N1vNRFSd;
import p317ka.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class W7Cnq5 {
    public final p269io.ktor.client.RFQ3AA8 aXYSYCVY;
    public final LNd998w eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return W7Cnq5.this.aXYSYCVY(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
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
            return W7Cnq5.this.eszJ2B0a(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return W7Cnq5.this.eLbhX59K(this);
        }
    }

    public W7Cnq5(LNd998w builder, p269io.ktor.client.RFQ3AA8 client) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(client, "client");
        this.eszJ2B0a = builder;
        this.aXYSYCVY = client;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0083  */
    /* JADX WARN: Code duplicated, block: B:44:0x0084 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x008e, code lost:
    
        if (eszJ2B0a(r10, r0) == r1) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object aXYSYCVY(kotlin.jvm.functions.Function2 r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof io.ktor.client.statement.W7Cnq5.AAnYcst
            if (r0 == 0) goto L13
            r0 = r10
            io.ktor.client.statement.W7Cnq5$AAnYcst r0 = (io.ktor.client.statement.W7Cnq5.AAnYcst) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.client.statement.W7Cnq5$AAnYcst r0 = new io.ktor.client.statement.W7Cnq5$AAnYcst
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L5b
            if (r2 == r6) goto L53
            if (r2 == r5) goto L46
            if (r2 == r4) goto L40
            if (r2 == r3) goto L36
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L36:
            java.lang.Object r9 = r0.L$0
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.util.concurrent.CancellationException -> L3e
            goto L91
        L3e:
            r9 = move-exception
            goto L92
        L40:
            java.lang.Object r9 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.util.concurrent.CancellationException -> L3e
            return r9
        L46:
            java.lang.Object r9 = r0.L$0
            io.ktor.client.statement.RFQ3AA8 r9 = (p269io.ktor.client.statement.RFQ3AA8) r9
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L4e
            goto L79
        L4e:
            r10 = move-exception
            r7 = r10
            r10 = r9
            r9 = r7
            goto L86
        L53:
            java.lang.Object r9 = r0.L$0
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.util.concurrent.CancellationException -> L3e
            goto L69
        L5b:
            kotlin.ResultKt.throwOnFailure(r10)
            r0.L$0 = r9     // Catch: java.util.concurrent.CancellationException -> L3e
            r0.label = r6     // Catch: java.util.concurrent.CancellationException -> L3e
            java.lang.Object r10 = r8.eLbhX59K(r0)     // Catch: java.util.concurrent.CancellationException -> L3e
            if (r10 != r1) goto L69
            goto L90
        L69:
            io.ktor.client.statement.RFQ3AA8 r10 = (p269io.ktor.client.statement.RFQ3AA8) r10     // Catch: java.util.concurrent.CancellationException -> L3e
            r0.L$0 = r10     // Catch: java.lang.Throwable -> L85
            r0.label = r5     // Catch: java.lang.Throwable -> L85
            java.lang.Object r9 = r9.invoke(r10, r0)     // Catch: java.lang.Throwable -> L85
            if (r9 != r1) goto L76
            goto L90
        L76:
            r7 = r10
            r10 = r9
            r9 = r7
        L79:
            r0.L$0 = r10     // Catch: java.util.concurrent.CancellationException -> L3e
            r0.label = r4     // Catch: java.util.concurrent.CancellationException -> L3e
            java.lang.Object r9 = r8.eszJ2B0a(r9, r0)     // Catch: java.util.concurrent.CancellationException -> L3e
            if (r9 != r1) goto L84
            goto L90
        L84:
            return r10
        L85:
            r9 = move-exception
        L86:
            r0.L$0 = r9     // Catch: java.util.concurrent.CancellationException -> L3e
            r0.label = r3     // Catch: java.util.concurrent.CancellationException -> L3e
            java.lang.Object r10 = r8.eszJ2B0a(r10, r0)     // Catch: java.util.concurrent.CancellationException -> L3e
            if (r10 != r1) goto L91
        L90:
            return r1
        L91:
            throw r9     // Catch: java.util.concurrent.CancellationException -> L3e
        L92:
            java.lang.Throwable r9 = p348la.RFQ3AA8.eszJ2B0a(r9)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p269io.ktor.client.statement.W7Cnq5.aXYSYCVY(kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eLbhX59K(Continuation continuation) throws Throwable {
        RFQ3AA8 rfq3aa8;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i10 = rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        Object objDUI84 = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objDUI84);
                LNd998w lNd998wJAM6dcNA = new LNd998w().jAM6dcNA(this.eszJ2B0a);
                Bv3FS.dUI84(lNd998wJAM6dcNA);
                p269io.ktor.client.RFQ3AA8 rfq3aa9 = this.aXYSYCVY;
                rfq3aa8.label = 1;
                objDUI84 = rfq3aa9.dUI84(lNd998wJAM6dcNA, rfq3aa8);
                if (objDUI84 == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objDUI84);
            }
            return ((p269io.ktor.client.call.AAnYcst) objDUI84).ivfTYNl();
        } catch (CancellationException e10) {
            throw p348la.RFQ3AA8.eszJ2B0a(e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eszJ2B0a(p269io.ktor.client.statement.RFQ3AA8 rfq3aa8, Continuation continuation) {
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
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineContext.Element element = rfq3aa8.getCoroutineContext().get(IDClkQ0.eTQUrp);
            Intrinsics.checkNotNull(element);
            IMpOqqn iMpOqqn = (IMpOqqn) element;
            iMpOqqn.ivfTYNl();
            try {
                N1vNRFSd.eszJ2B0a(rfq3aa8.aXYSYCVY());
            } catch (Throwable unused) {
            }
            mY3jR.L$0 = iMpOqqn;
            mY3jR.label = 1;
            if (iMpOqqn.rrOpSI(mY3jR) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    public String toString() {
        return "HttpStatement[" + this.eszJ2B0a.zPJpxWz() + ']';
    }
}
