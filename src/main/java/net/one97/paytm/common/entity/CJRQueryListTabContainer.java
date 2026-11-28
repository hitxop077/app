package net.one97.paytm.common.entity;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRQueryListTabContainer implements IJRDataModel {

    @SerializedName("items")
    private ArrayList<CJRQueryListTab> items;

    public ArrayList<CJRQueryListTab> getQueryListTabs() {
        return this.items;
    }

    public void setQueryListTabs(ArrayList<CJRQueryListTab> arrayList) {
        this.items = arrayList;
    }
}
