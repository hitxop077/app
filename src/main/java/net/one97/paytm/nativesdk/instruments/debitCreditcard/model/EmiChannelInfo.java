package net.one97.paytm.nativesdk.instruments.debitCreditcard.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.common.model.AccountBalance;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class EmiChannelInfo {
    private double doubleEmiPerMonth;
    private String emiPerMonth;

    @SerializedName("interestRate")
    @Expose
    private String interestRate;

    @SerializedName("maxAmount")
    @Expose
    private AccountBalance maxAmount;

    @SerializedName("minAmount")
    @Expose
    private AccountBalance minAmount;

    @SerializedName("ofMonths")
    @Expose
    private String ofMonths;

    @SerializedName("planId")
    @Expose
    private String planId;
    private String cashbackType = null;
    private String totalGratificationAmount = null;
    private boolean isCashBackGratification = false;
    private double totalAmountWithInterest = 0.0d;
    private String totalInterestPayable = "";

    public static EmiChannelInfo buildEmiChannelFromEmiValidation() {
        return null;
    }

    public void calculateEmiPerMonth(String str, String str2, double d10) {
        DecimalFormat decimalFormat = new DecimalFormat(".00", new DecimalFormatSymbols(Locale.US));
        double effectAfterOfferAmount = PaymentCalcUtils.getEffectAfterOfferAmount(str) + AmountFormatUtils.parseDouble(str2);
        double d11 = AmountFormatUtils.parseDouble(this.interestRate) / 1200.0d;
        double d12 = AmountFormatUtils.parseDouble(this.ofMonths);
        double d13 = effectAfterOfferAmount * d11;
        double d14 = d11 + 1.0d;
        double dPow = (d13 * Math.pow(d14, d12)) / (Math.pow(d14, d12) - 1.0d);
        this.doubleEmiPerMonth = dPow;
        if (Double.isNaN(dPow)) {
            double d15 = effectAfterOfferAmount / d12;
            this.doubleEmiPerMonth = d15;
            this.emiPerMonth = decimalFormat.format(d15);
        } else {
            this.emiPerMonth = decimalFormat.format(this.doubleEmiPerMonth);
        }
        this.totalAmountWithInterest = AmountFormatUtils.parseDouble(this.emiPerMonth) * d12;
    }

    public String getCashbackType() {
        return this.cashbackType;
    }

    public double getDoubleEmiPerMonth() {
        return this.doubleEmiPerMonth;
    }

    public String getEmiPerMonth() {
        return this.emiPerMonth;
    }

    public String getInterestRate() {
        return this.interestRate;
    }

    public AccountBalance getMaxAmount() {
        return this.maxAmount;
    }

    public AccountBalance getMinAmount() {
        return this.minAmount;
    }

    public String getOfMonths() {
        return this.ofMonths;
    }

    public String getPlanId() {
        return this.planId;
    }

    public double getTotalAmountWithInterest() {
        return this.totalAmountWithInterest;
    }

    public String getTotalGratificationAmount() {
        return this.totalGratificationAmount;
    }

    public String getTotalInterestPayable() {
        return this.totalInterestPayable;
    }

    public boolean isCashBackGratification() {
        return this.isCashBackGratification;
    }

    public void setCashBackGratification(boolean z10) {
        this.isCashBackGratification = z10;
    }

    public void setCashbackType(String str) {
        this.cashbackType = str;
    }

    public void setEmiPerMonth(String str) {
        this.emiPerMonth = str;
    }

    public void setInterestRate(String str) {
        this.interestRate = str;
    }

    public void setMaxAmount(AccountBalance accountBalance) {
        this.maxAmount = accountBalance;
    }

    public void setMinAmount(AccountBalance accountBalance) {
        this.minAmount = accountBalance;
    }

    public void setOfMonths(String str) {
        this.ofMonths = str;
    }

    public void setPlanId(String str) {
        this.planId = str;
    }

    public void setTotalGratificationAmount(String str) {
        this.totalGratificationAmount = str;
    }

    public void setTotalInterestPayable(String str) {
        this.totalInterestPayable = str;
    }
}
