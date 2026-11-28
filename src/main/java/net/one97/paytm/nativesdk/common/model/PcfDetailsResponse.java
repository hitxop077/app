package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class PcfDetailsResponse extends BaseDataModel {

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private PcfBody body;

    @SerializedName(ScanNPayPaymentsConstants.HEAD)
    private Head head;

    /* JADX INFO: compiled from: Obfuscated */
    public static class ConsultDetail extends BaseDataModel {

        @SerializedName("baseTransactionAmount")
        private AccountBalance baseTransactionAmount;

        @SerializedName("convenienceCharges")
        private AccountBalance convenienceCharges;

        @SerializedName("convenienceFeeText")
        private String convenienceFeeText;

        @SerializedName("displayText")
        private String displayText;

        @SerializedName("feeAmount")
        private AccountBalance feeAmount;

        @SerializedName(SDKConstants.PAY_METHOD)
        private String payMethod;

        @SerializedName("payModeSubTypeConsultDetails")
        private List<PayModeSubTypeConsultDetail> payModeSubTypeConsultDetails = new ArrayList();

        @SerializedName("platformCharges")
        private AccountBalance platformCharges;

        @SerializedName("platformFeeText")
        private String platformFeeText;

        @SerializedName("taxAmount")
        private AccountBalance taxAmount;

        @SerializedName("text")
        private String text;

        @SerializedName("totalConvenienceCharges")
        private AccountBalance totalConvenienceCharges;

        @SerializedName("totalTransactionAmount")
        private AccountBalance totalTransactionAmount;

        public AccountBalance getBaseTransactionAmount() {
            return this.baseTransactionAmount;
        }

        public AccountBalance getConvenienceCharges() {
            return this.convenienceCharges;
        }

        public String getConvenienceFeeText() {
            return this.convenienceFeeText;
        }

        public String getDisplayText() {
            return this.displayText;
        }

        public List<PayModeSubTypeConsultDetail> getPayModeSubTypeConsultDetails() {
            return this.payModeSubTypeConsultDetails;
        }

        public AccountBalance getPlatformCharges() {
            return this.platformCharges;
        }

        public String getPlatformFeeText() {
            return this.platformFeeText;
        }

        public AccountBalance getTaxAmount() {
            return this.taxAmount;
        }

        public String getText() {
            return this.text;
        }

        public AccountBalance getTotalConvenienceCharges() {
            return this.totalConvenienceCharges;
        }

        public AccountBalance getTotalTransactionAmount() {
            return this.totalTransactionAmount;
        }

        public void setBaseTransactionAmount(AccountBalance accountBalance) {
            this.baseTransactionAmount = accountBalance;
        }

        public void setConvenienceCharges(AccountBalance accountBalance) {
            this.convenienceCharges = accountBalance;
        }

        public void setConvenienceFeeText(String str) {
            this.convenienceFeeText = str;
        }

        public void setDisplayText(String str) {
            this.displayText = str;
        }

        public void setPayModeSubTypeConsultDetails(List<PayModeSubTypeConsultDetail> list) {
            this.payModeSubTypeConsultDetails = list;
        }

        public void setPlatformCharges(AccountBalance accountBalance) {
            this.platformCharges = accountBalance;
        }

        public void setPlatformFeeText(String str) {
            this.platformFeeText = str;
        }

        public void setTaxAmount(AccountBalance accountBalance) {
            this.taxAmount = accountBalance;
        }

        public void setText(String str) {
            this.text = str;
        }

        public void setTotalConvenienceCharges(AccountBalance accountBalance) {
            this.totalConvenienceCharges = accountBalance;
        }

        public void setTotalTransactionAmount(AccountBalance accountBalance) {
            this.totalTransactionAmount = accountBalance;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class PcfBody extends BaseDataModel {

        @SerializedName("consultDetails")
        private Map<String, ConsultDetail> consultDetails;

        @SerializedName(SDKConstants.GA_KEY_RESULT_INFO)
        private ResultInfo resultInfo;

        public Map<String, ConsultDetail> getConsultDetails() {
            return this.consultDetails;
        }

        public ResultInfo getResultInfo() {
            return this.resultInfo;
        }

        public void setConsultDetails(Map<String, ConsultDetail> map) {
            this.consultDetails = map;
        }

        public void setResultInfo(ResultInfo resultInfo) {
            this.resultInfo = resultInfo;
        }
    }

    public PcfBody getBody() {
        return this.body;
    }

    public Head getHead() {
        return this.head;
    }

    public void setBody(PcfBody pcfBody) {
        this.body = pcfBody;
    }

    public void setHead(Head head) {
        this.head = head;
    }
}
