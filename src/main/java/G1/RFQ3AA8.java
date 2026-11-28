package G1;

import C1.LNd998w;
import C1.SFMiYa;
import C1.VVpVRy;
import E1.W7Cnq5;
import E1.XbU7b;
import android.os.Handler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class RFQ3AA8 extends G1.MY3jR {
    public Long dUI84 = null;
    public final Map oZ7qYn;
    public WebView osx7Pl0E;
    public final String rjljd6i;

    public class AAnYcst implements Runnable {
        public final WebView njNibPNp;

        public AAnYcst() {
            this.njNibPNp = RFQ3AA8.this.osx7Pl0E;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.njNibPNp.destroy();
        }
    }

    public class MY3jR extends WebViewClient {
        public String eszJ2B0a = "OMID NativeBridge WebViewClient";

        public MY3jR() {
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            renderProcessGoneDetail.toString();
            if (RFQ3AA8.this.bsO5Vo() != webView) {
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
            }
            RFQ3AA8.this.dUI84(null);
            webView.destroy();
            return true;
        }
    }

    public RFQ3AA8(Map map, String str) {
        this.oZ7qYn = map;
        this.rjljd6i = str;
    }

    @Override // G1.MY3jR
    public void c1pvtY() {
        super.c1pvtY();
        mK94T();
    }

    @Override // G1.MY3jR
    public void ivfTYNl(SFMiYa sFMiYa, LNd998w lNd998w) {
        JSONObject jSONObject = new JSONObject();
        Map mapOsx7Pl0E = lNd998w.osx7Pl0E();
        for (String str : mapOsx7Pl0E.keySet()) {
            H1.RFQ3AA8.rjljd6i(jSONObject, str, ((VVpVRy) mapOsx7Pl0E.get(str)).ivfTYNl());
        }
        osx7Pl0E(sFMiYa, lNd998w, jSONObject);
    }

    public void mK94T() {
        WebView webView = new WebView(XbU7b.eLbhX59K().eszJ2B0a());
        this.osx7Pl0E = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.osx7Pl0E.getSettings().setAllowContentAccess(false);
        this.osx7Pl0E.getSettings().setAllowFileAccess(false);
        this.osx7Pl0E.setWebViewClient(new MY3jR());
        dUI84(this.osx7Pl0E);
        W7Cnq5.eszJ2B0a().rJCQt16(this.osx7Pl0E, this.rjljd6i);
        for (String str : this.oZ7qYn.keySet()) {
            W7Cnq5.eszJ2B0a().ivfTYNl(this.osx7Pl0E, ((VVpVRy) this.oZ7qYn.get(str)).aXYSYCVY().toExternalForm(), str);
        }
        this.dUI84 = Long.valueOf(H1.XbU7b.aXYSYCVY());
    }

    @Override // G1.MY3jR
    public void yxejkub() {
        super.yxejkub();
        new Handler().postDelayed(new AAnYcst(), Math.max(4000 - (this.dUI84 == null ? 4000L : TimeUnit.MILLISECONDS.convert(H1.XbU7b.aXYSYCVY() - this.dUI84.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.osx7Pl0E = null;
    }
}
