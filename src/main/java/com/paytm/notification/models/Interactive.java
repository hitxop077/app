package com.paytm.notification.models;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0017\u001a\u00020\u000bH\u0016R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR&\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/paytm/notification/models/Interactive;", "", "<init>", "()V", SFConstants.CLICK, "Lcom/paytm/notification/models/Click;", "getClick", "()Lcom/paytm/notification/models/Click;", "setClick", "(Lcom/paytm/notification/models/Click;)V", "group_id", "", "getGroup_id", "()Ljava/lang/String;", "setGroup_id", "(Ljava/lang/String;)V", "buttons", "", "Lcom/paytm/notification/models/Buttons;", "getButtons", "()Ljava/util/List;", "setButtons", "(Ljava/util/List;)V", "toString", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Interactive {

    @SerializedName("buttons")
    private List<Buttons> buttons;

    @SerializedName(SFConstants.CLICK)
    private Click click;

    @SerializedName("group_id")
    private String group_id;

    public final List<Buttons> getButtons() {
        return this.buttons;
    }

    public final Click getClick() {
        return this.click;
    }

    public final String getGroup_id() {
        return this.group_id;
    }

    public final void setButtons(List<Buttons> list) {
        this.buttons = list;
    }

    public final void setClick(Click click) {
        this.click = click;
    }

    public final void setGroup_id(String str) {
        this.group_id = str;
    }

    public String toString() {
        return "Interactive(click=" + this.click + ", group_id=" + this.group_id + ", buttons=" + this.buttons + ")";
    }
}
