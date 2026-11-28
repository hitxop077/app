package net.one97.paytm.common.entity.vipcashback;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class VoucherFilterResponse extends IJRPaytmDataModel {

    @SerializedName("facets")
    private ArrayList<Facets> facets;

    @SerializedName("status")
    private String status;

    public ArrayList<Facets> getFacetsList() {
        return this.facets;
    }

    public String getStatus() {
        return this.status;
    }

    public void setFacets(ArrayList<Facets> arrayList) {
        this.facets = arrayList;
    }

    public void setStatus(String str) {
        this.status = str;
    }
}
