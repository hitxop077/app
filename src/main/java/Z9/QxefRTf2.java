package Z9;

import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class QxefRTf2 extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Rule yDLVZ;
    public final /* synthetic */ Context zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QxefRTf2(Rule rule, Context context, Continuation continuation) {
        super(2, continuation);
        this.zhrt = context;
        this.yDLVZ = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new QxefRTf2(this.yDLVZ, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Context context = this.zhrt;
        return new QxefRTf2(this.yDLVZ, context, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x005b, code lost:
    
        if (kotlinx.coroutines.HicDZW.dUI84(r12, r1, r11) == r0) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.ihueSqAL
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L23
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L17
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Exception -> L13
            goto L5e
        L13:
            r0 = move-exception
            r12 = r0
            goto Lb1
        L17:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L1f:
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Exception -> L13
            goto L3c
        L23:
            kotlin.ResultKt.throwOnFailure(r12)
            Z9.ANa7XE r12 = Z9.ANa7XE.eszJ2B0a     // Catch: java.lang.Exception -> L13
            android.content.Context r12 = r11.zhrt     // Catch: java.lang.Exception -> L13
            r11.ihueSqAL = r3     // Catch: java.lang.Exception -> L13
            kotlinx.coroutines.UjGBKKw r1 = kotlinx.coroutines.Q5YIo.aXYSYCVY()     // Catch: java.lang.Exception -> L13
            Z9.XHtY1tQ r3 = new Z9.XHtY1tQ     // Catch: java.lang.Exception -> L13
            r3.<init>(r12, r4)     // Catch: java.lang.Exception -> L13
            java.lang.Object r12 = kotlinx.coroutines.HicDZW.dUI84(r1, r3, r11)     // Catch: java.lang.Exception -> L13
            if (r12 != r0) goto L3c
            goto L5d
        L3c:
            java.util.HashMap r12 = (java.util.HashMap) r12     // Catch: java.lang.Exception -> L13
            boolean r1 = r12.isEmpty()     // Catch: java.lang.Exception -> L13
            if (r1 == 0) goto L6c
            boolean r12 = Z9.ANa7XE.pGHyP()     // Catch: java.lang.Exception -> L13
            if (r12 == 0) goto L5e
            kotlinx.coroutines.MNBnd r12 = kotlinx.coroutines.Q5YIo.eLbhX59K()     // Catch: java.lang.Exception -> L13
            Z9.RZwu3 r1 = new Z9.RZwu3     // Catch: java.lang.Exception -> L13
            ai.protectt.app.security.shouldnotobfuscated.dto.Rule r3 = r11.yDLVZ     // Catch: java.lang.Exception -> L13
            r1.<init>(r3, r4)     // Catch: java.lang.Exception -> L13
            r11.ihueSqAL = r2     // Catch: java.lang.Exception -> L13
            java.lang.Object r12 = kotlinx.coroutines.HicDZW.dUI84(r12, r1, r11)     // Catch: java.lang.Exception -> L13
            if (r12 != r0) goto L5e
        L5d:
            return r0
        L5e:
            Z9.Ncz6mJ r12 = Z9.Ncz6mJ.eszJ2B0a     // Catch: java.lang.Exception -> L13
            ai.protectt.app.security.shouldnotobfuscated.dto.Rule r12 = r11.yDLVZ     // Catch: java.lang.Exception -> L13
            int r12 = r12.getRuleid()     // Catch: java.lang.Exception -> L13
            ai.protectt.app.security.shouldnotobfuscated.dto.Rule r0 = r11.yDLVZ     // Catch: java.lang.Exception -> L13
            Z9.Ncz6mJ.oyaOvpOs(r12, r0)     // Catch: java.lang.Exception -> L13
            goto Lc2
        L6c:
            com.google.gson.Gson r0 = new com.google.gson.Gson     // Catch: java.lang.Exception -> L13
            r0.<init>()     // Catch: java.lang.Exception -> L13
            java.lang.String r0 = r0.toJson(r12)     // Catch: java.lang.Exception -> L13
            java.util.ArrayList r1 = Z9.ANa7XE.ivfTYNl     // Catch: java.lang.Exception -> L13
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Exception -> L13
            r1.add(r0)     // Catch: java.lang.Exception -> L13
            boolean r2 = Z9.ANa7XE.hOK23P5()     // Catch: java.lang.Exception -> L13
            if (r2 == 0) goto L9d
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Exception -> L13
            if (r1 != 0) goto L9d
            Z9.Ncz6mJ r1 = Z9.Ncz6mJ.eszJ2B0a     // Catch: java.lang.Exception -> L13
            ai.protectt.app.security.shouldnotobfuscated.dto.Rule r1 = r11.yDLVZ     // Catch: java.lang.Exception -> L13
            int r1 = r1.getRuleid()     // Catch: java.lang.Exception -> L13
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Exception -> L13
            java.util.Set r12 = r12.keySet()     // Catch: java.lang.Exception -> L13
            r2.<init>(r12)     // Catch: java.lang.Exception -> L13
            Z9.Ncz6mJ.aB0u11(r1, r2)     // Catch: java.lang.Exception -> L13
        L9d:
            ai.protectt.app.security.shouldnotobfuscated.dto.Rule r12 = r11.yDLVZ     // Catch: java.lang.Exception -> L13
            kotlinx.coroutines.OhhnIqrf r5 = kotlinx.coroutines.OhhnIqrf.njNibPNp     // Catch: java.lang.Exception -> L13
            kotlinx.coroutines.UjGBKKw r6 = kotlinx.coroutines.Q5YIo.aXYSYCVY()     // Catch: java.lang.Exception -> L13
            Z9.QwG7ExJ r8 = new Z9.QwG7ExJ     // Catch: java.lang.Exception -> L13
            r8.<init>(r12, r0, r4)     // Catch: java.lang.Exception -> L13
            r9 = 2
            r10 = 0
            r7 = 0
            kotlinx.coroutines.HicDZW.zDWsfFRp(r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Exception -> L13
            goto Lc2
        Lb1:
            ai.protectt.app.security.common.helper.LogUtil r0 = p021ai.protectt.app.security.common.helper.LogUtil.INSTANCE
            Z9.ANa7XE r1 = Z9.ANa7XE.eszJ2B0a
            java.lang.String r1 = r12.getMessage()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r2 = "ScanCore"
            r0.error(r2, r1, r12)
        Lc2:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: Z9.QxefRTf2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
