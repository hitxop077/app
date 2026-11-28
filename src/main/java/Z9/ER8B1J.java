package Z9;

import java.util.HashMap;
import klo.yui.bnm.NativeInteractor;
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
public final class ER8B1J extends SuspendLambda implements Function2 {
    public p349lb.MY3jR ihueSqAL;
    public int jy5Wq;
    public final /* synthetic */ MwFCYRl qrcgs;
    public final /* synthetic */ Rule xqdx76rP;
    public MwFCYRl yDLVZ;
    public Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ER8B1J(Rule rule, MwFCYRl mwFCYRl, Continuation continuation) {
        super(2, continuation);
        this.xqdx76rP = rule;
        this.qrcgs = mwFCYRl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ER8B1J(this.xqdx76rP, this.qrcgs, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new ER8B1J(this.xqdx76rP, this.qrcgs, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Rule rule;
        p349lb.MY3jR mY3jR;
        MwFCYRl mwFCYRl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.jy5Wq;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            p349lb.MY3jR mY3jR2 = MwFCYRl.ivfTYNl;
            rule = this.xqdx76rP;
            MwFCYRl mwFCYRl2 = this.qrcgs;
            this.ihueSqAL = mY3jR2;
            this.zhrt = rule;
            this.yDLVZ = mwFCYRl2;
            this.jy5Wq = 1;
            if (mY3jR2.osx7Pl0E(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mY3jR = mY3jR2;
            mwFCYRl = mwFCYRl2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mwFCYRl = this.yDLVZ;
            rule = this.zhrt;
            mY3jR = this.ihueSqAL;
            ResultKt.throwOnFailure(obj);
        }
        try {
            try {
                NativeInteractor.INSTANCE.mx83rb(rule.getRuleid());
            } catch (Exception e10) {
                LogUtil logUtil = LogUtil.INSTANCE;
                HashMap map = MwFCYRl.aXYSYCVY;
                mwFCYRl.getClass();
                e10.getMessage();
                logUtil.getClass();
            }
            return Unit.INSTANCE;
        } finally {
            mY3jR.dUI84(null);
        }
    }
}
