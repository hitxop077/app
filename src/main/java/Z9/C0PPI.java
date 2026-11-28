package Z9;

import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class C0PPI extends SuspendLambda implements Function2 {
    public final /* synthetic */ Rule g7XfShe;
    public int ihueSqAL;
    public Rule jy5Wq;
    public final /* synthetic */ Context qrcgs;
    public int xqdx76rP;
    public Context yDLVZ;
    public int zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0PPI(Rule rule, Context context, Continuation continuation) {
        super(2, continuation);
        this.qrcgs = context;
        this.g7XfShe = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C0PPI(this.g7XfShe, this.qrcgs, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Context context = this.qrcgs;
        return new C0PPI(this.g7XfShe, context, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0031 A[Catch: Exception -> 0x0017, TryCatch #0 {Exception -> 0x0017, blocks: (B:6:0x0013, B:15:0x0031, B:17:0x0037, B:20:0x003e, B:22:0x004d, B:21:0x0046, B:13:0x0025), top: B:29:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0037 A[Catch: Exception -> 0x0017, TryCatch #0 {Exception -> 0x0017, blocks: (B:6:0x0013, B:15:0x0031, B:17:0x0037, B:20:0x003e, B:22:0x004d, B:21:0x0046, B:13:0x0025), top: B:29:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0046 A[Catch: Exception -> 0x0017, TryCatch #0 {Exception -> 0x0017, blocks: (B:6:0x0013, B:15:0x0031, B:17:0x0037, B:20:0x003e, B:22:0x004d, B:21:0x0046, B:13:0x0025), top: B:29:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x005f A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x005d -> B:25:0x0060). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:15:0x0031
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.xqdx76rP
            r2 = 1
            if (r1 == 0) goto L22
            if (r1 != r2) goto L1a
            int r1 = r8.zhrt
            int r3 = r8.ihueSqAL
            ai.protectt.app.security.shouldnotobfuscated.dto.Rule r4 = r8.jy5Wq
            android.content.Context r5 = r8.yDLVZ
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L17
            goto L60
        L17:
            r0 = move-exception
            r9 = r0
            goto L62
        L1a:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L22:
            kotlin.ResultKt.throwOnFailure(r9)
            android.content.Context r9 = r8.qrcgs     // Catch: java.lang.Exception -> L17
            ai.protectt.app.security.shouldnotobfuscated.dto.Rule r1 = r8.g7XfShe     // Catch: java.lang.Exception -> L17
            r3 = 3
            r4 = 0
            r5 = r4
            r4 = r1
            r1 = r5
            r5 = r9
        L2f:
            if (r1 >= r3) goto L72
            boolean r9 = Z9.Ncz6mJ.qCP0O(r5)     // Catch: java.lang.Exception -> L17
            if (r9 != 0) goto L46
            boolean r9 = Z9.Ncz6mJ.egsKh(r5)     // Catch: java.lang.Exception -> L17
            if (r9 == 0) goto L3e
            goto L46
        L3e:
            int r9 = r4.getRuleid()     // Catch: java.lang.Exception -> L17
            Z9.Ncz6mJ.oyaOvpOs(r9, r4)     // Catch: java.lang.Exception -> L17
            goto L4d
        L46:
            java.lang.String r9 = Z9.Ncz6mJ.iQPti()     // Catch: java.lang.Exception -> L17
            Z9.Ncz6mJ.xAepMXB(r4, r9)     // Catch: java.lang.Exception -> L17
        L4d:
            r8.yDLVZ = r5     // Catch: java.lang.Exception -> L17
            r8.jy5Wq = r4     // Catch: java.lang.Exception -> L17
            r8.ihueSqAL = r3     // Catch: java.lang.Exception -> L17
            r8.zhrt = r1     // Catch: java.lang.Exception -> L17
            r8.xqdx76rP = r2     // Catch: java.lang.Exception -> L17
            r6 = 2000(0x7d0, double:9.88E-321)
            java.lang.Object r9 = kotlinx.coroutines.VX4rr.aXYSYCVY(r6, r8)     // Catch: java.lang.Exception -> L17
            if (r9 != r0) goto L60
            return r0
        L60:
            int r1 = r1 + r2
            goto L2f
        L62:
            ai.protectt.app.security.common.helper.LogUtil r0 = p021ai.protectt.app.security.common.helper.LogUtil.INSTANCE
            Z9.Ncz6mJ r1 = Z9.Ncz6mJ.eszJ2B0a
            java.lang.String r2 = r9.toString()
            r4 = 4
            r5 = 0
            java.lang.String r1 = "ScanUtils"
            r3 = 0
            p021ai.protectt.app.security.common.helper.LogUtil.error$default(r0, r1, r2, r3, r4, r5)
        L72:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: Z9.C0PPI.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
