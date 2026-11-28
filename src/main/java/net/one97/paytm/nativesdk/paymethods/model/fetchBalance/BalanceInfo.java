package net.one97.paytm.nativesdk.paymethods.model.fetchBalance;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class BalanceInfo extends BaseDataModel {

    @SerializedName(PayUtility.CURRENCY)
    private String currency;

    @SerializedName("currencyRegional")
    private String currencyRegional;

    @SerializedName("value")
    private String value;

    public String getCurrency() {
        return this.currency;
    }

    public String getCurrencyRegional() {
        return TextUtils.isEmpty(this.currencyRegional) ? this.currency : this.currencyRegional;
    }

    public String getValue() {
        return this.value;
    }

    public void setCurrency(String str) {
        this.currency = str;
    }

    public void setCurrencyRegional(String str) {
        this.currencyRegional = str;
    }

    public void setValue(String str) {
        this.value = str;
    }

    public String toString() {
        return "ClassPojo [value = " + this.value + ", currency = " + this.currency + "]";
    }
}
