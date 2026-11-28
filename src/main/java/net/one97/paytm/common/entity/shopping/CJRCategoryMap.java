package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRCategoryMap implements IJRDataModel {

    @SerializedName(SFMiYa.KEY_SEATS_INFO)
    private String info;

    @SerializedName("id")
    private String mId;

    @SerializedName("name")
    private String mName;

    public String getCategoryId() {
        return this.mId;
    }

    public String getInfo() {
        return this.info;
    }

    public String getName() {
        return this.mName;
    }
}
