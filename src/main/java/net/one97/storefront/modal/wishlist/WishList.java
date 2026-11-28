package net.one97.storefront.modal.wishlist;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class WishList implements Serializable {

    @SerializedName("message")
    private String mMessage;

    @SerializedName("items")
    private List<WishListProduct> mProduct;

    public String getmMessage() {
        return this.mMessage;
    }

    public List<WishListProduct> getmProduct() {
        return this.mProduct;
    }
}
