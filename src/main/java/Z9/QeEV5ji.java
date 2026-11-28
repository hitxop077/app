package Z9;

import android.app.Activity;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class QeEV5ji extends SuspendLambda implements Function2 {
    public final /* synthetic */ String ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QeEV5ji(String str, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new QeEV5ji(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new QeEV5ji(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            tf9n8a5.SFMiYa sFMiYa = tf9n8a5.SFMiYa.eszJ2B0a;
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            sFMiYa.zDWsfFRp(NVYHbAY.yDLVZ());
            NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
            String strStr42 = nativeInteractor.str42();
            AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
            Activity currentActivity = companion.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            Object[] objArr = {currentActivity, this.ihueSqAL};
            Activity currentActivity2 = companion.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity2);
            tf9n8a5.H8UuVVi.ivfTYNl(strStr42, objArr, currentActivity2);
            nativeInteractor.ndkProtect(NVYHbAY.yDLVZ(), this.ihueSqAL);
        } catch (Exception e10) {
            LogUtil.INSTANCE.error(RkpDetection.RKP_TAG, ">>>>>>>>>>>> isDebugger: Error: " + e10, e10);
        }
        return Unit.INSTANCE;
    }
}
