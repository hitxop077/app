package net.one97.paytm.deeplink;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.Serializable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.landingpage.activity.AJRMainActivity;
import net.one97.paytm.scanner.utils.ScanPayGtmKeys;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class UvR31Td {
    public static final String aXYSYCVY;
    public static final String dUI84;
    public static final String eLbhX59K;
    public static final UvR31Td eszJ2B0a;
    public static final String ivfTYNl;
    public static final String oZ7qYn;
    public static final String osx7Pl0E;
    public static Map q1ORKN;
    public static final String qLLw0g;
    public static final String rjljd6i;
    public static final MY3jR uTIfLNK0;
    public static final int uYRSwDm;
    public static DeepLinkData zDWsfFRp;
    public static final String zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends HashSet {
        public MY3jR() {
            net.one97.paytm.deeplink.MY3jR mY3jR = net.one97.paytm.deeplink.MY3jR.eszJ2B0a;
            add(mY3jR.uYRSwDm());
            add(mY3jR.yxejkub());
            add(mY3jR.dUI84());
            add(mY3jR.ivfTYNl());
            add(mY3jR.rJCQt16());
            add(mY3jR.oZ7qYn());
            add(mY3jR.zPJpxWz());
            add(mY3jR.eszJ2B0a());
            add(mY3jR.jAM6dcNA());
            add(mY3jR.eLbhX59K());
            add(mY3jR.uTIfLNK0());
            add(mY3jR.mTWLV());
            add(mY3jR.qLLw0g());
            add(mY3jR.aXYSYCVY());
            add(mY3jR.zDWsfFRp());
            add(mY3jR.rjljd6i());
            add("mall");
            add(mY3jR.q1ORKN());
        }

        @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof String) {
                return contains((String) obj);
            }
            return false;
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final /* bridge */ boolean remove(Object obj) {
            if (obj instanceof String) {
                return remove((String) obj);
            }
            return false;
        }

        @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final /* bridge */ int size() {
            return getSize();
        }

        public /* bridge */ boolean contains(String str) {
            return super.contains((Object) str);
        }

        public /* bridge */ boolean remove(String str) {
            return super.remove((Object) str);
        }
    }

    static {
        UvR31Td uvR31Td = new UvR31Td();
        eszJ2B0a = uvR31Td;
        String name = uvR31Td.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        aXYSYCVY = name;
        eLbhX59K = "ddbase";
        ivfTYNl = "net.one97.paytm.dynamic.module.mall.MallModuleProviderImpl";
        osx7Pl0E = "store.paytm.com";
        dUI84 = p497q7.SFMiYa.DEEPLINK_URL_PREFIX;
        oZ7qYn = ScanPayGtmKeys.KEY_WHITELISTED_MALL_H5_DOMAINS;
        rjljd6i = "page-logging";
        zPJpxWz = "mall_home";
        qLLw0g = "/marketplace";
        q1ORKN = uvR31Td.dUI84();
        uTIfLNK0 = new MY3jR();
        uYRSwDm = 8;
    }

    public static final JmXmcSi jAM6dcNA(Context context) {
        String query;
        String query2;
        Intrinsics.checkNotNullParameter(context, "context");
        DeepLinkData deepLinkData = zDWsfFRp;
        if (deepLinkData == null) {
            return new JmXmcSi.MY3jR("Invalid Deeplink Object for Mall");
        }
        if (deepLinkData == null) {
            return new JmXmcSi.MY3jR("Invalid DeeplinkModel for Mall");
        }
        deepLinkData.getMUrlType();
        String mUrlType = deepLinkData.getMUrlType();
        Locale locale = Locale.ROOT;
        String lowerCase = "UPDATE_CART_CACHE".toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (Intrinsics.areEqual(mUrlType, lowerCase)) {
            p594te.AAnYcst aAnYcstQLLw0g = eszJ2B0a.qLLw0g();
            if (aAnYcstQLLw0g != null) {
                Bundle mBundle = deepLinkData.getMBundle();
                aAnYcstQLLw0g.updateCartCache(context, mBundle != null ? mBundle.getString("UPDATE_CART_CACHE") : null);
            }
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        String lowerCase2 = "ON_LOG_OUT".toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        if (Intrinsics.areEqual(mUrlType, lowerCase2)) {
            p594te.AAnYcst aAnYcstQLLw0g2 = eszJ2B0a.qLLw0g();
            if (aAnYcstQLLw0g2 != null) {
                aAnYcstQLLw0g2.onLogout(context);
            }
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        String lowerCase3 = "REMOVE_ADDRESS_LIST_AND_SAVED_ADDRESS".toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
        if (Intrinsics.areEqual(mUrlType, lowerCase3)) {
            if (!(context instanceof Activity)) {
                return new JmXmcSi.MY3jR("Mall: REMOVE_ADDRESS_LIST_AND_SAVED_ADDRESS context null");
            }
            p594te.AAnYcst aAnYcstQLLw0g3 = eszJ2B0a.qLLw0g();
            if (aAnYcstQLLw0g3 != null) {
                aAnYcstQLLw0g3.removeAddressListAndSavedAddress((Activity) context);
            }
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        deepLinkData.getMUrlType();
        UvR31Td uvR31Td = eszJ2B0a;
        uvR31Td.zDWsfFRp(deepLinkData);
        String mDeepLinkUrl = deepLinkData.getMDeepLinkUrl();
        String mUrlType2 = deepLinkData.getMUrlType();
        if (mDeepLinkUrl == null) {
            return new JmXmcSi.MY3jR("Mall: Invalid DeeplinkUrl");
        }
        p425np.RFQ3AA8 rfq3aa8 = p425np.RFQ3AA8.eszJ2B0a;
        if (!rfq3aa8.qLLw0g(mUrlType2, mDeepLinkUrl)) {
            return new JmXmcSi.MY3jR("Mall: " + mUrlType2 + " url is not on the host allowlist");
        }
        String strQ1ORKN = uvR31Td.q1ORKN(mDeepLinkUrl);
        if (!rfq3aa8.uTIfLNK0(mUrlType2, strQ1ORKN)) {
            return new JmXmcSi.MY3jR("Mall: resolved " + mUrlType2 + " target is not on the host allowlist");
        }
        if (uvR31Td.n84TFkA9(strQ1ORKN)) {
            return strQ1ORKN != null ? uvR31Td.bsO5Vo(strQ1ORKN) : new JmXmcSi.MY3jR("Mall: h5Url is null");
        }
        if (!TextUtils.isEmpty(mDeepLinkUrl) && StringsKt.contains$default((CharSequence) mDeepLinkUrl, (CharSequence) p497q7.SFMiYa.UTM_PREFIX, false, 2, (Object) null)) {
            try {
                mDeepLinkUrl = O0DWnU.eszJ2B0a(mDeepLinkUrl, "UTF-8");
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
        if (mUrlType2 != null) {
            if (StringsKt.equals("external", mUrlType2, true)) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(mDeepLinkUrl));
                context.startActivity(intent);
                return JmXmcSi.AAnYcst.eszJ2B0a;
            }
            if (!StringsKt.equals("mall", mUrlType2, true)) {
                String str = "";
                if (eszJ2B0a.rtsRj(mUrlType2)) {
                    String str2 = "paytmmp://mini-app?aId=" + q1ORKN.get(mUrlType2);
                    Uri uri = Uri.parse(deepLinkData.getMDeepLinkUrl());
                    String str3 = str2 + "&";
                    if (uri != null && (query2 = uri.getQuery()) != null) {
                        str = query2;
                    }
                    Gyx10a.eszJ2B0a.zPJpxWz(context, str3 + str, null, null);
                    return JmXmcSi.AAnYcst.eszJ2B0a;
                }
                net.one97.paytm.deeplink.MY3jR mY3jR = net.one97.paytm.deeplink.MY3jR.eszJ2B0a;
                if (StringsKt.equals(mY3jR.q1ORKN(), mUrlType2, true)) {
                    mUrlType2 = mY3jR.uYRSwDm();
                    String strUYRSwDm = mY3jR.uYRSwDm();
                    String strMO2eijT = GTMLoader.pGHyP().mO2eijT("ondcPageURL");
                    if (strMO2eijT == null) {
                        strMO2eijT = "http://beta.paytmmall.com/ondc/becknParser";
                    }
                    String str4 = "paytmmp://" + strUYRSwDm + p497q7.SFMiYa.DEEPLINK_APPEND_URL + strMO2eijT + "?";
                    Uri uri2 = Uri.parse(deepLinkData.getMDeepLinkUrl());
                    if (uri2 != null && (query = uri2.getQuery()) != null) {
                        str = query;
                    }
                    mDeepLinkUrl = str4 + str;
                }
            } else {
                if ((context instanceof Activity) && !(context instanceof AJRMainActivity)) {
                    Intent intentELbhX59K = net.one97.paytm.utils.YcaGN.eszJ2B0a.eLbhX59K(context);
                    intentELbhX59K.putExtra(p497q7.SFMiYa.OPEN_MALL_TAB, "true");
                    ((Activity) context).startActivity(intentELbhX59K);
                    return JmXmcSi.AAnYcst.eszJ2B0a;
                }
                String strMO2eijT2 = GTMLoader.pGHyP().mO2eijT("mall_homepage");
                StringBuilder sb2 = new StringBuilder();
                sb2.append("paytmmp://");
                mUrlType2 = "homepage_secondary";
                sb2.append("homepage_secondary");
                sb2.append(p497q7.SFMiYa.DEEPLINK_APPEND_URL);
                sb2.append(strMO2eijT2);
                mDeepLinkUrl = sb2.toString();
            }
        }
        UvR31Td uvR31Td2 = eszJ2B0a;
        HashMap mapIvfTYNl = uvR31Td2.ivfTYNl(uvR31Td2.eImdmIyv(deepLinkData.getMBundle(), mDeepLinkUrl, mUrlType2));
        p594te.AAnYcst aAnYcstQLLw0g4 = uvR31Td2.qLLw0g();
        if (aAnYcstQLLw0g4 != null) {
            aAnYcstQLLw0g4.loadPage(context, mUrlType2, mapIvfTYNl);
        }
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }

    public final boolean aXYSYCVY(DeepLinkData data, String urlType) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(urlType, "urlType");
        if (rtsRj(urlType)) {
            return true;
        }
        Locale locale = Locale.ROOT;
        String lowerCase = "UPDATE_CART_CACHE".toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (!Intrinsics.areEqual(urlType, lowerCase)) {
            String lowerCase2 = "ON_LOG_OUT".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (!Intrinsics.areEqual(urlType, lowerCase2)) {
                String lowerCase3 = "GET_SESSION_DETAILS".toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                if (!Intrinsics.areEqual(urlType, lowerCase3)) {
                    String lowerCase4 = "GET_H5_FLAGS".toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                    if (!Intrinsics.areEqual(urlType, lowerCase4)) {
                        String lowerCase5 = "GET_TOP_SEARCHES".toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
                        if (!Intrinsics.areEqual(urlType, lowerCase5)) {
                            String lowerCase6 = "HANDLE_SEARCH_URL".toLowerCase(locale);
                            Intrinsics.checkNotNullExpressionValue(lowerCase6, "toLowerCase(...)");
                            if (!Intrinsics.areEqual(urlType, lowerCase6)) {
                                String lowerCase7 = "GET_BASE_H5_URL".toLowerCase(locale);
                                Intrinsics.checkNotNullExpressionValue(lowerCase7, "toLowerCase(...)");
                                if (!Intrinsics.areEqual(urlType, lowerCase7)) {
                                    String lowerCase8 = "OPEN_ORDER_DETAIL".toLowerCase(locale);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase8, "toLowerCase(...)");
                                    if (!Intrinsics.areEqual(urlType, lowerCase8)) {
                                        String lowerCase9 = "OPEN_H5_ORDER_SUMMARY".toLowerCase(locale);
                                        Intrinsics.checkNotNullExpressionValue(lowerCase9, "toLowerCase(...)");
                                        if (!Intrinsics.areEqual(urlType, lowerCase9)) {
                                            String lowerCase10 = "ADD_TO_WISH_LIST".toLowerCase(locale);
                                            Intrinsics.checkNotNullExpressionValue(lowerCase10, "toLowerCase(...)");
                                            if (!Intrinsics.areEqual(urlType, lowerCase10)) {
                                                String lowerCase11 = "GET_MALL_TAB_FRAGMENT".toLowerCase(locale);
                                                Intrinsics.checkNotNullExpressionValue(lowerCase11, "toLowerCase(...)");
                                                if (!Intrinsics.areEqual(urlType, lowerCase11)) {
                                                    String lowerCase12 = "REMOVE_ADDRESS_LIST_AND_SAVED_ADDRESS".toLowerCase(locale);
                                                    Intrinsics.checkNotNullExpressionValue(lowerCase12, "toLowerCase(...)");
                                                    if (!Intrinsics.areEqual(urlType, lowerCase12)) {
                                                        String lowerCase13 = "LOAD_MALL_H5_PAGE".toLowerCase(locale);
                                                        Intrinsics.checkNotNullExpressionValue(lowerCase13, "toLowerCase(...)");
                                                        if (!Intrinsics.areEqual(urlType, lowerCase13)) {
                                                            String lowerCase14 = "SHOW_GRID_POPUP".toLowerCase(locale);
                                                            Intrinsics.checkNotNullExpressionValue(lowerCase14, "toLowerCase(...)");
                                                            if (!Intrinsics.areEqual(urlType, lowerCase14)) {
                                                                String lowerCase15 = "SET_GA_JSON".toLowerCase(locale);
                                                                Intrinsics.checkNotNullExpressionValue(lowerCase15, "toLowerCase(...)");
                                                                if (!Intrinsics.areEqual(urlType, lowerCase15)) {
                                                                    String lowerCase16 = "HANDLE_PLAY_SERVICES_ERROR".toLowerCase(locale);
                                                                    Intrinsics.checkNotNullExpressionValue(lowerCase16, "toLowerCase(...)");
                                                                    if (!Intrinsics.areEqual(urlType, lowerCase16)) {
                                                                        return oyaOvpOs(urlType);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    public final JmXmcSi bsO5Vo(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        p594te.AAnYcst aAnYcstQLLw0g = qLLw0g();
        if (aAnYcstQLLw0g == null) {
            return new JmXmcSi.MY3jR("Mall: provider is null");
        }
        aAnYcstQLLw0g.loadMallH5Page(url);
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }

    public final Bundle c1pvtY(Bundle bundle, HashMap dataMap) {
        Intrinsics.checkNotNullParameter(dataMap, "dataMap");
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putSerializable("BUNDLE_MAP_TAG", dataMap);
        return bundle;
    }

    public final Map dUI84() {
        try {
            Object objFromJson = new Gson().fromJson(GTMLoader.pGHyP().kHUok5hr("Beckn_mapping", "{\"trv11.ondc\":\"dbda97e863d743db9ee78f6bdad749be\"}"), TypeToken.getParameterized(Map.class, String.class, String.class));
            Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
            return (Map) objFromJson;
        } catch (Exception unused) {
            return new HashMap();
        }
    }

    public final Bundle eImdmIyv(Bundle bundle, String str, String str2) {
        if (TextUtils.isEmpty(str) && bundle == null) {
            return null;
        }
        HashMap mapIvfTYNl = ivfTYNl(bundle);
        CJRHomePageItem cJRHomePageItemOZ7qYn = oZ7qYn(mapIvfTYNl);
        if (cJRHomePageItemOZ7qYn != null) {
            cJRHomePageItemOZ7qYn.setDeeplink(str);
            cJRHomePageItemOZ7qYn.setUrlType(str2);
            cJRHomePageItemOZ7qYn.setUrl(osx7Pl0E(bundle, str, cJRHomePageItemOZ7qYn));
            mapIvfTYNl.put("extra_home_data", cJRHomePageItemOZ7qYn);
        }
        return c1pvtY(bundle, mapIvfTYNl);
    }

    public final String eLbhX59K(QLaNltKD type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Uri.Builder builderScheme = new Uri.Builder().scheme("paytmmp");
        String lowerCase = type.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String string = builderScheme.authority(lowerCase).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final boolean eszJ2B0a(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        if (TextUtils.isEmpty(deepLinkData.getMUrlType())) {
            return false;
        }
        String mDeepLinkUrl = deepLinkData.getMDeepLinkUrl();
        if (mDeepLinkUrl != null && StringsKt.contains$default((CharSequence) mDeepLinkUrl, (CharSequence) "paytmstores.com", false, 2, (Object) null)) {
            deepLinkData.setMUrlType(net.one97.paytm.deeplink.MY3jR.eszJ2B0a.uYRSwDm());
            return true;
        }
        String mUrlType = deepLinkData.getMUrlType();
        if (mUrlType != null) {
            return eszJ2B0a.aXYSYCVY(deepLinkData, mUrlType);
        }
        return false;
    }

    public final HashMap ivfTYNl(Bundle bundle) {
        if (bundle != null) {
            try {
                if (bundle.containsKey("BUNDLE_MAP_TAG")) {
                    Serializable serializable = bundle.getSerializable("BUNDLE_MAP_TAG");
                    Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, java.io.Serializable>");
                    return (HashMap) serializable;
                }
            } catch (Exception e10) {
                e10.getMessage();
                return new HashMap();
            }
        }
        return new HashMap();
    }

    public final String mTWLV(Uri uri, String str) {
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) string, p497q7.SFMiYa.DEEPLINK_URL_PREFIX, 0, false, 6, (Object) null) + 4;
        if (iIndexOf$default == -1 || string.length() <= iIndexOf$default) {
            return str;
        }
        String strSubstring = string.substring(iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final boolean n84TFkA9(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            String strZPJpxWz = zPJpxWz();
            Uri uri = Uri.parse(str);
            if (strZPJpxWz != null && uri != null && uri.getHost() != null) {
                return StringsKt.contains$default((CharSequence) strZPJpxWz, (CharSequence) ("\"" + uri.getHost() + "\""), false, 2, (Object) null);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        return false;
    }

    public final CJRHomePageItem oZ7qYn(HashMap map) {
        try {
            return map.containsKey("extra_home_data") ? (CJRHomePageItem) CJRHomePageItem.class.cast(map.get("extra_home_data")) : new CJRHomePageItem();
        } catch (Exception e10) {
            e10.getMessage();
            return new CJRHomePageItem();
        }
    }

    public final String osx7Pl0E(Bundle bundle, String str, CJRHomePageItem cJRHomePageItem) {
        try {
            if (TextUtils.isEmpty(str) && bundle != null) {
                return bundle.containsKey("url") ? yxejkub(bundle) : "";
            }
            if (str != null) {
                return uYRSwDm(uTIfLNK0(str), cJRHomePageItem.mseourl);
            }
            return "";
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final boolean oyaOvpOs(String urlType) {
        Intrinsics.checkNotNullParameter(urlType, "urlType");
        return uTIfLNK0.contains((Object) urlType);
    }

    public final String q1ORKN(String str) {
        if (str == null || TextUtils.isEmpty(str)) {
            return null;
        }
        if (StringsKt.startsWith$default(str, "http://", false, 2, (Object) null) || StringsKt.startsWith$default(str, "https://", false, 2, (Object) null)) {
            return str;
        }
        try {
            String str2 = dUI84;
            if (StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
                String strSubstring = str.substring(StringsKt.indexOf$default((CharSequence) str, str2, 0, false, 6, (Object) null) + str2.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                return strSubstring;
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        return null;
    }

    public final p594te.AAnYcst qLLw0g() {
        return p594te.MY3jR.rjljd6i(CJRJarvisApplication.INSTANCE.aXYSYCVY());
    }

    public final JmXmcSi rJCQt16(Context context, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        sMxPLer(context, deepLinkData);
        zDWsfFRp = deepLinkData;
        return jAM6dcNA(context);
    }

    public final String rjljd6i() {
        return "[\"" + osx7Pl0E + "\"]";
    }

    public final boolean rtsRj(String urlType) {
        Intrinsics.checkNotNullParameter(urlType, "urlType");
        return q1ORKN.containsKey(urlType);
    }

    public final void sMxPLer(Context context, DeepLinkData deepLinkData) {
        HashMap map = new HashMap();
        map.put("event_category", "mall_deeplink_tracking");
        map.put(GAUtil.EVENT, "custom_event");
        String str = qLLw0g;
        map.put("screenName", str);
        map.put("vertical_name", str);
        map.put("event_action", Boolean.valueOf(deepLinkData.getIsInternal()));
        map.put("event_label", deepLinkData.getMFormattedUrl());
        map.put("event_label2", deepLinkData.getMFormattedUrlType());
        map.put("eventName", deepLinkData.getMDeepLinkUrl());
        map.put("name", deepLinkData.getMUrlType());
        net.one97.paytm.gtm.LNd998w.xtDvlagA("custom_event", map, context, 0, false);
    }

    public final Uri uTIfLNK0(String str) {
        try {
            return Uri.parse(str);
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public final String uYRSwDm(Uri uri, String str) {
        return (uri == null || uri.getQueryParameterNames() == null || !uri.getQueryParameterNames().contains("url")) ? str : mTWLV(uri, str);
    }

    public final String yxejkub(Bundle bundle) {
        return bundle != null ? bundle.getString("url") : "";
    }

    public final void zDWsfFRp(DeepLinkData deepLinkData) {
        String mFormattedUrlType = deepLinkData.getMFormattedUrlType();
        net.one97.paytm.deeplink.MY3jR mY3jR = net.one97.paytm.deeplink.MY3jR.eszJ2B0a;
        if (Intrinsics.areEqual(mFormattedUrlType, mY3jR.yxejkub()) || Intrinsics.areEqual(mFormattedUrlType, mY3jR.aXYSYCVY()) || Intrinsics.areEqual(mFormattedUrlType, mY3jR.osx7Pl0E())) {
            HashMap map = new HashMap();
            map.put("event_category", rjljd6i);
            map.put("event_action", zPJpxWz);
            map.put(GAUtil.EVENT, "custom_event");
            String str = qLLw0g;
            map.put("screenName", str);
            map.put("vertical_name", str);
            map.put("event_label", deepLinkData.getMFormattedUrl());
            map.put("event_label2", deepLinkData.getMFormattedUrlType());
            net.one97.paytm.gtm.LNd998w.xtDvlagA("custom_event", map, CJRJarvisApplication.INSTANCE.aXYSYCVY(), 0, false);
        }
    }

    public final String zPJpxWz() {
        try {
            String strMO2eijT = GTMLoader.pGHyP().mO2eijT(oZ7qYn);
            if (TextUtils.isEmpty(strMO2eijT)) {
                return rjljd6i();
            }
            Intrinsics.checkNotNull(strMO2eijT);
            return strMO2eijT;
        } catch (Exception unused) {
            return rjljd6i();
        }
    }
}
