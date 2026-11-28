package p646v5;

import android.content.Context;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR extends SuspendLambda implements Function2 {
    public p349lb.MY3jR zzzipaaa;
    public RFQ3AA8 zzzipaab;
    public long zzzipaac;
    public int zzzipaad;
    public final /* synthetic */ RFQ3AA8 zzzipaae;
    public final /* synthetic */ SuspendLambda zzzipaaf;
    public final /* synthetic */ Context zzzipaag;
    public final /* synthetic */ List zzzipaah;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MY3jR(RFQ3AA8 rfq3aa8, Function3 function3, Context context, List list, Continuation continuation) {
        super(2, continuation);
        this.zzzipaae = rfq3aa8;
        this.zzzipaaf = (SuspendLambda) function3;
        this.zzzipaag = context;
        this.zzzipaah = list;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function3] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MY3jR(this.zzzipaae, this.zzzipaaf, this.zzzipaag, this.zzzipaah, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MY3jR) create((QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0079, code lost:
    
        if (r9.oZ7qYn() == r0) goto L22;
     */
    /* JADX WARN: Type inference failed for: r9v6, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function3] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.zzzipaad
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L2a
            if (r1 == r4) goto L22
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            kotlin.ResultKt.throwOnFailure(r9)
            goto L7c
        L16:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1e:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L69
        L22:
            v5.RFQ3AA8 r1 = r8.zzzipaab
            lb.MY3jR r4 = r8.zzzipaaa
            kotlin.ResultKt.throwOnFailure(r9)
            goto L48
        L2a:
            kotlin.ResultKt.throwOnFailure(r9)
            v5.RFQ3AA8 r9 = r8.zzzipaae
            r9.getClass()
            v5.RFQ3AA8 r9 = r8.zzzipaae
            lb.MY3jR r9 = r9.osx7Pl0E()
            v5.RFQ3AA8 r1 = r8.zzzipaae
            r8.zzzipaaa = r9
            r8.zzzipaab = r1
            r8.zzzipaad = r4
            java.lang.Object r4 = r9.osx7Pl0E(r5, r8)
            if (r4 != r0) goto L47
            goto L7b
        L47:
            r4 = r9
        L48:
            r1.eLbhX59K()     // Catch: java.lang.Throwable -> L7f
            kotlin.Unit r9 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L7f
            r4.dUI84(r5)
            kotlin.coroutines.jvm.internal.SuspendLambda r9 = r8.zzzipaaf
            android.content.Context r1 = r8.zzzipaag
            java.util.List r4 = r8.zzzipaah
            long r6 = java.lang.System.currentTimeMillis()
            r8.zzzipaaa = r5
            r8.zzzipaab = r5
            r8.zzzipaac = r6
            r8.zzzipaad = r3
            java.lang.Object r9 = r9.invoke(r1, r4, r8)
            if (r9 != r0) goto L69
            goto L7b
        L69:
            java.lang.System.currentTimeMillis()
            v5.RFQ3AA8 r9 = r8.zzzipaae
            r9.getClass()
            v5.RFQ3AA8 r9 = r8.zzzipaae
            r8.zzzipaad = r2
            kotlin.Unit r9 = r9.oZ7qYn()
            if (r9 != r0) goto L7c
        L7b:
            return r0
        L7c:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L7f:
            r9 = move-exception
            r4.dUI84(r5)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p646v5.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
