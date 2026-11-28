package net.one97.paytm.recharge.model.rechargeutility;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRUtilityBottomTabData implements IJRDataModel {

    @SerializedName("default")
    private String defaultSelected;

    @SerializedName("disabled_icon_url")
    private String disabledIconUrl;

    @SerializedName("icon_title")
    private String iconTitle;

    @SerializedName("icon_url")
    private String iconUrl;

    @SerializedName("redirection_url")
    private String redirectionUrl;

    @SerializedName("type")
    private String type;

    public String getDisabledIconUrl() {
        return this.disabledIconUrl;
    }

    public String getIconTitle() {
        return this.iconTitle;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public String getRedirectionUrl() {
        return this.redirectionUrl;
    }

    public String getType() {
        return this.type;
    }

    public boolean isDefaultSelected() {
        if (TextUtils.isEmpty(this.defaultSelected)) {
            return false;
        }
        return this.defaultSelected.equalsIgnoreCase(this.iconTitle);
    }

    public void setDisabledIconUrl(String str) {
        this.disabledIconUrl = str;
    }
}
