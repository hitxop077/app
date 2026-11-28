package net.one97.paytm.common.entity.vipcashback;

import com.google.gson.annotations.SerializedName;
import p411nc.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class MerchantCashBackMyOfferModel extends AAnYcst {

    @SerializedName("data")
    private MerchantGameItem data;

    public MerchantGameItem getData() {
        return this.data;
    }

    public void setData(MerchantGameItem merchantGameItem) {
        this.data = merchantGameItem;
    }
}
