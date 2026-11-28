package Bu;

import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ClientInfo;
import zu.AL02fFI;
import zu.GJpNs6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class I1KGSb0S extends SuspendLambda implements Function2 {
    public final /* synthetic */ String ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I1KGSb0S(String str, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new I1KGSb0S(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new I1KGSb0S(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strZPJpxWz;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            String str = this.ihueSqAL;
            Intrinsics.checkNotNull(str);
            vu.U080F.uTIfLNK0(str, "app_protectt_custRefIdAPI");
            ClientInfo clientInfo = N5ObrQe.tJtGp6b;
            Intrinsics.checkNotNull(clientInfo);
            clientInfo.setCustRefId(this.ihueSqAL);
            if (NativeInteractor.INSTANCE.getSessionToken().length() <= 0 || (strZPJpxWz = vu.U080F.zPJpxWz()) == null || strZPJpxWz.length() == 0 || !tf9n8a5.O5Z56VT6.zPJpxWz().zhrt) {
                N5ObrQe.pCIH4 = false;
            } else {
                AL02fFI aL02fFI = N5ObrQe.hVQe;
                Intrinsics.checkNotNull(aL02fFI);
                aL02fFI.getClass();
                kotlinx.coroutines.Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new GJpNs6(aL02fFI, null), 2, null);
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error(RkpDetection.RKP_TAG, ">>>>>>>>>>>> updateCustRefIdAPI Error: " + e10, e10);
        }
        return Unit.INSTANCE;
    }
}
