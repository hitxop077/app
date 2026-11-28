package p741yd;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.shopping.CJRHomePageV2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class MY3jR extends CJRHomePageV2 {

    @SerializedName("responseRaw")
    private String responseRaw = "";

    private void setResponseRaw(String str) {
        this.responseRaw = str;
    }

    public String getResponseRaw() {
        return this.responseRaw;
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public MY3jR parseResponse(String str, Gson gson) throws Exception {
        try {
            MY3jR mY3jR = (MY3jR) gson.fromJson(str, (Class) getClass());
            mY3jR.setResponseRaw(str);
            return mY3jR;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }
}
