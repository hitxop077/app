package E1;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import kotlin.text.Typography;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class W7Cnq5 {
    public static W7Cnq5 eszJ2B0a = new W7Cnq5();

    public class MY3jR implements Runnable {
        public final /* synthetic */ WebView njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public MY3jR(WebView webView, String str) {
            this.njNibPNp = webView;
            this.vo5p9AUA = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            W7Cnq5.this.rJCQt16(this.njNibPNp, this.vo5p9AUA);
        }
    }

    public static final W7Cnq5 eszJ2B0a() {
        return eszJ2B0a;
    }

    public void aXYSYCVY(WebView webView) {
        oZ7qYn(webView, "finishSession", new Object[0]);
    }

    public void dUI84(WebView webView, String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        oZ7qYn(webView, "startSession", str, jSONObject, jSONObject2, jSONObject3);
    }

    public void eLbhX59K(WebView webView, float f10) {
        oZ7qYn(webView, "setDeviceVolume", Float.valueOf(f10));
    }

    public void ivfTYNl(WebView webView, String str, String str2) {
        if (str == null || TextUtils.isEmpty(str2)) {
            return;
        }
        rJCQt16(webView, "(function() {this.omidVerificationProperties = this.omidVerificationProperties || {};Object.defineProperty(this.omidVerificationProperties, 'injectionId', {get: function() {var currentScript = document && document.currentScript;return currentScript && currentScript.getAttribute('data-injection-id');}, configurable: true});var script = document.createElement('script');script.setAttribute(\"type\",\"text/javascript\");script.setAttribute(\"src\",\"%SCRIPT_SRC%\");script.setAttribute(\"data-injection-id\",\"%INJECTION_ID%\");document.body.appendChild(script);})();".replace("%SCRIPT_SRC%", str).replace("%INJECTION_ID%", str2));
    }

    public void mTWLV(WebView webView, JSONObject jSONObject) {
        oZ7qYn(webView, "setLastActivity", jSONObject);
    }

    public void oZ7qYn(WebView webView, String str, Object... objArr) {
        if (webView == null) {
            H1.LNd998w.eszJ2B0a("The WebView is null for " + str);
            return;
        }
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("if(window.omidBridge!==undefined){omidBridge.");
        sb2.append(str);
        sb2.append("(");
        qLLw0g(sb2, objArr);
        sb2.append(")}");
        rjljd6i(webView, sb2);
    }

    public void osx7Pl0E(WebView webView, String str, JSONObject jSONObject) {
        if (jSONObject != null) {
            oZ7qYn(webView, "publishMediaEvent", str, jSONObject);
        } else {
            oZ7qYn(webView, "publishMediaEvent", str);
        }
    }

    public void q1ORKN(WebView webView) {
        oZ7qYn(webView, "publishImpressionEvent", new Object[0]);
    }

    public void qLLw0g(StringBuilder sb2, Object[] objArr) {
        if (objArr == null || objArr.length <= 0) {
            return;
        }
        for (Object obj : objArr) {
            if (obj == null) {
                sb2.append(Typography.quote);
            } else {
                if (obj instanceof String) {
                    String string = obj.toString();
                    if (string.startsWith("{")) {
                        sb2.append(string);
                    } else {
                        sb2.append(Typography.quote);
                        sb2.append(string);
                    }
                } else {
                    sb2.append(obj);
                }
                sb2.append(",");
            }
            sb2.append(Typography.quote);
            sb2.append(",");
        }
        sb2.setLength(sb2.length() - 1);
    }

    public boolean rJCQt16(WebView webView, String str) {
        if (webView == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            webView.evaluateJavascript(str, null);
            return true;
        } catch (IllegalStateException unused) {
            webView.loadUrl("javascript: " + str);
            return true;
        }
    }

    public void rjljd6i(WebView webView, StringBuilder sb2) {
        String string = sb2.toString();
        Handler handler = webView.getHandler();
        if (handler == null || Looper.myLooper() == handler.getLooper()) {
            rJCQt16(webView, string);
        } else {
            handler.post(new MY3jR(webView, string));
        }
    }

    public void uTIfLNK0(WebView webView, String str) {
        oZ7qYn(webView, "setState", str);
    }

    public void uYRSwDm(WebView webView, JSONObject jSONObject) {
        oZ7qYn(webView, "publishLoadedEvent", jSONObject);
    }

    public void yxejkub(WebView webView) {
        oZ7qYn(webView, "publishLoadedEvent", new Object[0]);
    }

    public void zDWsfFRp(WebView webView, String str) {
        oZ7qYn(webView, "setNativeViewHierarchy", str);
    }

    public void zPJpxWz(WebView webView, JSONObject jSONObject) {
        oZ7qYn(webView, "init", jSONObject);
    }
}
