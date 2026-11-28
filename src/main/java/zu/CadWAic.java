package zu;

import java.security.cert.X509Certificate;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class CadWAic extends SuspendLambda implements Function2 {
    public final /* synthetic */ X509Certificate[] ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CadWAic(X509Certificate[] x509CertificateArr, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = x509CertificateArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CadWAic(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new CadWAic(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            AL02fFI aL02fFI = N5ObrQe.hVQe;
            if (aL02fFI != null) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new Bv3FS(aL02fFI, null, this.ihueSqAL, null), 2, null);
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "NetworkCallSingleton", e10.toString(), null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
