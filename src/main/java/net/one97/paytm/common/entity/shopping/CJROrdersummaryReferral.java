package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJROrdersummaryReferral implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("offerUrl")
    private String mOfferUrl;

    @SerializedName("title")
    private String mTitle;

    @SerializedName("uiControl")
    private String mUiControl;

    @SerializedName("url")
    private String mUrl;

    public String getOfferUrl() {
        return this.mOfferUrl;
    }

    public String getTitle() {
        return this.mTitle;
    }

    public String getUiControl() {
        return this.mUiControl;
    }

    public String getUrl() {
        return this.mUrl;
    }
}
