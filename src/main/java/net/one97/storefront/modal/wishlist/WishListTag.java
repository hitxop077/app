package net.one97.storefront.modal.wishlist;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class WishListTag implements Serializable {

    @SerializedName("display_name")
    private String mDisplayName;

    @SerializedName("name")
    private String name;

    public String getName() {
        return this.name;
    }

    public String getmDisplayName() {
        return this.mDisplayName;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setmDisplayName(String str) {
        this.mDisplayName = str;
    }
}
