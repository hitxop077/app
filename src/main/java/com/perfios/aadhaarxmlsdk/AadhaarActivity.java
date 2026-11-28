package com.perfios.aadhaarxmlsdk;

import Cu.RFQ3AA8;
import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.webkit.ConsoleMessage;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import okhttp3.Headers;
import okhttp3.Request;
import p497q7.SFMiYa;

/* JADX INFO: loaded from: classes11.dex */
public class AadhaarActivity extends AppCompatActivity {
    private static final int FILECHOOSER_RESULTCODE = 1;
    private static final int INPUT_FILE_REQUEST_CODE = 1;
    private static final String TAG = "AadhaarActivity";
    private String mCameraPhotoPath;
    private Uri mCapturedImageURI = null;
    private ValueCallback<Uri[]> mFilePathCallback;
    private ValueCallback<Uri> mUploadMessage;
    private String version;
    private WebSettings webSettings;
    private WebView webView;

    public class AAnYcst extends WebChromeClient {
        public AAnYcst() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            if (AadhaarActivity.this.mFilePathCallback != null) {
                AadhaarActivity.this.mFilePathCallback.onReceiveValue(null);
            }
            AadhaarActivity.this.mFilePathCallback = valueCallback;
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.addCategory("android.intent.category.OPENABLE");
            intent.setType(SFMiYa.ACCEPT_VALUE);
            Intent intent2 = new Intent("android.intent.action.CHOOSER");
            intent2.putExtra("android.intent.extra.INTENT", intent);
            intent2.putExtra("android.intent.extra.TITLE", "Image Chooser");
            AadhaarActivity.this.startActivityForResult(intent2, 1);
            return true;
        }
    }

    public class MY3jR extends WebViewClient {
        public MY3jR(AadhaarActivity aadhaarActivity) {
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            sslErrorHandler.cancel();
        }
    }

    private Map<String, String> postProcessHeaders(Map<String, String> map) {
        if (map.containsKey("Set-Cookie")) {
            map.put("Set-KCookie", map.get("Set-Cookie"));
            map.remove("Set-Cookie");
        }
        if (map.containsKey("KCookie")) {
            map.put("Cookie", map.get("KCookie"));
            map.remove("KCookie");
        }
        return map;
    }

    private Map<String, String> transformOkHeaderToWkHeaders(Headers headers) {
        HashMap map = new HashMap();
        Map<String, List<String>> multimap = headers.toMultimap();
        for (String str : headers.names()) {
            map.put(str, TextUtils.join("|", multimap.get(str)));
        }
        return postProcessHeaders(map);
    }

    private Request transformWvReqToOkReq(RFQ3AA8 rfq3aa8) {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002b  */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        Uri[] uriArr;
        if (i10 != 1 || this.mFilePathCallback == null) {
            super.onActivityResult(i10, i11, intent);
            return;
        }
        if (i11 != -1) {
            uriArr = null;
        } else if (intent == null) {
            String str = this.mCameraPhotoPath;
            if (str != null) {
                uriArr = new Uri[]{Uri.parse(str)};
            } else {
                uriArr = null;
            }
        } else {
            String dataString = intent.getDataString();
            if (dataString != null) {
                uriArr = new Uri[]{Uri.parse(dataString)};
            } else {
                uriArr = null;
            }
        }
        this.mFilePathCallback.onReceiveValue(uriArr);
        this.mFilePathCallback = null;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(p650v9.AAnYcst.activity_aadhar);
        String stringExtra = getIntent().getStringExtra(SDKConstants.ASSET_TYPE_TOKEN);
        String stringExtra2 = getIntent().getStringExtra("EMAIL");
        String stringExtra3 = getIntent().getStringExtra(Ac.RFQ3AA8.GTM_KEY_MOBILE);
        String stringExtra4 = getIntent().getStringExtra(CJRConstants.CLIENT);
        String stringExtra5 = getIntent().getStringExtra("CASE-ID");
        String stringExtra6 = getIntent().getStringExtra("ENV");
        String strReplaceFirst = "1.1.3".replaceFirst(Pattern.quote("."), "_");
        this.version = strReplaceFirst;
        String str = "";
        this.version = strReplaceFirst.replace(".", "");
        HashMap map = new HashMap();
        map.put("k-token", stringExtra);
        map.put("email", stringExtra2);
        map.put("mobile", stringExtra3);
        map.put("client", stringExtra4);
        map.put("caseid", stringExtra5);
        map.put("version", this.version);
        ArrayList arrayList = new ArrayList();
        for (String str2 : map.keySet()) {
            String str3 = (String) map.get(str2);
            if (str3 != null) {
                arrayList.add(str2 + SFMiYa.EQUAL_TO + str3);
            }
        }
        String strJoin = TextUtils.join("&", arrayList);
        try {
            getApplicationContext().getAssets().open("udai.html");
        } catch (Exception e10) {
            e10.getLocalizedMessage();
        }
        Cu.AAnYcst aAnYcst = new Cu.AAnYcst("", this);
        WebView webView = (WebView) findViewById(p650v9.MY3jR.aadharwebview);
        this.webView = webView;
        WebSettings settings = webView.getSettings();
        this.webSettings = settings;
        settings.setAllowFileAccess(true);
        this.webSettings.setJavaScriptEnabled(true);
        WebView.setWebContentsDebuggingEnabled(false);
        this.webSettings.setLoadWithOverviewMode(true);
        String str4 = stringExtra6 + "/";
        if (TextUtils.isEmpty(str4)) {
            str = "test/";
        } else if (!str4.equals("prod/")) {
            str = str4;
        }
        this.webView.addJavascriptInterface(new Cu.MY3jR(), "interception");
        this.webView.setWebViewClient(new MY3jR(this));
        this.webView.addJavascriptInterface(aAnYcst, "kauth");
        this.webView.setWebChromeClient(new AAnYcst());
        this.webView.loadUrl("https://app.karza.in/" + str + "aadhaar-xml/?" + strJoin);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 != 4 || !this.webView.canGoBack()) {
            return super.onKeyDown(i10, keyEvent);
        }
        this.webView.goBack();
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        menuItem.getItemId();
        return super.onOptionsItemSelected(menuItem);
    }
}
