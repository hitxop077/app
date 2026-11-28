package net.one97.paytm.finance;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.pairip.VMRunner;
import java.util.List;
import java.util.Set;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.deeplink.UjGBKKw;
import net.one97.paytm.dynamic.module.gold.GoldModuleHelper;
import net.one97.paytm.gtm.GTMLoader;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class FinanceInitActivity extends PaytmActivity {
    public static final String CIR_LAUNCH_URL_KEY = "fsCirLaunchUrl";
    private static final String TAG = "FinanceInitActivity";
    DeepLinkData deepLinkData;
    private String FINANCE_MODULE_NOT_ELIGIBLE_ACTIVITY = "com.finance.AJRPPNotEligible";
    private String CIR_PROD_LAUNCH_URL = "https://lms-static.paytm.com/cir/index.html";
    private String PP_INTENT_EXTRA_REJECTION_REASON = "pp_intent_extra_rejection_reason";
    private boolean isGold = false;
    private final String DEFAULT_POSTPAID_LAUNCH_URL = "https://lending-h5-postpaid-frontend-prod.s3.ap-south-1.amazonaws.com/index.html";
    private final String DEFAULT_PERSONAL_LOAN_URL = "https://lms-static.paytm.com/h5-personal-loan/index.html";
    private final String DEFAULT_EMI_URL = "https://lms-static.paytm.com/lending-h5-emi/index.html";
    private String UTF_8 = "UTF-8";
    private String androidText = "android";
    private String h5UrlText = "h5url";
    private String canPullDownText = "canPullDown";
    private String pullRefreshText = "pullRefresh";
    private String showTitleBarHeader = "showTitleBar";
    private String showProgressHeader = "showProgress";
    private String osAndroidText = "?os=android";
    private String titleVerticalDividerText = "titleVerticalDivider";
    private String paytmChangeBackButtonColor = "paytmChangeBackButtonColor";
    private String colorWhite = "#000000";
    private String uniqueId = "32f73f046fa80272c55dfa4cadfec575ba0a716c";

    /* JADX INFO: Access modifiers changed from: private */
    public void handleThroughH5(Intent intent, Context context) {
        CJRHomePageItem cJRHomePageItem = intent.hasExtra("extra_home_data") ? (CJRHomePageItem) getIntent().getExtras().getSerializable("extra_home_data") : new CJRHomePageItem();
        intent.putExtra("extra_is_default_param_reqd", true);
        intent.putExtra("EXTRA_DEEP_LINK_FLAG", true);
        this.deepLinkData = (DeepLinkData) intent.getParcelableExtra("EXTRA_DEEP_LINK_DATA");
        if (intent.getBooleanExtra("isFromClick", false) && intent.hasExtra("extra_home_data")) {
            openGoldH5Page();
            return;
        }
        DeepLinkData deepLinkData = this.deepLinkData;
        if (deepLinkData == null || TextUtils.isEmpty(deepLinkData.getMDeepLinkUrl())) {
            openGoldH5Page();
            return;
        }
        Uri.parse(this.deepLinkData.getMDeepLinkUrl()).getQueryParameter("From");
        if (this.deepLinkData.getMDeepLinkUrl().contains("paytmmp")) {
            String host = this.deepLinkData.getMDeepLinkUri().getHost();
            if (!TextUtils.isEmpty(host)) {
                cJRHomePageItem.setUrlType(host);
            }
            cJRHomePageItem.setDeeplink(this.deepLinkData.getMDeepLinkUrl());
            if (this.deepLinkData.getMDeepLinkUrl().contains("recharge_number")) {
                String queryParameter = this.deepLinkData.getMDeepLinkUri().getQueryParameter("recharge_number");
                if (!TextUtils.isEmpty(queryParameter)) {
                    intent.putExtra("mobile", queryParameter);
                }
            }
            Uri uriBuild = Uri.parse(this.deepLinkData.getMDeepLinkUrl()).buildUpon().build();
            Set<String> queryParameterNames = uriBuild.getQueryParameterNames();
            Bundle bundle = new Bundle();
            if (queryParameterNames != null && queryParameterNames.size() > 0) {
                for (String str : queryParameterNames) {
                    bundle.putString(str, uriBuild.getQueryParameters(str).get(0));
                }
                List<String> queryParameters = uriBuild.getQueryParameters("From");
                if (queryParameters != null && queryParameters.contains("Order_history")) {
                    openGoldH5Page();
                    return;
                }
            }
            String stringExtra = intent.getStringExtra(this.PP_INTENT_EXTRA_REJECTION_REASON);
            String str2 = (TextUtils.isEmpty(stringExtra) || !stringExtra.equalsIgnoreCase("notEligible")) ? null : this.FINANCE_MODULE_NOT_ELIGIBLE_ACTIVITY;
            if (TextUtils.isEmpty(str2)) {
                openGoldH5Page();
                return;
            }
            intent.setClassName(context, str2);
            intent.putExtra("extra_home_data", cJRHomePageItem);
            context.startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void launchCIR() {
        String str;
        String strMO2eijT = GTMLoader.pGHyP().mO2eijT(CIR_LAUNCH_URL_KEY);
        if (TextUtils.isEmpty(strMO2eijT)) {
            strMO2eijT = this.CIR_PROD_LAUNCH_URL;
        }
        DeepLinkData deepLinkData = this.deepLinkData;
        String str2 = "";
        if (deepLinkData == null || deepLinkData.getMDeepLinkUri() == null) {
            str = "";
        } else {
            String path = !TextUtils.isEmpty(this.deepLinkData.getMDeepLinkUri().getPath()) ? this.deepLinkData.getMDeepLinkUri().getPath() : "";
            if (!TextUtils.isEmpty(this.deepLinkData.getMDeepLinkUri().getQuery())) {
                str2 = "&" + this.deepLinkData.getMDeepLinkUri().getQuery();
            }
            String str3 = str2;
            str2 = path;
            str = str3;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean(this.canPullDownText, false);
        bundle.putBoolean(this.pullRefreshText, false);
        bundle.putBoolean(this.showTitleBarHeader, false);
        bundle.putBoolean(this.titleVerticalDividerText, false);
        bundle.putString(this.paytmChangeBackButtonColor, this.colorWhite);
        bundle.putString(this.showProgressHeader, "NO");
        UjGBKKw.qLLw0g().n84TFkA9("gold", this.uniqueId, strMO2eijT + str2 + this.osAndroidText + str, bundle, "", false, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:9:0x0033  */
    public void launchDev(String str) {
        String str2;
        DeepLinkData deepLinkData = this.deepLinkData;
        if (deepLinkData == null || deepLinkData.getMDeepLinkUri() == null) {
            str2 = "";
        } else {
            String[] strArrSplit = this.deepLinkData.getMDeepLinkUri().toString().split("\\?");
            if (strArrSplit.length == 2) {
                str2 = "&" + strArrSplit[1];
            } else {
                str2 = "";
            }
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean(this.canPullDownText, false);
        bundle.putBoolean(this.pullRefreshText, false);
        bundle.putBoolean(this.showTitleBarHeader, false);
        bundle.putString(this.showProgressHeader, "NO");
        UjGBKKw.qLLw0g().n84TFkA9("gold", GoldModuleHelper.GoldConstant.GOLD_UNIQUE_ID, str + this.osAndroidText + str2, bundle, "", false, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void launchEMI() {
        String string;
        String str;
        String str2 = "";
        String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("lendingemih5", "");
        if (TextUtils.isEmpty(strKHUok5hr)) {
            string = "https://lms-static.paytm.com/lending-h5-emi/index.html";
        } else {
            try {
                string = new JSONObject(strKHUok5hr).getJSONObject(this.androidText).getString(this.h5UrlText);
            } catch (Exception e10) {
                e10.getMessage();
                string = "https://lms-static.paytm.com/lending-h5-emi/index.html";
            }
        }
        DeepLinkData deepLinkData = this.deepLinkData;
        if (deepLinkData == null || deepLinkData.getMDeepLinkUri() == null) {
            str = "";
        } else {
            String path = !TextUtils.isEmpty(this.deepLinkData.getMDeepLinkUri().getPath()) ? this.deepLinkData.getMDeepLinkUri().getPath() : "";
            if (!TextUtils.isEmpty(this.deepLinkData.getMDeepLinkUri().getQuery())) {
                str2 = "&" + this.deepLinkData.getMDeepLinkUri().getQuery();
            }
            String str3 = str2;
            str2 = path;
            str = str3;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean(this.canPullDownText, false);
        bundle.putBoolean(this.pullRefreshText, false);
        bundle.putBoolean(this.showTitleBarHeader, false);
        bundle.putBoolean(this.titleVerticalDividerText, false);
        bundle.putString(this.paytmChangeBackButtonColor, this.colorWhite);
        bundle.putString(this.showProgressHeader, "NO");
        UjGBKKw.qLLw0g().n84TFkA9("gold", this.uniqueId, string + str2 + this.osAndroidText + str, bundle, "", false, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void launchPL() {
        String string;
        String str;
        String str2 = "";
        String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("lendingplh5", "");
        if (TextUtils.isEmpty(strKHUok5hr)) {
            string = "https://lms-static.paytm.com/h5-personal-loan/index.html";
        } else {
            try {
                string = new JSONObject(strKHUok5hr).getJSONObject(this.androidText).getString(this.h5UrlText);
            } catch (Exception e10) {
                e10.getMessage();
                string = "https://lms-static.paytm.com/h5-personal-loan/index.html";
            }
        }
        DeepLinkData deepLinkData = this.deepLinkData;
        if (deepLinkData == null || deepLinkData.getMDeepLinkUri() == null) {
            str = "";
        } else {
            String path = !TextUtils.isEmpty(this.deepLinkData.getMDeepLinkUri().getPath()) ? this.deepLinkData.getMDeepLinkUri().getPath() : "";
            if (!TextUtils.isEmpty(this.deepLinkData.getMDeepLinkUri().getQuery())) {
                str2 = "&" + this.deepLinkData.getMDeepLinkUri().getQuery();
            }
            String str3 = str2;
            str2 = path;
            str = str3;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean(this.canPullDownText, false);
        bundle.putBoolean(this.pullRefreshText, false);
        bundle.putBoolean(this.showTitleBarHeader, false);
        bundle.putBoolean(this.titleVerticalDividerText, false);
        bundle.putString(this.paytmChangeBackButtonColor, this.colorWhite);
        bundle.putString(this.showProgressHeader, "NO");
        UjGBKKw.qLLw0g().n84TFkA9("gold", this.uniqueId, string + str2 + this.osAndroidText + str, bundle, "", false, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void launchPostpaid() {
        String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("pph5onboarding", "");
        if (TextUtils.isEmpty(strKHUok5hr)) {
            openPPH5("https://lending-h5-postpaid-frontend-prod.s3.ap-south-1.amazonaws.com/index.html");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(strKHUok5hr).getJSONObject(this.androidText);
            jSONObject.getString("render");
            jSONObject.getString("minVersion");
            openPPH5(jSONObject.getString(this.h5UrlText));
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    private void openGoldH5Page() {
        GoldModuleHelper.INSTANCE.loadGoldControllerActivity(this, this.deepLinkData);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0033  */
    private void openPPH5(String str) {
        String str2;
        DeepLinkData deepLinkData = this.deepLinkData;
        if (deepLinkData == null || deepLinkData.getMDeepLinkUri() == null) {
            str2 = "";
        } else {
            String[] strArrSplit = this.deepLinkData.getMDeepLinkUri().toString().split("\\?");
            if (strArrSplit.length >= 2) {
                str2 = "&" + strArrSplit[1];
            } else {
                str2 = "";
            }
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean(this.canPullDownText, false);
        bundle.putBoolean(this.pullRefreshText, false);
        bundle.putBoolean(this.showTitleBarHeader, false);
        bundle.putString(this.showProgressHeader, "NO");
        UjGBKKw.qLLw0g().n84TFkA9("gold", GoldModuleHelper.GoldConstant.GOLD_UNIQUE_ID, str + this.osAndroidText + str2, bundle, "", false, this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        FinanceDataProvider.initFianceApp(CJRJarvisApplication.getAppContext());
        super.attachBaseContext(context);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        VMRunner.invoke("5qYXOaEHjJivhZzT", new Object[]{this, bundle});
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        finish();
    }
}
