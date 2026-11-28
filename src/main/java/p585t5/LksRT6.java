package p585t5;

import C5.Gyx10a;
import C5.NUIvmoc;
import android.content.Context;
import com.paytm.integrity.IntegrityHawkeye;
import com.paytm.integrity.model.IntegrityPayload;
import com.paytm.integrity.model.IntegrityResultPayload;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.List;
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
public final class LksRT6 extends SuspendLambda implements Function2 {
    public int zzzipaaa;
    public final /* synthetic */ Ref.ObjectRef zzzipaab;
    public final /* synthetic */ RFQ3AA8.MY3jR zzzipaac;
    public final /* synthetic */ Context zzzipaad;
    public final /* synthetic */ CJRCommonNetworkCall.VerticalId zzzipaae;
    public final /* synthetic */ Ref.ObjectRef zzzipaaf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LksRT6(Ref.ObjectRef objectRef, RFQ3AA8.MY3jR mY3jR, Context context, CJRCommonNetworkCall.VerticalId verticalId, Ref.ObjectRef objectRef2, Continuation continuation) {
        super(2, continuation);
        this.zzzipaab = objectRef;
        this.zzzipaac = mY3jR;
        this.zzzipaad = context;
        this.zzzipaae = verticalId;
        this.zzzipaaf = objectRef2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LksRT6(this.zzzipaab, this.zzzipaac, this.zzzipaad, this.zzzipaae, this.zzzipaaf, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LksRT6) create((QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntegrityPayload integrityPayloadOffline;
        List<String> deviceRecognitionVerdict;
        List<String> deviceRecognitionVerdict2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.zzzipaaa;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            IDClkQ0 iDClkQ0 = RFQ3AA8.oZ7qYn;
            if (iDClkQ0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("jobOffline");
                iDClkQ0 = null;
            }
            if (iDClkQ0.isActive()) {
                IDClkQ0 iDClkQ1 = RFQ3AA8.oZ7qYn;
                if (iDClkQ1 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("jobOffline");
                    iDClkQ1 = null;
                }
                this.zzzipaaa = 1;
                if (iDClkQ1.rrOpSI(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ((IntegrityResultPayload) this.zzzipaab.element).setStaleTime(System.currentTimeMillis());
        int i11 = 0;
        ((IntegrityResultPayload) this.zzzipaab.element).setStaleResponse(false);
        this.zzzipaac.eszJ2B0a((IntegrityResultPayload) this.zzzipaab.element);
        JQAVH.eszJ2B0a.oyaOvpOs(this.zzzipaad, ((IntegrityResultPayload) this.zzzipaab.element).getIntegrityPayloadOnline(), ((IntegrityResultPayload) this.zzzipaab.element).getIntegrityPayloadOffline());
        IntegrityHawkeye integrityHawkeye = RFQ3AA8.osx7Pl0E;
        if (integrityHawkeye != null) {
            IntegrityPayload integrityPayloadOnline = ((IntegrityResultPayload) this.zzzipaab.element).getIntegrityPayloadOnline();
            String strValueOf = String.valueOf(integrityPayloadOnline != null ? integrityPayloadOnline.getDeviceRecognitionVerdict() : null);
            IntegrityPayload integrityPayloadOffline2 = ((IntegrityResultPayload) this.zzzipaab.element).getIntegrityPayloadOffline();
            String strValueOf2 = String.valueOf(integrityPayloadOffline2 != null ? integrityPayloadOffline2.getDeviceRecognitionVerdict() : null);
            IntegrityPayload integrityPayloadOnline2 = ((IntegrityResultPayload) this.zzzipaab.element).getIntegrityPayloadOnline();
            String strValueOf3 = String.valueOf(integrityPayloadOnline2 != null ? integrityPayloadOnline2.getAppRecognitionVerdict() : null);
            IntegrityPayload integrityPayloadOffline3 = ((IntegrityResultPayload) this.zzzipaab.element).getIntegrityPayloadOffline();
            String strValueOf4 = String.valueOf(integrityPayloadOffline3 != null ? integrityPayloadOffline3.getAppRecognitionVerdict() : null);
            Gyx10a[] gyx10aArr = Gyx10a.zzzipaaa;
            integrityHawkeye.sendHawkVerdictLog("Integrity", "Verdict", strValueOf, strValueOf2, strValueOf3, strValueOf4, "FRESH", this.zzzipaae.name(), NUIvmoc.eszJ2B0a, NUIvmoc.aXYSYCVY, System.currentTimeMillis() - NUIvmoc.eLbhX59K, 0L, NUIvmoc.oZ7qYn, NUIvmoc.ivfTYNl);
        }
        IntegrityPayload integrityPayloadOnline3 = ((IntegrityResultPayload) this.zzzipaab.element).getIntegrityPayloadOnline();
        if ((integrityPayloadOnline3 != null && (deviceRecognitionVerdict2 = integrityPayloadOnline3.getDeviceRecognitionVerdict()) != null && deviceRecognitionVerdict2.isEmpty()) || ((integrityPayloadOffline = ((IntegrityResultPayload) this.zzzipaab.element).getIntegrityPayloadOffline()) != null && (deviceRecognitionVerdict = integrityPayloadOffline.getDeviceRecognitionVerdict()) != null && deviceRecognitionVerdict.isEmpty())) {
            i11 = 1;
        }
        RFQ3AA8.rjljd6i = i11;
        IDClkQ0 iDClkQ2 = (IDClkQ0) this.zzzipaaf.element;
        if (iDClkQ2 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ2, null, 1, null);
        }
        IDClkQ0 iDClkQ3 = RFQ3AA8.oZ7qYn;
        if (iDClkQ3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jobOffline");
            iDClkQ3 = null;
        }
        IDClkQ0.MY3jR.eszJ2B0a(iDClkQ3, null, 1, null);
        return Unit.INSTANCE;
    }
}
