package p021ai.protectt.app.security.main;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Ncpmrysb extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ N5ObrQe zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ncpmrysb(N5ObrQe n5ObrQe, Continuation continuation) {
        super(2, continuation);
        this.zhrt = n5ObrQe;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Ncpmrysb(this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new Ncpmrysb(this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0055, code lost:
    
        if (r3.eszJ2B0a(r4, r7, r1, r6) == r0) goto L26;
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
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 == r3) goto L1c
            if (r1 != r2) goto L14
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L12
            goto L78
        L12:
            r7 = move-exception
            goto L58
        L14:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1c:
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L12
            goto L2e
        L20:
            kotlin.ResultKt.throwOnFailure(r7)
            tf9n8a5.CPitRVD r7 = tf9n8a5.CPitRVD.eszJ2B0a     // Catch: java.lang.Exception -> L12
            r6.ihueSqAL = r3     // Catch: java.lang.Exception -> L12
            java.lang.Object r7 = r7.zPJpxWz(r6)     // Catch: java.lang.Exception -> L12
            if (r7 != r0) goto L2e
            goto L57
        L2e:
            ai.protectt.app.security.main.AppProtecttInteractor$Companion r7 = p021ai.protectt.app.security.main.AppProtecttInteractor.INSTANCE     // Catch: java.lang.Exception -> L12
            android.app.Activity r7 = r7.getCurrentActivity()     // Catch: java.lang.Exception -> L12
            Z9.Ic4QO r1 = p021ai.protectt.app.security.main.N5ObrQe.b21f     // Catch: java.lang.Exception -> L12
            if (r1 == 0) goto L3f
            r1 = 1059(0x423, float:1.484E-42)
            ai.protectt.app.security.shouldnotobfuscated.dto.Rule r1 = Z9.Ic4QO.gA0EO(r1)     // Catch: java.lang.Exception -> L12
            goto L40
        L3f:
            r1 = 0
        L40:
            if (r7 == 0) goto L78
            if (r1 == 0) goto L78
            tf9n8a5.HicDZW r3 = tf9n8a5.HicDZW.eszJ2B0a     // Catch: java.lang.Exception -> L12
            android.content.Context r4 = r7.getApplicationContext()     // Catch: java.lang.Exception -> L12
            java.lang.String r5 = "getApplicationContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)     // Catch: java.lang.Exception -> L12
            r6.ihueSqAL = r2     // Catch: java.lang.Exception -> L12
            java.lang.Object r7 = r3.eszJ2B0a(r4, r7, r1, r6)     // Catch: java.lang.Exception -> L12
            if (r7 != r0) goto L78
        L57:
            return r0
        L58:
            ai.protectt.app.security.common.helper.LogUtil r0 = p021ai.protectt.app.security.common.helper.LogUtil.INSTANCE
            ai.protectt.app.security.main.N5ObrQe r1 = r6.zhrt
            ai.protectt.app.security.main.NVYHbAY r2 = p021ai.protectt.app.security.main.N5ObrQe.zhrt
            r1.getClass()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "onBackOnline rule1059 dispatch failed: "
            r1.append(r2)
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "AppProtecttInteractor"
            r0.error(r2, r1, r7)
        L78:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p021ai.protectt.app.security.main.Ncpmrysb.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
