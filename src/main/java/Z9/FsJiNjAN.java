package Z9;

import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class FsJiNjAN extends SuspendLambda implements Function2 {
    public final /* synthetic */ Rule ihueSqAL;
    public final /* synthetic */ MwFCYRl zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FsJiNjAN(Rule rule, MwFCYRl mwFCYRl, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = rule;
        this.zhrt = mwFCYRl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FsJiNjAN(this.ihueSqAL, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new FsJiNjAN(this.ihueSqAL, this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            if (!N5ObrQe.rFDFpmYt.contains(Boxing.boxInt(this.ihueSqAL.getRuleid())) && N5ObrQe.fih7CMk != null) {
                MwFCYRl mwFCYRl = this.zhrt;
                Rule rule = this.ihueSqAL;
                mwFCYRl.getClass();
                Rule ruleItem = MwFCYRl.eszJ2B0a(rule);
                Intrinsics.checkNotNullParameter(ruleItem, "rule");
                HashMap map = vu.MY3jR.eszJ2B0a;
                Intrinsics.checkNotNullParameter(ruleItem, "ruleItem");
                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new vu.JQAVH(ruleItem, null), 2, null);
            }
            MwFCYRl.aXYSYCVY.put(Boxing.boxInt(this.ihueSqAL.getRuleid()), this.ihueSqAL);
            MwFCYRl mwFCYRl2 = this.zhrt;
            Rule rule2 = this.ihueSqAL;
            mwFCYRl2.getClass();
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new CzMj7lJ(rule2, mwFCYRl2, null), 2, null);
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            MwFCYRl mwFCYRl3 = this.zhrt;
            HashMap map2 = MwFCYRl.aXYSYCVY;
            mwFCYRl3.getClass();
            logUtil.error("DataHelper", ">>>>>>>>>>>> saveVulnerabilityDetectedData Error: " + e10, e10);
        }
        return Unit.INSTANCE;
    }
}
