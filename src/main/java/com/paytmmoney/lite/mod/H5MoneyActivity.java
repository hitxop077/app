package com.paytmmoney.lite.mod;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.URLUtil;
import androidx.appcompat.app.AppCompatActivity;
import com.paytmmoney.lite.mod.util.MoneyUtils;
import com.paytmmoney.lite.mod.util.PMConstants;
import java.util.Objects;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class H5MoneyActivity extends AppCompatActivity {
    private DeepLinkData deepLinkData;

    private void checkForDeepLinkIntent(Intent intent) {
        if (intent.getExtras() == null || !getIntent().hasExtra("EXTRA_DEEP_LINK_DATA")) {
            return;
        }
        DeepLinkData deepLinkData = (DeepLinkData) getIntent().getParcelableExtra("EXTRA_DEEP_LINK_DATA");
        this.deepLinkData = deepLinkData;
        if (deepLinkData != null) {
            this.deepLinkData.getMDeepLinkUrl();
        }
    }

    private void checkIsUserLogged() {
        try {
            PaytmMoneyManager paytmMoneyManager = PaytmMoneyManager.INSTANCE;
            if (paytmMoneyManager.isUserSignedIn(this).booleanValue()) {
                handleAppRedirection();
            } else {
                paytmMoneyManager.openPaytmAuthActivity(this);
            }
        } catch (NullPointerException e10) {
            e10.getMessage();
        }
    }

    private void handleAppRedirection() {
        Objects.toString(this.deepLinkData);
        DeepLinkData deepLinkData = this.deepLinkData;
        if (deepLinkData == null || TextUtils.isEmpty(deepLinkData.getMDeepLinkUrl())) {
            finish();
            return;
        }
        this.deepLinkData.getMUrlType();
        Objects.toString(this.deepLinkData.getMDeepLinkUri());
        PaytmMoneyManager paytmMoneyManager = PaytmMoneyManager.INSTANCE;
        paytmMoneyManager.getBuildType();
        Uri uri = Uri.parse(this.deepLinkData.getMDeepLinkUrl());
        String str = paytmMoneyManager.getBuildType().equals(SDKConstants.KEY_STAGING_API) ? PMConstants.PM_MINI_STAGING_BUNDLE_URL : PMConstants.PM_MINI_PROD_BUNDLE_URL;
        String queryParameter = uri.getQueryParameter("pageName");
        if (!TextUtils.isEmpty(queryParameter)) {
            str = str + queryParameter;
        }
        invokeGenericH5Flow(str, PMConstants.MONEY_VERTICAL_NAME, PMConstants.PM_MINI_UNIQUE_ID);
    }

    private void invokeGenericH5Flow(String str, String str2, String str3) {
        Objects.toString(this.deepLinkData);
        launchH5Page(str, str2, str3);
        finish();
    }

    private void launchH5Page(String str, String str2, String str3) {
        if (URLUtil.isValidUrl(str)) {
            PaytmMoneyManager.INSTANCE.openH5Container(this, str2, str3, str, this.deepLinkData.getMDeepLinkUrl(), getH5ParamsBundle());
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        ssvz6b3.MY3jR.eszJ2B0a(this);
    }

    public Bundle getH5ParamsBundle() {
        Bundle bundle = new Bundle();
        bundle.putString("pullRefresh", "NO");
        bundle.putString("canPullDown", "NO");
        bundle.putBoolean("paytmShowTitleBar", false);
        PaytmMoneyManager paytmMoneyManager = PaytmMoneyManager.INSTANCE;
        bundle.putString(SDKConstants.KEY_SSO_TOKEN, paytmMoneyManager.getSsoToken(getApplicationContext()));
        bundle.putString("userId", paytmMoneyManager.getUserId(getApplicationContext()));
        bundle.putString("Authorization", paytmMoneyManager.getAuthValue());
        bundle.putString("buildType", paytmMoneyManager.getBuildType());
        bundle.putString("ipv4", p497q7.Lx1jI.r5PETn(this));
        bundle.putLong("utc_offset", MoneyUtils.getUtcOffset());
        bundle.putString(PayUtility.PLATFORM, "android");
        bundle.putString(p497q7.SFMiYa.COUNTLY_KEY_APP_VERSION, paytmMoneyManager.getAppVersion());
        bundle.putString("device_id", p497q7.Lx1jI.dhljW(getApplicationContext()));
        bundle.putString("model", Build.MANUFACTURER + " " + Build.MODEL);
        bundle.putInt("os_version", p497q7.Lx1jI.wzitIAJ8());
        bundle.putString("showProgress", "YES");
        bundle.putString("paytmChangeStatusBarColor", "#012B72");
        bundle.putString("clientId", paytmMoneyManager.getClientId());
        bundle.putString("pancard", paytmMoneyManager.getUserPancard(getApplicationContext()));
        return bundle;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 3) {
            if (i11 == -1) {
                checkIsUserLogged();
            } else {
                finish();
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        checkForDeepLinkIntent(getIntent());
        checkIsUserLogged();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
    }
}
