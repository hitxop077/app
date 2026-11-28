package net.one97.storefront.modal.sfcommon;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class Layout implements Serializable {

    @SerializedName("bg_image_url")
    private String mBgImageUrl;

    @SerializedName("bg_slider")
    private String pageBgColor;

    @SerializedName("separator_color")
    public String separatorColor;

    @SerializedName("separator_height")
    public int separatorHeight;

    public String getBgImageUrl() {
        return this.mBgImageUrl;
    }

    public String getPageBgColor() {
        return this.pageBgColor;
    }

    public String getSeparatorColor() {
        return this.separatorColor;
    }

    public int getSeparatorHeight() {
        return this.separatorHeight;
    }

    public void setBgImageUrl(String str) {
        this.mBgImageUrl = str;
    }

    public void setPageBgColor(String str) {
        this.pageBgColor = str;
    }

    public void setSeparatorColor(String str) {
        this.separatorColor = str;
    }

    public void setSeparatorHeight(int i10) {
        this.separatorHeight = i10;
    }
}
