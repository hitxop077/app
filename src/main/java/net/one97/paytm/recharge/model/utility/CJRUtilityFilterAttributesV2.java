package net.one97.paytm.recharge.model.utility;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.storefront.utils.ItemViewHolderFactory;
import net.one97.storefront.view.viewholder.JourneyWidgetV2;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRUtilityFilterAttributesV2 implements IJRDataModel {

    @SerializedName("bank_code")
    private String bankCode;

    @SerializedName(SFMiYa.INTENT_EXTRA_BBPS_LOGO_URL)
    private String bbpsLogoURL;

    @SerializedName(JourneyWidgetV2.KEY_BG_IMAGE)
    private String bgImageUrl;

    @SerializedName("config_metro")
    private String config_metro;

    @SerializedName("config_ticket_type")
    private String config_ticket_type;

    @SerializedName("desc")
    private String description;

    @SerializedName("group_config_key")
    private String groupConfigKey;

    @SerializedName(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON)
    private String icon;

    @SerializedName("image")
    private String image_url;

    @SerializedName("label")
    private String label;

    @SerializedName("min_android_version")
    private String minAndroidVersion;

    @SerializedName("reqType1")
    private String productRequestType;

    @SerializedName("schedulable")
    private String schedulable;

    public String getBankCode() {
        return this.bankCode;
    }

    public String getBbpsLogoURL() {
        return this.bbpsLogoURL;
    }

    public String getBgImageUrl() {
        return this.bgImageUrl;
    }

    public String getConfig_metro() {
        return this.config_metro;
    }

    public String getConfig_ticket_type() {
        return this.config_ticket_type;
    }

    public String getDescription() {
        return this.description;
    }

    public String[] getGroupConfigKeyList() {
        return !TextUtils.isEmpty(this.groupConfigKey) ? this.groupConfigKey.split(",") : new String[0];
    }

    public String getIcon() {
        return this.icon;
    }

    public String getImage_url() {
        return this.image_url;
    }

    public String getLabel() {
        return this.label;
    }

    public String getMinAndroidVersion() {
        return this.minAndroidVersion;
    }

    public String getProductRequestType() {
        return this.productRequestType;
    }

    public String getSchedulable() {
        return this.schedulable;
    }

    public boolean isSchedulable() {
        return !TextUtils.isEmpty(this.schedulable) && "1".equalsIgnoreCase(this.schedulable);
    }

    public void setBbpsLogoURL(String str) {
        this.bbpsLogoURL = str;
    }

    public void setBgImageUrl(String str) {
        this.bgImageUrl = str;
    }

    public void setGroupConfigKey(String str) {
        this.groupConfigKey = str;
    }

    public void setImage_url(String str) {
        this.image_url = str;
    }

    public void setLabel(String str) {
        this.label = str;
    }

    public void setMinAndroidVersion(String str) {
        this.minAndroidVersion = str;
    }

    public void setSchedulable(String str) {
        this.schedulable = str;
    }
}
