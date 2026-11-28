package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class ECK8f implements JQAVH {
    public final JQAVH njNibPNp;
    public final Function2 vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ECK8f.this.eszJ2B0a(this);
        }
    }

    public ECK8f(JQAVH jqavh, Function2 function2) {
        this.njNibPNp = jqavh;
        this.vo5p9AUA = function2;
    }

    @Override // kotlinx.coroutines.flow.JQAVH
    public Object emit(Object obj, Continuation continuation) {
        return this.njNibPNp.emit(obj, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0076, code lost:
    
        if (((kotlinx.coroutines.flow.ECK8f) r7).eszJ2B0a(r0) == r1) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlinx.coroutines.flow.internal.XR9Xco] */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object eszJ2B0a(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof kotlinx.coroutines.flow.ECK8f.MY3jR
            if (r0 == 0) goto L13
            r0 = r7
            kotlinx.coroutines.flow.ECK8f$MY3jR r0 = (kotlinx.coroutines.flow.ECK8f.MY3jR) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.ECK8f$MY3jR r0 = new kotlinx.coroutines.flow.ECK8f$MY3jR
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L42
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r7)
            goto L79
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L34:
            java.lang.Object r2 = r0.L$1
            kotlinx.coroutines.flow.internal.XR9Xco r2 = (kotlinx.coroutines.flow.internal.XR9Xco) r2
            java.lang.Object r4 = r0.L$0
            kotlinx.coroutines.flow.ECK8f r4 = (kotlinx.coroutines.flow.ECK8f) r4
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L40
            goto L60
        L40:
            r7 = move-exception
            goto L7f
        L42:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.flow.internal.XR9Xco r2 = new kotlinx.coroutines.flow.internal.XR9Xco
            kotlinx.coroutines.flow.JQAVH r7 = r6.njNibPNp
            kotlin.coroutines.CoroutineContext r5 = r0.get$context()
            r2.<init>(r7, r5)
            kotlin.jvm.functions.Function2 r7 = r6.vo5p9AUA     // Catch: java.lang.Throwable -> L40
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L40
            r0.L$1 = r2     // Catch: java.lang.Throwable -> L40
            r0.label = r4     // Catch: java.lang.Throwable -> L40
            java.lang.Object r7 = r7.invoke(r2, r0)     // Catch: java.lang.Throwable -> L40
            if (r7 != r1) goto L5f
            goto L78
        L5f:
            r4 = r6
        L60:
            r2.releaseIntercepted()
            kotlinx.coroutines.flow.JQAVH r7 = r4.njNibPNp
            boolean r2 = r7 instanceof kotlinx.coroutines.flow.ECK8f
            if (r2 == 0) goto L7c
            kotlinx.coroutines.flow.ECK8f r7 = (kotlinx.coroutines.flow.ECK8f) r7
            r2 = 0
            r0.L$0 = r2
            r0.L$1 = r2
            r0.label = r3
            java.lang.Object r7 = r7.eszJ2B0a(r0)
            if (r7 != r1) goto L79
        L78:
            return r1
        L79:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L7c:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L7f:
            r2.releaseIntercepted()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.ECK8f.eszJ2B0a(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
