package net.one97.paytm.common.entity.merchantPayments;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRMerchantpaymentTransaction implements IJRDataModel {

    @SerializedName("count")
    public int count;

    @SerializedName("errorMessage")
    public String errorMessage;

    @SerializedName(SDKConstants.GA_KEY_RESULT_CODE)
    public String resultCode;

    @SerializedName("status")
    public String status;

    @SerializedName("transactionInfo")
    public TransactionInfo transactionInfo;

    /* JADX INFO: compiled from: Obfuscated */
    public static class PageInfo implements IJRDataModel {

        @SerializedName("currentPage")
        public int currentPage;

        @SerializedName("currentSize")
        public int currentSize;

        @SerializedName("totalPage")
        public int totalPage;

        @SerializedName("totalSize")
        public int totalSize;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Transaction implements IJRDataModel {

        @SerializedName("merchantDisplayName")
        public String merchantDisplayName;

        @SerializedName("merchantLogo")
        public String merchantLogo;

        @SerializedName("orderId")
        public String orderId;

        @SerializedName("txnAmt")
        public String txnAmt;

        @SerializedName("txnDate")
        public String txnDate;

        @SerializedName("txnId")
        public String txnId;

        @SerializedName("txnStatus")
        public String txnStatus;

        @SerializedName("txnType")
        public String txnType;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class TransactionHeader extends Transaction {

        @SerializedName("txnDate")
        public String txnDate;

        public TransactionHeader(String str) {
            this.txnDate = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class TransactionInfo implements IJRDataModel {

        @SerializedName("pageInfo")
        public PageInfo pageInfo;

        @SerializedName(SFMiYa.COUNTLY_EVENT_KEY_TRANSACTION)
        public ArrayList<Transaction> transactions = new ArrayList<>();
    }
}
