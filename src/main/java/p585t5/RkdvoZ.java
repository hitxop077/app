package p585t5;

import C5.GMtmhHQ;
import C5.Gyx10a;
import C5.NUIvmoc;
import android.content.Context;
import com.paytm.integrity.IntegrityHawkeye;
import com.paytm.integrity.model.IntegrityPayload;
import com.paytm.integrity.model.IntegrityResultPayload;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RkdvoZ extends SuspendLambda implements Function2 {
    public final /* synthetic */ Context zzzipaaa;
    public final /* synthetic */ RFQ3AA8.MY3jR zzzipaab;
    public final /* synthetic */ CJRCommonNetworkCall.VerticalId zzzipaac;
    public final /* synthetic */ Ref.ObjectRef zzzipaad;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RkdvoZ(Context context, RFQ3AA8.MY3jR mY3jR, CJRCommonNetworkCall.VerticalId verticalId, Ref.ObjectRef objectRef, Continuation continuation) {
        super(2, continuation);
        this.zzzipaaa = context;
        this.zzzipaab = mY3jR;
        this.zzzipaac = verticalId;
        this.zzzipaad = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new RkdvoZ(this.zzzipaaa, this.zzzipaab, this.zzzipaac, this.zzzipaad, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RkdvoZ) create((QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntegrityPayload integrityPayloadOffline;
        List<String> deviceRecognitionVerdict;
        List<String> deviceRecognitionVerdict2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        Pair pairEszJ2B0a = GMtmhHQ.eszJ2B0a(this.zzzipaaa);
        ((IntegrityResultPayload) pairEszJ2B0a.getFirst()).setStaleTime(((Number) pairEszJ2B0a.getSecond()).longValue());
        this.zzzipaab.eszJ2B0a((IntegrityResultPayload) pairEszJ2B0a.getFirst());
        IntegrityHawkeye integrityHawkeye = RFQ3AA8.osx7Pl0E;
        if (integrityHawkeye != null) {
            IntegrityPayload integrityPayloadOnline = ((IntegrityResultPayload) pairEszJ2B0a.getFirst()).getIntegrityPayloadOnline();
            String strValueOf = String.valueOf(integrityPayloadOnline != null ? integrityPayloadOnline.getDeviceRecognitionVerdict() : null);
            IntegrityPayload integrityPayloadOffline2 = ((IntegrityResultPayload) pairEszJ2B0a.getFirst()).getIntegrityPayloadOffline();
            String strValueOf2 = String.valueOf(integrityPayloadOffline2 != null ? integrityPayloadOffline2.getDeviceRecognitionVerdict() : null);
            IntegrityPayload integrityPayloadOnline2 = ((IntegrityResultPayload) pairEszJ2B0a.getFirst()).getIntegrityPayloadOnline();
            String strValueOf3 = String.valueOf(integrityPayloadOnline2 != null ? integrityPayloadOnline2.getAppRecognitionVerdict() : null);
            IntegrityPayload integrityPayloadOffline3 = ((IntegrityResultPayload) pairEszJ2B0a.getFirst()).getIntegrityPayloadOffline();
            String strValueOf4 = String.valueOf(integrityPayloadOffline3 != null ? integrityPayloadOffline3.getAppRecognitionVerdict() : null);
            Gyx10a[] gyx10aArr = Gyx10a.zzzipaaa;
            integrityHawkeye.sendHawkVerdictLog("Integrity", "Verdict", strValueOf, strValueOf2, strValueOf3, strValueOf4, "CACHED_TTL", this.zzzipaac.name(), NUIvmoc.eszJ2B0a, NUIvmoc.aXYSYCVY, System.currentTimeMillis() - NUIvmoc.eLbhX59K, System.currentTimeMillis() - ((IntegrityResultPayload) pairEszJ2B0a.getFirst()).getStaleTime(), NUIvmoc.oZ7qYn, 0L);
        }
        IntegrityPayload integrityPayloadOnline3 = ((IntegrityResultPayload) pairEszJ2B0a.getFirst()).getIntegrityPayloadOnline();
        RFQ3AA8.rjljd6i = ((integrityPayloadOnline3 == null || (deviceRecognitionVerdict2 = integrityPayloadOnline3.getDeviceRecognitionVerdict()) == null || !deviceRecognitionVerdict2.isEmpty()) && ((integrityPayloadOffline = ((IntegrityResultPayload) pairEszJ2B0a.getFirst()).getIntegrityPayloadOffline()) == null || (deviceRecognitionVerdict = integrityPayloadOffline.getDeviceRecognitionVerdict()) == null || !deviceRecognitionVerdict.isEmpty())) ? 0 : 1;
        IDClkQ0 iDClkQ0 = (IDClkQ0) this.zzzipaad.element;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        IDClkQ0 iDClkQ1 = RFQ3AA8.oZ7qYn;
        if (iDClkQ1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jobOffline");
            iDClkQ1 = null;
        }
        IDClkQ0.MY3jR.eszJ2B0a(iDClkQ1, null, 1, null);
        return Unit.INSTANCE;
    }
}
