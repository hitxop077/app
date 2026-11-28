package com.travel.train.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CJRPasswordCautionText extends IJRPaytmDataModel {

    @SerializedName(Item.KEY_CTA_BG_COLOR)
    private String bgColor;

    @SerializedName("forgot_password_text")
    private String forgotPasswordText;

    @SerializedName("irctc_icon")
    private String irctcIcon;

    @SerializedName("text")
    private String text;

    public String getBgColor() {
        return this.bgColor;
    }

    public String getForgotPasswordText() {
        return this.forgotPasswordText;
    }

    public String getIrctcIcon() {
        return this.irctcIcon;
    }

    public String getText() {
        return this.text;
    }
}
