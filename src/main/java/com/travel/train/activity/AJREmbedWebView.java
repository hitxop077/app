package com.travel.train.activity;

import android.app.AlertDialog;
import android.app.DownloadManager;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowInsetsController;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import android.window.OnBackInvokedCallback;
import androidx.appcompat.widget.Toolbar;
import com.pairip.VMRunner;
import com.travel.train.CJRTrainBaseActivity;
import com.travel.train.utils.CJRTrainUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AJREmbedWebView extends CJRTrainBaseActivity {
    public String cOkM2;
    public String dNE3s;
    public ProgressBar gmzPK;
    public long gzG2nSGx;
    public boolean i2VlO;
    public String kEFka3;
    public String lw3QOa;
    public OnBackInvokedCallback lxTJQA;
    public DownloadManager nhkrxQ;
    public FrameLayout njNibPNp;
    public boolean sRtu3PUY;
    public String vskcqLTQ;
    public WebView xINpNt2d;
    public String xnFvJEz;
    public String zYD7SXW6;
    public boolean zigsCJW;
    public final int vo5p9AUA = 201;
    public final boolean fdmP9GD = true;
    public boolean pz7TsV = false;
    public boolean ca3iT = false;
    public boolean bBHqyf = false;
    public boolean ytgMq = false;
    public HashMap qLTwSRg = null;
    public boolean aunfN = true;
    public final String c7YX1WU9 = "AJREmbedWebView";
    public final BroadcastReceiver unpHX = new RFQ3AA8();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends com.paytm.utility.permission.JQAVH {
        public AAnYcst() {
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
            if (arrayList.contains("android.permission.WRITE_EXTERNAL_STORAGE")) {
                AJREmbedWebView.this.j22Ow9vN();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends WebViewClient {
        public final /* synthetic */ void eLbhX59K(SslErrorHandler sslErrorHandler, DialogInterface dialogInterface, int i10) {
            sslErrorHandler.cancel();
            AJREmbedWebView.this.finish();
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            AJREmbedWebView.this.gmzPK.setVisibility(8);
            if (AJREmbedWebView.this.sRtu3PUY) {
                return;
            }
            if (!TextUtils.isEmpty(AJREmbedWebView.this.lw3QOa)) {
                AJREmbedWebView aJREmbedWebView = AJREmbedWebView.this;
                aJREmbedWebView.setTitle(aJREmbedWebView.lw3QOa);
            } else if (AJREmbedWebView.this.bBHqyf) {
                AJREmbedWebView.this.setTitle("Cancel");
            } else if (AJREmbedWebView.this.ca3iT) {
                AJREmbedWebView.this.setTitle(p497q7.SFMiYa.FROM_TDR);
            } else {
                AJREmbedWebView.this.setTitle(webView.getTitle());
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            if (TextUtils.isEmpty(AJREmbedWebView.this.vskcqLTQ) || !AJREmbedWebView.this.zigsCJW) {
                if (str != null && (str.toLowerCase().contains("http://trans-") || (!TextUtils.isEmpty(AJREmbedWebView.this.kEFka3) && str.contains(AJREmbedWebView.this.kEFka3)))) {
                    if (str.equalsIgnoreCase(p497q7.SFMiYa.PG_CALL_BACK_NULL) || str.equalsIgnoreCase(p497q7.SFMiYa.PG_CALL_BACK_ZERO)) {
                        AJREmbedWebView.this.launchOrderList();
                    } else {
                        AJREmbedWebView.this.rIHX3(str.replace(AJREmbedWebView.this.kEFka3, "").replace("/", ""), false);
                    }
                }
                super.onPageStarted(webView, str, bitmap);
            } else {
                AJREmbedWebView.this.utI2b6();
            }
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, final SslErrorHandler sslErrorHandler, SslError sslError) {
            AlertDialog.Builder builder = new AlertDialog.Builder(AJREmbedWebView.this);
            String string = AJREmbedWebView.this.getString(F9.W7Cnq5.pre_t_ssl_error_msg);
            builder.setTitle(F9.W7Cnq5.pre_t_ssl_error_title);
            builder.setMessage(string);
            builder.setPositiveButton(AJREmbedWebView.this.getString(F9.W7Cnq5.continue_text), new DialogInterface.OnClickListener() { // from class: com.travel.train.activity.XbU7b
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    sslErrorHandler.proceed();
                }
            });
            builder.setNegativeButton(AJREmbedWebView.this.getString(F9.W7Cnq5.alert_button_cancel), new DialogInterface.OnClickListener() { // from class: com.travel.train.activity.W7Cnq5
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    this.njNibPNp.eLbhX59K(sslErrorHandler, dialogInterface, i10);
                }
            });
            AlertDialog alertDialogCreate = builder.create();
            if (AJREmbedWebView.this.isFinishing()) {
                return;
            }
            alertDialogCreate.show();
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            if (!TextUtils.isEmpty(str) && str.contains("paytm.com/papi/postpaid/v1/user/submitLead")) {
                com.travel.train.utils.VI3TfJlk.aXYSYCVY(AJREmbedWebView.this.getApplicationContext()).eImdmIyv("isCreditCard", true, true);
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
                        AJREmbedWebView.this.pJRO5(str);
                        return true;
                    }
                    if (iIndexOf < str.length() && (strSubstring = str.substring(iIndexOf)) != null) {
                        AJREmbedWebView.this.jjhZYMmG(strSubstring);
                        return true;
                    }
                } else {
                    if (Uri.parse(str).getScheme().equals("paytmmp")) {
                        com.travel.train.utils.W7Cnq5.q1ORKN(CJRTrainUtils.uYRSwDm(str));
                        AJREmbedWebView.this.jjhZYMmG(str);
                        return true;
                    }
                    if (str.startsWith(p497q7.SFMiYa.CALL_URI_CONSTANT_PREFIX)) {
                        AJREmbedWebView.this.startActivity(new Intent("android.intent.action.DIAL", Uri.parse(str)));
                        return true;
                    }
                    if (!str.contains("twitter.com")) {
                        if (!str.contains("whatsapp://send")) {
                            if (!str.contains("CancelButton=Y")) {
                                return super.shouldOverrideUrlLoading(webView, str);
                            }
                            AJREmbedWebView.this.onBackPressed();
                            return true;
                        }
                        if (p497q7.Lx1jI.lAA5v0F(AJREmbedWebView.this, p497q7.SFMiYa.WT_PACKAGE_NAME)) {
                            AJREmbedWebView.this.lMYBjm1Z(Uri.parse(str).getQueryParameter("text"));
                            return true;
                        }
                        AJREmbedWebView aJREmbedWebView = AJREmbedWebView.this;
                        CJRTrainUtils.ydGaB1bU(aJREmbedWebView, "", aJREmbedWebView.getString(F9.W7Cnq5.msg_no_whatsapp));
                        return true;
                    }
                    if (p497q7.Lx1jI.lAA5v0F(AJREmbedWebView.this, p497q7.SFMiYa.TWITTER_PACKAGE_NAME)) {
                        AJREmbedWebView.this.rVVCuD(str);
                        return true;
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

        public LNd998w() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements DownloadListener {
        public MY3jR() {
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j10) {
            AJREmbedWebView.this.cOkM2 = str.trim();
            AJREmbedWebView.this.t6vEnjR();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends BroadcastReceiver {

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Runnable {
            public final /* synthetic */ Cursor njNibPNp;

            public MY3jR(Cursor cursor) {
                this.njNibPNp = cursor;
            }

            @Override // java.lang.Runnable
            public void run() {
                AJREmbedWebView aJREmbedWebView = AJREmbedWebView.this;
                Cursor cursor = this.njNibPNp;
                aJREmbedWebView.rpQQ1bZ(cursor.getString(cursor.getColumnIndex("local_uri")));
                AJREmbedWebView.this.removeProgressDialog();
            }
        }

        public RFQ3AA8() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            long longExtra = intent.getLongExtra("extra_download_id", -1L);
            Bundle extras = intent.getExtras();
            DownloadManager.Query query = new DownloadManager.Query();
            query.setFilterById(extras.getLong("extra_download_id"));
            Cursor cursorQuery = AJREmbedWebView.this.nhkrxQ.query(query);
            if (cursorQuery.moveToFirst()) {
                int i10 = cursorQuery.getInt(cursorQuery.getColumnIndex("status"));
                if (i10 == 8) {
                    if (longExtra == cursorQuery.getInt(0) && longExtra == AJREmbedWebView.this.gzG2nSGx) {
                        new Handler().postDelayed(new MY3jR(cursorQuery), 10000L);
                        return;
                    }
                    return;
                }
                if (i10 == 16 && longExtra == cursorQuery.getInt(0) && longExtra == AJREmbedWebView.this.gzG2nSGx) {
                    AJREmbedWebView.this.removeProgressDialog();
                    if (AJREmbedWebView.this.isFinishing() || !AJREmbedWebView.this.vskcqLTQ.equalsIgnoreCase(p497q7.SFMiYa.WEEX_DOWNLOAD_INVOICE)) {
                        return;
                    }
                    AJREmbedWebView aJREmbedWebView = AJREmbedWebView.this;
                    if (aJREmbedWebView.aunfN) {
                        aJREmbedWebView.finish();
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j22Ow9vN() {
        AJREmbedWebView aJREmbedWebView;
        if (this.cOkM2 != null) {
            try {
                try {
                    if (this.vskcqLTQ.equalsIgnoreCase(p497q7.SFMiYa.WEEX_DOWNLOAD_INVOICE) && this.aunfN) {
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE");
                        if (Build.VERSION.SDK_INT >= 26) {
                            aJREmbedWebView = this;
                            aJREmbedWebView.registerReceiver(this.unpHX, intentFilter, "net.one97.paytm.train.COMMON_BROADCAST_PERMISSION", null, 2);
                        } else {
                            aJREmbedWebView = this;
                            registerReceiver(aJREmbedWebView.unpHX, intentFilter, "net.one97.paytm.train.COMMON_BROADCAST_PERMISSION", null);
                        }
                    } else {
                        aJREmbedWebView = this;
                    }
                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(aJREmbedWebView.cOkM2));
                    request.allowScanningByMediaScanner();
                    request.setNotificationVisibility(1);
                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, "myPDFfile" + SystemClock.currentThreadTimeMillis() + ".pdf");
                    DownloadManager downloadManager = (DownloadManager) getSystemService(Item.CTA_URL_TYPE_DOWNLOAD);
                    aJREmbedWebView.nhkrxQ = downloadManager;
                    aJREmbedWebView.gzG2nSGx = downloadManager.enqueue(request);
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jjhZYMmG(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("From", "deeplinking");
        com.travel.train.utils.SFMiYa.eszJ2B0a().handleDeeplink(this, str, bundle);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lMYBjm1Z(String str) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", str);
        intent.setType("text/plain");
        intent.setPackage(p497q7.SFMiYa.WT_PACKAGE_NAME);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void launchOrderList() {
        Intent intent = new Intent();
        intent.putExtra(p497q7.SFMiYa.EXTRA_IS_PAYMENT, true);
        com.travel.train.utils.SFMiYa.eszJ2B0a().openItemLevelOrder(this, intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pJRO5(String str) {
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

    private void pLwVUFgf() {
        if (TextUtils.isEmpty(this.zYD7SXW6)) {
            return;
        }
        String str = this.zYD7SXW6.contains("bus-tickets") ? "paytmmp://busticket" : null;
        if (this.zYD7SXW6.contains("flights")) {
            str = "paytmmp://flightticket";
        }
        if (this.zYD7SXW6.contains("train")) {
            str = "paytmmp://trainticket";
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("origin", "deeplinking");
        com.travel.train.utils.SFMiYa.eszJ2B0a().handleDeeplink(this, str, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void rIHX3(String str, boolean z10) {
        if (isFinishing()) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("From", "Payment");
        intent.putExtra("order_id", str);
        intent.putExtra(p497q7.SFMiYa.EXTRA_IS_CANCEL, z10);
        com.travel.train.utils.SFMiYa.eszJ2B0a().startOrderSummary(this, intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rVVCuD(String str) {
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStatusBarProperties() {
        if (Build.VERSION.SDK_INT < 30) {
            getWindow().getDecorView().setSystemUiVisibility(8448);
            return;
        }
        WindowInsetsController insetsController = getWindow().getInsetsController();
        if (insetsController != null) {
            insetsController.setSystemBarsAppearance(8, 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t6vEnjR() {
        if (com.paytm.utility.permission.VVpVRy.eLbhX59K(this, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            j22Ow9vN();
        } else {
            com.paytm.utility.permission.VVpVRy.osx7Pl0E(this, "android.permission.WRITE_EXTERNAL_STORAGE", com.paytm.utility.permission.VVpVRy.MY3jR.FILE, p497q7.SFMiYa.CST_HELPLINE_LABEL_TRAINS, "AJREmbedWebView", "train_runtime_permission", new AAnYcst());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void utI2b6() {
        CJRHomePageItem cJRHomePageItem = new CJRHomePageItem();
        cJRHomePageItem.setUrl(com.travel.train.utils.VI3TfJlk.aXYSYCVY(getApplicationContext()).bsO5Vo("home_url", "", true));
        Intent launcherIntent = com.travel.train.utils.SFMiYa.eszJ2B0a().getLauncherIntent(this);
        launcherIntent.putExtra("extra_home_data", cJRHomePageItem);
        launcherIntent.putExtra(p497q7.SFMiYa.MAINTAINANCE_ERROR_503, true);
        com.travel.train.utils.SFMiYa.eszJ2B0a().startHomeScreen(this, launcherIntent);
        finish();
    }

    private void xDFeab8G() {
        boolean booleanExtra = getIntent().getBooleanExtra(p497q7.SFMiYa.MAINTAINANCE_ERROR_503, false);
        this.pz7TsV = booleanExtra;
        if (booleanExtra) {
            String stringExtra = getIntent().getStringExtra("alert_title");
            String stringExtra2 = getIntent().getStringExtra("alert_message");
            if (TextUtils.isEmpty(stringExtra2) || TextUtils.isEmpty(stringExtra)) {
                return;
            }
            CJRTrainUtils.ydGaB1bU(this, stringExtra, stringExtra2);
        }
    }

    @Override // com.travel.train.CJRTrainBaseActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        com.travel.train.utils.SFMiYa.eLbhX59K(context);
    }

    public final /* synthetic */ void dUMDR3(View view) {
        onBackPressed();
    }

    public final void fuOP47Cb(String str) {
        setSupportActionBar((Toolbar) findViewById(F9.N1vNRFSd.base_toolbar));
        getSupportActionBar().mK94T(false);
        ImageView imageView = (ImageView) findViewById(F9.N1vNRFSd.train_toolbar_back_arrow);
        ((TextView) findViewById(F9.N1vNRFSd.train_toolbar_title)).setText(str);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.travel.train.activity.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.dUMDR3(view);
            }
        });
    }

    /* JADX INFO: renamed from: handleBackPress, reason: merged with bridge method [inline-methods] */
    public void lambda$onCreate$0() {
        if (this.zYD7SXW6.contains(p497q7.SFMiYa.APPLINK_ADD)) {
            pLwVUFgf();
            return;
        }
        if (this.pz7TsV) {
            utI2b6();
            return;
        }
        if (this.xINpNt2d.canGoBack()) {
            this.xINpNt2d.goBack();
        } else {
            if (TextUtils.isEmpty(this.vskcqLTQ) || !this.vskcqLTQ.equalsIgnoreCase("kyc")) {
                return;
            }
            utI2b6();
        }
    }

    public final /* synthetic */ void iKLSkMU1() {
        try {
            this.xINpNt2d.destroy();
        } catch (Exception unused) {
        }
    }

    public void loadUrlWebView() {
        String str;
        if (!TextUtils.isEmpty(this.zYD7SXW6)) {
            if (qfNLGfG(this.zYD7SXW6)) {
                if (this.qLTwSRg == null) {
                    this.qLTwSRg = new HashMap();
                }
                this.qLTwSRg.put("sso_token", CJRTrainUtils.rJCQt16(getApplicationContext()));
            }
            if (!this.zigsCJW && !this.ca3iT) {
                this.zYD7SXW6 = p497q7.Bv3FS.eszJ2B0a(this, this.zYD7SXW6, "webview", "1");
            }
            if (!this.i2VlO || (str = this.dNE3s) == null) {
                HashMap map = this.qLTwSRg;
                if (map != null) {
                    this.xINpNt2d.loadUrl(this.zYD7SXW6, map);
                } else {
                    this.xINpNt2d.loadUrl(this.zYD7SXW6);
                }
            } else {
                this.xINpNt2d.postUrl(this.zYD7SXW6, str.getBytes());
            }
        }
        xDFeab8G();
    }

    @Override // com.travel.train.CJRTrainBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 111 && i11 == -1) {
            loadUrlWebView();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        lambda$onCreate$0();
        super.onBackPressed();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        VMRunner.invoke("gKApHOTqRdb5KhPE", new Object[]{this, bundle});
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        try {
            this.xINpNt2d.postDelayed(new Runnable() { // from class: com.travel.train.activity.RFQ3AA8
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.iKLSkMU1();
                }
            }, 1000L);
            if (Build.VERSION.SDK_INT >= 33 && this.lxTJQA != null) {
                getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.lxTJQA);
            }
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        p497q7.Lx1jI.n84TFkA9();
        if (this.zigsCJW) {
            finish();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    public final boolean qfNLGfG(String str) {
        if (!TextUtils.isEmpty(str)) {
            String string = Uri.parse(str).buildUpon().clearQuery().build().toString();
            List listAXYSYCVY = com.travel.train.utils.SFMiYa.aXYSYCVY();
            if (listAXYSYCVY != null) {
                for (int i10 = 0; i10 < listAXYSYCVY.size(); i10++) {
                    if (!TextUtils.isEmpty((CharSequence) listAXYSYCVY.get(i10)) && string.contains((CharSequence) listAXYSYCVY.get(i10))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void rpQQ1bZ(String str) {
        if (str != null) {
            try {
                Uri uri = Uri.parse(str);
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setDataAndType(uri, "application/pdf");
                intent.setFlags(67108864);
                intent.setFlags(1);
                try {
                    startActivity(intent);
                    finish();
                } catch (ActivityNotFoundException unused) {
                    Toast.makeText(this, getResources().getString(F9.W7Cnq5.no_pdf_view_msg), 0).show();
                }
            } catch (Exception unused2) {
            }
        }
    }

    @Override // android.app.Activity
    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            return;
        }
        String string = charSequence.toString();
        int i10 = F9.N1vNRFSd.train_toolbar_title;
        if (findViewById(i10) != null) {
            ((TextView) findViewById(i10)).setText(string);
        }
    }
}
