package C5;

import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class H8UuVVi extends SuspendLambda implements Function2 {
    public IDClkQ0 zzzipaaa;
    public long zzzipaab;
    public int zzzipaac;
    public /* synthetic */ Object zzzipaad;
    public final /* synthetic */ Context zzzipaae;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H8UuVVi(Context context, Continuation continuation) {
        super(2, continuation);
        this.zzzipaae = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        H8UuVVi h8UuVVi = new H8UuVVi(this.zzzipaae, continuation);
        h8UuVVi.zzzipaad = obj;
        return h8UuVVi;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        H8UuVVi h8UuVVi = new H8UuVVi(this.zzzipaae, (Continuation) obj2);
        h8UuVVi.zzzipaad = (QLaNltKD) obj;
        return h8UuVVi.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x009e, code lost:
    
        if (r1.rrOpSI(r14) == r0) goto L30;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r14.zzzipaac
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L39
            if (r1 == r4) goto L2d
            if (r1 == r3) goto L23
            if (r1 != r2) goto L1b
            kotlin.ResultKt.throwOnFailure(r15)     // Catch: java.lang.Exception -> L17
            goto La1
        L17:
            r0 = move-exception
            r15 = r0
            goto La7
        L1b:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L23:
            long r3 = r14.zzzipaab
            java.lang.Object r1 = r14.zzzipaad
            kotlinx.coroutines.IDClkQ0 r1 = (kotlinx.coroutines.IDClkQ0) r1
            kotlin.ResultKt.throwOnFailure(r15)     // Catch: java.lang.Exception -> L17
            goto L94
        L2d:
            long r6 = r14.zzzipaab
            kotlinx.coroutines.IDClkQ0 r1 = r14.zzzipaaa
            java.lang.Object r4 = r14.zzzipaad
            kotlinx.coroutines.IDClkQ0 r4 = (kotlinx.coroutines.IDClkQ0) r4
            kotlin.ResultKt.throwOnFailure(r15)     // Catch: java.lang.Exception -> L17
            goto L84
        L39:
            kotlin.ResultKt.throwOnFailure(r15)
            java.lang.Object r15 = r14.zzzipaad
            r6 = r15
            kotlinx.coroutines.QLaNltKD r6 = (kotlinx.coroutines.QLaNltKD) r6
            long r12 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L17
            C5.Jg4Z0Io9 r9 = new C5.Jg4Z0Io9     // Catch: java.lang.Exception -> L17
            android.content.Context r15 = r14.zzzipaae     // Catch: java.lang.Exception -> L17
            r9.<init>(r15, r5)     // Catch: java.lang.Exception -> L17
            r10 = 3
            r11 = 0
            r7 = 0
            r8 = 0
            kotlinx.coroutines.IDClkQ0 r15 = kotlinx.coroutines.HicDZW.zDWsfFRp(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> L17
            C5.XR9Xco r9 = new C5.XR9Xco     // Catch: java.lang.Exception -> L17
            android.content.Context r1 = r14.zzzipaae     // Catch: java.lang.Exception -> L17
            r9.<init>(r1, r5)     // Catch: java.lang.Exception -> L17
            r10 = 3
            r11 = 0
            r7 = 0
            r8 = 0
            kotlinx.coroutines.IDClkQ0 r1 = kotlinx.coroutines.HicDZW.zDWsfFRp(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> L17
            C5.JmXmcSi r9 = new C5.JmXmcSi     // Catch: java.lang.Exception -> L17
            android.content.Context r7 = r14.zzzipaae     // Catch: java.lang.Exception -> L17
            r9.<init>(r7, r5)     // Catch: java.lang.Exception -> L17
            r10 = 3
            r11 = 0
            r7 = 0
            r8 = 0
            kotlinx.coroutines.IDClkQ0 r6 = kotlinx.coroutines.HicDZW.zDWsfFRp(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> L17
            r14.zzzipaad = r1     // Catch: java.lang.Exception -> L17
            r14.zzzipaaa = r6     // Catch: java.lang.Exception -> L17
            r14.zzzipaab = r12     // Catch: java.lang.Exception -> L17
            r14.zzzipaac = r4     // Catch: java.lang.Exception -> L17
            java.lang.Object r15 = r15.rrOpSI(r14)     // Catch: java.lang.Exception -> L17
            if (r15 != r0) goto L81
            goto La0
        L81:
            r4 = r1
            r1 = r6
            r6 = r12
        L84:
            r14.zzzipaad = r1     // Catch: java.lang.Exception -> L17
            r14.zzzipaaa = r5     // Catch: java.lang.Exception -> L17
            r14.zzzipaab = r6     // Catch: java.lang.Exception -> L17
            r14.zzzipaac = r3     // Catch: java.lang.Exception -> L17
            java.lang.Object r15 = r4.rrOpSI(r14)     // Catch: java.lang.Exception -> L17
            if (r15 != r0) goto L93
            goto La0
        L93:
            r3 = r6
        L94:
            r14.zzzipaad = r5     // Catch: java.lang.Exception -> L17
            r14.zzzipaab = r3     // Catch: java.lang.Exception -> L17
            r14.zzzipaac = r2     // Catch: java.lang.Exception -> L17
            java.lang.Object r15 = r1.rrOpSI(r14)     // Catch: java.lang.Exception -> L17
            if (r15 != r0) goto La1
        La0:
            return r0
        La1:
            java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L17
            C5.MY3jR r15 = C5.MY3jR.eszJ2B0a     // Catch: java.lang.Exception -> L17
            goto Lac
        La7:
            C5.MY3jR r0 = C5.MY3jR.eszJ2B0a
            r15.getMessage()
        Lac:
            kotlin.Unit r15 = kotlin.Unit.INSTANCE
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: C5.H8UuVVi.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
