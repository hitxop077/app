package net.one97.paytm.phoenix.bridgeHandlers.smsSDK;

import Fi.RFQ3AA8;
import android.content.Context;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.phoenix.api.H5Event;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class FraudSmsDBBridgeHandler {
    public final void eszJ2B0a(H5Event event, RFQ3AA8 mBridgeContext, Context context) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(mBridgeContext, "mBridgeContext");
        Intrinsics.checkNotNullParameter(context, "context");
        Gson gson = new Gson();
        JSONObject params = event.getParams();
        String strOptString = params != null ? params.optString("funcName") : null;
        JSONObject params2 = event.getParams();
        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new FraudSmsDBBridgeHandler$invokeFraudSmsDbMethods$1(strOptString, gson, params2 != null ? params2.optString("data") : null, event, mBridgeContext, context, null), 3, null);
    }
}
