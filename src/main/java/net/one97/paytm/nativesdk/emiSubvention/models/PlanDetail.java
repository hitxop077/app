package net.one97.paytm.nativesdk.emiSubvention.models;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.aio.emi_subvention.models.ItemBreakUp;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.nativesdk.emiSubvention.EMIConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class PlanDetail extends BaseDataModel {

    @SerializedName("detailsExpanded")
    private boolean detailsExpanded = false;

    @SerializedName(EMIConstants.EFFECTIVE_PRICE)
    @Expose
    private Double effectivePrice;

    @SerializedName(ScanNPayPaymentsConstants.EMI)
    @Expose
    private double emi;

    @SerializedName("emiLabel")
    @Expose
    private String emiLabel;

    @SerializedName("emiType")
    @Expose
    private String emiType;

    @SerializedName("finalTransactionAmount")
    @Expose
    private String finalTransactionAmount;

    @SerializedName("gratificationCashBack")
    private String gratificationCashBack;

    @SerializedName("gratifications")
    @Expose
    private List<Gratifications> gratifications;

    @SerializedName("interest")
    @Expose
    private Double interest;

    @SerializedName(SFMiYa.AUTOMATIC_INTERVAL)
    @Expose
    private Double interval;

    @SerializedName("itemBreakUp")
    @Expose
    private List<ItemBreakUp> itemBreakUp;

    @SerializedName("pgPlanId")
    @Expose
    private String pgPlanId;

    @SerializedName("planId")
    @Expose
    private String planId;

    @SerializedName("rate")
    @Expose
    private Double rate;

    private String getValue(Context context, String str, double d10) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return context.getString(R.string.pg_rupee_symbol) + " " + d10 + " " + str;
    }

    public Double getEffectivePrice() {
        return this.effectivePrice;
    }

    public double getEmi() {
        return this.emi;
    }

    public String getEmiLabel() {
        return this.emiLabel;
    }

    public String getEmiType() {
        return this.emiType;
    }

    public String getFinalTransactionAmount() {
        return this.finalTransactionAmount;
    }

    public String getGratificationCashBack() {
        return this.gratificationCashBack;
    }

    public List<Gratifications> getGratifications() {
        return this.gratifications;
    }

    public Double getInterest() {
        return this.interest;
    }

    public Double getInterval() {
        return this.interval;
    }

    public List<ItemBreakUp> getItemBreakUp() {
        return this.itemBreakUp;
    }

    public String getPgPlanId() {
        return this.pgPlanId;
    }

    public String getPlanId() {
        return this.planId;
    }

    public Double getRate() {
        return this.rate;
    }

    public boolean isDetailsExpanded() {
        return this.detailsExpanded;
    }

    public void setDetailsExpanded(boolean z10) {
        this.detailsExpanded = z10;
    }

    public void setEffectivePrice(Double d10) {
        this.effectivePrice = d10;
    }

    public void setEmi(double d10) {
        this.emi = d10;
    }

    public void setEmiLabel(String str) {
        this.emiLabel = str;
    }

    public void setEmiType(String str) {
        this.emiType = str;
    }

    public void setFinalTransactionAmount(String str) {
        this.finalTransactionAmount = str;
    }

    public void setGratificationCashBack(Context context) {
        List<Gratifications> list = this.gratifications;
        if (list == null || list.size() <= 0) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < this.gratifications.size(); i10++) {
            if (this.gratifications.get(i10) != null) {
                sb2.append(getValue(context, this.gratifications.get(i10).getLabel(), this.gratifications.get(i10).getValue().doubleValue()));
                if (i10 != this.gratifications.size() - 1 && !TextUtils.isEmpty(sb2)) {
                    sb2.append(" + ");
                }
            }
        }
        this.gratificationCashBack = sb2.toString();
    }

    public void setGratifications(List<Gratifications> list) {
        this.gratifications = list;
    }

    public void setInterest(Double d10) {
        this.interest = d10;
    }

    public void setInterval(Double d10) {
        this.interval = d10;
    }

    public void setItemBreakUp(List<ItemBreakUp> list) {
        this.itemBreakUp = list;
    }

    public void setPgPlanId(String str) {
        this.pgPlanId = str;
    }

    public void setPlanId(String str) {
        this.planId = str;
    }

    public void setRate(Double d10) {
        this.rate = d10;
    }
}
