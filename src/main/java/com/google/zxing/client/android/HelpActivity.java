package com.google.zxing.client.android;

import S0.AXWzg4r;
import S0.O5Z56VT6;
import S0.SFMiYa;
import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.webkit.WebView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HelpActivity extends Activity {
    public static final String vo5p9AUA = "file:///android_asset/html-" + SFMiYa.osx7Pl0E() + '/';
    public WebView njNibPNp;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(AXWzg4r.help);
        WebView webView = (WebView) findViewById(O5Z56VT6.help_contents);
        this.njNibPNp = webView;
        if (bundle != null) {
            webView.restoreState(bundle);
            return;
        }
        webView.loadUrl(vo5p9AUA + "index.html");
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 != 4 || !this.njNibPNp.canGoBack()) {
            return super.onKeyDown(i10, keyEvent);
        }
        this.njNibPNp.goBack();
        return true;
    }
}
