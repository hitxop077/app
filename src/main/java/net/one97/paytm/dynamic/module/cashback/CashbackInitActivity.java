package net.one97.paytm.dynamic.module.cashback;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.deeplink.Gyx10a;
import net.one97.paytm.referral.utility.XbU7b;
import net.one97.paytm.vipcashback.activity.AJRVIPCashBackActivity;
import net.one97.paytm.vipcashback.utils.W7Cnq5;
import p561sc.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CashbackInitActivity extends PaytmActivity {
    public static void handleDeepLinkIntent(Intent intent, Context context) {
        if (!intent.getBooleanExtra("EXTRA_DEEP_LINK_FLAG", false)) {
            Intent intent2 = new Intent(context, (Class<?>) AJRVIPCashBackActivity.class);
            intent2.putExtra("screen", "homescreen");
            intent2.putExtra("KEY_FRAGMENT", 0);
            intent2.putExtra("show_home_on_back", true);
            context.startActivity(intent2);
            return;
        }
        DeepLinkData deepLinkData = (DeepLinkData) intent.getParcelableExtra("EXTRA_DEEP_LINK_DATA");
        String stringExtra = intent.getStringExtra("identifier");
        if (!TextUtils.isEmpty(stringExtra) && ("referral".equalsIgnoreCase(stringExtra) || "referral-share".equalsIgnoreCase(deepLinkData.getUrlType()))) {
            XbU7b.eszJ2B0a.oZ7qYn(context, deepLinkData);
            return;
        }
        if (!TextUtils.isEmpty(stringExtra) && ("paytm_coins".equalsIgnoreCase(stringExtra) || "redeem_coins".equalsIgnoreCase(stringExtra))) {
            MY3jR.eszJ2B0a(context, deepLinkData);
            return;
        }
        if (!"business-app".equals(deepLinkData.getUrlType())) {
            W7Cnq5.eszJ2B0a(context, deepLinkData);
            return;
        }
        if (deepLinkData.getMDeepLinkUri() != null) {
            Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
            String queryParameter = mDeepLinkUri.getQueryParameter("url");
            String queryParameter2 = mDeepLinkUri.getQueryParameter("channel");
            if (TextUtils.isEmpty(queryParameter)) {
                return;
            }
            Gyx10a.eszJ2B0a.rjljd6i(context, "paytmmp://accept_money?featuretype=ump-web&url=" + queryParameter + "&channel=" + queryParameter2, null);
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        CashbackDataProvider.initCashbackModule(this);
        handleDeepLinkIntent(getIntent(), this);
        finish();
    }
}
