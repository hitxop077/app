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
import p021ai.protectt.app.security.common.helper.Logger;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class B7jyquGm extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Rule yDLVZ;
    public final /* synthetic */ Context zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B7jyquGm(Rule rule, Context context, Continuation continuation) {
        super(2, continuation);
        this.zhrt = context;
        this.yDLVZ = rule;
    }

    public static final void ihueSqAL(Rule rule) {
        Logger.INSTANCE.errorAlert(String.valueOf(rule.getTitle()), String.valueOf(rule.getMsg()));
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new B7jyquGm(this.yDLVZ, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Context context = this.zhrt;
        return new B7jyquGm(this.yDLVZ, context, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            if (Intrinsics.areEqual(obj, Boxing.boxBoolean(false))) {
                Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                Intrinsics.checkNotNull(currentActivity);
                final Rule rule2 = this.yDLVZ;
                currentActivity.runOnUiThread(new Runnable() { // from class: tf9n8a5.MkXy0K3
                    @Override // java.lang.Runnable
                    public final void run() {
                        B7jyquGm.ihueSqAL(rule2);
                    }
                });
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, Logger.ihueSqAL, e10.toString(), null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
