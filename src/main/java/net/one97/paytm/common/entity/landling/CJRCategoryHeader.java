package net.one97.paytm.common.entity.landling;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRCategoryHeader implements IJRDataModel {

    @SerializedName("name")
    private String name;

    @SerializedName("recyclerPos")
    private int recyclerPos;

    @SerializedName("tabPos")
    private int tabPos;

    public CJRCategoryHeader(String str, int i10, int i11) {
        this.name = str;
        this.tabPos = i10;
        this.recyclerPos = i11;
    }

    public String getName() {
        return this.name;
    }

    public int getRecyclerPos() {
        return this.recyclerPos;
    }

    public int getTabPos() {
        return this.tabPos;
    }
}
