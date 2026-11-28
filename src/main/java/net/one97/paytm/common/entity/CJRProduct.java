package net.one97.paytm.common.entity;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class CJRProduct extends CJRDataModelItem {
    private static final long serialVersionUID = 1;

    @SerializedName("brand")
    protected String mBrand;

    @SerializedName("name")
    protected String mName;

    @SerializedName("product_type")
    protected String mProductType;

    public abstract String getBrand();

    @Override // net.one97.paytm.common.entity.CJRDataModelItem
    public abstract String getName();

    public abstract String getProductType();
}
