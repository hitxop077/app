package net.one97.paytm.common.entity.flightticket;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJROrderSummaryAction implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("icon_url")
    private String icon_url;

    @SerializedName("image_url")
    private String image_url;

    @SerializedName("label")
    private String label;

    @SerializedName("confirmation")
    private String mConfirmation;

    @SerializedName("name")
    private String name;

    @SerializedName("order_level")
    private Boolean order_level;

    @SerializedName("type")
    private String type;

    @SerializedName("ui_control")
    private String ui_control;

    @SerializedName("urlParams")
    private CJROrderSummaryActionURLParams urlParams;

    public String getConfirmation() {
        return this.mConfirmation;
    }

    public String getIcon_url() {
        return this.icon_url;
    }

    public String getImage_url() {
        return this.image_url;
    }

    public String getLabel() {
        return this.label;
    }

    public String getName() {
        return this.name;
    }

    public Boolean getOrderLevel() {
        return this.order_level;
    }

    public String getType() {
        return this.type;
    }

    public String getUi_control() {
        return this.ui_control;
    }

    public CJROrderSummaryActionURLParams getUrlParams() {
        return this.urlParams;
    }

    public void setConfirmation(String str) {
        this.mConfirmation = str;
    }

    public void setIcon_url(String str) {
        this.icon_url = str;
    }

    public void setImage_url(String str) {
        this.image_url = str;
    }

    public void setLabel(String str) {
        this.label = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOrderLevel(boolean z10) {
        this.order_level = Boolean.valueOf(z10);
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setUi_control(String str) {
        this.ui_control = str;
    }

    public void setmUrlParams(CJROrderSummaryActionURLParams cJROrderSummaryActionURLParams) {
        this.urlParams = cJROrderSummaryActionURLParams;
    }
}
