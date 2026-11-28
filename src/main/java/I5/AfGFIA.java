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
public final class AfGFIA extends SuspendLambda implements Function2 {
    public /* synthetic */ Object zzzipaaa;
    public final /* synthetic */ J5.AAnYcst zzzipaab;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AfGFIA(J5.AAnYcst aAnYcst, Continuation continuation) {
        super(2, continuation);
        this.zzzipaab = aAnYcst;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AfGFIA afGFIA = new AfGFIA(this.zzzipaab, continuation);
        afGFIA.zzzipaaa = obj;
        return afGFIA;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AfGFIA afGFIA = new AfGFIA(this.zzzipaab, (Continuation) obj2);
        afGFIA.zzzipaaa = (List) obj;
        return afGFIA.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        return this.zzzipaab.eLbhX59K((List) this.zzzipaaa, p497q7.SFMiYa.BINARY_SU);
    }
}
