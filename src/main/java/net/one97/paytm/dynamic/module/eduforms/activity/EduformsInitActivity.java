package net.one97.paytm.dynamic.module.eduforms.activity;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import android.widget.LinearLayout;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.R;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.deeplink.Gyx10a;
import net.one97.paytm.deeplink.UjGBKKw;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.utils.O0DWnU;
import net.one97.storefront.utils.SFConstants;
import p497q7.AXWzg4r;
import p497q7.LNd998w;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p624ud.RFQ3AA8;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class EduformsInitActivity extends PaytmActivity {
    DeepLinkData deepLinkData;
    private String eduFormH5URL = "";
    private String educationText = SFMiYa.URL_TYPE_EDUCATION;
    private final String INSTALLER_PACKAGE_NAME = SFConstants.COM_ANDROID_VENDING;

    private boolean checkAppVersion(String str) {
        String str2;
        String[] strArrSplit = str.split("\\.");
        int i10 = Integer.parseInt(strArrSplit[0]);
        int i11 = Integer.parseInt(strArrSplit[1]);
        int i12 = Integer.parseInt(strArrSplit[2]);
        try {
            str2 = getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.getMessage();
            str2 = null;
        }
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        String[] strArrSplit2 = str2.split("\\.");
        int i13 = Integer.parseInt(strArrSplit2[0]);
        int i14 = Integer.parseInt(strArrSplit2[1]);
        int i15 = Integer.parseInt(strArrSplit2[2]);
        if (i10 > i13) {
            return false;
        }
        if (i10 == i13) {
            if (i11 > i14) {
                return false;
            }
            if (i11 == i14 && i12 > i15) {
                return false;
            }
        }
        return true;
    }

    private String getUniqueDeviceId() {
        try {
            return LNd998w.rrOpSI(this);
        } catch (Exception unused) {
            return "";
        }
    }

    private void initEduformsLib() {
        RFQ3AA8.eszJ2B0a.eszJ2B0a(this.educationText, new RFQ3AA8.AAnYcst() { // from class: net.one97.paytm.dynamic.module.eduforms.activity.MY3jR
            @Override // ud.RFQ3AA8.AAnYcst
            public final void eszJ2B0a(String str, RFQ3AA8.InterfaceC2281RFQ3AA8 interfaceC2281RFQ3AA8) {
                this.eszJ2B0a.lambda$initEduformsLib$0(str, interfaceC2281RFQ3AA8);
            }
        });
    }

    private boolean isPlayStoreInstall() {
        try {
            PackageManager packageManager = getPackageManager();
            if (packageManager == null) {
                return false;
            }
            String installerPackageName = packageManager.getInstallerPackageName(getPackageName());
            if (TextUtils.isEmpty(installerPackageName)) {
                return false;
            }
            return SFConstants.COM_ANDROID_VENDING.equalsIgnoreCase(installerPackageName);
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initEduformsLib$0(String str, RFQ3AA8.InterfaceC2281RFQ3AA8 interfaceC2281RFQ3AA8) {
        if (interfaceC2281RFQ3AA8 == null) {
        }
        str.getClass();
        switch (str) {
            case "networkType":
                interfaceC2281RFQ3AA8.onResult(LNd998w.z3luKc(this));
                break;
            case "lastName":
                interfaceC2281RFQ3AA8.onResult(Lx1jI.pwNLHN6(this));
                break;
            case "deviceLocale":
                interfaceC2281RFQ3AA8.onResult(Lx1jI.xAepMXB());
                break;
            case "mobile":
                interfaceC2281RFQ3AA8.onResult(LNd998w.fk0tr(this));
                break;
            case "userId":
                interfaceC2281RFQ3AA8.onResult(LNd998w.gOqrBax(this));
                break;
            case "appVersionCode":
                interfaceC2281RFQ3AA8.onResult(722046);
                break;
            case "appVersionName":
                interfaceC2281RFQ3AA8.onResult(Lx1jI.aNB31q(this));
                break;
            case "email":
                interfaceC2281RFQ3AA8.onResult(LNd998w.bsO5Vo(this));
                break;
            case "firstName":
                interfaceC2281RFQ3AA8.onResult(Lx1jI.ax4dV(this));
                break;
            case "deviceImei":
                interfaceC2281RFQ3AA8.onResult(getUniqueDeviceId());
                break;
            case "deviceName":
                interfaceC2281RFQ3AA8.onResult(Build.MODEL);
                break;
            case "ssoToken":
                interfaceC2281RFQ3AA8.onResult(O0DWnU.oZ7qYn(this));
                break;
            case "deviceId":
                interfaceC2281RFQ3AA8.onResult(Settings.Secure.getString(getContentResolver(), "android_id"));
                break;
            case "isPlaystoreInstall":
                interfaceC2281RFQ3AA8.onResult(Boolean.valueOf(isPlayStoreInstall()));
                break;
            case "osVersion":
                interfaceC2281RFQ3AA8.onResult(Integer.valueOf(Lx1jI.wzitIAJ8()));
                break;
            case "platform":
                interfaceC2281RFQ3AA8.onResult(SDKConstants.OS_TYPE);
                break;
            case "deviceManufacturer":
                interfaceC2281RFQ3AA8.onResult(Build.MANUFACTURER);
                break;
            default:
                interfaceC2281RFQ3AA8.onResult("");
                break;
        }
    }

    private void launchFeeConfigCheck(String str, int i10, String str2) {
        if (TextUtils.isEmpty(str) || i10 > Build.VERSION.SDK_INT || !checkAppVersion(str2)) {
            Gyx10a.eszJ2B0a.rjljd6i(this, "paytmmp://utility?url=https://catalog.paytm.com/v1/mobile/getproductlist/46007?group=brand", null);
        } else {
            this.eduFormH5URL = str;
            openEduH5PageDev();
        }
    }

    private void launchUsingIntent(Intent intent) {
        if (intent.hasExtra("RESULTANT_ACTIVITY_NAME")) {
            intent.setClassName(this, intent.getStringExtra("RESULTANT_ACTIVITY_NAME"));
            startActivity(intent);
        }
    }

    private void openH5Page(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(O0DWnU.oZ7qYn(this))) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("canPullDown", false);
        bundle.putBoolean("pullRefresh", false);
        bundle.putBoolean("showTitleBar", false);
        bundle.putBoolean("titleVerticalDivider", false);
        bundle.putString("paytmChangeBackButtonColor", "#000000");
        bundle.putString("showProgress", "NO");
        UjGBKKw.qLLw0g().n84TFkA9(this.educationText, "bbd2fe663bab76d2e140a4706b50fd80e2cf01ea", str, bundle, "", false, this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initEduformsLib();
        getSupportActionBar().uTIfLNK0();
        if (!LNd998w.dhljW(this)) {
            AXWzg4r.rjljd6i(new AXWzg4r.VVpVRy() { // from class: net.one97.paytm.dynamic.module.eduforms.activity.EduformsInitActivity.1
                @Override // q7.AXWzg4r.VVpVRy
                public void onOkClick() {
                    EduformsInitActivity.this.finish();
                }
            });
            AXWzg4r.zPJpxWz(this, getString(R.string.no_network_title), getString(R.string.network_error_message));
            return;
        }
        if (getIntent() == null || !getIntent().hasExtra("EXTRA_DEEP_LINK_DATA")) {
            if (getIntent() != null) {
                if (getIntent().hasExtra("H5_URL")) {
                    openH5Page(getIntent().getStringExtra("H5_URL"));
                } else {
                    launchUsingIntent(getIntent());
                }
                finish();
                return;
            }
            return;
        }
        DeepLinkData deepLinkData = (DeepLinkData) getIntent().getExtras().getParcelable("EXTRA_DEEP_LINK_DATA");
        this.deepLinkData = deepLinkData;
        if (deepLinkData.getUrlType().equalsIgnoreCase("edu-open-h5")) {
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
            linearLayout.setGravity(17);
            setContentView(linearLayout);
            LottieAnimationView lottieAnimationView = new LottieAnimationView(this);
            linearLayout.addView(lottieAnimationView);
            lottieAnimationView.setLayoutParams(new LinearLayout.LayoutParams(LNd998w.osx7Pl0E(120), LNd998w.osx7Pl0E(60)));
            lottieAnimationView.setAnimation("Payments-Loader.json");
            lottieAnimationView.loop(true);
            lottieAnimationView.playAnimation();
            getSupportActionBar().uTIfLNK0();
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("edu_fee_h5_min_supported_app_version", "8.7.0");
            launchFeeConfigCheck(GTMLoader.pGHyP().kHUok5hr("edu_fee_h5_launch_url", "https://www.paytm.com/edu-fee-h5/"), GTMLoader.pGHyP().pIeOLUO0("edu_fee_h5_min_supported_os_version", 23), strKHUok5hr);
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        finish();
    }

    private void openEduH5PageDev() {
        DeepLinkData deepLinkData = this.deepLinkData;
        String strReplace = "";
        if (deepLinkData != null && !TextUtils.isEmpty(deepLinkData.getMDeepLinkUrl()) && this.deepLinkData.getMDeepLinkUrl().contains("paytmmp://edu-open-h5?qrCodeParams")) {
            strReplace = this.deepLinkData.getMDeepLinkUrl().replace("paytmmp://edu-open-h5", "");
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("canPullDown", false);
        bundle.putBoolean("pullRefresh", false);
        bundle.putBoolean(pJAFbdR.HAldBSYevn, false);
        bundle.putBoolean("titleVerticalDivider", false);
        bundle.putString("paytmChangeBackButtonColor", "#000000");
        bundle.putString("showProgress", "NO");
        Uri uri = Uri.parse(this.eduFormH5URL);
        UjGBKKw.qLLw0g().n84TFkA9(this.educationText, "bbd2fe663bab76d2e140a4706b50fd80e2cf01ea", uri.toString() + strReplace, bundle, "", false, this);
    }
}
