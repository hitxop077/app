package zu;

import java.util.ArrayList;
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
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class H8UuVVi extends SuspendLambda implements Function2 {
    public final /* synthetic */ List ihueSqAL;
    public final /* synthetic */ AL02fFI zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H8UuVVi(List list, Continuation continuation, AL02fFI aL02fFI) {
        super(2, continuation);
        this.ihueSqAL = list;
        this.zhrt = aL02fFI;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new H8UuVVi(this.ihueSqAL, continuation, this.zhrt);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new H8UuVVi(this.ihueSqAL, (Continuation) obj2, this.zhrt).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            for (Rule rule : this.ihueSqAL) {
                if (StringsKt.equals$default(rule.getMobileSessionID(), vu.U080F.aXYSYCVY("", "app_protectt_uniqueMobileSessionID").toString(), false, 2, null)) {
                    LogUtil logUtil = LogUtil.INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(this.zhrt.aXYSYCVY, "access$getTAG$p(...)");
                    rule.getRuleid();
                    rule.getResult();
                    logUtil.getClass();
                    NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                    int ruleid = rule.getRuleid();
                    ArrayList arrayList = N5ObrQe.rFDFpmYt;
                    if (!arrayList.contains(Integer.valueOf(ruleid))) {
                        arrayList.add(Integer.valueOf(ruleid));
                    }
                } else {
                    LogUtil logUtil2 = LogUtil.INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(this.zhrt.aXYSYCVY, "access$getTAG$p(...)");
                    rule.getRuleid();
                    rule.getResult();
                    logUtil2.getClass();
                }
            }
        } catch (Exception e10) {
            LogUtil logUtil3 = LogUtil.INSTANCE;
            String str = this.zhrt.aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            logUtil3.error(str, "Rule Result API: Error: ====::: " + e10, e10);
        }
        return Unit.INSTANCE;
    }
}
