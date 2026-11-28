package p021ai.protectt.app.security.main;

import V9.CuakH3s9;
import Z9.Ncz6mJ;
import android.app.Activity;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.Vb95l;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Vb95l extends SuspendLambda implements Function2 {
    public final /* synthetic */ Activity ihueSqAL;
    public final /* synthetic */ N5ObrQe zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Vb95l(Activity activity, N5ObrQe n5ObrQe, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = activity;
        this.zhrt = n5ObrQe;
    }

    public static final void ihueSqAL() {
        Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
        NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
        Ncz6mJ.rxiMtKDl(nativeInteractor.str1(), nativeInteractor.str29());
    }

    public static final void zhrt() {
        CuakH3s9 cuakH3s9 = CuakH3s9.rjljd6i;
        if (cuakH3s9 != null) {
            cuakH3s9.qCP0O();
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Vb95l(this.ihueSqAL, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new Vb95l(this.ihueSqAL, this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            if (N5ObrQe.vgNhciv) {
                Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                Intrinsics.checkNotNull(currentActivity);
                currentActivity.runOnUiThread(new Runnable() { // from class: jvw9lf70.N1vNRFSd
                    @Override // java.lang.Runnable
                    public final void run() {
                        Vb95l.ihueSqAL();
                    }
                });
            }
            this.ihueSqAL.runOnUiThread(new Runnable() { // from class: jvw9lf70.XbU7b
                @Override // java.lang.Runnable
                public final void run() {
                    Vb95l.zhrt();
                }
            });
            if (Ncz6mJ.qLLw0g && N5ObrQe.tJtGp6b != null && N5ObrQe.sf5h != null) {
                Ncz6mJ.cn2fu();
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            N5ObrQe n5ObrQe = this.zhrt;
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            n5ObrQe.getClass();
            logUtil.error("AppProtecttInteractor", ">>>>>>>>>>>> onActivityCreated (async) Error: " + e10, e10);
        }
        return Unit.INSTANCE;
    }
}
