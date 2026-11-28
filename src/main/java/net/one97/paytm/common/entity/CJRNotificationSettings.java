package net.one97.paytm.common.entity;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRNotificationSettings extends IJRPaytmDataModel {

    @SerializedName("preferences")
    ArrayList<CJRNotificationItem> mNotificationItems;

    public ArrayList<CJRNotificationItem> getNotificationItems() {
        return this.mNotificationItems;
    }

    public void setNotificationItems(ArrayList<CJRNotificationItem> arrayList) {
        this.mNotificationItems = arrayList;
    }
}
