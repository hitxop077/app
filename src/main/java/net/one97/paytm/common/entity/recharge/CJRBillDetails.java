package net.one97.paytm.common.entity.recharge;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRBillDetails implements IJRDataModel {

    @SerializedName("amount")
    private Double amount;

    @SerializedName("bill_date")
    private String billDate;

    @SerializedName("bills_label_color")
    private String billsLabelColor;

    @SerializedName("daysDiff")
    private int daysDiff;

    @SerializedName("due_date")
    private String dueDate;

    @SerializedName("expiry")
    private String expiry;

    @SerializedName("label")
    private String label;

    @SerializedName("last_paid_amount")
    private Double lastPaidAmount = null;

    @SerializedName("min_due_amount")
    private Double minDueAmount = null;

    @SerializedName("original_due_amount")
    private Double originalDueAmount = null;

    @SerializedName("original_min_due_amount")
    private Double originalMinDueAmount = null;

    @SerializedName("plan")
    private String plan;

    @SerializedName("plan_bucket")
    private String planBucket;

    public Double getAmount() {
        Double d10 = this.amount;
        return Double.valueOf(d10 == null ? 0.0d : d10.doubleValue());
    }

    public String getBillDate() {
        return this.billDate;
    }

    public String getBillsLabelColor() {
        return this.billsLabelColor;
    }

    public int getDaysDiff() {
        return this.daysDiff;
    }

    public String getDueDate() {
        return this.dueDate;
    }

    public String getExpiry() {
        return this.expiry;
    }

    public String getLabel() {
        return this.label;
    }

    public double getLastPaidAmount() {
        Double d10 = this.lastPaidAmount;
        if (d10 == null) {
            return -1000.0d;
        }
        return d10.doubleValue();
    }

    public double getMinDueAmount() {
        Double d10 = this.minDueAmount;
        if (d10 == null) {
            return -1000.0d;
        }
        return d10.doubleValue();
    }

    public double getOriginalDueAmount() {
        Double d10 = this.originalDueAmount;
        if (d10 == null) {
            return -1000.0d;
        }
        return d10.doubleValue();
    }

    public double getOriginalMinDueAmount() {
        Double d10 = this.originalMinDueAmount;
        if (d10 == null) {
            return -1000.0d;
        }
        return d10.doubleValue();
    }

    public String getPlan() {
        return this.plan;
    }

    public String getPlanBucket() {
        return this.planBucket;
    }

    public void setBillDate(String str) {
        this.billDate = str;
    }

    public void setBillsLabelColor(String str) {
        this.billsLabelColor = str;
    }

    public void setDaysDiff(int i10) {
        this.daysDiff = i10;
    }

    public void setLabel(String str) {
        this.label = str;
    }

    public void setPlanBucket(String str) {
        this.planBucket = str;
    }
}
