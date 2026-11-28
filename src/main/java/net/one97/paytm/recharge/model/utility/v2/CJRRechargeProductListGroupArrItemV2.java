package net.one97.paytm.recharge.model.utility.v2;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRRechargeProductListGroupArrItemV2 implements IJRDataModel {

    @SerializedName("brandImage")
    private boolean brandImage;

    @SerializedName("key")
    private String key;

    @SerializedName("label")
    private String label;

    @SerializedName("type")
    private String type;

    public String getKey() {
        return this.key;
    }

    public String getLabel() {
        return this.label;
    }

    public String getType() {
        return this.type;
    }

    public boolean isBrandImage() {
        return this.brandImage;
    }

    public void setBrandImage(boolean z10) {
        this.brandImage = z10;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setLabel(String str) {
        this.label = str;
    }

    public void setType(String str) {
        this.type = str;
    }
}
