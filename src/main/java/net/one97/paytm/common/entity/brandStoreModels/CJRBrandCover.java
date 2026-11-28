package net.one97.paytm.common.entity.brandStoreModels;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRBrandCover implements IJRDataModel {

    @SerializedName("name")
    public String mname;

    @SerializedName("url")
    public String murl;

    public String getMname() {
        return this.mname;
    }

    public String getMurl() {
        return this.murl;
    }

    public void setMname(String str) {
        this.mname = str;
    }

    public void setMurl(String str) {
        this.murl = str;
    }
}
