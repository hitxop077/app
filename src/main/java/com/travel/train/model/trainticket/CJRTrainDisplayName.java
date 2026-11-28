package com.travel.train.model.trainticket;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CJRTrainDisplayName extends IJRPaytmDataModel {

    @SerializedName("alignment")
    private String alignment;

    @SerializedName("deeplink_url")
    private String deeplinkUrl;

    @SerializedName("text")
    private String text;

    @SerializedName("color")
    private String textColor;

    @SerializedName("text_type")
    private String textType;

    public String getAlignment() {
        return this.alignment;
    }

    public String getDeeplinkUrl() {
        return this.deeplinkUrl;
    }

    public String getText() {
        return this.text;
    }

    public String getTextColor() {
        return this.textColor;
    }

    public String getTextType() {
        return this.textType;
    }

    public void setAlignment(String str) {
        this.alignment = str;
    }

    public void setDeeplinkUrl(String str) {
        this.deeplinkUrl = str;
    }

    public void setText(String str) {
        this.text = str;
    }

    public void setTextColor(String str) {
        this.textColor = str;
    }

    public void setTextType(String str) {
        this.textType = str;
    }
}
