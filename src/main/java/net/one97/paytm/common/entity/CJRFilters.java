package net.one97.paytm.common.entity;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRFilters extends CJRDataModelItem {
    private static final long serialVersionUID = 1;

    @SerializedName("filters")
    private ArrayList<CJRFilterItem> mFilterList = new ArrayList<>();

    public CJRFilterItem getFilterItemByTitle(String str, String str2) {
        for (CJRFilterItem cJRFilterItem : this.mFilterList) {
            if (cJRFilterItem.getTitle().equalsIgnoreCase(str) && cJRFilterItem.getType().equalsIgnoreCase(str2)) {
                return cJRFilterItem;
            }
        }
        return null;
    }

    public ArrayList<CJRFilterItem> getFilterList() {
        return this.mFilterList;
    }

    @Override // net.one97.paytm.common.entity.CJRDataModelItem
    public String getName() {
        return null;
    }

    public void setFilterList(ArrayList<CJRFilterItem> arrayList) {
        this.mFilterList = arrayList;
    }
}
