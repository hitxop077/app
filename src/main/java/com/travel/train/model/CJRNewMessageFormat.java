package com.travel.train.model;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CJRNewMessageFormat {

    @SerializedName("action")
    private String action;

    @SerializedName("button_text")
    private String buttonText;

    @SerializedName("message")
    private String message;

    @SerializedName("title")
    private String title;

    public String getAction() {
        return this.action;
    }

    public String getButtonText() {
        return this.buttonText;
    }

    public String getMessage() {
        return this.message;
    }

    public String getTitle() {
        return this.title;
    }
}
