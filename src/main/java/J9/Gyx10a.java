package J9;

import android.graphics.Bitmap;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Gyx10a extends WebViewClient {
    public Timer aXYSYCVY;
    public VI3TfJlk eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends TimerTask {
        public final /* synthetic */ WebView njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Runnable {
            public MY3jR() {
            }

            @Override // java.lang.Runnable
            public void run() {
                AAnYcst aAnYcst = AAnYcst.this;
                Gyx10a.this.eszJ2B0a.bPMWP(aAnYcst.njNibPNp, aAnYcst.vo5p9AUA);
            }
        }

        public AAnYcst(WebView webView, String str) {
            this.njNibPNp = webView;
            this.vo5p9AUA = str;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Gyx10a.this.eszJ2B0a.gmzPK.runOnUiThread(new MY3jR());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public MY3jR() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Gyx10a.this.eszJ2B0a.getClass();
            throw null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements Runnable {
        public RFQ3AA8() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Gyx10a.this.eszJ2B0a.getClass();
            throw null;
        }
    }

    public Gyx10a(VI3TfJlk vI3TfJlk) {
        this.eszJ2B0a = vI3TfJlk;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        J9.MY3jR.eszJ2B0a("LOG", "Loaded page - " + str);
        Timer timer = new Timer();
        this.aXYSYCVY = timer;
        timer.schedule(new AAnYcst(webView, str), 500L);
        try {
            this.eszJ2B0a.getActivity().runOnUiThread(new RFQ3AA8());
        } catch (Exception unused) {
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        J9.MY3jR.eszJ2B0a("LOG", "Starting page - " + str);
        Timer timer = this.aXYSYCVY;
        if (timer != null) {
            timer.cancel();
            this.aXYSYCVY = null;
            J9.MY3jR.eszJ2B0a("LOG", "Cancelled timer for doActions");
        }
        this.eszJ2B0a.kNsovV(webView, str);
        try {
            this.eszJ2B0a.getActivity().runOnUiThread(new MY3jR());
        } catch (Exception unused) {
        }
    }
}
