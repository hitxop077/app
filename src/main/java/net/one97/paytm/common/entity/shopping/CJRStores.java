package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRStores implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("store_id")
    private String mStoreID;

    @SerializedName("store_image")
    private String mStoreImage;

    @SerializedName(SFMiYa.STORE_NAME)
    private String mStoreName;

    public String getStoreID() {
        return this.mStoreID;
    }

    public String getStoreImage() {
        return this.mStoreImage;
    }

    public String getStoreName() {
        return this.mStoreName;
    }
}
