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
public final class AliKj1I extends SuspendLambda implements Function2 {
    public final /* synthetic */ MwFCYRl ihueSqAL;
    public final /* synthetic */ Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AliKj1I(Rule rule, MwFCYRl mwFCYRl, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = mwFCYRl;
        this.zhrt = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AliKj1I(this.zhrt, this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MwFCYRl mwFCYRl = this.ihueSqAL;
        return new AliKj1I(this.zhrt, mwFCYRl, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            MwFCYRl mwFCYRl = this.ihueSqAL;
            Rule rule = this.zhrt;
            HashMap map = MwFCYRl.aXYSYCVY;
            mwFCYRl.getClass();
            kotlinx.coroutines.OhhnIqrf ohhnIqrf = kotlinx.coroutines.OhhnIqrf.njNibPNp;
            kotlinx.coroutines.Lx1jI.zDWsfFRp(ohhnIqrf, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new CzMj7lJ(rule, mwFCYRl, null), 2, null);
            MwFCYRl mwFCYRl2 = this.ihueSqAL;
            Rule rule2 = this.zhrt;
            mwFCYRl2.getClass();
            kotlinx.coroutines.Lx1jI.zDWsfFRp(ohhnIqrf, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new BlLMP4ep(rule2, mwFCYRl2, null), 2, null);
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            MwFCYRl mwFCYRl3 = this.ihueSqAL;
            HashMap map2 = MwFCYRl.aXYSYCVY;
            mwFCYRl3.getClass();
            logUtil.error("DataHelper", ">>>>>>>>>>>> saveVulnerabilityDetectedData Error: " + e10, e10);
        }
        return Unit.INSTANCE;
    }
}
