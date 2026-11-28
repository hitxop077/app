package G1;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes8.dex */
public class AAnYcst extends MY3jR {
    public AAnYcst(WebView webView) {
        if (webView != null && !webView.getSettings().getJavaScriptEnabled()) {
            webView.getSettings().setJavaScriptEnabled(true);
        }
        dUI84(webView);
    }
}
