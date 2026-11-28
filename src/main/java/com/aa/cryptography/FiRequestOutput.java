package com.aa.cryptography;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/aa/cryptography/FiRequestOutput;", "", "consentId", "", "sessionId", "timestamp", "txnid", "ver", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getConsentId", "()Ljava/lang/String;", "getSessionId", "getTimestamp", "getTxnid", "getVer", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "AAClients_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class FiRequestOutput {
    private final String consentId;
    private final String sessionId;
    private final String timestamp;
    private final String txnid;
    private final String ver;

    public FiRequestOutput(String consentId, String sessionId, String timestamp, String txnid, String ver) {
        Intrinsics.checkNotNullParameter(consentId, "consentId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(txnid, "txnid");
        Intrinsics.checkNotNullParameter(ver, "ver");
        this.consentId = consentId;
        this.sessionId = sessionId;
        this.timestamp = timestamp;
        this.txnid = txnid;
        this.ver = ver;
    }

    public static /* synthetic */ FiRequestOutput copy$default(FiRequestOutput fiRequestOutput, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = fiRequestOutput.consentId;
        }
        if ((i10 & 2) != 0) {
            str2 = fiRequestOutput.sessionId;
        }
        if ((i10 & 4) != 0) {
            str3 = fiRequestOutput.timestamp;
        }
        if ((i10 & 8) != 0) {
            str4 = fiRequestOutput.txnid;
        }
        if ((i10 & 16) != 0) {
            str5 = fiRequestOutput.ver;
        }
        String str6 = str5;
        String str7 = str3;
        return fiRequestOutput.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConsentId() {
        return this.consentId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTxnid() {
        return this.txnid;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getVer() {
        return this.ver;
    }

    public final FiRequestOutput copy(String consentId, String sessionId, String timestamp, String txnid, String ver) {
        Intrinsics.checkNotNullParameter(consentId, "consentId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(txnid, "txnid");
        Intrinsics.checkNotNullParameter(ver, "ver");
        return new FiRequestOutput(consentId, sessionId, timestamp, txnid, ver);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FiRequestOutput)) {
            return false;
        }
        FiRequestOutput fiRequestOutput = (FiRequestOutput) other;
        return Intrinsics.areEqual(this.consentId, fiRequestOutput.consentId) && Intrinsics.areEqual(this.sessionId, fiRequestOutput.sessionId) && Intrinsics.areEqual(this.timestamp, fiRequestOutput.timestamp) && Intrinsics.areEqual(this.txnid, fiRequestOutput.txnid) && Intrinsics.areEqual(this.ver, fiRequestOutput.ver);
    }

    public final String getConsentId() {
        return this.consentId;
    }

    public final String getSessionId() {
        return this.sessionId;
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
        return (((((((this.consentId.hashCode() * 31) + this.sessionId.hashCode()) * 31) + this.timestamp.hashCode()) * 31) + this.txnid.hashCode()) * 31) + this.ver.hashCode();
    }

    public String toString() {
        return "FiRequestOutput(consentId=" + this.consentId + ", sessionId=" + this.sessionId + ", timestamp=" + this.timestamp + ", txnid=" + this.txnid + ", ver=" + this.ver + ')';
    }
}
