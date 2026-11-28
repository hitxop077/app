package zu;

import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class OhhnIqrf extends SuspendLambda implements Function2 {
    public final /* synthetic */ AL02fFI ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OhhnIqrf(AL02fFI aL02fFI, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = aL02fFI;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OhhnIqrf(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new OhhnIqrf(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            ArrayList dataHaveToSend = vu.MY3jR.oZ7qYn();
            if (!dataHaveToSend.isEmpty()) {
                AL02fFI aL02fFI = this.ihueSqAL;
                Intrinsics.checkNotNullParameter(dataHaveToSend, "dataHaveToSend");
                aL02fFI.ivfTYNl(dataHaveToSend, false);
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            String str = this.ihueSqAL.aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            logUtil.error(str, ">>>>>>>>>>>> DoAffirmation-callSkipAlertApi: Error: " + e10, e10);
        }
        return Unit.INSTANCE;
    }
}
