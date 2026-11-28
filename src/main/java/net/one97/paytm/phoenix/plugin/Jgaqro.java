package net.one97.paytm.phoenix.plugin;

import com.paytm.network.CellularNetworkHelper;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Jgaqro extends net.one97.paytm.phoenix.core.AAnYcst {
    public Jgaqro() {
        super("checkJSBridge", "checkJSAPI");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        boolean zEszJ2B0a = false;
        if (!isValidParam(event)) {
            return false;
        }
        JSONObject params = event.getParams();
        String strOptString = params != null ? params.optString("api") : null;
        if (strOptString != null && strOptString.length() != 0) {
            zEszJ2B0a = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.eszJ2B0a().eszJ2B0a(strOptString);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(CellularNetworkHelper.OUTCOME_AVAILABLE, zEszJ2B0a);
        bridgeContext.zDWsfFRp(event, jSONObject);
        return true;
    }
}
