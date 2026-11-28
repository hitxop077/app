package net.one97.paytm.dynamic.module.mall.communicator.h5;

import Fi.RFQ3AA8;
import android.app.Activity;
import android.content.Intent;
import android.provider.Settings;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.dynamic.module.mall.communicator.helper.MallSendGTMTag;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.core.AAnYcst;
import net.one97.storefront.utils.GAUtil;
import org.json.JSONException;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/dynamic/module/mall/communicator/h5/H5LocationPlugin;", "Lnet/one97/paytm/phoenix/core/AAnYcst;", "<init>", "()V", "LFi/RFQ3AA8;", "bridgeContext", "Lnet/one97/paytm/phoenix/api/H5Event;", GAUtil.EVENT, "", "handleLocationEvent", "(LFi/RFQ3AA8;Lnet/one97/paytm/phoenix/api/H5Event;)V", "", "handleEvent", "(Lnet/one97/paytm/phoenix/api/H5Event;LFi/RFQ3AA8;)Z", "Landroid/app/Activity;", "activity", "checkLocationSetting", "(Landroid/app/Activity;)V", "", RkpDetection.RKP_TAG, "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "setTAG", "(Ljava/lang/String;)V", "Companion", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class H5LocationPlugin extends AAnYcst {
    public static final int MP_LOCATION_SETTING_REQUEST_CODE = 20022;
    private static RFQ3AA8 mBridgeContext;
    private static H5Event mH5Event;
    private String TAG;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/dynamic/module/mall/communicator/h5/H5LocationPlugin$Companion;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "isGPSEnabled", "(Landroid/app/Activity;)Z", "Lorg/json/JSONObject;", "handleLocationServiceResult", "(Landroid/app/Activity;)Lorg/json/JSONObject;", "", "sendLocationServiceResult", "(Landroid/app/Activity;)V", "LFi/RFQ3AA8;", "mBridgeContext", "LFi/RFQ3AA8;", "Lnet/one97/paytm/phoenix/api/H5Event;", "mH5Event", "Lnet/one97/paytm/phoenix/api/H5Event;", "", "MP_LOCATION_SETTING_REQUEST_CODE", "I", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final JSONObject handleLocationServiceResult(Activity activity) throws JSONException {
            boolean zIsGPSEnabled = isGPSEnabled(activity);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", zIsGPSEnabled);
            return jSONObject;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isGPSEnabled(Activity activity) {
            return Settings.Secure.getInt(activity.getContentResolver(), "location_mode") != 0;
        }

        @JvmStatic
        public final void sendLocationServiceResult(Activity activity) throws JSONException {
            H5Event h5Event;
            RFQ3AA8 rfq3aa8;
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (H5LocationPlugin.mBridgeContext == null || (h5Event = H5LocationPlugin.mH5Event) == null) {
                return;
            }
            JSONObject jSONObjectHandleLocationServiceResult = H5LocationPlugin.INSTANCE.handleLocationServiceResult(activity);
            if (jSONObjectHandleLocationServiceResult != null && (rfq3aa8 = H5LocationPlugin.mBridgeContext) != null) {
                rfq3aa8.zDWsfFRp(h5Event, jSONObjectHandleLocationServiceResult);
            }
            H5LocationPlugin.mBridgeContext = null;
        }

        private Companion() {
        }
    }

    public H5LocationPlugin() {
        super(CJRConstants.KEY_ACTION_LOCATION_BRIDGE);
        this.TAG = "H5LocationPlugin";
    }

    private final void handleLocationEvent(RFQ3AA8 bridgeContext, H5Event event) throws JSONException {
        if (bridgeContext != null) {
            mBridgeContext = bridgeContext;
            Activity activity = event.getActivity();
            if (activity != null) {
                checkLocationSetting(activity);
            }
        }
    }

    @JvmStatic
    public static final void sendLocationServiceResult(Activity activity) throws JSONException {
        INSTANCE.sendLocationServiceResult(activity);
    }

    public final void checkLocationSetting(Activity activity) throws JSONException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            Companion companion = INSTANCE;
            if (companion.isGPSEnabled(activity)) {
                companion.sendLocationServiceResult(activity);
            } else {
                activity.startActivityForResult(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"), MP_LOCATION_SETTING_REQUEST_CODE);
            }
        } catch (Settings.SettingNotFoundException e10) {
            e10.getMessage();
        }
    }

    public final String getTAG() {
        return this.TAG;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003b  */
    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, RFQ3AA8 bridgeContext) {
        String strOptString;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        try {
            if (event.getActivity() == null) {
                return false;
            }
            mH5Event = event;
            handleLocationEvent(bridgeContext, event);
            if (event.getParams() != null) {
                JSONObject params = event.getParams();
                if (params != null ? params.has("action") : false) {
                    JSONObject params2 = event.getParams();
                    strOptString = params2 != null ? params2.optString("action") : null;
                } else {
                    strOptString = "";
                }
            } else {
                strOptString = "";
            }
            MallSendGTMTag.sendPluginCustomPulse("H5LocationPlugin", strOptString);
        } catch (Exception e10) {
            e10.getMessage();
        }
        return super.handleEvent(event, bridgeContext);
    }

    public final void setTAG(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.TAG = str;
    }
}
