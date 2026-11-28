package Ef;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.SFMiYa;

/* JADX INFO: renamed from: Ef.LNd998w, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\rJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJV\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b!\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b\"\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b#\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b$\u0010\rR\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b%\u0010\rR\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b&\u0010\r¨\u0006'"}, d2 = {"LEf/LNd998w;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "accountReferenceNumber", "bankRRN", "requestId", "respCode", "respMessage", "status", "txnId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LEf/LNd998w;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAccountReferenceNumber", "getBankRRN", "getRequestId", "getRespCode", "getRespMessage", "getStatus", "getTxnId", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LitePayResponseModel extends SFMiYa {
    public static final int $stable = 0;

    @SerializedName("accountReferenceNumber")
    private final String accountReferenceNumber;

    @SerializedName("bankRRN")
    private final String bankRRN;

    @SerializedName("requestId")
    private final String requestId;

    @SerializedName("respCode")
    private final String respCode;

    @SerializedName("respMessage")
    private final String respMessage;

    @SerializedName("status")
    private final String status;

    @SerializedName("txnId")
    private final String txnId;

    public LitePayResponseModel(String accountReferenceNumber, String bankRRN, String requestId, String respCode, String respMessage, String status, String txnId) {
        Intrinsics.checkNotNullParameter(accountReferenceNumber, "accountReferenceNumber");
        Intrinsics.checkNotNullParameter(bankRRN, "bankRRN");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(respCode, "respCode");
        Intrinsics.checkNotNullParameter(respMessage, "respMessage");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        this.accountReferenceNumber = accountReferenceNumber;
        this.bankRRN = bankRRN;
        this.requestId = requestId;
        this.respCode = respCode;
        this.respMessage = respMessage;
        this.status = status;
        this.txnId = txnId;
    }

    public static /* synthetic */ LitePayResponseModel copy$default(LitePayResponseModel litePayResponseModel, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = litePayResponseModel.accountReferenceNumber;
        }
        if ((i10 & 2) != 0) {
            str2 = litePayResponseModel.bankRRN;
        }
        if ((i10 & 4) != 0) {
            str3 = litePayResponseModel.requestId;
        }
        if ((i10 & 8) != 0) {
            str4 = litePayResponseModel.respCode;
        }
        if ((i10 & 16) != 0) {
            str5 = litePayResponseModel.respMessage;
        }
        if ((i10 & 32) != 0) {
            str6 = litePayResponseModel.status;
        }
        if ((i10 & 64) != 0) {
            str7 = litePayResponseModel.txnId;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return litePayResponseModel.copy(str, str2, str11, str4, str10, str8, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccountReferenceNumber() {
        return this.accountReferenceNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBankRRN() {
        return this.bankRRN;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRespCode() {
        return this.respCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRespMessage() {
        return this.respMessage;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTxnId() {
        return this.txnId;
    }

    public final LitePayResponseModel copy(String accountReferenceNumber, String bankRRN, String requestId, String respCode, String respMessage, String status, String txnId) {
        Intrinsics.checkNotNullParameter(accountReferenceNumber, "accountReferenceNumber");
        Intrinsics.checkNotNullParameter(bankRRN, "bankRRN");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(respCode, "respCode");
        Intrinsics.checkNotNullParameter(respMessage, "respMessage");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        return new LitePayResponseModel(accountReferenceNumber, bankRRN, requestId, respCode, respMessage, status, txnId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LitePayResponseModel)) {
            return false;
        }
        LitePayResponseModel litePayResponseModel = (LitePayResponseModel) other;
        return Intrinsics.areEqual(this.accountReferenceNumber, litePayResponseModel.accountReferenceNumber) && Intrinsics.areEqual(this.bankRRN, litePayResponseModel.bankRRN) && Intrinsics.areEqual(this.requestId, litePayResponseModel.requestId) && Intrinsics.areEqual(this.respCode, litePayResponseModel.respCode) && Intrinsics.areEqual(this.respMessage, litePayResponseModel.respMessage) && Intrinsics.areEqual(this.status, litePayResponseModel.status) && Intrinsics.areEqual(this.txnId, litePayResponseModel.txnId);
    }

    public final String getAccountReferenceNumber() {
        return this.accountReferenceNumber;
    }

    public final String getBankRRN() {
        return this.bankRRN;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getRespCode() {
        return this.respCode;
    }

    public final String getRespMessage() {
        return this.respMessage;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getTxnId() {
        return this.txnId;
    }

    public int hashCode() {
        return (((((((((((this.accountReferenceNumber.hashCode() * 31) + this.bankRRN.hashCode()) * 31) + this.requestId.hashCode()) * 31) + this.respCode.hashCode()) * 31) + this.respMessage.hashCode()) * 31) + this.status.hashCode()) * 31) + this.txnId.hashCode();
    }

    public String toString() {
        return "LitePayResponseModel(accountReferenceNumber=" + this.accountReferenceNumber + ", bankRRN=" + this.bankRRN + ", requestId=" + this.requestId + ", respCode=" + this.respCode + ", respMessage=" + this.respMessage + ", status=" + this.status + ", txnId=" + this.txnId + ")";
    }
}
