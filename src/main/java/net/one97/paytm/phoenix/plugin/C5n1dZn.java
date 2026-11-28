package net.one97.paytm.phoenix.plugin;

import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class C5n1dZn extends net.one97.paytm.phoenix.core.AAnYcst {
    public C5n1dZn() {
        super("paytmChangeWebSetting");
    }

    public static final void mTWLV(C5n1dZn c5n1dZn, Boolean bool, H5Event h5Event) throws JSONException {
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        Pi.MY3jR archServiceProviderImpl = c5n1dZn.getArchServiceProviderImpl();
        if (archServiceProviderImpl != null && (mY3jRDUI84 = archServiceProviderImpl.dUI84()) != null) {
            mY3jRDUI84.eTQUrp(bool.booleanValue());
        }
        c5n1dZn.addDataInResult("success", Boolean.TRUE);
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(c5n1dZn, h5Event, null, false, 6, null);
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        return rJCQt16(event);
    }

    public final boolean rJCQt16(final H5Event event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        if (isValidParam(event)) {
            JSONObject params = event.getParams();
            final Boolean boolValueOf = params != null ? Boolean.valueOf(params.optBoolean("mediaPlaybackRequiresUserGesture")) : null;
            if (boolValueOf != null) {
                FragmentActivity containerActivity = getContainerActivity();
                if (containerActivity == null) {
                    return false;
                }
                containerActivity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.phoenix.plugin.Qx6rZux1
                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        C5n1dZn.mTWLV(this.njNibPNp, boolValueOf, event);
                    }
                });
                return true;
            }
            Fi.AAnYcst aAnYcst = Fi.AAnYcst.INVALID_PARAM;
            sendError(event, aAnYcst, aAnYcst.toString());
        }
        return false;
    }
}
