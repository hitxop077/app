package Bu;

import android.app.Activity;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class W7Cnq5 extends SuspendLambda implements Function2 {
    public final /* synthetic */ N5ObrQe ihueSqAL;
    public final /* synthetic */ boolean yDLVZ;
    public final /* synthetic */ Activity zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W7Cnq5(N5ObrQe n5ObrQe, Activity activity, Continuation continuation, boolean z10) {
        super(2, continuation);
        this.ihueSqAL = n5ObrQe;
        this.zhrt = activity;
        this.yDLVZ = z10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new W7Cnq5(this.ihueSqAL, this.zhrt, continuation, this.yDLVZ);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((W7Cnq5) create((kotlinx.coroutines.QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            if (!N5ObrQe.o5piwL4) {
                N5ObrQe n5ObrQe = this.ihueSqAL;
                Activity activity = this.zhrt;
                n5ObrQe.getClass();
                Intrinsics.checkNotNullParameter(activity, "activity");
                kotlinx.coroutines.Lx1jI.zDWsfFRp(tf9n8a5.QChIE25g.njNibPNp, null, null, new LNd998w(n5ObrQe, activity, null, true), 3, null);
                if (this.yDLVZ) {
                    this.ihueSqAL.qrcgs(this.zhrt);
                }
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            N5ObrQe n5ObrQe2 = this.ihueSqAL;
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            n5ObrQe2.getClass();
            logUtil.error("AppProtecttInteractor", ">>>>>>>>>>>> onActivityResumed onResumeExecution Error: " + e10, e10);
        }
        return Unit.INSTANCE;
    }
}
