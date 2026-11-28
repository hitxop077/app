package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import android.provider.Settings;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.api.H5Event;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class KeEzd6Yp extends net.one97.paytm.phoenix.core.AAnYcst {
    public static final MY3jR njNibPNp = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public KeEzd6Yp() {
        super("screenBrightness");
    }

    public static final void bsO5Vo(Activity activity) {
        WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
        Intrinsics.checkNotNullExpressionValue(attributes, "getAttributes(...)");
        attributes.screenBrightness = -1.0f;
        activity.getWindow().setAttributes(attributes);
    }

    public static final void eImdmIyv(Activity activity) {
        WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
        Intrinsics.checkNotNullExpressionValue(attributes, "getAttributes(...)");
        attributes.screenBrightness = 1.0f;
        activity.getWindow().setAttributes(attributes);
        activity.getWindow().addFlags(128);
    }

    public static /* synthetic */ void eTQUrp(KeEzd6Yp keEzd6Yp, H5Event h5Event, Activity activity, Double d10, boolean z10, int i10, Object obj) throws JSONException {
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        keEzd6Yp.mK94T(h5Event, activity, d10, z10);
    }

    public static final void nyeBEo(Double d10, Activity activity) {
        if (d10 != null) {
            WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
            Intrinsics.checkNotNullExpressionValue(attributes, "getAttributes(...)");
            attributes.screenBrightness = (float) d10.doubleValue();
            activity.getWindow().setAttributes(attributes);
            activity.getWindow().addFlags(4);
        }
    }

    public final void c1pvtY(H5Event h5Event, final Activity activity) throws JSONException {
        H5Event h5Event2;
        try {
            activity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.phoenix.plugin.S9Hj6Bxi
                @Override // java.lang.Runnable
                public final void run() {
                    KeEzd6Yp.eImdmIyv(activity);
                }
            });
            addDataInResult("success", Boolean.TRUE);
            h5Event2 = h5Event;
            try {
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event2, null, false, 6, null);
            } catch (Exception e10) {
                e = e10;
                String message = e.getMessage();
                if (message != null) {
                    sendCustomErrorMessage(h5Event2, Fi.AAnYcst.UNKNOWN_ERROR, message);
                }
            }
        } catch (Exception e11) {
            e = e11;
            h5Event2 = h5Event;
        }
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        FragmentActivity containerActivity;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidParam(event) || (containerActivity = getContainerActivity()) == null) {
            return false;
        }
        return oyaOvpOs(event, containerActivity);
    }

    public final boolean jAM6dcNA(Double d10) {
        return d10 != null && RangesKt.rangeTo(0.1d, 1.0d).contains(d10);
    }

    public final boolean jdF33N(String str) {
        return StringsKt.equals$default(str, "setBrightness", false, 2, null) || StringsKt.equals$default(str, "resetBrightness", false, 2, null);
    }

    public final void mK94T(H5Event h5Event, final Activity activity, final Double d10, boolean z10) throws JSONException {
        H5Event h5Event2;
        try {
            activity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.phoenix.plugin.PxxW8Q1
                @Override // java.lang.Runnable
                public final void run() {
                    KeEzd6Yp.nyeBEo(d10, activity);
                }
            });
            if (!z10) {
                return;
            }
            addDataInResult("success", Boolean.TRUE);
            h5Event2 = h5Event;
            try {
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event2, null, false, 6, null);
                return;
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Exception e11) {
            e = e11;
            h5Event2 = h5Event;
        }
        String message = e.getMessage();
        if (message != null) {
            sendCustomErrorMessage(h5Event2, Fi.AAnYcst.UNKNOWN_ERROR, message);
        }
    }

    public final void n84TFkA9(H5Event h5Event, final Activity activity) throws JSONException {
        H5Event h5Event2;
        try {
            mK94T(h5Event, activity, Double.valueOf(rtsRj(activity)), false);
            activity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.phoenix.plugin.KPH7ZX6
                @Override // java.lang.Runnable
                public final void run() {
                    KeEzd6Yp.bsO5Vo(activity);
                }
            });
            addDataInResult("success", Boolean.TRUE);
            h5Event2 = h5Event;
            try {
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event2, null, false, 6, null);
            } catch (Exception e10) {
                e = e10;
                String message = e.getMessage();
                if (message != null) {
                    sendCustomErrorMessage(h5Event2, Fi.AAnYcst.UNKNOWN_ERROR, message);
                }
            }
        } catch (Exception e11) {
            e = e11;
            h5Event2 = h5Event;
        }
    }

    public final boolean oyaOvpOs(H5Event h5Event, Activity activity) throws JSONException {
        H5Event h5Event2;
        Activity activity2;
        JSONObject params = h5Event.getParams();
        String strOptString = params != null ? params.optString("funcName") : null;
        if (!jdF33N(strOptString)) {
            sendCustomErrorMessage(h5Event, Fi.AAnYcst.INVALID_PARAM, "invalid funcName value!");
            return false;
        }
        if (!StringsKt.equals(strOptString, "setBrightness", true)) {
            h5Event2 = h5Event;
            activity2 = activity;
        } else if (wtGiK9b(params)) {
            Double dValueOf = params != null ? Double.valueOf(params.optDouble("brightness")) : null;
            if (!jAM6dcNA(dValueOf)) {
                sendCustomErrorMessage(h5Event, Fi.AAnYcst.INVALID_PARAM, "invalid brightness value!");
                return false;
            }
            h5Event2 = h5Event;
            activity2 = activity;
            eTQUrp(this, h5Event2, activity2, dValueOf, false, 8, null);
        } else {
            h5Event2 = h5Event;
            activity2 = activity;
            c1pvtY(h5Event2, activity2);
        }
        if (StringsKt.equals(strOptString, "resetBrightness", true)) {
            n84TFkA9(h5Event2, activity2);
        }
        return true;
    }

    public final double rtsRj(Activity activity) throws Settings.SettingNotFoundException {
        int i10 = Settings.System.getInt(activity.getContentResolver(), "screen_brightness");
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixBrightness", "SCREEN_BRIGHTNESS value: " + i10);
        return sMxPLer(i10);
    }

    public final double sMxPLer(int i10) {
        double d10 = ((double) i10) / ((double) 255);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d10)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return Double.parseDouble(str);
    }

    public final boolean wtGiK9b(JSONObject jSONObject) {
        return jSONObject != null && jSONObject.has("brightness");
    }
}
