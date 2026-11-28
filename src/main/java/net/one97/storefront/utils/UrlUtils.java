package net.one97.storefront.utils;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class UrlUtils {
    private static final String TAG = "UrlUtils";
    private static final Pattern urlPattern = Pattern.compile("https?://[^\\s\"'<>]+");

    private UrlUtils() {
    }

    public static String appendChildSiteId(String str) {
        String childSiteId = SFArtifact.getInstance().getCommunicationListener().getChildSiteId();
        String siteId = SFArtifact.getInstance().getCommunicationListener().getSiteId();
        String appVersion = SFArtifact.getInstance().getCommunicationListener().getAppVersion();
        return appendQueryParameter(appendQueryParameter(appendGridQueryParameter(appendQueryParameter(str, "site_id", siteId), "child_site_id", childSiteId), "version", appVersion), "client", SFArtifact.getInstance().getCommunicationListener().getClient());
    }

    public static String appendDarkThemeInUrl(String str, String str2) {
        return appendDarkThemeInUrl(str, str2, false);
    }

    public static String appendGridQueryParameter(String str, String str2, int i10) {
        return str != null ? Uri.parse(str).buildUpon().appendQueryParameter(str2, String.valueOf(i10)).toString() : str;
    }

    public static String appendPageCount(String str, int i10) {
        return str != null ? Uri.parse(str).buildUpon().appendQueryParameter("page_count", String.valueOf(i10)).toString() : str;
    }

    public static String appendQueryParameter(String str, String str2, String str3) {
        return appendQueryParameter(str, str2, str3, true);
    }

    public static String appendQueryParameterViaUri(String str, String str2, String str3, boolean z10) {
        Set<String> queryParameterNames;
        if (!TextUtils.isEmpty(str)) {
            Uri uri = Uri.parse(str);
            try {
                Uri.Builder builderBuildUpon = uri.buildUpon();
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && (queryParameterNames = uri.getQueryParameterNames()) != null && !queryParameterNames.contains(str2)) {
                    if (z10) {
                        str3 = getEncodedString(str3);
                    }
                    builderBuildUpon.appendQueryParameter(str2, str3);
                }
                return builderBuildUpon.build().toString();
            } catch (Exception e10) {
                LogUtils.e(TAG, "appendQueryParameter: ", e10);
            }
        }
        return str;
    }

    public static String appendSiteIdToUrl(Context context, String str) {
        return SFArtifact.getInstance().getCommunicationListener().appendDefaultParams(context, str);
    }

    public static String appendUserStage(String str, Context context) {
        String userStageFromPreference = SFArtifact.getInstance().getCommunicationListener().getUserStageFromPreference(context);
        return userStageFromPreference != null ? appendQueryParameter(str, SFConstants.USER_STAGE, userStageFromPreference, false) : str;
    }

    public static String constructNewUrl(Uri uri, Map<String, String> map) {
        if (uri == null) {
            return "";
        }
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        for (String str : map.keySet()) {
            builderClearQuery.appendQueryParameter(str, map.get(str));
        }
        return builderClearQuery.toString();
    }

    private static boolean containsTemplateVariables(String str) {
        if ((str.contains("${") && str.contains("}")) || str.contains("$CLICK_URL_ENC") || str.contains("$IMP_URL_ENC") || str.contains("$GDPR") || str.contains("$GDPR_CONSENT")) {
            return true;
        }
        return str.contains("{") && str.contains("}");
    }

    private static String decodeUrlIfNeeded(String str) {
        Object obj = "";
        String str2 = str;
        while (!str2.equals(obj)) {
            try {
                String strDecode = URLDecoder.decode(str2, StandardCharsets.UTF_8.name());
                if (strDecode.equals(str2)) {
                    break;
                }
                obj = str2;
                str2 = strDecode;
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
        return str2;
    }

    private static String extractDomainFromTemplateUrl(String str) {
        try {
            String str2 = str.split("\\?")[0];
            if (!str2.startsWith("http://") && !str2.startsWith("https://")) {
                return null;
            }
            String strSubstring = str2.substring(str2.indexOf("://") + 3);
            if (strSubstring.contains("/")) {
                strSubstring = strSubstring.substring(0, strSubstring.indexOf("/"));
            }
            if (isValidDomain(strSubstring)) {
                return strSubstring;
            }
            return null;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    private static String extractDomainFromUrl(String str) {
        try {
            String str2 = str.split("\\?")[0];
            return containsTemplateVariables(str2) ? extractDomainFromTemplateUrl(str2) : new URI(str2).getHost();
        } catch (Exception e10) {
            e10.getMessage();
            try {
                Matcher matcher = Pattern.compile("https?://([a-zA-Z0-9]([a-zA-Z0-9\\-]{0,61}[a-zA-Z0-9])?(\\.[a-zA-Z0-9]([a-zA-Z0-9\\-]{0,61}[a-zA-Z0-9])?)*\\.[a-zA-Z]{2,})").matcher(str.split("\\?")[0]);
                if (matcher.find()) {
                    return matcher.group(1);
                }
                return null;
            } catch (Exception e11) {
                e11.getMessage();
                return null;
            }
        }
    }

    private static Set<String> extractDomainsFromCrQueryParams(String str) {
        HashSet hashSet = new HashSet();
        try {
            if (str.contains("?")) {
                for (String str2 : str.substring(str.indexOf("?") + 1).split("&")) {
                    String[] strArrSplit = str2.split(p497q7.SFMiYa.EQUAL_TO, 2);
                    if (strArrSplit.length == 2 && isValidCrParameter(strArrSplit[0].trim())) {
                        String strDecodeUrlIfNeeded = decodeUrlIfNeeded(strArrSplit[1]);
                        String str3 = strArrSplit[1];
                        if (isValidDomain(strDecodeUrlIfNeeded)) {
                            hashSet.add(strDecodeUrlIfNeeded);
                        }
                        Matcher matcher = urlPattern.matcher(strDecodeUrlIfNeeded);
                        while (matcher.find()) {
                            try {
                                String strDecodeUrlIfNeeded2 = decodeUrlIfNeeded(matcher.group());
                                if (containsTemplateVariables(strDecodeUrlIfNeeded2)) {
                                    extractDomainsFromTemplateUrl(strDecodeUrlIfNeeded2, hashSet);
                                } else {
                                    String host = new URI(strDecodeUrlIfNeeded2).getHost();
                                    if (host != null && !host.isEmpty() && isValidDomain(host)) {
                                        hashSet.add(host);
                                    }
                                }
                            } catch (Exception e10) {
                                e10.getMessage();
                                try {
                                    extractDomainsFromMalformedUrl(decodeUrlIfNeeded(matcher.group()), hashSet);
                                } catch (Exception e11) {
                                    e11.getMessage();
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e12) {
            e12.getMessage();
        }
        return hashSet;
    }

    private static void extractDomainsFromMalformedUrl(String str, Set<String> set) {
        try {
            Matcher matcher = Pattern.compile("https?://([a-zA-Z0-9]([a-zA-Z0-9\\-]{0,61}[a-zA-Z0-9])?(\\.[a-zA-Z0-9]([a-zA-Z0-9\\-]{0,61}[a-zA-Z0-9])?)*\\.[a-zA-Z]{2,})").matcher(str);
            while (matcher.find()) {
                String strGroup = matcher.group(1);
                if (isValidDomain(strGroup)) {
                    set.add(strGroup);
                }
            }
            if (str.contains("?")) {
                set.addAll(extractDomainsFromQueryParams(str.substring(str.indexOf("?") + 1)));
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    private static Set<String> extractDomainsFromQueryParams(String str) {
        HashSet hashSet = new HashSet();
        try {
            for (String str2 : str.split("&")) {
                String[] strArrSplit = str2.split(p497q7.SFMiYa.EQUAL_TO, 2);
                if (strArrSplit.length == 2 && isValidCrParameter(strArrSplit[0].trim())) {
                    String strDecodeUrlIfNeeded = decodeUrlIfNeeded(strArrSplit[1]);
                    String str3 = strArrSplit[1];
                    if (isValidDomain(strDecodeUrlIfNeeded)) {
                        hashSet.add(strDecodeUrlIfNeeded);
                    }
                    Matcher matcher = urlPattern.matcher(strDecodeUrlIfNeeded);
                    while (matcher.find()) {
                        try {
                            String strDecodeUrlIfNeeded2 = decodeUrlIfNeeded(matcher.group());
                            if (containsTemplateVariables(strDecodeUrlIfNeeded2)) {
                                extractDomainsFromTemplateUrl(strDecodeUrlIfNeeded2, hashSet);
                            } else {
                                String host = new URI(strDecodeUrlIfNeeded2).getHost();
                                if (host != null && !host.isEmpty()) {
                                    hashSet.add(host);
                                }
                            }
                        } catch (Exception e10) {
                            e10.getMessage();
                            try {
                                extractDomainsFromMalformedUrl(decodeUrlIfNeeded(matcher.group()), hashSet);
                            } catch (Exception e11) {
                                e11.getMessage();
                            }
                        }
                    }
                }
            }
        } catch (Exception e12) {
            e12.getMessage();
        }
        return hashSet;
    }

    public static Set<String> extractDomainsFromSrcAttributes(String str) {
        HashSet hashSet = new HashSet();
        Matcher matcher = Pattern.compile("src\\s*=\\s*[\"']([^\"']+)[\"']", 2).matcher(str);
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            try {
                String strDecodeUrlIfNeeded = decodeUrlIfNeeded(strGroup);
                String strExtractDomainFromUrl = extractDomainFromUrl(strDecodeUrlIfNeeded);
                if (strExtractDomainFromUrl != null && isValidDomain(strExtractDomainFromUrl)) {
                    hashSet.add(strExtractDomainFromUrl);
                }
                hashSet.addAll(extractDomainsFromCrQueryParams(strDecodeUrlIfNeeded));
            } catch (Exception e10) {
                e10.getMessage();
                try {
                    extractDomainsFromMalformedUrl(strGroup, hashSet);
                } catch (Exception e11) {
                    e11.getMessage();
                }
            }
        }
        return hashSet;
    }

    private static void extractDomainsFromTemplateUrl(String str, Set<String> set) {
        try {
            String str2 = str.split("\\?")[0];
            if (str2.startsWith("http://") || str2.startsWith("https://")) {
                String strSubstring = str2.substring(str2.indexOf("://") + 3);
                if (strSubstring.contains("/")) {
                    strSubstring = strSubstring.substring(0, strSubstring.indexOf("/"));
                }
                if (isValidDomain(strSubstring)) {
                    set.add(strSubstring);
                }
            }
            if (str.contains("?")) {
                set.addAll(extractDomainsFromQueryParams(str.substring(str.indexOf("?") + 1)));
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    private static String extractHostAndPath(String str) {
        if (str != null && !str.trim().isEmpty()) {
            try {
                String strTrim = str.trim();
                if (strTrim.contains("://")) {
                    strTrim = strTrim.substring(strTrim.indexOf("://") + 3);
                }
                if (strTrim.contains("?")) {
                    strTrim = strTrim.substring(0, strTrim.indexOf("?"));
                }
                if (strTrim.contains("#")) {
                    strTrim = strTrim.substring(0, strTrim.indexOf("#"));
                }
                int iIndexOf = strTrim.indexOf("/");
                if (iIndexOf <= 0) {
                    return strTrim.contains(p497q7.SFMiYa.COLON) ? strTrim.substring(0, strTrim.indexOf(p497q7.SFMiYa.COLON)) : strTrim;
                }
                String strSubstring = strTrim.substring(0, iIndexOf);
                String strSubstring2 = strTrim.substring(iIndexOf);
                if (strSubstring.contains(p497q7.SFMiYa.COLON)) {
                    strSubstring = strSubstring.substring(0, strSubstring.indexOf(p497q7.SFMiYa.COLON));
                }
                return strSubstring + strSubstring2;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static String extractHostFromUrl(String str) {
        if (str != null && !str.trim().isEmpty()) {
            try {
                try {
                    return new URI(str).getHost();
                } catch (Exception unused) {
                    String strTrim = str.toLowerCase().trim();
                    if (strTrim.startsWith("http://") || strTrim.startsWith("https://")) {
                        String strSubstring = strTrim.substring(strTrim.indexOf("://") + 3);
                        if (strSubstring.contains("/")) {
                            strSubstring = strSubstring.substring(0, strSubstring.indexOf("/"));
                        }
                        if (strSubstring.contains("?")) {
                            strSubstring = strSubstring.substring(0, strSubstring.indexOf("?"));
                        }
                        return strSubstring.contains(p497q7.SFMiYa.COLON) ? strSubstring.substring(0, strSubstring.indexOf(p497q7.SFMiYa.COLON)) : strSubstring;
                    }
                    return null;
                }
            } catch (Exception unused2) {
            }
        }
        return null;
    }

    public static String getAbsoluteUrl(Context context, String str, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (SFArtifact.getInstance().getCommunicationListener() == null) {
            return str;
        }
        String childSiteId = SFArtifact.getInstance().getCommunicationListener().getChildSiteId();
        String siteId = SFArtifact.getInstance().getCommunicationListener().getSiteId();
        StringBuilder sb2 = new StringBuilder(SFArtifact.getInstance().getCommunicationListener().getDefaultParams(context, str));
        if (z10) {
            sb2.append(String.format("&child_site_id=%1$s", childSiteId));
            sb2.append(String.format("&site_id=%1$s", siteId));
        }
        return sb2.toString();
    }

    public static String getCartUrl(Context context) {
        String cartId = SFArtifact.getInstance().getCommunicationListener().getCartId();
        String url = SFArtifact.getInstance().getCommunicationListener().getURL(SFConstants.CONFIG_KEY_CART, SFConstants.URL.CART);
        if (!TextUtils.isEmpty(cartId)) {
            url = url + "/" + cartId;
        }
        return getAbsoluteUrl(context, url, true);
    }

    private static String getEncodedString(String str) throws UnsupportedEncodingException {
        LogUtils.d(TAG, "getEncodedString: " + str);
        return TextUtils.isEmpty(str) ? str : URLEncoder.encode(str, "UTF-8");
    }

    public static String getLanguageFromUrl(String str) {
        if (str != null) {
            try {
                if (!str.isEmpty()) {
                    return Uri.parse(str).getQueryParameter("language");
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static String getQueryParameter(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return Uri.parse(str).getQueryParameter(str2);
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
            return str;
        }
    }

    public static String getUpdatedUrl(String str, String str2, String str3) {
        if (str == null) {
            return null;
        }
        Uri uri = Uri.parse(str);
        if (uri == null) {
            return str;
        }
        HashMap map = new HashMap();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames == null) {
            return str;
        }
        for (String str4 : queryParameterNames) {
            if (!str4.equals(str2) || !TextUtils.isEmpty(str3)) {
                map.put(str4, uri.getQueryParameter(str4));
            }
        }
        if (!TextUtils.isEmpty(str3)) {
            map.put(str2, str3);
        }
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        for (String str5 : map.keySet()) {
            builderClearQuery.appendQueryParameter(str5, (String) map.get(str5));
        }
        return builderClearQuery.toString();
    }

    public static String getUpdatedUrlForApplyAll(String str, Map<String, String> map) {
        if (str == null) {
            return null;
        }
        Uri uri = Uri.parse(str);
        if (uri == null) {
            return str;
        }
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        HashMap map2 = new HashMap();
        for (String str2 : queryParameterNames) {
            map2.put(str2, uri.getQueryParameter(str2));
        }
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        for (String str3 : map.keySet()) {
            String str4 = map.get(str3);
            if (str4 == null || str4.isEmpty()) {
                map2.remove(str3);
            } else {
                builderClearQuery.appendQueryParameter(str3, str4);
            }
        }
        for (String str5 : map2.keySet()) {
            builderClearQuery.appendQueryParameter(str5, uri.getQueryParameter(str5));
        }
        return builderClearQuery.toString();
    }

    public static String getUrlWithQueryParameters(String str, Map<String, String> map) {
        if (StringUtils.isEmpty(str)) {
            return "";
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        return builderBuildUpon.build().toString();
    }

    public static boolean isOfflineFlow(String str) {
        String queryParameter = Uri.parse(str).getQueryParameter("discoverability");
        return !TextUtils.isEmpty(queryParameter) && queryParameter.equals(p497q7.SFMiYa.STORE_DISCOVERABILITY_OFFLINE);
    }

    private static boolean isValidCrParameter(String str) {
        if (str == null || str.trim().isEmpty()) {
            return false;
        }
        return Pattern.compile("^cr\\d*$").matcher(str.trim()).matches();
    }

    private static boolean isValidDomain(String str) {
        if (str == null || str.trim().isEmpty() || str.length() > 253 || !Pattern.compile("^[a-zA-Z0-9]([a-zA-Z0-9\\-]{0,61}[a-zA-Z0-9])?(\\.[a-zA-Z0-9]([a-zA-Z0-9\\-]{0,61}[a-zA-Z0-9])?)*\\.[a-zA-Z]{2,}$").matcher(str).matches() || IGmZk.eszJ2B0a(new Object[]{"localhost", CJRWalletConstants.WALLET_IP_ADDRESS_VALUE, "0.0.0.0", "::1"}).contains(str.toLowerCase())) {
            return false;
        }
        List listEszJ2B0a = vtiwnr1.W7Cnq5.eszJ2B0a(new String[]{"ad.php", "document.getElementById", "window.innerWidth", "iframe.style.scale", "window.addEventListener", "function", "const", "let", "var", "return", "if", "else", "for", "while", "switch", "case", "default", "break", "continue", "try", "catch", "finally", "throw", "new", SFConstants.DELETE_ITEM, "typeof", "instanceof", "void", p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL, "undefined", "true", SDKConstants.FALSE, "this", "super", Item.KEY_CLASS, "extends", "static", "public", "private", "protected", "interface", "implements", p497q7.SFMiYa.KEY_PACKAGE, "import", "export", "default", "async", "await", "yield", "generator", "function*"});
        String lowerCase = str.toLowerCase();
        Iterator it2 = listEszJ2B0a.iterator();
        while (it2.hasNext()) {
            if (lowerCase.contains(((String) it2.next()).toLowerCase())) {
                return false;
            }
        }
        if (!lowerCase.contains("getelementbyid") && !lowerCase.contains("innerwidth") && !lowerCase.contains("style.scale") && !lowerCase.contains("addeventlistener")) {
            Iterator it3 = vtiwnr1.W7Cnq5.eszJ2B0a(new Object[]{".php", ".js", ".html", ".css", ".xml", ".json", ".txt", ".pdf"}).iterator();
            while (it3.hasNext()) {
                if (lowerCase.endsWith((String) it3.next())) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public static boolean shouldInterceptUrl(String str, List<String> list) {
        if (list != null && !list.isEmpty() && str != null && !str.trim().isEmpty()) {
            try {
                String strExtractHostAndPath = extractHostAndPath(str);
                if (strExtractHostAndPath != null && !strExtractHostAndPath.isEmpty()) {
                    String strTrim = strExtractHostAndPath.toLowerCase().trim();
                    for (String str2 : list) {
                        if (str2 != null && !str2.trim().isEmpty() && strTrim.contains(str2.toLowerCase().trim())) {
                            return false;
                        }
                    }
                }
                return true;
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
        return true;
    }

    public static String appendDarkThemeInUrl(String str, String str2, boolean z10) {
        if (!z10) {
            return str;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        builderBuildUpon.appendQueryParameter("theme", SFConstants.UI_TYPE_DARK);
        return builderBuildUpon.build().toString();
    }

    public static String appendQueryParameter(String str, String str2, String str3, boolean z10) {
        Set<String> queryParameterNames;
        if (!TextUtils.isEmpty(str)) {
            Uri uri = Uri.parse(str);
            try {
                Uri.Builder builderBuildUpon = uri.buildUpon();
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && (queryParameterNames = uri.getQueryParameterNames()) != null && !queryParameterNames.contains(str2)) {
                    if (z10) {
                        str3 = getEncodedString(str3);
                    }
                    builderBuildUpon.appendQueryParameter(str2, str3);
                }
                return new URL(builderBuildUpon.build().toString()).toString();
            } catch (Exception e10) {
                LogUtils.e(TAG, "appendQueryParameter: ", e10);
            }
        }
        return str;
    }

    public static String appendGridQueryParameter(String str, String str2, String str3) {
        return str != null ? Uri.parse(str).buildUpon().appendQueryParameter(str2, str3).toString() : str;
    }
}
