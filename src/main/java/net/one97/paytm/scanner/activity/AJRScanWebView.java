package net.one97.paytm.scanner.activity;

import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.SystemClock;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.utility.RoboTextView;
import com.paytm.utility.permission.JQAVH;
import com.paytm.utility.permission.VVpVRy;
import java.util.ArrayList;
import java.util.HashMap;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.AXWzg4r;
import net.one97.paytm.scannpay.R;
import net.one97.storefront.modal.sfcommon.Item;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class AJRScanWebView extends PaytmActivity implements View.OnClickListener {
    public String gmzPK;
    public RelativeLayout njNibPNp;
    public WebView vo5p9AUA;
    public ImageView xINpNt2d;
    public String zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements DownloadListener {
        public AAnYcst() {
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j10) {
            AJRScanWebView.this.gmzPK = str;
            AJRScanWebView.this.nhkrxQ();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends JQAVH {
        public LNd998w() {
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
            AJRScanWebView.this.share();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends WebChromeClient {
        public MY3jR() {
        }

        @Override // android.webkit.WebChromeClient
        public Bitmap getDefaultVideoPoster() {
            return Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd extends WebViewClient {
        public N1vNRFSd() {
        }

        public final boolean aXYSYCVY(WebView webView, String str) {
            Intent uri;
            try {
                if (AJRScanWebView.this.ytgMq(str)) {
                    AJRScanWebView.this.sRtu3PUY(str);
                    AJRScanWebView.this.finish();
                    return true;
                }
                if (!Uri.parse(str).getScheme().equals("market")) {
                    if (!Uri.parse(str).getScheme().equals(Ec.MY3jR.eszJ2B0a().getDeeplinkSchemeID()) && !Uri.parse(str).getScheme().equals(SDKConstants.PUSH_FROM_INTENT)) {
                        if (str.startsWith(SFMiYa.CALL_URI_CONSTANT_PREFIX)) {
                            AJRScanWebView.this.startActivity(new Intent("android.intent.action.DIAL", Uri.parse(str)));
                            AJRScanWebView.this.finish();
                            return true;
                        }
                    }
                    if ((str.startsWith("intent:/") || str.startsWith("intent://")) && (uri = Intent.parseUri(str, 1)) != null) {
                        webView.stopLoading();
                        if (AJRScanWebView.this.getPackageManager().resolveActivity(uri, 65536) != null) {
                            AJRScanWebView.this.startActivity(uri);
                            AJRScanWebView.this.finish();
                        } else {
                            AJRScanWebView.this.qLTwSRg(uri.getStringExtra("browser_fallback_url"));
                            AJRScanWebView.this.finish();
                        }
                    }
                    return true;
                }
                if (str.indexOf(Ec.MY3jR.eszJ2B0a().getDeeplinkSchemeID() + SFMiYa.COLON) == -1) {
                    eszJ2B0a(str);
                    AJRScanWebView.this.finish();
                    return true;
                }
                return false;
            } catch (Exception e10) {
                if (Lx1jI.jAM6dcNA) {
                    e10.toString();
                }
                return false;
            }
        }

        public final void eszJ2B0a(String str) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                if (intent.resolveActivity(AJRScanWebView.this.getPackageManager()) != null) {
                    AJRScanWebView.this.startActivity(intent);
                }
            } catch (Exception e10) {
                if (Lx1jI.jAM6dcNA) {
                    e10.toString();
                }
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            AJRScanWebView.this.setTitle(str);
            AJRScanWebView.this.unpHX(0);
            try {
                if (AJRScanWebView.this.getIntent() != null && AJRScanWebView.this.getIntent().hasExtra("KEY_IS_SHARE_VISIBLE") && AJRScanWebView.this.getIntent().getBooleanExtra("KEY_IS_SHARE_VISIBLE", false)) {
                    C6.AAnYcst aAnYcstAXYSYCVY = AXWzg4r.aXYSYCVY(AJRScanWebView.this.getApplicationContext());
                    if (!aAnYcstAXYSYCVY.qLLw0g(SFMiYa.IS_WEBVIEW_PREVIOUSLY_OPENED_ENCRYPT, false, true)) {
                        Ec.AAnYcst aAnYcstEszJ2B0a = Ec.MY3jR.eszJ2B0a();
                        AJRScanWebView aJRScanWebView = AJRScanWebView.this;
                        aAnYcstEszJ2B0a.showToolTipView(aJRScanWebView, aJRScanWebView.xINpNt2d, 80, "", fc6oya3h.RFQ3AA8.eLbhX59K(AJRScanWebView.this, R.color.color_ebfbff), 0, false);
                        aAnYcstAXYSYCVY.eImdmIyv(SFMiYa.IS_WEBVIEW_PREVIOUSLY_OPENED_ENCRYPT, true, true);
                    }
                }
            } catch (Exception unused) {
            }
            AJRScanWebView.this.njNibPNp.setVisibility(8);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            return aXYSYCVY(webView, webResourceRequest.getUrl().toString());
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return aXYSYCVY(webView, str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends JQAVH {
        public RFQ3AA8() {
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
            AJRScanWebView.this.jac3rpKK();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jac3rpKK() {
        if (this.gmzPK != null) {
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(this.gmzPK));
            request.allowScanningByMediaScanner();
            request.setNotificationVisibility(1);
            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, "myPDFfile" + SystemClock.currentThreadTimeMillis() + ".pdf");
            ((DownloadManager) getSystemService(Item.CTA_URL_TYPE_DOWNLOAD)).enqueue(request);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nhkrxQ() {
        VVpVRy.osx7Pl0E(this, "android.permission.WRITE_EXTERNAL_STORAGE", VVpVRy.MY3jR.FILE, CJRCommonNetworkCall.VerticalId.WALLET.name(), "AJRScanWebView", "offline_payments_1", new RFQ3AA8());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sRtu3PUY(String str) {
        if (TextUtils.isEmpty(str) && isFinishing()) {
            return;
        }
        if (str.toLowerCase().startsWith("paytmmp:")) {
            Ec.MY3jR.eszJ2B0a().handleDeepLink(this, str, null);
        } else {
            qLTwSRg(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void share() {
        c7YX1WU9();
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("image/png");
            intent.putExtra("android.intent.extra.SUBJECT", getString(R.string.post_payment_share_subject));
            intent.putExtra("android.intent.extra.TEXT", "");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.vo5p9AUA.getWidth(), this.vo5p9AUA.getHeight(), Bitmap.Config.ARGB_8888);
            this.vo5p9AUA.draw(new Canvas(bitmapCreateBitmap));
            String strInsertImage = MediaStore.Images.Media.insertImage(getContentResolver(), bitmapCreateBitmap, getString(R.string.title), (String) null);
            if (strInsertImage == null) {
                return;
            }
            intent.putExtra("android.intent.extra.STREAM", Uri.parse(strInsertImage));
            intent.putExtra("android.intent.extra.TEXT", getString(R.string.qr_code_scanned_using_paytm) + "\n" + this.zYD7SXW6);
            Intent intentCreateChooser = Intent.createChooser(intent, getString(R.string.web_view_share_url));
            if (intentCreateChooser.resolveActivity(getPackageManager()) != null) {
                startActivity(intentCreateChooser);
            } else {
                Toast.makeText(this, getString(R.string.no_app_found), 1).show();
            }
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.toString();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unpHX(int i10) {
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.toolbar_layout);
        if (relativeLayout != null) {
            relativeLayout.setVisibility(i10);
        }
    }

    private void xnFvJEz() {
        VVpVRy.osx7Pl0E(this, "android.permission.WRITE_EXTERNAL_STORAGE", VVpVRy.MY3jR.FILE, CJRCommonNetworkCall.VerticalId.WALLET.name(), "AJRScanWebView", "offline_payments_1", new LNd998w());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(Ec.MY3jR.eszJ2B0a().wrapContextByRestring(context));
    }

    public void c7YX1WU9() {
        try {
            HashMap map = new HashMap();
            map.put("screenName", "custom_event");
            map.put("event_category", "scan_qr_code");
            map.put("event_action", "scan_result_share_initiated");
            map.put("vertical_name", "wallet");
            map.put("event_label", this.zYD7SXW6);
            map.put("user_id", Lx1jI.mdZSo(this));
            Ec.MY3jR.eszJ2B0a().sendCustomGTMEvent(this, "custom_event", map);
        } catch (Exception unused) {
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.toolbar_btn_back) {
            finish();
        }
        if (view.getId() != R.id.toolbar_share_btn || TextUtils.isEmpty(this.zYD7SXW6)) {
            return;
        }
        xnFvJEz();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_scan_web_view_layout);
        this.njNibPNp = (RelativeLayout) findViewById(R.id.lyt_progress_bar);
        setSupportActionBar((Toolbar) findViewById(R.id.scan_webview_toolbar));
        ((ImageView) findViewById(R.id.toolbar_btn_back)).setOnClickListener(this);
        ImageView imageView = (ImageView) findViewById(R.id.toolbar_share_btn);
        this.xINpNt2d = imageView;
        imageView.setOnClickListener(this);
        this.xINpNt2d.setVisibility(4);
        net.one97.paytm.scanner.utils.MY3jR.oZ7qYn = false;
        Intent intent = getIntent();
        if (intent.hasExtra("url")) {
            this.zYD7SXW6 = intent.getStringExtra("url");
        }
        if (intent.hasExtra("KEY_IS_SHARE_VISIBLE") && intent.getBooleanExtra("KEY_IS_SHARE_VISIBLE", false)) {
            this.xINpNt2d.setVisibility(0);
        }
        if (intent.hasExtra("KEY_HIDE_TITLE") && intent.getBooleanExtra("KEY_HIDE_TITLE", false)) {
            this.xINpNt2d.setVisibility(8);
            findViewById(R.id.hscrollView).setVisibility(8);
        }
        WebView webView = (WebView) findViewById(R.id.webiew);
        this.vo5p9AUA = webView;
        webView.setWebViewClient(new N1vNRFSd());
        this.vo5p9AUA.setWebChromeClient(new MY3jR());
        this.vo5p9AUA.getSettings().setBuiltInZoomControls(true);
        this.vo5p9AUA.getSettings().setJavaScriptEnabled(true);
        this.vo5p9AUA.getSettings().setDomStorageEnabled(true);
        this.vo5p9AUA.setDownloadListener(new AAnYcst());
        String str = this.zYD7SXW6;
        if (str != null) {
            this.vo5p9AUA.loadUrl(str);
        }
    }

    public final void qLTwSRg(String str) {
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
    }

    @Override // android.app.Activity
    public void setTitle(CharSequence charSequence) {
        RoboTextView roboTextView = (RoboTextView) findViewById(R.id.title);
        if (roboTextView != null) {
            roboTextView.setText(charSequence);
        }
    }

    public final boolean ytgMq(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String[] strArrSplit = Ec.MY3jR.eszJ2B0a().getStringFromGTM("qr_available_schema").split(",");
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            if (!TextUtils.isEmpty(strArrSplit[i10]) && str.toLowerCase().startsWith(strArrSplit[i10])) {
                return true;
            }
        }
        return false;
    }
}
