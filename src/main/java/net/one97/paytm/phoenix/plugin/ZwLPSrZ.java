package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PhoenixGenerateShortLinkProvider;
import net.one97.paytm.phoenix.provider.PhoenixGenerateShortLinkProviderCallback;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class ZwLPSrZ extends net.one97.paytm.phoenix.core.AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR implements PhoenixGenerateShortLinkProviderCallback {
        public final /* synthetic */ H5Event aXYSYCVY;

        public MY3jR(H5Event h5Event) {
            this.aXYSYCVY = h5Event;
        }

        @Override // net.one97.paytm.phoenix.provider.PhoenixGenerateShortLinkProviderCallback
        public void onResult(Object shortLink) throws JSONException {
            Intrinsics.checkNotNullParameter(shortLink, "shortLink");
            if ((shortLink instanceof String) && StringsKt.isBlank((CharSequence) shortLink)) {
                net.one97.paytm.phoenix.core.AAnYcst.sendError$default(ZwLPSrZ.this, this.aXYSYCVY, Fi.AAnYcst.UNKNOWN_ERROR, null, 4, null);
                return;
            }
            ZwLPSrZ.this.addDataInResult("success", Boolean.TRUE);
            ZwLPSrZ.this.addDataInResult("shortlink", shortLink);
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(ZwLPSrZ.this, this.aXYSYCVY, null, false, 6, null);
        }
    }

    public ZwLPSrZ() {
        super("paytmGenerateShortlink");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (isValidParam(event)) {
            Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
            String name = PhoenixGenerateShortLinkProvider.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            PhoenixGenerateShortLinkProvider phoenixGenerateShortLinkProvider = (PhoenixGenerateShortLinkProvider) jqavhAXYSYCVY.eszJ2B0a(name);
            if (phoenixGenerateShortLinkProvider == null) {
                sendError(event, Fi.AAnYcst.FORBIDDEN, "No implementation found for 'PhoenixGenerateShortLinkProvider'");
                return false;
            }
            FragmentActivity containerActivity = getContainerActivity();
            if (containerActivity != null) {
                return yxejkub(event, phoenixGenerateShortLinkProvider, containerActivity);
            }
        }
        return false;
    }

    public final boolean yxejkub(H5Event h5Event, PhoenixGenerateShortLinkProvider phoenixGenerateShortLinkProvider, Activity activity) throws JSONException {
        JSONObject params = h5Event.getParams();
        JSONObject jSONObjectOptJSONObject = params != null ? params.optJSONObject("parameters") : null;
        HashMap<String, String> map = new HashMap<>();
        if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject.length() == 0) {
            net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this, h5Event, Fi.AAnYcst.INVALID_PARAM, null, 4, null);
            return false;
        }
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, jSONObjectOptJSONObject.optString(next));
        }
        phoenixGenerateShortLinkProvider.generateShortLink(activity, map, new MY3jR(h5Event));
        return true;
    }
}
