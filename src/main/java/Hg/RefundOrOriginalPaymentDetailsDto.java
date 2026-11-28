package Hg;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Hg.XR9Xco, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJX\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\f\"\u0004\b\u001f\u0010 R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b!\u0010\f\"\u0004\b\"\u0010 R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b#\u0010\f\"\u0004\b$\u0010 R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b%\u0010\f\"\u0004\b&\u0010 R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b'\u0010\f\"\u0004\b(\u0010 R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001d\u001a\u0004\b)\u0010\f\"\u0004\b*\u0010 ¨\u0006+"}, d2 = {"LHg/XR9Xco;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "txnId", "status", "dateTime", "amount", "txnSource", "txnDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LHg/XR9Xco;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTxnId", "setTxnId", "(Ljava/lang/String;)V", "getStatus", "setStatus", "getDateTime", "setDateTime", "getAmount", "setAmount", "getTxnSource", "setTxnSource", "getTxnDate", "setTxnDate", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RefundOrOriginalPaymentDetailsDto extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("amount")
    private String amount;

    @SerializedName("dateTime")
    private String dateTime;

    @SerializedName("status")
    private String status;

    @SerializedName("txnDate")
    private String txnDate;

    @SerializedName("txnId")
    private String txnId;

    @SerializedName("txnSource")
    private String txnSource;

    public RefundOrOriginalPaymentDetailsDto() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ RefundOrOriginalPaymentDetailsDto copy$default(RefundOrOriginalPaymentDetailsDto refundOrOriginalPaymentDetailsDto, String str, String str2, String str3, String str4, String str5, String str6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = refundOrOriginalPaymentDetailsDto.txnId;
        }
        if ((i10 & 2) != 0) {
            str2 = refundOrOriginalPaymentDetailsDto.status;
        }
        if ((i10 & 4) != 0) {
            str3 = refundOrOriginalPaymentDetailsDto.dateTime;
        }
        if ((i10 & 8) != 0) {
            str4 = refundOrOriginalPaymentDetailsDto.amount;
        }
        if ((i10 & 16) != 0) {
            str5 = refundOrOriginalPaymentDetailsDto.txnSource;
        }
        if ((i10 & 32) != 0) {
            str6 = refundOrOriginalPaymentDetailsDto.txnDate;
        }
        String str7 = str5;
        String str8 = str6;
        return refundOrOriginalPaymentDetailsDto.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTxnId() {
        return this.txnId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDateTime() {
        return this.dateTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTxnSource() {
        return this.txnSource;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTxnDate() {
        return this.txnDate;
    }

    public final RefundOrOriginalPaymentDetailsDto copy(String txnId, String status, String dateTime, String amount, String txnSource, String txnDate) {
        return new RefundOrOriginalPaymentDetailsDto(txnId, status, dateTime, amount, txnSource, txnDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RefundOrOriginalPaymentDetailsDto)) {
            return false;
        }
        RefundOrOriginalPaymentDetailsDto refundOrOriginalPaymentDetailsDto = (RefundOrOriginalPaymentDetailsDto) other;
        return Intrinsics.areEqual(this.txnId, refundOrOriginalPaymentDetailsDto.txnId) && Intrinsics.areEqual(this.status, refundOrOriginalPaymentDetailsDto.status) && Intrinsics.areEqual(this.dateTime, refundOrOriginalPaymentDetailsDto.dateTime) && Intrinsics.areEqual(this.amount, refundOrOriginalPaymentDetailsDto.amount) && Intrinsics.areEqual(this.txnSource, refundOrOriginalPaymentDetailsDto.txnSource) && Intrinsics.areEqual(this.txnDate, refundOrOriginalPaymentDetailsDto.txnDate);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getDateTime() {
        return this.dateTime;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getTxnDate() {
        return this.txnDate;
    }

    public final String getTxnId() {
        return this.txnId;
    }

    public final String getTxnSource() {
        return this.txnSource;
    }

    public int hashCode() {
        String str = this.txnId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.status;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.dateTime;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.amount;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.txnSource;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.txnDate;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final void setAmount(String str) {
        this.amount = str;
    }

    public final void setDateTime(String str) {
        this.dateTime = str;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final void setTxnDate(String str) {
        this.txnDate = str;
    }

    public final void setTxnId(String str) {
        this.txnId = str;
    }

    public final void setTxnSource(String str) {
        this.txnSource = str;
    }

    public String toString() {
        return "RefundOrOriginalPaymentDetailsDto(txnId=" + this.txnId + ", status=" + this.status + ", dateTime=" + this.dateTime + ", amount=" + this.amount + ", txnSource=" + this.txnSource + ", txnDate=" + this.txnDate + ")";
    }

    public /* synthetic */ RefundOrOriginalPaymentDetailsDto(String str, String str2, String str3, String str4, String str5, String str6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6);
    }

    public RefundOrOriginalPaymentDetailsDto(String str, String str2, String str3, String str4, String str5, String str6) {
        this.txnId = str;
        this.status = str2;
        this.dateTime = str3;
        this.amount = str4;
        this.txnSource = str5;
        this.txnDate = str6;
    }
}
