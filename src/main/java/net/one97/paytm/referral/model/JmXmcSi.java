package net.one97.paytm.referral.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class JmXmcSi extends IJRPaytmDataModel {

    @SerializedName("data")
    private AXWzg4r data;

    @SerializedName("errors")
    private ArrayList<GU39Hcg> errors;

    @SerializedName("status")
    private String status;

    public AXWzg4r getData() {
        return this.data;
    }

    public ArrayList<GU39Hcg> getErrors() {
        return this.errors;
    }

    public String getStatus() {
        return this.status;
    }

    public void setData(AXWzg4r aXWzg4r) {
        this.data = aXWzg4r;
    }

    public void setErrors(ArrayList<GU39Hcg> arrayList) {
        this.errors = arrayList;
    }

    public void setStatus(String str) {
        this.status = str;
    }
}
