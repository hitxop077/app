package Bu;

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
/* JADX INFO: loaded from: classes5.dex */
public final class HicDZW extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Rule yDLVZ;
    public final /* synthetic */ Activity zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HicDZW(Activity activity, Rule rule, Continuation continuation) {
        super(2, continuation);
        this.zhrt = activity;
        this.yDLVZ = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HicDZW(this.zhrt, this.yDLVZ, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new HicDZW(this.zhrt, this.yDLVZ, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                tf9n8a5.HicDZW hicDZW = tf9n8a5.HicDZW.eszJ2B0a;
                Context applicationContext = this.zhrt.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                Activity activity = this.zhrt;
                Rule rule = this.yDLVZ;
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
            LogUtil.INSTANCE.error("SDKScan", "Error executing rule: " + this.yDLVZ.getRuleid(), e10);
        }
        return Unit.INSTANCE;
    }
}
