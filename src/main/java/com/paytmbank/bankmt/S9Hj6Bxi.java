package com.paytmbank.bankmt;

import com.google.gson.annotations.SerializedName;
import easypay.manager.Constants;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u0000 32\u00060\u0001j\u0002`\u0002:\u00014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R$\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR$\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\r\u0010\t\"\u0004\b\u0012\u0010\u000bR$\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0007\u001a\u0004\b\u0015\u0010\t\"\u0004\b\u0016\u0010\u000bR$\u0010\u001d\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0006\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u001f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0007\u001a\u0004\b\u0011\u0010\t\"\u0004\b\u001e\u0010\u000bR$\u0010&\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b\u0014\u0010#\"\u0004\b$\u0010%R$\u0010*\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0007\u001a\u0004\b(\u0010\t\"\u0004\b)\u0010\u000bR$\u0010.\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0007\u001a\u0004\b,\u0010\t\"\u0004\b-\u0010\u000bR$\u00102\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010\u0007\u001a\u0004\b0\u0010\t\"\u0004\b1\u0010\u000b¨\u00065"}, d2 = {"Lcom/paytmbank/bankmt/S9Hj6Bxi;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytmbank/bankmt/libalias/MTIJRDataModel;", "<init>", "()V", "", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "Ljava/lang/String;", "getSignature", "()Ljava/lang/String;", "setSignature", "(Ljava/lang/String;)V", "signature", "b", "f", "setTxnId", "txnId", "c", "setOrderId", "orderId", "d", "e", "setTxnAmount", "txnAmount", "Lcom/paytmbank/bankmt/D4KLUvX;", "Lcom/paytmbank/bankmt/D4KLUvX;", "()Lcom/paytmbank/bankmt/D4KLUvX;", "setMerchantInfo", "(Lcom/paytmbank/bankmt/D4KLUvX;)V", "merchantInfo", "setPrn", ScanNPayPaymentsConstants.KEY_PRN, "Lcom/paytmbank/bankmt/IWF8xU2q;", "g", "Lcom/paytmbank/bankmt/IWF8xU2q;", "()Lcom/paytmbank/bankmt/IWF8xU2q;", "setResultInfo", "(Lcom/paytmbank/bankmt/IWF8xU2q;)V", SDKConstants.GA_KEY_RESULT_INFO, "h", "getPaymentMode", "setPaymentMode", "paymentMode", "i", "getBankName", "setBankName", Constants.EVENTS_BANK_NAME, "j", "getCustId", "setCustId", "custId", "k", "MY3jR", "bankmoneytransfer_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class S9Hj6Bxi implements IJRDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("signature")
    private String signature;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @SerializedName("txnId")
    private String txnId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("orderId")
    private String orderId;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("txnAmount")
    private String txnAmount;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("merchantInfo")
    private D4KLUvX merchantInfo;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName(ScanNPayPaymentsConstants.KEY_PRN)
    private String prn;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @SerializedName(SDKConstants.GA_KEY_RESULT_INFO)
    private IWF8xU2q resultInfo;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @SerializedName("paymentMode")
    private String paymentMode;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @SerializedName(Constants.EVENTS_BANK_NAME)
    private String bankName;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @SerializedName("custId")
    private String custId;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final D4KLUvX getMerchantInfo() {
        return this.merchantInfo;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getPrn() {
        return this.prn;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final IWF8xU2q getResultInfo() {
        return this.resultInfo;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTxnAmount() {
        return this.txnAmount;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getTxnId() {
        return this.txnId;
    }
}
