package net.one97.paytm.phoenix.plugin;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.data.PhoenixLoaderUIConfig;
import org.json.JSONException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class FjpcyPCD extends net.one97.paytm.phoenix.core.AAnYcst {
    public FjpcyPCD() {
        super("showLoading", "hideLoading", "paytmHideLoadingView");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        String action$phoenix_release;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI85;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidParam(event) || (action$phoenix_release = event.getAction$phoenix_release()) == null) {
            return false;
        }
        int iHashCode = action$phoenix_release.hashCode();
        if (iHashCode != 216239514) {
            if (iHashCode == 724809599) {
                if (!action$phoenix_release.equals("showLoading")) {
                    return false;
                }
                Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
                if (archServiceProviderImpl != null && (mY3jRDUI85 = archServiceProviderImpl.dUI84()) != null) {
                    mY3jRDUI85.eLbhX59K(new PhoenixLoaderUIConfig(0, false, false, null, 0.0f, null, 0.0f, null, 254, null));
                }
                addDataInResult("success", Boolean.TRUE);
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, event, null, false, 6, null);
                return true;
            }
            if (iHashCode != 955210750 || !action$phoenix_release.equals("paytmHideLoadingView")) {
                return false;
            }
        } else if (!action$phoenix_release.equals("hideLoading")) {
            return false;
        }
        Pi.MY3jR archServiceProviderImpl2 = getArchServiceProviderImpl();
        if (archServiceProviderImpl2 != null && (mY3jRDUI84 = archServiceProviderImpl2.dUI84()) != null) {
            mY3jRDUI84.egsKh();
        }
        addDataInResult("success", Boolean.TRUE);
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, event, null, false, 6, null);
        return true;
    }
}
