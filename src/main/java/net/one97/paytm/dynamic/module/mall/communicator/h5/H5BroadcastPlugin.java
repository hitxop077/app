package net.one97.paytm.dynamic.module.mall.communicator.h5;

import Fi.RFQ3AA8;
import android.content.Context;
import android.content.Intent;
import java.util.HashMap;
import java.util.Iterator;
import net.one97.paytm.dynamic.module.mall.communicator.helper.MallSendGTMTag;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.core.AAnYcst;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class H5BroadcastPlugin extends AAnYcst {
    public static final String KEY_CART_RESPONSE = "cartResponse";
    public static final String KEY_CART_RESPONSE_UPDATE = "cartResponseUpdate";
    public static final String KEY_EVENT_DATA = "eventData";
    public static final String KEY_WISHLIST_UPDATED = "wishlistUpdated";
    private static String TAG_LOG = "H5BroadcastPlugin";

    public H5BroadcastPlugin() {
        super(CJRConstants.KEY_ACTION_BROADCAST);
    }

    public static HashMap<String, Object> getCartUpdateBroadcastData(String str) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("action", KEY_CART_RESPONSE_UPDATE);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cartResponse", str);
        } catch (JSONException e10) {
            e10.getMessage();
        }
        map.put(KEY_EVENT_DATA, jSONObject);
        return map;
    }

    private HashMap<String, Object> getData(H5Event h5Event) {
        JSONObject params = h5Event.getParams();
        HashMap<String, Object> map = new HashMap<>();
        if (params != null && params.length() > 0) {
            Iterator<String> itKeys = params.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, params.optString(next));
            }
        }
        return map;
    }

    public static void sendBroadcastToH5(HashMap<String, Object> map, Context context) {
        if (!map.containsKey("broadcastKey") || context == null) {
            return;
        }
        String strValueOf = String.valueOf(map.get("broadcastKey"));
        String strValueOf2 = map.containsKey("broadcastData") ? String.valueOf(map.get("broadcastData")) : null;
        Intent intent = new Intent(strValueOf);
        intent.putExtra("broadcastKey", strValueOf);
        intent.putExtra("broadcastData", strValueOf2);
        aedbszp.MY3jR.aXYSYCVY(context).zDWsfFRp(intent);
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event h5Event, RFQ3AA8 rfq3aa8) {
        if (h5Event == null || h5Event.getParams() == null) {
            return false;
        }
        try {
            sendBroadcastToH5(getData(h5Event), h5Event.getActivity());
            WXOAuthModule.sendBroadcast(getData(h5Event), h5Event.getActivity());
            MallSendGTMTag.sendPluginCustomPulse("H5BroadcastPlugin", (h5Event.getParams() == null || !h5Event.getParams().has("action")) ? "" : h5Event.getParams().optString("action"));
        } catch (Exception e10) {
            e10.getMessage();
        }
        return super.handleEvent(h5Event, rfq3aa8);
    }
}
