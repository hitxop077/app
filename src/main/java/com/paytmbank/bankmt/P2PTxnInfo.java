package com.paytmbank.bankmt;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: renamed from: com.paytmbank.bankmt.FtzTzIH2, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001B¯\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0017\"\u0004\b#\u0010$R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010!\u001a\u0004\b%\u0010\u0017\"\u0004\b&\u0010$R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010!\u001a\u0004\b&\u0010\u0017\"\u0004\b\"\u0010$R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010!\u001a\u0004\b'\u0010\u0017\"\u0004\b(\u0010$R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010!\u001a\u0004\b*\u0010\u0017\"\u0004\b+\u0010$R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010!\u001a\u0004\b-\u0010\u0017\"\u0004\b\u0014\u0010$R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010!\u001a\u0004\b/\u0010\u0017\"\u0004\b.\u0010$R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b0\u0010!\u001a\u0004\b1\u0010\u0017\"\u0004\b/\u0010$R$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010!\u001a\u0004\b2\u0010\u0017\"\u0004\b0\u0010$R$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010!\u001a\u0004\b \u0010\u0017\"\u0004\b \u0010$R$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u0010!\u001a\u0004\b.\u0010\u0017\"\u0004\b)\u0010$R$\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010!\u001a\u0004\b,\u0010\u0017\"\u0004\b3\u0010$R$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b1\u0010!\u001a\u0004\b)\u0010\u0017\"\u0004\b%\u0010$R$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010!\u001a\u0004\b0\u0010\u0017\"\u0004\b,\u0010$¨\u00064"}, d2 = {"Lcom/paytmbank/bankmt/FtzTzIH2;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "", "mId", "orderId", "merchantCategory", "txnId", "walletSystemTxnId", "txnDate", "txnAmount", "txnStatus", "txnCount", "errorMsg", ScanNPayPaymentsConstants.KEY_PRN, "pcc", "payMode", "respCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "i", "()J", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "Ljava/lang/String;", "b", "setMId", "(Ljava/lang/String;)V", "d", "c", "l", "setTxnId", "e", "n", "setWalletSystemTxnId", "f", "getTxnDate", "g", "j", "h", p497q7.SFMiYa.CHANNELS_MERCHANT_TYPE, "k", "setPcc", "bankmoneytransfer_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class P2PTxnInfo extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("mId")
    private String mId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("orderId")
    private String orderId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("merchantCategory")
    private String merchantCategory;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("txnId")
    private String txnId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("walletSystemTxnId")
    private String walletSystemTxnId;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("txnDate")
    private String txnDate;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("txnAmount")
    private String txnAmount;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("txnStatus")
    private String txnStatus;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("txnCount")
    private String txnCount;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("errorMsg")
    private String errorMsg;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName(ScanNPayPaymentsConstants.KEY_PRN)
    private String prn;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("pcc")
    private String pcc;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("payMode")
    private String payMode;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("respCode")
    private String respCode;

    public P2PTxnInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getErrorMsg() {
        return this.errorMsg;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getMId() {
        return this.mId;
    }

    public final void c(String str) {
        this.orderId = str;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    public final void e(String str) {
        this.prn = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof P2PTxnInfo)) {
            return false;
        }
        P2PTxnInfo p2PTxnInfo = (P2PTxnInfo) other;
        return Intrinsics.areEqual(this.mId, p2PTxnInfo.mId) && Intrinsics.areEqual(this.orderId, p2PTxnInfo.orderId) && Intrinsics.areEqual(this.merchantCategory, p2PTxnInfo.merchantCategory) && Intrinsics.areEqual(this.txnId, p2PTxnInfo.txnId) && Intrinsics.areEqual(this.walletSystemTxnId, p2PTxnInfo.walletSystemTxnId) && Intrinsics.areEqual(this.txnDate, p2PTxnInfo.txnDate) && Intrinsics.areEqual(this.txnAmount, p2PTxnInfo.txnAmount) && Intrinsics.areEqual(this.txnStatus, p2PTxnInfo.txnStatus) && Intrinsics.areEqual(this.txnCount, p2PTxnInfo.txnCount) && Intrinsics.areEqual(this.errorMsg, p2PTxnInfo.errorMsg) && Intrinsics.areEqual(this.prn, p2PTxnInfo.prn) && Intrinsics.areEqual(this.pcc, p2PTxnInfo.pcc) && Intrinsics.areEqual(this.payMode, p2PTxnInfo.payMode) && Intrinsics.areEqual(this.respCode, p2PTxnInfo.respCode);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getPcc() {
        return this.pcc;
    }

    public final void g(String str) {
        this.txnAmount = str;
    }

    public final void h(String str) {
        this.txnCount = str;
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
        String str8 = this.txnStatus;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.txnCount;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.errorMsg;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.prn;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.pcc;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.payMode;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.respCode;
        return iHashCode13 + (str14 != null ? str14.hashCode() : 0);
    }

    public final void i(String str) {
        this.txnDate = str;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getTxnAmount() {
        return this.txnAmount;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getTxnCount() {
        return this.txnCount;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getTxnId() {
        return this.txnId;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getTxnStatus() {
        return this.txnStatus;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getWalletSystemTxnId() {
        return this.walletSystemTxnId;
    }

    public String toString() {
        return "P2PTxnInfo(mId=" + this.mId + ", orderId=" + this.orderId + ", merchantCategory=" + this.merchantCategory + ", txnId=" + this.txnId + ", walletSystemTxnId=" + this.walletSystemTxnId + ", txnDate=" + this.txnDate + ", txnAmount=" + this.txnAmount + ", txnStatus=" + this.txnStatus + ", txnCount=" + this.txnCount + ", errorMsg=" + this.errorMsg + ", prn=" + this.prn + ", pcc=" + this.pcc + ", payMode=" + this.payMode + ", respCode=" + this.respCode + ")";
    }

    public /* synthetic */ P2PTxnInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str11, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str12, (i10 & 4096) != 0 ? null : str13, (i10 & 8192) != 0 ? null : str14);
    }

    public final void a(String str) {
        this.errorMsg = str;
    }

    public final void b(String str) {
        this.merchantCategory = str;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getMerchantCategory() {
        return this.merchantCategory;
    }

    public final void d(String str) {
        this.payMode = str;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getPayMode() {
        return this.payMode;
    }

    public final void f(String str) {
        this.respCode = str;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getPrn() {
        return this.prn;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getRespCode() {
        return this.respCode;
    }

    public final long i() {
        String strValueOf = this.txnDate;
        if (strValueOf == null) {
            strValueOf = String.valueOf(System.currentTimeMillis());
        }
        return NUIvmoc.rjljd6i(strValueOf);
    }

    public final void j(String str) {
        this.txnStatus = str;
    }

    public P2PTxnInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        this.mId = str;
        this.orderId = str2;
        this.merchantCategory = str3;
        this.txnId = str4;
        this.walletSystemTxnId = str5;
        this.txnDate = str6;
        this.txnAmount = str7;
        this.txnStatus = str8;
        this.txnCount = str9;
        this.errorMsg = str10;
        this.prn = str11;
        this.pcc = str12;
        this.payMode = str13;
        this.respCode = str14;
    }
}
