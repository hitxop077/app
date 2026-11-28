package net.one97.paytm.nativesdk.common.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class Details extends BaseDataModel {

    @SerializedName("frequencyKey")
    private String frequencyKey;

    @SerializedName("frequencyValue")
    private String frequencyValue;

    @SerializedName("isDetailEmpty")
    private boolean isDetailEmpty;

    @SerializedName("nextPaymentKey")
    private String nextPaymentKey;

    @SerializedName("nextPaymentValue")
    private String nextPaymentValue;

    public String getFrequencyKey() {
        return this.frequencyKey;
    }

    public String getFrequencyValue() {
        return this.frequencyValue;
    }

    public String getNextPaymentKey() {
        return this.nextPaymentKey;
    }

    public String getNextPaymentValue() {
        return this.nextPaymentValue;
    }

    public boolean isDetailEmpty() {
        return this.isDetailEmpty;
    }

    public void setDetailEmpty(boolean z10) {
        this.isDetailEmpty = z10;
    }

    public void setFrequencyKey(String str) {
        this.frequencyKey = str;
    }

    public void setFrequencyValue(String str) {
        this.frequencyValue = str;
    }

    public void setNextPaymentKey(String str) {
        this.nextPaymentKey = str;
    }

    public void setNextPaymentValue(String str) {
        this.nextPaymentValue = str;
    }

    public String toString() {
        if (TextUtils.isEmpty(this.frequencyValue) && TextUtils.isEmpty(this.nextPaymentValue)) {
            setDetailEmpty(true);
        } else {
            setDetailEmpty(false);
        }
        return super.toString();
    }
}
