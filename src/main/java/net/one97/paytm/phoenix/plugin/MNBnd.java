package net.one97.paytm.phoenix.plugin;

import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MNBnd extends net.one97.paytm.phoenix.core.AAnYcst implements Fi.GU39Hcg {
    public MNBnd() {
        super("PaytmSetScreenshotStatus");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void jAM6dcNA(Ref.ObjectRef objectRef, FragmentActivity fragmentActivity, Ref.ObjectRef objectRef2) {
        PhoenixAppUtilityProvider phoenixAppUtilityProvider = (PhoenixAppUtilityProvider) objectRef.element;
        if (phoenixAppUtilityProvider != null) {
            phoenixAppUtilityProvider.handleScreenshotMode(fragmentActivity, (String) objectRef2.element);
        }
    }

    public static final void rJCQt16(Ref.ObjectRef objectRef, FragmentActivity fragmentActivity) {
        if (Intrinsics.areEqual(objectRef.element, Boolean.FALSE)) {
            fragmentActivity.getWindow().setFlags(8192, 8192);
        } else {
            fragmentActivity.getWindow().clearFlags(8192);
        }
    }

    @Override // Fi.HicDZW
    public int aXYSYCVY() {
        return Fi.GU39Hcg.MY3jR.eszJ2B0a(this);
    }

    @Override // Fi.HicDZW
    public boolean dUI84(H5Event h5Event, Fi.RFQ3AA8 rfq3aa8) {
        return Fi.GU39Hcg.MY3jR.aXYSYCVY(this, h5Event, rfq3aa8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        final FragmentActivity containerActivity;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidParam(event) || (containerActivity = getContainerActivity()) == null) {
            return false;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        JSONObject params = event.getParams();
        if (params != null && params.has("isEnable")) {
            JSONObject params2 = event.getParams();
            if ((params2 != null ? params2.get("isEnable") : null) instanceof Boolean) {
                JSONObject params3 = event.getParams();
                objectRef.element = params3 != null ? params3.get("isEnable") : 0;
            }
        }
        if (objectRef.element == 0) {
            sendError(event, Fi.AAnYcst.INVALID_PARAM, "Key not found");
            return false;
        }
        containerActivity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.phoenix.plugin.FOuNY
            @Override // java.lang.Runnable
            public final void run() {
                MNBnd.rJCQt16(objectRef, containerActivity);
            }
        });
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, event, "success", false, 4, null);
        return true;
    }

    @Override // Fi.HicDZW
    public boolean oZ7qYn(H5Event h5Event, Fi.RFQ3AA8 rfq3aa8) {
        return Fi.GU39Hcg.MY3jR.eLbhX59K(this, h5Event, rfq3aa8);
    }

    @Override // Fi.HicDZW
    public boolean rjljd6i(H5Event h5Event, Fi.RFQ3AA8 rfq3aa8) {
        return Fi.GU39Hcg.MY3jR.zDWsfFRp(this, h5Event, rfq3aa8);
    }

    public final boolean rtsRj(String str) {
        return str.equals("allowed") || str.equals("restricted") || str.equals("secured");
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.Object] */
    @Override // Fi.HicDZW
    public boolean zDWsfFRp(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        final FragmentActivity containerActivity;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (isValidParam(event) && (containerActivity = getContainerActivity()) != null) {
            JSONObject params = event.getParams();
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "allowed";
            if (params != null && params.has("screenshotMode") && !TextUtils.isEmpty(params.getString("screenshotMode"))) {
                String string = params.getString("screenshotMode");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (rtsRj(string)) {
                    objectRef.element = params.getString("screenshotMode").toString();
                    final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                    Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name = PhoenixAppUtilityProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    objectRef2.element = jqavhAXYSYCVY.eszJ2B0a(name);
                    containerActivity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.phoenix.plugin.C7hy1o
                        @Override // java.lang.Runnable
                        public final void run() {
                            MNBnd.jAM6dcNA(objectRef2, containerActivity, objectRef);
                        }
                    });
                    net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, event, "success", false, 4, null);
                    return true;
                }
            }
            sendError(event, Fi.AAnYcst.INVALID_PARAM, "Pass the valid input");
            return false;
        }
        return false;
    }
}
