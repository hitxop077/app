package net.one97.paytm.referral.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class IMpOqqn extends IJRPaytmDataModel {

    @SerializedName("data")
    PGzD6265 data;

    @SerializedName("errors")
    ArrayList<GU39Hcg> errors;

    @SerializedName("status")
    String status;

    public PGzD6265 getData() {
        return this.data;
    }

    public ArrayList<GU39Hcg> getErrors() {
        return this.errors;
    }

    public String getStatus() {
        return this.status;
    }

    public void setData(PGzD6265 pGzD6265) {
        this.data = pGzD6265;
    }

    public void setErrors(ArrayList<GU39Hcg> arrayList) {
        this.errors = arrayList;
    }

    public void setStatus(String str) {
        this.status = str;
    }
}
