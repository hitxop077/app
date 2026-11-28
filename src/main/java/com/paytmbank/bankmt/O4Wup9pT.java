package com.paytmbank.bankmt;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005R$\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\b\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR$\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\b\u001a\u0004\b\u000b\u0010\n\"\u0004\b\u0012\u0010\fR$\u0010\u001b\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010#\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010+\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010.\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010\b\u001a\u0004\b-\u0010\n\"\u0004\b\u0007\u0010\fR$\u00100\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\b\u001a\u0004\b/\u0010\n\"\u0004\b'\u0010\fR$\u00102\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010\b\u001a\u0004\b1\u0010\n\"\u0004\b\u0011\u0010\fR$\u00105\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010\b\u001a\u0004\b3\u0010\n\"\u0004\b4\u0010\fR$\u00108\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b6\u0010\b\u001a\u0004\b%\u0010\n\"\u0004\b7\u0010\fR$\u0010;\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010\b\u001a\u0004\b,\u0010\n\"\u0004\b:\u0010\fR$\u0010?\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b<\u0010\b\u001a\u0004\b=\u0010\n\"\u0004\b>\u0010\fR$\u0010B\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b@\u0010\b\u001a\u0004\b\u0011\u0010\n\"\u0004\bA\u0010\fR$\u0010F\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bC\u0010\b\u001a\u0004\bD\u0010\n\"\u0004\bE\u0010\fR$\u0010J\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bG\u0010\b\u001a\u0004\bH\u0010\n\"\u0004\bI\u0010\fR$\u0010M\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bK\u0010\b\u001a\u0004\b\u001d\u0010\n\"\u0004\bL\u0010\fR$\u0010P\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bN\u0010\b\u001a\u0004\b\u0007\u0010\n\"\u0004\bO\u0010\fR$\u0010S\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bQ\u0010\b\u001a\u0004\b\u0015\u0010\n\"\u0004\bR\u0010\fR$\u0010[\u001a\u0004\u0018\u00010T8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010Z¨\u0006\\"}, d2 = {"Lcom/paytmbank/bankmt/O4Wup9pT;", "Lcom/paytmbank/bankmt/Mxizm49z;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytmbank/bankmt/libalias/MTIJRDataModel;", "<init>", "()V", "", "b", "Ljava/lang/String;", "getTxnid", "()Ljava/lang/String;", "c", "(Ljava/lang/String;)V", "txnid", "getBANKTXNID", "setBANKTXNID", "bANKTXNID", "d", "setOrderid", "orderid", "Lcom/paytmbank/bankmt/SFMiYa;", "e", "Lcom/paytmbank/bankmt/SFMiYa;", "getExtendInfo", "()Lcom/paytmbank/bankmt/SFMiYa;", "setExtendInfo", "(Lcom/paytmbank/bankmt/SFMiYa;)V", "extendInfo", "Lcom/paytmbank/bankmt/IWF8xU2q;", "f", "Lcom/paytmbank/bankmt/IWF8xU2q;", "i", "()Lcom/paytmbank/bankmt/IWF8xU2q;", "setResultInfo", "(Lcom/paytmbank/bankmt/IWF8xU2q;)V", SDKConstants.GA_KEY_RESULT_INFO, "Lcom/paytmbank/bankmt/MkXy0K3;", "g", "Lcom/paytmbank/bankmt/MkXy0K3;", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "()Lcom/paytmbank/bankmt/MkXy0K3;", "setBankResultInfo", "(Lcom/paytmbank/bankmt/MkXy0K3;)V", "bankResultInfo", "h", "k", "txnamount", "j", "status", "getTxntype", "txntype", "getGATEWAYNAME", "setGATEWAYNAME", "gATEWAYNAME", "l", "setRespcode", "respcode", p497q7.SFMiYa.CHANNELS_MERCHANT_TYPE, "setRespmsg", "respmsg", "n", "getBANKNAME", "setBANKNAME", "bANKNAME", "o", "setPaymentmode", ScanNPayPaymentsConstants.PAYMENT_MODE, "p", "getREFUNDAMT", "setREFUNDAMT", "rEFUNDAMT", "q", "getTXNDATE", "setTXNDATE", "tXNDATE", "r", "setPrn", ScanNPayPaymentsConstants.KEY_PRN, "s", "setCurrentTxnCount", "currentTxnCount", "t", "setPcfAmount", "pcfAmount", "Lcom/paytmbank/bankmt/JQAVH;", "u", "Lcom/paytmbank/bankmt/JQAVH;", "getTipDetails", "()Lcom/paytmbank/bankmt/JQAVH;", "setTipDetails", "(Lcom/paytmbank/bankmt/JQAVH;)V", "tipDetails", "bankmoneytransfer_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class O4Wup9pT extends Mxizm49z implements IJRDataModel {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @SerializedName(SDKConstants.TXN_ID)
    private String txnid;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("BANKTXNID")
    private String bANKTXNID;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("ORDERID")
    private String orderid;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("extendInfo")
    private SFMiYa extendInfo;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName(SDKConstants.GA_KEY_RESULT_INFO)
    private IWF8xU2q resultInfo;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @SerializedName("bankResultInfo")
    private MkXy0K3 bankResultInfo;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @SerializedName(SDKConstants.AI_TXN_AMOUNT)
    private String txnamount;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @SerializedName("STATUS")
    private String status;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @SerializedName("TXNTYPE")
    private String txntype;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @SerializedName("GATEWAYNAME")
    private String gATEWAYNAME;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @SerializedName(SDKConstants.GA_RESPCODE)
    private String respcode;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @SerializedName(SDKConstants.RESPMSG)
    private String respmsg;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @SerializedName("BANKNAME")
    private String bANKNAME;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @SerializedName("PAYMENTMODE")
    private String paymentmode;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @SerializedName("REFUNDAMT")
    private String rEFUNDAMT;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @SerializedName("TXNDATE")
    private String tXNDATE;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @SerializedName("PRN")
    private String prn;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @SerializedName("currentTxnCount")
    private String currentTxnCount;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @SerializedName("chargeAmount")
    private String pcfAmount;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @SerializedName("tipDetails")
    private TipDetailsResponse tipDetails;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final MkXy0K3 getBankResultInfo() {
        return this.bankResultInfo;
    }

    public final void b(String str) {
        this.txnamount = str;
    }

    public final void c(String str) {
        this.txnid = str;
    }

    public final void d(String str) {
        this.txntype = str;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getPcfAmount() {
        return this.pcfAmount;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getPrn() {
        return this.prn;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getRespcode() {
        return this.respcode;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getRespmsg() {
        return this.respmsg;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final IWF8xU2q getResultInfo() {
        return this.resultInfo;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getTxnamount() {
        return this.txnamount;
    }

    public final void a(String str) {
        this.status = str;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCurrentTxnCount() {
        return this.currentTxnCount;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getOrderid() {
        return this.orderid;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getPaymentmode() {
        return this.paymentmode;
    }
}
