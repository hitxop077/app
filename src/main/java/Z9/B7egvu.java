package Z9;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class B7egvu extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B7egvu(Rule rule, Continuation continuation) {
        super(2, continuation);
        this.zhrt = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new B7egvu(this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new B7egvu(this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Rule rule;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                tf9n8a5.SFMiYa sFMiYa = tf9n8a5.SFMiYa.eszJ2B0a;
                Rule rule2 = this.zhrt;
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                Context contextYDLVZ = NVYHbAY.yDLVZ();
                this.ihueSqAL = 1;
                obj = sFMiYa.oZ7qYn(rule2, contextYDLVZ, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (obj == null && (rule = this.zhrt) != null) {
                V9.U080F.aXYSYCVY(rule);
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
            LogUtil.error$default(logUtil, "ScanCore", e10.toString(), null, 4, null);
            Rule rule3 = this.zhrt;
            if (rule3 != null) {
                V9.U080F.aXYSYCVY(rule3);
            }
        }
        return Unit.INSTANCE;
    }
}
