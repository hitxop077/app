package net.one97.paytm.dynamic.module.mall.communicator.util;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashSet;
import java.util.Set;
import kotlin.text.Typography;
import net.one97.paytm.R;
import net.one97.paytm.dynamic.module.mall.JarvisHelper;
import net.one97.paytm.dynamic.module.mall.communicator.entity.CJRHomePageItem;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class DeepLinkBeanFactory {
    public static final String GRID_BCLPID_URL_TYPE_IDENTIFIER = "bclpid";
    private static final String GRID_GLPID_URL_TYPE_IDENTIFIER = "glpid";
    private static final String GRID_LLPID_URL_TYPE_IDENTIFIER = "llpid";
    public static final String GRID_URL_TYPE_IDENTIFIER = "/g/";
    public static final String HOMEPAGE_CLPID_URL_TYPE_IDENTIFIER = "clpid";
    public static final String HOMEPAGE_SLPID_URL_TYPE_IDENTIFIER = "slpid";
    public static final String HOMEPAGE_URL_TYPE_IDENTIFIER = "/h/";
    private static final String HOST_PAYTMSTORES = "paytmstores.com";
    private static final String PRODUCT_PDP_URL_TYPE_IDENTIFIER = "-pdp";
    public static final String PRODUCT_URL_TYPE_IDENTIFIER = "/p/";
    public static final String SEARCH_LLPID_URL_TYPE_IDENTIFIER = "/search";
    private static String TAG = "DeepLinkBeanFactory";

    private DeepLinkBeanFactory() {
    }

    private static void addTitleInBean(Context context, Uri uri, String str, CJRHomePageItem cJRHomePageItem) {
        HashSet hashSet = new HashSet();
        hashSet.add("grid");
        hashSet.add("smart_list");
        hashSet.add("list");
        hashSet.add("homepage_secondary");
        hashSet.add("embed");
        hashSet.add("ae_embed");
        if (hashSet.contains(str)) {
            String queryParameter = uri.getQueryParameter("title");
            if (TextUtils.isEmpty(queryParameter)) {
                queryParameter = context.getString(R.string.offer_action_bar);
            }
            cJRHomePageItem.setName(queryParameter);
        }
    }

    private static void addUTMDataInBean(CJRHomePageItem cJRHomePageItem, Uri uri) {
        cJRHomePageItem.setPushQuantity(uri.getQueryParameter("quantity"));
        cJRHomePageItem.setPushPromoCode(uri.getQueryParameter("promo_code"));
        cJRHomePageItem.setPushProductId(uri.getQueryParameter("product_id"));
        cJRHomePageItem.setPushCashAdd(uri.getQueryParameter("amount"));
        cJRHomePageItem.setPushFeatureType(uri.getQueryParameter("featuretype"));
        cJRHomePageItem.setPushWalletCode(uri.getQueryParameter("wallet_code"));
        cJRHomePageItem.setPushRecipient(uri.getQueryParameter("recipient"));
        cJRHomePageItem.setPushComment(uri.getQueryParameter("comment"));
        cJRHomePageItem.setUtmMedium(uri.getQueryParameter("utm_medium"));
        cJRHomePageItem.setUtmTerm(uri.getQueryParameter("utm_term"));
        cJRHomePageItem.setUtmContent(uri.getQueryParameter("utm_content"));
        cJRHomePageItem.setUtmCampaign(uri.getQueryParameter("utm_campaign"));
        cJRHomePageItem.setDeepLinking(true);
        cJRHomePageItem.setPushShowPopup("true".equalsIgnoreCase(uri.getQueryParameter("showpopup")));
    }

    private static void appendQueryParams(String str, String str2, CJRHomePageItem cJRHomePageItem) throws UnsupportedEncodingException {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        Uri uri = Uri.parse(str2);
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        for (String str3 : queryParameterNames) {
            String queryParameter = uri.getQueryParameter(str3);
            if (!"url".equals(str3)) {
                if ("related_category".equals(str3)) {
                    builderBuildUpon.appendQueryParameter(str3, URLEncoder.encode(queryParameter, Constants.PROTOCOL_CHARSET));
                } else {
                    builderBuildUpon.appendQueryParameter(str3, queryParameter);
                }
            }
        }
        cJRHomePageItem.setUrl(builderBuildUpon.build().toString());
    }

    public static CJRHomePageItem beanMaker(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Uri uriContructUri = contructUri(str);
            String urlFromUri = getUrlFromUri(uriContructUri);
            String urlTypeFromUri = getUrlTypeFromUri(uriContructUri);
            if ((TextUtils.isEmpty(urlFromUri) || isUrlWhiteListed(context, urlFromUri)) && !TextUtils.isEmpty(urlTypeFromUri)) {
                return composeDeeplinkBean(context, str, urlTypeFromUri);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private static CJRHomePageItem composeDeeplinkBean(Context context, String str, String str2) {
        Uri uriContructUri = contructUri(str);
        boolean zIsSeoUrl = isSeoUrl(str);
        String urlFromUri = zIsSeoUrl ? str : getUrlFromUri(uriContructUri);
        if (str2.equalsIgnoreCase("homepage_secondary") || str2.equalsIgnoreCase("homepage")) {
            str2 = "homepage_secondary";
        } else if ("deals".equals(str2)) {
            str2 = getUrlTypeFormURL(urlFromUri, str2);
        }
        CJRHomePageItem cJRHomePageItem = new CJRHomePageItem();
        if (urlFromUri == null) {
            cJRHomePageItem.setUrl(str);
        }
        if (!TextUtils.isEmpty(urlFromUri)) {
            cJRHomePageItem.setUrl(urlFromUri);
        }
        if (!zIsSeoUrl) {
            cJRHomePageItem.setDeeplink(str);
        }
        cJRHomePageItem.setUrlType(str2);
        if (uriContructUri != null) {
            if ("utm".contains(uriContructUri.toString())) {
                JarvisHelper.setUTMData(uriContructUri);
            }
            cJRHomePageItem.setPushUtmSource(uriContructUri.getQueryParameter("utm_source"));
            addTitleInBean(context, uriContructUri, str2, cJRHomePageItem);
            addUTMDataInBean(cJRHomePageItem, uriContructUri);
            try {
                CJRAppUtility.saveReferrer(context, uriContructUri.getQueryParameter("referrer"));
            } catch (Exception unused) {
            }
            if (!TextUtils.isEmpty(uriContructUri.getQueryParameter("featuretype"))) {
                cJRHomePageItem.setFeatureType(uriContructUri.getQueryParameter("featuretype"));
            }
            cJRHomePageItem.setTab(uriContructUri.getQueryParameter("tab"));
            cJRHomePageItem.setItemID(uriContructUri.getQueryParameter("id"));
            cJRHomePageItem.setmVibeCategory(uriContructUri.getQueryParameter("category"));
            cJRHomePageItem.setmVibeArticleId(uriContructUri.getQueryParameter("article_id"));
        }
        if ("checkout".equalsIgnoreCase(str2)) {
            cJRHomePageItem.setDeeplinkType(2);
        }
        if (!zIsSeoUrl) {
            try {
                appendQueryParams(urlFromUri, str, cJRHomePageItem);
            } catch (UnsupportedEncodingException e10) {
                e10.getMessage();
            }
        }
        cJRHomePageItem.setOrigin("deeplinking");
        return cJRHomePageItem;
    }

    private static Uri contructUri(String str) {
        Uri uri = Uri.parse(str.replace(Typography.dollar, Typography.amp));
        if (uri == null) {
            return null;
        }
        return uri;
    }

    public static CJRHomePageItem getCJRDataItemFromUrl(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = getUrlType(str);
        }
        String strModifyUrlTypesForAppLinks = modifyUrlTypesForAppLinks(str, str2);
        if (TextUtils.isEmpty(strModifyUrlTypesForAppLinks)) {
            return null;
        }
        try {
            return composeDeeplinkBean(context, str, strModifyUrlTypesForAppLinks);
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    private static String getUriHost(String str) {
        return Uri.parse(str).getHost();
    }

    private static String getUrlFromUri(Uri uri) {
        return uri == null ? "" : uri.getQueryParameter("url");
    }

    private static String getUrlType(String str) {
        return CJRAppCommonUtility.isPaytmDeeplink(str) ? getUriHost(str) : "";
    }

    public static String getUrlTypeFormURL(String str, String str2) {
        if (str.contains(GRID_URL_TYPE_IDENTIFIER) || str.contains(GRID_BCLPID_URL_TYPE_IDENTIFIER) || str.contains(GRID_GLPID_URL_TYPE_IDENTIFIER) || str.contains(GRID_LLPID_URL_TYPE_IDENTIFIER) || str.contains(HOMEPAGE_SLPID_URL_TYPE_IDENTIFIER)) {
            return "grid";
        }
        if (str.contains(PRODUCT_URL_TYPE_IDENTIFIER) || str.contains(PRODUCT_PDP_URL_TYPE_IDENTIFIER)) {
            return "product";
        }
        return (str.contains(HOMEPAGE_URL_TYPE_IDENTIFIER) || str.contains(HOMEPAGE_CLPID_URL_TYPE_IDENTIFIER) || str.contains(SEARCH_LLPID_URL_TYPE_IDENTIFIER)) ? "homepage_secondary" : str2;
    }

    private static String getUrlTypeFromUri(Uri uri) {
        return uri == null ? "" : uri.getHost();
    }

    private static boolean isDeeplink(String str) {
        return str.startsWith("paytmmp") || str.startsWith("paytmmall");
    }

    private static boolean isSeoUrl(String str) {
        return (str == null || isDeeplink(str)) ? false : true;
    }

    private static boolean isUrlWhiteListed(Context context, String str) {
        if (TextUtils.isEmpty(str) || !str.contains(HOST_PAYTMSTORES)) {
            return !TextUtils.isEmpty(str) && JarvisHelper.isWhiteListedURL(str, context);
        }
        return true;
    }

    private static String modifyUrlTypesForAppLinks(String str, String str2) {
        return TextUtils.isEmpty(str2) ? getUrlTypeFormURL(str, str2) : str2;
    }
}
