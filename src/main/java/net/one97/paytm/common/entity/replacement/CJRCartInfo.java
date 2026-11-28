package net.one97.paytm.common.entity.replacement;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.shopping.CJRAddress;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRCartInfo implements IJRDataModel {

    @SerializedName("product_id")
    private String productId;

    @SerializedName("PRODUCT_ID")
    private final String PRODUCT_ID = "product_id";

    @SerializedName("ADDRESS")
    private final String ADDRESS = "replacement_address";

    private JSONObject getAddress(CJRAddress cJRAddress) {
        JSONObject jSONObject = new JSONObject();
        if (cJRAddress != null) {
            try {
                jSONObject.put("id", cJRAddress.getId());
                jSONObject.put("name", cJRAddress.getName());
                jSONObject.put("city", cJRAddress.getCity());
                jSONObject.put("state", cJRAddress.getState());
                jSONObject.put(SFMiYa.KEY_PIN, cJRAddress.getPin());
                jSONObject.put("mobile", cJRAddress.getMobile());
                jSONObject.put(SFMiYa.KEY_ADDRESS_1, cJRAddress.getAddress1());
                jSONObject.put(SFMiYa.KEY_ADDRESS_2, cJRAddress.getAddress2());
                jSONObject.put("priority", cJRAddress.getPriority());
                jSONObject.put("title", cJRAddress.getTitle());
                return jSONObject;
            } catch (JSONException e10) {
                e10.getMessage();
            }
        }
        return jSONObject;
    }

    public JSONObject getIssueJSON(long j10, CJRAddress cJRAddress) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("product_id", String.valueOf(j10));
            jSONObject.put("replacement_address", getAddress(cJRAddress));
            return jSONObject;
        } catch (JSONException e10) {
            e10.getMessage();
            return jSONObject;
        }
    }
}
