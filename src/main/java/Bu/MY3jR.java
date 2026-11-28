package Bu;

import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import zu.AL02fFI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class MY3jR extends SuspendLambda implements Function2 {
    public final /* synthetic */ N5ObrQe ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MY3jR(N5ObrQe n5ObrQe, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = n5ObrQe;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MY3jR(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new MY3jR(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            if (Boolean.parseBoolean(vu.U080F.aXYSYCVY(Boolean.FALSE, "app_protectt_handshake").toString())) {
                AL02fFI aL02fFI = N5ObrQe.hVQe;
                Intrinsics.checkNotNull(aL02fFI);
                aL02fFI.zDWsfFRp(NativeInteractor.INSTANCE.getGetpublickey(), "networkConnected");
            } else {
                AL02fFI aL02fFI2 = N5ObrQe.hVQe;
                Intrinsics.checkNotNull(aL02fFI2);
                aL02fFI2.eszJ2B0a();
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            N5ObrQe n5ObrQe = this.ihueSqAL;
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            n5ObrQe.getClass();
            logUtil.error("AppProtecttInteractor", e10.toString(), e10);
        }
        return Unit.INSTANCE;
    }
}
