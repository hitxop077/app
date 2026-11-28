package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class DisableVSBodyObject {

    @SerializedName(SDKConstants.GA_KEY_RESULT_INFO)
    private HashMap<String, String> resultInfo = new HashMap<>();

    public HashMap<String, String> getResultInfo() {
        return this.resultInfo;
    }

    public void setResultInfo(HashMap<String, String> map) {
        this.resultInfo = map;
    }
}
