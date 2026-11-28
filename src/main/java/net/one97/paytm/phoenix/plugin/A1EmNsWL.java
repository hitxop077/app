package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PhoenixDeepLinkHandlerProvider;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class A1EmNsWL extends net.one97.paytm.phoenix.core.AAnYcst {
    public A1EmNsWL() {
        super("paytmOpenDeeplink");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (isValidParam(event)) {
            Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
            String name = PhoenixDeepLinkHandlerProvider.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            PhoenixDeepLinkHandlerProvider phoenixDeepLinkHandlerProvider = (PhoenixDeepLinkHandlerProvider) jqavhAXYSYCVY.eszJ2B0a(name);
            if (phoenixDeepLinkHandlerProvider == null) {
                sendError(event, Fi.AAnYcst.FORBIDDEN, "No implementation found for 'DeepLinkProvider'");
                return false;
            }
            FragmentActivity containerActivity = getContainerActivity();
            if (containerActivity != null) {
                return yxejkub(event, phoenixDeepLinkHandlerProvider, containerActivity);
            }
        }
        return false;
    }

    public final boolean yxejkub(H5Event h5Event, PhoenixDeepLinkHandlerProvider phoenixDeepLinkHandlerProvider, Activity activity) throws JSONException {
        JSONObject params = h5Event.getParams();
        String strOptString = params != null ? params.optString("deeplink") : null;
        boolean zOptBoolean = params != null ? params.optBoolean("popWindow") : false;
        boolean zOptBoolean2 = params != null ? params.optBoolean(p497q7.SFMiYa.WX_POPTOROOT) : false;
        PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
        phoenixCommonUtils.nZaGFW(zOptBoolean2);
        if (strOptString == null || StringsKt.isBlank(strOptString)) {
            phoenixCommonUtils.nZaGFW(false);
            sendError(h5Event, Fi.AAnYcst.INVALID_PARAM, "invalid params");
            return false;
        }
        if (!phoenixDeepLinkHandlerProvider.handleDeeplink(activity, strOptString)) {
            phoenixCommonUtils.nZaGFW(false);
            sendError(h5Event, Fi.AAnYcst.NOT_FOUND, "cannot handle deeplink");
            return false;
        }
        if (zOptBoolean) {
            activity.finish();
        }
        addDataInResult("success", Boolean.TRUE);
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
        return true;
    }
}
