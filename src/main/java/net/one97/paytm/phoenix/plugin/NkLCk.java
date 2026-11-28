package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import java.util.Observable;
import java.util.Observer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PhoenixNavigationClassProvider;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class NkLCk extends net.one97.paytm.phoenix.core.AAnYcst {
    public NkLCk() {
        super("paytmNavigateTo");
    }

    public static final void rJCQt16(NkLCk nkLCk, H5Event h5Event, Observable observable, Object obj) {
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(nkLCk, h5Event, obj, false, 4, null);
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (isValidParam(event)) {
            Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
            String name = PhoenixNavigationClassProvider.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            PhoenixNavigationClassProvider phoenixNavigationClassProvider = (PhoenixNavigationClassProvider) jqavhAXYSYCVY.eszJ2B0a(name);
            if (phoenixNavigationClassProvider == null) {
                sendError(event, Fi.AAnYcst.FORBIDDEN, "No implementation for 'NavigationProvider'");
                return false;
            }
            FragmentActivity containerActivity = getContainerActivity();
            if (containerActivity != null) {
                return mTWLV(event, phoenixNavigationClassProvider, containerActivity);
            }
        }
        return false;
    }

    public final boolean mTWLV(final H5Event h5Event, PhoenixNavigationClassProvider phoenixNavigationClassProvider, Activity activity) throws JSONException {
        JSONObject jSONObject;
        H5Event h5Event2;
        Ni.MY3jR mY3jREszJ2B0a;
        Pi.MY3jR archServiceProviderImpl;
        Oi.MY3jR mY3jRQ1ORKN;
        Pi.MY3jR archServiceProviderImpl2;
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableOZ7qYn;
        Oi.AAnYcst aAnYcstOZ7qYn2;
        Observable observableOZ7qYn2;
        Bundle bundle = new Bundle();
        JSONObject params = h5Event.getParams();
        Boolean boolValueOf = null;
        String strOptString = params != null ? params.optString("navigateTo") : null;
        Object objOpt = params != null ? params.opt("clearBackStack") : null;
        Boolean bool = objOpt instanceof Boolean ? (Boolean) objOpt : null;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        Object objOpt2 = params != null ? params.opt("finishThis") : null;
        Boolean bool2 = objOpt2 instanceof Boolean ? (Boolean) objOpt2 : null;
        boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
        Object objOpt3 = params != null ? params.opt("expectingResultBack") : null;
        Boolean bool3 = objOpt3 instanceof Boolean ? (Boolean) objOpt3 : null;
        boolean zBooleanValue3 = bool3 != null ? bool3.booleanValue() : true;
        if (params == null || (jSONObject = params.optJSONObject("data")) == null) {
            jSONObject = new JSONObject();
        }
        PhoenixCommonUtils.eszJ2B0a.ivfTYNl(jSONObject, bundle);
        if (strOptString == null || StringsKt.isBlank(strOptString)) {
            sendError(h5Event, Fi.AAnYcst.INVALID_PARAM, "invalid params");
            return false;
        }
        if (phoenixNavigationClassProvider != null) {
            Pi.MY3jR archServiceProviderImpl3 = getArchServiceProviderImpl();
            if (archServiceProviderImpl3 != null && (aAnYcstOZ7qYn2 = archServiceProviderImpl3.oZ7qYn()) != null && (observableOZ7qYn2 = aAnYcstOZ7qYn2.oZ7qYn()) != null) {
                observableOZ7qYn2.deleteObservers();
            }
            if (zBooleanValue3 && (archServiceProviderImpl2 = getArchServiceProviderImpl()) != null && (aAnYcstOZ7qYn = archServiceProviderImpl2.oZ7qYn()) != null && (observableOZ7qYn = aAnYcstOZ7qYn.oZ7qYn()) != null) {
                observableOZ7qYn.addObserver(new Observer() { // from class: net.one97.paytm.phoenix.plugin.JYfojWs
                    @Override // java.util.Observer
                    public final void update(Observable observable, Object obj) {
                        NkLCk.rJCQt16(this.eszJ2B0a, h5Event, observable, obj);
                    }
                });
            }
        }
        Pi.MY3jR archServiceProviderImpl4 = getArchServiceProviderImpl();
        if (archServiceProviderImpl4 != null && (mY3jREszJ2B0a = archServiceProviderImpl4.eszJ2B0a()) != null && (archServiceProviderImpl = getArchServiceProviderImpl()) != null && (mY3jRQ1ORKN = archServiceProviderImpl.q1ORKN()) != null && phoenixNavigationClassProvider != null) {
            boolValueOf = Boolean.valueOf(phoenixNavigationClassProvider.navigateTo(mY3jRQ1ORKN, mY3jREszJ2B0a, strOptString, bundle, zBooleanValue, zBooleanValue2));
        }
        if (strOptString.equals("openPaytmSettingScreen")) {
            addDataInResult("success", Boolean.TRUE);
            h5Event2 = h5Event;
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event2, null, false, 6, null);
        } else {
            h5Event2 = h5Event;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            return true;
        }
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY("PaytmH5", "navigation class cannot be null");
        sendError(h5Event2, Fi.AAnYcst.NOT_FOUND, "cannot navigate");
        return false;
    }
}
