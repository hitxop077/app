package net.one97.paytm.phoenix.plugin;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class EcP69 extends net.one97.paytm.phoenix.core.AAnYcst {
    public static final MY3jR vo5p9AUA = new MY3jR(null);
    public final String njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public EcP69() {
        super("sendHawkeyeEvent");
        this.njNibPNp = "PaytmPhoenixHawkeyeAnalyticsTrackingPlugin";
    }

    public static final void jAM6dcNA(net.one97.paytm.utils.PI2oT3rO.N1vNRFSd n1vNRFSd, Context context) {
        net.one97.paytm.utils.PI2oT3rO.qLLw0g(n1vNRFSd, net.one97.paytm.utils.PI2oT3rO.RFQ3AA8.LocalError.stringValue, context);
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        net.one97.paytm.utils.PI2oT3rO.N1vNRFSd n1vNRFSdMTWLV;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (getContainerActivity() == null) {
            return false;
        }
        if (!isValidParam(event)) {
            sendErrorWithAdditionalMessage(event, Fi.AAnYcst.INVALID_PARAM, "Please pass the valid input json");
            return false;
        }
        JSONObject params = event.getParams();
        JSONObject jSONObjectOptJSONObject = params != null ? params.optJSONObject("data") : null;
        if (!Si.MY3jR.uTIfLNK0(jSONObjectOptJSONObject)) {
            sendErrorWithAdditionalMessage(event, Fi.AAnYcst.INVALID_PARAM, "Please pass the valid input json");
            return false;
        }
        if (jSONObjectOptJSONObject == null || (n1vNRFSdMTWLV = mTWLV(jSONObjectOptJSONObject)) == null) {
            sendErrorWithAdditionalMessage(event, Fi.AAnYcst.INVALID_PARAM, "Please pass the valid input json");
            return false;
        }
        FragmentActivity containerActivity = getContainerActivity();
        if (containerActivity == null) {
            return false;
        }
        rJCQt16(n1vNRFSdMTWLV, containerActivity);
        addDataInResult("success", Boolean.TRUE);
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, event, null, false, 6, null);
        return true;
    }

    public final net.one97.paytm.utils.PI2oT3rO.N1vNRFSd mTWLV(JSONObject jSONObject) {
        net.one97.paytm.utils.PI2oT3rO.N1vNRFSd n1vNRFSd = new net.one97.paytm.utils.PI2oT3rO.N1vNRFSd();
        String strOptString = jSONObject.optString("verticalName");
        Intrinsics.checkNotNull(strOptString);
        if (strOptString.length() <= 0) {
            strOptString = null;
        }
        if (strOptString != null) {
            n1vNRFSd.vBYu1(strOptString);
        }
        String strOptString2 = jSONObject.optString("screenName");
        Intrinsics.checkNotNull(strOptString2);
        if (strOptString2.length() <= 0) {
            strOptString2 = null;
        }
        if (strOptString2 != null) {
            n1vNRFSd.qTUhfZ(strOptString2);
        }
        String strOptString3 = jSONObject.optString("flowName");
        Intrinsics.checkNotNull(strOptString3);
        if (strOptString3.length() <= 0) {
            strOptString3 = null;
        }
        if (strOptString3 != null) {
            n1vNRFSd.tV9jQB5(strOptString3);
        }
        String strOptString4 = jSONObject.optString("categoryId");
        Intrinsics.checkNotNull(strOptString4);
        if (strOptString4.length() <= 0) {
            strOptString4 = null;
        }
        if (strOptString4 != null) {
            n1vNRFSd.iQPti(strOptString4);
        }
        String strOptString5 = jSONObject.optString("mid");
        Intrinsics.checkNotNull(strOptString5);
        if (strOptString5.length() <= 0) {
            strOptString5 = null;
        }
        if (strOptString5 != null) {
            n1vNRFSd.bYzRfh(strOptString5);
        }
        String strOptString6 = jSONObject.optString("uri");
        Intrinsics.checkNotNull(strOptString6);
        if (strOptString6.length() <= 0) {
            strOptString6 = null;
        }
        if (strOptString6 != null) {
            n1vNRFSd.hykDcAq(strOptString6);
        }
        String strOptString7 = jSONObject.optString("customMessage");
        Intrinsics.checkNotNull(strOptString7);
        if (strOptString7.length() <= 0) {
            strOptString7 = null;
        }
        if (strOptString7 != null) {
            n1vNRFSd.pIeOLUO0(strOptString7);
        }
        String strOptString8 = jSONObject.optString("customMessage1");
        Intrinsics.checkNotNull(strOptString8);
        if (strOptString8.length() <= 0) {
            strOptString8 = null;
        }
        if (strOptString8 != null) {
            n1vNRFSd.cNOKsX(strOptString8);
        }
        String strOptString9 = jSONObject.optString("errorMsg");
        Intrinsics.checkNotNull(strOptString9);
        if (strOptString9.length() <= 0) {
            strOptString9 = null;
        }
        if (strOptString9 != null) {
            n1vNRFSd.pfHToxF(strOptString9);
        }
        if (jSONObject.has("responseCode")) {
            n1vNRFSd.iqeJCB(jSONObject.optInt("responseCode", 0));
        }
        String strOptString10 = jSONObject.optString("eventType");
        Intrinsics.checkNotNull(strOptString10);
        String str = strOptString10.length() > 0 ? strOptString10 : null;
        if (str != null) {
            n1vNRFSd.xAepMXB(str);
        }
        return n1vNRFSd;
    }

    public final void rJCQt16(final net.one97.paytm.utils.PI2oT3rO.N1vNRFSd n1vNRFSd, final Context context) {
        net.one97.paytm.utils.PNhZ1c.eszJ2B0a.execute(new Runnable() { // from class: net.one97.paytm.phoenix.plugin.SUkpKn2
            @Override // java.lang.Runnable
            public final void run() {
                EcP69.jAM6dcNA(n1vNRFSd, context);
            }
        });
    }
}
