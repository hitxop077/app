package Z9;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class PI2oT3rO extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PI2oT3rO(Rule rule, Continuation continuation) {
        super(2, continuation);
        this.zhrt = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PI2oT3rO(this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new PI2oT3rO(this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0068, code lost:
    
        if (r7 == r0) goto L20;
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
            int r1 = r6.ihueSqAL
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L15
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L13
            goto L6b
        L13:
            r7 = move-exception
            goto L6e
        L15:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1d:
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L13
            goto L3e
        L21:
            kotlin.ResultKt.throwOnFailure(r7)
            Z9.Ncz6mJ r7 = Z9.Ncz6mJ.eszJ2B0a     // Catch: java.lang.Exception -> L13
            ai.protectt.app.security.main.NVYHbAY r7 = p021ai.protectt.app.security.main.N5ObrQe.zhrt     // Catch: java.lang.Exception -> L13
            android.content.Context r7 = p021ai.protectt.app.security.main.NVYHbAY.yDLVZ()     // Catch: java.lang.Exception -> L13
            r6.ihueSqAL = r4     // Catch: java.lang.Exception -> L13
            kotlinx.coroutines.UjGBKKw r1 = kotlinx.coroutines.Q5YIo.aXYSYCVY()     // Catch: java.lang.Exception -> L13
            Z9.T7aDR r4 = new Z9.T7aDR     // Catch: java.lang.Exception -> L13
            r4.<init>(r7, r2)     // Catch: java.lang.Exception -> L13
            java.lang.Object r7 = kotlinx.coroutines.HicDZW.dUI84(r1, r4, r6)     // Catch: java.lang.Exception -> L13
            if (r7 != r0) goto L3e
            goto L6a
        L3e:
            java.util.HashMap r7 = (java.util.HashMap) r7     // Catch: java.lang.Exception -> L13
            ai.protectt.app.security.common.helper.LogUtil r1 = p021ai.protectt.app.security.common.helper.LogUtil.INSTANCE     // Catch: java.lang.Exception -> L13
            Z9.Ncz6mJ r4 = Z9.Ncz6mJ.eszJ2B0a     // Catch: java.lang.Exception -> L13
            java.util.Set r4 = r7.keySet()     // Catch: java.lang.Exception -> L13
            java.lang.String r5 = "<get-keys>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)     // Catch: java.lang.Exception -> L13
            java.util.List r4 = kotlin.collections.CollectionsKt.toList(r4)     // Catch: java.lang.Exception -> L13
            java.util.Objects.toString(r4)     // Catch: java.lang.Exception -> L13
            r1.getClass()     // Catch: java.lang.Exception -> L13
            kotlinx.coroutines.MNBnd r1 = kotlinx.coroutines.Q5YIo.eLbhX59K()     // Catch: java.lang.Exception -> L13
            Z9.JH85XRg6 r4 = new Z9.JH85XRg6     // Catch: java.lang.Exception -> L13
            ai.protectt.app.security.shouldnotobfuscated.dto.Rule r5 = r6.zhrt     // Catch: java.lang.Exception -> L13
            r4.<init>(r7, r5, r2)     // Catch: java.lang.Exception -> L13
            r6.ihueSqAL = r3     // Catch: java.lang.Exception -> L13
            java.lang.Object r7 = kotlinx.coroutines.HicDZW.dUI84(r1, r4, r6)     // Catch: java.lang.Exception -> L13
            if (r7 != r0) goto L6b
        L6a:
            return r0
        L6b:
            kotlin.Unit r7 = (kotlin.Unit) r7     // Catch: java.lang.Exception -> L13
            return r7
        L6e:
            ai.protectt.app.security.common.helper.LogUtil r0 = p021ai.protectt.app.security.common.helper.LogUtil.INSTANCE
            Z9.Ncz6mJ r1 = Z9.Ncz6mJ.eszJ2B0a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "KeyLogger Prevention::Error: "
            r1.append(r2)
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "ScanUtils"
            r0.error(r2, r1, r7)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: Z9.PI2oT3rO.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
