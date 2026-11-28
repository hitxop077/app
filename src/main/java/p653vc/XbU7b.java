package p653vc;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.HashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class XbU7b extends IJRPaytmDataModel {

    @SerializedName("baseUrl")
    private String baseUrl = "";

    @SerializedName("loyaltyTierImage")
    private HashMap<String, String> loyaltyTierImage = null;

    public String getBaseUrl() {
        return this.baseUrl;
    }

    public HashMap<String, String> getLoyaltyTierImage() {
        return this.loyaltyTierImage;
    }

    public void setBaseUrl(String str) {
        this.baseUrl = str;
    }

    public void setLoyaltyTierImage(HashMap<String, String> map) {
        this.loyaltyTierImage = map;
    }
}
