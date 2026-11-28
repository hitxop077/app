package Ib;

import Z9.Ic4QO;
import com.paytm.sprint.sdk.SprintConfig;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.VX4rr;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AAnYcst extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ MY3jR zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AAnYcst(MY3jR mY3jR, Continuation continuation) {
        super(2, continuation);
        this.zhrt = mY3jR;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AAnYcst(this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new AAnYcst(this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                Intrinsics.checkNotNullParameter(SFMiYa.DEBIT_BANK, "status");
                Intrinsics.checkNotNullParameter(SFMiYa.DEBIT_BANK, "<set-?>");
                N5ObrQe.rlMzNOjN = SFMiYa.DEBIT_BANK;
                this.ihueSqAL = 1;
                if (VX4rr.aXYSYCVY(SprintConfig.DEFAULT_CACHE_TIMEOUT, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Ic4QO ic4QO = N5ObrQe.b21f;
            Intrinsics.checkNotNull(ic4QO);
            ic4QO.getClass();
            if (Ic4QO.gA0EO(43) != null) {
                MY3jR.eszJ2B0a(this.zhrt);
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "LocationPermission", e10.toString(), null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
