package net.one97.paytm.common.entity.recharge;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRRechargeConfiguration implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("caption")
    private String mCaption;

    @SerializedName(SFMiYa.UTILITY_KEY_PRODUCTS)
    private ArrayList<CJRRechargeProduct> mProductList;

    public String getCaption() {
        return this.mCaption;
    }

    public ArrayList<CJRRechargeProduct> getProductList() {
        return this.mProductList;
    }
}
