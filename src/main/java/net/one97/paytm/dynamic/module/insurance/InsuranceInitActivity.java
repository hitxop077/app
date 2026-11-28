package net.one97.paytm.dynamic.module.insurance;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.HashMap;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.deeplink.I1KGSb0S;
import net.one97.paytm.deeplink.UjGBKKw;
import net.one97.paytm.utils.YcaGN;
import p013aa.MY3jR;
import p017ae.RFQ3AA8;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class InsuranceInitActivity extends PaytmActivity {
    private static final String KEY_IS_INTERNAL_FLOW = "is_internal_flow";
    private static final String TAG = "InsuranceInitActivity";
    DeepLinkData deepLinkData;
    private HashMap<String, Object> initParams;
    String insFormH5URL;
    private String genericText = "?generic";
    private String insuranceText = SFMiYa.INSURANCE_TYPE;
    private String orderIdText = "orderid";

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void checkForDeepLinkIntent(Intent intent, Context context) {
        boolean z10;
        int i10;
        String[] strArrSplit;
        String strSubstring;
        MY3jR mY3jR = MY3jR.eszJ2B0a;
        mY3jR.eLbhX59K(Boolean.FALSE);
        Bundle bundleExtra = intent.getBundleExtra("EXTRA_DEEP_LINK_BUNDLE");
        if (bundleExtra != null) {
            z10 = bundleExtra.getBoolean(KEY_IS_INTERNAL_FLOW, false);
        } else {
            bundleExtra = new Bundle();
            z10 = false;
        }
        DeepLinkData deepLinkData = (DeepLinkData) intent.getParcelableExtra("EXTRA_DEEP_LINK_DATA");
        if (deepLinkData == null || deepLinkData.getMDeepLinkUri() == null) {
            i10 = 15;
        } else {
            i10 = 15;
            if (deepLinkData.getMDeepLinkUri().getQueryParameter(KEY_IS_INTERNAL_FLOW) != null) {
                z10 = Boolean.parseBoolean(deepLinkData.getMDeepLinkUri().getQueryParameter(KEY_IS_INTERNAL_FLOW));
            }
        }
        if (!z10) {
            mY3jR.eLbhX59K(Boolean.TRUE);
            context.startActivity(YcaGN.eszJ2B0a.eLbhX59K(context));
        }
        if (deepLinkData != null) {
            String urlType = deepLinkData.getUrlType();
            urlType.getClass();
            String strSubstring2 = "";
            int i11 = -1;
            switch (urlType.hashCode()) {
                case -1960656577:
                    if (urlType.equals("twowheelerinsh5")) {
                        i11 = 0;
                    }
                    break;
                case -1957904636:
                    if (urlType.equals("fillnbuyreact")) {
                        i11 = 1;
                    }
                    break;
                case -1905437915:
                    if (urlType.equals("healthh5ins")) {
                        i11 = 2;
                    }
                    break;
                case -1731647246:
                    if (urlType.equals("twowheelerins")) {
                        i11 = 3;
                    }
                    break;
                case -1646056628:
                    if (urlType.equals("fourwheelerins")) {
                        i11 = 4;
                    }
                    break;
                case -1615128392:
                    if (urlType.equals(SFMiYa.URL_TYPE_BUY_PAY_INSURANCE)) {
                        i11 = 5;
                    }
                    break;
                case -1312451303:
                    if (urlType.equals(SFMiYa.URL_TYPE_FOUR_WHEELER_INSURANCE_H5)) {
                        i11 = 6;
                    }
                    break;
                case -951921574:
                    if (urlType.equals("posreviewbuy")) {
                        i11 = 7;
                    }
                    break;
                case -740215129:
                    if (urlType.equals("reviewandbuy")) {
                        i11 = 8;
                    }
                    break;
                case -297095233:
                    if (urlType.equals("lifeinsh5")) {
                        i11 = 9;
                    }
                    break;
                case 29304850:
                    if (urlType.equals(SFMiYa.URL_TYPE_HEALTH_INSURANCE)) {
                        i11 = 10;
                    }
                    break;
                case 31404711:
                    if (urlType.equals("posreviewbuyh5")) {
                        i11 = 11;
                    }
                    break;
                case 104372930:
                    if (urlType.equals("myins")) {
                        i11 = 12;
                    }
                    break;
                case 169523058:
                    if (urlType.equals(SFMiYa.URL_TYPE_TERM_LIFE_INSURANCE)) {
                        i11 = 13;
                    }
                    break;
                case 180723048:
                    if (urlType.equals("fillnbuyh5")) {
                        i11 = 14;
                    }
                    break;
                case 906777209:
                    if (urlType.equals(SFMiYa.URL_TYPE_HEALTH_INSURANCE_NEW)) {
                        i11 = i10;
                    }
                    break;
                case 940264988:
                    if (urlType.equals("fillandbuyins")) {
                        i11 = 16;
                    }
                    break;
                case 1307450035:
                    if (urlType.equals(SFMiYa.URL_TYPE_FILL_AND_BUY_INSURANCE)) {
                        i11 = 17;
                    }
                    break;
                case 1341505643:
                    if (urlType.equals("healthreactins")) {
                        i11 = 18;
                    }
                    break;
                case 1377553737:
                    if (urlType.equals("bundle_buy")) {
                        i11 = 19;
                    }
                    break;
                case 1518141199:
                    if (urlType.equals("myinsh5")) {
                        i11 = 20;
                    }
                    break;
                case 1570606907:
                    if (urlType.equals("groupinsurance")) {
                        i11 = 21;
                    }
                    break;
                case 1617835444:
                    if (urlType.equals("reviewandbuyh5")) {
                        i11 = 22;
                    }
                    break;
                case 1797816555:
                    if (urlType.equals("insautopay")) {
                        i11 = 23;
                    }
                    break;
                case 1837314404:
                    if (urlType.equals("brokinginsurance")) {
                        i11 = 24;
                    }
                    break;
                case 1992578977:
                    if (urlType.equals("insurance_buy")) {
                        i11 = 25;
                    }
                    break;
            }
            switch (i11) {
                case 0:
                case 3:
                    RFQ3AA8.zDWsfFRp(null);
                    RFQ3AA8.eszJ2B0a(13);
                    this.insFormH5URL = p017ae.MY3jR.eszJ2B0a().zDWsfFRp() + this.genericText;
                    openInsuranceH5Page(null);
                    break;
                case 1:
                case 14:
                case 16:
                case 17:
                    if (!TextUtils.isEmpty(deepLinkData.getMDeepLinkUrl())) {
                        String[] strArrSplit2 = deepLinkData.getMDeepLinkUrl().split("&");
                        if (strArrSplit2 != null && strArrSplit2.length > 0) {
                            for (int i12 = 0; i12 < strArrSplit2.length; i12++) {
                                if (strArrSplit2[i12].contains(this.insuranceText)) {
                                    String str = strArrSplit2[i12];
                                    strSubstring2 = str.substring(str.indexOf(this.insuranceText) + this.insuranceText.length() + 1);
                                }
                            }
                        }
                        try {
                            RFQ3AA8.eszJ2B0a(Integer.parseInt(strSubstring2));
                            RFQ3AA8.zDWsfFRp(null);
                        } catch (NumberFormatException e10) {
                            e10.getMessage();
                        }
                    }
                    String[] strArrSplit3 = p017ae.MY3jR.eszJ2B0a().eLbhX59K().split(",");
                    this.insFormH5URL = p017ae.MY3jR.eszJ2B0a().osx7Pl0E() + this.genericText;
                    if (strArrSplit3 != null) {
                        for (String str2 : strArrSplit3) {
                            try {
                                if (MY3jR.eszJ2B0a.eszJ2B0a().equals(Integer.valueOf(str2))) {
                                    this.insFormH5URL = p017ae.MY3jR.eszJ2B0a().zDWsfFRp() + this.genericText;
                                }
                            } catch (NumberFormatException unused) {
                            }
                        }
                    }
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("isLoginRequired", false);
                    openInsuranceH5Page(bundle);
                    break;
                case 2:
                case 10:
                case 15:
                case 18:
                    this.insFormH5URL = p017ae.MY3jR.eszJ2B0a().zDWsfFRp() + this.genericText;
                    openInsuranceH5Page(null);
                    RFQ3AA8.zDWsfFRp(null);
                    RFQ3AA8.eszJ2B0a(14);
                    break;
                case 4:
                case 6:
                    RFQ3AA8.zDWsfFRp(null);
                    RFQ3AA8.eszJ2B0a(9);
                    this.insFormH5URL = p017ae.MY3jR.eszJ2B0a().zDWsfFRp() + this.genericText;
                    openInsuranceH5Page(null);
                    break;
                case 5:
                    RFQ3AA8.zDWsfFRp(null);
                    this.insFormH5URL = p017ae.MY3jR.eszJ2B0a().zDWsfFRp() + "?insHome";
                    bundleExtra.putBoolean("isLoginRequired", false);
                    openInsuranceH5Page(bundleExtra);
                    break;
                case 7:
                case 11:
                    this.insFormH5URL = p017ae.MY3jR.eszJ2B0a().zDWsfFRp() + "?posreviewbuy";
                    if (!TextUtils.isEmpty(deepLinkData.getMDeepLinkUrl())) {
                        RFQ3AA8.eLbhX59K(deepLinkData.getMDeepLinkUri().getQueryParameter("source"));
                        RFQ3AA8.aXYSYCVY(deepLinkData.getMDeepLinkUri().getQueryParameter("id"));
                    }
                    bundleExtra.putBoolean("isLoginRequired", true);
                    openInsuranceH5Page(bundleExtra);
                    break;
                case 8:
                case 22:
                    RFQ3AA8.zDWsfFRp(null);
                    if (!TextUtils.isEmpty(deepLinkData.getMDeepLinkUrl())) {
                        RFQ3AA8.eLbhX59K(deepLinkData.getMDeepLinkUri().getQueryParameter("source"));
                        RFQ3AA8.aXYSYCVY(deepLinkData.getMDeepLinkUri().getQueryParameter("id"));
                    }
                    bundleExtra.putBoolean("isLoginRequired", true);
                    this.insFormH5URL = p017ae.MY3jR.eszJ2B0a().zDWsfFRp() + "?reviewandbuy";
                    openInsuranceH5Page(bundleExtra);
                    break;
                case 9:
                case 13:
                    this.insFormH5URL = p017ae.MY3jR.eszJ2B0a().zDWsfFRp() + this.genericText;
                    openInsuranceH5Page(null);
                    RFQ3AA8.zDWsfFRp(null);
                    RFQ3AA8.eszJ2B0a(i10);
                    break;
                case 12:
                case 20:
                    RFQ3AA8.zDWsfFRp(null);
                    this.insFormH5URL = p017ae.MY3jR.eszJ2B0a().zDWsfFRp() + "?myins";
                    bundleExtra.putBoolean("isLoginRequired", true);
                    openInsuranceH5Page(bundleExtra);
                    break;
                case 19:
                    RFQ3AA8.zDWsfFRp(null);
                    if (!TextUtils.isEmpty(deepLinkData.getMDeepLinkUrl()) && (strArrSplit = deepLinkData.getMDeepLinkUrl().split("&")) != null && strArrSplit.length > 0) {
                        for (int i13 = 0; i13 < strArrSplit.length; i13++) {
                            if (strArrSplit[i13].contains("url")) {
                                String str3 = strArrSplit[i13];
                                strSubstring2 = str3.substring(str3.indexOf("url") + 4);
                            }
                        }
                    }
                    bundleExtra.putBoolean("isLoginRequired", false);
                    if (TextUtils.isEmpty(strSubstring2)) {
                        strSubstring2 = p017ae.MY3jR.eszJ2B0a().aXYSYCVY() + "&flag=bundle";
                    }
                    String str4 = strSubstring2;
                    bundleExtra.putString("listingUrl", str4);
                    MY3jR.eszJ2B0a.oZ7qYn(str4);
                    this.insFormH5URL = p017ae.MY3jR.eszJ2B0a().zDWsfFRp() + "?insList";
                    openInsuranceH5Page(bundleExtra);
                    break;
                case 21:
                    if (!TextUtils.isEmpty(deepLinkData.getMDeepLinkUrl())) {
                        String[] strArrSplit4 = deepLinkData.getMDeepLinkUrl().split("&");
                        if (strArrSplit4 != null && strArrSplit4.length > 0) {
                            for (int i14 = 0; i14 < strArrSplit4.length; i14++) {
                                if (strArrSplit4[i14].contains(this.insuranceText)) {
                                    String str5 = strArrSplit4[i14];
                                    strSubstring2 = str5.substring(str5.indexOf(this.insuranceText) + this.insuranceText.length() + 1);
                                }
                            }
                        }
                        try {
                            RFQ3AA8.zDWsfFRp(null);
                            RFQ3AA8.eszJ2B0a(Integer.parseInt(strSubstring2));
                        } catch (NumberFormatException e11) {
                            e11.getMessage();
                        }
                    }
                    this.insFormH5URL = p017ae.MY3jR.eszJ2B0a().osx7Pl0E() + this.genericText;
                    openInsuranceH5Page(null);
                    break;
                case 23:
                    if (!TextUtils.isEmpty(deepLinkData.getMDeepLinkUrl())) {
                        String[] strArrSplit5 = deepLinkData.getMDeepLinkUrl().split("&");
                        if (strArrSplit5 == null || strArrSplit5.length <= 0) {
                            strSubstring = "";
                        } else {
                            strSubstring = "";
                            for (int i15 = 0; i15 < strArrSplit5.length; i15++) {
                                if (strArrSplit5[i15].contains(this.insuranceText)) {
                                    String str6 = strArrSplit5[i15];
                                    strSubstring2 = str6.substring(str6.indexOf(this.insuranceText) + this.insuranceText.length() + 1);
                                }
                                if (strArrSplit5[i15].contains(this.orderIdText)) {
                                    String str7 = strArrSplit5[i15];
                                    strSubstring = str7.substring(str7.indexOf(this.orderIdText) + this.orderIdText.length() + 1);
                                }
                            }
                        }
                        try {
                            RFQ3AA8.eszJ2B0a(Integer.parseInt(strSubstring2));
                            RFQ3AA8.zDWsfFRp(strSubstring);
                        } catch (NumberFormatException e12) {
                            e12.getMessage();
                        }
                    }
                    this.insFormH5URL = p017ae.MY3jR.eszJ2B0a().zDWsfFRp() + "?autopay";
                    openInsuranceH5Page(null);
                    break;
                case 24:
                    if (!TextUtils.isEmpty(deepLinkData.getMDeepLinkUrl())) {
                        String[] strArrSplit6 = deepLinkData.getMDeepLinkUrl().split("&");
                        if (strArrSplit6 != null && strArrSplit6.length > 0) {
                            for (int i16 = 0; i16 < strArrSplit6.length; i16++) {
                                if (strArrSplit6[i16].contains(this.insuranceText)) {
                                    String str8 = strArrSplit6[i16];
                                    strSubstring2 = str8.substring(str8.indexOf(this.insuranceText) + this.insuranceText.length() + 1);
                                }
                            }
                        }
                        try {
                            RFQ3AA8.zDWsfFRp(null);
                            RFQ3AA8.eszJ2B0a(Integer.parseInt(strSubstring2));
                        } catch (NumberFormatException e13) {
                            e13.getMessage();
                        }
                    }
                    this.insFormH5URL = p017ae.MY3jR.eszJ2B0a().zDWsfFRp() + this.genericText;
                    openInsuranceH5Page(null);
                    break;
                case 25:
                    RFQ3AA8.zDWsfFRp(null);
                    mY3jR.oZ7qYn(null);
                    this.insFormH5URL = p017ae.MY3jR.eszJ2B0a().zDWsfFRp() + "?insList";
                    bundleExtra.putBoolean("isLoginRequired", false);
                    openInsuranceH5Page(bundleExtra);
                    break;
                default:
                    I1KGSb0S.eszJ2B0a.zPJpxWz(this);
                    intent.putExtra("EXTRA_DEEP_LINK_DATA", deepLinkData);
                    intent.putExtra("EXTRA_DEEP_LINK_FLAG", true);
                    context.startActivity(intent);
                    break;
            }
        }
    }

    private Bundle getBundleForH5(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("canPullDown", false);
        bundle2.putBoolean("pullRefresh", false);
        bundle2.putBoolean("showTitleBar", false);
        bundle2.putString("paytmAppVersion", Lx1jI.aNB31q(this));
        bundle2.putString("interface", "android");
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        return bundle2;
    }

    private void openInsuranceH5Page(Bundle bundle) {
        DeepLinkData deepLinkData = this.deepLinkData;
        if (deepLinkData != null && deepLinkData.getMDeepLinkUri() != null) {
            String[] strArrSplit = this.deepLinkData.getMDeepLinkUri().toString().split("\\?");
            if (strArrSplit.length == 2) {
                String str = strArrSplit[1];
            }
        }
        UjGBKKw.qLLw0g().n84TFkA9(SFMiYa.URL_TYPE_INSURANCE, "bdb415ca7bdaad7236801351d7e0a41c50793d73", this.insFormH5URL, getBundleForH5(bundle), "", false, this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        InsuranceImplProvider.init();
        new InsuranceH5Manager().init(getApplication());
        checkForDeepLinkIntent(getIntent(), this);
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }
}
