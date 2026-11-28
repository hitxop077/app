package net.one97.paytm.nativesdk.transcation;

import com.google.gson.Gson;
import java.io.Serializable;
import java.util.HashMap;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.Utils.CardData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class PaymentInstrument implements Serializable {
    private static final long serialVersionUID = 1;
    private boolean addNewCardFlow;
    private String authToken;
    private String bankCode;
    private CardData cardDetails;
    private String cardType;
    private String gaFlowType;
    private String gaPaymentMethod;
    private String gaPaymentMode;
    private String gaVisaPaymentMode;
    private boolean isSingleClickTransaction;
    private boolean isTwoFaRequired;
    private String lastFourDigit;
    private HashMap<String, String> mPGParams;
    private String mPGUrlToHit;
    private String mid;
    private String oneClickInfo;
    private String orderId;
    private String passCodeToken;
    private String payType;
    private String payerCmid;
    private boolean putInLastUsed;
    private String requestBody;
    private String riskExtendInfo;
    private long transactionStartTime;

    public PaymentInstrument(String str, String str2, String str3, HashMap<String, String> map) {
        this.mid = str;
        this.orderId = str2;
        this.mPGParams = map;
        this.mPGUrlToHit = str3;
        if (map == null || !map.containsKey(SDKConstants.KEY_PAYER_CMID)) {
            return;
        }
        this.payerCmid = map.get(SDKConstants.KEY_PAYER_CMID);
    }

    public String getAuthToken() {
        return this.authToken;
    }

    public String getBankCode() {
        return this.bankCode;
    }

    public CardData getCardDetails() {
        return this.cardDetails;
    }

    public String getCardType() {
        return this.cardType;
    }

    public String getGaFlowType() {
        return this.gaFlowType;
    }

    public String getGaPaymentMethod() {
        return this.gaPaymentMethod;
    }

    public String getGaPaymentMode() {
        return this.gaPaymentMode;
    }

    public String getGaVisaPaymentMode() {
        return this.gaVisaPaymentMode;
    }

    public String getLastFourDigit() {
        return this.lastFourDigit;
    }

    public String getMid() {
        return this.mid;
    }

    public String getOneClickInfo() {
        return this.oneClickInfo;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public String getPassCodeToken() {
        return this.passCodeToken;
    }

    public String getPayType() {
        return this.payType;
    }

    public String getPayerCmid() {
        return this.payerCmid;
    }

    public String getRequestBody() {
        String str = this.requestBody;
        return str == null ? new Gson().toJson(this.mPGParams) : str;
    }

    public String getRiskExtendInfo() {
        return this.riskExtendInfo;
    }

    public long getTransactionStartTime() {
        return this.transactionStartTime;
    }

    public HashMap<String, String> getmPGParams() {
        return this.mPGParams;
    }

    public String getmPGUrlToHit() {
        return this.mPGUrlToHit;
    }

    public boolean isAddNewCardFlow() {
        return this.addNewCardFlow;
    }

    public boolean isPutInLastUsed() {
        return this.putInLastUsed;
    }

    public boolean isSingleClickTransaction() {
        return this.isSingleClickTransaction;
    }

    public boolean isTwoFaRequired() {
        return this.isTwoFaRequired;
    }

    public void setAddNewCardFlow(boolean z10) {
        this.addNewCardFlow = z10;
    }

    public void setAuthToken(String str) {
        this.authToken = str;
    }

    public void setBankCode(String str) {
        this.bankCode = str;
    }

    public void setCardDetails(CardData cardData) {
        this.cardDetails = cardData;
    }

    public void setCardType(String str) {
        this.cardType = str;
    }

    public void setGaFlowType(String str) {
        this.gaFlowType = str;
    }

    public void setGaPaymentMethod(String str) {
        this.gaPaymentMethod = str;
    }

    public void setGaPaymentMode(String str) {
        this.gaPaymentMode = str;
    }

    public void setGaVisaPaymentMode(String str) {
        this.gaVisaPaymentMode = str;
    }

    public void setLastFourDigit(String str) {
        this.lastFourDigit = str;
    }

    public void setMid(String str) {
        this.mid = str;
    }

    public void setOneClickInfo(String str) {
        this.oneClickInfo = str;
    }

    public void setOrderId(String str) {
        this.orderId = str;
    }

    public void setPassCodeToken(String str) {
        this.passCodeToken = str;
    }

    public void setPayType(String str) {
        this.payType = str;
    }

    public void setPutInLastUsed(boolean z10) {
        this.putInLastUsed = z10;
    }

    public void setRequestBody(String str) {
        this.requestBody = str;
    }

    public void setRiskExtendInfo(String str) {
        this.riskExtendInfo = str;
    }

    public void setSingleClickTransaction(boolean z10) {
        this.isSingleClickTransaction = z10;
    }

    public void setTransactionStartTime(long j10) {
        this.transactionStartTime = j10;
    }

    public void setTwoFaRequired(boolean z10) {
        this.isTwoFaRequired = z10;
    }

    public void setmPGParams(HashMap<String, String> map) {
        this.mPGParams = map;
    }

    public void setmPGUrlToHit(String str) {
        this.mPGUrlToHit = str;
    }
}
