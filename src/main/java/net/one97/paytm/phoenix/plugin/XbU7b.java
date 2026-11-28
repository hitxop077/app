package net.one97.paytm.phoenix.plugin;

import android.graphics.Color;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.data.BottomNavigationBarConfig;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class XbU7b extends net.one97.paytm.phoenix.core.AAnYcst {
    public XbU7b() {
        super("changeBottomBarColor");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidParam(event)) {
            return false;
        }
        JSONObject params = event.getParams();
        String strOptString = params != null ? params.optString("bottomBarColor") : null;
        if (strOptString != null && !StringsKt.isBlank(strOptString)) {
            return yxejkub(event);
        }
        sendCustomErrorMessage(event, Fi.AAnYcst.INVALID_PARAM, "Invalid bottom bar color");
        return false;
    }

    public final boolean yxejkub(H5Event h5Event) throws JSONException {
        H5Event h5Event2;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        try {
            JSONObject params = h5Event.getParams();
            int color = Color.parseColor(params != null ? params.optString("bottomBarColor") : null);
            JSONObject params2 = h5Event.getParams();
            BottomNavigationBarConfig bottomNavigationBarConfig = new BottomNavigationBarConfig(color, params2 != null ? params2.optBoolean("lightBottomBar", true) : true);
            Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
            if (archServiceProviderImpl != null && (mY3jRDUI84 = archServiceProviderImpl.dUI84()) != null) {
                mY3jRDUI84.d3penA(bottomNavigationBarConfig);
            }
            addDataInResult("success", Boolean.TRUE);
            h5Event2 = h5Event;
            try {
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event2, null, false, 6, null);
                return true;
            } catch (Exception e10) {
                e = e10;
                sendCustomErrorMessage(h5Event2, Fi.AAnYcst.INVALID_PARAM, e.toString());
                logException(e);
                return false;
            }
        } catch (Exception e11) {
            e = e11;
            h5Event2 = h5Event;
        }
    }
}
