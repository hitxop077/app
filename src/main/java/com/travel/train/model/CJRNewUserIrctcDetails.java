package com.travel.train.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CJRNewUserIrctcDetails extends IJRPaytmDataModel {

    @SerializedName("button_text")
    private String buttonText;

    @SerializedName(SFMiYa.UTILITY_KEY_DESCRIPTION)
    private String description;

    @SerializedName("forgot_id_text")
    private String forgotIdText;

    @SerializedName("forgot_password_text")
    private String forgotPasswordText;

    @SerializedName("irctc_icon")
    private String irctcIcon;

    @SerializedName("new_user_text")
    private String newUserText;

    @SerializedName("sub_title")
    private String subTitle;

    @SerializedName("title")
    private String title;

    @SerializedName("user_icon")
    private String userIcon;

    public String getButtonText() {
        return this.buttonText;
    }

    public String getDescription() {
        return this.description;
    }

    public String getForgotIdText() {
        return this.forgotIdText;
    }

    public String getForgotPasswordText() {
        return this.forgotPasswordText;
    }

    public String getIrctcIcon() {
        return this.irctcIcon;
    }

    public String getNewUserText() {
        return this.newUserText;
    }

    public String getSubTitle() {
        return this.subTitle;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUserIcon() {
        return this.userIcon;
    }

    public void setButtonText(String str) {
        this.buttonText = str;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setForgotIdText(String str) {
        this.forgotIdText = str;
    }

    public void setForgotPasswordText(String str) {
        this.forgotPasswordText = str;
    }

    public void setNewUserText(String str) {
        this.newUserText = str;
    }

    public void setSubTitle(String str) {
        this.subTitle = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
