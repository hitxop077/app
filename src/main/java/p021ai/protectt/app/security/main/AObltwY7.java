package p021ai.protectt.app.security.main;

import android.app.Activity;
import android.content.Context;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import tf9n8a5.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AObltwY7 extends SuspendLambda implements Function2 {
    public long ihueSqAL;
    public final /* synthetic */ Rule jy5Wq;
    public final /* synthetic */ N5ObrQe yDLVZ;
    public int zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AObltwY7(N5ObrQe n5ObrQe, Rule rule, Continuation continuation) {
        super(2, continuation);
        this.yDLVZ = n5ObrQe;
        this.jy5Wq = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AObltwY7(this.yDLVZ, this.jy5Wq, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new AObltwY7(this.yDLVZ, this.jy5Wq, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.zhrt;
        try {
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    HicDZW hicDZW = HicDZW.eszJ2B0a;
                    Context applicationContext = this.yDLVZ.ihueSqAL.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                    Intrinsics.checkNotNull(currentActivity);
                    Rule rule = this.jy5Wq;
                    this.ihueSqAL = jCurrentTimeMillis;
                    this.zhrt = 1;
                    if (hicDZW.eszJ2B0a(applicationContext, currentActivity, rule, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                System.currentTimeMillis();
                LogUtil logUtil = LogUtil.INSTANCE;
                this.jy5Wq.getRuleid();
                logUtil.getClass();
            } catch (Exception e10) {
                LogUtil logUtil2 = LogUtil.INSTANCE;
                N5ObrQe n5ObrQe = this.yDLVZ;
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                n5ObrQe.getClass();
                logUtil2.error("AppProtecttInteractor", "Error for rule: " + this.jy5Wq.getRuleid(), e10);
                System.currentTimeMillis();
                this.jy5Wq.getRuleid();
            }
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            System.currentTimeMillis();
            LogUtil logUtil3 = LogUtil.INSTANCE;
            this.jy5Wq.getRuleid();
            logUtil3.getClass();
            throw th2;
        }
    }
}
