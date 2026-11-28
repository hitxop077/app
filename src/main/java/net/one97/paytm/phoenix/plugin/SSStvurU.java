package net.one97.paytm.phoenix.plugin;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5BroadcastPlugin;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.phoenix.api.H5Event;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class SSStvurU extends net.one97.paytm.phoenix.core.AAnYcst {
    public SSStvurU() {
        super("paytmPublishEvent");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidParam(event)) {
            return true;
        }
        yxejkub(event);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public final void yxejkub(H5Event h5Event) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        JSONObject params = h5Event.getParams();
        if (!Intrinsics.areEqual(h5Event.getBridgeName(), "paytmPublishEvent")) {
            sendError(h5Event, Fi.AAnYcst.INVALID_PARAM, "invalid param!");
            return;
        }
        if (params == null || (jSONObjectOptJSONObject = params.optJSONObject("data")) == null) {
            jSONObjectOptJSONObject = params != null ? params.optJSONObject(H5BroadcastPlugin.KEY_EVENT_DATA) : null;
        }
        Integer numValueOf = params != null ? Integer.valueOf(params.optInt("eventType")) : 0;
        String strOptString = params != null ? params.optString("publisherName") : null;
        if (strOptString == null || StringsKt.isBlank(strOptString)) {
            sendCustomErrorMessage(h5Event, Fi.AAnYcst.INVALID_PARAM, "publisher name is empty");
            return;
        }
        if (numValueOf == 0) {
            sendCustomErrorMessage(h5Event, Fi.AAnYcst.INVALID_PARAM, "wrong event type!");
            return;
        }
        if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject.length() == 0) {
            sendCustomErrorMessage(h5Event, Fi.AAnYcst.INVALID_PARAM, "invalid event data!");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("brKey", numValueOf.intValue());
        jSONObject.put("brData", jSONObjectOptJSONObject);
        Mi.AAnYcst aAnYcst = Mi.AAnYcst.njNibPNp;
        aAnYcst.aXYSYCVY(strOptString);
        try {
            Map mapEszJ2B0a = p259id.RFQ3AA8.eszJ2B0a();
            EventType.Companion companion = EventType.INSTANCE;
            try {
                if (mapEszJ2B0a.containsKey(companion.fromValue(numValueOf.intValue()))) {
                    com.paytm.eventflux.sdk.HicDZW hicDZWFromValue = companion.fromValue(numValueOf.intValue());
                    String string = jSONObject.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    aAnYcst.eszJ2B0a(hicDZWFromValue, string);
                    addDataInResult("success", Boolean.TRUE);
                    H5Event h5Event2 = h5Event;
                    net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event2, null, false, 6, null);
                    numValueOf = h5Event2;
                } else {
                    H5Event h5Event3 = h5Event;
                    sendCustomErrorMessage(h5Event3, Fi.AAnYcst.INVALID_PARAM, "EventId is not registered!");
                    numValueOf = h5Event3;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Exception e10) {
                e = e10;
                String message = e.getMessage();
                if (message != null) {
                    sendCustomErrorMessage(numValueOf, Fi.AAnYcst.UNKNOWN_ERROR, message);
                    Unit unit2 = Unit.INSTANCE;
                }
            }
        } catch (Exception e11) {
            e = e11;
            numValueOf = h5Event;
        }
    }
}
