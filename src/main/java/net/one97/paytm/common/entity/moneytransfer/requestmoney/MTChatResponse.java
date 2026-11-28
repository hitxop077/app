package net.one97.paytm.common.entity.moneytransfer.requestmoney;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b+\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u009d\u0001\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u000101HÖ\u0003J\t\u00102\u001a\u000203HÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013¨\u00065"}, d2 = {"Lnet/one97/paytm/common/entity/moneytransfer/requestmoney/MTChatResponse;", "Lnet/one97/paytm/common/entity/IJRDataModel;", SDKConstants.PAYER_VPA, "", "payerName", "amount", "status", "payerCustID", "payeeCustID", "date", "receiverVPA", SFMiYa.AUTOMATIC_EXPIRY_DATE, "requestID", "themeID", "errorMessage", "note", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPayerVpa", "()Ljava/lang/String;", "getPayerName", "getAmount", "getStatus", "getPayerCustID", "getPayeeCustID", "getDate", "getReceiverVPA", "getExpiryDate", "getRequestID", "getThemeID", "getErrorMessage", "getNote", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MTChatResponse implements IJRDataModel {

    @SerializedName("amount")
    private final String amount;

    @SerializedName("date")
    private final String date;

    @SerializedName("errorMessage")
    private final String errorMessage;

    @SerializedName(SFMiYa.AUTOMATIC_EXPIRY_DATE)
    private final String expiryDate;

    @SerializedName("note")
    private final String note;

    @SerializedName("payeeCustID")
    private final String payeeCustID;

    @SerializedName("payerCustID")
    private final String payerCustID;

    @SerializedName("payerName")
    private final String payerName;

    @SerializedName(SDKConstants.PAYER_VPA)
    private final String payerVpa;

    @SerializedName("receiverVPA")
    private final String receiverVPA;

    @SerializedName("requestID")
    private final String requestID;

    @SerializedName("status")
    private final String status;

    @SerializedName("themeID")
    private final String themeID;

    public MTChatResponse(String payerVpa, String payerName, String amount, String status, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        Intrinsics.checkNotNullParameter(payerVpa, "payerVpa");
        Intrinsics.checkNotNullParameter(payerName, "payerName");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(status, "status");
        this.payerVpa = payerVpa;
        this.payerName = payerName;
        this.amount = amount;
        this.status = status;
        this.payerCustID = str;
        this.payeeCustID = str2;
        this.date = str3;
        this.receiverVPA = str4;
        this.expiryDate = str5;
        this.requestID = str6;
        this.themeID = str7;
        this.errorMessage = str8;
        this.note = str9;
    }

    public static /* synthetic */ MTChatResponse copy$default(MTChatResponse mTChatResponse, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = mTChatResponse.payerVpa;
        }
        return mTChatResponse.copy(str, (i10 & 2) != 0 ? mTChatResponse.payerName : str2, (i10 & 4) != 0 ? mTChatResponse.amount : str3, (i10 & 8) != 0 ? mTChatResponse.status : str4, (i10 & 16) != 0 ? mTChatResponse.payerCustID : str5, (i10 & 32) != 0 ? mTChatResponse.payeeCustID : str6, (i10 & 64) != 0 ? mTChatResponse.date : str7, (i10 & 128) != 0 ? mTChatResponse.receiverVPA : str8, (i10 & 256) != 0 ? mTChatResponse.expiryDate : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? mTChatResponse.requestID : str10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? mTChatResponse.themeID : str11, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? mTChatResponse.errorMessage : str12, (i10 & 4096) != 0 ? mTChatResponse.note : str13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPayerVpa() {
        return this.payerVpa;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getRequestID() {
        return this.requestID;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getThemeID() {
        return this.themeID;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPayerName() {
        return this.payerName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPayerCustID() {
        return this.payerCustID;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPayeeCustID() {
        return this.payeeCustID;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getReceiverVPA() {
        return this.receiverVPA;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getExpiryDate() {
        return this.expiryDate;
    }

    public final MTChatResponse copy(String payerVpa, String payerName, String amount, String status, String payerCustID, String payeeCustID, String date, String receiverVPA, String expiryDate, String requestID, String themeID, String errorMessage, String note) {
        Intrinsics.checkNotNullParameter(payerVpa, "payerVpa");
        Intrinsics.checkNotNullParameter(payerName, "payerName");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(status, "status");
        return new MTChatResponse(payerVpa, payerName, amount, status, payerCustID, payeeCustID, date, receiverVPA, expiryDate, requestID, themeID, errorMessage, note);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MTChatResponse)) {
            return false;
        }
        MTChatResponse mTChatResponse = (MTChatResponse) other;
        return Intrinsics.areEqual(this.payerVpa, mTChatResponse.payerVpa) && Intrinsics.areEqual(this.payerName, mTChatResponse.payerName) && Intrinsics.areEqual(this.amount, mTChatResponse.amount) && Intrinsics.areEqual(this.status, mTChatResponse.status) && Intrinsics.areEqual(this.payerCustID, mTChatResponse.payerCustID) && Intrinsics.areEqual(this.payeeCustID, mTChatResponse.payeeCustID) && Intrinsics.areEqual(this.date, mTChatResponse.date) && Intrinsics.areEqual(this.receiverVPA, mTChatResponse.receiverVPA) && Intrinsics.areEqual(this.expiryDate, mTChatResponse.expiryDate) && Intrinsics.areEqual(this.requestID, mTChatResponse.requestID) && Intrinsics.areEqual(this.themeID, mTChatResponse.themeID) && Intrinsics.areEqual(this.errorMessage, mTChatResponse.errorMessage) && Intrinsics.areEqual(this.note, mTChatResponse.note);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getDate() {
        return this.date;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getExpiryDate() {
        return this.expiryDate;
    }

    public final String getNote() {
        return this.note;
    }

    public final String getPayeeCustID() {
        return this.payeeCustID;
    }

    public final String getPayerCustID() {
        return this.payerCustID;
    }

    public final String getPayerName() {
        return this.payerName;
    }

    public final String getPayerVpa() {
        return this.payerVpa;
    }

    public final String getReceiverVPA() {
        return this.receiverVPA;
    }

    public final String getRequestID() {
        return this.requestID;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getThemeID() {
        return this.themeID;
    }

    public int hashCode() {
        int iHashCode = ((((((this.payerVpa.hashCode() * 31) + this.payerName.hashCode()) * 31) + this.amount.hashCode()) * 31) + this.status.hashCode()) * 31;
        String str = this.payerCustID;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.payeeCustID;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.date;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.receiverVPA;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.expiryDate;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.requestID;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.themeID;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.errorMessage;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.note;
        return iHashCode9 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        return "MTChatResponse(payerVpa=" + this.payerVpa + ", payerName=" + this.payerName + ", amount=" + this.amount + ", status=" + this.status + ", payerCustID=" + this.payerCustID + ", payeeCustID=" + this.payeeCustID + ", date=" + this.date + ", receiverVPA=" + this.receiverVPA + ", expiryDate=" + this.expiryDate + ", requestID=" + this.requestID + ", themeID=" + this.themeID + ", errorMessage=" + this.errorMessage + ", note=" + this.note + ")";
    }
}
