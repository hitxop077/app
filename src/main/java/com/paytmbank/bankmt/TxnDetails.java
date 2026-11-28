package com.paytmbank.bankmt;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: renamed from: com.paytmbank.bankmt.O5Z56VT6, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b(\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0004R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0013\u0010\u0004R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0017\u0010\u0004R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001b\u0010\u0004R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0014\u001a\u0004\b\u001e\u0010\u0004R\u001c\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u0014\u001a\u0004\b!\u0010\u0004R$\u0010&\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0014\u001a\u0004\b$\u0010\u0004\"\u0004\b\u0010\u0010%R\u001c\u0010'\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u0014\u001a\u0004\b#\u0010\u0004R\u001c\u0010(\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010\u0014\u001a\u0004\b\u000e\u0010\u0004R\u001a\u0010*\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010\u0014\u001a\u0004\b\u0019\u0010\u0004R$\u0010.\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0014\u001a\u0004\b,\u0010\u0004\"\u0004\b-\u0010%R$\u00101\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010\u0014\u001a\u0004\b\u001d\u0010\u0004\"\u0004\b0\u0010%R$\u00105\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u0010\u0014\u001a\u0004\b3\u0010\u0004\"\u0004\b4\u0010%R$\u0010<\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b \u00109\"\u0004\b:\u0010;¨\u0006="}, d2 = {"Lcom/paytmbank/bankmt/O5Z56VT6;", "Lcom/paytmbank/bankmt/Mxizm49z;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "", "b", "Ljava/lang/Double;", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "()Ljava/lang/Double;", "amount", "c", "Ljava/lang/String;", "getEmiSubtext", "emiSubtext", "d", "mccCode", "e", "orderId", "f", "pcfSubtext", "g", "getPrn", ScanNPayPaymentsConstants.KEY_PRN, "h", "j", "txnId", "i", "k", "(Ljava/lang/String;)V", "txnStatus", "txnCount", "mId", "l", "payMode", p497q7.SFMiYa.CHANNELS_MERCHANT_TYPE, "getTxnDate", "setTxnDate", "txnDate", "n", "setRespCode", "respCode", "o", "getRespMSG", "setRespMSG", "respMSG", "", "p", "Ljava/lang/Long;", "()Ljava/lang/Long;", "setRespTimstamp", "(Ljava/lang/Long;)V", "respTimstamp", "bankmoneytransfer_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TxnDetails extends Mxizm49z {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName(SDKConstants.AI_TXN_AMOUNT)
    private final Double amount;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("EMISUBTEXT")
    private final String emiSubtext;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("MCCCODE")
    private final String mccCode;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("ORDERID")
    private final String orderId;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("PCFSUBTEXT")
    private final String pcfSubtext;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("PRN")
    private final String prn;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName(SDKConstants.TXN_ID)
    private final String txnId;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("STATUS")
    private String txnStatus;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("CURRENTTXNCOUNT")
    private final String txnCount;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("MID")
    private final String mId;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("PAYMENTMODE")
    private final String payMode;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("TXNDATE")
    private String txnDate;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName(SDKConstants.GA_RESPCODE)
    private String respCode;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName(SDKConstants.RESPMSG)
    private String respMSG;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("RESPONSETIMESTAMP")
    private Long respTimstamp;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Double getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getMId() {
        return this.mId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getMccCode() {
        return this.mccCode;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getPayMode() {
        return this.payMode;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TxnDetails)) {
            return false;
        }
        TxnDetails txnDetails = (TxnDetails) other;
        return Intrinsics.areEqual((Object) this.amount, (Object) txnDetails.amount) && Intrinsics.areEqual(this.emiSubtext, txnDetails.emiSubtext) && Intrinsics.areEqual(this.mccCode, txnDetails.mccCode) && Intrinsics.areEqual(this.orderId, txnDetails.orderId) && Intrinsics.areEqual(this.pcfSubtext, txnDetails.pcfSubtext) && Intrinsics.areEqual(this.prn, txnDetails.prn) && Intrinsics.areEqual(this.txnId, txnDetails.txnId) && Intrinsics.areEqual(this.txnStatus, txnDetails.txnStatus) && Intrinsics.areEqual(this.txnCount, txnDetails.txnCount) && Intrinsics.areEqual(this.mId, txnDetails.mId) && Intrinsics.areEqual(this.payMode, txnDetails.payMode) && Intrinsics.areEqual(this.txnDate, txnDetails.txnDate) && Intrinsics.areEqual(this.respCode, txnDetails.respCode) && Intrinsics.areEqual(this.respMSG, txnDetails.respMSG) && Intrinsics.areEqual(this.respTimstamp, txnDetails.respTimstamp);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getPcfSubtext() {
        return this.pcfSubtext;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getRespCode() {
        return this.respCode;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Long getRespTimstamp() {
        return this.respTimstamp;
    }

    public int hashCode() {
        Double d10 = this.amount;
        int iHashCode = (d10 == null ? 0 : d10.hashCode()) * 31;
        String str = this.emiSubtext;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.mccCode;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.orderId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.pcfSubtext;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.prn;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.txnId;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.txnStatus;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.txnCount;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.mId;
        int iHashCode10 = (((iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31) + this.payMode.hashCode()) * 31;
        String str10 = this.txnDate;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.respCode;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.respMSG;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Long l10 = this.respTimstamp;
        return iHashCode13 + (l10 != null ? l10.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getTxnCount() {
        return this.txnCount;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getTxnId() {
        return this.txnId;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getTxnStatus() {
        return this.txnStatus;
    }

    public String toString() {
        return "TxnDetails(amount=" + this.amount + ", emiSubtext=" + this.emiSubtext + ", mccCode=" + this.mccCode + ", orderId=" + this.orderId + ", pcfSubtext=" + this.pcfSubtext + ", prn=" + this.prn + ", txnId=" + this.txnId + ", txnStatus=" + this.txnStatus + ", txnCount=" + this.txnCount + ", mId=" + this.mId + ", payMode=" + this.payMode + ", txnDate=" + this.txnDate + ", respCode=" + this.respCode + ", respMSG=" + this.respMSG + ", respTimstamp=" + this.respTimstamp + ")";
    }

    public final void a(String str) {
        this.txnStatus = str;
    }
}
