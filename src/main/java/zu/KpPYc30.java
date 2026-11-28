package zu;

import Z9.MwFCYRl;
import Z9.WK4bFH;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class KpPYc30 extends SuspendLambda implements Function2 {
    public final /* synthetic */ AL02fFI ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KpPYc30(AL02fFI aL02fFI, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = aL02fFI;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new KpPYc30(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new KpPYc30(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            LogUtil logUtil = LogUtil.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(this.ihueSqAL.aXYSYCVY, "access$getTAG$p(...)");
            logUtil.getClass();
            ArrayList arrayList = new ArrayList();
            List<Rule> listRjljd6i = vu.MY3jR.rjljd6i();
            int i10 = 0;
            if (!listRjljd6i.isEmpty()) {
                String string = vu.U080F.aXYSYCVY("", "app_protectt_uniqueMobileSessionID").toString();
                for (Rule rule : listRjljd6i) {
                    if (Intrinsics.areEqual(rule.getPostStatus(), "N") || (Intrinsics.areEqual(rule.getPostStatus(), "Y") && !StringsKt.equals$default(rule.getMobileSessionID(), string, false, 2, null))) {
                        arrayList.add(rule);
                    }
                }
            }
            this.ihueSqAL.getClass();
            int size = arrayList.size();
            while (i10 < size) {
                Object obj2 = arrayList.get(i10);
                i10++;
                HashMap map = MwFCYRl.aXYSYCVY;
                WK4bFH.eszJ2B0a().getClass();
                Rule ruleItem = MwFCYRl.eszJ2B0a((Rule) obj2);
                ruleItem.setPostStatus("Y");
                HashMap map2 = vu.MY3jR.eszJ2B0a;
                Intrinsics.checkNotNullParameter(ruleItem, "ruleItem");
                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new vu.JQAVH(ruleItem, null), 2, null);
            }
            AL02fFI aL02fFI = this.ihueSqAL;
            aL02fFI.getClass();
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new AfGFIA(arrayList, null, aL02fFI), 2, null);
            LogUtil logUtil2 = LogUtil.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(this.ihueSqAL.aXYSYCVY, "access$getTAG$p(...)");
            logUtil2.getClass();
        } catch (Exception e10) {
            LogUtil logUtil3 = LogUtil.INSTANCE;
            String str = this.ihueSqAL.aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            logUtil3.error(str, "Rule Result API: Error: ====::: " + e10, e10);
        }
        return Unit.INSTANCE;
    }
}
