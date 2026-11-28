package net.one97.paytm.common.entity.paymentsbank;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import net.one97.paytm.common.entity.IJRDataModel;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class UADPincode extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("cities")
    private HashSet<String> cities;

    @SerializedName("pincode")
    private String pincode;

    @SerializedName("pincodeList")
    private ArrayList<SubPincode> pincodeList;

    @SerializedName("addressDictionary")
    private Map<String, List<SubPincode>> pincodeMap;

    @SerializedName("responseCode")
    private String responseCode;

    @SerializedName("responseMessage")
    private String responseMessage;

    /* JADX INFO: compiled from: Obfuscated */
    public class SubPincode {
        private String pincode;
        private String state;
        private String tier3Type;
        private String tier3Value;
        private String tier4Type;
        private String tier4Value;
        private String zone;

        public SubPincode() {
        }

        public String getPincode() {
            return this.pincode;
        }

        public String getState() {
            return this.state;
        }

        public String getTier3Type() {
            return this.tier3Type;
        }

        public String getTier3Value() {
            return this.tier3Value;
        }

        public String getTier4Type() {
            return this.tier4Type;
        }

        public String getTier4Value() {
            return this.tier4Value;
        }

        public String getZone() {
            return this.zone;
        }

        public void setPincode(String str) {
            this.pincode = str;
        }

        public void setState(String str) {
            this.state = str;
        }

        public void setTier3Type(String str) {
            this.tier3Type = str;
        }

        public void setTier3Value(String str) {
            this.tier3Value = str;
        }

        public void setTier4Type(String str) {
            this.tier4Type = str;
        }

        public void setTier4Value(String str) {
            this.tier4Value = str;
        }

        public void setZone(String str) {
            this.zone = str;
        }
    }

    public String[] getCities() {
        HashSet<String> hashSet = this.cities;
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    public String getPincode() {
        return this.pincode;
    }

    public ArrayList<SubPincode> getPincodeList() {
        return this.pincodeList;
    }

    public Map<String, List<SubPincode>> getPincodeMap() {
        return this.pincodeMap;
    }

    public String getResponseCode() {
        return this.responseCode;
    }

    public String getResponseMessage() {
        return this.responseMessage;
    }

    public void parseJsonString(String str) {
        JSONArray jSONArray;
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.responseCode = jSONObject.optString("responseCode");
            this.responseMessage = jSONObject.optString("responseMessage");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("addressDictionary");
            if (jSONObjectOptJSONObject == null || (jSONArray = jSONObjectOptJSONObject.getJSONArray(this.pincode)) == null || jSONArray.length() <= 0) {
                return;
            }
            this.pincodeList = new ArrayList<>();
            this.cities = new HashSet<>();
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                if (jSONObject2 != null) {
                    SubPincode subPincode = new SubPincode();
                    subPincode.setPincode(jSONObject2.optString("pincode"));
                    subPincode.setZone(jSONObject2.optString("zone"));
                    subPincode.setState(jSONObject2.optString("state"));
                    subPincode.setTier3Type(jSONObject2.optString("tier3Type"));
                    subPincode.setTier3Value(jSONObject2.optString("tier3Value"));
                    subPincode.setTier4Type(jSONObject2.optString("tier4Type"));
                    subPincode.setTier4Value(jSONObject2.optString("tier4Value"));
                    this.cities.add(jSONObject2.optString("tier3Value"));
                    this.pincodeList.add(subPincode);
                }
            }
        } catch (JSONException e10) {
            e10.getMessage();
        }
    }

    public void setPincode(String str) {
        this.pincode = str;
    }

    public void setPincodeMap(Map<String, List<SubPincode>> map) {
        this.pincodeMap = map;
    }
}
