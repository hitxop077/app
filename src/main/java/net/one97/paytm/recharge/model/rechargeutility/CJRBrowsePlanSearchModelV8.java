package net.one97.paytm.recharge.model.rechargeutility;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.List;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRBrowsePlanSearchModelV8 extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName(SFMiYa.UTILITY_KEY_DESCRIPTION)
    @Expose
    private String description;

    @SerializedName("displayName")
    @Expose
    private String displayName;

    @SerializedName(WXOAuthModule.OPEN_URL_PARAM_KEY_PRODUCT_LIST)
    @Expose
    private List<CJRBrowsePlanProductList> productList = null;

    public String getDescription() {
        return this.description;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public List<CJRBrowsePlanProductList> getProductList() {
        return this.productList;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setDisplayName(String str) {
        this.displayName = str;
    }

    public void setProductList(List<CJRBrowsePlanProductList> list) {
        this.productList = list;
    }
}
