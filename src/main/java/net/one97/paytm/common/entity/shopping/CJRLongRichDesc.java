package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRLongRichDesc implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("attributes")
    private Map<String, String> mAttributes;

    @SerializedName(SFMiYa.UTILITY_KEY_DESCRIPTION)
    private String mDescription;

    @SerializedName("show_wt")
    private String mShowAsWidget;

    @SerializedName("show_on_tap")
    private String mShowOnTap;

    @SerializedName("title")
    private String mTitle;

    public String getShowAsWidget() {
        return this.mShowAsWidget;
    }

    public String getShowOnTap() {
        return this.mShowOnTap;
    }

    public Map<String, String> getmAttributes() {
        return this.mAttributes;
    }

    public String getmDescription() {
        return this.mDescription;
    }

    public String getmTitle() {
        return this.mTitle;
    }

    public void setAttributes(Map<String, String> map) {
        this.mAttributes = map;
    }

    public void setmShowAsWidget(String str) {
        this.mShowAsWidget = str;
    }
}
