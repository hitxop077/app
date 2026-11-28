package p656vg;

import com.paytm.sprint.sdk.sdui.actions.StateProvider;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class LNd998w {
    public static volatile N1vNRFSd aXYSYCVY;
    public static final LNd998w eszJ2B0a = new LNd998w();
    public static final int eLbhX59K = 8;

    public final N1vNRFSd aXYSYCVY() {
        return aXYSYCVY;
    }

    public final void eLbhX59K(N1vNRFSd snapshot) {
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        aXYSYCVY = snapshot;
    }

    public final N1vNRFSd eszJ2B0a(StateProvider stateProvider) {
        boolean zAreEqual = Intrinsics.areEqual(stateProvider != null ? stateProvider.getValue("showUpsConsent") : null, "true");
        boolean zAreEqual2 = Intrinsics.areEqual(stateProvider != null ? stateProvider.getValue("showCreditConsent") : null, "true");
        boolean z10 = !Intrinsics.areEqual(stateProvider != null ? stateProvider.getValue("ups_consent_checked") : null, SDKConstants.FALSE);
        boolean z11 = !Intrinsics.areEqual(stateProvider != null ? stateProvider.getValue("credit_consent_checked") : null, SDKConstants.FALSE);
        if (!zAreEqual) {
            z10 = false;
        }
        if (!zAreEqual2) {
            z11 = false;
        }
        return new N1vNRFSd(z10, z11, zAreEqual);
    }
}
