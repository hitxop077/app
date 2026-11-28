package net.one97.paytm.nearbuy_h5;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.deeplink.UjGBKKw;
import p480pl.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class NearbuyInitActivity extends AppCompatActivity {
    public DeepLinkData njNibPNp;

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getIntent() != null && getIntent().hasExtra("EXTRA_DEEP_LINK_DATA")) {
            DeepLinkData deepLinkData = (DeepLinkData) getIntent().getExtras().getParcelable("EXTRA_DEEP_LINK_DATA");
            this.njNibPNp = deepLinkData;
            if (deepLinkData.getUrlType().equalsIgnoreCase("nearbuy")) {
                uahdTd(this.njNibPNp);
            }
        }
        finish();
    }

    public final void uahdTd(DeepLinkData deepLinkData) {
        if (deepLinkData == null || TextUtils.isEmpty(deepLinkData.getUrlType())) {
            return;
        }
        String queryParameter = "https://h5.nearbuy.com/";
        if (deepLinkData.getMDeepLinkUri() != null) {
            if (deepLinkData.getMDeepLinkUri().getQueryParameter("h5_url") != null) {
                queryParameter = deepLinkData.getMDeepLinkUri().getQueryParameter("h5_url");
            } else {
                queryParameter = MY3jR.mTWLV() ? "https://www.nearbuystag.in" : "https://h5.nearbuy.com/";
                if (!TextUtils.isEmpty(deepLinkData.getMDeepLinkUri().getQuery())) {
                    queryParameter = queryParameter + "?" + deepLinkData.getMDeepLinkUri().getQuery();
                }
            }
        }
        String str = queryParameter;
        Bundle bundle = new Bundle();
        bundle.putBoolean("canPullDown", false);
        bundle.putBoolean("pullRefresh", false);
        bundle.putBoolean("showTitleBar", false);
        bundle.putBoolean("titleVerticalDivider", false);
        bundle.putString("paytmChangeBackButtonColor", "#000000");
        bundle.putString("showProgress", "NO");
        UjGBKKw.qLLw0g().n84TFkA9("nearbuy", "978832f7059a81e7c443187e5967fa4d9ac0b7fc", str, bundle, "", false, this);
    }
}
