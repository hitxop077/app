package net.one97.paytm.common.entity;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRSellerStoreInfo implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("link")
    private String sellerStoreLink;

    @SerializedName("url_type")
    private String urlType;

    public String getSellerStoreLink() {
        return this.sellerStoreLink;
    }

    public String getUrlType() {
        return this.urlType;
    }
}
