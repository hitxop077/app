package net.one97.paytm.oauth.utils;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import java.lang.ref.WeakReference;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.activity.OauthWebViewActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class Bv3FS extends p354lg.Bv3FS {
    public WeakReference gmzPK;
    public boolean vo5p9AUA;
    public String xINpNt2d;
    public p445og.AAnYcst zYD7SXW6;

    public Bv3FS(String str, boolean z10, Context context, p445og.AAnYcst aAnYcst) {
        super(str);
        this.xINpNt2d = str;
        this.vo5p9AUA = z10;
        this.gmzPK = new WeakReference(context);
        this.zYD7SXW6 = aAnYcst;
    }

    public final void aXYSYCVY(String str, boolean z10) {
        WeakReference weakReference = this.gmzPK;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        String strZPJpxWz = OauthModule.q1ORKN().zPJpxWz();
        if (TextUtils.isEmpty(strZPJpxWz)) {
            strZPJpxWz = p261ig.LNd998w.bsO5Vo().oG3PNj();
        }
        String strOZ7qYn = OauthModule.q1ORKN().oZ7qYn();
        if (TextUtils.isEmpty(strOZ7qYn)) {
            strOZ7qYn = p261ig.LNd998w.bsO5Vo().cn2fu();
        }
        if (!z10) {
            strZPJpxWz = strOZ7qYn;
        }
        Intent intent = new Intent((Context) this.gmzPK.get(), (Class<?>) OauthWebViewActivity.class);
        intent.putExtra("webview_url", strZPJpxWz);
        intent.putExtra("webview_title", str);
        ((Context) this.gmzPK.get()).startActivity(intent);
    }

    public void eszJ2B0a() {
        this.gmzPK = null;
        this.zYD7SXW6 = null;
    }

    @Override // p354lg.Bv3FS, android.text.style.ClickableSpan
    public void onClick(View view) {
        aXYSYCVY(this.xINpNt2d, this.vo5p9AUA);
        this.zYD7SXW6.hykDcAq(this.vo5p9AUA ? "Tnc_clicked" : "privacy_policy_clicked");
    }
}
