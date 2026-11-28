package com.aa.fifetch;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0002\u0010\tJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/aa/fifetch/FiFetchOutput;", "", "FI", "", "Lcom/aa/fifetch/FI;", "timestamp", "", "txnid", "ver", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFI", "()Ljava/util/List;", "getTimestamp", "()Ljava/lang/String;", "getTxnid", "getVer", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "AAClients_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class FiFetchOutput {
    private final List<FI> FI;
    private final String timestamp;
    private final String txnid;
    private final String ver;

    public FiFetchOutput(List<FI> FI, String timestamp, String txnid, String ver) {
        Intrinsics.checkNotNullParameter(FI, "FI");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(txnid, "txnid");
        Intrinsics.checkNotNullParameter(ver, "ver");
        this.FI = FI;
        this.timestamp = timestamp;
        this.txnid = txnid;
        this.ver = ver;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FiFetchOutput copy$default(FiFetchOutput fiFetchOutput, List list, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = fiFetchOutput.FI;
        }
        if ((i10 & 2) != 0) {
            str = fiFetchOutput.timestamp;
        }
        if ((i10 & 4) != 0) {
            str2 = fiFetchOutput.txnid;
        }
        if ((i10 & 8) != 0) {
            str3 = fiFetchOutput.ver;
        }
        return fiFetchOutput.copy(list, str, str2, str3);
    }

    public final List<FI> component1() {
        return this.FI;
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

    public final FiFetchOutput copy(List<FI> FI, String timestamp, String txnid, String ver) {
        Intrinsics.checkNotNullParameter(FI, "FI");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(txnid, "txnid");
        Intrinsics.checkNotNullParameter(ver, "ver");
        return new FiFetchOutput(FI, timestamp, txnid, ver);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FiFetchOutput)) {
            return false;
        }
        FiFetchOutput fiFetchOutput = (FiFetchOutput) other;
        return Intrinsics.areEqual(this.FI, fiFetchOutput.FI) && Intrinsics.areEqual(this.timestamp, fiFetchOutput.timestamp) && Intrinsics.areEqual(this.txnid, fiFetchOutput.txnid) && Intrinsics.areEqual(this.ver, fiFetchOutput.ver);
    }

    public final List<FI> getFI() {
        return this.FI;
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
        return (((((this.FI.hashCode() * 31) + this.timestamp.hashCode()) * 31) + this.txnid.hashCode()) * 31) + this.ver.hashCode();
    }

    public String toString() {
        return "FiFetchOutput(FI=" + this.FI + ", timestamp=" + this.timestamp + ", txnid=" + this.txnid + ", ver=" + this.ver + ')';
    }
}
