package eti6s88;

import android.net.Uri;
import android.webkit.WebView;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Bv3FS implements WebMessageListenerBoundaryInterface {
    public final ysf3a8.LNd998w.MY3jR eszJ2B0a;

    public Bv3FS(ysf3a8.LNd998w.MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    public void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z10, InvocationHandler invocationHandler2) {
        ysf3a8.AAnYcst aAnYcstAXYSYCVY = Lx1jI.aXYSYCVY((WebMessageBoundaryInterface) Ht.MY3jR.eszJ2B0a(WebMessageBoundaryInterface.class, invocationHandler));
        if (aAnYcstAXYSYCVY != null) {
            this.eszJ2B0a.eszJ2B0a(webView, aAnYcstAXYSYCVY, uri, z10, HicDZW.eLbhX59K(invocationHandler2));
        }
    }
}
