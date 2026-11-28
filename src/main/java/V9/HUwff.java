package V9;

import Z9.Ic4QO;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class HUwff extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ CuakH3s9 yDLVZ;
    public final /* synthetic */ Response zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HUwff(Response response, CuakH3s9 cuakH3s9, Continuation continuation) {
        super(2, continuation);
        this.zhrt = response;
        this.yDLVZ = cuakH3s9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HUwff(this.zhrt, this.yDLVZ, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new HUwff(this.zhrt, this.yDLVZ, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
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
            Ic4QO ic4QO = N5ObrQe.b21f;
            Intrinsics.checkNotNull(ic4QO);
            ic4QO.ivfTYNl(2, this.zhrt);
        } else {
            CuakH3s9.cNOKsX();
        }
        return Unit.INSTANCE;
    }
}
