package I5;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LksRT6 extends SuspendLambda implements Function2 {
    public /* synthetic */ Object zzzipaaa;
    public final /* synthetic */ J5.AAnYcst zzzipaab;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LksRT6(J5.AAnYcst aAnYcst, Continuation continuation) {
        super(2, continuation);
        this.zzzipaab = aAnYcst;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LksRT6 lksRT6 = new LksRT6(this.zzzipaab, continuation);
        lksRT6.zzzipaaa = obj;
        return lksRT6;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LksRT6 lksRT6 = new LksRT6(this.zzzipaab, (Continuation) obj2);
        lksRT6.zzzipaaa = (List) obj;
        return lksRT6.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        return this.zzzipaab.eLbhX59K((List) this.zzzipaaa, p497q7.SFMiYa.BINARY_MAGISK);
    }
}
