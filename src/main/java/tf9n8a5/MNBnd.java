package tf9n8a5;

import android.app.Activity;
import android.content.Context;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.common.helper.LoggingServiceUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MNBnd extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Rule yDLVZ;
    public final /* synthetic */ Context zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MNBnd(Rule rule, Context context, Continuation continuation) {
        super(2, continuation);
        this.zhrt = context;
        this.yDLVZ = rule;
    }

    public static final void ihueSqAL(Rule rule) {
        LoggingServiceUtil.access$errorAlert(LoggingServiceUtil.INSTANCE, String.valueOf(rule.getTitle()), String.valueOf(rule.getMsg()));
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MNBnd(this.yDLVZ, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Context context = this.zhrt;
        return new MNBnd(this.yDLVZ, context, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Activity currentActivity;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                SFMiYa sFMiYa = SFMiYa.eszJ2B0a;
                sFMiYa.zDWsfFRp(this.zhrt);
                Rule rule = this.yDLVZ;
                Context context = this.zhrt;
                this.ihueSqAL = 1;
                obj = sFMiYa.oZ7qYn(rule, context, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (Intrinsics.areEqual(obj, Boxing.boxBoolean(false)) && (currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity()) != null) {
                final Rule rule2 = this.yDLVZ;
                currentActivity.runOnUiThread(new Runnable() { // from class: tf9n8a5.C7hy1o
                    @Override // java.lang.Runnable
                    public final void run() {
                        MNBnd.ihueSqAL(rule2);
                    }
                });
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, LoggingServiceUtil.INSTANCE.getTAG(), e10.toString(), null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
