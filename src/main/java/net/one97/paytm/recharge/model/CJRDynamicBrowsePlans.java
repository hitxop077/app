package net.one97.paytm.recharge.model;

import android.text.TextUtils;
import android.util.Pair;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRDynamicBrowsePlans extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("operator")
    public String operator;

    @SerializedName("planFetchSuccessful")
    public boolean planFetchSuccessful;

    @SerializedName("userPlansResponse")
    public UserPlansResponse userPlansResponse;

    @SerializedName("KEY_PLAN_ARRAY")
    private String KEY_PLAN_ARRAY = "plansArray";

    @SerializedName("KEY_PLAN_ID")
    private String KEY_PLAN_ID = "PlanId";

    @SerializedName("KEY_PLAN_GUIID")
    private String KEY_PLAN_GUIID = "PlanGuiId";

    /* JADX INFO: compiled from: Obfuscated */
    public static class DynamicPlansData implements IJRDataModel {

        @SerializedName("isOTC")
        private boolean isOTC;

        @SerializedName("planColumns")
        public List<Pair<String, String>> planColumns;

        @SerializedName("planKey")
        public String planKey;

        @SerializedName("planLabel")
        public String planLabel;

        @SerializedName("plansColumnsData")
        public ArrayList<HashMap<String, String>> plansColumnsData;

        @SerializedName(TxnTagBottomSheetV3.TRANSACTION_TYPE)
        public String transactionType;

        public List<Pair<String, String>> getPlanColumns() {
            return this.planColumns;
        }

        public String getPlanKey() {
            return this.planKey;
        }

        public String getPlanLabel() {
            return this.planLabel;
        }

        public ArrayList<HashMap<String, String>> getPlansColumnsData() {
            return this.plansColumnsData;
        }

        public String getTransactionType() {
            return this.transactionType;
        }

        public boolean isOTC() {
            return this.isOTC;
        }

        public void setOTC(boolean z10) {
            this.isOTC = z10;
        }

        public void setPlanColumns(List<Pair<String, String>> list) {
            this.planColumns = list;
        }

        public void setPlanKey(String str) {
            this.planKey = str;
        }

        public void setPlanLabel(String str) {
            this.planLabel = str;
        }

        public void setPlansColumnsData(ArrayList<HashMap<String, String>> arrayList) {
            this.plansColumnsData = arrayList;
        }

        public void setTransactionType(String str) {
            this.transactionType = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class StaticPlansData implements IJRDataModel {

        @SerializedName("planDescription")
        private String planDescription;

        @SerializedName("planGuiId")
        private String planGuiId;

        @SerializedName("planId")
        private String planId;

        @SerializedName("planName")
        private String planName;

        @SerializedName("planPrice")
        private String planPrice;

        @SerializedName("planValidity")
        private String planValidity;

        public String getPlanDescription() {
            return this.planDescription;
        }

        public String getPlanGuiId() {
            return this.planGuiId;
        }

        public String getPlanId() {
            return this.planId;
        }

        public String getPlanName() {
            return this.planName;
        }

        public String getPlanPrice() {
            return this.planPrice;
        }

        public String getPlanValidity() {
            return this.planValidity;
        }

        public void setPlanDescription(String str) {
            this.planDescription = str;
        }

        public void setPlanGuiId(String str) {
            this.planGuiId = str;
        }

        public void setPlanId(String str) {
            this.planId = str;
        }

        public void setPlanName(String str) {
            this.planName = str;
        }

        public void setPlanPrice(String str) {
            this.planPrice = str;
        }

        public void setPlanValidity(String str) {
            this.planValidity = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class UserPlansResponse implements IJRDataModel {

        @SerializedName("connectionError")
        public String connectionError;

        @SerializedName("deducedStatus")
        public boolean deducedStatus;

        @SerializedName("deducedStatusDetails")
        public String deducedStatusDetails;

        @SerializedName("noBill")
        public String noBill;

        @SerializedName("operatorErrorCode")
        public String operatorErrorCode;

        @SerializedName("operatorErrorMessage")
        public String operatorErrorMessage;

        @SerializedName("plansArray")
        public ArrayList<DynamicPlansData> plansArray;

        @SerializedName("staticPlansData")
        public ArrayList<StaticPlansData> staticPlansData;

        public String getConnectionError() {
            return this.connectionError;
        }

        public String getDeducedStatusDetails() {
            return this.deducedStatusDetails;
        }

        public String getNoBill() {
            return this.noBill;
        }

        public String getOperatorErrorCode() {
            return this.operatorErrorCode;
        }

        public String getOperatorErrorMessage() {
            return this.operatorErrorMessage;
        }

        public ArrayList<DynamicPlansData> getPlansArray() {
            return this.plansArray;
        }

        public ArrayList<StaticPlansData> getStaticPlansData() {
            return this.staticPlansData;
        }

        public boolean isDeducedStatus() {
            return this.deducedStatus;
        }

        public void setConnectionError(String str) {
            this.connectionError = str;
        }

        public void setDeducedStatus(boolean z10) {
            this.deducedStatus = z10;
        }

        public void setDeducedStatusDetails(String str) {
            this.deducedStatusDetails = str;
        }

        public void setNoBill(String str) {
            this.noBill = str;
        }

        public void setOperatorErrorCode(String str) {
            this.operatorErrorCode = str;
        }

        public void setOperatorErrorMessage(String str) {
            this.operatorErrorMessage = str;
        }

        public void setPlansArray(ArrayList<DynamicPlansData> arrayList) {
            this.plansArray = arrayList;
        }

        public void setStaticPlansData(ArrayList<StaticPlansData> arrayList) {
            this.staticPlansData = arrayList;
        }
    }

    private StaticPlansData setStaticPlansDataWithMap(HashMap<String, String> map) {
        StaticPlansData staticPlansData = new StaticPlansData();
        if (map.containsKey(this.KEY_PLAN_ID)) {
            staticPlansData.setPlanId(map.get(this.KEY_PLAN_ID));
        }
        if (map.containsKey("PlanName")) {
            staticPlansData.setPlanName(map.get("PlanName"));
        }
        if (map.containsKey("PlanCostInRs")) {
            staticPlansData.setPlanPrice(map.get("PlanCostInRs"));
        }
        if (map.containsKey(this.KEY_PLAN_GUIID)) {
            staticPlansData.setPlanGuiId(map.get(this.KEY_PLAN_GUIID));
        }
        return staticPlansData;
    }

    public String getOperator() {
        return this.operator;
    }

    public UserPlansResponse getUserPlansResponse() {
        return this.userPlansResponse;
    }

    public boolean isPlanFetchSuccessful() {
        return this.planFetchSuccessful;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x019e  */
    public void parseJSONObject(String str) {
        String str2;
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        String str3 = "Order";
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            if (jSONObject2.has("operator")) {
                setOperator(jSONObject2.getString("operator"));
            }
            if (jSONObject2.has("planFetchSuccessful")) {
                setPlanFetchSuccessful(jSONObject2.getBoolean("planFetchSuccessful"));
            }
            if (jSONObject2.has("userplansGwResponse")) {
                JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("userplansGwResponse");
                UserPlansResponse userPlansResponse = new UserPlansResponse();
                if (jSONObjectOptJSONObject2 != null) {
                    int i10 = 0;
                    userPlansResponse.setDeducedStatus(jSONObjectOptJSONObject2.optBoolean("deducedStatus", false));
                    userPlansResponse.setNoBill(jSONObjectOptJSONObject2.optString("deducedStatus", null));
                    userPlansResponse.setDeducedStatusDetails(jSONObjectOptJSONObject2.optString("deducedStatusDetails", null));
                    userPlansResponse.setOperatorErrorCode(jSONObjectOptJSONObject2.optString("operatorErrorCode", null));
                    userPlansResponse.setOperatorErrorMessage(jSONObjectOptJSONObject2.optString("operatorErrorMessage", null));
                    userPlansResponse.setConnectionError(jSONObjectOptJSONObject2.optString("connectionError", null));
                    if (jSONObjectOptJSONObject2.has(this.KEY_PLAN_ARRAY)) {
                        ArrayList<DynamicPlansData> arrayList = new ArrayList<>();
                        ArrayList<StaticPlansData> arrayList2 = new ArrayList<>();
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray(this.KEY_PLAN_ARRAY);
                        if (jSONArrayOptJSONArray == null) {
                            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(this.KEY_PLAN_ARRAY);
                            jSONArrayOptJSONArray = new JSONArray();
                            jSONArrayOptJSONArray.put(jSONObjectOptJSONObject3);
                        }
                        if (jSONArrayOptJSONArray.length() > 0) {
                            JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray.optJSONObject(0);
                            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject4.optJSONArray("Order");
                            int i11 = 0;
                            while (i11 < jSONArrayOptJSONArray2.length()) {
                                DynamicPlansData dynamicPlansData = new DynamicPlansData();
                                StaticPlansData staticPlansData = new StaticPlansData();
                                String string = jSONArrayOptJSONArray2.getString(i11);
                                if (string == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject4.optJSONObject(string)) == null) {
                                    str2 = str3;
                                    jSONObject = jSONObjectOptJSONObject4;
                                } else {
                                    dynamicPlansData.setOTC(jSONObjectOptJSONObject.optBoolean("isOTC"));
                                    dynamicPlansData.setPlanKey(string);
                                    dynamicPlansData.setPlanLabel(jSONObjectOptJSONObject.optString("Label"));
                                    dynamicPlansData.setTransactionType(jSONObjectOptJSONObject.optString("TransactionType"));
                                    JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject.optJSONObject("Plans");
                                    if (jSONObjectOptJSONObject5 != null) {
                                        JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject5.optJSONArray(str3);
                                        ArrayList arrayList3 = new ArrayList();
                                        int i12 = i10;
                                        while (i12 < jSONArrayOptJSONArray3.length()) {
                                            JSONObject jSONObjectOptJSONObject6 = jSONArrayOptJSONArray3.optJSONObject(i12);
                                            arrayList3.add(new Pair<>(jSONObjectOptJSONObject6.optString("name"), jSONObjectOptJSONObject6.optString("label")));
                                            i12++;
                                            str3 = str3;
                                            jSONObjectOptJSONObject4 = jSONObjectOptJSONObject4;
                                        }
                                        str2 = str3;
                                        jSONObject = jSONObjectOptJSONObject4;
                                        String str4 = this.KEY_PLAN_ID;
                                        arrayList3.add(new Pair<>(str4, str4));
                                        String str5 = this.KEY_PLAN_GUIID;
                                        arrayList3.add(new Pair<>(str5, str5));
                                        dynamicPlansData.setPlanColumns(arrayList3);
                                        JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject5.optJSONArray("Data");
                                        ArrayList<HashMap<String, String>> arrayList4 = new ArrayList<>();
                                        for (int i13 = 0; i13 < jSONArrayOptJSONArray4.length(); i13++) {
                                            JSONObject jSONObjectOptJSONObject7 = jSONArrayOptJSONArray4.optJSONObject(i13);
                                            HashMap<String, String> map = new HashMap<>();
                                            for (Pair<String, String> pair : arrayList3) {
                                                if (jSONObjectOptJSONObject7.optString((String) pair.first) != null && jSONObjectOptJSONObject7.has((String) pair.first)) {
                                                    Object obj = pair.first;
                                                    map.put((String) obj, jSONObjectOptJSONObject7.getString((String) obj));
                                                }
                                            }
                                            arrayList4.add(map);
                                            staticPlansData = setStaticPlansDataWithMap(map);
                                        }
                                        dynamicPlansData.setPlansColumnsData(arrayList4);
                                    } else {
                                        str2 = str3;
                                        jSONObject = jSONObjectOptJSONObject4;
                                    }
                                }
                                arrayList.add(dynamicPlansData);
                                arrayList2.add(staticPlansData);
                                i11++;
                                str3 = str2;
                                jSONObjectOptJSONObject4 = jSONObject;
                                i10 = 0;
                            }
                        }
                        userPlansResponse.setPlansArray(arrayList);
                        userPlansResponse.setStaticPlansData(arrayList2);
                    }
                }
                setUserPlansResponse(userPlansResponse);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String str, Gson gson) throws Exception {
        parseJSONObject(str);
        return this;
    }

    public void setOperator(String str) {
        this.operator = str;
    }

    public void setPlanFetchSuccessful(boolean z10) {
        this.planFetchSuccessful = z10;
    }

    public void setUserPlansResponse(UserPlansResponse userPlansResponse) {
        this.userPlansResponse = userPlansResponse;
    }
}
