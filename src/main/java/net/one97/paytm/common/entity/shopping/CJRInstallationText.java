package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRInstallationText implements IJRDataModel {

    @SerializedName("additional_text")
    private String mAdditionalText;

    @SerializedName("brand_cc")
    private String mBrandCC;

    @SerializedName("main_text")
    private String mMainText;

    @SerializedName("tollfree_number")
    private String mTollfreeNumber;

    public String getAdditionalText() {
        return this.mAdditionalText;
    }

    public String getBrandCC() {
        return this.mBrandCC;
    }

    public String getMainText() {
        return this.mMainText;
    }

    public String getTollfreeNumber() {
        return this.mTollfreeNumber;
    }

    public void setAdditionalText(String str) {
        this.mAdditionalText = str;
    }

    public void setBrandCC(String str) {
        this.mBrandCC = str;
    }

    public void setMainText(String str) {
        this.mMainText = str;
    }

    public void setTollfreeNumber(String str) {
        this.mTollfreeNumber = str;
    }
}
