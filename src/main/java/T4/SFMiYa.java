package T4;

import android.app.Activity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class SFMiYa extends SuspendLambda implements Function2 {
    public int zzzipaaa;
    public final /* synthetic */ Activity zzzipaab;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFMiYa(Activity activity, Continuation continuation) {
        super(2, continuation);
        this.zzzipaab = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SFMiYa(this.zzzipaab, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new SFMiYa(this.zzzipaab, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
    
        if (kotlinx.coroutines.HicDZW.dUI84(r6, r1, r5) == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.zzzipaaa
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r6)
            goto L49
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1a:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L2c
        L1e:
            kotlin.ResultKt.throwOnFailure(r6)
            T4.AAnYcst r6 = T4.AAnYcst.eszJ2B0a
            r5.zzzipaaa = r3
            java.lang.Object r6 = T4.AAnYcst.eszJ2B0a(r6, r5)
            if (r6 != r0) goto L2c
            goto L48
        L2c:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L49
            kotlinx.coroutines.MNBnd r6 = kotlinx.coroutines.Q5YIo.eLbhX59K()
            T4.VVpVRy r1 = new T4.VVpVRy
            android.app.Activity r3 = r5.zzzipaab
            r4 = 0
            r1.<init>(r3, r4)
            r5.zzzipaaa = r2
            java.lang.Object r6 = kotlinx.coroutines.HicDZW.dUI84(r6, r1, r5)
            if (r6 != r0) goto L49
        L48:
            return r0
        L49:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: T4.SFMiYa.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
