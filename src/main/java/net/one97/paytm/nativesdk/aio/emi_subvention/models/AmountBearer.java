package net.one97.paytm.nativesdk.aio.emi_subvention.models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class AmountBearer implements Serializable {

    @SerializedName("brand")
    @Expose
    private Double brand;

    @SerializedName("merchant")
    @Expose
    private Double merchant;

    @SerializedName(PayUtility.PLATFORM)
    @Expose
    private Double platform;

    public Double getBrand() {
        return this.brand;
    }

    public Double getMerchant() {
        return this.merchant;
    }

    public Double getPlatform() {
        return this.platform;
    }

    public void setBrand(Double d10) {
        this.brand = d10;
    }

    public void setMerchant(Double d10) {
        this.merchant = d10;
    }

    public void setPlatform(Double d10) {
        this.platform = d10;
    }
}
