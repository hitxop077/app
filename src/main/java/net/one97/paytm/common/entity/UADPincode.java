package net.one97.paytm.common.entity;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Map;
import net.one97.paytm.common.entity.upgradeKyc.BaseModel;
import net.one97.paytm.common.entity.upgradeKyc.PincodeItem;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class UADPincode extends BaseModel {
    private static final long serialVersionUID = 1;

    @SerializedName("addressDictionary")
    private Map<String, ArrayList<PincodeItem>> addressDictionary;

    @SerializedName("responseCode")
    private String responseCode;

    @SerializedName("responseMessage")
    private String responseMessage;

    public Map<String, ArrayList<PincodeItem>> getAddressDictionary() {
        return this.addressDictionary;
    }

    public PincodeItem getPincodeItem(String str) {
        Map<String, ArrayList<PincodeItem>> map;
        ArrayList<PincodeItem> arrayList;
        if (TextUtils.isEmpty(str) || (map = this.addressDictionary) == null || (arrayList = map.get(str)) == null || arrayList.size() <= 0) {
            return null;
        }
        return arrayList.get(0);
    }

    public String getResponseCode() {
        return this.responseCode;
    }

    public String getResponseMessage() {
        return this.responseMessage;
    }
}
