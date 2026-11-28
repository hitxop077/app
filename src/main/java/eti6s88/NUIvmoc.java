package eti6s88;

import android.webkit.WebView;
import org.chromium.support_lib_boundary.DropDataContentProviderBoundaryInterface;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class NUIvmoc implements Gyx10a {
    public final WebViewProviderFactoryBoundaryInterface eszJ2B0a;

    public NUIvmoc(WebViewProviderFactoryBoundaryInterface webViewProviderFactoryBoundaryInterface) {
        this.eszJ2B0a = webViewProviderFactoryBoundaryInterface;
    }

    @Override // eti6s88.Gyx10a
    public WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) Ht.MY3jR.eszJ2B0a(WebViewProviderBoundaryInterface.class, this.eszJ2B0a.createWebView(webView));
    }

    @Override // eti6s88.Gyx10a
    public String[] eszJ2B0a() {
        return this.eszJ2B0a.getSupportedFeatures();
    }

    @Override // eti6s88.Gyx10a
    public DropDataContentProviderBoundaryInterface getDropDataProvider() {
        return (DropDataContentProviderBoundaryInterface) Ht.MY3jR.eszJ2B0a(DropDataContentProviderBoundaryInterface.class, this.eszJ2B0a.getDropDataProvider());
    }

    @Override // eti6s88.Gyx10a
    public StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) Ht.MY3jR.eszJ2B0a(StaticsBoundaryInterface.class, this.eszJ2B0a.getStatics());
    }
}
