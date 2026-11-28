package net.one97.paytm.nativesdk.common.model;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.one97.paytm.nativesdk.common.model.applyOffer.OfferDetails;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.Tenure;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class ApplyPromoRequest extends BaseDataModel {

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private Body body;

    @SerializedName(ScanNPayPaymentsConstants.HEAD)
    private Head head;

    /* JADX INFO: compiled from: Obfuscated */
    public static class Body implements Serializable {
        private Boolean amountBasedBankOffer;
        private Boolean amountBasedSubvention;
        private Object cartDetails;
        private String custId;
        private Object items;
        private String mid;
        private OfferDetails offerDetails;
        private String orderId;
        private PaymentDetails paymentDetails;
        private String paytmUserId;
        private JsonObject promoContext;
        private Object promocode;

        public Object getCartDetails() {
            return this.cartDetails;
        }

        public String getCustId() {
            return this.custId;
        }

        public Object getItems() {
            return this.items;
        }

        public String getMid() {
            return this.mid;
        }

        public OfferDetails getOfferDetails() {
            return this.offerDetails;
        }

        public String getOrderId() {
            return this.orderId;
        }

        public PaymentDetails getPaymentDetails() {
            return this.paymentDetails;
        }

        public String getPaytmUserId() {
            return this.paytmUserId;
        }

        public JsonObject getPromoContext() {
            return this.promoContext;
        }

        public Object getPromocode() {
            return this.promocode;
        }

        public Boolean isAmountBasedBankOffer() {
            return this.amountBasedBankOffer;
        }

        public Boolean isAmountBasedSubvention() {
            return this.amountBasedSubvention;
        }

        public void setAmountBasedBankOffer(boolean z10) {
            this.amountBasedBankOffer = Boolean.valueOf(z10);
        }

        public void setAmountBasedSubvention(boolean z10) {
            this.amountBasedSubvention = Boolean.valueOf(z10);
        }

        public void setCartDetails(Object obj) {
            this.cartDetails = obj;
        }

        public void setCustId(String str) {
            this.custId = str;
        }

        public void setItems(Object obj) {
            this.items = obj;
        }

        public void setMid(String str) {
            this.mid = str;
        }

        public void setOfferDetails(OfferDetails offerDetails) {
            this.offerDetails = offerDetails;
        }

        public void setOrderId(String str) {
            this.orderId = str;
        }

        public void setPaymentDetails(PaymentDetails paymentDetails) {
            this.paymentDetails = paymentDetails;
        }

        public void setPaytmUserId(String str) {
            this.paytmUserId = str;
        }

        public void setPromoContext(JsonObject jsonObject) {
            this.promoContext = jsonObject;
        }

        public void setPromocode(Object obj) {
            this.promocode = obj;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Head implements Serializable {
        private String channelId;
        private String requestId;
        private String requestTimestamp;
        private String token;
        private String tokenType;
        private String version;

        public String getChannelId() {
            return this.channelId;
        }

        public String getRequestId() {
            return this.requestId;
        }

        public String getRequestTimestamp() {
            return this.requestTimestamp;
        }

        public String getToken() {
            return this.token;
        }

        public String getTokenType() {
            return this.tokenType;
        }

        public String getVersion() {
            return this.version;
        }

        public void setChannelId(String str) {
            this.channelId = str;
        }

        public void setRequestId(String str) {
            this.requestId = str;
        }

        public void setRequestTimestamp(String str) {
            this.requestTimestamp = str;
        }

        public void setToken(String str) {
            this.token = str;
        }

        public void setTokenType(String str) {
            this.tokenType = str;
        }

        public void setVersion(String str) {
            this.version = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class PaymentDetails implements Serializable {

        @SerializedName("orderAmount")
        private double orderAmount;

        @SerializedName("paymentOptions")
        private ArrayList<PaymentOption> paymentOptions;

        public PaymentDetails(double d10, List<PaymentOption> list) {
            this.orderAmount = d10;
            ArrayList<PaymentOption> arrayList = new ArrayList<>();
            this.paymentOptions = arrayList;
            arrayList.addAll(list);
        }

        public double getOrderAmount() {
            return this.orderAmount;
        }

        public ArrayList<PaymentOption> getPaymentOptions() {
            return this.paymentOptions;
        }

        public void setOrderAmount(double d10) {
            this.orderAmount = d10;
        }

        public void setPaymentOptions(ArrayList<PaymentOption> arrayList) {
            this.paymentOptions = arrayList;
        }
    }

    public Body getBody() {
        return this.body;
    }

    public Head getHead() {
        return this.head;
    }

    public void setBody(Body body) {
        this.body = body;
    }

    public void setHead(Head head) {
        this.head = head;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class PaymentOption implements Serializable {
        private boolean applyBankOffer;
        private boolean applySubvention;
        private String bankCode;
        private String bin;

        @SerializedName("boEligibleAmount")
        private Double boEligibleAmount;
        private String cardHash;
        private String cardNo;
        private double convFee;
        private String issuingBank;
        private String issuingNetworkCode;
        private String payMethod;
        private double platformFee;
        private String savedCardId;

        @SerializedName("subventionAmount")
        private Double subventionAmount;
        private List<Tenure> tenure;
        private String transactionAmount;
        private String vpa;

        public String getBankCode() {
            return this.bankCode;
        }

        public String getBin() {
            return this.bin;
        }

        public Double getBoEligibleAmount() {
            return this.boEligibleAmount;
        }

        public String getCardHash() {
            return this.cardHash;
        }

        public String getCardNo() {
            return this.cardNo;
        }

        public double getConvFee() {
            return this.convFee;
        }

        public String getIssuingBank() {
            return this.issuingBank;
        }

        public String getIssuingNetworkCode() {
            return this.issuingNetworkCode;
        }

        public String getPayMethod() {
            return this.payMethod;
        }

        public double getPlatformFee() {
            return this.platformFee;
        }

        public String getSavedCardId() {
            return this.savedCardId;
        }

        public Double getSubventionAmount() {
            return this.subventionAmount;
        }

        public List<Tenure> getTenure() {
            return this.tenure;
        }

        public String getTransactionAmount() {
            return this.transactionAmount;
        }

        public String getVpa() {
            return this.vpa;
        }

        public boolean isApplyBankOffer() {
            return this.applyBankOffer;
        }

        public boolean isApplySubvention() {
            return this.applySubvention;
        }

        public void setApplyBankOffer(boolean z10) {
            this.applyBankOffer = z10;
        }

        public void setApplySubvention(boolean z10) {
            this.applySubvention = z10;
        }

        public void setBankCode(String str) {
            this.bankCode = str;
        }

        public void setBin(String str) {
            this.bin = str;
        }

        public void setBoEligibleAmount(Double d10) {
            this.boEligibleAmount = d10;
        }

        public void setCardHash(String str) {
            this.cardHash = str;
        }

        public void setCardNo(String str) {
            this.cardNo = str;
        }

        public void setConvFee(double d10) {
            this.convFee = d10;
        }

        public void setIssuingBank(String str) {
            this.issuingBank = str;
        }

        public void setIssuingNetworkCode(String str) {
            this.issuingNetworkCode = str;
        }

        public void setPayMethod(String str) {
            this.payMethod = str;
        }

        public void setPlatformFee(double d10) {
            this.platformFee = d10;
        }

        public void setSavedCardId(String str) {
            this.savedCardId = str;
        }

        public void setSubventionAmount(Double d10) {
            this.subventionAmount = d10;
        }

        public void setTenure(Tenure... tenureArr) {
            if (this.tenure == null) {
                this.tenure = new ArrayList();
            }
            this.tenure.clear();
            this.tenure.addAll(Arrays.asList(tenureArr));
        }

        public void setTransactionAmount(String str) {
            this.transactionAmount = str;
        }

        public void setVpa(String str) {
            this.vpa = str;
        }

        public void setTenure(List<Tenure> list) {
            this.tenure = list;
        }
    }
}
