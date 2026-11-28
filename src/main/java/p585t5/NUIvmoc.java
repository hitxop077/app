package p585t5;

import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class NUIvmoc extends SuspendLambda implements Function2 {
    public int zzzipaaa;
    public final /* synthetic */ Function2 zzzipaab;
    public final /* synthetic */ Context zzzipaac;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NUIvmoc(Function2 function2, Context context, Continuation continuation) {
        super(2, continuation);
        this.zzzipaab = function2;
        this.zzzipaac = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NUIvmoc(this.zzzipaab, this.zzzipaac, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new NUIvmoc(this.zzzipaab, this.zzzipaac, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e9, code lost:
    
        if (kotlinx.coroutines.HicDZW.dUI84(r11, r1, r10) == r0) goto L48;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p585t5.NUIvmoc.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
