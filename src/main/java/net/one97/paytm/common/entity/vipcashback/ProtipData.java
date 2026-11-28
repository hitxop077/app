package net.one97.paytm.common.entity.vipcashback;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class ProtipData extends IJRPaytmDataModel {

    @SerializedName("badge")
    String badge;

    @SerializedName("ctaDeeplink")
    String ctaDeeplink;

    @SerializedName("ctaText")
    String ctaText;

    @SerializedName(SDKConstants.ICON_URL)
    String iconUrl;

    @SerializedName("title")
    String title;

    @SerializedName("type")
    String type;

    public String getBadge() {
        return this.badge;
    }

    public String getCtaDeeplink() {
        return this.ctaDeeplink;
    }

    public String getCtaText() {
        return this.ctaText;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public String getTitle() {
        return this.title;
    }

    public String getType() {
        return this.type;
    }

    public void setBadge(String str) {
        this.badge = str;
    }

    public void setCtaDeeplink(String str) {
        this.ctaDeeplink = str;
    }

    public void setCtaText(String str) {
        this.ctaText = str;
    }

    public void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setType(String str) {
        this.type = str;
    }
}
