package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class EmiAmount extends BaseDataModel {

    @SerializedName(PayUtility.CURRENCY)
    private String currency;

    @SerializedName("value")
    private String value;

    public EmiAmount(String str, String str2) {
        this.value = str;
        this.currency = str2;
    }

    public String getCurrency() {
        return this.currency;
    }

    public String getValue() {
        return this.value;
    }

    public void setCurrency(String str) {
        this.currency = str;
    }

    public void setValue(String str) {
        this.value = str;
    }

    public String toString() {
        return "ClassPojo [value = " + this.value + ", currency = " + this.currency + "]";
    }
}
