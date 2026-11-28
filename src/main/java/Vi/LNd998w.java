package Vi;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class LNd998w extends IJRPaytmDataModel {

    @SerializedName("responseRaw")
    private String responseRaw = "";

    private void setResponseRaw(String str) {
        this.responseRaw = str;
    }

    public String getResponseRaw() {
        return this.responseRaw;
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public LNd998w parseResponse(String str, Gson gson) throws Exception {
        try {
            LNd998w lNd998w = new LNd998w();
            lNd998w.setResponseRaw(str);
            return lNd998w;
        } catch (Exception unused) {
            return null;
        }
    }
}
