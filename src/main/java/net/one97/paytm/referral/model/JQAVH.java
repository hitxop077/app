package net.one97.paytm.referral.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class JQAVH extends IJRPaytmDataModel {

    @SerializedName("data")
    HicDZW data;

    @SerializedName("errors")
    ArrayList<GU39Hcg> errors;

    @SerializedName("status")
    String status;

    public HicDZW getData() {
        return this.data;
    }

    public ArrayList<GU39Hcg> getErrors() {
        return this.errors;
    }

    public String getStatus() {
        return this.status;
    }

    public void setData(HicDZW hicDZW) {
        this.data = hicDZW;
    }

    public void setErrors(ArrayList<GU39Hcg> arrayList) {
        this.errors = arrayList;
    }

    public void setStatus(String str) {
        this.status = str;
    }
}
