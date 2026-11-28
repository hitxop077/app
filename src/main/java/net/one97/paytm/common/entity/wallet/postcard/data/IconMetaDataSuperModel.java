package net.one97.paytm.common.entity.wallet.postcard.data;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class IconMetaDataSuperModel implements IJRDataModel {

    @SerializedName("iconMetaDataModel")
    private IconMetaDataModel iconMetaDataModel;

    @SerializedName(SFMiYa.KEY_CONTACT_IMAGEURL)
    private String imageUrl;

    @SerializedName("itemNumber")
    private int itemNumber;

    public IconMetaDataSuperModel(IconMetaDataModel iconMetaDataModel, int i10, String str) {
        this.iconMetaDataModel = iconMetaDataModel;
        this.itemNumber = i10;
        this.imageUrl = str;
    }

    public IconMetaDataModel getIconMetaDataModel() {
        return this.iconMetaDataModel;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public int getItemNumber() {
        return this.itemNumber;
    }

    public void setImageUrl(String str) {
        this.imageUrl = str;
    }
}
