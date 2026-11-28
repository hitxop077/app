package tf9n8a5;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AL02fFI extends SuspendLambda implements Function2 {
    public int ihueSqAL;

    public AL02fFI(Continuation continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AL02fFI(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new AL02fFI((Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003a, code lost:
    
        if (r5.rjljd6i(r4) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.ihueSqAL
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r5)
            goto L3d
        L12:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L1a:
            kotlin.ResultKt.throwOnFailure(r5)
            goto L32
        L1e:
            kotlin.ResultKt.throwOnFailure(r5)
            ai.protectt.app.security.common.helper.LogUtil r5 = p021ai.protectt.app.security.common.helper.LogUtil.INSTANCE
            r5.getClass()
            tf9n8a5.CPitRVD r5 = tf9n8a5.CPitRVD.eszJ2B0a
            r4.ihueSqAL = r3
            r5 = 4
            java.lang.Object r5 = tf9n8a5.CPitRVD.eszJ2B0a(r5, r4)
            if (r5 != r0) goto L32
            goto L3c
        L32:
            tf9n8a5.CPitRVD r5 = tf9n8a5.CPitRVD.eszJ2B0a
            r4.ihueSqAL = r2
            java.lang.Object r5 = r5.rjljd6i(r4)
            if (r5 != r0) goto L3d
        L3c:
            return r0
        L3d:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: tf9n8a5.AL02fFI.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
