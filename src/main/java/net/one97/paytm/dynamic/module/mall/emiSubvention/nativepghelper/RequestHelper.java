package net.one97.paytm.dynamic.module.mall.emiSubvention.nativepghelper;

import Ac.RFQ3AA8;
import android.text.TextUtils;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.orflow.promo.model.CJRPromoData;
import net.one97.paytm.nativesdk.orflow.promo.model.Freebie;
import net.one97.paytm.nativesdk.orflow.promo.model.GroupPId;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
class RequestHelper {
    private static final String TAG = "RequestHelper";
    private static String actiontext = "action";

    public static JSONObject getApplyFreebieRequestBody(List<CJRPromoData> list, HashMap<Integer, Freebie> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(actiontext, "bulkadd");
            jSONObject.put(SFMiYa.PARAM_TYPE_OBJECT, getBulkArray(list, map));
            return jSONObject;
        } catch (JSONException e10) {
            e10.getMessage();
            return jSONObject;
        }
    }

    public static JSONObject getApplyPromoRequestBody(boolean z10, String str, String str2, String str3) {
        return getApplyPromoRequestBody(z10, str, str2, str3, false);
    }

    private static JSONArray getBulkArray(List<CJRPromoData> list, HashMap<Integer, Freebie> map) {
        JSONArray jSONArray = new JSONArray();
        for (int i10 = 0; list != null && i10 < list.size(); i10++) {
            jSONArray.put(getBulkJson(i10, list, map));
        }
        return jSONArray;
    }

    private static JSONObject getBulkJson(int i10, List<CJRPromoData> list, HashMap<Integer, Freebie> map) {
        int pid;
        JSONObject jSONObject = new JSONObject();
        Freebie freebie = map.get(Integer.valueOf(i10));
        if (freebie != null) {
            try {
                pid = freebie.getPid();
            } catch (JSONException e10) {
                e10.getMessage();
                return jSONObject;
            }
        } else {
            pid = 0;
        }
        jSONObject.put("product_id", pid);
        jSONObject.put("quantity", 1);
        jSONObject.put("configuration", getConfiguration(i10, list));
        return jSONObject;
    }

    private static JSONObject getConfiguration(int i10, List<CJRPromoData> list) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("promo_parent_pid_key", getPromoParentKey(list.get(i10)));
            jSONObject.put("freebie_promo", list.get(i10).getPromocode());
            return jSONObject;
        } catch (JSONException e10) {
            e10.getMessage();
            return jSONObject;
        }
    }

    private static GroupPId getGroupIDObject(JSONObject jSONObject) {
        GroupPId groupPId = new GroupPId();
        groupPId.setPid(Integer.valueOf(jSONObject.optInt(RFQ3AA8.GTM_KEY_PDP_PID_TXT)));
        groupPId.setPidKey(jSONObject.optString("pidKey"));
        groupPId.setQty(Integer.valueOf(jSONObject.optInt("pidKey")));
        return groupPId;
    }

    private static List<GroupPId> getGroupIdArray(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                arrayList.add(getGroupIDObject(jSONArray.getJSONObject(i10)));
            }
        }
        return arrayList;
    }

    public static JSONObject getPayIntentRequestBody(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(actiontext, "setpaymentintent");
            jSONObject.put("payment_intent", new JSONArray(str));
            return jSONObject;
        } catch (JSONException e10) {
            e10.getMessage();
            return jSONObject;
        }
    }

    public static JSONObject getPaymentFilterRequestBody(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(actiontext, "getcart");
            jSONObject.put("paymentFilters", new JSONObject(str));
            return jSONObject;
        } catch (JSONException e10) {
            e10.getMessage();
            return jSONObject;
        }
    }

    public static CJPayMethodResponse getPaymentInstruments(String str) {
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("payment_instruments");
            if (jSONObjectOptJSONObject != null) {
                return (CJPayMethodResponse) new Gson().fromJson(jSONObjectOptJSONObject.toString(), CJPayMethodResponse.class);
            }
            return null;
        } catch (JSONException e10) {
            e10.getMessage();
            return null;
        }
    }

    public static List<CJRPromoData> getPromoDataArray(String str, String str2) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("cart");
            if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("promoData")) != null) {
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    CJRPromoData promoDataObject = getPromoDataObject(jSONArrayOptJSONArray.getJSONObject(i10));
                    if (promoDataObject != null && str2 != null && str2.equalsIgnoreCase(promoDataObject.getPromocode())) {
                        arrayList.add(promoDataObject);
                    }
                }
            }
        } catch (JSONException e10) {
            e10.getMessage();
        }
        return arrayList;
    }

    public static CJRPromoData getPromoDataObject(JSONObject jSONObject) {
        CJRPromoData cJRPromoData = new CJRPromoData();
        cJRPromoData.setPromocode(jSONObject.optString("promocode"));
        cJRPromoData.setFreebieList(jSONObject.optString("freebieList"));
        cJRPromoData.setFreebieListUrl(jSONObject.optString("freebieListUrl"));
        try {
            cJRPromoData.setGroupPids(getGroupIdArray(jSONObject.optJSONArray("groupPids")));
            return cJRPromoData;
        } catch (JSONException e10) {
            e10.getMessage();
            return cJRPromoData;
        }
    }

    private static String getPromoParentKey(CJRPromoData cJRPromoData) {
        StringBuilder sb2 = new StringBuilder();
        if (cJRPromoData != null && cJRPromoData.getGroupPids() != null) {
            int i10 = 0;
            while (i10 < cJRPromoData.getGroupPids().size()) {
                sb2.append(cJRPromoData.getGroupPids().get(i10).getPidKey());
                i10++;
                sb2.append(i10 == cJRPromoData.getGroupPids().size() ? "" : "|");
            }
        }
        return sb2.toString();
    }

    public static JSONObject getRemovePayIntentBody() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(actiontext, "removepaymentintent");
            return jSONObject;
        } catch (JSONException e10) {
            e10.getMessage();
            return jSONObject;
        }
    }

    public static JSONObject getApplyPromoRequestBody(boolean z10, String str, String str2, String str3, boolean z11) {
        String str4 = z10 ? "applypromo" : "cancelpromo";
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(actiontext, str4);
            if (z11) {
                jSONObject.put("globalcode", str2);
            } else if (z10) {
                jSONObject.put("item_map", new JSONObject().put(str + RFQ3AA8.GTM_KEY_PDP_PID_TXT, str2));
            } else {
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(str + RFQ3AA8.GTM_KEY_PDP_PID_TXT);
                jSONObject.put("removed_item", jSONArray);
            }
            if ((z10 || z11) && !TextUtils.isEmpty(str3)) {
                jSONObject.put("payment_intent", new JSONArray(str3));
                return jSONObject;
            }
        } catch (JSONException e10) {
            e10.getMessage();
        }
        return jSONObject;
    }
}
