package com.paytm.android.chat.data.models.messages;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR$\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\nR*\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/paytm/android/chat/data/models/messages/NUIvmoc;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "<init>", "()V", "", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "desc", "getDesc", "setDesc", "cta", "getCta", "setCta", "cta_text", "getCta_text", "setCta_text", "preview_text", "getPreview_text", "setPreview_text", "", "hideForArrayList", "Ljava/util/List;", "getHideForArrayList", "()Ljava/util/List;", "setHideForArrayList", "(Ljava/util/List;)V", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NUIvmoc implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("cta")
    private String cta;

    @SerializedName("cta_text")
    private String cta_text;

    @SerializedName("desc")
    private String desc;

    @SerializedName("hf")
    private List<String> hideForArrayList;

    @SerializedName("preview_text")
    private String preview_text;

    @SerializedName("title")
    private String title;

    public final String getCta() {
        return this.cta;
    }

    public final String getCta_text() {
        return this.cta_text;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final List<String> getHideForArrayList() {
        return this.hideForArrayList;
    }

    public final String getPreview_text() {
        return this.preview_text;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setCta(String str) {
        this.cta = str;
    }

    public final void setCta_text(String str) {
        this.cta_text = str;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setHideForArrayList(List<String> list) {
        this.hideForArrayList = list;
    }

    public final void setPreview_text(String str) {
        this.preview_text = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
