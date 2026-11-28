package Z9;

import java.util.concurrent.atomic.AtomicBoolean;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JWMyM extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Rule yDLVZ;
    public /* synthetic */ Object zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JWMyM(Rule rule, Continuation continuation) {
        super(2, continuation);
        this.yDLVZ = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        JWMyM jWMyM = new JWMyM(this.yDLVZ, continuation);
        jWMyM.zhrt = obj;
        return jWMyM;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        JWMyM jWMyM = new JWMyM(this.yDLVZ, (Continuation) obj2);
        jWMyM.zhrt = (kotlinx.coroutines.QLaNltKD) obj;
        return jWMyM.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.QLaNltKD qLaNltKD;
        String strWPull;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.zhrt;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.zhrt;
            try {
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Throwable unused) {
                    LogUtil.INSTANCE.getClass();
                }
            } finally {
                HX5kI.eszJ2B0a.set(false);
                NativeInteractor.INSTANCE.wHalt();
            }
        }
        while (kotlinx.coroutines.YcaGN.rjljd6i(qLaNltKD)) {
            AtomicBoolean atomicBoolean = HX5kI.eszJ2B0a;
            try {
                strWPull = NativeInteractor.INSTANCE.wPull();
            } catch (Throwable unused2) {
                strWPull = "";
            }
            if (HX5kI.eLbhX59K(this.yDLVZ, HX5kI.eszJ2B0a(strWPull))) {
                break;
            }
            this.zhrt = qLaNltKD;
            this.ihueSqAL = 1;
            if (kotlinx.coroutines.VX4rr.aXYSYCVY(1000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
