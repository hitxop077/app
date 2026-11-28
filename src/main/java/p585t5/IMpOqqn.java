package p585t5;

import Ac.HicDZW;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class IMpOqqn extends SuspendLambda implements Function2 {
    public final /* synthetic */ Context zzzipaaa;
    public final /* synthetic */ RFQ3AA8.MY3jR zzzipaab;
    public final /* synthetic */ CJRCommonNetworkCall.VerticalId zzzipaac;
    public final /* synthetic */ Exception zzzipaad;
    public final /* synthetic */ Ref.ObjectRef zzzipaae;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMpOqqn(Context context, RFQ3AA8.MY3jR mY3jR, CJRCommonNetworkCall.VerticalId verticalId, Exception exc, Ref.ObjectRef objectRef, Continuation continuation) {
        super(2, continuation);
        this.zzzipaaa = context;
        this.zzzipaab = mY3jR;
        this.zzzipaac = verticalId;
        this.zzzipaad = exc;
        this.zzzipaae = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new IMpOqqn(this.zzzipaaa, this.zzzipaab, this.zzzipaac, this.zzzipaad, this.zzzipaae, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IMpOqqn) create((QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
        IntegrityResultPayload integrityResultPayload = (IntegrityResultPayload) pairEszJ2B0a.getFirst();
        IntegrityResultPayload integrityResultPayload2 = RFQ3AA8.dUI84;
        if (integrityResultPayload2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("responseOffline");
            integrityResultPayload2 = null;
        }
        integrityResultPayload.setIntegrityInfoOffline(integrityResultPayload2.getIntegrityInfoOffline());
        IntegrityResultPayload integrityResultPayload3 = (IntegrityResultPayload) pairEszJ2B0a.getFirst();
        IntegrityResultPayload integrityResultPayload4 = RFQ3AA8.dUI84;
        if (integrityResultPayload4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("responseOffline");
            integrityResultPayload4 = null;
        }
        integrityResultPayload3.setIntegrityPayloadOffline(integrityResultPayload4.getIntegrityPayloadOffline());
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
            integrityHawkeye.sendHawkVerdictLog("Integrity", "Verdict", strValueOf, strValueOf2, strValueOf3, strValueOf4, "CACHED_EXCEPTION", this.zzzipaac.name(), NUIvmoc.eszJ2B0a, NUIvmoc.aXYSYCVY, System.currentTimeMillis() - NUIvmoc.eLbhX59K, System.currentTimeMillis() - ((IntegrityResultPayload) pairEszJ2B0a.getFirst()).getStaleTime(), NUIvmoc.oZ7qYn, 0L);
        }
        String message = this.zzzipaad.getMessage();
        if (message != null) {
            int i10 = 0;
            if (!StringsKt.contains$default((CharSequence) message, (CharSequence) "StandaloneCoroutine", false, 2, (Object) null)) {
                IntegrityHawkeye integrityHawkeye2 = RFQ3AA8.osx7Pl0E;
                if (integrityHawkeye2 != null) {
                    integrityHawkeye2.sendHawkEyeErrorEvent("Integrity", "Exception", String.valueOf(this.zzzipaad.getMessage()), NUIvmoc.osx7Pl0E, NUIvmoc.dUI84, NUIvmoc.eszJ2B0a, NUIvmoc.aXYSYCVY, this.zzzipaac.name());
                }
                HicDZW.zDWsfFRp(this.zzzipaad);
                IntegrityPayload integrityPayloadOnline3 = ((IntegrityResultPayload) pairEszJ2B0a.getFirst()).getIntegrityPayloadOnline();
                if ((integrityPayloadOnline3 != null && (deviceRecognitionVerdict2 = integrityPayloadOnline3.getDeviceRecognitionVerdict()) != null && deviceRecognitionVerdict2.isEmpty()) || ((integrityPayloadOffline = ((IntegrityResultPayload) pairEszJ2B0a.getFirst()).getIntegrityPayloadOffline()) != null && (deviceRecognitionVerdict = integrityPayloadOffline.getDeviceRecognitionVerdict()) != null && deviceRecognitionVerdict.isEmpty())) {
                    i10 = 1;
                }
                RFQ3AA8.rjljd6i = i10;
            }
        }
        IDClkQ0 iDClkQ0 = (IDClkQ0) this.zzzipaae.element;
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
