package p585t5;

import C5.AAnYcst;
import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class SFMiYa extends SuspendLambda implements Function2 {
    public int zzzipaaa;
    public final /* synthetic */ Function2 zzzipaab;
    public final /* synthetic */ Context zzzipaac;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFMiYa(Function2 function2, Context context, Continuation continuation) {
        super(2, continuation);
        this.zzzipaab = function2;
        this.zzzipaac = context;
    }

    public static final CharSequence zzzipaaa(AAnYcst aAnYcst) {
        return aAnYcst.eszJ2B0a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SFMiYa(this.zzzipaab, this.zzzipaac, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new SFMiYa(this.zzzipaab, this.zzzipaac, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x017b, code lost:
    
        if (kotlinx.coroutines.HicDZW.dUI84(r15, r0, r14) == r1) goto L68;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 385
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p585t5.SFMiYa.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
