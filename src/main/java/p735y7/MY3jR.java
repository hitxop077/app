package p735y7;

import com.google.gson.Gson;
import com.paytm.network.model.IJRPaytmDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MY3jR extends IJRPaytmDataModel {
    public static final int $stable = 8;
    private String jsonData;

    public final String getJsonData() {
        return this.jsonData;
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String str, Gson gson) {
        this.jsonData = str;
        return this;
    }

    public final void setJsonData(String str) {
        this.jsonData = str;
    }
}
