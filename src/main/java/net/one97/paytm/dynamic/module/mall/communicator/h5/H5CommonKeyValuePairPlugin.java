package net.one97.paytm.dynamic.module.mall.communicator.h5;

import Fi.RFQ3AA8;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import java.util.Iterator;
import net.one97.paytm.dynamic.module.mall.communicator.helper.MallSendGTMTag;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.dynamic.module.mall.communicator.util.CommonStorageUtil;
import net.one97.paytm.dynamic.module.mall.communicator.util.NativeCacheUtils;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.core.AAnYcst;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class H5CommonKeyValuePairPlugin extends AAnYcst {
    private static String TAG = "H5CommonKeyValuePairPlugin";

    public H5CommonKeyValuePairPlugin() {
        super(CJRConstants.KEY_ACTION_SET_GET_KEY, CJRConstants.KEY_ACTION_GET, CJRConstants.KEY_ACTION_SET, "remove");
    }

    private static String getFromPreference(Activity activity, String str) {
        return CommonStorageUtil.getInstance().getKeyFromCache(activity, str);
    }

    private JSONObject getJsonObject(H5Event h5Event) {
        return h5Event.getParams().optJSONObject("data");
    }

    public static JSONObject getPreferenceValues(Activity activity, JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                String string = jSONArray.getString(i10);
                jSONObject.put(string, getFromPreference(activity, string));
            }
            return jSONObject;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    private void handleActionGet(H5Event h5Event, RFQ3AA8 rfq3aa8) {
        try {
            JSONObject preferenceValues = getPreferenceValues(h5Event.getActivity(), (JSONArray) getJsonObject(h5Event).get(CJRConstants.KEY_KEYS));
            if (preferenceValues != null) {
                rfq3aa8.zDWsfFRp(h5Event, preferenceValues);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    private void handleActionRemove(H5Event h5Event, RFQ3AA8 rfq3aa8) {
        try {
            rfq3aa8.zDWsfFRp(h5Event, removePreferenceValues(h5Event.getActivity(), (JSONArray) getJsonObject(h5Event).get(CJRConstants.KEY_KEYS)));
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    private void handleActionSet(H5Event h5Event, RFQ3AA8 rfq3aa8) {
        try {
            JSONObject jSONObjectOptJSONObject = getJsonObject(h5Event).optJSONObject(CJRConstants.KEY_KEYS);
            setPreferenceValues(h5Event.getActivity(), jSONObjectOptJSONObject);
            rfq3aa8.zDWsfFRp(h5Event, jSONObjectOptJSONObject);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    private boolean isValidData(H5Event h5Event, RFQ3AA8 rfq3aa8) {
        return rfq3aa8 != null && (h5Event.getParams().opt("data") instanceof JSONObject);
    }

    public static void removeFromPreference(Context context, String str) {
        CommonStorageUtil.getInstance().removeFromCache(context, str);
    }

    public static JSONObject removePreferenceValues(Activity activity, JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                removeFromPreference(activity, jSONArray.getString(i10));
            }
            return jSONObject;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public static void setIntoPreference(Context context, String str, String str2) {
        updateNativeData(context, str, str2);
    }

    public static void setPreferenceValues(Activity activity, JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    setIntoPreference(activity, next, jSONObject.optString(next));
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    private static void synchronizeCart(Context context, String str) {
        NativeCacheUtils.getInstance().saveCartJson(context, str);
        NativeCacheUtils.getInstance().savedAddress(context, str);
        aedbszp.MY3jR.aXYSYCVY(context).zDWsfFRp(new Intent(CJRConstants.ACTION_UPDATE_CLP));
    }

    private static void synchronizeRecentProducts(Context context, String str) {
        NativeCacheUtils.getInstance().saveRecentlyViewedJson(context, str);
        aedbszp.MY3jR.aXYSYCVY(context).zDWsfFRp(new Intent(CJRConstants.ACTION_UPDATE_CLP));
    }

    private static void synchronizeWishlist(Context context, String str) {
        NativeCacheUtils.getInstance().saveWishListJson(context, str);
        aedbszp.MY3jR.aXYSYCVY(context).zDWsfFRp(new Intent(CJRConstants.ACTION_UPDATE_CLP));
    }

    private static void updateNativeData(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        str.getClass();
        switch (str) {
            case "address":
                NativeCacheUtils.getInstance().saveUserAddress(context, str2);
                break;
            case "wishlistResponse":
                synchronizeWishlist(context, str2);
                break;
            case "cartResponse":
                synchronizeCart(context, str2);
                break;
            case "recentProducts":
                synchronizeRecentProducts(context, str2);
                break;
            default:
                CommonStorageUtil.getInstance().saveKeyInCache(context, str, str2);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005e  */
    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event h5Event, RFQ3AA8 rfq3aa8) {
        byte b10;
        if (h5Event != null) {
            try {
                if (h5Event.getParams() != null && h5Event.getParams().opt("action") != null) {
                    String strValueOf = String.valueOf(h5Event.getParams().opt("action"));
                    if (isValidData(h5Event, rfq3aa8)) {
                        int iHashCode = strValueOf.hashCode();
                        if (iHashCode != -934610812) {
                            if (iHashCode != 102230) {
                                if (iHashCode == 113762 && strValueOf.equals(CJRConstants.KEY_ACTION_SET)) {
                                    b10 = 1;
                                } else {
                                    b10 = -1;
                                }
                            } else if (strValueOf.equals(CJRConstants.KEY_ACTION_GET)) {
                                b10 = 0;
                            } else {
                                b10 = -1;
                            }
                        } else if (strValueOf.equals("remove")) {
                            b10 = 2;
                        } else {
                            b10 = -1;
                        }
                        if (b10 == 0) {
                            handleActionGet(h5Event, rfq3aa8);
                        } else if (b10 == 1) {
                            handleActionSet(h5Event, rfq3aa8);
                        } else if (b10 == 2) {
                            handleActionRemove(h5Event, rfq3aa8);
                        }
                    }
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
        MallSendGTMTag.sendPluginCustomPulse("H5CommonKeyValuePairPlugin", (h5Event == null || h5Event.getParams() == null || !h5Event.getParams().has("action")) ? "" : h5Event.getParams().optString("action"));
        return super.handleEvent(h5Event, rfq3aa8);
    }
}
