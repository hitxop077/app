package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class ZQB7k extends net.one97.paytm.phoenix.core.AAnYcst {
    public String fdmP9GD;
    public String gmzPK;
    public final String njNibPNp;
    public Fi.RFQ3AA8 vo5p9AUA;
    public String xINpNt2d;
    public String zYD7SXW6;

    public ZQB7k() {
        super("paytmGetLoginType");
        this.njNibPNp = "PaytmPhoenixLoginType";
        this.gmzPK = "loggedInType";
        this.zYD7SXW6 = "deviceBinded";
        this.xINpNt2d = "loggedInWithPassword";
        this.fdmP9GD = "loggedInWithOTP";
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidEvent(event, bridgeContext)) {
            return true;
        }
        this.vo5p9AUA = bridgeContext;
        Activity activity = event.getActivity();
        if (activity == null || !Intrinsics.areEqual(event.getBridgeName(), "paytmGetLoginType") || PaytmPhoenixCommonUtil.Companion.osx7Pl0E(PaytmPhoenixCommonUtil.eszJ2B0a, event, getArchServiceProviderImpl(), activity, null, false, 24, null)) {
            return true;
        }
        mTWLV(event);
        return true;
    }

    public final void mTWLV(H5Event h5Event) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", true);
        String str = this.gmzPK;
        Activity activity = h5Event.getActivity();
        jSONObject.put(str, activity != null ? yxejkub(activity) : null);
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, jSONObject, false, 4, null);
    }

    public final String yxejkub(Activity activity) {
        String strSVizei = p497q7.Lx1jI.sVizei(activity.getApplicationContext());
        if (strSVizei.equals(SDKConstants.DEVICE_BINDING_UI_LOGGER_EVENT) || strSVizei.equals("device_binding_intervene") || strSVizei.equals("device_binding_otp")) {
            return this.zYD7SXW6;
        }
        return net.one97.paytm.utils.PGzD6265.bsO5Vo(activity) ? this.xINpNt2d : this.fdmP9GD;
    }
}
