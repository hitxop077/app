package V9;

import Z9.Ic4QO;
import android.app.Activity;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class BcXKTU extends SuspendLambda implements Function2 {
    public final /* synthetic */ int ihueSqAL;
    public final /* synthetic */ CuakH3s9 zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BcXKTU(int i10, CuakH3s9 cuakH3s9, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = i10;
        this.zhrt = cuakH3s9;
    }

    public static final void ihueSqAL(CuakH3s9 cuakH3s9, Response response) {
        cuakH3s9.f4bPf(response);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BcXKTU(this.ihueSqAL, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new BcXKTU(this.ihueSqAL, this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            Ic4QO ic4QO = N5ObrQe.b21f;
            Intrinsics.checkNotNull(ic4QO);
            int i10 = this.ihueSqAL;
            ic4QO.getClass();
            final Response responseEszJ2B0a = Ic4QO.eszJ2B0a(i10);
            Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            final CuakH3s9 cuakH3s9 = this.zhrt;
            currentActivity.runOnUiThread(new Runnable() { // from class: V9.CPitRVD
                @Override // java.lang.Runnable
                public final void run() {
                    BcXKTU.ihueSqAL(cuakH3s9, responseEszJ2B0a);
                }
            });
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
