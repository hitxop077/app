package net.one97.paytm.common.entity.brandStoreModels;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRSocialAtrributes implements IJRDataModel {

    @SerializedName("isEnabled")
    private String misEnabled;

    @SerializedName("url")
    private String murl;

    @SerializedName("url_type")
    private String murlType;

    public String getMisEnabled() {
        return this.misEnabled;
    }

    public String getMurl() {
        return this.murl;
    }

    public String getMurlType() {
        return this.murlType;
    }

    public void setMisEnabled(String str) {
        this.misEnabled = str;
    }

    public void setMurl(String str) {
        this.murl = str;
    }

    public void setMurlType(String str) {
        this.murlType = str;
    }
}
