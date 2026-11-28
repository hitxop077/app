package net.one97.paytm.common.entity.amPark;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRPrevalidateCartItemStaticModel implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("configuration")
    private CJRConfigurationModel configuration;

    @SerializedName("meta_data")
    private Object meta_data;

    @SerializedName("product_id")
    private String product_id;

    @SerializedName("promocode")
    private String promocode;

    @SerializedName(SFMiYa.PROMOTEXT)
    private String promotext;

    @SerializedName("qty")
    private String qty;

    public CJRConfigurationModel getConfiguration() {
        return this.configuration;
    }

    public Object getMetadata() {
        return this.meta_data;
    }

    public String getProduct_id() {
        return this.product_id;
    }

    public String getPromocode() {
        return this.promocode;
    }

    public String getPromotext() {
        return this.promotext;
    }

    public String getQty() {
        return this.qty;
    }

    public void setConfiguration(CJRConfigurationModel cJRConfigurationModel) {
        this.configuration = cJRConfigurationModel;
    }

    public void setMetadata(CJRInputStaticMetaDataModel cJRInputStaticMetaDataModel) {
        this.meta_data = cJRInputStaticMetaDataModel;
    }

    public void setProduct_id(String str) {
        this.product_id = str;
    }

    public void setPromocode(String str) {
        this.promocode = str;
    }

    public void setPromotext(String str) {
        this.promotext = str;
    }

    public void setQty(String str) {
        this.qty = str;
    }
}
