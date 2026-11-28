package net.one97.paytm.dynamic.module.mall.communicator.entity;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.CJRDataModelItem;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class CJRItem extends CJRDataModelItem {
    private static final long serialVersionUID = 1;

    @SerializedName("autoSuggestMetaData")
    private String autoSuggestMetaData;

    @SerializedName("experimentName")
    public String experimentName;

    public String getAutoSuggestMetaData() {
        return this.autoSuggestMetaData;
    }

    public abstract String getBrand();

    public abstract String getCategoryId();

    public abstract String getItemID();

    public abstract String getLabel();

    @Override // net.one97.paytm.common.entity.CJRDataModelItem
    public abstract String getName();

    public abstract String getSearchCategory();

    public abstract String getSearchResultType();

    public abstract String getSearchTerm();

    public abstract String getSearchType();

    public abstract String getSource();

    public abstract String getURL();

    public abstract String getURLType();

    public abstract String getrootID();

    public void setAutoSuggestMetaData(String str) {
        this.autoSuggestMetaData = str;
    }

    public void setExperimentName(String str) {
        this.experimentName = str;
    }

    public void setUrl(String str) {
    }
}
