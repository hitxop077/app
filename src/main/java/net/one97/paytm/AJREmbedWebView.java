package net.one97.paytm;

import android.app.AlertDialog;
import android.app.DownloadManager;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.SystemClock;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import com.pairip.VMRunner;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import net.one97.paytm.common.entity.ContextResponse;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class AJREmbedWebView extends CJRActionBarBaseActivity {
    public String cYUiV;
    public String e6J7pX;
    public boolean fUgw8K;
    public Resources fhDfH;
    public boolean fuOP47Cb;
    public boolean gCEutX;
    public String iSYsk6K;
    public String lMYBjm1Z;
    public DownloadManager mMP995;
    public String n9X1Hwmn;
    public String t6vEnjR;
    public long v5dmPkk;
    public String wF4dOnYr;
    public ProgressBar x7Pg0Y;
    public WebView xKNXp;
    public final String pLwVUFgf = "appsflyerShare";
    public boolean w8CBmK = true;
    public boolean yTL1Gt = false;
    public boolean v89owQ = false;
    public boolean pJRO5 = false;
    public boolean rpQQ1bZ = false;
    public boolean j22Ow9vN = false;
    public boolean vuQglJb = false;
    public HashMap p6iT88D = null;
    public boolean qOG2riO = true;
    public String b1ifR025 = "myPDFfile";
    public String jLPNJQ = "";
    public final String x1WJE9FH = "AJREmbedWebView";
    public String vdTItb1 = "relandingUrl=";
    public BroadcastReceiver cVvgdo = new JQAVH();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class AAnYcst implements DownloadListener {
        public AAnYcst() {
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j10) {
            AJREmbedWebView.this.n9X1Hwmn = str.trim();
            AJREmbedWebView.this.lF33E();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class GU39Hcg implements DialogInterface.OnClickListener {
        public final /* synthetic */ boolean njNibPNp;

        public GU39Hcg(boolean z10) {
            this.njNibPNp = z10;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            if (this.njNibPNp) {
                p497q7.VX4rr.rjljd6i(AJREmbedWebView.this.getApplicationContext());
                AJREmbedWebView.this.finish();
                return;
            }
            try {
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.parse("package:com.android.providers.downloads"));
                AJREmbedWebView.this.startActivity(intent);
            } catch (ActivityNotFoundException e10) {
                e10.getMessage();
                AJREmbedWebView.this.startActivity(new Intent("android.settings.MANAGE_APPLICATIONS_SETTINGS"));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class JQAVH extends BroadcastReceiver {
        public JQAVH() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("android.intent.action.DOWNLOAD_COMPLETE")) {
                long longExtra = intent.getLongExtra("extra_download_id", -1L);
                Bundle extras = intent.getExtras();
                DownloadManager.Query query = new DownloadManager.Query();
                query.setFilterById(extras.getLong("extra_download_id"));
                Cursor cursorQuery = AJREmbedWebView.this.mMP995.query(query);
                if (cursorQuery.moveToFirst()) {
                    int i10 = cursorQuery.getInt(cursorQuery.getColumnIndex("status"));
                    if (i10 == 8) {
                        cursorQuery.getString(cursorQuery.getColumnIndex("title"));
                        if (longExtra == cursorQuery.getInt(0) && longExtra == AJREmbedWebView.this.v5dmPkk) {
                            AJREmbedWebView.this.dxmdhl6(cursorQuery.getString(cursorQuery.getColumnIndex("local_uri")));
                            AJREmbedWebView.this.removeProgressDialog();
                            return;
                        }
                        return;
                    }
                    if (i10 == 16 && longExtra == cursorQuery.getInt(0) && longExtra == AJREmbedWebView.this.v5dmPkk) {
                        AJREmbedWebView.this.removeProgressDialog();
                        if (AJREmbedWebView.this.isFinishing() || !AJREmbedWebView.this.cYUiV.equalsIgnoreCase(p497q7.SFMiYa.WEEX_DOWNLOAD_INVOICE)) {
                            return;
                        }
                        AJREmbedWebView aJREmbedWebView = AJREmbedWebView.this;
                        if (aJREmbedWebView.qOG2riO) {
                            aJREmbedWebView.finish();
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class Lx1jI extends WebViewClient {
        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            AJREmbedWebView.this.x7Pg0Y.setVisibility(8);
            if (AJREmbedWebView.this.fUgw8K) {
                return;
            }
            if (!TextUtils.isEmpty(AJREmbedWebView.this.iSYsk6K)) {
                AJREmbedWebView aJREmbedWebView = AJREmbedWebView.this;
                aJREmbedWebView.setTitle(aJREmbedWebView.iSYsk6K);
                return;
            }
            if (AJREmbedWebView.this.j22Ow9vN) {
                AJREmbedWebView.this.setTitle("Cancel");
                return;
            }
            if (AJREmbedWebView.this.rpQQ1bZ) {
                AJREmbedWebView.this.setTitle(p497q7.SFMiYa.FROM_TDR);
                return;
            }
            if (!TextUtils.isEmpty(AJREmbedWebView.this.jLPNJQ)) {
                AJREmbedWebView aJREmbedWebView2 = AJREmbedWebView.this;
                aJREmbedWebView2.setTitle(aJREmbedWebView2.jLPNJQ);
            } else if (TextUtils.isEmpty(AJREmbedWebView.this.ytgMq)) {
                AJREmbedWebView.this.setTitle(webView.getTitle());
            } else {
                AJREmbedWebView aJREmbedWebView3 = AJREmbedWebView.this;
                aJREmbedWebView3.setTitle(aJREmbedWebView3.ytgMq);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            if (!TextUtils.isEmpty(AJREmbedWebView.this.cYUiV) && AJREmbedWebView.this.fuOP47Cb) {
                if (str == null || !(str.toLowerCase().contains(p497q7.SFMiYa.CONTINGENCY_CALL_BACK) || str.toLowerCase().contains(p497q7.SFMiYa.CONTINGENCY_CALL_BACK_SECURE))) {
                    super.onPageStarted(webView, str, bitmap);
                    return;
                } else {
                    AJREmbedWebView.this.rnrPz2FW();
                    return;
                }
            }
            if (str != null && (str.toLowerCase().contains("http://trans-") || (!TextUtils.isEmpty(AJREmbedWebView.this.wF4dOnYr) && str.contains(AJREmbedWebView.this.wF4dOnYr)))) {
                if (str.equalsIgnoreCase(p497q7.SFMiYa.PG_CALL_BACK_NULL) || str.equalsIgnoreCase(p497q7.SFMiYa.PG_CALL_BACK_ZERO)) {
                    AJREmbedWebView.this.launchOrderList();
                } else {
                    AJREmbedWebView.this.ekiPo(str.replace(AJREmbedWebView.this.wF4dOnYr, "").replace("/", ""), false);
                }
            }
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            if (!TextUtils.isEmpty(str) && str.contains("paytm.com/papi/postpaid/v1/user/submitLead")) {
                net.one97.paytm.utils.CPitRVD.aXYSYCVY(AJREmbedWebView.this.getApplicationContext()).eImdmIyv("isCreditCard", true, true);
            }
            return super.shouldInterceptRequest(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            String strSubstring;
            try {
                if (Uri.parse(str).getScheme().equals("market")) {
                    int iIndexOf = str.indexOf("paytmmp:");
                    if (iIndexOf == -1) {
                        AJREmbedWebView.this.mEx3H(str);
                        return true;
                    }
                    if (iIndexOf < str.length() && (strSubstring = str.substring(iIndexOf)) != null) {
                        AJREmbedWebView.this.ymaVJO(strSubstring);
                        return true;
                    }
                } else {
                    if (Uri.parse(str).getScheme().equals("paytmmp")) {
                        if ("appsflyerShare".equalsIgnoreCase(Uri.parse(str).getHost())) {
                            net.one97.paytm.utils.Lx1jI.zDWsfFRp(AJREmbedWebView.this, str);
                        } else {
                            AJREmbedWebView.this.ymaVJO(str);
                        }
                        return true;
                    }
                    if (str.startsWith(p497q7.SFMiYa.CALL_URI_CONSTANT_PREFIX)) {
                        AJREmbedWebView.this.startActivity(new Intent("android.intent.action.DIAL", Uri.parse(str)));
                        return true;
                    }
                    if (str.contains("twitter.com")) {
                        if (p497q7.Lx1jI.lAA5v0F(AJREmbedWebView.this, p497q7.SFMiYa.TWITTER_PACKAGE_NAME)) {
                            AJREmbedWebView.this.catQJwg(str);
                            return true;
                        }
                    } else {
                        if (str.contains("whatsapp://send")) {
                            if (p497q7.Lx1jI.lAA5v0F(AJREmbedWebView.this, p497q7.SFMiYa.WT_PACKAGE_NAME)) {
                                AJREmbedWebView.this.k1LND7E1(Uri.parse(str).getQueryParameter("text"));
                                return true;
                            }
                            AJREmbedWebView aJREmbedWebView = AJREmbedWebView.this;
                            p497q7.Lx1jI.iu8f9oI(aJREmbedWebView, "", aJREmbedWebView.getString(R.string.msg_no_whatsapp));
                            return true;
                        }
                        if (str.startsWith("intent:/") || str.startsWith("intent://")) {
                            Context context = webView.getContext();
                            Intent uri = Intent.parseUri(str, 1);
                            if (uri != null) {
                                webView.stopLoading();
                                if (context.getPackageManager().resolveActivity(uri, 65536) != null) {
                                    context.startActivity(uri);
                                } else {
                                    context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(uri.getStringExtra("browser_fallback_url"))));
                                }
                                return true;
                            }
                        } else {
                            if (!str.startsWith(p497q7.SFMiYa.BASE_URL)) {
                                return super.shouldOverrideUrlLoading(webView, str);
                            }
                            String strQLLw0g = net.one97.paytm.utils.XbU7b.qLLw0g(str.replace(p497q7.SFMiYa.BASE_URL, "paytmmp://"), str);
                            if (!TextUtils.isEmpty(strQLLw0g) && strQLLw0g.startsWith("paytmmp://") && !strQLLw0g.startsWith(p497q7.SFMiYa.BASE_URL_DEEPLINK_TRAVEL)) {
                                net.one97.paytm.deeplink.Gyx10a.eszJ2B0a.rjljd6i(AJREmbedWebView.this, strQLLw0g, null);
                                return true;
                            }
                        }
                    }
                }
                return false;
            } catch (Exception e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
                return false;
            }
        }

        public Lx1jI() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class MY3jR extends com.paytm.utility.permission.JQAVH {
        public MY3jR() {
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onDenied(Context context, ArrayList arrayList) {
            super.onDenied(context, arrayList);
            p497q7.Lx1jI.iu8f9oI(context, "", AJREmbedWebView.this.getString(R.string.please_go_to_settings_external_storage));
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
            AJREmbedWebView.this.share();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class N1vNRFSd implements Runnable {
        public N1vNRFSd() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View viewFindViewById = AJREmbedWebView.this.findViewById(R.id.share_link);
            try {
                C6.AAnYcst aAnYcstAXYSYCVY = net.one97.paytm.utils.CPitRVD.aXYSYCVY(AJREmbedWebView.this.getApplicationContext());
                if (aAnYcstAXYSYCVY.qLLw0g(p497q7.SFMiYa.IS_WEBVIEW_PREVIOUSLY_OPENED_ENCRYPT, false, true)) {
                    return;
                }
                AJREmbedWebView aJREmbedWebView = AJREmbedWebView.this;
                XDcqeica.eLbhX59K(aJREmbedWebView, viewFindViewById, 80, "", fc6oya3h.RFQ3AA8.eLbhX59K(aJREmbedWebView, R.color.color_ebfbff), 0L, false);
                aAnYcstAXYSYCVY.eImdmIyv(p497q7.SFMiYa.IS_WEBVIEW_PREVIOUSLY_OPENED_ENCRYPT, true, true);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class RFQ3AA8 implements MwFCYRl.MY3jR {
        public RFQ3AA8() {
        }

        @Override // net.one97.paytm.MwFCYRl.MY3jR
        public void eszJ2B0a(int i10) {
            if (i10 != 1 || AJREmbedWebView.this.isFinishing()) {
                return;
            }
            AJREmbedWebView.this.finish();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class W7Cnq5 implements Runnable {
        public W7Cnq5() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AJREmbedWebView.this.xKNXp.destroy();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class XbU7b extends HashMap {
        final /* synthetic */ CJRHomePageItem val$item;

        public XbU7b(CJRHomePageItem cJRHomePageItem) {
            this.val$item = cJRHomePageItem;
            put("extra_home_data", cJRHomePageItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void share() {
        wPmIc();
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("image/png");
            intent.putExtra("android.intent.extra.SUBJECT", getString(R.string.post_payment_share_subject));
            intent.putExtra("android.intent.extra.TEXT", "");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.xKNXp.getWidth(), this.xKNXp.getHeight(), Bitmap.Config.ARGB_8888);
            this.xKNXp.draw(new Canvas(bitmapCreateBitmap));
            String strInsertImage = MediaStore.Images.Media.insertImage(getContentResolver(), bitmapCreateBitmap, getString(R.string.title), (String) null);
            if (strInsertImage == null) {
                return;
            }
            intent.putExtra("android.intent.extra.STREAM", Uri.parse(strInsertImage));
            intent.putExtra("android.intent.extra.TEXT", getString(R.string.qr_code_scanned_using_paytm) + "\n" + this.lMYBjm1Z);
            Intent intentCreateChooser = Intent.createChooser(intent, getString(R.string.web_view_share_url));
            if (intentCreateChooser.resolveActivity(getPackageManager()) != null) {
                startActivity(intentCreateChooser);
            } else {
                Toast.makeText(this, getString(R.string.no_app_found), 1).show();
            }
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final String a3NdtE() {
        if (TextUtils.isEmpty(this.lMYBjm1Z) || !this.lMYBjm1Z.contains(this.vdTItb1)) {
            return "";
        }
        String str = this.lMYBjm1Z;
        return str.substring(str.indexOf(this.vdTItb1) + this.vdTItb1.length(), this.lMYBjm1Z.length());
    }

    public final void catQJwg(String str) {
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x005f A[Catch: Exception -> 0x0062, TRY_LEAVE, TryCatch #1 {Exception -> 0x0062, blocks: (B:2:0x0000, B:4:0x0006, B:5:0x0044, B:7:0x0048, B:8:0x005b, B:10:0x005f), top: B:16:0x0000, inners: #0 }] */
    public void dxmdhl6(String str) {
        BroadcastReceiver broadcastReceiver;
        try {
            if (TextUtils.isEmpty(str)) {
                broadcastReceiver = this.cVvgdo;
                if (broadcastReceiver != null) {
                    unregisterReceiver(broadcastReceiver);
                }
            } else {
                Uri uri = Uri.parse(str);
                Uri uriOZ7qYn = FileProvider.oZ7qYn(getApplicationContext(), "net.one97.paytm.provider", new File(uri.getPath()));
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setDataAndType(uriOZ7qYn, "application/pdf");
                intent.setFlags(67108864);
                intent.setFlags(1);
                try {
                    startActivity(intent);
                } catch (ActivityNotFoundException unused) {
                    Toast.makeText(this, getResources().getString(R.string.no_pdf_view_msg), 0).show();
                }
                broadcastReceiver = this.cVvgdo;
                if (broadcastReceiver != null) {
                    unregisterReceiver(broadcastReceiver);
                }
            }
        } catch (Exception unused2) {
        }
        finish();
    }

    public final synchronized void ekiPo(String str, boolean z10) {
        if (isFinishing()) {
            return;
        }
        Intent intent = new Intent(this, (Class<?>) AJROrderSummaryActivity.class);
        intent.putExtra("From", "Payment");
        intent.putExtra("order_id", str);
        intent.putExtra(p497q7.SFMiYa.EXTRA_IS_CANCEL, z10);
        startActivity(intent);
        finish();
    }

    public final void fNlKEW8() {
        if (TextUtils.isEmpty(this.lMYBjm1Z)) {
            return;
        }
        String str = this.lMYBjm1Z.contains("bus-tickets") ? "paytmmp://busticket" : null;
        if (this.lMYBjm1Z.contains("flights")) {
            str = "paytmmp://flightticket";
        }
        net.one97.paytm.deeplink.Gyx10a.eszJ2B0a.rjljd6i(this, str, null);
    }

    public final void h8vFiYqL() {
        utI2b6(false);
        this.yTL1Gt = getIntent().getBooleanExtra(p497q7.SFMiYa.MAINTENANCE, false);
        boolean booleanExtra = getIntent().getBooleanExtra(p497q7.SFMiYa.MAINTAINANCE_ERROR_503, false);
        this.v89owQ = booleanExtra;
        if (booleanExtra) {
            String stringExtra = getIntent().getStringExtra("alert_title");
            String stringExtra2 = getIntent().getStringExtra("alert_message");
            if (!TextUtils.isEmpty(stringExtra2) && !TextUtils.isEmpty(stringExtra)) {
                p497q7.Lx1jI.iu8f9oI(this, stringExtra, stringExtra2);
            }
        }
        if (!this.fuOP47Cb) {
            this.w8CBmK = true;
            return;
        }
        boolean booleanExtra2 = getIntent().getBooleanExtra("Close", true);
        this.w8CBmK = booleanExtra2;
        if (booleanExtra2) {
            return;
        }
        rNBr2J6();
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, com.paytm.network.listener.PaytmCommonApiListener
    public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        this.x7Pg0Y.setVisibility(8);
        p497q7.Lx1jI.iu8f9oI(this, this.fhDfH.getString(R.string.network_error_heading), this.fhDfH.getString(R.string.network_error_message) + " " + networkCustomError.getUrl());
    }

    public final void hbAvDA5() {
        if (com.paytm.utility.permission.VVpVRy.eLbhX59K(this, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            share();
        } else {
            com.paytm.utility.permission.VVpVRy.osx7Pl0E(this, "android.permission.WRITE_EXTERNAL_STORAGE", com.paytm.utility.permission.VVpVRy.MY3jR.FILE, CJRCommonNetworkCall.VerticalId.HOME.name(), AJREmbedWebView.class.getSimpleName(), null, new MY3jR());
        }
    }

    public final void k1LND7E1(String str) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", str);
        intent.setType("text/plain");
        intent.setPackage(p497q7.SFMiYa.WT_PACKAGE_NAME);
        startActivity(intent);
    }

    public final void lF33E() {
        if (!p497q7.VX4rr.dUI84() || p497q7.VX4rr.osx7Pl0E(this)) {
            oBgel();
        } else {
            p497q7.VX4rr.zPJpxWz(this);
        }
    }

    public final void launchOrderList() {
        p745yi.MY3jR.eszJ2B0a(this, GTMLoader.pGHyP().oZuW0());
    }

    public final boolean loUCr() {
        if (TextUtils.isEmpty(this.lMYBjm1Z)) {
            return false;
        }
        return this.lMYBjm1Z.contains(this.vdTItb1);
    }

    public void loadUrlWebView() {
        String str;
        if (getIntent() != null && getIntent().getBooleanExtra(p497q7.SFMiYa.EXTRA_IS_MERCHANT_CALL, false)) {
            this.xKNXp.addJavascriptInterface(new MwFCYRl(new RFQ3AA8()), "CommunicationWindow");
            ngYtJ1cC();
            return;
        }
        if (!TextUtils.isEmpty(this.lMYBjm1Z)) {
            if (p497q7.Lx1jI.nMgzJAb(this.lMYBjm1Z)) {
                if (this.p6iT88D == null) {
                    this.p6iT88D = new HashMap();
                }
                this.p6iT88D.put("sso_token", net.one97.paytm.utils.O0DWnU.oZ7qYn(getApplicationContext()));
            }
            if (!this.fuOP47Cb && !this.rpQQ1bZ) {
                this.lMYBjm1Z = p497q7.Bv3FS.eszJ2B0a(this, this.lMYBjm1Z, "webview", "1");
            }
            if (!this.gCEutX || (str = this.t6vEnjR) == null) {
                HashMap map = this.p6iT88D;
                if (map != null) {
                    this.xKNXp.loadUrl(this.lMYBjm1Z, map);
                } else {
                    this.xKNXp.loadUrl(this.lMYBjm1Z);
                }
            } else {
                this.xKNXp.postUrl(this.lMYBjm1Z, str.getBytes());
            }
        }
        h8vFiYqL();
    }

    public final void mEx3H(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            if (intent.resolveActivity(getPackageManager()) != null) {
                startActivity(intent);
            }
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final void ngYtJ1cC() {
        getSupportActionBar().uTIfLNK0();
        String strSgXstV = GTMLoader.pGHyP().sgXstV();
        if (TextUtils.isEmpty(strSgXstV)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("x-auth-ump", "umpapp-3754-36d-aqr-cn7");
        map.put("x-user-token", net.one97.paytm.utils.O0DWnU.oZ7qYn(getApplicationContext()));
        map.put("Cookie", "XSRF-TOKEN=a182960c-acf5-49b8-8b43-0245577f32fd; SESSION=a9098618-be1a-4b27-8a73-e738cdffb361");
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = new CJRCommonNetworkCallBuilder().setType(CJRCommonNetworkCall.MethodType.GET).setUrl(strSgXstV).setRequestHeaders(map).setModel(new ContextResponse()).setScreenName("AJREmbedWebView").setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setVerticalId(CJRCommonNetworkCall.VerticalId.CASHBACK).setContext(this).setPaytmCommonApiListener(new LNd998w()).build();
        if (p497q7.LNd998w.dhljW(this)) {
            cJRCommonNetworkCallBuild.performNetworkRequest();
            this.x7Pg0Y.setVisibility(8);
        }
    }

    public final void oBgel() {
        AJREmbedWebView aJREmbedWebView;
        if (this.n9X1Hwmn == null) {
            return;
        }
        try {
            String str = this.cYUiV;
            try {
                if (str != null && str.equalsIgnoreCase(p497q7.SFMiYa.WEEX_DOWNLOAD_INVOICE) && this.qOG2riO) {
                    this.b1ifR025 = p497q7.SFMiYa.INVOICE_TEXT;
                    IntentFilter intentFilter = new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE");
                    if (Build.VERSION.SDK_INT >= 26) {
                        aJREmbedWebView = this;
                        aJREmbedWebView.registerReceiver(this.cVvgdo, intentFilter, AddMoneyConstants.PERMISSION_STRING_COMMON_RECEIVER, null, 4);
                    } else {
                        aJREmbedWebView = this;
                        registerReceiver(aJREmbedWebView.cVvgdo, intentFilter, AddMoneyConstants.PERMISSION_STRING_COMMON_RECEIVER, null);
                    }
                } else {
                    aJREmbedWebView = this;
                }
                DownloadManager.Request request = new DownloadManager.Request(Uri.parse(aJREmbedWebView.n9X1Hwmn));
                request.addRequestHeader("sso_token", net.one97.paytm.utils.O0DWnU.oZ7qYn(getApplicationContext()));
                request.allowScanningByMediaScanner();
                request.setNotificationVisibility(1);
                request.setDestinationInExternalFilesDir(this, Environment.DIRECTORY_DOWNLOADS, aJREmbedWebView.b1ifR025 + SystemClock.currentThreadTimeMillis() + ".pdf");
                DownloadManager downloadManager = (DownloadManager) getSystemService(Item.CTA_URL_TYPE_DOWNLOAD);
                aJREmbedWebView.mMP995 = downloadManager;
                aJREmbedWebView.v5dmPkk = downloadManager.enqueue(request);
            } catch (Exception e10) {
                e = e10;
                e.getMessage();
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    public final void oXxpXY(boolean z10) {
        try {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            if (z10) {
                builder.setMessage(getResources().getString(R.string.write_to_sdcard_permission_alert_msg));
            } else {
                builder.setMessage(getResources().getString(R.string.enable_download_manager_permission_alert_msg));
            }
            builder.setPositiveButton(getResources().getString(R.string.action_settings), new GU39Hcg(z10));
            builder.setNegativeButton(getResources().getString(R.string.cancel), new HicDZW());
            builder.show();
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 111 && i11 == -1) {
            loadUrlWebView();
        }
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
        this.x7Pg0Y.setVisibility(8);
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!TextUtils.isEmpty(this.lMYBjm1Z) && this.lMYBjm1Z.contains(p497q7.SFMiYa.APPLINK_ADD)) {
            fNlKEW8();
        } else if (this.v89owQ) {
            rnrPz2FW();
        } else if (this.xKNXp.canGoBack()) {
            this.xKNXp.goBack();
        } else if (TextUtils.isEmpty(this.cYUiV) || !this.cYUiV.equalsIgnoreCase("kyc")) {
            if (loUCr()) {
                net.one97.paytm.deeplink.Gyx10a.eszJ2B0a.rjljd6i(this, a3NdtE(), null);
            }
            super.onBackPressed();
        } else {
            rnrPz2FW();
        }
        super.onBackPressed();
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        VMRunner.invoke("ExFfRORdMAY7NdGb", new Object[]{this, bundle});
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        if (!p497q7.SFMiYa.isDeepLinkFiredFromScan) {
            return false;
        }
        p497q7.SFMiYa.isDeepLinkFiredFromScan = false;
        getMenuInflater().inflate(R.menu.webview_menu, menu);
        new Handler().post(new N1vNRFSd());
        return true;
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        try {
            this.xKNXp.postDelayed(new W7Cnq5(), 1000L);
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
        super.onDestroy();
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.share_link) {
            hbAvDA5();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        p497q7.LNd998w.ivfTYNl();
        if (this.fuOP47Cb) {
            finish();
        }
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        setSearchButtonVisibility(false);
        setEditViewVisibility(false);
        setNotificationViewVisibility(false);
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        if (i10 == 56) {
            if (p497q7.VX4rr.q1ORKN(iArr)) {
                oBgel();
            } else if (p497q7.VX4rr.qLLw0g(strArr, iArr, "android.permission.WRITE_EXTERNAL_STORAGE", this) != 1) {
                oXxpXY(true);
            }
        }
        if (i10 == 375) {
            if (iArr.length <= 0 || iArr[0] != 0) {
                p497q7.Lx1jI.iu8f9oI(this, "", getString(R.string.please_go_to_settings_external_storage));
            } else {
                share();
            }
        }
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    public final HashMap qH1ZRC(String str) {
        HashMap map = new HashMap();
        if (p497q7.Lx1jI.wbdsoq(this.lMYBjm1Z, "intEmbed")) {
            map.put("x-app-token", net.one97.paytm.utils.O0DWnU.oZ7qYn(getApplicationContext()));
        }
        map.put("x-app-mid", str);
        map.put("x-app-client", "android");
        map.put("source", "consumer_app");
        map.put("Accept-Language", p497q7.BgOcqi.ivfTYNl(this, "en"));
        return map;
    }

    public final void rnrPz2FW() {
        CJRHomePageItem cJRHomePageItem = new CJRHomePageItem();
        cJRHomePageItem.setUrl(net.one97.paytm.utils.CPitRVD.aXYSYCVY(getApplicationContext()).bsO5Vo("home_url", "", true));
        Intent intentELbhX59K = net.one97.paytm.utils.YcaGN.eszJ2B0a.eLbhX59K(this);
        intentELbhX59K.putExtra("extra_home_data", cJRHomePageItem);
        intentELbhX59K.putExtra(p497q7.SFMiYa.MAINTAINANCE_ERROR_503, true);
        intentELbhX59K.addFlags(67108864);
        intentELbhX59K.addFlags(268435456);
        intentELbhX59K.setFlags(536870912);
        startActivity(intentELbhX59K);
        finish();
    }

    public final boolean ut8kMkOs() {
        return !TextUtils.isEmpty(this.lMYBjm1Z) && this.lMYBjm1Z.contains("trains/v1/order/retry/initiate");
    }

    public final void wPmIc() {
        try {
            HashMap map = new HashMap();
            map.put("screenName", "custom_event");
            map.put("event_category", "scan_qr_code");
            map.put("event_action", "scan_result_share_initiated");
            map.put("vertical_name", "wallet");
            map.put("event_label", this.lMYBjm1Z);
            map.put("user_id", p497q7.LNd998w.gOqrBax(this));
            net.one97.paytm.gtm.LNd998w.jwHWK("custom_event", map, this);
        } catch (Exception unused) {
        }
    }

    public void yfybksym() {
        if (this.vuQglJb || ut8kMkOs()) {
            finish();
        }
    }

    public final void ymaVJO(String str) {
        CJRHomePageItem cJRHomePageItemEszJ2B0a = net.one97.paytm.utils.Q5YIo.eszJ2B0a(getApplicationContext(), str);
        if (net.one97.paytm.deeplink.Gyx10a.eszJ2B0a.rjljd6i(this, p594te.MY3jR.osx7Pl0E(cJRHomePageItemEszJ2B0a, cJRHomePageItemEszJ2B0a.getURLType()), p594te.MY3jR.nyeBEo(new XbU7b(cJRHomePageItemEszJ2B0a)))) {
            finish();
        } else {
            yfybksym();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class HicDZW implements DialogInterface.OnClickListener {
        public HicDZW() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
        }
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity
    public void tsE7SX() {
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class LNd998w implements PaytmCommonApiListener {
        public LNd998w() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            ContextResponse contextResponse = (ContextResponse) iJRPaytmDataModel;
            if (contextResponse.getMerchants() == null || contextResponse.getMerchants().size() <= 0 || contextResponse.getMerchants().get(0).getMid() == null) {
                return;
            }
            AJREmbedWebView aJREmbedWebView = AJREmbedWebView.this;
            aJREmbedWebView.xKNXp.loadUrl(aJREmbedWebView.lMYBjm1Z, aJREmbedWebView.qH1ZRC(contextResponse.getMerchants().get(0).getMid()));
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        }
    }
}
