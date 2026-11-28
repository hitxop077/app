package tf9n8a5;

import android.app.Activity;
import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class SUkpKn2 extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Activity yDLVZ;
    public final /* synthetic */ Context zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SUkpKn2(Activity activity, Context context, Continuation continuation) {
        super(2, continuation);
        this.zhrt = context;
        this.yDLVZ = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SUkpKn2(this.yDLVZ, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Context context = this.zhrt;
        return new SUkpKn2(this.yDLVZ, context, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005e, code lost:
    
        if (r1.eszJ2B0a(r3, r7, "SAFE", r6) == r0) goto L25;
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
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r7)
            goto L61
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1a:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L42
        L1e:
            kotlin.ResultKt.throwOnFailure(r7)
            tf9n8a5.SFMiYa r7 = tf9n8a5.SFMiYa.eszJ2B0a
            android.content.Context r1 = r6.zhrt
            monitor-enter(r7)
            java.lang.String r4 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4)     // Catch: java.lang.Throwable -> L34
            java.io.File r4 = tf9n8a5.SFMiYa.zDWsfFRp     // Catch: java.lang.Throwable -> L34
            if (r4 != 0) goto L36
            r7.qLLw0g(r1)     // Catch: java.lang.Throwable -> L34
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L34
            goto L37
        L34:
            r0 = move-exception
            goto L64
        L36:
            monitor-exit(r7)
        L37:
            r6.ihueSqAL = r3
            r4 = 3000(0xbb8, double:1.482E-320)
            java.lang.Object r7 = kotlinx.coroutines.VX4rr.aXYSYCVY(r4, r6)
            if (r7 != r0) goto L42
            goto L60
        L42:
            android.app.Activity r7 = r6.yDLVZ
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            java.lang.String r3 = "nonprod"
            java.lang.Object[] r7 = new java.lang.Object[]{r7, r1, r3}
            tf9n8a5.H8UuVVi r1 = tf9n8a5.H8UuVVi.eszJ2B0a
            klo.yui.bnm.NativeInteractor r3 = klo.yui.bnm.NativeInteractor.INSTANCE
            java.lang.String r3 = r3.str500()
            r6.ihueSqAL = r2
            java.lang.String r2 = "SAFE"
            java.lang.Object r7 = r1.eszJ2B0a(r3, r7, r2, r6)
            if (r7 != r0) goto L61
        L60:
            return r0
        L61:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L64:
            monitor-exit(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tf9n8a5.SUkpKn2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
