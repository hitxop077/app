package com.paytmbank.kych5.utils;

import S8.ECK8f;
import S8.O0DWnU;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.paytmbank.upgradeKyc.activity.KYCConstants;
import com.paytmbank.upgradeKyc.helper.UpgradeKycGTMHelper;
import com.paytmbank.upgradeKyc.helper.UpgradeKycHelper;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import n6gcj6.sMYe.vCeOCsg;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONException;
import p497q7.LNd998w;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p497q7.VVpVRy;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007Jb\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2(\b\u0002\u0010\r\u001a\"\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000ej\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0002J\u0016\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fJ:\u0010\u0014\u001a&\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000ej\u0012\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\n`\u000f2\u000e\u0010\u0015\u001a\n\u0018\u00010\u0016j\u0004\u0018\u0001`\u0017J\u000e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u001a\u0010\u0019\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u000e\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007JB\u0010\u001b\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\n2.\u0010\u001c\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u000ej\u0014\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u0001`\u000fJ \u0010\u001d\u001a\u0004\u0018\u00010\n2\u000e\u0010\u0015\u001a\n\u0018\u00010\u0016j\u0004\u0018\u0001`\u00172\u0006\u0010\u001e\u001a\u00020\nJ\u001a\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\u0010 \u001a\u00060\u0016j\u0002`\u0017J\u000e\u0010!\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u001a\u0010\"\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\u0010 \u001a\u00060\u0016j\u0002`\u0017J\r\u0010#\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010$J\r\u0010%\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010$J\u000e\u0010&\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010'\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\nJ\u0018\u0010)\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010*\u001a\u0004\u0018\u00010\nJ<\u0010+\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000e\u0010,\u001a\n\u0018\u00010\u0016j\u0004\u0018\u0001`\u00172\b\u0010-\u001a\u0004\u0018\u00010\n2\b\u0010.\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0011\u001a\u00020\u0012J<\u0010/\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000e\u0010,\u001a\n\u0018\u00010\u0016j\u0004\u0018\u0001`\u00172\b\u0010-\u001a\u0004\u0018\u00010\n2\b\u0010.\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0011\u001a\u00020\u0012J\u0006\u00100\u001a\u00020\nJ\u0016\u00101\u001a\u00020\n2\u000e\u0010\u0015\u001a\n\u0018\u00010\u0016j\u0004\u0018\u0001`\u0017JH\u00102\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u00103\u001a\u00020\n2&\u0010\r\u001a\"\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000ej\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000f2\u0006\u0010\u0010\u001a\u00020\nH\u0002¨\u00064"}, d2 = {"Lcom/paytmbank/kych5/utils/KycH5FlowUtil;", "", "<init>", "()V", "loadCurrentAddressDeeplink", "", "ctx", "Landroid/content/Context;", "loadPage", "url", "", ScanNPayPaymentsConstants.KEY_BUNDLE, "Landroid/os/Bundle;", "hashMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "hashMapKey", "isOpenAsBottomSheet", "", "loadSelfieCallbackPage", "getQueryParametrsMap", "data", "Lnet/one97/paytm/deeplink/DeepLinkData;", "Lcom/paytmbank/upgradeKyc/kyclibalias/KYCDeepLinkData;", "loadOvdDeficiencyPage", "loadH5Url", "loadQrCodeDeeplink", "appendQueryParams", "queryMap", "findAQueryValue", "keyToCheck", "loadFraudRedressalDeeplink", "deepLinkDataa", "loadCkycPage", "loadCkycSubFlowPage", "getckycGTMValue", "()Ljava/lang/Boolean;", "isUpgradeWalletH5FeatureEnabled", "loadaddMoneyPage", "loadMinorKycDeeplink", HicDZW.KEY_PHONE, "loadVideokycInternal", "queryUrl", "loadH5CommonUrl", KYCConstants.EXTRA_DEEPLINK_DATA, "key", "value", "loadH5CommonMiniAppUrl", "getGlobalUrl", "getUrl", "addFetchValuesForKeysProvider", "vertical", "kyc_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KycH5FlowUtil {
    public static final KycH5FlowUtil INSTANCE = new KycH5FlowUtil();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements ECK8f.MY3jR {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ HashMap eLbhX59K;
        public final /* synthetic */ Context eszJ2B0a;

        public MY3jR(Context context, String str, HashMap map) {
            this.eszJ2B0a = context;
            this.aXYSYCVY = str;
            this.eLbhX59K = map;
        }

        @Override // S8.ECK8f.MY3jR
        public void eszJ2B0a(String key, ECK8f.AAnYcst aAnYcst) {
            Intrinsics.checkNotNullParameter(key, "key");
            if (aAnYcst == null) {
                return;
            }
            if (Intrinsics.areEqual(key, SDKConstants.KEY_SSO_TOKEN)) {
                aAnYcst.onResult(VVpVRy.zDWsfFRp(this.eszJ2B0a));
                return;
            }
            if (Intrinsics.areEqual(key, SFMiYa.KEY_SIGN_UP_FIRST_NAME)) {
                aAnYcst.onResult(Lx1jI.ax4dV(this.eszJ2B0a));
                return;
            }
            if (Intrinsics.areEqual(key, SFMiYa.KEY_SIGN_UP_LAST_NAME)) {
                aAnYcst.onResult(Lx1jI.pwNLHN6(this.eszJ2B0a));
                return;
            }
            if (Intrinsics.areEqual(key, "email")) {
                aAnYcst.onResult(Lx1jI.ajI4U(this.eszJ2B0a));
                return;
            }
            if (Intrinsics.areEqual(key, "mobile")) {
                aAnYcst.onResult(Lx1jI.jQ1un5PA(this.eszJ2B0a));
                return;
            }
            if (Intrinsics.areEqual(key, "userId")) {
                aAnYcst.onResult(Lx1jI.mdZSo(this.eszJ2B0a));
                return;
            }
            if (Intrinsics.areEqual(key, "appVersionCode")) {
                aAnYcst.onResult(1);
                return;
            }
            if (Intrinsics.areEqual(key, "appVersionName")) {
                aAnYcst.onResult(Lx1jI.aNB31q(this.eszJ2B0a));
                return;
            }
            if (Intrinsics.areEqual(key, "deviceManufacturer")) {
                aAnYcst.onResult(Build.MANUFACTURER);
                return;
            }
            if (Intrinsics.areEqual(key, PayUtility.DEVICE_NAME)) {
                aAnYcst.onResult(Build.MODEL);
                return;
            }
            if (Intrinsics.areEqual(key, "deviceLocale")) {
                aAnYcst.onResult(Lx1jI.xAepMXB());
                return;
            }
            if (Intrinsics.areEqual(key, "networkType")) {
                aAnYcst.onResult(Lx1jI.nCkWf(this.eszJ2B0a));
                return;
            }
            if (Intrinsics.areEqual(key, "osVersion")) {
                aAnYcst.onResult(Integer.valueOf(Lx1jI.wzitIAJ8()));
                return;
            }
            if (Intrinsics.areEqual(key, "deviceId")) {
                aAnYcst.onResult(LNd998w.rrOpSI(this.eszJ2B0a.getApplicationContext()));
                return;
            }
            if (Intrinsics.areEqual(key, PayUtility.PLATFORM)) {
                aAnYcst.onResult(SDKConstants.OS_TYPE);
                return;
            }
            if (Intrinsics.areEqual(key, "buildType")) {
                aAnYcst.onResult("release");
                return;
            }
            if (Intrinsics.areEqual(key, "host")) {
                aAnYcst.onResult(UpgradeKycHelper.INSTANCE.getUpgradeKycListener().getHostAppName());
            } else if (Intrinsics.areEqual(key, this.aXYSYCVY)) {
                aAnYcst.onResult(this.eLbhX59K);
            } else {
                aAnYcst.onResult("");
            }
        }
    }

    private KycH5FlowUtil() {
    }

    private final void addFetchValuesForKeysProvider(Context ctx, String vertical, HashMap<String, String> hashMap, String hashMapKey) {
        ECK8f.eszJ2B0a.aXYSYCVY(vertical, new MY3jR(ctx, hashMapKey, hashMap));
    }

    public static /* synthetic */ void loadH5CommonMiniAppUrl$default(KycH5FlowUtil kycH5FlowUtil, Context context, DeepLinkData deepLinkData, String str, String str2, boolean z10, int i10, Object obj) throws JSONException {
        if ((i10 & 16) != 0) {
            z10 = false;
        }
        kycH5FlowUtil.loadH5CommonMiniAppUrl(context, deepLinkData, str, str2, z10);
    }

    public static /* synthetic */ void loadH5CommonUrl$default(KycH5FlowUtil kycH5FlowUtil, Context context, DeepLinkData deepLinkData, String str, String str2, boolean z10, int i10, Object obj) throws JSONException {
        if ((i10 & 16) != 0) {
            z10 = false;
        }
        kycH5FlowUtil.loadH5CommonUrl(context, deepLinkData, str, str2, z10);
    }

    private final void loadPage(Context ctx, String url, Bundle bundle, HashMap<String, String> hashMap, String hashMapKey, boolean isOpenAsBottomSheet) throws JSONException {
        addFetchValuesForKeysProvider(ctx, "kyc", hashMap, hashMapKey);
        if (bundle == null) {
            bundle = new Bundle();
        }
        Bundle bundle2 = bundle;
        Uri.Builder builderBuildUpon = Uri.parse(url).buildUpon();
        for (String str : bundle2.keySet()) {
            builderBuildUpon.appendQueryParameter(str, bundle2.getString(str));
        }
        bundle2.putBoolean("paytmShowTitleBar", false);
        bundle2.putBoolean("showProgress", false);
        O0DWnU.eszJ2B0a.eszJ2B0a("kyc", "912d8dad0bfe0d1e828ad64023a64d7a55a8a4d1", url, bundle2, "", isOpenAsBottomSheet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void loadPage$default(KycH5FlowUtil kycH5FlowUtil, Context context, String str, Bundle bundle, HashMap map, String str2, boolean z10, int i10, Object obj) throws JSONException {
        if ((i10 & 4) != 0) {
            bundle = null;
        }
        if ((i10 & 8) != 0) {
            map = null;
        }
        if ((i10 & 16) != 0) {
            str2 = "";
        }
        if ((i10 & 32) != 0) {
            z10 = false;
        }
        kycH5FlowUtil.loadPage(context, str, bundle, map, str2, z10);
    }

    public final String appendQueryParams(String url, HashMap<String, String> queryMap) {
        Uri uriBuild;
        if (queryMap != null) {
            try {
                if (queryMap.size() > 0) {
                    Uri uri = Uri.parse(url);
                    Uri.Builder builderBuildUpon = uri != null ? uri.buildUpon() : null;
                    for (Map.Entry<String, String> entry : queryMap.entrySet()) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        if (builderBuildUpon != null) {
                            builderBuildUpon.appendQueryParameter(key, value);
                        }
                    }
                    if (builderBuildUpon == null || (uriBuild = builderBuildUpon.build()) == null) {
                        return null;
                    }
                    return uriBuild.toString();
                }
            } catch (Exception unused) {
            }
        }
        return url;
    }

    public final String findAQueryValue(DeepLinkData data, String keyToCheck) {
        Intrinsics.checkNotNullParameter(keyToCheck, "keyToCheck");
        if ((data != null ? data.getMDeepLinkUri() : null) != null) {
            Uri mDeepLinkUri = data.getMDeepLinkUri();
            Set<String> queryParameterNames = mDeepLinkUri != null ? mDeepLinkUri.getQueryParameterNames() : null;
            if (!TypeIntrinsics.isMutableSet(queryParameterNames)) {
                queryParameterNames = null;
            }
            if (queryParameterNames != null && queryParameterNames.size() > 0) {
                for (String str : queryParameterNames) {
                    if (StringsKt.equals$default(str, keyToCheck, false, 2, null)) {
                        Uri mDeepLinkUri2 = data.getMDeepLinkUri();
                        if (mDeepLinkUri2 == null) {
                            break;
                        }
                        return mDeepLinkUri2.getQueryParameter(str);
                    }
                }
            }
        }
        return null;
    }

    public final HashMap<String, String> getQueryParametrsMap(DeepLinkData data) {
        HashMap<String, String> map = new HashMap<>();
        if ((data != null ? data.getMDeepLinkUri() : null) != null) {
            Uri mDeepLinkUri = data.getMDeepLinkUri();
            Set<String> queryParameterNames = mDeepLinkUri != null ? mDeepLinkUri.getQueryParameterNames() : null;
            if (!TypeIntrinsics.isMutableSet(queryParameterNames)) {
                queryParameterNames = null;
            }
            if (queryParameterNames != null && queryParameterNames.size() > 0) {
                for (String str : queryParameterNames) {
                    Uri mDeepLinkUri2 = data.getMDeepLinkUri();
                    map.put(str, mDeepLinkUri2 != null ? mDeepLinkUri2.getQueryParameter(str) : null);
                }
            }
        }
        return map;
    }

    public final String getUrl(DeepLinkData data) {
        Uri mDeepLinkUri;
        if (data != null) {
            try {
                mDeepLinkUri = data.getMDeepLinkUri();
            } catch (Exception unused) {
                return getGlobalUrl();
            }
        } else {
            mDeepLinkUri = null;
        }
        if (mDeepLinkUri != null) {
            Uri mDeepLinkUri2 = data.getMDeepLinkUri();
            if ((mDeepLinkUri2 != null ? mDeepLinkUri2.getQueryParameter("url") : null) != null) {
                Uri mDeepLinkUri3 = data.getMDeepLinkUri();
                Intrinsics.checkNotNull(mDeepLinkUri3);
                String queryParameter = mDeepLinkUri3.getQueryParameter("url");
                if (TextUtils.isEmpty(queryParameter)) {
                    return getGlobalUrl();
                }
                Intrinsics.checkNotNull(queryParameter);
                return queryParameter;
            }
        }
        return getGlobalUrl();
    }

    public final Boolean getckycGTMValue() {
        UpgradeKycGTMHelper companion = UpgradeKycGTMHelper.INSTANCE.getInstance();
        Boolean boolValueOf = companion != null ? Boolean.valueOf(companion.getBoolean("ckycFlowEnabled", false)) : null;
        Intrinsics.checkNotNull(boolValueOf);
        return boolValueOf;
    }

    public final Boolean isUpgradeWalletH5FeatureEnabled() {
        UpgradeKycGTMHelper companion = UpgradeKycGTMHelper.INSTANCE.getInstance();
        Boolean boolValueOf = companion != null ? Boolean.valueOf(companion.getBoolean("isH5UpgradeWalletAndroid", false)) : null;
        Intrinsics.checkNotNull(boolValueOf);
        return boolValueOf;
    }

    public final void loadCkycPage(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        UpgradeKycGTMHelper companion = UpgradeKycGTMHelper.INSTANCE.getInstance();
        String string = companion != null ? companion.getString("ckycH5Url") : null;
        if (string == null || string.length() == 0) {
            string = Intrinsics.areEqual(UpgradeKycHelper.INSTANCE.getUpgradeKycListener().getBuildConfigBuildType(), SDKConstants.KEY_STAGING_API) ? "https://bankapp-mini-ite.paytmbank.com/ppbl/onboarding/home" : "https://bankapp-mini.paytmbank.com/ppbl/onboarding/home";
        }
        loadPage$default(this, ctx, string, null, null, null, false, 60, null);
    }

    public final void loadCkycSubFlowPage(Context ctx, DeepLinkData deepLinkDataa) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(deepLinkDataa, "deepLinkDataa");
        UpgradeKycGTMHelper companion = UpgradeKycGTMHelper.INSTANCE.getInstance();
        String string = companion != null ? companion.getString("ckycsubflowH5Url") : null;
        HashMap<String, String> queryParametrsMap = getQueryParametrsMap(deepLinkDataa);
        if (string == null || string.length() == 0) {
            string = Intrinsics.areEqual(UpgradeKycHelper.INSTANCE.getUpgradeKycListener().getBuildConfigBuildType(), SDKConstants.KEY_STAGING_API) ? "https://bankapp-mini-ite.paytmbank.com/ppbl/onboarding/ckyc-selfie-flow" : "https://bankapp-mini.paytmbank.com/ppbl/onboarding/ckyc-selfie-flow";
        }
        String strAppendQueryParams = appendQueryParams(string, queryParametrsMap);
        Intrinsics.checkNotNull(strAppendQueryParams);
        loadPage$default(this, ctx, strAppendQueryParams, null, null, null, false, 60, null);
    }

    public final void loadCurrentAddressDeeplink(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        UpgradeKycGTMHelper companion = UpgradeKycGTMHelper.INSTANCE.getInstance();
        String string = companion != null ? companion.getString("pbAddressDlUrl") : null;
        if (string == null || string.length() == 0) {
            string = Intrinsics.areEqual(UpgradeKycHelper.INSTANCE.getUpgradeKycListener().getBuildConfigBuildType(), SDKConstants.KEY_STAGING_API) ? "https://dbt-ite.paytmbank.com/kyc/home" : "https://dbt.paytmbank.com/kyc/home";
        }
        loadPage$default(this, ctx, string, null, null, null, false, 60, null);
    }

    public final void loadFraudRedressalDeeplink(Context ctx, DeepLinkData deepLinkDataa) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(deepLinkDataa, "deepLinkDataa");
        UpgradeKycGTMHelper companion = UpgradeKycGTMHelper.INSTANCE.getInstance();
        String string = companion != null ? companion.getString("kycFraudRedressalH5Url") : null;
        HashMap<String, String> queryParametrsMap = getQueryParametrsMap(deepLinkDataa);
        if (string == null || string.length() == 0) {
            string = Intrinsics.areEqual(UpgradeKycHelper.INSTANCE.getUpgradeKycListener().getBuildConfigBuildType(), SDKConstants.KEY_STAGING_API) ? "https://dbt-ite.paytmbank.com/kyc/home" : "https://dbt.paytmbank.com/kyc/home";
        }
        String strAppendQueryParams = appendQueryParams(string, queryParametrsMap);
        Intrinsics.checkNotNull(strAppendQueryParams);
        loadPage$default(this, ctx, strAppendQueryParams, null, null, null, false, 60, null);
    }

    public final void loadH5CommonMiniAppUrl(Context ctx, DeepLinkData deeplinkData, String key, String value, boolean isOpenAsBottomSheet) throws JSONException {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        UpgradeKycGTMHelper companion = UpgradeKycGTMHelper.INSTANCE.getInstance();
        String string = companion != null ? companion.getString("kycH5CommonMiniAppUrl") : null;
        if (string == null || string.length() == 0) {
            string = Intrinsics.areEqual(UpgradeKycHelper.INSTANCE.getUpgradeKycListener().getBuildConfigBuildType(), SDKConstants.KEY_STAGING_API) ? "https://bankapp-mini-ite.paytmbank.com/ppbl/base-landing" : "https://bankapp-mini.paytmbank.com/ppbl/base-landing";
        }
        String strAppendQueryParams = appendQueryParams(string, getQueryParametrsMap(deeplinkData));
        if (key == null || value == null) {
            Intrinsics.checkNotNull(strAppendQueryParams);
            loadPage$default(this, ctx, strAppendQueryParams, null, null, null, isOpenAsBottomSheet, 28, null);
        } else {
            HashMap map = new HashMap();
            map.put(key, value);
            Intrinsics.checkNotNull(strAppendQueryParams);
            loadPage$default(this, ctx, strAppendQueryParams, null, map, "common_hash_data", isOpenAsBottomSheet, 4, null);
        }
    }

    public final void loadH5CommonUrl(Context ctx, DeepLinkData deeplinkData, String key, String value, boolean isOpenAsBottomSheet) throws JSONException {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        UpgradeKycGTMHelper companion = UpgradeKycGTMHelper.INSTANCE.getInstance();
        String string = companion != null ? companion.getString("kycH5CommonUrl") : null;
        if (string == null || string.length() == 0) {
            string = Intrinsics.areEqual(UpgradeKycHelper.INSTANCE.getUpgradeKycListener().getBuildConfigBuildType(), SDKConstants.KEY_STAGING_API) ? "https://dbt-ite.paytmbank.com/kyc/base-landing" : "https://dbt.paytmbank.com/kyc/base-landing";
        }
        String strAppendQueryParams = appendQueryParams(string, getQueryParametrsMap(deeplinkData));
        if (key == null || value == null) {
            Intrinsics.checkNotNull(strAppendQueryParams);
            loadPage$default(this, ctx, strAppendQueryParams, null, null, null, isOpenAsBottomSheet, 28, null);
        } else {
            HashMap map = new HashMap();
            map.put(key, value);
            Intrinsics.checkNotNull(strAppendQueryParams);
            loadPage$default(this, ctx, strAppendQueryParams, null, map, "common_hash_data", isOpenAsBottomSheet, 4, null);
        }
    }

    public final void loadH5Url(Context ctx, String url) {
        if (TextUtils.isEmpty(url) || ctx == null) {
            return;
        }
        Intrinsics.checkNotNull(url);
        loadPage$default(this, ctx, url, null, null, null, false, 60, null);
    }

    public final void loadMinorKycDeeplink(Context ctx, String phone) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(phone, "phone");
        UpgradeKycGTMHelper companion = UpgradeKycGTMHelper.INSTANCE.getInstance();
        String string = companion != null ? companion.getString("kycMinorDeferredH5Url") : null;
        if (string == null || string.length() == 0) {
            string = Intrinsics.areEqual(UpgradeKycHelper.INSTANCE.getUpgradeKycListener().getBuildConfigBuildType(), SDKConstants.KEY_STAGING_API) ? "https://dbt-ite.paytmbank.com/gc/" : "https://dbt.paytmbank.com/gc/";
        }
        loadPage$default(this, ctx, string + phone, null, null, null, false, 60, null);
    }

    public final void loadOvdDeficiencyPage(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        UpgradeKycGTMHelper companion = UpgradeKycGTMHelper.INSTANCE.getInstance();
        String string = companion != null ? companion.getString("kycOVDDeficiencyUrl") : null;
        if (!URLUtil.isValidUrl(string)) {
            string = StringsKt.equals(UpgradeKycHelper.INSTANCE.getUpgradeKycListener().getBuildConfigBuildType(), SDKConstants.KEY_STAGING_API, true) ? "https://dbt-ite.paytmbank.com/ovd/doc-upload" : "https://dbt.paytmbank.com/ovd/doc-upload";
        }
        String str = string;
        if (str == null || str.length() == 0) {
            return;
        }
        loadPage$default(this, ctx, str, null, null, null, false, 60, null);
    }

    public final void loadQrCodeDeeplink(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        UpgradeKycGTMHelper companion = UpgradeKycGTMHelper.INSTANCE.getInstance();
        String string = companion != null ? companion.getString("kycQrCodeGenerateH5Url") : null;
        if (string == null || string.length() == 0) {
            string = Intrinsics.areEqual(UpgradeKycHelper.INSTANCE.getUpgradeKycListener().getBuildConfigBuildType(), SDKConstants.KEY_STAGING_API) ? "https://dbt-ite.paytmbank.com/kycqr/home" : "https://dbt.paytmbank.com/kycqr/home";
        }
        loadPage$default(this, ctx, string, null, null, null, false, 60, null);
    }

    public final void loadSelfieCallbackPage(Context ctx, Bundle bundle) throws JSONException {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        UpgradeKycGTMHelper companion = UpgradeKycGTMHelper.INSTANCE.getInstance();
        String string = companion != null ? companion.getString("kycFraudRedressalH5Url") : null;
        if (string == null || string.length() == 0) {
            string = Intrinsics.areEqual(UpgradeKycHelper.INSTANCE.getUpgradeKycListener().getBuildConfigBuildType(), SDKConstants.KEY_STAGING_API) ? "https://dbt-ite.paytmbank.com/kyc/home" : "https://dbt.paytmbank.com/kyc/home";
        }
        loadPage$default(this, ctx, string, bundle, null, null, false, 56, null);
    }

    public final void loadVideokycInternal(Context ctx, String queryUrl) throws JSONException {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (queryUrl == null) {
            return;
        }
        loadPage$default(this, ctx, queryUrl, null, null, null, false, 60, null);
    }

    public final void loadaddMoneyPage(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        UpgradeKycGTMHelper companion = UpgradeKycGTMHelper.INSTANCE.getInstance();
        String string = companion != null ? companion.getString("addMoneyUrl") : null;
        if (string == null || string.length() == 0) {
            string = Intrinsics.areEqual(UpgradeKycHelper.INSTANCE.getUpgradeKycListener().getBuildConfigBuildType(), SDKConstants.KEY_STAGING_API) ? "https://bankapp-mini-ite.paytmbank.com/ppbl/onboarding/add-money" : "https://bankapp-mini.paytmbank.com/ppbl/onboarding/add-money";
        }
        loadPage$default(this, ctx, string, null, null, null, false, 60, null);
    }

    public final String getGlobalUrl() {
        UpgradeKycGTMHelper companion = UpgradeKycGTMHelper.INSTANCE.getInstance();
        String string = companion != null ? companion.getString("vkycinternalH5Url") : null;
        return (string == null || string.length() == 0) ? vCeOCsg.IEuTEIoE : string;
    }
}
