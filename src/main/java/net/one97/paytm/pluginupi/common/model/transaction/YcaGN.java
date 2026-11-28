package net.one97.paytm.pluginupi.common.model.transaction;

import com.google.gson.annotations.SerializedName;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class YcaGN extends net.one97.paytm.pluginupi.common.model.SFMiYa {

    @SerializedName("businessType")
    private String businessType;

    @SerializedName("detailNarration")
    private String detailNarration;

    @SerializedName("importantNote")
    private String importantNote;

    @SerializedName("logoUrl")
    private String logoUrl;

    @SerializedName("amount")
    private String mAmount;

    @SerializedName("bankCustCare")
    private String mBankCustCare;

    @SerializedName("cartUrl")
    private String mCartUrl;

    @SerializedName("category")
    private String mCategory;

    @SerializedName("date")
    private String mDate;

    @SerializedName("errCode")
    private String mErrCode;

    @SerializedName("errMessage")
    private String mErrMessage;

    @SerializedName("initiationType")
    private String mInitiationType;

    @SerializedName(SDKConstants.KEY_MERCHANT_ID)
    private String mMerchantId;

    @SerializedName("narration")
    private String mNarration;

    @SerializedName("narrationDirection")
    private String mNarrationDirection;

    @SerializedName("note")
    private String mNote;

    @SerializedName("orderId")
    private String mOrderId;

    @SerializedName("orgTxnId")
    private String mOrgTxnId;

    @SerializedName("payee")
    private QLaNltKD mPayee;

    @SerializedName("payer")
    private QLaNltKD mPayer;

    @SerializedName("refCategory")
    private String mRefCategory;

    @SerializedName("refUrl")
    private String mRefUrl;

    @SerializedName("rrn")
    private String mRrn;

    @SerializedName("status")
    private String mStatus;

    @SerializedName("txnId")
    private String mTxnId;

    @SerializedName("txnType")
    private String mTxnType;

    @SerializedName("updateDate")
    private String mUpdateDate;

    @SerializedName("mandateDetails")
    private MandateDetails mandateDetails;

    @SerializedName("merchantOrderId")
    private String merchantOrderId;

    @SerializedName("onUsMerchant")
    private boolean onUsMerchant;

    @SerializedName("themeId")
    private String themeId;

    @SerializedName("timeline")
    private ArrayList<PassbookTimeline> timeline;

    public YcaGN() {
    }

    public String getAmount() {
        return this.mAmount;
    }

    public String getBankCustCare() {
        return this.mBankCustCare;
    }

    public String getBusinessType() {
        return this.businessType;
    }

    public String getCartUrl() {
        return this.mCartUrl;
    }

    public String getCategory() {
        return this.mCategory;
    }

    public String getDate() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(Long.parseLong(this.mDate));
        return new SimpleDateFormat(SDKConstants.PAYMENT_SUCCESS_TIME_FORMAT_WITH_YEAR).format(calendar.getTime());
    }

    public String getDetailNarration() {
        return this.detailNarration;
    }

    public String getErrCode() {
        return this.mErrCode;
    }

    public String getErrMessage() {
        return this.mErrMessage;
    }

    public String getImportantNote() {
        return this.importantNote;
    }

    public String getInitiationType() {
        return this.mInitiationType;
    }

    public String getLogoUrl() {
        return this.logoUrl;
    }

    public MandateDetails getMandateDetails() {
        return this.mandateDetails;
    }

    public String getMerchantId() {
        return this.mMerchantId;
    }

    public String getMerchantOrderId() {
        return this.merchantOrderId;
    }

    public String getNarration() {
        return this.mNarration;
    }

    public String getNarrationDirection() {
        return this.mNarrationDirection;
    }

    public String getNote() {
        return this.mNote;
    }

    public String getOrderId() {
        return this.mOrderId;
    }

    public String getOrgTxnId() {
        return this.mOrgTxnId;
    }

    public String getOriginalDate() {
        return this.mDate;
    }

    public QLaNltKD getPayee() {
        return this.mPayee;
    }

    public QLaNltKD getPayer() {
        return this.mPayer;
    }

    public String getRrn() {
        return this.mRrn;
    }

    public String getStatus() {
        return this.mStatus;
    }

    public String getThemeId() {
        return this.themeId;
    }

    public ArrayList<PassbookTimeline> getTimeline() {
        return this.timeline;
    }

    public String getTxnId() {
        return this.mTxnId;
    }

    public String getTxnType() {
        return this.mTxnType;
    }

    public String getUpdateDate() {
        return this.mUpdateDate;
    }

    public String getmRefCategory() {
        return this.mRefCategory;
    }

    public String getmRefUrl() {
        return this.mRefUrl;
    }

    public boolean isOnUsMerchant() {
        return this.onUsMerchant;
    }

    public void setAmount(String str) {
        this.mAmount = str;
    }

    public void setBankCustCare(String str) {
        this.mBankCustCare = str;
    }

    public void setBusinessType(String str) {
        this.businessType = str;
    }

    public void setCartUrl(String str) {
        this.mCartUrl = str;
    }

    public void setCategory(String str) {
        this.mCategory = str;
    }

    public void setDate(String str) {
        this.mDate = str;
    }

    public void setErrCode(String str) {
        this.mErrCode = str;
    }

    public void setErrMessage(String str) {
        this.mErrMessage = str;
    }

    public void setInitiationType(String str) {
        this.mInitiationType = str;
    }

    public void setMandateDetails(MandateDetails mandateDetails) {
        this.mandateDetails = mandateDetails;
    }

    public void setMerchantId(String str) {
        this.mMerchantId = str;
    }

    public void setMerchantOrderId(String str) {
        this.merchantOrderId = str;
    }

    public void setNarration(String str) {
        this.mNarration = str;
    }

    public void setNarrationDirection(String str) {
        this.mNarrationDirection = str;
    }

    public void setNote(String str) {
        this.mNote = str;
    }

    public void setOnUsMerchant(boolean z10) {
        this.onUsMerchant = z10;
    }

    public void setOrderId(String str) {
        this.mOrderId = str;
    }

    public void setOrgTxnId(String str) {
        this.mOrgTxnId = str;
    }

    public void setPayee(QLaNltKD qLaNltKD) {
        this.mPayee = qLaNltKD;
    }

    public void setPayer(QLaNltKD qLaNltKD) {
        this.mPayer = qLaNltKD;
    }

    public void setRrn(String str) {
        this.mRrn = str;
    }

    public void setStatus(String str) {
        this.mStatus = str;
    }

    public void setThemeId(String str) {
        this.themeId = str;
    }

    public void setTxnId(String str) {
        this.mTxnId = str;
    }

    public void setTxnType(String str) {
        this.mTxnType = str;
    }

    public void setUpdateDate(String str) {
        this.mUpdateDate = str;
    }

    public YcaGN(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, QLaNltKD qLaNltKD, QLaNltKD qLaNltKD2, String str9, String str10, String str11, String str12, MandateDetails mandateDetails) {
        this.mTxnId = str;
        this.mStatus = str2;
        this.mAmount = str3;
        this.mDate = str4;
        this.mNote = str5;
        this.mTxnType = str6;
        this.mInitiationType = str7;
        this.mRrn = str8;
        this.mPayer = qLaNltKD;
        this.mNarration = str9;
        this.logoUrl = str10;
        this.mCategory = str11;
        this.businessType = str12;
        this.mandateDetails = mandateDetails;
        this.mPayee = qLaNltKD2;
    }
}
