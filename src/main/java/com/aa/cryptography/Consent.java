package com.aa.cryptography;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/aa/cryptography/Consent;", "", "digitalSignature", "", "id", "(Ljava/lang/String;Ljava/lang/String;)V", "getDigitalSignature", "()Ljava/lang/String;", "getId", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "AAClients_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class Consent {
    private final String digitalSignature;
    private final String id;

    public Consent(String digitalSignature, String id2) {
        Intrinsics.checkNotNullParameter(digitalSignature, "digitalSignature");
        Intrinsics.checkNotNullParameter(id2, "id");
        this.digitalSignature = digitalSignature;
        this.id = id2;
    }

    public static /* synthetic */ Consent copy$default(Consent consent, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = consent.digitalSignature;
        }
        if ((i10 & 2) != 0) {
            str2 = consent.id;
        }
        return consent.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDigitalSignature() {
        return this.digitalSignature;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final Consent copy(String digitalSignature, String id2) {
        Intrinsics.checkNotNullParameter(digitalSignature, "digitalSignature");
        Intrinsics.checkNotNullParameter(id2, "id");
        return new Consent(digitalSignature, id2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Consent)) {
            return false;
        }
        Consent consent = (Consent) other;
        return Intrinsics.areEqual(this.digitalSignature, consent.digitalSignature) && Intrinsics.areEqual(this.id, consent.id);
    }

    public final String getDigitalSignature() {
        return this.digitalSignature;
    }

    public final String getId() {
        return this.id;
    }

    public int hashCode() {
        return (this.digitalSignature.hashCode() * 31) + this.id.hashCode();
    }

    public String toString() {
        return "Consent(digitalSignature=" + this.digitalSignature + ", id=" + this.id + ')';
    }
}
