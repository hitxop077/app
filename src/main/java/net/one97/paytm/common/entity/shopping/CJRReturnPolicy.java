package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRReturnPolicy implements IJRDataModel {

    @SerializedName("cancellation_policy_icon")
    public String cancellation_policy_icon;

    @SerializedName("cancellation_policy_text")
    public String cancellation_policy_text;

    @SerializedName("cancellation_policy_title")
    public String cancellation_policy_title;

    @SerializedName("return_policy_icon")
    public String return_policy_icon;

    @SerializedName("return_policy_text")
    public String return_policy_text;

    @SerializedName("return_policy_title")
    public String return_policy_title;

    public String getCancellation_policy_icon() {
        return this.cancellation_policy_icon;
    }

    public String getCancellation_policy_text() {
        return this.cancellation_policy_text;
    }

    public String getCancellation_policy_title() {
        return this.cancellation_policy_title;
    }

    public String getReturn_policy_icon() {
        return this.return_policy_icon;
    }

    public String getReturn_policy_text() {
        return this.return_policy_text;
    }

    public String getReturn_policy_title() {
        return this.return_policy_title;
    }

    public void setCancellation_policy_icon(String str) {
        this.cancellation_policy_icon = str;
    }

    public void setCancellation_policy_text(String str) {
        this.cancellation_policy_text = str;
    }

    public void setCancellation_policy_title(String str) {
        this.cancellation_policy_title = str;
    }

    public void setReturn_policy_icon(String str) {
        this.return_policy_icon = str;
    }

    public void setReturn_policy_text(String str) {
        this.return_policy_text = str;
    }

    public void setReturn_policy_title(String str) {
        this.return_policy_title = str;
    }
}
