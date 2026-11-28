package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class PNhZ1c extends net.one97.paytm.phoenix.core.AAnYcst {
    public final net.one97.paytm.smssdk.consent.LNd998w gmzPK;
    public Fi.RFQ3AA8 njNibPNp;
    public H5Event vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements net.one97.paytm.smssdk.consent.LNd998w {
        public MY3jR() {
        }

        @Override // net.one97.paytm.smssdk.consent.LNd998w
        public void aXYSYCVY(boolean z10, int i10, String str, String str2, String str3) throws JSONException {
            if (z10) {
                H5Event h5Event = PNhZ1c.this.vo5p9AUA;
                if (h5Event != null) {
                    PaytmPhoenixCommonUtil.eszJ2B0a.eTQUrp(h5Event, new JSONObject(), PNhZ1c.this.njNibPNp);
                    return;
                }
                return;
            }
            PaytmPhoenixCommonUtil.Companion companion = PaytmPhoenixCommonUtil.eszJ2B0a;
            H5Event h5Event2 = PNhZ1c.this.vo5p9AUA;
            Integer numValueOf = Integer.valueOf(i10);
            if (str3 == null) {
                str3 = "";
            }
            PaytmPhoenixCommonUtil.Companion.eImdmIyv(companion, h5Event2, numValueOf, str3, PNhZ1c.this.njNibPNp, null, null, 48, null);
        }

        @Override // net.one97.paytm.smssdk.consent.LNd998w
        public void eszJ2B0a(Map map, int i10, String str, String str2, String str3) throws JSONException {
            if (map != null && !map.isEmpty()) {
                H5Event h5Event = PNhZ1c.this.vo5p9AUA;
                if (h5Event != null) {
                    PaytmPhoenixCommonUtil.eszJ2B0a.eTQUrp(h5Event, new JSONObject(map), PNhZ1c.this.njNibPNp);
                    return;
                }
                return;
            }
            if (str3 == null) {
                str3 = "Unable to process your request";
            }
            PaytmPhoenixCommonUtil.Companion.eImdmIyv(PaytmPhoenixCommonUtil.eszJ2B0a, PNhZ1c.this.vo5p9AUA, Integer.valueOf(i10), str3, PNhZ1c.this.njNibPNp, null, null, 48, null);
        }
    }

    public PNhZ1c() {
        super("paytmGetConsent", "paytmUpdateConsent", "paytmStartSMSConsentFlow");
        this.gmzPK = new MY3jR();
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        String bridgeName;
        Object obj;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (isValidEvent(event, bridgeContext)) {
            this.njNibPNp = bridgeContext;
            this.vo5p9AUA = event;
            Activity activity = event.getActivity();
            if (activity != null && (bridgeName = event.getBridgeName()) != null) {
                int iHashCode = bridgeName.hashCode();
                if (iHashCode != 506902384) {
                    if (iHashCode != 539521904) {
                        if (iHashCode == 1881855973 && bridgeName.equals("paytmGetConsent")) {
                            JSONObject params = event.getParams();
                            obj = params != null ? params.get("consent_keys") : null;
                            if (obj == null) {
                                bridgeContext.dUI84(event, Fi.AAnYcst.UNKNOWN_ERROR.ordinal(), "Unable to process your request,Param Missing");
                                return false;
                            }
                            rJCQt16(activity, (JSONArray) obj);
                        }
                    } else if (bridgeName.equals("paytmUpdateConsent")) {
                        JSONObject params2 = event.getParams();
                        obj = params2 != null ? params2.get("consent_keys") : null;
                        if (obj == null) {
                            bridgeContext.dUI84(event, Fi.AAnYcst.UNKNOWN_ERROR.ordinal(), "Unable to process your request,Param Missing");
                            return false;
                        }
                        JSONArray jSONArray = (JSONArray) obj;
                        if (jSONArray.length() <= 1) {
                            bridgeContext.dUI84(event, Fi.AAnYcst.UNKNOWN_ERROR.ordinal(), "Unable to process your request,Two Param required as String and Boolean");
                            return false;
                        }
                        rtsRj(activity, jSONArray);
                    }
                } else if (bridgeName.equals("paytmStartSMSConsentFlow")) {
                    JSONObject params3 = event.getParams();
                    obj = params3 != null ? params3.get("input_keys") : null;
                    if (obj == null) {
                        bridgeContext.dUI84(event, Fi.AAnYcst.UNKNOWN_ERROR.ordinal(), "Unable to process your request,Param Missing");
                        return false;
                    }
                    JSONObject jSONObject = (JSONObject) obj;
                    if (!jSONObject.has("consentKey")) {
                        bridgeContext.dUI84(event, Fi.AAnYcst.UNKNOWN_ERROR.ordinal(), "Unable to process your request,Consent key is missing");
                        return false;
                    }
                    jAM6dcNA(activity, jSONObject);
                }
            }
        }
        return true;
    }

    public final void jAM6dcNA(Context context, JSONObject consentKeys) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(consentKeys, "consentKeys");
        Objects.toString(consentKeys);
        String string = consentKeys.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        net.one97.paytm.smssdk.JQAVH.eszJ2B0a.sVizei((FragmentActivity) context, string, this.gmzPK);
    }

    public final void rJCQt16(Context context, JSONArray consentKeys) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(consentKeys, "consentKeys");
        ArrayList arrayList = new ArrayList();
        int length = consentKeys.length() - 1;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                arrayList.add(consentKeys.getString(i10));
                if (i10 == length) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        net.one97.paytm.smssdk.JQAVH.eszJ2B0a.rjljd6i(context, arrayList, this.gmzPK);
    }

    public final void rtsRj(Context context, JSONArray consentKeys) throws JSONException {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(consentKeys, "consentKeys");
        if (consentKeys.get(1) instanceof Boolean) {
            Object obj = consentKeys.get(1);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
            zBooleanValue = ((Boolean) obj).booleanValue();
        } else {
            zBooleanValue = false;
        }
        net.one97.paytm.smssdk.JQAVH jqavh = net.one97.paytm.smssdk.JQAVH.eszJ2B0a;
        Object obj2 = consentKeys.get(0);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
        jqavh.yiLiUsMh(context, (String) obj2, zBooleanValue, this.gmzPK);
    }
}
