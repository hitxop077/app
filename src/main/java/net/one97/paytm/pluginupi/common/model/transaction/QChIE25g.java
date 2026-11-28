package net.one97.paytm.pluginupi.common.model.transaction;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class QChIE25g extends net.one97.paytm.pluginupi.common.model.SFMiYa {

    @SerializedName("amount")
    private String amount;

    @SerializedName("collectInitiationTimeStamp")
    private String collectInitiationTimeStamp;

    @SerializedName("date")
    private String date;

    @SerializedName("direction")
    private String direction;

    @SerializedName("expireAfter")
    private String expireAfter;

    @SerializedName("extraInfo")
    private ZKBAd extraInfo;

    @SerializedName("firstDebitAmount")
    private String firstDebitAmount;

    @SerializedName("impInfo_alt")
    private String impInfo;

    @SerializedName("isAmountLimit")
    private String isAmountLimit;

    @SerializedName("isIpoTxn")
    private String isIpoTxn;

    @SerializedName("isReservePayTxn")
    private String isReservePay;

    @SerializedName("isSebiVerified")
    private String isSebiVerified;

    @SerializedName("isVerifiedMerchant")
    private boolean isVerifiedMerchant;

    @SerializedName("logoUrl")
    private String logoUrl;

    @SerializedName(SDKConstants.SEQUENCE_NUMBER)
    private String mSeqNo;

    @SerializedName("upiTranlogId")
    private String mUpiTranlogId;

    @SerializedName("mandateDetails")
    private UjGBKKw mandateDetails;

    @SerializedName("mandateFeatureType")
    private String mandateFeatureType;

    @SerializedName(alternate = {"payeeMcc"}, value = "mcc")
    private String mcc;

    @SerializedName("narration")
    private String narration;

    @SerializedName("note")
    private String note;

    @SerializedName("payeeId")
    private String payeeId;

    @SerializedName("payeeIdType")
    private String payeeIdType;

    @SerializedName("payeeMobileNo")
    private String payeeMobileNo;

    @SerializedName("payeeName")
    private String payeeName;

    @SerializedName("payeeVa")
    private String payeeVa;

    @SerializedName("payerDefaultAccRefId")
    private String payerDefaultAccRefId;

    @SerializedName("payerMobileNo")
    private String payerMobileNo;

    @SerializedName("payerName")
    private String payerName;

    @SerializedName("payerPspName")
    private String payerPspName;

    @SerializedName("payerVa")
    private String payerVa;

    @SerializedName("purpose")
    private String purpose;

    @SerializedName("refCategory")
    private String refCategory;

    @SerializedName("refUrl")
    private String refUrl;

    @SerializedName(p497q7.SFMiYa.RELATIONSHIP)
    private String relationship;

    @SerializedName("sebiVerifiedLogoUrl")
    private String sebiVerifiedLogoUrl;

    @SerializedName("txnId")
    private String txnId;

    @SerializedName("type")
    private String type;

    public String getAmount() {
        return this.amount;
    }

    public String getCollectInitiationTimeStamp() {
        return this.collectInitiationTimeStamp;
    }

    public String getDate() {
        return this.date;
    }

    public String getDirection() {
        return this.direction;
    }

    public String getExpireAfter() {
        return this.expireAfter;
    }

    public ZKBAd getExtraInfo() {
        return this.extraInfo;
    }

    public String getFirstDebitAmount() {
        return this.firstDebitAmount;
    }

    public String getImpInfo() {
        return this.impInfo;
    }

    public String getIsAmountLimit() {
        return this.isAmountLimit;
    }

    public String getIsIpoTxn() {
        return this.isIpoTxn;
    }

    public String getIsReservePay() {
        return this.isReservePay;
    }

    public String getIsSebiVerified() {
        return this.isSebiVerified;
    }

    public String getLogoUrl() {
        return this.logoUrl;
    }

    public UjGBKKw getMandateDetails() {
        return this.mandateDetails;
    }

    public String getMandateFeatureType() {
        return this.mandateFeatureType;
    }

    public String getMcc() {
        return this.mcc;
    }

    public String getNarration() {
        return this.narration;
    }

    public String getNote() {
        return this.note;
    }

    public String getPayeeId() {
        return this.payeeId;
    }

    public String getPayeeIdType() {
        return this.payeeIdType;
    }

    public String getPayeeMobileNo() {
        return this.payeeMobileNo;
    }

    public String getPayeeName() {
        return this.payeeName;
    }

    public String getPayeeVa() {
        return this.payeeVa;
    }

    public String getPayerDefaultAccRefId() {
        return this.payerDefaultAccRefId;
    }

    public String getPayerMobileNo() {
        return this.payerMobileNo;
    }

    public String getPayerName() {
        return this.payerName;
    }

    public String getPayerPspName() {
        return this.payerPspName;
    }

    public String getPayerVa() {
        return this.payerVa;
    }

    public String getPurpose() {
        return this.purpose;
    }

    public String getRefCategory() {
        return this.refCategory;
    }

    public String getRefUrl() {
        return this.refUrl;
    }

    public String getRelationship() {
        return this.relationship;
    }

    public String getSebiVerifiedLogoUrl() {
        return this.sebiVerifiedLogoUrl;
    }

    public String getSeqNo() {
        return this.mSeqNo;
    }

    public String getTxnId() {
        return this.txnId;
    }

    public String getType() {
        return this.type;
    }

    public String getUpiTranlogId() {
        return this.mUpiTranlogId;
    }

    public String getmUpiTranlogId() {
        return this.mUpiTranlogId;
    }

    public boolean isVerifiedMerchant() {
        return this.isVerifiedMerchant;
    }

    public void setAmount(String str) {
        this.amount = str;
    }

    public void setDate(String str) {
        this.date = str;
    }

    public void setDirection(String str) {
        this.direction = str;
    }

    public void setExpireAfter(String str) {
        this.expireAfter = str;
    }

    public void setExtraInfo(ZKBAd zKBAd) {
        this.extraInfo = zKBAd;
    }

    public void setFirstDebitAmount(String str) {
        this.firstDebitAmount = str;
    }

    public void setImpInfo(String str) {
        this.impInfo = str;
    }

    public void setIsAmountLimit(String str) {
        this.isAmountLimit = str;
    }

    public void setIsIpoTxn(String str) {
        this.isIpoTxn = str;
    }

    public void setIsReservePay(String str) {
        this.isReservePay = str;
    }

    public void setLogoUrl(String str) {
        this.logoUrl = str;
    }

    public void setMandateDetails(UjGBKKw ujGBKKw) {
        this.mandateDetails = ujGBKKw;
    }

    public void setMandateFeatureType(String str) {
        this.mandateFeatureType = str;
    }

    public void setMcc(String str) {
        this.mcc = str;
    }

    public void setNarration(String str) {
        this.narration = str;
    }

    public void setNote(String str) {
        this.note = str;
    }

    public void setPayeeId(String str) {
        this.payeeId = str;
    }

    public void setPayeeIdType(String str) {
        this.payeeIdType = str;
    }

    public void setPayeeMobileNo(String str) {
        this.payeeMobileNo = str;
    }

    public void setPayeeName(String str) {
        this.payeeName = str;
    }

    public void setPayeeVa(String str) {
        this.payeeVa = str;
    }

    public void setPayerMobileNo(String str) {
        this.payerMobileNo = str;
    }

    public void setPayerName(String str) {
        this.payerName = str;
    }

    public void setPayerVa(String str) {
        this.payerVa = str;
    }

    public void setPurpose(String str) {
        this.purpose = str;
    }

    public void setRefCategory(String str) {
        this.refCategory = str;
    }

    public void setRefUrl(String str) {
        this.refUrl = str;
    }

    public void setRelationship(String str) {
        this.relationship = str;
    }

    public void setTxnId(String str) {
        this.txnId = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setmSeqNo(String str) {
        this.mSeqNo = str;
    }

    public void setmUpiTranlogId(String str) {
        this.mUpiTranlogId = str;
    }
}
