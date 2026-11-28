package Z9;

import klo.yui.bnm.NativeInteractor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import p021ai.protectt.app.security.attestation.AttestationHelper;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.AttestationResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AX5tPR extends Lambda implements Function0 {
    public final /* synthetic */ AttestationResponse ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AX5tPR(AttestationResponse attestationResponse) {
        super(0);
        this.ihueSqAL = attestationResponse;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        PURLX purlx = PURLX.eszJ2B0a;
        AttestationResponse attestationResponse = this.ihueSqAL;
        if (Intrinsics.areEqual(attestationResponse.getAttestationResInfo(), NativeInteractor.INSTANCE.str305())) {
            return null;
        }
        if (AttestationHelper.INSTANCE.getCurrentX509CertIssuer().length() <= 0 || !Intrinsics.areEqual(attestationResponse.getAtteatationStatus(), "ATTEST_FAILED")) {
            return TtSjNo.eszJ2B0a;
        }
        return null;
    }
}
