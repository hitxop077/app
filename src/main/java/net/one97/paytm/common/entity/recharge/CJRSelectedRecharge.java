package net.one97.paytm.common.entity.recharge;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRSelectedRecharge implements IJRDataModel {

    @SerializedName("mConfigList")
    private Map<String, String> mConfigList;

    @SerializedName("mProductId")
    private String mProductId;

    @SerializedName("mProductPrice")
    private String mProductPrice;

    public boolean equals(Object obj) {
        CJRSelectedRecharge cJRSelectedRecharge = (CJRSelectedRecharge) obj;
        try {
            if (this.mProductId.equalsIgnoreCase(cJRSelectedRecharge.getProductId())) {
                return Integer.parseInt(this.mProductPrice) == Integer.parseInt(cJRSelectedRecharge.getProductPrice());
            }
            return this.mProductId.equalsIgnoreCase(cJRSelectedRecharge.getProductId());
        } catch (Exception unused) {
            return false;
        }
    }

    public Map<String, String> getConfigList() {
        return this.mConfigList;
    }

    public String getProductId() {
        return this.mProductId;
    }

    public String getProductPrice() {
        return this.mProductPrice;
    }

    public void setConfigList(Map<String, String> map) {
        this.mConfigList = map;
    }

    public void setProductId(String str) {
        this.mProductId = str;
    }

    public void setProductPrice(String str) {
        this.mProductPrice = str;
    }
}
