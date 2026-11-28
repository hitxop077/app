package Z9;

import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Jg4Z0Io9 extends SuspendLambda implements Function2 {
    public p349lb.MY3jR ihueSqAL;
    public int jy5Wq;
    public final /* synthetic */ Context qrcgs;
    public final /* synthetic */ Rule xqdx76rP;
    public Context yDLVZ;
    public Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Jg4Z0Io9(Rule rule, Context context, Continuation continuation) {
        super(2, continuation);
        this.xqdx76rP = rule;
        this.qrcgs = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Jg4Z0Io9(this.xqdx76rP, this.qrcgs, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new Jg4Z0Io9(this.xqdx76rP, this.qrcgs, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x009a A[Catch: all -> 0x0041, TRY_LEAVE, TryCatch #0 {all -> 0x0041, blocks: (B:19:0x003b, B:33:0x0092, B:35:0x009a, B:44:0x00e1), top: B:62:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b5 A[Catch: all -> 0x0021, TryCatch #1 {all -> 0x0021, blocks: (B:9:0x001c, B:52:0x0102, B:54:0x010a, B:56:0x0135, B:55:0x012c, B:16:0x0030, B:39:0x00ad, B:41:0x00b5, B:42:0x00d7), top: B:63:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00d7 A[Catch: all -> 0x0021, TRY_LEAVE, TryCatch #1 {all -> 0x0021, blocks: (B:9:0x001c, B:52:0x0102, B:54:0x010a, B:56:0x0135, B:55:0x012c, B:16:0x0030, B:39:0x00ad, B:41:0x00b5, B:42:0x00d7), top: B:63:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e1 A[Catch: all -> 0x0041, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0041, blocks: (B:19:0x003b, B:33:0x0092, B:35:0x009a, B:44:0x00e1), top: B:62:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:54:0x010a A[Catch: all -> 0x0021, TryCatch #1 {all -> 0x0021, blocks: (B:9:0x001c, B:52:0x0102, B:54:0x010a, B:56:0x0135, B:55:0x012c, B:16:0x0030, B:39:0x00ad, B:41:0x00b5, B:42:0x00d7), top: B:63:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:55:0x012c A[Catch: all -> 0x0021, TryCatch #1 {all -> 0x0021, blocks: (B:9:0x001c, B:52:0x0102, B:54:0x010a, B:56:0x0135, B:55:0x012c, B:16:0x0030, B:39:0x00ad, B:41:0x00b5, B:42:0x00d7), top: B:63:0x000e }] */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0066, code lost:
    
        if (r6 == r0) goto L50;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x00b5, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:54:0x010a, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v4, types: [lb.MY3jR] */
    /* JADX WARN: Type inference failed for: r12v43 */
    /* JADX WARN: Type inference failed for: r12v44 */
    /* JADX WARN: Type inference failed for: r12v45 */
    /* JADX WARN: Type inference failed for: r12v46 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [lb.MY3jR] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [lb.MY3jR] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [lb.MY3jR] */
    /* JADX WARN: Type inference failed for: r5v6, types: [lb.MY3jR] */
    /* JADX WARN: Type inference failed for: r5v7 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 320
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Z9.Jg4Z0Io9.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
