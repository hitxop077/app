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
public final class Sk4GIh extends SuspendLambda implements Function2 {
    public final /* synthetic */ Rule ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Sk4GIh(Rule rule, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Sk4GIh(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new Sk4GIh(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            int aftd = NativeInteractor.INSTANCE.getAFTD();
            LogUtil logUtil = LogUtil.INSTANCE;
            ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
            logUtil.getClass();
            if (aftd != 0) {
                Rule rule = this.ihueSqAL;
                String resultInfo = aftd + "|" + Ncz6mJ.wZvYQ();
                Intrinsics.checkNotNullParameter(rule, "rule");
                Intrinsics.checkNotNullParameter(resultInfo, "resultInfo");
                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new V9.LzHtV(rule, resultInfo, null), 2, null);
            } else {
                Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.oyaOvpOs(this.ihueSqAL.getRuleid(), this.ihueSqAL);
            }
        } catch (Exception e10) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            ANa7XE aNa7XE2 = ANa7XE.eszJ2B0a;
            LogUtil.error$default(logUtil2, "ScanCore", e10.toString(), null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
