package tf9n8a5;

import android.app.Activity;
import android.content.Context;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class QLaNltKD extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Activity yDLVZ;
    public final /* synthetic */ Context zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QLaNltKD(Activity activity, Context context, Continuation continuation) {
        super(2, continuation);
        this.zhrt = context;
        this.yDLVZ = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new QLaNltKD(this.yDLVZ, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Context context = this.zhrt;
        return new QLaNltKD(this.yDLVZ, context, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                SFMiYa.eszJ2B0a.zDWsfFRp(this.zhrt);
                Activity activity = this.yDLVZ;
                Boolean boolBoxBoolean = Boxing.boxBoolean(true);
                String str = N5ObrQe.oj9tly;
                Intrinsics.checkNotNull(str);
                Object[] objArr = {activity, boolBoxBoolean, str + "||nonprod"};
                H8UuVVi h8UuVVi = H8UuVVi.eszJ2B0a;
                String strStr44 = NativeInteractor.INSTANCE.str44();
                this.ihueSqAL = 1;
                if (h8UuVVi.eszJ2B0a(strStr44, objArr, "SAFE", this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error(RkpDetection.RKP_TAG, ">>>>>>>>>>>> appDebugging: Error: " + e10, e10);
        }
        return Unit.INSTANCE;
    }
}
