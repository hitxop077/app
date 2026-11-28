package p319kc;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class GU39Hcg extends PBNetworkDataModel {

    @SerializedName("responseRaw")
    private String responseRaw = "";

    private void setResponseRaw(String str) {
        this.responseRaw = str;
    }

    public String getResponseRaw() {
        return this.responseRaw;
    }

    @Override // com.paytmbank.networkmodule.model.PBNetworkDataModel
    public GU39Hcg parseResponse(String str, Gson gson) throws Exception {
        try {
            GU39Hcg gU39Hcg = new GU39Hcg();
            gU39Hcg.setResponseRaw(str);
            return gU39Hcg;
        } catch (Exception unused) {
            return null;
        }
    }
}
