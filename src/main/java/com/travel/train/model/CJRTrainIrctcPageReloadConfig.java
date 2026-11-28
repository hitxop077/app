package com.travel.train.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Metadata;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR \u0010\u0013\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR \u0010\u0016\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR \u0010\u0019\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR\u001e\u0010\u001c\u001a\u00020\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\"\u001a\u00020\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!¨\u0006%"}, d2 = {"Lcom/travel/train/model/CJRTrainIrctcPageReloadConfig;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "retryAllowed", "", "getRetryAllowed", "()Z", "setRetryAllowed", "(Z)V", SFMiYa.KEY_CONTACT_IMAGEURL, "", "getImageUrl", "()Ljava/lang/String;", "setImageUrl", "(Ljava/lang/String;)V", "retryTitle", "getRetryTitle", "setRetryTitle", "retryFirstMessage", "getRetryFirstMessage", "setRetryFirstMessage", "retrySecondMessage", "getRetrySecondMessage", "setRetrySecondMessage", "retryBtn", "getRetryBtn", "setRetryBtn", "retryShowTime", "", "getRetryShowTime", "()I", "setRetryShowTime", "(I)V", "retryCount", "getRetryCount", "setRetryCount", "train_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CJRTrainIrctcPageReloadConfig extends IJRPaytmDataModel {

    @SerializedName("image_url")
    private String imageUrl;

    @SerializedName("retry_btn")
    private String retryBtn;

    @SerializedName("retry_first_message")
    private String retryFirstMessage;

    @SerializedName("retry_second_message")
    private String retrySecondMessage;

    @SerializedName("retry_title")
    private String retryTitle;

    @SerializedName("retry_allowed")
    private boolean retryAllowed = true;

    @SerializedName("retry_show_time")
    private int retryShowTime = 30;

    @SerializedName("retry_count")
    private int retryCount = 2;

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final boolean getRetryAllowed() {
        return this.retryAllowed;
    }

    public final String getRetryBtn() {
        return this.retryBtn;
    }

    public final int getRetryCount() {
        return this.retryCount;
    }

    public final String getRetryFirstMessage() {
        return this.retryFirstMessage;
    }

    public final String getRetrySecondMessage() {
        return this.retrySecondMessage;
    }

    public final int getRetryShowTime() {
        return this.retryShowTime;
    }

    public final String getRetryTitle() {
        return this.retryTitle;
    }

    public final void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public final void setRetryAllowed(boolean z10) {
        this.retryAllowed = z10;
    }

    public final void setRetryBtn(String str) {
        this.retryBtn = str;
    }

    public final void setRetryCount(int i10) {
        this.retryCount = i10;
    }

    public final void setRetryFirstMessage(String str) {
        this.retryFirstMessage = str;
    }

    public final void setRetrySecondMessage(String str) {
        this.retrySecondMessage = str;
    }

    public final void setRetryShowTime(int i10) {
        this.retryShowTime = i10;
    }

    public final void setRetryTitle(String str) {
        this.retryTitle = str;
    }
}
