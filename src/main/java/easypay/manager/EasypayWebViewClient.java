package easypay.manager;

import android.app.Activity;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import easypay.actions.EasypayBrowserFragment;
import easypay.listeners.WebClientListener;
import easypay.utils.AssistInvokeException;
import easypay.utils.AssistLogs;
import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class EasypayWebViewClient extends WebViewClient implements Serializable {
    private EasypayBrowserFragment fragment;

    public EasypayWebViewClient() {
    }

    private void fireActions(WebView webView, String str) {
        if (this.fragment != null) {
            AssistLogs.printLog("page finish: fire action:checkAssistFlow", this);
            this.fragment.checkAssistFlow(webView, str);
        }
    }

    public void addAssistWebClientListener(WebClientListener webClientListener) {
        if (AssistMerchantDetails.getInstance().getmWcListListener() != null) {
            try {
                AssistMerchantDetails.getInstance().getmWcListListener().listIterator().add(webClientListener);
                return;
            } catch (Exception e10) {
                e = e10;
            }
        } else {
            try {
                throw new AssistInvokeException("PaytmAssist Not Configured! Did you Missed StartConfigAssist");
            } catch (AssistInvokeException e11) {
                e = e11;
            }
        }
        AssistLogs.printError("EXCEPTION", this, e);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        AssistLogs.printLog("" + str, this);
        try {
            if (AssistMerchantDetails.getInstance().getmWcListListener() != null) {
                Iterator<WebClientListener> it2 = AssistMerchantDetails.getInstance().getmWcListListener().iterator();
                while (it2.hasNext()) {
                    try {
                        it2.next().OnWcPageFinish(webView, str);
                    } catch (Exception e10) {
                        AssistLogs.printError("OnWcPageFinish listener error", this, e10);
                    }
                }
            }
        } catch (Exception e11) {
            AssistLogs.printError("EXCEPTION", this, e11);
        }
        try {
            if (this.fragment == null) {
                this.fragment = AssistMerchantDetails.getInstance().getFragment();
            }
            fireActions(webView, str);
            AssistMerchantDetails.getInstance().setLastLoadedUrl(str);
        } catch (Exception e12) {
            AssistLogs.printError("EXCEPTION", this, e12);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        AssistLogs.printLog("onpage started-" + str, this);
        try {
            if (AssistMerchantDetails.getInstance().getmWcListListener() != null) {
                for (int i10 = 0; i10 < AssistMerchantDetails.getInstance().getmWcListListener().size(); i10++) {
                    AssistMerchantDetails.getInstance().getmWcListListener().get(i10).OnWcPageStart(webView, str, bitmap);
                }
            }
        } catch (Exception e10) {
            AssistLogs.printError("EXCEPTION", this, e10);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i10, String str, String str2) {
        super.onReceivedError(webView, i10, str, str2);
        try {
            if (AssistMerchantDetails.getInstance().getmWcListListener() != null) {
                Iterator<WebClientListener> it2 = AssistMerchantDetails.getInstance().getmWcListListener().iterator();
                while (it2.hasNext()) {
                    it2.next().onReceivedError(webView, i10, str, str2);
                }
            }
        } catch (Exception e10) {
            AssistLogs.printError("EXCEPTION", this, e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0031 A[Catch: all -> 0x0027, TRY_LEAVE, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x000b, B:6:0x0017, B:8:0x001d, B:15:0x0031, B:13:0x002a), top: B:20:0x0001, inners: #0 }] */
    @Override // android.webkit.WebViewClient
    public synchronized void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        try {
            if (AssistMerchantDetails.getInstance().getmWcListListener() != null) {
                Iterator<WebClientListener> it2 = AssistMerchantDetails.getInstance().getmWcListListener().iterator();
                while (it2.hasNext()) {
                    it2.next().OnWcSslError(webView, sslErrorHandler, sslError);
                }
                if (sslErrorHandler != null) {
                    sslErrorHandler.cancel();
                }
            } else if (sslErrorHandler != null) {
                sslErrorHandler.cancel();
            }
        } catch (AbstractMethodError e10) {
            AssistLogs.printError("OnWcSslError AbstractMethodError (legacy WebView client)", this, e10);
        }
        throw th;
    }

    public synchronized void removeAssistWebClientListener(WebClientListener webClientListener) {
        if (AssistMerchantDetails.getInstance().getmWcListListener() != null) {
            try {
                Iterator<WebClientListener> it2 = AssistMerchantDetails.getInstance().getmWcListListener().iterator();
                while (it2.hasNext()) {
                    if (it2.next().equals(webClientListener)) {
                        it2.remove();
                    }
                }
            } catch (Exception e10) {
                e = e10;
                AssistLogs.printError("EXCEPTION", this, e);
            }
        } else {
            try {
                throw new AssistInvokeException("PaytmAssist Not Configured! Did you Missed StartConfigAssist");
            } catch (AssistInvokeException e11) {
                e = e11;
            }
        }
        AssistLogs.printError("EXCEPTION", this, e);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        try {
            if (AssistMerchantDetails.getInstance().getmWcListListener() != null) {
                Iterator<WebClientListener> it2 = AssistMerchantDetails.getInstance().getmWcListListener().iterator();
                while (it2.hasNext()) {
                    it2.next().WcshouldInterceptRequest(webView, str);
                }
            }
        } catch (Exception e10) {
            AssistLogs.printError("EXCEPTION", this, e10);
        }
        return super.shouldInterceptRequest(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        try {
            if (AssistMerchantDetails.getInstance().getmWcListListener() != null) {
                Iterator<WebClientListener> it2 = AssistMerchantDetails.getInstance().getmWcListListener().iterator();
                boolean zWcshouldOverrideUrlLoading = false;
                while (it2.hasNext()) {
                    zWcshouldOverrideUrlLoading |= it2.next().WcshouldOverrideUrlLoading(webView, webResourceRequest);
                }
                return zWcshouldOverrideUrlLoading;
            }
        } catch (Exception e10) {
            AssistLogs.printError("EXCEPTION", this, e10);
        }
        return false;
    }

    public EasypayWebViewClient(Activity activity) {
        AssistLogs.printLog("EasypayWebViewClient" + toString(), this);
        this.fragment = AssistMerchantDetails.getInstance().getFragment();
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        try {
            if (AssistMerchantDetails.getInstance().getmWcListListener() != null) {
                Iterator<WebClientListener> it2 = AssistMerchantDetails.getInstance().getmWcListListener().iterator();
                boolean zWcshouldOverrideUrlLoading = false;
                while (it2.hasNext()) {
                    zWcshouldOverrideUrlLoading |= it2.next().WcshouldOverrideUrlLoading(webView, str);
                }
                return zWcshouldOverrideUrlLoading;
            }
        } catch (Exception e10) {
            AssistLogs.printError("EXCEPTION", this, e10);
        }
        return false;
    }
}
