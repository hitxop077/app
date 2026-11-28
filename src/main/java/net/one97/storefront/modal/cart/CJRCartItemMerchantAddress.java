package net.one97.storefront.modal.cart;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class CJRCartItemMerchantAddress implements Serializable {

    @SerializedName("city")
    private String city;

    @SerializedName("state")
    private String state;

    public String getCity() {
        return this.city;
    }

    public String getState() {
        return this.state;
    }
}
