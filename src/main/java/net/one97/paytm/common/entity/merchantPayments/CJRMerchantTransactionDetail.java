package net.one97.paytm.common.entity.merchantPayments;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRMerchantTransactionDetail implements IJRDataModel {

    @SerializedName("count")
    public int count;

    @SerializedName("detail")
    public Detail detail;

    @SerializedName("errorMessage")
    public String errorMessage;

    @SerializedName(SDKConstants.GA_KEY_RESULT_CODE)
    public String resultCode;

    @SerializedName("status")
    public String status;

    /* JADX INFO: compiled from: Obfuscated */
    public static class Detail implements IJRDataModel {

        @SerializedName("comments")
        public String comments;

        @SerializedName("hybrid")
        public boolean hybrid;

        @SerializedName("merchantDisplayName")
        public String merchantDisplayName;

        @SerializedName("merchantLogo")
        public String merchantLogo;

        @SerializedName("orderId")
        public String orderId;

        @SerializedName(SFMiYa.COUNTLY_EVENT_KEY_TRANSACTION)
        public ArrayList<Transactions> transactions = new ArrayList<>();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Transactions implements IJRDataModel {

        @SerializedName(SFMiYa.AUTH_CODE_EXTRA)
        public String authCode;

        @SerializedName("bankAccountNo")
        public String bankAccountNo;

        @SerializedName(SFMiYa.INTENT_EXTRA_BANK_TXN_ID)
        public String bankTxnId;

        @SerializedName("commission")
        public String commission;

        @SerializedName("date")
        public String date;

        @SerializedName("extSerialNo")
        public String extSerialNo;

        @SerializedName("issuingBankName")
        public String issuingBankName;

        @SerializedName("maskedCardNo")
        public String maskedCardNo;

        @SerializedName(SDKConstants.PAY_METHOD)
        public String payMethod;

        @SerializedName("paymentUpdateTime")
        public String paymentUpdateTime;

        @SerializedName("rrn")
        public String rrn;

        @SerializedName("serviceTax")
        public String serviceTax;

        @SerializedName("status")
        public String status;

        @SerializedName("txnAmt")
        public String txnAmt;

        @SerializedName("txnType")
        public String txnType;
    }
}
