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
public final class O0DWnU extends SuspendLambda implements Function2 {
    public /* synthetic */ Object zzzipaaa;
    public final /* synthetic */ J5.AAnYcst zzzipaab;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O0DWnU(J5.AAnYcst aAnYcst, Continuation continuation) {
        super(2, continuation);
        this.zzzipaab = aAnYcst;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        O0DWnU o0DWnU = new O0DWnU(this.zzzipaab, continuation);
        o0DWnU.zzzipaaa = obj;
        return o0DWnU;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        O0DWnU o0DWnU = new O0DWnU(this.zzzipaab, (Continuation) obj2);
        o0DWnU.zzzipaaa = (List) obj;
        return o0DWnU.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        return this.zzzipaab.aXYSYCVY((List) this.zzzipaaa);
    }
}
