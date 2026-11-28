package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: com.paytmbank.walletnew.JjhCn, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u007f\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001a\u0010\u0012\"\u0004\b \u0010!R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b\u001c\u0010\u0012R$\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001f\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b$\u0010!R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b%\u0010\u001bR\u0016\u0010\f\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b&\u0010\u001bR\u0016\u0010\r\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b'\u0010\u001bR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b(\u0010\u001b¨\u0006)"}, d2 = {"Lcom/paytmbank/walletnew/JjhCn;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "", "type", "requestGuid", "orderId", "", "status", "statusCode", "statusMessage", "txnHistoryCount", "uthStats", "response", "metadata", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "Ljava/lang/Object;", "b", "c", "d", "Ljava/lang/String;", "setStatus", "(Ljava/lang/String;)V", "e", "f", "setStatusMessage", "g", "h", "i", "j", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LastFinancialYearStatementDownloadResponse extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("type")
    private Object type;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("requestGuid")
    private Object requestGuid;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("orderId")
    private final Object orderId;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("status")
    private String status;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("statusCode")
    private final String statusCode;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("statusMessage")
    private String statusMessage;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("txnHistoryCount")
    private final Object txnHistoryCount;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("uthStats")
    private final Object uthStats;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("response")
    private final Object response;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("metadata")
    private final Object metadata;

    public LastFinancialYearStatementDownloadResponse() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getStatusCode() {
        return this.statusCode;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getStatusMessage() {
        return this.statusMessage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LastFinancialYearStatementDownloadResponse)) {
            return false;
        }
        LastFinancialYearStatementDownloadResponse lastFinancialYearStatementDownloadResponse = (LastFinancialYearStatementDownloadResponse) other;
        return Intrinsics.areEqual(this.type, lastFinancialYearStatementDownloadResponse.type) && Intrinsics.areEqual(this.requestGuid, lastFinancialYearStatementDownloadResponse.requestGuid) && Intrinsics.areEqual(this.orderId, lastFinancialYearStatementDownloadResponse.orderId) && Intrinsics.areEqual(this.status, lastFinancialYearStatementDownloadResponse.status) && Intrinsics.areEqual(this.statusCode, lastFinancialYearStatementDownloadResponse.statusCode) && Intrinsics.areEqual(this.statusMessage, lastFinancialYearStatementDownloadResponse.statusMessage) && Intrinsics.areEqual(this.txnHistoryCount, lastFinancialYearStatementDownloadResponse.txnHistoryCount) && Intrinsics.areEqual(this.uthStats, lastFinancialYearStatementDownloadResponse.uthStats) && Intrinsics.areEqual(this.response, lastFinancialYearStatementDownloadResponse.response) && Intrinsics.areEqual(this.metadata, lastFinancialYearStatementDownloadResponse.metadata);
    }

    public int hashCode() {
        Object obj = this.type;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.requestGuid;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.orderId;
        int iHashCode3 = (iHashCode2 + (obj3 == null ? 0 : obj3.hashCode())) * 31;
        String str = this.status;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.statusCode;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.statusMessage;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Object obj4 = this.txnHistoryCount;
        int iHashCode7 = (iHashCode6 + (obj4 == null ? 0 : obj4.hashCode())) * 31;
        Object obj5 = this.uthStats;
        int iHashCode8 = (iHashCode7 + (obj5 == null ? 0 : obj5.hashCode())) * 31;
        Object obj6 = this.response;
        int iHashCode9 = (iHashCode8 + (obj6 == null ? 0 : obj6.hashCode())) * 31;
        Object obj7 = this.metadata;
        return iHashCode9 + (obj7 != null ? obj7.hashCode() : 0);
    }

    public String toString() {
        return "LastFinancialYearStatementDownloadResponse(type=" + this.type + ", requestGuid=" + this.requestGuid + ", orderId=" + this.orderId + ", status=" + this.status + ", statusCode=" + this.statusCode + ", statusMessage=" + this.statusMessage + ", txnHistoryCount=" + this.txnHistoryCount + ", uthStats=" + this.uthStats + ", response=" + this.response + ", metadata=" + this.metadata + ")";
    }

    public /* synthetic */ LastFinancialYearStatementDownloadResponse(Object obj, Object obj2, Object obj3, String str, String str2, String str3, Object obj4, Object obj5, Object obj6, Object obj7, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : obj, (i10 & 2) != 0 ? null : obj2, (i10 & 4) != 0 ? null : obj3, (i10 & 8) != 0 ? null : str, (i10 & 16) != 0 ? null : str2, (i10 & 32) != 0 ? null : str3, (i10 & 64) != 0 ? null : obj4, (i10 & 128) != 0 ? null : obj5, (i10 & 256) != 0 ? null : obj6, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : obj7);
    }

    public LastFinancialYearStatementDownloadResponse(Object obj, Object obj2, Object obj3, String str, String str2, String str3, Object obj4, Object obj5, Object obj6, Object obj7) {
        this.type = obj;
        this.requestGuid = obj2;
        this.orderId = obj3;
        this.status = str;
        this.statusCode = str2;
        this.statusMessage = str3;
        this.txnHistoryCount = obj4;
        this.uthStats = obj5;
        this.response = obj6;
        this.metadata = obj7;
    }
}
