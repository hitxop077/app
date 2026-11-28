package net.one97.paytm.passbook.caching.db.uthListing.relation;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0011JJ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\bHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lnet/one97/paytm/passbook/caching/db/uthListing/relation/OfflineTxnStatusModel;", "", "responseCode", "", "message", "status", "txnID", "networkStatusCode", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getResponseCode", "()Ljava/lang/String;", "getMessage", "getStatus", "getTxnID", "getNetworkStatusCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lnet/one97/paytm/passbook/caching/db/uthListing/relation/OfflineTxnStatusModel;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OfflineTxnStatusModel {
    public static final int $stable = 0;

    @SerializedName("message")
    private final String message;

    @SerializedName("networkStatusCode")
    private final Integer networkStatusCode;

    @SerializedName("responseCode")
    private final String responseCode;

    @SerializedName("status")
    private final String status;

    @SerializedName("txnID")
    private final String txnID;

    public OfflineTxnStatusModel() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ OfflineTxnStatusModel copy$default(OfflineTxnStatusModel offlineTxnStatusModel, String str, String str2, String str3, String str4, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = offlineTxnStatusModel.responseCode;
        }
        if ((i10 & 2) != 0) {
            str2 = offlineTxnStatusModel.message;
        }
        if ((i10 & 4) != 0) {
            str3 = offlineTxnStatusModel.status;
        }
        if ((i10 & 8) != 0) {
            str4 = offlineTxnStatusModel.txnID;
        }
        if ((i10 & 16) != 0) {
            num = offlineTxnStatusModel.networkStatusCode;
        }
        Integer num2 = num;
        String str5 = str3;
        return offlineTxnStatusModel.copy(str, str2, str5, str4, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getResponseCode() {
        return this.responseCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTxnID() {
        return this.txnID;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getNetworkStatusCode() {
        return this.networkStatusCode;
    }

    public final OfflineTxnStatusModel copy(String responseCode, String message, String status, String txnID, Integer networkStatusCode) {
        return new OfflineTxnStatusModel(responseCode, message, status, txnID, networkStatusCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfflineTxnStatusModel)) {
            return false;
        }
        OfflineTxnStatusModel offlineTxnStatusModel = (OfflineTxnStatusModel) other;
        return Intrinsics.areEqual(this.responseCode, offlineTxnStatusModel.responseCode) && Intrinsics.areEqual(this.message, offlineTxnStatusModel.message) && Intrinsics.areEqual(this.status, offlineTxnStatusModel.status) && Intrinsics.areEqual(this.txnID, offlineTxnStatusModel.txnID) && Intrinsics.areEqual(this.networkStatusCode, offlineTxnStatusModel.networkStatusCode);
    }

    public final String getMessage() {
        return this.message;
    }

    public final Integer getNetworkStatusCode() {
        return this.networkStatusCode;
    }

    public final String getResponseCode() {
        return this.responseCode;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getTxnID() {
        return this.txnID;
    }

    public int hashCode() {
        String str = this.responseCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.message;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.status;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.txnID;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.networkStatusCode;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "OfflineTxnStatusModel(responseCode=" + this.responseCode + ", message=" + this.message + ", status=" + this.status + ", txnID=" + this.txnID + ", networkStatusCode=" + this.networkStatusCode + ")";
    }

    public OfflineTxnStatusModel(String str, String str2, String str3, String str4, Integer num) {
        this.responseCode = str;
        this.message = str2;
        this.status = str3;
        this.txnID = str4;
        this.networkStatusCode = num;
    }

    public /* synthetic */ OfflineTxnStatusModel(String str, String str2, String str3, String str4, Integer num, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : num);
    }
}
