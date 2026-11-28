package net.one97.paytm.dynamic.module.mall.communicator.helper;

import android.content.Context;
import android.webkit.JavascriptInterface;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRServerUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class WebViewSsoTokenInterface {
    Context mContext;

    public WebViewSsoTokenInterface(Context context) {
        this.mContext = context;
    }

    @JavascriptInterface
    public String getSsoToken() {
        return CJRServerUtility.getSSOToken(this.mContext);
    }
}
