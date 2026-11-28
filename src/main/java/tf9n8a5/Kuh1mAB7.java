package tf9n8a5;

import android.app.Activity;
import android.content.Context;
import com.paytm.sprint.sdk.SprintConfig;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.common.helper.Logger;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Kuh1mAB7 extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Activity yDLVZ;
    public final /* synthetic */ Context zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kuh1mAB7(Activity activity, Context context, Continuation continuation) {
        super(2, continuation);
        this.zhrt = context;
        this.yDLVZ = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Kuh1mAB7(this.yDLVZ, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Context context = this.zhrt;
        return new Kuh1mAB7(this.yDLVZ, context, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                cflp1x3.MY3jR.eszJ2B0a.eszJ2B0a();
                this.ihueSqAL = 1;
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(SprintConfig.DEFAULT_CACHE_TIMEOUT, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Logger logger = Logger.INSTANCE;
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Logger.openAllActivity$default(logger, NVYHbAY.yDLVZ(), null, 2, null);
            Logger.access$loggingLogger(logger, this.zhrt, this.yDLVZ);
        } catch (Exception e10) {
            LogUtil.INSTANCE.error(Logger.ihueSqAL, e10.toString(), e10);
        }
        return Unit.INSTANCE;
    }
}
