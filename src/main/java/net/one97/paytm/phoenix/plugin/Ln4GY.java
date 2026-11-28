package net.one97.paytm.phoenix.plugin;

import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.EventPubSubProvider;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Ln4GY extends net.one97.paytm.phoenix.core.AAnYcst {
    public Ln4GY() {
        super("paytmSubscribeEvent");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        FragmentActivity containerActivity;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        EventPubSubProvider eventPubSubProvider = (EventPubSubProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(EventPubSubProvider.class.getName());
        if (eventPubSubProvider == null) {
            yxejkub(event, Fi.AAnYcst.FORBIDDEN, "No implementation found for 'EventPubSubProvider'.");
            return false;
        }
        if (Intrinsics.areEqual(event.getMsgType(), "unsubscribe")) {
            eventPubSubProvider.removeSubscription();
            return true;
        }
        if (!isValidParam(event) || (containerActivity = getContainerActivity()) == null) {
            return false;
        }
        eventPubSubProvider.subscribeH5ForEvents(event, containerActivity);
        return true;
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean isValidParam(H5Event event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        if (checkIfAlreadySubscribed(event, "Bridge already subscribed. Please unSubscribe to use it again.", Fi.AAnYcst.FORBIDDEN.ordinal()) || !super.isValidParam(event)) {
            return false;
        }
        JSONObject params = event.getParams();
        String strOptString = params != null ? params.optString("subscriberName") : null;
        JSONArray jSONArrayOptJSONArray = params != null ? params.optJSONArray("eventType") : null;
        if (strOptString == null || StringsKt.isBlank(strOptString)) {
            yxejkub(event, Fi.AAnYcst.INVALID_PARAM, "subscriber name is empty");
            return false;
        }
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            return true;
        }
        yxejkub(event, Fi.AAnYcst.INVALID_PARAM, "wrong event type!");
        return false;
    }

    public final void yxejkub(H5Event h5Event, Fi.AAnYcst aAnYcst, String str) throws JSONException {
        sendCustomErrorMessage(new H5Event(h5Event.getBridgeName(), p497q7.SFMiYa.AUTOMATIC_SUBSCRIBE, null, h5Event.getCallbackId(), true, 4, null), aAnYcst, str);
    }
}
