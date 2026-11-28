package net.one97.paytm.common.entity.upgradeKyc;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class KYCForm60 implements IJRDataModel {

    @SerializedName("agriculturalIncome")
    private String agriculturalIncome;

    @SerializedName("nonAgriculturalIncome")
    private String nonAgriculturalIncome;

    public String getAgriIncom() {
        return this.agriculturalIncome;
    }

    public String getNonAgriIncom() {
        return this.nonAgriculturalIncome;
    }

    public void setAgriIncom(String str) {
        this.agriculturalIncome = str;
    }

    public void setNonAgriIncom(String str) {
        this.nonAgriculturalIncome = str;
    }
}
