package Z9;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class IMpOqqn extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Ic4QO yDLVZ;
    public final /* synthetic */ Response zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMpOqqn(Response response, Ic4QO ic4QO, Continuation continuation) {
        super(2, continuation);
        this.zhrt = response;
        this.yDLVZ = ic4QO;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new IMpOqqn(this.zhrt, this.yDLVZ, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new IMpOqqn(this.zhrt, this.yDLVZ, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            long forceCloseTime = this.zhrt.getForceCloseTime();
            this.ihueSqAL = 1;
            if (kotlinx.coroutines.VX4rr.aXYSYCVY(forceCloseTime, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (this.zhrt.getClearDataFlag()) {
            this.yDLVZ.ivfTYNl(1, this.zhrt);
        } else {
            this.yDLVZ.getClass();
            Ic4QO.rJCQt16(null);
        }
        return Unit.INSTANCE;
    }
}
