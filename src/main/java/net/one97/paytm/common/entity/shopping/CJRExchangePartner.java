package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRExchangePartner implements IJRDataModel {

    @SerializedName("merchant_id")
    private int mMerchantid;

    @SerializedName("partner_id")
    private int mPartnerId;

    @SerializedName("product_id")
    private int mProductid;

    public int getMerchant_id() {
        return this.mMerchantid;
    }

    public int getPartner_id() {
        return this.mPartnerId;
    }

    public int getProduct_id() {
        return this.mProductid;
    }
}
