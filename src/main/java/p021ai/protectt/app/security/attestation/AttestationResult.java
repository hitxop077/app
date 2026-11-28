package p021ai.protectt.app.security.attestation;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\t¨\u0006\u0013"}, d2 = {"Lai/protectt/app/security/attestation/AttestationResult;", "", "isStrongBox", "", "attestation", "Lai/protectt/app/security/attestation/Attestation;", "(ZLai/protectt/app/security/attestation/Attestation;)V", "getAttestation", "()Lai/protectt/app/security/attestation/Attestation;", "()Z", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class AttestationResult {
    private final Attestation attestation;
    private final boolean isStrongBox;

    public AttestationResult(boolean z10, Attestation attestation) {
        Intrinsics.checkNotNullParameter(attestation, "attestation");
        this.isStrongBox = z10;
        this.attestation = attestation;
    }

    public static /* synthetic */ AttestationResult copy$default(AttestationResult attestationResult, boolean z10, Attestation attestation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = attestationResult.isStrongBox;
        }
        if ((i10 & 2) != 0) {
            attestation = attestationResult.attestation;
        }
        return attestationResult.copy(z10, attestation);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsStrongBox() {
        return this.isStrongBox;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Attestation getAttestation() {
        return this.attestation;
    }

    public final AttestationResult copy(boolean isStrongBox, Attestation attestation) {
        Intrinsics.checkNotNullParameter(attestation, "attestation");
        return new AttestationResult(isStrongBox, attestation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AttestationResult)) {
            return false;
        }
        AttestationResult attestationResult = (AttestationResult) other;
        return this.isStrongBox == attestationResult.isStrongBox && Intrinsics.areEqual(this.attestation, attestationResult.attestation);
    }

    public final Attestation getAttestation() {
        return this.attestation;
    }

    public int hashCode() {
        return this.attestation.hashCode() + (Boolean.hashCode(this.isStrongBox) * 31);
    }

    public final boolean isStrongBox() {
        return this.isStrongBox;
    }

    public String toString() {
        return "AttestationResult(isStrongBox=" + this.isStrongBox + ", attestation=" + this.attestation + ")";
    }
}
