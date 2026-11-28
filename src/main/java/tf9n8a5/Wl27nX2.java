package tf9n8a5;

import Z9.L6ItbIS;
import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.RulesConfigResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Wl27nX2 extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ RulesConfigResponse zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Wl27nX2(RulesConfigResponse rulesConfigResponse, Continuation continuation) {
        super(2, continuation);
        this.zhrt = rulesConfigResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Wl27nX2(this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new Wl27nX2(this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                List<Rule> ruleList = this.zhrt.getRuleList();
                if (ruleList != null && !ruleList.isEmpty()) {
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new FtRxP0tp(ruleList, null), 2, null);
                }
                if (ruleList == null || ruleList.isEmpty()) {
                    LogUtil.INSTANCE.getClass();
                } else {
                    NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                    ArrayList rules = new ArrayList();
                    for (Object obj2 : ruleList) {
                        if (Intrinsics.areEqual(((Rule) obj2).getDefaultValue(), "Y")) {
                            rules.add(obj2);
                        }
                    }
                    Intrinsics.checkNotNullParameter(rules, "rules");
                    List listSortedWith = CollectionsKt.sortedWith(rules, ComparisonsKt.compareBy(Bu.AAnYcst.ihueSqAL, Bu.YcaGN.ihueSqAL));
                    L6ItbIS l6ItbIS = L6ItbIS.eszJ2B0a;
                    NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
                    Context context = NVYHbAY.yDLVZ();
                    Intrinsics.checkNotNullParameter(context, "context");
                    L6ItbIS.eLbhX59K = context;
                    if (L6ItbIS.eszJ2B0a == null) {
                        L6ItbIS.eszJ2B0a = new L6ItbIS();
                    }
                    L6ItbIS l6ItbIS2 = L6ItbIS.eszJ2B0a;
                    Intrinsics.checkNotNull(l6ItbIS2);
                    Iterator it2 = listSortedWith.iterator();
                    while (it2.hasNext()) {
                        l6ItbIS2.eszJ2B0a((Rule) it2.next());
                    }
                    NVYHbAY nVYHbAY3 = N5ObrQe.zhrt;
                    this.ihueSqAL = 1;
                    if (nVYHbAY3.ihueSqAL(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("JsonFileLoader", "Exception :: " + e10.getMessage(), e10);
        }
        return Unit.INSTANCE;
    }
}
