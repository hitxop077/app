package p585t5;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Gyx10a extends SuspendLambda implements Function2 {
    public final /* synthetic */ Function2 zzzipaaa;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Gyx10a(Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.zzzipaaa = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Gyx10a(this.zzzipaaa, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new Gyx10a(this.zzzipaaa, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        this.zzzipaaa.invoke(Boxing.boxBoolean(false), "");
        return Unit.INSTANCE;
    }
}
