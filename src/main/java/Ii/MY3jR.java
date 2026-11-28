package Ii;

import Ac.HicDZW;
import Fi.AAnYcst;
import Fi.RFQ3AA8;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.bridgeHandlers.BridgeHandlerUtils;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;
import net.one97.paytm.phoenix.util.PhoenixDomainControlHelper;
import net.one97.paytm.scanner.utils.NUIvmoc;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR {
    public static /* synthetic */ void zDWsfFRp(MY3jR mY3jR, H5Event h5Event, RFQ3AA8 rfq3aa8, String str, AAnYcst aAnYcst, int i10, Object obj) throws JSONException {
        if ((i10 & 8) != 0) {
            aAnYcst = AAnYcst.INVALID_PARAM;
        }
        mY3jR.eLbhX59K(h5Event, rfq3aa8, str, aAnYcst);
    }

    public final void aXYSYCVY(H5Event event, RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        try {
            JSONObject params = event.getParams();
            JSONObject jSONObjectOptJSONObject = params != null ? params.optJSONObject("data") : null;
            BridgeHandlerUtils bridgeHandlerUtils = BridgeHandlerUtils.eszJ2B0a;
            if (bridgeHandlerUtils.dUI84(jSONObjectOptJSONObject)) {
                zDWsfFRp(this, event, bridgeContext, "data must not be empty", null, 8, null);
                return;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("payloadData") : null;
            if (bridgeHandlerUtils.dUI84(jSONObjectOptJSONObject2)) {
                zDWsfFRp(this, event, bridgeContext, "Please send the value for payloadData", null, 8, null);
                return;
            }
            String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString(SFMiYa.KEY_SECRET) : null;
            if (bridgeHandlerUtils.oZ7qYn(strOptString)) {
                String strOptString2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("client") : null;
                if (bridgeHandlerUtils.oZ7qYn(strOptString2)) {
                    zDWsfFRp(this, event, bridgeContext, "Need client to fetch secret", null, 8, null);
                    return;
                }
                if (strOptString2 == null) {
                    strOptString2 = "";
                }
                strOptString = eszJ2B0a(strOptString2);
                if (bridgeHandlerUtils.oZ7qYn(strOptString)) {
                    zDWsfFRp(this, event, bridgeContext, "No Secret for client", null, 8, null);
                    return;
                }
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("jwtHeader") : null;
            if (bridgeHandlerUtils.dUI84(jSONObjectOptJSONObject3)) {
                jSONObjectOptJSONObject3 = bridgeHandlerUtils.eLbhX59K();
            }
            String strEszJ2B0a = NUIvmoc.eszJ2B0a(bridgeHandlerUtils.ivfTYNl(String.valueOf(jSONObjectOptJSONObject3)), bridgeHandlerUtils.ivfTYNl(String.valueOf(jSONObjectOptJSONObject2)), "", strOptString);
            PaytmPhoenixCommonUtil.Companion companion = PaytmPhoenixCommonUtil.eszJ2B0a;
            Intrinsics.checkNotNull(strEszJ2B0a);
            companion.eTQUrp(event, bridgeHandlerUtils.eszJ2B0a("token", strEszJ2B0a), bridgeContext);
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
            e10.getMessage();
            eLbhX59K(event, bridgeContext, "Token Creation Error", AAnYcst.UNKNOWN_ERROR);
        }
    }

    public final void eLbhX59K(H5Event h5Event, RFQ3AA8 rfq3aa8, String str, AAnYcst aAnYcst) throws JSONException {
        PaytmPhoenixCommonUtil.eszJ2B0a.sMxPLer(h5Event, aAnYcst, str, rfq3aa8);
    }

    public final String eszJ2B0a(String str) {
        HashMap mapIvfTYNl = BridgeHandlerUtils.eszJ2B0a.ivfTYNl(PhoenixDomainControlHelper.eszJ2B0a.q1ORKN());
        Objects.toString(mapIvfTYNl);
        Object obj = mapIvfTYNl.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }
}
