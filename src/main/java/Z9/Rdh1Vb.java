package Z9;

import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Rdh1Vb extends SuspendLambda implements Function2 {
    public final /* synthetic */ String ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Rdh1Vb(String str, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Rdh1Vb(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new Rdh1Vb(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Rule rule;
        Object next;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            LogUtil logUtil = LogUtil.INSTANCE;
            ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
            logUtil.getClass();
            Ic4QO ic4QO = N5ObrQe.b21f;
            Intrinsics.checkNotNull(ic4QO);
            ic4QO.getClass();
            Rule rule2 = Ic4QO.gA0EO(232);
            if (rule2 != null) {
                String resultInfo = this.ihueSqAL + " " + Ncz6mJ.wZvYQ();
                Intrinsics.checkNotNullParameter(rule2, "rule");
                Intrinsics.checkNotNullParameter(resultInfo, "resultInfo");
                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new V9.LzHtV(rule2, resultInfo, null), 2, null);
            } else {
                List list = N5ObrQe.jSq7;
                if (list != null) {
                    Iterator it2 = list.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (((Rule) next).getRuleid() != 232);
                    rule = (Rule) next;
                } else {
                    rule = null;
                }
                if (rule != null) {
                    String resultInfo2 = this.ihueSqAL + " " + Ncz6mJ.wZvYQ();
                    Intrinsics.checkNotNullParameter(rule, "rule");
                    Intrinsics.checkNotNullParameter(resultInfo2, "resultInfo");
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new V9.LzHtV(rule, resultInfo2, null), 2, null);
                } else {
                    LogUtil logUtil2 = LogUtil.INSTANCE;
                    ANa7XE aNa7XE2 = ANa7XE.eszJ2B0a;
                    logUtil2.getClass();
                }
            }
        } catch (Exception e10) {
            LogUtil logUtil3 = LogUtil.INSTANCE;
            ANa7XE aNa7XE3 = ANa7XE.eszJ2B0a;
            logUtil3.error("ScanCore", e10.toString(), e10);
        }
        return Unit.INSTANCE;
    }
}
