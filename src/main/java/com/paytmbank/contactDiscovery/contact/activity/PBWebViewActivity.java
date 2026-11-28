package com.paytmbank.contactDiscovery.contact.activity;

import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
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
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.paytm.utility.permission.JQAVH;
import com.paytm.utility.permission.VVpVRy;
import com.paytmbank.contactDiscovery.XR9Xco;
import com.paytmbank.contactDiscovery.contact.activity.PBWebViewActivity;
import com.paytmbank.contactDiscovery.contact.communicator.ContactCommManager;
import com.paytmbank.contactDiscovery.contact.communicator.ContactInterface;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.Item;
import p072c8.AfGFIA;
import p072c8.CWlPQz9u;
import p072c8.MY3jR;
import p072c8.QLaNltKD;
import p072c8.S9Hj6Bxi;
import p072c8.YcaGN;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 52\u00020\u00012\u00020\u0002:\u000267B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0015¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0004J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u0019\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\u0012\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u0012\u0010\u001cJ\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\u0019\u0010\"J\u000f\u0010#\u001a\u00020\u0007H\u0002¢\u0006\u0004\b#\u0010\u0004R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010.\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00100\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010-R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103¨\u00068"}, d2 = {"Lcom/paytmbank/contactDiscovery/contact/activity/PBWebViewActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "Landroid/content/Context;", "newBase", "", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "c", "", "title", "setTitle", "(Ljava/lang/CharSequence;)V", "b", "e", SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "", "url", "(Ljava/lang/String;)V", "", "dalcauvV", "(Ljava/lang/String;)Z", "", "visibility", "(I)V", "d", "Landroid/widget/RelativeLayout;", "njNibPNp", "Landroid/widget/RelativeLayout;", "mProgressBarLayout", "Landroid/webkit/WebView;", "vo5p9AUA", "Landroid/webkit/WebView;", "mWebView", "gmzPK", "Ljava/lang/String;", "mDownloadUrl", "zYD7SXW6", "mURL", "Landroid/widget/ImageView;", "xINpNt2d", "Landroid/widget/ImageView;", "shareBtn", "fdmP9GD", "AAnYcst", "MY3jR", "contactdiscovery_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PBWebViewActivity extends AppCompatActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String mDownloadUrl;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public RelativeLayout mProgressBarLayout;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public WebView mWebView;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public ImageView shareBtn;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String mURL;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends WebViewClient {
        public AAnYcst() {
        }

        public final void eszJ2B0a(String str) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                if (intent.resolveActivity(PBWebViewActivity.this.getPackageManager()) != null) {
                    PBWebViewActivity.this.startActivity(intent);
                }
            } catch (Exception e10) {
                if (Lx1jI.jAM6dcNA) {
                    e10.toString();
                }
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            super.onPageFinished(view, url);
            PBWebViewActivity.this.setTitle(url);
            PBWebViewActivity.this.a(0);
            try {
                if (PBWebViewActivity.this.getIntent() != null && PBWebViewActivity.this.getIntent().hasExtra("KEY_IS_SHARE_VISIBLE") && PBWebViewActivity.this.getIntent().getBooleanExtra("KEY_IS_SHARE_VISIBLE", false)) {
                    XR9Xco.MY3jR mY3jR = XR9Xco.eszJ2B0a;
                    Context applicationContext = PBWebViewActivity.this.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    C6.AAnYcst aAnYcstEszJ2B0a = mY3jR.eszJ2B0a(applicationContext);
                    if (!aAnYcstEszJ2B0a.qLLw0g("PB_IS_WEBVIEW_PREVIOUSLY_OPENED_ENCRYPT", false, true)) {
                        aAnYcstEszJ2B0a.eImdmIyv("PB_IS_WEBVIEW_PREVIOUSLY_OPENED_ENCRYPT", true, true);
                    }
                }
            } catch (Exception unused) {
            }
            RelativeLayout relativeLayout = PBWebViewActivity.this.mProgressBarLayout;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(favicon, "favicon");
            super.onPageStarted(view, url, favicon);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            Intent uri;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            try {
                if (PBWebViewActivity.this.dalcauvV(url)) {
                    PBWebViewActivity.this.a(url);
                    return true;
                }
                if (Intrinsics.areEqual(Uri.parse(url).getScheme(), "market")) {
                    ContactInterface contactDiscoveryCommunicator = ContactCommManager.getContactDiscoveryCommunicator();
                    if (StringsKt.indexOf$default((CharSequence) url, (contactDiscoveryCommunicator != null ? contactDiscoveryCommunicator.getDeeplinkSchemeID() : null) + SFMiYa.COLON, 0, false, 6, (Object) null) != -1) {
                        return false;
                    }
                    eszJ2B0a(url);
                    return true;
                }
                String scheme = Uri.parse(url).getScheme();
                ContactInterface contactDiscoveryCommunicator2 = ContactCommManager.getContactDiscoveryCommunicator();
                if (!Intrinsics.areEqual(scheme, contactDiscoveryCommunicator2 != null ? contactDiscoveryCommunicator2.getDeeplinkSchemeID() : null) && !Intrinsics.areEqual(Uri.parse(url).getScheme(), SDKConstants.PUSH_FROM_INTENT)) {
                    if (!StringsKt.startsWith$default(url, SFMiYa.CALL_URI_CONSTANT_PREFIX, false, 2, (Object) null)) {
                        return super.shouldOverrideUrlLoading(view, url);
                    }
                    PBWebViewActivity.this.startActivity(new Intent("android.intent.action.DIAL", Uri.parse(url)));
                    return true;
                }
                if ((StringsKt.startsWith$default(url, "intent:/", false, 2, (Object) null) || StringsKt.startsWith$default(url, "intent://", false, 2, (Object) null)) && (uri = Intent.parseUri(url, 1)) != null) {
                    view.stopLoading();
                    PackageManager packageManager = PBWebViewActivity.this.getPackageManager();
                    Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
                    if (packageManager.resolveActivity(uri, 65536) != null) {
                        PBWebViewActivity.this.startActivity(uri);
                        PBWebViewActivity.this.finish();
                    } else {
                        PBWebViewActivity.this.c(uri.getStringExtra("browser_fallback_url"));
                    }
                }
                return true;
            } catch (Exception e10) {
                if (Lx1jI.jAM6dcNA) {
                    e10.toString();
                }
                return false;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends WebChromeClient {
        @Override // android.webkit.WebChromeClient
        public Bitmap getDefaultVideoPoster() {
            return Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends JQAVH {
        public N1vNRFSd() {
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList grantedPermissions) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(grantedPermissions, "grantedPermissions");
            PBWebViewActivity.this.e();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends JQAVH {
        public RFQ3AA8() {
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList grantedPermissions) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(grantedPermissions, "grantedPermissions");
            PBWebViewActivity.this.d();
        }
    }

    public static final void gSaZIdj(PBWebViewActivity pBWebViewActivity, String str, String str2, String str3, String str4, long j10) {
        pBWebViewActivity.mDownloadUrl = str;
        pBWebViewActivity.b();
    }

    public final void a() {
        VVpVRy.osx7Pl0E(this, "android.permission.WRITE_EXTERNAL_STORAGE", VVpVRy.MY3jR.FILE, "PB_CONTACT_DISCOVERY", "AJRScanWebView", "offline_payments_1", new RFQ3AA8());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        ContactInterface contactDiscoveryCommunicator = ContactCommManager.getContactDiscoveryCommunicator();
        super.attachBaseContext(contactDiscoveryCommunicator != null ? contactDiscoveryCommunicator.wrapContextByRestring(newBase) : null);
    }

    public final void b() {
        VVpVRy.osx7Pl0E(this, "android.permission.WRITE_EXTERNAL_STORAGE", VVpVRy.MY3jR.FILE, "PB_CONTACT_DISCOVERY", "AJRScanWebView", "offline_payments_1", new N1vNRFSd());
    }

    public final void c() {
        try {
            HashMap map = new HashMap();
            map.put("screenName", "custom_event");
            map.put("event_category", "scan_qr_code");
            map.put("event_action", "scan_result_share_initiated");
            map.put("vertical_name", "wallet");
            map.put("event_label", this.mURL);
            map.put("user_id", Lx1jI.mdZSo(this));
            ContactInterface contactDiscoveryCommunicator = ContactCommManager.getContactDiscoveryCommunicator();
            if (contactDiscoveryCommunicator != null) {
                contactDiscoveryCommunicator.sendCustomGTMEvent(this, "custom_event", map);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003c  */
    public final void d() {
        Bitmap bitmapCreateBitmap;
        WebView webView;
        c();
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("image/png");
            intent.putExtra("android.intent.extra.SUBJECT", getString(CWlPQz9u.post_payment_share_subject));
            intent.putExtra("android.intent.extra.TEXT", "");
            WebView webView2 = this.mWebView;
            if (webView2 != null) {
                int width = webView2.getWidth();
                WebView webView3 = this.mWebView;
                if (webView3 != null) {
                    bitmapCreateBitmap = Bitmap.createBitmap(width, webView3.getHeight(), Bitmap.Config.ARGB_8888);
                } else {
                    bitmapCreateBitmap = null;
                }
            } else {
                bitmapCreateBitmap = null;
            }
            Canvas canvas = bitmapCreateBitmap != null ? new Canvas(bitmapCreateBitmap) : null;
            if (canvas != null && (webView = this.mWebView) != null) {
                webView.draw(canvas);
            }
            String strInsertImage = MediaStore.Images.Media.insertImage(getContentResolver(), bitmapCreateBitmap, getString(CWlPQz9u.title), (String) null);
            if (strInsertImage == null) {
                return;
            }
            intent.putExtra("android.intent.extra.STREAM", Uri.parse(strInsertImage));
            intent.putExtra("android.intent.extra.TEXT", getString(CWlPQz9u.bank_contact_qr_code_scanned_using_paytm) + "\n" + this.mURL);
            Intent intentCreateChooser = Intent.createChooser(intent, getString(CWlPQz9u.bank_contact_web_view_share_url));
            if (intentCreateChooser.resolveActivity(getPackageManager()) != null) {
                startActivity(intentCreateChooser);
            } else {
                Toast.makeText(this, getString(CWlPQz9u.no_app_found), 1).show();
            }
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.toString();
            }
        }
    }

    public final boolean dalcauvV(String url) {
        List listEmptyList;
        if (TextUtils.isEmpty(url)) {
            return false;
        }
        ContactInterface contactDiscoveryCommunicator = ContactCommManager.getContactDiscoveryCommunicator();
        List<String> listSplit = new Regex(",").split(String.valueOf(contactDiscoveryCommunicator != null ? contactDiscoveryCommunicator.getStringFromGTM("pb_qr_available_schema", "paytmmp,http://m.p-y.tm") : null), 0);
        if (listSplit.isEmpty()) {
            listEmptyList = CollectionsKt.emptyList();
            break;
        }
        ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                listEmptyList = CollectionsKt.emptyList();
                break;
            }
            if (listIterator.previous().length() != 0) {
                listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                break;
            }
        }
        String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
        int length = strArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (!TextUtils.isEmpty(strArr[i10])) {
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String lowerCase = url.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (StringsKt.startsWith$default(lowerCase, strArr[i10], false, 2, (Object) null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e() {
        if (this.mDownloadUrl != null) {
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(this.mDownloadUrl));
            request.allowScanningByMediaScanner();
            request.setNotificationVisibility(1);
            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, "myPDFfile" + SystemClock.currentThreadTimeMillis() + ".pdf");
            Object systemService = getSystemService(Item.CTA_URL_TYPE_DOWNLOAD);
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.DownloadManager");
            ((DownloadManager) systemService).enqueue(request);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Intrinsics.checkNotNullParameter(v10, "v");
        if (v10.getId() == QLaNltKD.toolbar_btn_back) {
            finish();
        }
        if (v10.getId() != QLaNltKD.toolbar_share_btn || TextUtils.isEmpty(this.mURL)) {
            return;
        }
        a();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        WebView webView;
        WebSettings settings;
        WebSettings settings2;
        WebSettings settings3;
        ImageView imageView;
        super.onCreate(savedInstanceState);
        setContentView(YcaGN.activity_scan_web_view_layout);
        this.mProgressBarLayout = (RelativeLayout) findViewById(QLaNltKD.lyt_progress_bar);
        View viewFindViewById = findViewById(QLaNltKD.scan_webview_toolbar);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type androidx.appcompat.widget.Toolbar");
        setSupportActionBar((Toolbar) viewFindViewById);
        View viewFindViewById2 = findViewById(QLaNltKD.toolbar_btn_back);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.ImageView");
        ((ImageView) viewFindViewById2).setOnClickListener(this);
        ImageView imageView2 = (ImageView) findViewById(QLaNltKD.toolbar_share_btn);
        this.shareBtn = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(this);
        }
        ImageView imageView3 = this.shareBtn;
        if (imageView3 != null) {
            imageView3.setVisibility(4);
        }
        AfGFIA.eszJ2B0a = false;
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        if (intent.hasExtra("url")) {
            this.mURL = intent.getStringExtra("url");
        }
        if (intent.hasExtra("KEY_IS_SHARE_VISIBLE") && intent.getBooleanExtra("KEY_IS_SHARE_VISIBLE", false) && (imageView = this.shareBtn) != null) {
            imageView.setVisibility(0);
        }
        if (intent.hasExtra("KEY_HIDE_TITLE") && intent.getBooleanExtra("KEY_HIDE_TITLE", false)) {
            ImageView imageView4 = this.shareBtn;
            if (imageView4 != null) {
                imageView4.setVisibility(8);
            }
            findViewById(QLaNltKD.hscrollView).setVisibility(8);
        }
        WebView webView2 = (WebView) findViewById(QLaNltKD.webiew);
        this.mWebView = webView2;
        if (webView2 != null) {
            webView2.setWebViewClient(new AAnYcst());
        }
        WebView webView3 = this.mWebView;
        if (webView3 != null) {
            webView3.setWebChromeClient(new LNd998w());
        }
        WebView webView4 = this.mWebView;
        if (webView4 != null && (settings3 = webView4.getSettings()) != null) {
            settings3.setBuiltInZoomControls(true);
        }
        WebView webView5 = this.mWebView;
        if (webView5 != null && (settings2 = webView5.getSettings()) != null) {
            settings2.setJavaScriptEnabled(true);
        }
        WebView webView6 = this.mWebView;
        if (webView6 != null && (settings = webView6.getSettings()) != null) {
            settings.setDomStorageEnabled(true);
        }
        WebView webView7 = this.mWebView;
        if (webView7 != null) {
            webView7.setDownloadListener(new DownloadListener() { // from class: d8.MY3jR
                @Override // android.webkit.DownloadListener
                public final void onDownloadStart(String str, String str2, String str3, String str4, long j10) {
                    PBWebViewActivity.gSaZIdj(this.eszJ2B0a, str, str2, str3, str4, j10);
                }
            });
        }
        String str = this.mURL;
        if (str == null || (webView = this.mWebView) == null) {
            return;
        }
        webView.loadUrl(str);
    }

    @Override // android.app.Activity
    public void setTitle(CharSequence title) {
        Intrinsics.checkNotNullParameter(title, "title");
        MY3jR.eszJ2B0a(findViewById(QLaNltKD.title));
    }

    public final void a(String url) {
        if (TextUtils.isEmpty(url) && isFinishing()) {
            return;
        }
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = url.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (StringsKt.startsWith$default(lowerCase, S9Hj6Bxi.eszJ2B0a.aXYSYCVY(), false, 2, (Object) null)) {
            ContactInterface contactDiscoveryCommunicator = ContactCommManager.getContactDiscoveryCommunicator();
            if (contactDiscoveryCommunicator != null) {
                contactDiscoveryCommunicator.handleDeepLink(this, url, null);
                return;
            }
            return;
        }
        c(url);
    }

    public final void a(int visibility) {
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(QLaNltKD.toolbar_layout);
        if (relativeLayout != null) {
            relativeLayout.setVisibility(visibility);
        }
    }

    public final void c(String url) {
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
    }
}
