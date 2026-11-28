package com.paytm.notification.models.request;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.Metadata;
import net.one97.storefront.modal.sfcommon.Item;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR \u0010\r\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR2\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/paytm/notification/models/request/FetchInboxRequest;", "", "<init>", "()V", SFMiYa.COUNTLY_KEY_DEVICE, "", "getDevice", "()Ljava/lang/String;", "setDevice", "(Ljava/lang/String;)V", Item.KEY_TAG, "getTag", "setTag", "order", "getOrder", "setOrder", "ids", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getIds", "()Ljava/util/ArrayList;", "setIds", "(Ljava/util/ArrayList;)V", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FetchInboxRequest {

    @SerializedName(SFMiYa.COUNTLY_KEY_DEVICE)
    private String device;

    @SerializedName("ids")
    private ArrayList<String> ids;

    @SerializedName("order")
    private String order;

    @SerializedName(Item.KEY_TAG)
    private String tag;

    public final String getDevice() {
        return this.device;
    }

    public final ArrayList<String> getIds() {
        return this.ids;
    }

    public final String getOrder() {
        return this.order;
    }

    public final String getTag() {
        return this.tag;
    }

    public final void setDevice(String str) {
        this.device = str;
    }

    public final void setIds(ArrayList<String> arrayList) {
        this.ids = arrayList;
    }

    public final void setOrder(String str) {
        this.order = str;
    }

    public final void setTag(String str) {
        this.tag = str;
    }
}
