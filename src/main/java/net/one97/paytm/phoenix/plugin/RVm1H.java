package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import org.json.JSONException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RVm1H extends net.one97.paytm.phoenix.core.AAnYcst {
    public RVm1H() {
        super("exitSession", "popWindow", "back");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (isValidUIContext(event) && event.getActivity() != null) {
            return yxejkub(event);
        }
        return false;
    }

    public final boolean yxejkub(H5Event h5Event) throws JSONException {
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI85;
        String action$phoenix_release = h5Event.getAction$phoenix_release();
        if (action$phoenix_release == null) {
            return false;
        }
        int iHashCode = action$phoenix_release.hashCode();
        if (iHashCode == -1480738399) {
            if (!action$phoenix_release.equals("popWindow")) {
                return false;
            }
            addDataInResult("success", Boolean.TRUE);
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
            Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
            if (archServiceProviderImpl != null && (mY3jRDUI84 = archServiceProviderImpl.dUI84()) != null) {
                mY3jRDUI84.sMxPLer();
            }
            return true;
        }
        if (iHashCode != -62225512) {
            if (iHashCode != 3015911 || !action$phoenix_release.equals("back")) {
                return false;
            }
            Pi.MY3jR archServiceProviderImpl2 = getArchServiceProviderImpl();
            if (archServiceProviderImpl2 != null && (mY3jRDUI85 = archServiceProviderImpl2.dUI84()) != null) {
                mY3jRDUI85.dUI84(new W7Cnq5(h5Event.getCallbackId(), Intrinsics.areEqual(p497q7.SFMiYa.AUTOMATIC_SUBSCRIBE, h5Event.getMsgType())));
            }
            return true;
        }
        if (!action$phoenix_release.equals("exitSession")) {
            return false;
        }
        addDataInResult("success", Boolean.TRUE);
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
        Intent intent = new Intent("PHOENIX_EXIT_SESSION_INTENT");
        Activity activity = h5Event.getActivity();
        if (activity != null) {
            aedbszp.MY3jR.aXYSYCVY(activity).zDWsfFRp(intent);
        }
        return true;
    }
}
