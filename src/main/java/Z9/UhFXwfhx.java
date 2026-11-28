package Z9;

import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class UhFXwfhx extends SuspendLambda implements Function2 {
    public final /* synthetic */ Ic4QO ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UhFXwfhx(Ic4QO ic4QO, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = ic4QO;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new UhFXwfhx(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new UhFXwfhx(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            ArrayList dataHaveToSend = N5ObrQe.fih7CMk != null ? vu.MY3jR.oZ7qYn() : null;
            if (dataHaveToSend != null && !dataHaveToSend.isEmpty()) {
                zu.AL02fFI aL02fFI = N5ObrQe.hVQe;
                Intrinsics.checkNotNull(aL02fFI);
                aL02fFI.getClass();
                Intrinsics.checkNotNullParameter(dataHaveToSend, "dataHaveToSend");
                aL02fFI.ivfTYNl(dataHaveToSend, false);
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            this.ihueSqAL.getClass();
            LogUtil.error$default(logUtil, "ScanAlerts", e10.toString(), null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
