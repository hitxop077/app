package net.one97.storefront.modal.cart;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class CartItemProduct {

    @SerializedName("merchant_id")
    @Expose
    private long merchantId;

    public long getMerchantId() {
        return this.merchantId;
    }

    public void setMerchantId(long j10) {
        this.merchantId = j10;
    }
}
