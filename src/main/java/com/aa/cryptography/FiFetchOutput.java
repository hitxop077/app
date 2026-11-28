package com.aa.cryptography;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/aa/cryptography/FiFetchOutput;", "", "errorCode", "", "timestamp", "txnid", "ver", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getErrorCode", "()Ljava/lang/String;", "getTimestamp", "getTxnid", "getVer", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "AAClients_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class FiFetchOutput {
    private final String errorCode;
    private final String timestamp;
    private final String txnid;
    private final String ver;

    public FiFetchOutput(String errorCode, String timestamp, String txnid, String ver) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(txnid, "txnid");
        Intrinsics.checkNotNullParameter(ver, "ver");
        this.errorCode = errorCode;
        this.timestamp = timestamp;
        this.txnid = txnid;
        this.ver = ver;
    }

    public static /* synthetic */ FiFetchOutput copy$default(FiFetchOutput fiFetchOutput, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = fiFetchOutput.errorCode;
        }
        if ((i10 & 2) != 0) {
            str2 = fiFetchOutput.timestamp;
        }
        if ((i10 & 4) != 0) {
            str3 = fiFetchOutput.txnid;
        }
        if ((i10 & 8) != 0) {
            str4 = fiFetchOutput.ver;
        }
        return fiFetchOutput.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTxnid() {
        return this.txnid;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVer() {
        return this.ver;
    }

    public final FiFetchOutput copy(String errorCode, String timestamp, String txnid, String ver) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(txnid, "txnid");
        Intrinsics.checkNotNullParameter(ver, "ver");
        return new FiFetchOutput(errorCode, timestamp, txnid, ver);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FiFetchOutput)) {
            return false;
        }
        FiFetchOutput fiFetchOutput = (FiFetchOutput) other;
        return Intrinsics.areEqual(this.errorCode, fiFetchOutput.errorCode) && Intrinsics.areEqual(this.timestamp, fiFetchOutput.timestamp) && Intrinsics.areEqual(this.txnid, fiFetchOutput.txnid) && Intrinsics.areEqual(this.ver, fiFetchOutput.ver);
    }

    public final String getErrorCode() {
        return this.errorCode;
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
        return (((((this.errorCode.hashCode() * 31) + this.timestamp.hashCode()) * 31) + this.txnid.hashCode()) * 31) + this.ver.hashCode();
    }

    public String toString() {
        return "FiFetchOutput(errorCode=" + this.errorCode + ", timestamp=" + this.timestamp + ", txnid=" + this.txnid + ", ver=" + this.ver + ')';
    }
}
