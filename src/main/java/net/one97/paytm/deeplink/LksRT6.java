package net.one97.paytm.deeplink;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.finance.FinanceInitActivity;
import net.one97.paytm.gtm.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class LksRT6 {
    public static final LksRT6 eszJ2B0a = new LksRT6();

    public final boolean aXYSYCVY(DeepLinkData deepLinkData) {
        List<String> listOFBLnx7 = GTMLoader.pGHyP().oFBLnx7();
        if (listOFBLnx7 == null || listOFBLnx7.size() <= 0) {
            String mDeepLinkUrl = deepLinkData.getMDeepLinkUrl();
            if (mDeepLinkUrl != null) {
                String lowerCase = mDeepLinkUrl.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase == null || !StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "grid", false, 2, (Object) null)) {
                }
                return false;
            }
            String mDeepLinkUrl2 = deepLinkData.getMDeepLinkUrl();
            if (mDeepLinkUrl2 != null) {
                String lowerCase2 = mDeepLinkUrl2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (lowerCase2 != null && StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) "gold-referral", false, 2, (Object) null)) {
                    return false;
                }
            }
        } else {
            for (String str : listOFBLnx7) {
                String mDeepLinkUrl3 = deepLinkData.getMDeepLinkUrl();
                if (mDeepLinkUrl3 != null) {
                    String lowerCase3 = mDeepLinkUrl3.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                    if (lowerCase3 != null) {
                        Intrinsics.checkNotNull(str);
                        if (StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) str, false, 2, (Object) null)) {
                            return false;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return true;
    }

    public final JmXmcSi eLbhX59K(Context context, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        if (!zDWsfFRp(context, deepLinkData)) {
            return new JmXmcSi.MY3jR("Finance: not finance deeplink");
        }
        Intent intent = new Intent();
        intent.putExtra("EXTRA_DEEP_LINK_DATA", deepLinkData);
        intent.setClass(context, FinanceInitActivity.class);
        try {
            return ivfTYNl(context, intent);
        } catch (Exception e10) {
            return new JmXmcSi.MY3jR("Finance: Exception while launching: " + e10.getMessage());
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean eszJ2B0a(DeepLinkData deepLinkData) {
        boolean z10;
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        if (TextUtils.isEmpty(deepLinkData.getUrlType()) || TextUtils.isEmpty(deepLinkData.getMDeepLinkUrl())) {
            return false;
        }
        String urlType = deepLinkData.getUrlType();
        if (urlType != null) {
            z10 = true;
            switch (urlType.hashCode()) {
                case -1950470504:
                    if (!urlType.equals("paytm-postpaid")) {
                        z10 = false;
                    }
                    break;
                case -1332001155:
                    if (!urlType.equals(p497q7.SFMiYa.URL_TYPE_GOLD_GIFT)) {
                        z10 = false;
                    }
                    break;
                case -1267149876:
                    if (!urlType.equals("fs-cir")) {
                        z10 = false;
                    }
                    break;
                case -495870649:
                    if (!urlType.equals("gold-passbook")) {
                        z10 = false;
                    }
                    break;
                case 2225280:
                    if (!urlType.equals(p497q7.SFMiYa.GOLD)) {
                        z10 = false;
                    }
                    break;
                case 3178592:
                    if (!urlType.equals("gold")) {
                        z10 = false;
                    }
                    break;
                case 84591349:
                    if (!urlType.equals(p497q7.SFMiYa.URL_TYPE_GOLD)) {
                        z10 = false;
                    }
                    break;
                case 97618748:
                    if (!urlType.equals(p497q7.SFMiYa.URL_TYPE_FOREX)) {
                        z10 = false;
                    }
                    break;
                case 119323157:
                    if (!urlType.equals("paytm-emi")) {
                        z10 = false;
                    }
                    break;
                case 534816861:
                    if (!urlType.equals("personal-loan")) {
                        z10 = false;
                    }
                    break;
                case 1227266510:
                    if (!urlType.equals(p497q7.SFMiYa.URL_TYPE_WEEX_URL)) {
                        z10 = false;
                    }
                    break;
                case 2035253741:
                    if (!urlType.equals(p497q7.SFMiYa.URL_TYPE_DIGITAL_GOLD_SIP)) {
                        z10 = false;
                    }
                    break;
                default:
                    z10 = false;
                    break;
            }
        } else {
            z10 = false;
        }
        if (aXYSYCVY(deepLinkData)) {
            return z10;
        }
        return false;
    }

    public final JmXmcSi ivfTYNl(Context context, Intent intent) {
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        try {
            context.startActivity(intent);
            return JmXmcSi.AAnYcst.eszJ2B0a;
        } catch (Exception e10) {
            return new JmXmcSi.MY3jR("Finance: Exception while starting: " + e10.getMessage());
        }
    }

    public final boolean zDWsfFRp(Context context, DeepLinkData deepLinkData) {
        String mDeepLinkUrl;
        String mDeepLinkUrl2;
        String mDeepLinkUrl3;
        String mDeepLinkUrl4;
        String mDeepLinkUrl5;
        String mDeepLinkUrl6;
        String mDeepLinkUrl7;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        String urlType = deepLinkData.getUrlType();
        if ((urlType != null && StringsKt.contains$default((CharSequence) urlType, (CharSequence) "gold", false, 2, (Object) null)) || ((mDeepLinkUrl = deepLinkData.getMDeepLinkUrl()) != null && StringsKt.contains$default((CharSequence) mDeepLinkUrl, (CharSequence) "gold", false, 2, (Object) null))) {
            return true;
        }
        if ((urlType != null && StringsKt.contains$default((CharSequence) urlType, (CharSequence) "paytm-postpaid", false, 2, (Object) null)) || ((mDeepLinkUrl2 = deepLinkData.getMDeepLinkUrl()) != null && StringsKt.contains$default((CharSequence) mDeepLinkUrl2, (CharSequence) "paytm-postpaid", false, 2, (Object) null))) {
            return true;
        }
        if ((urlType != null && StringsKt.contains$default((CharSequence) urlType, (CharSequence) p497q7.SFMiYa.URL_TYPE_WEEX_URL, false, 2, (Object) null)) || ((mDeepLinkUrl3 = deepLinkData.getMDeepLinkUrl()) != null && StringsKt.contains$default((CharSequence) mDeepLinkUrl3, (CharSequence) p497q7.SFMiYa.URL_TYPE_WEEX_URL, false, 2, (Object) null))) {
            return true;
        }
        if ((urlType != null && StringsKt.contains$default((CharSequence) urlType, (CharSequence) p497q7.SFMiYa.URL_TYPE_FOREX, false, 2, (Object) null)) || ((mDeepLinkUrl4 = deepLinkData.getMDeepLinkUrl()) != null && StringsKt.contains$default((CharSequence) mDeepLinkUrl4, (CharSequence) p497q7.SFMiYa.URL_TYPE_FOREX, false, 2, (Object) null))) {
            return true;
        }
        if ((urlType != null && StringsKt.contains$default((CharSequence) urlType, (CharSequence) "fs-cir", false, 2, (Object) null)) || ((mDeepLinkUrl5 = deepLinkData.getMDeepLinkUrl()) != null && StringsKt.contains$default((CharSequence) mDeepLinkUrl5, (CharSequence) "fs-cir", false, 2, (Object) null))) {
            return true;
        }
        if ((urlType == null || !StringsKt.contains$default((CharSequence) urlType, (CharSequence) "fs-cir", false, 2, (Object) null)) && ((mDeepLinkUrl6 = deepLinkData.getMDeepLinkUrl()) == null || !StringsKt.contains$default((CharSequence) mDeepLinkUrl6, (CharSequence) "personal-loan", false, 2, (Object) null))) {
            return (urlType != null && StringsKt.contains$default((CharSequence) urlType, (CharSequence) "paytm-emi", false, 2, (Object) null)) || ((mDeepLinkUrl7 = deepLinkData.getMDeepLinkUrl()) != null && StringsKt.contains$default((CharSequence) mDeepLinkUrl7, (CharSequence) "paytm-emi", false, 2, (Object) null));
        }
        return true;
    }
}
