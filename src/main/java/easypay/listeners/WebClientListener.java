package easypay.listeners;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface WebClientListener {
    void OnWcPageFinish(WebView webView, String str);

    void OnWcPageStart(WebView webView, String str, Bitmap bitmap);

    void OnWcSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError);

    void WcshouldInterceptRequest(WebView webView, String str);

    boolean WcshouldOverrideUrlLoading(WebView webView, Object obj);

    void onReceivedError(WebView webView, int i10, String str, String str2);
}
