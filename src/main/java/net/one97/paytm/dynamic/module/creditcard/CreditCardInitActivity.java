package net.one97.paytm.dynamic.module.creditcard;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.deeplink.UjGBKKw;
import net.one97.paytm.deeplink.W7Cnq5;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.utils.CPitRVD;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CreditCardInitActivity extends PaytmActivity {
    public static final String PROD_URL = "https://webappsstatic.paytm.com/firstcard/v1/index.html";
    private static final String STAGING_URL = "https://webappsstatic-stg.s3.ap-south-1.amazonaws.com/firstcard/v1/index.html";
    private String activityNameFlag;
    private DeepLinkData deepLinkData;
    private String productId;

    private void checkForDeepLinkIntent(Intent intent, Context context) {
        if (getIntent().hasExtra("EXTRA_DEEP_LINK_DATA")) {
            DeepLinkData deepLinkData = (DeepLinkData) getIntent().getParcelableExtra("EXTRA_DEEP_LINK_DATA");
            this.deepLinkData = deepLinkData;
            if (deepLinkData != null && deepLinkData.getMDeepLinkUri() != null && this.deepLinkData.getMDeepLinkUri().getQueryParameter(SFMiYa.FAV_PRODUCT_ID) != null) {
                this.productId = this.deepLinkData.getMDeepLinkUri().getQueryParameter(SFMiYa.FAV_PRODUCT_ID);
            }
        }
        CreditCardConstant.saveProductId(this, this.productId);
        String stringExtra = intent.getStringExtra("EXTRA_ACTIVITY_FLAG");
        this.activityNameFlag = stringExtra;
        if (stringExtra == null || !stringExtra.equalsIgnoreCase(W7Cnq5.MY3jR.CCPassbookAuthActivity.name())) {
            launchH5Page("");
        } else {
            launchH5Page("?login");
        }
    }

    private boolean isAuthUser() {
        String strBsO5Vo = CPitRVD.eszJ2B0a(getApplicationContext()).bsO5Vo("sso_token=", "", false);
        return strBsO5Vo != "" && strBsO5Vo.length() > 0;
    }

    private boolean isUatFormType() {
        if (getIntent() == null || getIntent().getExtras() == null || !getIntent().getExtras().containsKey("formType")) {
            return false;
        }
        String string = getIntent().getExtras().getString("formType");
        return !TextUtils.isEmpty(string) && "url".equalsIgnoreCase(string);
    }

    private void launchH5Page(String str) {
        String strIQJlO = GTMLoader.pGHyP().iQJlO();
        if (TextUtils.isEmpty(strIQJlO)) {
            strIQJlO = PROD_URL;
        }
        if (isUatFormType()) {
            strIQJlO = getIntent().getExtras().getString("url", "");
        }
        String str2 = strIQJlO + str;
        Bundle bundle = new Bundle();
        bundle.putBoolean("showTitleBar", false);
        bundle.putString("entryPoint", "creditCardPage");
        if (isAuthUser()) {
            UjGBKKw.qLLw0g().n84TFkA9(CreditCardConstant.CREDIT_CARD_VERTICAL_NAME, CreditCardConstant.H5_CreditCard_Id, str2, bundle, null, false, this);
            return;
        }
        Intent intent = new Intent(this, (Class<?>) AJRAuthActivity.class);
        intent.putExtra("resultant activity", "CreditCardInitActivity");
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("isFromPCC", true);
        if (isUatFormType()) {
            bundle2.putString("formType", getIntent().getExtras().getString("formType"));
            bundle2.putString("url", strIQJlO);
        }
        intent.putExtra("resultant activity_bundle", bundle2);
        intent.putExtra("EXTRA_ACTIVITY_FLAG", this.activityNameFlag);
        startActivityForResult(intent, 4);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        CreditImplProvider.init(getApplicationContext());
        checkForDeepLinkIntent(getIntent(), this);
        finish();
    }
}
