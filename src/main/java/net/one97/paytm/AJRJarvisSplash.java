package net.one97.paytm;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewTreeObserver;
import java.util.HashMap;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.activity.PaySendActivityV2;
import net.one97.paytm.utils.CJRSplashInitLib;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AJRJarvisSplash extends PaytmActivity {
    public net.one97.paytm.landingpage.utils.W7Cnq5 njNibPNp;
    public ViewTreeObserver.OnWindowFocusChangeListener vo5p9AUA = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: net.one97.paytm.Bv3FS
        @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
        public final void onWindowFocusChanged(boolean z10) {
            this.eszJ2B0a.kbvYIwF(z10);
        }
    };

    private void gmzPK() {
        new net.one97.paytm.homepage.utils.LNd998w().eLbhX59K(getApplicationContext());
        vo5p9AUA();
        CJRSplashInitLib.getInstance().executeSplashWorkerThread2(this, getIntent());
        try {
            if (GTMLoader.pGHyP().lfkSI()) {
                com.paytm.notification.GU39Hcg.aXYSYCVY.yiLiUsMh(p497q7.Lx1jI.mdZSo(getApplicationContext()));
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void fdmP9GD() {
        getWindow().getDecorView().getViewTreeObserver().removeOnWindowFocusChangeListener(this.vo5p9AUA);
    }

    public boolean i2VlO() {
        return (getIntent().getFlags() & 1048576) == 1048576;
    }

    public final /* synthetic */ void kbvYIwF(boolean z10) {
        if (!z10 || CJRSplashInitLib.getInstance().isNativeSdkAppInvoke()) {
            return;
        }
        gmzPK();
    }

    public final void ldrPnFf5() {
        Intent intent = new Intent(this, (Class<?>) PaySendActivityV2.class);
        intent.addFlags(268435456);
        intent.addFlags(67108864);
        intent.putExtra("scan_only", false);
        startActivity(intent);
        overridePendingTransition(0, 0);
        finish();
    }

    public final void nimiGA(Intent intent) {
        ((CJRJarvisApplication) getApplication()).setSelectedCatalog(null);
        if (this.njNibPNp != null) {
            intent.addFlags(65536);
        }
        startActivity(intent);
    }

    public final void njNibPNp() {
        CJRHomePageItem cJRHomePageItemIvfTYNl;
        p497q7.LNd998w.rCZ0V("MAP", "loadHomePage");
        if (CJRSplashInitLib.getInstance().openPaymentActivity(this, getIntent())) {
            return;
        }
        Intent intentELbhX59K = net.one97.paytm.utils.YcaGN.eszJ2B0a.eLbhX59K(this);
        if (TextUtils.isEmpty(getIntent().getStringExtra(p497q7.SFMiYa.EXTRA_INTENT_REFERRAL_SOURCE))) {
            cJRHomePageItemIvfTYNl = null;
        } else {
            net.one97.paytm.landingpage.utils.W7Cnq5 w7Cnq5 = new net.one97.paytm.landingpage.utils.W7Cnq5(this);
            this.njNibPNp = w7Cnq5;
            cJRHomePageItemIvfTYNl = w7Cnq5.osx7Pl0E();
            if (cJRHomePageItemIvfTYNl != null) {
                intentELbhX59K.putExtra(p497q7.SFMiYa.EXTRA_IS_REF_DATA, true);
                intentELbhX59K.putExtra(p497q7.SFMiYa.EXTRA_REF_DATA, cJRHomePageItemIvfTYNl);
            }
        }
        if (!getIntent().getBooleanExtra(p497q7.SFMiYa.FROM_PUSH_NOTIFICATION, false)) {
            Uri data = getIntent().getData();
            if (data != null) {
                cJRHomePageItemIvfTYNl = net.one97.paytm.utils.XbU7b.ivfTYNl(this, data.toString());
                if (cJRHomePageItemIvfTYNl != null && cJRHomePageItemIvfTYNl.getURLType() != null && cJRHomePageItemIvfTYNl.getURLType().equalsIgnoreCase("merchantpayment")) {
                    if (net.one97.paytm.utils.O0DWnU.oZ7qYn(getApplicationContext()) != null) {
                        net.one97.paytm.deeplink.Gyx10a.eszJ2B0a.rjljd6i(this, cJRHomePageItemIvfTYNl.getDeeplink(), net.one97.paytm.deeplink.NUIvmoc.eszJ2B0a.dUI84(cJRHomePageItemIvfTYNl));
                        return;
                    }
                    Intent intent = new Intent(this, (Class<?>) AJRAuthActivity.class);
                    intent.putExtra("launchSignUp", false);
                    intent.putExtra(p497q7.SFMiYa.SET_RESULT_REQUIRED, true);
                    startActivityForResult(intent, 50000);
                    return;
                }
                if (cJRHomePageItemIvfTYNl == null && !TextUtils.isEmpty(data.toString()) && data.toString().startsWith("paytmmp")) {
                    intentELbhX59K.putExtra("resultant fragment type", p497q7.SFMiYa.URL_TYPE_MAIN);
                } else if (cJRHomePageItemIvfTYNl != null) {
                    String uRLType = cJRHomePageItemIvfTYNl.getURLType();
                    if (uRLType != null && (uRLType.equalsIgnoreCase(p497q7.SFMiYa.URL_TYPE_PRIMARY_HOMEPAGE) || uRLType.equalsIgnoreCase("open"))) {
                        intentELbhX59K.putExtra("resultant fragment type", p497q7.SFMiYa.URL_TYPE_MAIN);
                    } else if (uRLType != null && uRLType.equalsIgnoreCase(p497q7.SFMiYa.URL_TYPE_SHEROSE)) {
                        intentELbhX59K.putExtra(p497q7.SFMiYa.EXTRA_OPEN_SHEROSE_TAB, p497q7.SFMiYa.URL_TYPE_MAIN);
                        intentELbhX59K.putExtra("extra_home_data", cJRHomePageItemIvfTYNl);
                    } else if (!TextUtils.isEmpty(data.toString()) && data.toString().startsWith("paytmmp") && p497q7.SFMiYa.URL_TYPE_NEWS_DETAILS.equals(uRLType)) {
                        intentELbhX59K.putExtra("extra_home_data", cJRHomePageItemIvfTYNl);
                        intentELbhX59K.putExtra(p497q7.SFMiYa.EXTRA_NEWS_DETAILS_PAGE, true);
                    }
                }
            }
            if (cJRHomePageItemIvfTYNl != null && cJRHomePageItemIvfTYNl.getURLType() != null && cJRHomePageItemIvfTYNl.getURLType().equalsIgnoreCase("myprofile")) {
                intentELbhX59K.putExtra("resultant fragment type", "myprofile");
            }
            if (cJRHomePageItemIvfTYNl != null && data != null && !TextUtils.isEmpty(data.toString()) && (data.toString().contains("https") || data.toString().contains("http"))) {
                intentELbhX59K.putExtra("urlToCheck", cJRHomePageItemIvfTYNl.getDeeplink());
            } else if (data != null && !TextUtils.isEmpty(data.toString())) {
                intentELbhX59K.putExtra("urlToCheck", data.toString());
            }
        }
        boolean booleanExtra = getIntent().getBooleanExtra(p497q7.SFMiYa.EXTRA_INTENT_FROM_WEAR, false);
        boolean booleanExtra2 = getIntent().getBooleanExtra(p497q7.SFMiYa.EXTRA_INTENT_FROM_WEAR_LAUNCH_FAVOURITES, false);
        if (booleanExtra) {
            String stringExtra = getIntent().getStringExtra("resultant fragment type");
            intentELbhX59K.putExtra(p497q7.SFMiYa.EXTRA_INTENT_FROM_WEAR_LAUNCH_FAVOURITES, booleanExtra2);
            if (!TextUtils.isEmpty(stringExtra)) {
                intentELbhX59K.putExtra("resultant fragment type", stringExtra);
            }
        }
        if (getIntent().hasExtra(p497q7.SFMiYa.INTENT_QUERY)) {
            intentELbhX59K.putExtra(p497q7.SFMiYa.INTENT_QUERY, getIntent().getStringExtra(p497q7.SFMiYa.INTENT_QUERY));
        }
        boolean booleanExtra3 = getIntent().getBooleanExtra(p497q7.SFMiYa.IS_FROM_NOTIFICATION, false);
        Bundle bundle = getIntent().getExtras() != null ? getIntent().getExtras().getBundle(p497q7.SFMiYa.NOTIFICATION_BUNDLE) : null;
        intentELbhX59K.putExtra(p497q7.SFMiYa.WAS_LAUNCHED_FROM_RECENT, i2VlO());
        if (booleanExtra3) {
            if (bundle != null) {
                intentELbhX59K.putExtra(p497q7.SFMiYa.DEEP_LINK_URL, bundle.getString("url_type", ""));
            }
            intentELbhX59K.putExtra(p497q7.SFMiYa.IS_FROM_NOTIFICATION, true);
        }
        intentELbhX59K.putExtra(p497q7.SFMiYa.NOTIFICATION_BUNDLE, bundle);
        nimiGA(intentELbhX59K);
        overridePendingTransition(0, 0);
        finish();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 50002) {
            setResult(-1, intent);
            finish();
            return;
        }
        if (i10 == 50001) {
            if (!p497q7.LNd998w.iQPti(getApplicationContext())) {
                setResult(-1, intent);
                finish();
                return;
            } else {
                if (getIntent() != null) {
                    CJRSplashInitLib.getInstance().sendAppInvokeLoginEvent(getIntent(), this, SDKConstants.AI_LOGIN_SCREEN);
                }
                CJRSplashInitLib.getInstance().openPaymentActivity(this, getIntent());
                return;
            }
        }
        if (i10 == 50000) {
            if (!p497q7.LNd998w.iQPti(getApplicationContext())) {
                setResult(-1, intent);
                finish();
                return;
            } else {
                CJRHomePageItem cJRHomePageItemIvfTYNl = net.one97.paytm.utils.XbU7b.ivfTYNl(this, getIntent().getData().toString());
                net.one97.paytm.deeplink.Gyx10a.eszJ2B0a.rjljd6i(this, cJRHomePageItemIvfTYNl.getDeeplink(), net.one97.paytm.deeplink.NUIvmoc.eszJ2B0a.dUI84(cJRHomePageItemIvfTYNl));
                return;
            }
        }
        if (i10 != 50003 || intent == null) {
            return;
        }
        Intent intent2 = new Intent();
        String str = SDKConstants.RESPONSE;
        intent2.putExtra(str, intent.getStringExtra(str));
        intent2.putExtra(p497q7.SFMiYa.NATIVE_SDK_FOR_MERCHANT_Message, intent.getStringExtra(p497q7.SFMiYa.NATIVE_SDK_FOR_MERCHANT_Message));
        setResult(i11, intent2);
        finish();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        xINpNt2d();
        CJRSplashInitLib.getInstance().initAllLib(this, getIntent());
        CJRSplashInitLib.getInstance().setNativeSdkAppInvoke(false);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        fdmP9GD();
        CJRSplashInitLib.clear();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    public final void vo5p9AUA() {
        if (!getIntent().getBooleanExtra(p497q7.SFMiYa.FROM_SHORTCUT, false)) {
            njNibPNp();
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("mobile_homescreen_icon_name", p497q7.SFMiYa.URL_TYPE_SCAN);
            net.one97.paytm.gtm.LNd998w.jwHWK("mobile_homescreen_paytm_icon_clicked", map, getApplicationContext());
        } catch (Exception e10) {
            e10.getMessage();
        }
        ldrPnFf5();
    }

    public final void xINpNt2d() {
        getWindow().getDecorView().getViewTreeObserver().addOnWindowFocusChangeListener(this.vo5p9AUA);
    }
}
