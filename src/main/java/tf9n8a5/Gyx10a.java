package tf9n8a5;

import android.app.Activity;
import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Gyx10a extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Activity yDLVZ;
    public final /* synthetic */ Context zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Gyx10a(Activity activity, Context context, Continuation continuation) {
        super(2, continuation);
        this.zhrt = context;
        this.yDLVZ = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Gyx10a(this.yDLVZ, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Context context = this.zhrt;
        return new Gyx10a(this.yDLVZ, context, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007f A[Catch: Exception -> 0x0016, TryCatch #0 {Exception -> 0x0016, blocks: (B:7:0x0011, B:28:0x008a, B:13:0x0021, B:23:0x0061, B:25:0x007f, B:14:0x0025, B:20:0x003e, B:17:0x002c), top: B:33:0x0009 }] */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0087, code lost:
    
        if (kotlinx.coroutines.VX4rr.aXYSYCVY(com.paytm.sprint.sdk.SprintConfig.DEFAULT_CACHE_TIMEOUT, r7) == r0) goto L27;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.ihueSqAL
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L29
            if (r1 == r4) goto L25
            if (r1 == r3) goto L21
            if (r1 != r2) goto L19
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L16
            goto L8a
        L16:
            r8 = move-exception
            goto La2
        L19:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L21:
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L16
            goto L61
        L25:
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L16
            goto L3e
        L29:
            kotlin.ResultKt.throwOnFailure(r8)
            tf9n8a5.SFMiYa r8 = tf9n8a5.SFMiYa.eszJ2B0a     // Catch: java.lang.Exception -> L16
            android.content.Context r1 = r7.zhrt     // Catch: java.lang.Exception -> L16
            r8.zDWsfFRp(r1)     // Catch: java.lang.Exception -> L16
            r7.ihueSqAL = r4     // Catch: java.lang.Exception -> L16
            r5 = 3000(0xbb8, double:1.482E-320)
            java.lang.Object r8 = kotlinx.coroutines.VX4rr.aXYSYCVY(r5, r7)     // Catch: java.lang.Exception -> L16
            if (r8 != r0) goto L3e
            goto L89
        L3e:
            android.app.Activity r8 = r7.yDLVZ     // Catch: java.lang.Exception -> L16
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)     // Catch: java.lang.Exception -> L16
            ai.protectt.app.security.main.AppProtecttInteractor$Companion r4 = p021ai.protectt.app.security.main.AppProtecttInteractor.INSTANCE     // Catch: java.lang.Exception -> L16
            java.lang.String r4 = r4.getBaseAppFlavors()     // Catch: java.lang.Exception -> L16
            java.lang.Object[] r8 = new java.lang.Object[]{r8, r1, r4}     // Catch: java.lang.Exception -> L16
            tf9n8a5.H8UuVVi r1 = tf9n8a5.H8UuVVi.eszJ2B0a     // Catch: java.lang.Exception -> L16
            klo.yui.bnm.NativeInteractor r4 = klo.yui.bnm.NativeInteractor.INSTANCE     // Catch: java.lang.Exception -> L16
            java.lang.String r4 = r4.str41()     // Catch: java.lang.Exception -> L16
            r7.ihueSqAL = r3     // Catch: java.lang.Exception -> L16
            java.lang.String r3 = "SAFE"
            java.lang.Object r8 = r1.eszJ2B0a(r4, r8, r3, r7)     // Catch: java.lang.Exception -> L16
            if (r8 != r0) goto L61
            goto L89
        L61:
            ai.protectt.app.security.common.helper.LogUtil r1 = p021ai.protectt.app.security.common.helper.LogUtil.INSTANCE     // Catch: java.lang.Exception -> L16
            ai.protectt.app.security.common.helper.LoggingServiceUtil r3 = p021ai.protectt.app.security.common.helper.LoggingServiceUtil.INSTANCE     // Catch: java.lang.Exception -> L16
            r3.getTAG()     // Catch: java.lang.Exception -> L16
            java.util.Objects.toString(r8)     // Catch: java.lang.Exception -> L16
            r1.getClass()     // Catch: java.lang.Exception -> L16
            java.lang.String r8 = java.lang.String.valueOf(r8)     // Catch: java.lang.Exception -> L16
            klo.yui.bnm.NativeInteractor r1 = klo.yui.bnm.NativeInteractor.INSTANCE     // Catch: java.lang.Exception -> L16
            r3 = 7
            java.lang.String r1 = r1.ps(r3)     // Catch: java.lang.Exception -> L16
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r1)     // Catch: java.lang.Exception -> L16
            if (r8 != 0) goto Lba
            r7.ihueSqAL = r2     // Catch: java.lang.Exception -> L16
            r1 = 5000(0x1388, double:2.4703E-320)
            java.lang.Object r8 = kotlinx.coroutines.VX4rr.aXYSYCVY(r1, r7)     // Catch: java.lang.Exception -> L16
            if (r8 != r0) goto L8a
        L89:
            return r0
        L8a:
            klo.yui.bnm.NativeInteractor r8 = klo.yui.bnm.NativeInteractor.INSTANCE     // Catch: java.lang.Exception -> L16
            java.lang.String r0 = r8.str43()     // Catch: java.lang.Exception -> L16
            android.app.Activity r1 = r7.yDLVZ     // Catch: java.lang.Exception -> L16
            r2 = 8
            java.lang.String r8 = r8.ps(r2)     // Catch: java.lang.Exception -> L16
            java.lang.Object[] r8 = new java.lang.Object[]{r1, r8}     // Catch: java.lang.Exception -> L16
            android.app.Activity r1 = r7.yDLVZ     // Catch: java.lang.Exception -> L16
            tf9n8a5.H8UuVVi.ivfTYNl(r0, r8, r1)     // Catch: java.lang.Exception -> L16
            goto Lba
        La2:
            ai.protectt.app.security.common.helper.LogUtil r0 = p021ai.protectt.app.security.common.helper.LogUtil.INSTANCE
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = ">>>>>>>>>>>> isDebugger: Error: "
            r1.append(r2)
            r1.append(r8)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "TAG"
            r0.error(r2, r1, r8)
        Lba:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: tf9n8a5.Gyx10a.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
