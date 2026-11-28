package com.aa.cryptography;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003JE\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014¨\u0006$"}, d2 = {"Lcom/aa/cryptography/FiRequestIP;", "", "Consent", "Lcom/aa/cryptography/Consent;", "FIDataRange", "Lcom/aa/cryptography/FIDataRange;", "KeyMaterial", "Lcom/aa/cryptography/KeyMaterial;", "timestamp", "", "txnid", "ver", "(Lcom/aa/cryptography/Consent;Lcom/aa/cryptography/FIDataRange;Lcom/aa/cryptography/KeyMaterial;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getConsent", "()Lcom/aa/cryptography/Consent;", "getFIDataRange", "()Lcom/aa/cryptography/FIDataRange;", "getKeyMaterial", "()Lcom/aa/cryptography/KeyMaterial;", "getTimestamp", "()Ljava/lang/String;", "getTxnid", "getVer", "component1", "component2", "component3", "component4", "component5", "component6", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "AAClients_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class FiRequestIP {
    private final Consent Consent;
    private final FIDataRange FIDataRange;
    private final KeyMaterial KeyMaterial;
    private final String timestamp;
    private final String txnid;
    private final String ver;

    public FiRequestIP(Consent Consent, FIDataRange FIDataRange, KeyMaterial KeyMaterial, String timestamp, String txnid, String ver) {
        Intrinsics.checkNotNullParameter(Consent, "Consent");
        Intrinsics.checkNotNullParameter(FIDataRange, "FIDataRange");
        Intrinsics.checkNotNullParameter(KeyMaterial, "KeyMaterial");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(txnid, "txnid");
        Intrinsics.checkNotNullParameter(ver, "ver");
        this.Consent = Consent;
        this.FIDataRange = FIDataRange;
        this.KeyMaterial = KeyMaterial;
        this.timestamp = timestamp;
        this.txnid = txnid;
        this.ver = ver;
    }

    public static /* synthetic */ FiRequestIP copy$default(FiRequestIP fiRequestIP, Consent consent, FIDataRange fIDataRange, KeyMaterial keyMaterial, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            consent = fiRequestIP.Consent;
        }
        if ((i10 & 2) != 0) {
            fIDataRange = fiRequestIP.FIDataRange;
        }
        if ((i10 & 4) != 0) {
            keyMaterial = fiRequestIP.KeyMaterial;
        }
        if ((i10 & 8) != 0) {
            str = fiRequestIP.timestamp;
        }
        if ((i10 & 16) != 0) {
            str2 = fiRequestIP.txnid;
        }
        if ((i10 & 32) != 0) {
            str3 = fiRequestIP.ver;
        }
        String str4 = str2;
        String str5 = str3;
        return fiRequestIP.copy(consent, fIDataRange, keyMaterial, str, str4, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Consent getConsent() {
        return this.Consent;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FIDataRange getFIDataRange() {
        return this.FIDataRange;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final KeyMaterial getKeyMaterial() {
        return this.KeyMaterial;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTxnid() {
        return this.txnid;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getVer() {
        return this.ver;
    }

    public final FiRequestIP copy(Consent Consent, FIDataRange FIDataRange, KeyMaterial KeyMaterial, String timestamp, String txnid, String ver) {
        Intrinsics.checkNotNullParameter(Consent, "Consent");
        Intrinsics.checkNotNullParameter(FIDataRange, "FIDataRange");
        Intrinsics.checkNotNullParameter(KeyMaterial, "KeyMaterial");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(txnid, "txnid");
        Intrinsics.checkNotNullParameter(ver, "ver");
        return new FiRequestIP(Consent, FIDataRange, KeyMaterial, timestamp, txnid, ver);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FiRequestIP)) {
            return false;
        }
        FiRequestIP fiRequestIP = (FiRequestIP) other;
        return Intrinsics.areEqual(this.Consent, fiRequestIP.Consent) && Intrinsics.areEqual(this.FIDataRange, fiRequestIP.FIDataRange) && Intrinsics.areEqual(this.KeyMaterial, fiRequestIP.KeyMaterial) && Intrinsics.areEqual(this.timestamp, fiRequestIP.timestamp) && Intrinsics.areEqual(this.txnid, fiRequestIP.txnid) && Intrinsics.areEqual(this.ver, fiRequestIP.ver);
    }

    public final Consent getConsent() {
        return this.Consent;
    }

    public final FIDataRange getFIDataRange() {
        return this.FIDataRange;
    }

    public final KeyMaterial getKeyMaterial() {
        return this.KeyMaterial;
    }

    public final String getTimestamp() {
        return this.timestamp;
    }

    public final String getTxnid() {
        return this.txnid;
    }

    public final String getVer() {
        return this.ver;
    }

    public int hashCode() {
        return (((((((((this.Consent.hashCode() * 31) + this.FIDataRange.hashCode()) * 31) + this.KeyMaterial.hashCode()) * 31) + this.timestamp.hashCode()) * 31) + this.txnid.hashCode()) * 31) + this.ver.hashCode();
    }

    public String toString() {
        return "FiRequestIP(Consent=" + this.Consent + ", FIDataRange=" + this.FIDataRange + ", KeyMaterial=" + this.KeyMaterial + ", timestamp=" + this.timestamp + ", txnid=" + this.txnid + ", ver=" + this.ver + ')';
    }
}
