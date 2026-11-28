package eti6s88;

import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class VI3TfJlk {
    public final WebViewProviderBoundaryInterface eszJ2B0a;

    public VI3TfJlk(WebViewProviderBoundaryInterface webViewProviderBoundaryInterface) {
        this.eszJ2B0a = webViewProviderBoundaryInterface;
    }

    public void aXYSYCVY(String str) {
        this.eszJ2B0a.removeWebMessageListener(str);
    }

    public void eszJ2B0a(String str, String[] strArr, ysf3a8.LNd998w.MY3jR mY3jR) {
        this.eszJ2B0a.addWebMessageListener(str, strArr, Ht.MY3jR.eLbhX59K(new Bv3FS(mY3jR)));
    }
}
