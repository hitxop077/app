package net.one97.paytm.phoenix.plugin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class BgOcqi extends net.one97.paytm.phoenix.core.AAnYcst {
    public Fi.RFQ3AA8 njNibPNp;

    public BgOcqi() {
        super("paytmFetchConfig");
    }

    private final void yxejkub(H5Event h5Event) throws JSONException {
        if (getContainerActivity() == null || !Intrinsics.areEqual(h5Event.getBridgeName(), "paytmFetchConfig")) {
            return;
        }
        JSONObject params = h5Event.getParams();
        Object obj = null;
        if (params != null && params.has(CJRConstants.KEY_KEYS)) {
            Object obj2 = params.get(CJRConstants.KEY_KEYS);
            if (obj2 instanceof JSONArray) {
                obj = obj2;
            }
        }
        if (obj == null) {
            PaytmPhoenixCommonUtil.Companion.eImdmIyv(PaytmPhoenixCommonUtil.eszJ2B0a, h5Event, Integer.valueOf(Fi.AAnYcst.NOT_FOUND.ordinal()), "Keys parameter is missing or invalid", this.njNibPNp, null, null, 48, null);
        } else if (PaytmPhoenixCommonUtil.eszJ2B0a.rJCQt16(h5Event, getArchServiceProviderImpl(), "whitelisted_aids_configkeys")) {
            JSONArray jSONArray = (JSONArray) obj;
            if (rJCQt16(h5Event, jSONArray)) {
                mTWLV(h5Event, jSONArray);
            }
        }
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidEvent(event, bridgeContext)) {
            return true;
        }
        this.njNibPNp = bridgeContext;
        yxejkub(event);
        return true;
    }

    public final void mTWLV(H5Event h5Event, JSONArray jSONArray) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            String string = jSONArray.getString(i10);
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr(string, SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN);
            if (StringsKt.equals(strKHUok5hr, SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN, true)) {
                strKHUok5hr = null;
            }
            jSONObject.put(string, strKHUok5hr);
        }
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, jSONObject, false, 4, null);
    }

    public final boolean rJCQt16(H5Event h5Event, JSONArray jSONArray) throws JSONException {
        boolean z10 = jSONArray == null;
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                Object obj = jSONArray.get(i10);
                if (!(obj instanceof String) || ((CharSequence) obj).length() == 0) {
                    z10 = true;
                }
            }
        }
        if (z10) {
            PaytmPhoenixCommonUtil.Companion.eImdmIyv(PaytmPhoenixCommonUtil.eszJ2B0a, h5Event, Integer.valueOf(Fi.AAnYcst.NOT_FOUND.ordinal()), "Key not found", this.njNibPNp, null, null, 48, null);
        }
        return !z10;
    }
}
