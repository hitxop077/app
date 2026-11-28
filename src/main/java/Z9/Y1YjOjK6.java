package Z9;

import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Y1YjOjK6 extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y1YjOjK6(Rule rule, Continuation continuation) {
        super(2, continuation);
        this.zhrt = rule;
    }

    public static final void ihueSqAL(Rule rule) {
        ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new B7egvu(rule, null), 2, null);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Y1YjOjK6(this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new Y1YjOjK6(this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                LogUtil logUtil = LogUtil.INSTANCE;
                ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
                logUtil.getClass();
                final Rule rule = this.zhrt;
                Runnable runnable = new Runnable() { // from class: Z9.GOAYge
                    @Override // java.lang.Runnable
                    public final void run() {
                        Y1YjOjK6.ihueSqAL(rule);
                    }
                };
                HashMap map = MwFCYRl.aXYSYCVY;
                WK4bFH.aXYSYCVY(this.zhrt.getRuleid());
                ANa7XE aNa7XE2 = ANa7XE.eszJ2B0a;
                Rule rule2 = this.zhrt;
                this.ihueSqAL = 1;
                if (aNa7XE2.uTIfLNK0(rule2, runnable, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e10) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            ANa7XE aNa7XE3 = ANa7XE.eszJ2B0a;
            logUtil2.error("ScanCore", e10.toString(), e10);
        }
        return Unit.INSTANCE;
    }
}
