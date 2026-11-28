package p022aj;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class MY3jR {
    public final XbU7b aXYSYCVY(String urlOrAssetPath, String appType) {
        Intrinsics.checkNotNullParameter(urlOrAssetPath, "urlOrAssetPath");
        Intrinsics.checkNotNullParameter(appType, "appType");
        return !N1vNRFSd.eszJ2B0a.ivfTYNl(urlOrAssetPath, appType) ? new XbU7b.MY3jR(3, "Domain not whitelisted") : XbU7b.AAnYcst.eszJ2B0a;
    }

    public XbU7b eszJ2B0a(String urlToLoad, String appType, Bundle bundle) {
        Intrinsics.checkNotNullParameter(urlToLoad, "urlToLoad");
        Intrinsics.checkNotNullParameter(appType, "appType");
        if (urlToLoad.length() == 0) {
            return new XbU7b.MY3jR(2, "H5 App Data Response API URL Null");
        }
        return !N1vNRFSd.eszJ2B0a.zPJpxWz(urlToLoad) ? new XbU7b.MY3jR(3, "URL with embedded user-info is not allowed.") : XbU7b.AAnYcst.eszJ2B0a;
    }
}
