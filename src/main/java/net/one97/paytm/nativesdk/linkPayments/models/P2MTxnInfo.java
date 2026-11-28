package net.one97.paytm.nativesdk.linkPayments.models;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\bC\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B»\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0006\u00104\u001a\u00020\u0003J\u0006\u00105\u001a\u00020\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J½\u0001\u0010E\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010F\u001a\u00020G2\b\u0010H\u001a\u0004\u0018\u00010IHÖ\u0003J\t\u0010J\u001a\u00020KHÖ\u0001J\t\u0010L\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0015\"\u0004\b\u001f\u0010\u0017R \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u0017R \u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017R \u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0015\"\u0004\b%\u0010\u0017R \u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0015\"\u0004\b'\u0010\u0017R \u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017R \u0010\r\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0015\"\u0004\b+\u0010\u0017R \u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0015\"\u0004\b-\u0010\u0017R \u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u0010\u0017R \u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0015\"\u0004\b1\u0010\u0017R \u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0015\"\u0004\b3\u0010\u0017¨\u0006M"}, d2 = {"Lnet/one97/paytm/nativesdk/linkPayments/models/P2MTxnInfo;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "mId", "", "orderId", "merchantCategory", "txnId", "walletSystemTxnId", "txnDate", "txnAmount", "chargeAmount", "txnStatus", "txnCount", "errorMsg", ScanNPayPaymentsConstants.KEY_PRN, "pcc", "payMode", "respCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMId", "()Ljava/lang/String;", "setMId", "(Ljava/lang/String;)V", "getOrderId", "setOrderId", "getMerchantCategory", "setMerchantCategory", "getTxnId", "setTxnId", "getWalletSystemTxnId", "setWalletSystemTxnId", "getTxnDate", "setTxnDate", "getTxnAmount", "setTxnAmount", "getChargeAmount", "setChargeAmount", "getTxnStatus", "setTxnStatus", "getTxnCount", "setTxnCount", "getErrorMsg", "setErrorMsg", "getPrn", "setPrn", "getPcc", "setPcc", "getPayMode", "setPayMode", "getRespCode", "setRespCode", "getFormattedTxnDate", "getFormattedTxnDateWithYear", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class P2MTxnInfo extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName("chargeAmount")
    private String chargeAmount;

    @SerializedName("errorMsg")
    private String errorMsg;

    @SerializedName("mId")
    private String mId;

    @SerializedName("merchantCategory")
    private String merchantCategory;

    @SerializedName("orderId")
    private String orderId;

    @SerializedName("payMode")
    private String payMode;

    @SerializedName("pcc")
    private String pcc;

    @SerializedName(ScanNPayPaymentsConstants.KEY_PRN)
    private String prn;

    @SerializedName("respCode")
    private String respCode;

    @SerializedName("txnAmount")
    private String txnAmount;

    @SerializedName("txnCount")
    private String txnCount;

    @SerializedName("txnDate")
    private String txnDate;

    @SerializedName("txnId")
    private String txnId;

    @SerializedName("txnStatus")
    private String txnStatus;

    @SerializedName("walletSystemTxnId")
    private String walletSystemTxnId;

    public P2MTxnInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMId() {
        return this.mId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getTxnCount() {
        return this.txnCount;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getErrorMsg() {
        return this.errorMsg;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getPrn() {
        return this.prn;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getPcc() {
        return this.pcc;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getPayMode() {
        return this.payMode;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getRespCode() {
        return this.respCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMerchantCategory() {
        return this.merchantCategory;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTxnId() {
        return this.txnId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getWalletSystemTxnId() {
        return this.walletSystemTxnId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTxnDate() {
        return this.txnDate;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTxnAmount() {
        return this.txnAmount;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getChargeAmount() {
        return this.chargeAmount;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getTxnStatus() {
        return this.txnStatus;
    }

    public final P2MTxnInfo copy(String mId, String orderId, String merchantCategory, String txnId, String walletSystemTxnId, String txnDate, String txnAmount, String chargeAmount, String txnStatus, String txnCount, String errorMsg, String prn, String pcc, String payMode, String respCode) {
        return new P2MTxnInfo(mId, orderId, merchantCategory, txnId, walletSystemTxnId, txnDate, txnAmount, chargeAmount, txnStatus, txnCount, errorMsg, prn, pcc, payMode, respCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof P2MTxnInfo)) {
            return false;
        }
        P2MTxnInfo p2MTxnInfo = (P2MTxnInfo) other;
        return Intrinsics.areEqual(this.mId, p2MTxnInfo.mId) && Intrinsics.areEqual(this.orderId, p2MTxnInfo.orderId) && Intrinsics.areEqual(this.merchantCategory, p2MTxnInfo.merchantCategory) && Intrinsics.areEqual(this.txnId, p2MTxnInfo.txnId) && Intrinsics.areEqual(this.walletSystemTxnId, p2MTxnInfo.walletSystemTxnId) && Intrinsics.areEqual(this.txnDate, p2MTxnInfo.txnDate) && Intrinsics.areEqual(this.txnAmount, p2MTxnInfo.txnAmount) && Intrinsics.areEqual(this.chargeAmount, p2MTxnInfo.chargeAmount) && Intrinsics.areEqual(this.txnStatus, p2MTxnInfo.txnStatus) && Intrinsics.areEqual(this.txnCount, p2MTxnInfo.txnCount) && Intrinsics.areEqual(this.errorMsg, p2MTxnInfo.errorMsg) && Intrinsics.areEqual(this.prn, p2MTxnInfo.prn) && Intrinsics.areEqual(this.pcc, p2MTxnInfo.pcc) && Intrinsics.areEqual(this.payMode, p2MTxnInfo.payMode) && Intrinsics.areEqual(this.respCode, p2MTxnInfo.respCode);
    }

    public final String getChargeAmount() {
        return this.chargeAmount;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final String getFormattedTxnDate() {
        String strValueOf = this.txnDate;
        if (strValueOf == null) {
            strValueOf = String.valueOf(System.currentTimeMillis());
        }
        return ExtensionsKt.getTimestamp$default(strValueOf, null, 1, null);
    }

    public final String getFormattedTxnDateWithYear() {
        String strValueOf = this.txnDate;
        if (strValueOf == null) {
            strValueOf = String.valueOf(System.currentTimeMillis());
        }
        return ExtensionsKt.getTimestamp(strValueOf, SDKConstants.PAYMENT_SUCCESS_TIME_FORMAT_WITH_YEAR);
    }

    public final String getMId() {
        return this.mId;
    }

    public final String getMerchantCategory() {
        return this.merchantCategory;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getPayMode() {
        return this.payMode;
    }

    public final String getPcc() {
        return this.pcc;
    }

    public final String getPrn() {
        return this.prn;
    }

    public final String getRespCode() {
        return this.respCode;
    }

    public final String getTxnAmount() {
        return this.txnAmount;
    }

    public final String getTxnCount() {
        return this.txnCount;
    }

    public final String getTxnDate() {
        return this.txnDate;
    }

    public final String getTxnId() {
        return this.txnId;
    }

    public final String getTxnStatus() {
        return this.txnStatus;
    }

    public final String getWalletSystemTxnId() {
        return this.walletSystemTxnId;
    }

    public int hashCode() {
        String str = this.mId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.orderId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.merchantCategory;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.txnId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.walletSystemTxnId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.txnDate;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.txnAmount;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.chargeAmount;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.txnStatus;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.txnCount;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.errorMsg;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.prn;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.pcc;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.payMode;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.respCode;
        return iHashCode14 + (str15 != null ? str15.hashCode() : 0);
    }

    public final void setChargeAmount(String str) {
        this.chargeAmount = str;
    }

    public final void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public final void setMId(String str) {
        this.mId = str;
    }

    public final void setMerchantCategory(String str) {
        this.merchantCategory = str;
    }

    public final void setOrderId(String str) {
        this.orderId = str;
    }

    public final void setPayMode(String str) {
        this.payMode = str;
    }

    public final void setPcc(String str) {
        this.pcc = str;
    }

    public final void setPrn(String str) {
        this.prn = str;
    }

    public final void setRespCode(String str) {
        this.respCode = str;
    }

    public final void setTxnAmount(String str) {
        this.txnAmount = str;
    }

    public final void setTxnCount(String str) {
        this.txnCount = str;
    }

    public final void setTxnDate(String str) {
        this.txnDate = str;
    }

    public final void setTxnId(String str) {
        this.txnId = str;
    }

    public final void setTxnStatus(String str) {
        this.txnStatus = str;
    }

    public final void setWalletSystemTxnId(String str) {
        this.walletSystemTxnId = str;
    }

    public String toString() {
        return "P2MTxnInfo(mId=" + this.mId + ", orderId=" + this.orderId + ", merchantCategory=" + this.merchantCategory + ", txnId=" + this.txnId + ", walletSystemTxnId=" + this.walletSystemTxnId + ", txnDate=" + this.txnDate + ", txnAmount=" + this.txnAmount + ", chargeAmount=" + this.chargeAmount + ", txnStatus=" + this.txnStatus + ", txnCount=" + this.txnCount + ", errorMsg=" + this.errorMsg + ", prn=" + this.prn + ", pcc=" + this.pcc + ", payMode=" + this.payMode + ", respCode=" + this.respCode + ")";
    }

    public /* synthetic */ P2MTxnInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str11, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str12, (i10 & 4096) != 0 ? null : str13, (i10 & 8192) != 0 ? null : str14, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str15);
    }

    public P2MTxnInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15) {
        this.mId = str;
        this.orderId = str2;
        this.merchantCategory = str3;
        this.txnId = str4;
        this.walletSystemTxnId = str5;
        this.txnDate = str6;
        this.txnAmount = str7;
        this.chargeAmount = str8;
        this.txnStatus = str9;
        this.txnCount = str10;
        this.errorMsg = str11;
        this.prn = str12;
        this.pcc = str13;
        this.payMode = str14;
        this.respCode = str15;
    }
}
