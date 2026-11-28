package com.paytm.android.chat.data.models.messages;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR*\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR*\u0010 \u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u0014\u001a\u0004\b!\u0010\u0016\"\u0004\b\"\u0010\u0018R\"\u0010#\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\n\u001a\u0004\b$\u0010\f\"\u0004\b%\u0010\u000e¨\u0006&"}, d2 = {"Lcom/paytm/android/chat/data/models/messages/N1vNRFSd;", "Lcom/paytm/android/chat/data/models/messages/ChatMessageDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "<init>", "()V", "", "clone", "()Ljava/lang/Object;", "", "template_message", "Ljava/lang/String;", "getTemplate_message", "()Ljava/lang/String;", "setTemplate_message", "(Ljava/lang/String;)V", "preview_text", "getPreview_text", "setPreview_text", "", "excludedMembers", "Ljava/util/List;", "getExcludedMembers", "()Ljava/util/List;", "setExcludedMembers", "(Ljava/util/List;)V", "", "sendPush", "Ljava/lang/Boolean;", "getSendPush", "()Ljava/lang/Boolean;", "setSendPush", "(Ljava/lang/Boolean;)V", "hideForArrayList", "getHideForArrayList", "setHideForArrayList", "formattedPreviewMessage", "getFormattedPreviewMessage", "setFormattedPreviewMessage", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class N1vNRFSd extends ChatMessageDataModel implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("ex_u_id")
    private List<String> excludedMembers;
    private String formattedPreviewMessage = "";

    @SerializedName("hf")
    private List<String> hideForArrayList;

    @SerializedName("preview_text")
    private String preview_text;

    @SerializedName("send_push")
    private Boolean sendPush;

    @SerializedName("template_message")
    private String template_message;

    @Override // com.paytm.android.chat.data.models.messages.ChatMessageDataModel
    public Object clone() throws CloneNotSupportedException {
        try {
            Object objClone = super.clone();
            Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type com.paytm.android.chat.data.models.messages.ChatGroupAdminDataModel");
            return (N1vNRFSd) objClone;
        } catch (CloneNotSupportedException unused) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            n1vNRFSd.template_message = this.template_message;
            n1vNRFSd.preview_text = this.preview_text;
            n1vNRFSd.formattedPreviewMessage = this.formattedPreviewMessage;
            n1vNRFSd.hideForArrayList = this.hideForArrayList;
            clone(n1vNRFSd);
            return n1vNRFSd;
        }
    }

    public final List<String> getExcludedMembers() {
        return this.excludedMembers;
    }

    public final String getFormattedPreviewMessage() {
        return this.formattedPreviewMessage;
    }

    public final List<String> getHideForArrayList() {
        return this.hideForArrayList;
    }

    public final String getPreview_text() {
        return this.preview_text;
    }

    public final Boolean getSendPush() {
        return this.sendPush;
    }

    public final String getTemplate_message() {
        return this.template_message;
    }

    public final void setExcludedMembers(List<String> list) {
        this.excludedMembers = list;
    }

    public final void setFormattedPreviewMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.formattedPreviewMessage = str;
    }

    public final void setHideForArrayList(List<String> list) {
        this.hideForArrayList = list;
    }

    public final void setPreview_text(String str) {
        this.preview_text = str;
    }

    public final void setSendPush(Boolean bool) {
        this.sendPush = bool;
    }

    public final void setTemplate_message(String str) {
        this.template_message = str;
    }
}
