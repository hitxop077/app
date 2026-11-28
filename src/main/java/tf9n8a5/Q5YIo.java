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
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.main.N5ObrQe;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Q5YIo extends SuspendLambda implements Function2 {
    public final /* synthetic */ Activity ihueSqAL;
    public final /* synthetic */ Context zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q5YIo(Activity activity, Context context, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = activity;
        this.zhrt = context;
    }

    public static final void ihueSqAL(Activity activity) {
        NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
        H8UuVVi.zDWsfFRp(nativeInteractor.str16(), new Object[]{activity, nativeInteractor.ps(13)});
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Q5YIo(this.ihueSqAL, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new Q5YIo(this.ihueSqAL, this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
            companion.setCurrentActivity(this.ihueSqAL);
            NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
            if (Intrinsics.areEqual(nativeInteractor.str19(this.zhrt, this.ihueSqAL), nativeInteractor.str20())) {
                Activity currentActivity = companion.getCurrentActivity();
                Intrinsics.checkNotNull(currentActivity);
                final Activity activity = this.ihueSqAL;
                currentActivity.runOnUiThread(new Runnable() { // from class: tf9n8a5.TPlO3
                    @Override // java.lang.Runnable
                    public final void run() {
                        Q5YIo.ihueSqAL(activity);
                    }
                });
            }
            String strPs = nativeInteractor.ps(9);
            String str = N5ObrQe.oj9tly;
            if (str != null && str.length() != 0 && StringsKt.equals$default(N5ObrQe.oj9tly, strPs, false, 2, null)) {
                LogUtil logUtil = LogUtil.INSTANCE;
                logUtil.isDebugger(this.ihueSqAL, this.zhrt);
                LogUtil.access$appDebugging(logUtil, this.zhrt, this.ihueSqAL);
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("LogUtil", e10.toString(), e10);
        }
        return Unit.INSTANCE;
    }
}
