package net.one97.storefront.modal.cart;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class CJRBillingAddress implements Serializable {

    @SerializedName("address")
    String address;

    @SerializedName("name")
    String name;

    @SerializedName("state")
    String state;

    public String getAddress() {
        return this.address;
    }

    public String getName() {
        return this.name;
    }

    public String getState() {
        return this.state;
    }

    public void setAddress(String str) {
        this.address = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setState(String str) {
        this.state = str;
    }
}
