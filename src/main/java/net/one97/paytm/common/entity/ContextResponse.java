package net.one97.paytm.common.entity;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class ContextResponse extends IJRPaytmDataModel {

    @SerializedName("merchants")
    private ArrayList<Merchants> merchants;

    public ArrayList<Merchants> getMerchants() {
        return this.merchants;
    }

    public void setMerchants(ArrayList<Merchants> arrayList) {
        this.merchants = arrayList;
    }
}
