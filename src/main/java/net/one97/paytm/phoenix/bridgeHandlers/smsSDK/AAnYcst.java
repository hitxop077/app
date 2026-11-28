package net.one97.paytm.phoenix.bridgeHandlers.smsSDK;

import Fi.RFQ3AA8;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.bridgeHandlers.BridgeHandlerUtils;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    public final void eszJ2B0a(H5Event event, RFQ3AA8 mBridgeContext, Context context) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(mBridgeContext, "mBridgeContext");
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject params = event.getParams();
        String strOptString = params != null ? params.optString("type") : null;
        if (params != null && params.has("data")) {
            if (BridgeHandlerUtils.eszJ2B0a.oZ7qYn(params.getString("data"))) {
                PaytmPhoenixCommonUtil.eszJ2B0a.sMxPLer(event, Fi.AAnYcst.INVALID_PARAM, "data string must not be empty", mBridgeContext);
                return;
            }
        }
        if (Intrinsics.areEqual(strOptString, "fraudSmsDb")) {
            new FraudSmsDBBridgeHandler().eszJ2B0a(event, mBridgeContext, context);
        } else if (Intrinsics.areEqual(strOptString, "smsBankLinking")) {
            new MY3jR().eszJ2B0a(event, mBridgeContext);
        } else {
            PaytmPhoenixCommonUtil.eszJ2B0a.sMxPLer(event, Fi.AAnYcst.INVALID_PARAM, "invalid type", mBridgeContext);
        }
    }
}
