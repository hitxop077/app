package Z9;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class BgOcqi extends SuspendLambda implements Function2 {
    public final /* synthetic */ Kuh1mAB7 ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BgOcqi(Kuh1mAB7 kuh1mAB7, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = kuh1mAB7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BgOcqi(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new BgOcqi(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        this.ihueSqAL.aXYSYCVY.invoke(Boxing.boxInt(1100));
        return Unit.INSTANCE;
    }
}
