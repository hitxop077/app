package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import android.media.AudioManager;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class D4KLUvX extends net.one97.paytm.phoenix.core.AAnYcst {
    public final String njNibPNp;

    public D4KLUvX() {
        super("paytmGetPhoneSettings");
        this.njNibPNp = D4KLUvX.class.getSimpleName();
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidParam(event)) {
            return true;
        }
        FragmentActivity containerActivity = getContainerActivity();
        if (containerActivity == null) {
            return false;
        }
        yxejkub(event, containerActivity, bridgeContext);
        return true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void yxejkub(H5Event h5Event, Activity activity, Fi.RFQ3AA8 rfq3aa8) throws JSONException {
        JSONObject params = h5Event.getParams();
        String strOptString = params != null ? params.optString("funcName") : null;
        if (strOptString != null) {
            switch (strOptString.hashCode()) {
                case -1679670739:
                    if (strOptString.equals("isMicrophoneMute")) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            Object systemService = activity.getSystemService("audio");
                            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
                            jSONObject.put("success", true);
                            jSONObject.put("is_microphone_mute", ((AudioManager) systemService).isMicrophoneMute());
                            break;
                        } catch (Exception unused) {
                            jSONObject.put("success", false);
                            jSONObject.put("message", "something went wrong!");
                        }
                        rfq3aa8.zDWsfFRp(h5Event, jSONObject);
                        return;
                    }
                    break;
                case -687355905:
                    if (strOptString.equals("getSignalStrength")) {
                        return;
                    }
                    break;
                case 779545478:
                    if (strOptString.equals("getDeviceVolume")) {
                        net.one97.paytm.phoenix.util.IJQvNt iJQvNt = new net.one97.paytm.phoenix.util.IJQvNt(activity);
                        int iELbhX59K = iJQvNt.eLbhX59K();
                        int iAXYSYCVY = iJQvNt.aXYSYCVY();
                        int iEszJ2B0a = iJQvNt.eszJ2B0a();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("success", true);
                        jSONObject2.put("ringer_volume", iELbhX59K);
                        jSONObject2.put("media_volume", iAXYSYCVY);
                        jSONObject2.put("call_volume", iEszJ2B0a);
                        rfq3aa8.zDWsfFRp(h5Event, jSONObject2);
                        return;
                    }
                    break;
                case 1129509320:
                    if (strOptString.equals("getPhoneCallStatus")) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("success", true);
                        jSONObject3.put("is_phone_call_in_progress", p585t5.JQAVH.eszJ2B0a.mTWLV(activity));
                        rfq3aa8.zDWsfFRp(h5Event, jSONObject3);
                        return;
                    }
                    break;
                case 1660880403:
                    if (strOptString.equals("auto_fill")) {
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("success", true);
                        jSONObject4.put("auto_fill", net.one97.paytm.recharge.AliKj1I.eszJ2B0a.aXYSYCVY(activity));
                        rfq3aa8.zDWsfFRp(h5Event, jSONObject4);
                        return;
                    }
                    break;
                case 1690298002:
                    if (strOptString.equals("setDeviceVolume")) {
                        net.one97.paytm.phoenix.util.IJQvNt iJQvNt2 = new net.one97.paytm.phoenix.util.IJQvNt(activity);
                        JSONObject params2 = h5Event.getParams();
                        JSONObject jSONObjectOptJSONObject = params2 != null ? params2.optJSONObject("data") : null;
                        Integer numValueOf = jSONObjectOptJSONObject != null ? Integer.valueOf(jSONObjectOptJSONObject.optInt("ringer_volume", -1)) : null;
                        Integer numValueOf2 = jSONObjectOptJSONObject != null ? Integer.valueOf(jSONObjectOptJSONObject.optInt("media_volume", -1)) : null;
                        Integer numValueOf3 = jSONObjectOptJSONObject != null ? Integer.valueOf(jSONObjectOptJSONObject.optInt("call_volume", -1)) : null;
                        Boolean boolValueOf = jSONObjectOptJSONObject != null ? Boolean.valueOf(jSONObjectOptJSONObject.optBoolean("set_max_ringer_volume", false)) : null;
                        Boolean boolValueOf2 = jSONObjectOptJSONObject != null ? Boolean.valueOf(jSONObjectOptJSONObject.optBoolean("set_max_media_volume", false)) : null;
                        Boolean boolValueOf3 = jSONObjectOptJSONObject != null ? Boolean.valueOf(jSONObjectOptJSONObject.optBoolean("set_max_call_volume", false)) : null;
                        JSONObject jSONObject5 = new JSONObject();
                        if (numValueOf == null && numValueOf2 == null && numValueOf3 == null) {
                            jSONObject5.put("success", false);
                        } else {
                            jSONObject5.put("success", true);
                        }
                        if (numValueOf3 != null && numValueOf3.intValue() != -1) {
                            iJQvNt2.zDWsfFRp(numValueOf3.intValue());
                            jSONObject5.put("Call volume set", true);
                        }
                        Boolean bool = Boolean.TRUE;
                        if (Intrinsics.areEqual(boolValueOf3, bool)) {
                            iJQvNt2.ivfTYNl();
                            jSONObject5.put("Call volume set to max", true);
                        }
                        if (numValueOf != null && numValueOf.intValue() != -1) {
                            iJQvNt2.rjljd6i(numValueOf.intValue());
                            jSONObject5.put("Ringer volume set", true);
                        }
                        if (Intrinsics.areEqual(boolValueOf, bool)) {
                            iJQvNt2.dUI84();
                            jSONObject5.put("Ringer volume set to max", true);
                        }
                        if (numValueOf2 != null && numValueOf2.intValue() != -1) {
                            iJQvNt2.oZ7qYn(numValueOf2.intValue());
                            jSONObject5.put("Media volume set", true);
                        }
                        if (Intrinsics.areEqual(boolValueOf2, bool)) {
                            iJQvNt2.osx7Pl0E();
                            jSONObject5.put("Media volume set to max", true);
                        }
                        rfq3aa8.zDWsfFRp(h5Event, jSONObject5);
                        return;
                    }
                    break;
            }
        }
        PaytmPhoenixCommonUtil.eszJ2B0a.sMxPLer(h5Event, Fi.AAnYcst.INVALID_PARAM, "invalid function name", rfq3aa8);
    }
}
