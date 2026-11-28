package net.one97.paytm.nativesdk.emiSubvention.models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import easypay.manager.Constants;
import java.util.List;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.aio.emi_subvention.models.ItemBreakUp;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.nativesdk.common.model.ResultInfo;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class EmiValidatePlan extends BaseDataModel {

    @SerializedName(SDKConstants.KEY_BANK_CODE)
    @Expose
    private String bankCode;

    @SerializedName("bankId")
    @Expose
    private String bankId;

    @SerializedName("bankLogoUrl")
    @Expose
    private String bankLogoUrl;

    @SerializedName(Constants.EVENTS_BANK_NAME)
    @Expose
    private String bankName;

    @SerializedName("cardType")
    @Expose
    private String cardType;

    @SerializedName(ScanNPayPaymentsConstants.EMI)
    @Expose
    private Double emi;

    @SerializedName("emiLabel")
    @Expose
    private String emiLabel;

    @SerializedName("emiSubventionToken")
    @Expose
    private String emiSubventionToken;

    @SerializedName("emiType")
    @Expose
    private String emiType;

    @SerializedName("finalTransactionAmount")
    @Expose
    private String finalTransactionAmount;

    @SerializedName("gratifications")
    @Expose
    private List<Gratifications> gratifications;

    @SerializedName("interest")
    @Expose
    private Double interest;

    @SerializedName(SFMiYa.AUTOMATIC_INTERVAL)
    @Expose
    private Integer interval;

    @SerializedName("itemBreakUpList")
    @Expose
    private List<ItemBreakUp> itemBreakUpList;

    @SerializedName("message")
    @Expose
    private String message;

    @SerializedName("pgPlanId")
    @Expose
    private String pgPlanId;

    @SerializedName("planId")
    @Expose
    private String planId;

    @SerializedName("rate")
    @Expose
    private Double rate;

    @SerializedName(SDKConstants.GA_KEY_RESULT_INFO)
    @Expose
    private ResultInfo resultInfo;

    @SerializedName("status")
    @Expose
    private String status;

    public String getBankCode() {
        return this.bankCode;
    }

    public String getBankId() {
        return this.bankId;
    }

    public String getBankLogoUrl() {
        return this.bankLogoUrl;
    }

    public String getBankName() {
        return this.bankName;
    }

    public String getCardType() {
        return this.cardType;
    }

    public double getEmi() {
        return this.emi.doubleValue();
    }

    public String getEmiLabel() {
        return this.emiLabel;
    }

    public String getEmiSubventionToken() {
        return this.emiSubventionToken;
    }

    public String getEmiType() {
        return this.emiType;
    }

    public String getFinalTransactionAmount() {
        return this.finalTransactionAmount;
    }

    public List<Gratifications> getGratifications() {
        return this.gratifications;
    }

    public double getInterest() {
        return this.interest.doubleValue();
    }

    public Integer getInterval() {
        return this.interval;
    }

    public List<ItemBreakUp> getItemBreakUpList() {
        return this.itemBreakUpList;
    }

    public String getMessage() {
        return this.message;
    }

    public String getPgPlanId() {
        return this.pgPlanId;
    }

    public String getPlanId() {
        return this.planId;
    }

    public double getRate() {
        return this.rate.doubleValue();
    }

    public ResultInfo getResultInfo() {
        return this.resultInfo;
    }

    public String getStatus() {
        return this.status;
    }

    public void setBankCode(String str) {
        this.bankCode = str;
    }

    public void setBankId(String str) {
        this.bankId = str;
    }

    public void setBankLogoUrl(String str) {
        this.bankLogoUrl = str;
    }

    public void setBankName(String str) {
        this.bankName = str;
    }

    public void setCardType(String str) {
        this.cardType = str;
    }

    public void setEmi(double d10) {
        this.emi = Double.valueOf(d10);
    }

    public void setEmiLabel(String str) {
        this.emiLabel = str;
    }

    public void setEmiSubventionToken(String str) {
        this.emiSubventionToken = str;
    }

    public void setEmiType(String str) {
        this.emiType = str;
    }

    public void setFinalTransactionAmount(String str) {
        this.finalTransactionAmount = str;
    }

    public void setGratifications(List<Gratifications> list) {
        this.gratifications = list;
    }

    public void setInterest(double d10) {
        this.interest = Double.valueOf(d10);
    }

    public void setInterval(Integer num) {
        this.interval = num;
    }

    public void setItemBreakUpList(List<ItemBreakUp> list) {
        this.itemBreakUpList = list;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setPgPlanId(String str) {
        this.pgPlanId = str;
    }

    public void setPlanId(String str) {
        this.planId = str;
    }

    public void setRate(double d10) {
        this.rate = Double.valueOf(d10);
    }

    public void setResultInfo(ResultInfo resultInfo) {
        this.resultInfo = resultInfo;
    }

    public void setStatus(String str) {
        this.status = str;
    }
}
