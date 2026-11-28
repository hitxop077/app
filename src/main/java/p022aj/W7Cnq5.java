package p022aj;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class W7Cnq5 extends MY3jR {
    public final XbU7b eLbhX59K(String str, boolean z10, boolean z11) {
        return (!((z11 && PhoenixCommonUtils.eszJ2B0a.mTWLV(str)) || z10) || N1vNRFSd.eszJ2B0a.eLbhX59K(str)) ? XbU7b.AAnYcst.eszJ2B0a : new XbU7b.MY3jR(3, "Domain not whitelisted for push window.");
    }

    public final XbU7b zDWsfFRp(String urlOrAssetPath, String appType, Bundle bundle) {
        Intrinsics.checkNotNullParameter(urlOrAssetPath, "urlOrAssetPath");
        Intrinsics.checkNotNullParameter(appType, "appType");
        XbU7b xbU7bEszJ2B0a = super.eszJ2B0a(urlOrAssetPath, appType, bundle);
        if (xbU7bEszJ2B0a instanceof XbU7b.MY3jR) {
            return xbU7bEszJ2B0a;
        }
        XbU7b xbU7bAXYSYCVY = aXYSYCVY(urlOrAssetPath, appType);
        if (xbU7bAXYSYCVY instanceof XbU7b.MY3jR) {
            return xbU7bAXYSYCVY;
        }
        XbU7b xbU7bELbhX59K = eLbhX59K(urlOrAssetPath, bundle != null ? bundle.getBoolean("isThisPushWindow") : false, PhoenixCommonUtils.eszJ2B0a.pXVfQS(bundle));
        return xbU7bELbhX59K instanceof XbU7b.MY3jR ? xbU7bELbhX59K : XbU7b.AAnYcst.eszJ2B0a;
    }
}
