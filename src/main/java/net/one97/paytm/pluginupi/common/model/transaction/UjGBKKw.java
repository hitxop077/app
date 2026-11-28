package net.one97.paytm.pluginupi.common.model.transaction;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class UjGBKKw extends net.one97.paytm.pluginupi.common.model.SFMiYa {

    @SerializedName(p524r4.HicDZW.KEY_ACC_REF_ID)
    private String accRefId;

    @SerializedName("amountRule")
    private String amountRule;

    @SerializedName("lastAmount")
    private String lastAmount;

    @SerializedName("maxDebitAmount")
    private String maxDebitAmount;

    @SerializedName("operationsAllowed")
    private List<String> operationsAllowed;

    @SerializedName("pauseEndDate")
    private String pauseEndDate;

    @SerializedName("pauseStartDate")
    private String pauseStartDate;

    @SerializedName("recurrence")
    private String recurrence;

    @SerializedName("recurrenceRule")
    private String recurrenceRule;

    @SerializedName("recurrenceType")
    private String recurrenceType;

    @SerializedName("type")
    private String type;

    @SerializedName("umn")
    private String umn;

    @SerializedName("validityEndDate")
    private String validityEndDate;

    @SerializedName("validityStartDate")
    private String validityStartDate;

    public String getAccRefId() {
        return this.accRefId;
    }

    public String getAmountRule() {
        return this.amountRule;
    }

    public String getLastAmount() {
        return this.lastAmount;
    }

    public String getMaxDebitAmount() {
        return this.maxDebitAmount;
    }

    public List<String> getOperationsAllowed() {
        return this.operationsAllowed;
    }

    public String getPauseEndDate() {
        return this.pauseEndDate;
    }

    public String getPauseStartDate() {
        return this.pauseStartDate;
    }

    public String getRecurrence() {
        return this.recurrence;
    }

    public String getRecurrenceRule() {
        return this.recurrenceRule;
    }

    public String getRecurrenceType() {
        return this.recurrenceType;
    }

    public String getType() {
        return this.type;
    }

    public String getUmn() {
        return this.umn;
    }

    public String getValidityEndDate() {
        return this.validityEndDate;
    }

    public String getValidityStartDate() {
        return this.validityStartDate;
    }

    public void setMaxDebitAmount(String str) {
        this.maxDebitAmount = str;
    }

    public void setOperationsAllowed(List<String> list) {
        this.operationsAllowed = list;
    }

    public void setPauseEndDate(String str) {
        this.pauseEndDate = str;
    }

    public void setPauseStartDate(String str) {
        this.pauseStartDate = str;
    }

    public void setUmn(String str) {
        this.umn = str;
    }
}
