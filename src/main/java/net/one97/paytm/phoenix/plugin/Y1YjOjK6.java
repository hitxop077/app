package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PhoenixDeepLinkHandlerProvider;
import net.one97.paytm.phoenix.ui.TransparentPhoenixActivity;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Y1YjOjK6 extends net.one97.paytm.phoenix.core.AAnYcst {
    public Y1YjOjK6() {
        super("showPhoenixPopup", "dismissPhoenixPopup");
    }

    private final boolean yxejkub(H5Event h5Event, PhoenixDeepLinkHandlerProvider phoenixDeepLinkHandlerProvider, Activity activity) throws JSONException {
        JSONObject params = h5Event.getParams();
        String strOptString = params != null ? params.optString("aId") : null;
        String strOptString2 = params != null ? params.optString("data") : null;
        String strOptString3 = params != null ? params.optString("source") : null;
        String strOptString4 = params != null ? params.optString("deeplinkSchema") : null;
        if (strOptString == null || StringsKt.isBlank(strOptString)) {
            sendCustomErrorMessage(h5Event, Fi.AAnYcst.INVALID_PARAM, "Invalid aId");
            PhoenixManager.unRegisterAlwaysActiveReceiver("showPhoenixPopup", activity);
            return false;
        }
        if (phoenixDeepLinkHandlerProvider.handleDeeplink(activity, mTWLV(strOptString, strOptString2, strOptString3, strOptString4), true)) {
            return true;
        }
        sendError(h5Event, Fi.AAnYcst.NOT_FOUND, "cannot handle deeplink");
        return false;
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        FragmentActivity containerActivity;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!Intrinsics.areEqual(event.getMsgType(), "unsubscribe") && (containerActivity = getContainerActivity()) != null && isValidParam(event)) {
            String action$phoenix_release = event.getAction$phoenix_release();
            if (Intrinsics.areEqual(action$phoenix_release, "showPhoenixPopup")) {
                return jAM6dcNA(event, containerActivity);
            }
            if (Intrinsics.areEqual(action$phoenix_release, "dismissPhoenixPopup")) {
                return rJCQt16(event, containerActivity);
            }
            sendError(event, Fi.AAnYcst.INVALID_PARAM, "invalid params");
        }
        return false;
    }

    public final boolean jAM6dcNA(H5Event h5Event, Activity activity) throws JSONException {
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixDeepLinkHandlerProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixDeepLinkHandlerProvider phoenixDeepLinkHandlerProvider = (PhoenixDeepLinkHandlerProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (phoenixDeepLinkHandlerProvider == null) {
            sendError(h5Event, Fi.AAnYcst.FORBIDDEN, "No implementation found for 'DeepLinkProvider'");
            return false;
        }
        if (checkIfAlreadySubscribed(h5Event, "Already presenting a popup", Fi.AAnYcst.UNKNOWN_ERROR.ordinal())) {
            return false;
        }
        return yxejkub(h5Event, phoenixDeepLinkHandlerProvider, activity);
    }

    public final String mTWLV(String str, String str2, String str3, String str4) {
        String str5 = "paytmmp://mini-app?aId=" + str;
        if (str4 != null && !StringsKt.isBlank(str4)) {
            str5 = str4 + str;
        }
        if (str2 != null && !StringsKt.isBlank(str2)) {
            str5 = str5 + "&data=" + str2;
        }
        if (str3 == null || StringsKt.isBlank(str3)) {
            return str5;
        }
        return str5 + "&source=" + str3;
    }

    public final boolean rJCQt16(H5Event h5Event, Activity activity) throws JSONException {
        if (!(activity instanceof TransparentPhoenixActivity)) {
            sendCustomErrorMessage(h5Event, Fi.AAnYcst.INVALID_PARAM, "Popup is not presented");
            return false;
        }
        JSONObject params = h5Event.getParams();
        boolean zOptBoolean = params != null ? params.optBoolean("keepAlive") : false;
        PhoenixManager.sendDataOnSubscribeEvent("showPhoenixPopup", params != null ? params.optJSONObject("result") : null, activity);
        if (zOptBoolean) {
            return true;
        }
        PhoenixManager.unRegisterAlwaysActiveReceiver("showPhoenixPopup", activity);
        activity.finish();
        return true;
    }
}
