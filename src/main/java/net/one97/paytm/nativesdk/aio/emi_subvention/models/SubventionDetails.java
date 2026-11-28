package net.one97.paytm.nativesdk.aio.emi_subvention.models;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class SubventionDetails implements Serializable {

    @SerializedName(SFMiYa.KEY_CAMEL_CASE_CUSTOMER_ID)
    private String customerId;

    @SerializedName("items")
    private List<Item> items = null;

    @SerializedName("strategy")
    private String strategy;

    @SerializedName("subventionAmount")
    private String subventionAmount;

    public String getCustomerId() {
        return this.customerId;
    }

    public List<Item> getItems() {
        return this.items;
    }

    public String getStrategy() {
        return this.strategy;
    }

    public String getSubventionAmount() {
        return this.subventionAmount;
    }

    public void setCustomerId(String str) {
        this.customerId = str;
    }

    public void setItems(List<Item> list) {
        this.items = list;
    }

    public void setStrategy(String str) {
        this.strategy = str;
    }

    public void setSubventionAmount(String str) {
        this.subventionAmount = str;
    }
}
