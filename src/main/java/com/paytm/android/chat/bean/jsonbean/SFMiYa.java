package com.paytm.android.chat.bean.jsonbean;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class SFMiYa implements IJRDataModel {

    @SerializedName("content")
    private String content;

    @SerializedName("isForward")
    private boolean isForward = false;

    @SerializedName("content_templatized")
    private String localContent;

    @SerializedName("messageId")
    private String messageId;

    @SerializedName("receiver_reply_text")
    private String receiverReplyText;

    @SerializedName("sender_reply_text")
    private String senderReplyText;

    @SerializedName("title")
    private String title;

    @SerializedName("type")
    private int type;

    @SerializedName("url")
    private String url;

    @SerializedName("userId")
    private String userId;

    public SFMiYa() {
    }

    public String getContent() {
        return this.content;
    }

    public String getMessageId() {
        return this.messageId;
    }

    public String getReceiverReplyText() {
        return this.receiverReplyText;
    }

    public String getSenderReplyText() {
        return this.senderReplyText;
    }

    public String getTitle() {
        return this.title;
    }

    public int getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }

    public String getUserId() {
        return this.userId;
    }

    public boolean isForward() {
        return this.isForward;
    }

    public String isLocalContent() {
        return this.localContent;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setForward(boolean z10) {
        this.isForward = z10;
    }

    public void setLocalContent(String str) {
        this.localContent = str;
    }

    public void setMessageId(String str) {
        this.messageId = str;
    }

    public void setReceiverReplyText(String str) {
        this.receiverReplyText = str;
    }

    public void setSenderReplyText(String str) {
        this.senderReplyText = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setType(int i10) {
        this.type = i10;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public SFMiYa(String str) {
        this.messageId = str;
    }
}
