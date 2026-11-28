package net.one97.paytm.dynamic.module.mall.communicator.entity;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRShoppingCart extends IJRPaytmDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("cart")
    private CJRCart mCart;

    public CJRCart getCart() {
        return this.mCart;
    }
}
