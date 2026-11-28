package p022aj;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class GU39Hcg extends W7Cnq5 {
    @Override // p022aj.MY3jR
    public XbU7b eszJ2B0a(String urlToLoad, String appType, Bundle bundle) {
        Intrinsics.checkNotNullParameter(urlToLoad, "urlToLoad");
        Intrinsics.checkNotNullParameter(appType, "appType");
        XbU7b xbU7bZDWsfFRp = zDWsfFRp(urlToLoad, appType, bundle);
        if (xbU7bZDWsfFRp instanceof XbU7b.MY3jR) {
            return xbU7bZDWsfFRp;
        }
        return !N1vNRFSd.eszJ2B0a.rjljd6i(urlToLoad) ? new XbU7b.MY3jR(4, "HTTP urls are not allowed.") : XbU7b.AAnYcst.eszJ2B0a;
    }
}
