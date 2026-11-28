package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRBrandStoreFrontEndFilters implements IJRDataModel {

    @SerializedName("filter_param")
    private String mFilterParam;

    @SerializedName("title")
    private String mTitle;

    @SerializedName("type")
    private String mType;

    @SerializedName("values")
    private CJRBrandStoreCategoryValues mValues;

    public String getFilterParam() {
        return this.mFilterParam;
    }

    public String getTitle() {
        return this.mTitle;
    }

    public String getType() {
        return this.mType;
    }

    public CJRBrandStoreCategoryValues getValues() {
        return this.mValues;
    }

    public void setFilterParam(String str) {
        this.mFilterParam = str;
    }

    public void setTitle(String str) {
        this.mTitle = str;
    }

    public void setType(String str) {
        this.mType = str;
    }

    public void setValues(CJRBrandStoreCategoryValues cJRBrandStoreCategoryValues) {
        this.mValues = cJRBrandStoreCategoryValues;
    }
}
