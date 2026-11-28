package net.one97.paytm.nativesdk.emiSubvention;

import java.util.ArrayList;
import java.util.HashSet;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.emiSubvention.models.BankData;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class EmiPojoCreater {
    private static final String EMI_BANK_CODE = "bankCode";
    public static final String EMI_BANK_DETAILS = "emi_bank_details";
    private static final String EMI_BANK_LOGO_URL = "bankLogoUrl";
    private static final String EMI_BANK_NAME = "bankName";
    private static final String EMI_CARD_TYPE = "cardType";
    private static final String EMI_CARD_TYPES = "cardTypes";
    private static final String EMI_LABEL = "label";
    private static final String EMI_REAL_BANK_DETAILS = "bankDetails";
    private static final String EMI_TYPE = "type";
    private static final String TAG = "EmiPojoCreater";

    public static ArrayList<BankData> getBankList(String str) {
        JSONArray jSONArray;
        ArrayList<BankData> arrayList = new ArrayList<>();
        HashSet hashSet = new HashSet();
        JSONObject jSONObject = getJSONObject(str);
        if (jSONObject != null && (jSONArray = getJSONArray(jSONObject, EMI_BANK_DETAILS)) != null) {
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("type");
                    String strOptString2 = jSONObjectOptJSONObject.optString("label");
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(EMI_CARD_TYPES);
                    if (jSONArrayOptJSONArray != null) {
                        for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i11);
                            String strOptString3 = jSONObjectOptJSONObject2.optString("cardType");
                            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray(EMI_REAL_BANK_DETAILS);
                            if (jSONArrayOptJSONArray2 != null) {
                                for (int i12 = 0; i12 < jSONArrayOptJSONArray2.length(); i12++) {
                                    JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray2.optJSONObject(i12);
                                    BankData enabled = new BankData().setBankName(jSONObjectOptJSONObject3.optString("bankName")).setBankCode(jSONObjectOptJSONObject3.optString("bankCode")).setBankLogoUrl(jSONObjectOptJSONObject3.optString(EMI_BANK_LOGO_URL)).setType(strOptString).setLabel(strOptString2).setCardType(strOptString3).setEnabled(true);
                                    if (!hashSet.contains(strOptString)) {
                                        enabled.setTitle();
                                        hashSet.add(strOptString);
                                        BankData bankData = arrayList.size() > 0 ? arrayList.get(arrayList.size() - 1) : null;
                                        if (bankData != null) {
                                            bankData.setLastData(true);
                                        }
                                    }
                                    arrayList.add(enabled);
                                }
                            }
                        }
                    }
                }
            }
        }
        BankData bankData2 = arrayList.size() > 0 ? arrayList.get(arrayList.size() - 1) : null;
        if (bankData2 != null) {
            bankData2.setIsEndData(true);
        }
        return arrayList;
    }

    private static JSONArray getJSONArray(JSONObject jSONObject, String str) {
        if (jSONObject != null) {
            return jSONObject.optJSONArray(str);
        }
        return null;
    }

    private static JSONObject getJSONObject(String str) {
        try {
            return new JSONObject(str);
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
            return null;
        }
    }
}
