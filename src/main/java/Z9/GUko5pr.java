package Z9;

import klo.yui.bnm.NativeInteractor;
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
public final class GUko5pr extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GUko5pr(Rule rule, Continuation continuation) {
        super(2, continuation);
        this.zhrt = rule;
    }

    public static final void ihueSqAL(Rule rule) {
        String str = NativeInteractor.INSTANCE.getcheckFopenFlag();
        LogUtil logUtil = LogUtil.INSTANCE;
        ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
        logUtil.getClass();
        if (Intrinsics.areEqual(str, "G")) {
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
            return;
        }
        Ncz6mJ.xAepMXB(rule, str + "|" + Ncz6mJ.wZvYQ());
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GUko5pr(this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new GUko5pr(this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                final Rule rule = this.zhrt;
                Runnable runnable = new Runnable() { // from class: Z9.UqxrpY
                    @Override // java.lang.Runnable
                    public final void run() {
                        GUko5pr.ihueSqAL(rule);
                    }
                };
                ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
                Rule rule2 = this.zhrt;
                this.ihueSqAL = 1;
                if (aNa7XE.uTIfLNK0(rule2, runnable, this) == coroutine_suspended) {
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
            ANa7XE aNa7XE2 = ANa7XE.eszJ2B0a;
            logUtil.error("ScanCore", e10.toString(), e10);
        }
        return Unit.INSTANCE;
    }
}
