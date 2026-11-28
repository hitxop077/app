package net.one97.paytm.nativesdk.aio.emi_subvention.models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class EmiSubventionBanks implements Serializable {

    @SerializedName("emiTypeDetails")
    private List<BankDetail> bankDetails;

    @SerializedName("emiType")
    @Expose
    private String type;

    public List<BankDetail> getBankDetails() {
        return this.bankDetails;
    }

    public String getType() {
        return this.type;
    }

    public void setBankDetails(List<BankDetail> list) {
        this.bankDetails = list;
    }

    public void setType(String str) {
        this.type = str;
    }
}
