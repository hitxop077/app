package net.one97.paytm.phoenix.plugin;

import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import org.json.JSONException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class T7aDR extends net.one97.paytm.phoenix.core.AAnYcst {
    public T7aDR() {
        super("setLandscape", "setPortrait", "setAuto");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        FragmentActivity containerActivity;
        String action$phoenix_release;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (isValidParam(event) && (containerActivity = getContainerActivity()) != null && (action$phoenix_release = event.getAction$phoenix_release()) != null) {
            int iHashCode = action$phoenix_release.hashCode();
            if (iHashCode != -1576379875) {
                if (iHashCode != -1324931975) {
                    if (iHashCode == 1984433457 && action$phoenix_release.equals("setAuto")) {
                        containerActivity.setRequestedOrientation(10);
                        addDataInResult("success", Boolean.TRUE);
                        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, event, null, false, 6, null);
                        return true;
                    }
                } else if (action$phoenix_release.equals("setLandscape")) {
                    if (containerActivity.getResources().getConfiguration().orientation == 2) {
                        sendCustomErrorMessage(event, Fi.AAnYcst.INVALID_PARAM, "Orientation is already in landscape");
                        return false;
                    }
                    containerActivity.setRequestedOrientation(0);
                    addDataInResult("success", Boolean.TRUE);
                    net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, event, null, false, 6, null);
                    return true;
                }
            } else if (action$phoenix_release.equals("setPortrait")) {
                if (containerActivity.getResources().getConfiguration().orientation != 1) {
                    containerActivity.setRequestedOrientation(1);
                    addDataInResult("success", Boolean.TRUE);
                    net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, event, null, false, 6, null);
                    return true;
                }
                sendCustomErrorMessage(event, Fi.AAnYcst.INVALID_PARAM, "Orientation is already in portrait");
            }
        }
        return false;
    }
}
