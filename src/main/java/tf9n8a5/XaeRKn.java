package tf9n8a5;

import android.app.Activity;
import android.content.Context;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.common.helper.LoggingServiceUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XaeRKn extends SuspendLambda implements Function2 {
    public final /* synthetic */ Activity ihueSqAL;
    public final /* synthetic */ Context zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XaeRKn(Activity activity, Context context, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = activity;
        this.zhrt = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new XaeRKn(this.ihueSqAL, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new XaeRKn(this.ihueSqAL, this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            AppProtecttInteractor.INSTANCE.setCurrentActivity(this.ihueSqAL);
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Context context = this.zhrt;
            Intrinsics.checkNotNullParameter(context, "<set-?>");
            N5ObrQe.lDX89 = context;
            String strPs = NativeInteractor.INSTANCE.ps(9);
            String str = N5ObrQe.oj9tly;
            if (str != null && str.length() != 0 && StringsKt.equals$default(N5ObrQe.oj9tly, strPs, false, 2, null)) {
                LoggingServiceUtil loggingServiceUtil = LoggingServiceUtil.INSTANCE;
                LoggingServiceUtil.access$isDebugger(loggingServiceUtil, this.ihueSqAL, this.zhrt);
                LoggingServiceUtil.access$appDebugging(loggingServiceUtil, this.zhrt, this.ihueSqAL);
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("LoggingService", e10.toString(), e10);
        }
        return Unit.INSTANCE;
    }
}
