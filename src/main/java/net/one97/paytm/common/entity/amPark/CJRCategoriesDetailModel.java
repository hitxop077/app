package net.one97.paytm.common.entity.amPark;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRCategoriesDetailModel implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("category")
    private String mCategory;

    @SerializedName("color")
    private String mColor;

    @SerializedName("id")
    private String mId;

    public String getCategory() {
        return this.mCategory;
    }

    public String getColor() {
        return this.mColor;
    }

    public String getId() {
        return this.mId;
    }

    public void setCategory(String str) {
        this.mCategory = str;
    }

    public void setColor(String str) {
        this.mColor = str;
    }

    public void setId(String str) {
        this.mId = str;
    }
}
