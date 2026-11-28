package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.CJRDataModelItem;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class CJRCatalog extends CJRDataModelItem {
    private static final long serialVersionUID = 1;

    @SerializedName("items")
    private ArrayList<CJRCatalogItem> mCatalogItems = new ArrayList<>();

    @SerializedName("search_query_url")
    private String mSearchQueryUrl;

    private ArrayList<CJRCatalogItem> filterCatalogList() {
        ArrayList<CJRCatalogItem> arrayList = new ArrayList<>();
        for (CJRCatalogItem cJRCatalogItem : this.mCatalogItems) {
            if (cJRCatalogItem.getURLType() == null || !cJRCatalogItem.getURLType().equalsIgnoreCase("mobile-postpaid")) {
                if (cJRCatalogItem.getURLType() == null || !cJRCatalogItem.getURLType().equalsIgnoreCase(SFMiYa.URL_TYPE_DATACARD_POSTPAID_2)) {
                    arrayList.add(cJRCatalogItem);
                }
            }
        }
        arrayList.trimToSize();
        this.mCatalogItems = arrayList;
        return arrayList;
    }

    public ArrayList<CJRCatalogItem> getAllCatalogList() {
        this.mCatalogItems.trimToSize();
        return this.mCatalogItems;
    }

    public ArrayList<CJRCatalogItem> getCatalogList() {
        return filterCatalogList();
    }

    public CJRCatalogItem getHomeItem() {
        CJRCatalogItem cJRCatalogItem = null;
        for (CJRCatalogItem cJRCatalogItem2 : this.mCatalogItems) {
            if (cJRCatalogItem2.getName().equalsIgnoreCase(SFMiYa.PAYTM_HOME)) {
                cJRCatalogItem = cJRCatalogItem2;
            }
        }
        return cJRCatalogItem;
    }

    @Override // net.one97.paytm.common.entity.CJRDataModelItem
    public String getName() {
        return null;
    }

    public String getSearchQueryUrl() {
        return this.mSearchQueryUrl;
    }

    public void setAllCatalogList(ArrayList<CJRCatalogItem> arrayList) {
        this.mCatalogItems.clear();
        this.mCatalogItems = arrayList;
    }

    public void setParentNameItems(ArrayList<String> arrayList) {
        ArrayList<CJRCatalogItem> arrayList2 = this.mCatalogItems;
        if (arrayList2 == null || arrayList2.size() <= 0) {
            return;
        }
        int size = this.mCatalogItems.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.mCatalogItems.get(i10).setParentNameItems(arrayList);
        }
    }

    public void setSearchQueryUrl(String str) {
        this.mSearchQueryUrl = str;
    }

    public ArrayList<CJRCatalogItem> getCatalogList(int i10) {
        return filterCatalogList(i10);
    }

    private ArrayList<CJRCatalogItem> filterCatalogList(int i10) {
        ArrayList<CJRCatalogItem> arrayList = new ArrayList<>();
        while (i10 < this.mCatalogItems.size()) {
            arrayList.add(this.mCatalogItems.get(i10));
            i10++;
        }
        return arrayList;
    }
}
