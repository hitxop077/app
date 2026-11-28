package net.one97.paytm.phoenix.plugin;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class JWMyM extends net.one97.paytm.phoenix.core.AAnYcst {
    public JWMyM() {
        super("getSessionData", "setSessionData");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (isValidParam(event)) {
            return yxejkub(event);
        }
        return false;
    }

    public final boolean yxejkub(H5Event h5Event) throws JSONException {
        String action$phoenix_release = h5Event.getAction$phoenix_release();
        JSONArray jSONArrayOptJSONArray = null;
        boolean z10 = true;
        if (!Intrinsics.areEqual(action$phoenix_release, "getSessionData")) {
            if (!Intrinsics.areEqual(action$phoenix_release, "setSessionData")) {
                return false;
            }
            JSONObject params = h5Event.getParams();
            JSONObject jSONObjectOptJSONObject = params != null ? params.optJSONObject("data") : null;
            if (jSONObjectOptJSONObject == null) {
                net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this, h5Event, Fi.AAnYcst.INVALID_PARAM, null, 4, null);
                return false;
            }
            if (jSONObjectOptJSONObject.length() == 0) {
                net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this, h5Event, Fi.AAnYcst.INVALID_PARAM, null, 4, null);
                return false;
            }
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObjectOptJSONObject.get(next);
                PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
                Intrinsics.checkNotNull(next);
                phoenixCommonUtils.jwHWK(next, obj);
                addDataInResult("success", Boolean.TRUE);
            }
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, true, 2, null);
            return true;
        }
        JSONObject params2 = h5Event.getParams();
        JSONObject jSONObject = new JSONObject();
        if (params2 != null) {
            try {
                jSONArrayOptJSONArray = params2.optJSONArray(CJRConstants.KEY_KEYS);
            } catch (Exception e10) {
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY("PhoenixSessionDataPlugin", String.valueOf(e10.getMessage()));
                net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this, h5Event, Fi.AAnYcst.INVALID_PARAM, null, 4, null);
                return false;
            }
        }
        if (jSONArrayOptJSONArray == null) {
            net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this, h5Event, Fi.AAnYcst.INVALID_PARAM, null, 4, null);
            return false;
        }
        if (jSONArrayOptJSONArray.length() != 0) {
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                Object objOpt = jSONArrayOptJSONArray.opt(i10);
                PhoenixCommonUtils phoenixCommonUtils2 = PhoenixCommonUtils.eszJ2B0a;
                Intrinsics.checkNotNull(objOpt, "null cannot be cast to non-null type kotlin.String");
                jSONObject.put((String) objOpt, phoenixCommonUtils2.bzHsCEa((String) objOpt));
            }
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, jSONObject, false, 4, null);
        } else {
            net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this, h5Event, Fi.AAnYcst.INVALID_PARAM, null, 4, null);
            z10 = false;
        }
        return z10;
    }
}
