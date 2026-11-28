package net.one97.paytm.common.entity.quick_pay;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class StandingInstructionList implements IJRDataModel {

    @SerializedName("amount")
    private String amount;

    @SerializedName(SFMiYa.KEY_CAMEL_CASE_CUSTOMER_ID)
    private String customerId;

    @SerializedName("dateIndex")
    private String dateIndex;

    @SerializedName("dayOfWeekIndex")
    private String dayOfWeekIndex;

    @SerializedName("destinationAccount")
    private String destinationAccount;

    @SerializedName("enablePaymentsReminder")
    private boolean enablePaymentsReminder;

    @SerializedName("endDate")
    private String endDate;

    @SerializedName("externalId")
    private String externalId;

    @SerializedName("frequency")
    private String frequency;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    private String f3912id;

    @SerializedName("lastPaid")
    @Expose
    private String lastPaid;

    @SerializedName("markedAsPaid")
    private boolean markedAsPaid;

    @SerializedName("monthIndex")
    private String monthIndex;

    @SerializedName("nextExecutionDate")
    private String nextExecutionDate;

    @SerializedName("nextReminderDate")
    private String nextReminderDate;

    @SerializedName("reminderDateIndex")
    private String reminderDateIndex;

    @SerializedName("reminderDayOfWeek")
    private String reminderDayOfWeek;

    @SerializedName("reminderDisplayName")
    private String reminderDisplayName;

    @SerializedName("reminderFrequency")
    private String reminderFrequency;

    @SerializedName("reminderTimeRange")
    private String reminderTimeRange;

    @SerializedName("sourceAccount")
    private String sourceAccount;

    @SerializedName("startDate")
    private String startDate;

    @SerializedName("status")
    private String status;

    @SerializedName("supportingData")
    private SupportingData supportingData;

    @SerializedName("type")
    private String type;

    @SerializedName("weekIndex")
    private String weekIndex;

    public String getAmount() {
        return this.amount;
    }

    public String getCustomerId() {
        return this.customerId;
    }

    public String getDateIndex() {
        return this.dateIndex;
    }

    public String getDayOfWeekIndex() {
        return this.dayOfWeekIndex;
    }

    public String getDestinationAccount() {
        return this.destinationAccount;
    }

    public boolean getEnablePaymentsReminder() {
        return this.enablePaymentsReminder;
    }

    public String getEndDate() {
        return this.endDate;
    }

    public String getExternalId() {
        return this.externalId;
    }

    public String getFrequency() {
        return this.frequency;
    }

    public String getId() {
        return this.f3912id;
    }

    public String getLastPaid() {
        return this.lastPaid;
    }

    public String getMonthIndex() {
        return this.monthIndex;
    }

    public String getNextExecutionDate() {
        return this.nextExecutionDate;
    }

    public String getNextReminderDate() {
        return this.nextReminderDate;
    }

    public String getReminderDateIndex() {
        return this.reminderDateIndex;
    }

    public String getReminderDayOfWeek() {
        return this.reminderDayOfWeek;
    }

    public String getReminderDisplayName() {
        return this.reminderDisplayName;
    }

    public String getReminderFrequency() {
        return this.reminderFrequency;
    }

    public String getReminderTimeRange() {
        return this.reminderTimeRange;
    }

    public String getSourceAccount() {
        return this.sourceAccount;
    }

    public String getStartDate() {
        return this.startDate;
    }

    public String getStatus() {
        return this.status;
    }

    public SupportingData getSupportingData() {
        return this.supportingData;
    }

    public String getType() {
        return this.type;
    }

    public String getWeekIndex() {
        return this.weekIndex;
    }

    public boolean isMarkedAsPaid() {
        return this.markedAsPaid;
    }

    public void setAmount(String str) {
        this.amount = str;
    }

    public void setCustomerId(String str) {
        this.customerId = str;
    }

    public void setDateIndex(String str) {
        this.dateIndex = str;
    }

    public void setDayOfWeekIndex(String str) {
        this.dayOfWeekIndex = str;
    }

    public void setDestinationAccount(String str) {
        this.destinationAccount = str;
    }

    public void setEnablePaymentsReminder(boolean z10) {
        this.enablePaymentsReminder = z10;
    }

    public void setEndDate(String str) {
        this.endDate = str;
    }

    public void setExternalId(String str) {
        this.externalId = str;
    }

    public void setFrequency(String str) {
        this.frequency = str;
    }

    public void setId(String str) {
        this.f3912id = str;
    }

    public void setLastPaid(String str) {
        this.lastPaid = str;
    }

    public void setMarkedAsPaid(boolean z10) {
        this.markedAsPaid = z10;
    }

    public void setMonthIndex(String str) {
        this.monthIndex = str;
    }

    public void setNextExecutionDate(String str) {
        this.nextExecutionDate = str;
    }

    public void setNextReminderDate(String str) {
        this.nextReminderDate = str;
    }

    public void setReminderDateIndex(String str) {
        this.reminderDateIndex = str;
    }

    public void setReminderDayOfWeek(String str) {
        this.reminderDayOfWeek = str;
    }

    public void setReminderDisplayName(String str) {
        this.reminderDisplayName = str;
    }

    public void setReminderFrequency(String str) {
        this.reminderFrequency = str;
    }

    public void setReminderTimeRange(String str) {
        this.reminderTimeRange = str;
    }

    public void setSourceAccount(String str) {
        this.sourceAccount = str;
    }

    public void setStartDate(String str) {
        this.startDate = str;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public void setSupportingData(SupportingData supportingData) {
        this.supportingData = supportingData;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setWeekIndex(String str) {
        this.weekIndex = str;
    }

    public String toString() {
        return "ClassPojo [sourceAccount = " + this.sourceAccount + ", startDate = " + this.startDate + ", enablePaymentsReminder = " + this.enablePaymentsReminder + ", supportingData = " + this.supportingData + ", reminderDayOfWeek = " + this.reminderDayOfWeek + ", status = " + this.status + ", reminderTimeRange = " + this.reminderTimeRange + ", destinationAccount = " + this.destinationAccount + ", endDate = " + this.endDate + ", frequency = " + this.frequency + ", type = " + this.type + ", reminderDateIndex = " + this.reminderDateIndex + ", externalId = " + this.externalId + ", weekIndex = " + this.weekIndex + ", dateIndex = " + this.dateIndex + ", dayOfWeekIndex = " + this.dayOfWeekIndex + ", id = " + this.f3912id + ", amount = " + this.amount + ", monthIndex = " + this.monthIndex + ", customerId = " + this.customerId + ", reminderFrequency = " + this.reminderFrequency + ", nextExecutionDate = " + this.nextExecutionDate + ", nextReminderDate = " + this.nextReminderDate + "]";
    }
}
