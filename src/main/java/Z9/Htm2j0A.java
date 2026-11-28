package Z9;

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

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Htm2j0A extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Activity jy5Wq;
    public final /* synthetic */ L6ItbIS xqdx76rP;
    public final /* synthetic */ Context yDLVZ;
    public final /* synthetic */ Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Htm2j0A(Rule rule, Context context, Activity activity, L6ItbIS l6ItbIS, Continuation continuation) {
        super(2, continuation);
        this.zhrt = rule;
        this.yDLVZ = context;
        this.jy5Wq = activity;
        this.xqdx76rP = l6ItbIS;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Htm2j0A(this.zhrt, this.yDLVZ, this.jy5Wq, this.xqdx76rP, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Htm2j0A) create((kotlinx.coroutines.QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                L6ItbIS.aXYSYCVY.add(this.zhrt);
                tf9n8a5.HicDZW hicDZW = tf9n8a5.HicDZW.eszJ2B0a;
                Context applicationContext = this.yDLVZ.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                Activity activity = this.jy5Wq;
                Rule rule = this.zhrt;
                this.ihueSqAL = 1;
                if (hicDZW.eszJ2B0a(applicationContext, activity, rule, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            L6ItbIS l6ItbIS = this.xqdx76rP;
            L6ItbIS l6ItbIS2 = L6ItbIS.eszJ2B0a;
            l6ItbIS.getClass();
            logUtil.error("PreScanUtils", "Exception during pre-scan: " + e10.getMessage(), e10);
        }
        return Unit.INSTANCE;
    }
}
