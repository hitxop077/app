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
public final class OSWQdga extends SuspendLambda implements Function2 {
    public final /* synthetic */ boolean ihueSqAL;
    public final /* synthetic */ PYjlD zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OSWQdga(boolean z10, PYjlD pYjlD, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = z10;
        this.zhrt = pYjlD;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OSWQdga(this.ihueSqAL, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new OSWQdga(this.ihueSqAL, this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        if (this.ihueSqAL) {
            this.zhrt.eLbhX59K.invoke("CALL_MONITOR", "Disconnected");
            this.zhrt.aXYSYCVY.invoke(Boxing.boxInt(223));
        } else {
            this.zhrt.eLbhX59K.invoke("CALL_MONITOR", "Idle");
        }
        return Unit.INSTANCE;
    }
}
