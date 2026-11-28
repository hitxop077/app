package net.one97.paytm.deeplink;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import androidx.compose.ui.graphics.vector.aVy.lOwuPvixBgDWa;
import com.paytm.network.CJRCommonNetworkCall;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.dynamicModule.CommonDynamicLoaderActivity;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.utils.PI2oT3rO;
import net.one97.paytm.utils.Wl27nX2;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class Ctz0A {
    public static final Ctz0A eszJ2B0a = new Ctz0A();

    public final boolean aXYSYCVY(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        return eLbhX59K(deepLinkData, deepLinkData.getMUrlType());
    }

    public final String bsO5Vo(String str) {
        String str2;
        int iIndexOf$default;
        if (StringsKt.contains$default((CharSequence) str, (CharSequence) p497q7.SFMiYa.DEEPLINK_URL_PREFIX, false, 2, (Object) null)) {
            str2 = str;
            iIndexOf$default = StringsKt.indexOf$default((CharSequence) str2, p497q7.SFMiYa.DEEPLINK_URL_PREFIX, 0, false, 6, (Object) null) + 4;
        } else {
            str2 = str;
            iIndexOf$default = -1;
        }
        if (iIndexOf$default == -1 || str2.length() <= iIndexOf$default) {
            return null;
        }
        String strSubstring = str2.substring(iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final JmXmcSi c1pvtY(Context context, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        if (!Mn.MY3jR.zDWsfFRp().zPJpxWz(context, deepLinkData.getMUrlType())) {
            return eImdmIyv(deepLinkData, context);
        }
        String mUrlType = deepLinkData.getMUrlType();
        JSONObject jSONObject = null;
        String strJAM6dcNA = mUrlType != null ? eszJ2B0a.jAM6dcNA(mUrlType) : null;
        String strOsx7Pl0E = Mn.MY3jR.zDWsfFRp().osx7Pl0E(deepLinkData.getMUrlType());
        if (TextUtils.isEmpty(strJAM6dcNA)) {
            Intrinsics.checkNotNull(strOsx7Pl0E);
            strJAM6dcNA = qLLw0g(strOsx7Pl0E);
        }
        String str = strJAM6dcNA;
        if (TextUtils.isEmpty(str)) {
            return eImdmIyv(deepLinkData, context);
        }
        String mUrlType2 = deepLinkData.getMUrlType();
        String strOyaOvpOs = mUrlType2 != null ? eszJ2B0a.oyaOvpOs(mUrlType2, deepLinkData.getMDeepLinkUrl()) : null;
        if (TextUtils.isEmpty(strOyaOvpOs)) {
            strOyaOvpOs = uTIfLNK0(strOsx7Pl0E);
        }
        if (TextUtils.isEmpty(strOyaOvpOs)) {
            return eImdmIyv(deepLinkData, context);
        }
        String mUrlType3 = deepLinkData.getMUrlType();
        if (mUrlType3 != null && StringsKt.contains$default((CharSequence) mUrlType3, (CharSequence) "order_summary", false, 2, (Object) null)) {
            String mDeepLinkUrl = deepLinkData.getMDeepLinkUrl();
            strOyaOvpOs = strOyaOvpOs + "/" + (mDeepLinkUrl != null ? eszJ2B0a.uYRSwDm(mDeepLinkUrl) : null);
        }
        String str2 = strOyaOvpOs;
        String mUrlType4 = deepLinkData.getMUrlType();
        String strRtsRj = mUrlType4 != null ? eszJ2B0a.rtsRj(mUrlType4) : null;
        if (!TextUtils.isEmpty(strRtsRj) && strRtsRj != null) {
            try {
                jSONObject = new JSONObject(strRtsRj);
            } catch (JSONException unused) {
            }
        }
        JSONObject jSONObject2 = jSONObject;
        if (str2 == null) {
            return new JmXmcSi.MY3jR("TravelDeeplinkHandler: h5Url is null");
        }
        egsKh(context, deepLinkData.getMDeepLinkUrl(), str2, str, jSONObject2, false, deepLinkData.getMUrlType());
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }

    public final void ceTXybVl(Context context, String str, String str2, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            return;
        }
        String strSMxPLer = sMxPLer(str, z10);
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("vertical_name", strSMxPLer);
            linkedHashMap.put("screenName", "/travel");
            linkedHashMap.put("event_category", SFConstants.TRAVEL_HOME);
            linkedHashMap.put("user_id", p497q7.Lx1jI.mdZSo(context));
            linkedHashMap.put("event_label", str);
            if (!TextUtils.isEmpty(str2)) {
                linkedHashMap.put("event_action", "travel_h5_deeplink_triggered");
                linkedHashMap.put("event_label2", str2);
                net.one97.paytm.gtm.LNd998w.g6RGH0(linkedHashMap, "custom_event", false, true, false);
                linkedHashMap.remove("event_label2");
            }
            linkedHashMap.put("event_action", "travel_home_loaded");
            net.one97.paytm.gtm.LNd998w.g6RGH0(linkedHashMap, "custom_event", false, true, false);
        } catch (Exception unused) {
        }
    }

    public final void d3penA(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        String mUrlType = deepLinkData.getMUrlType();
        Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
        String queryParameter = mDeepLinkUri != null ? mDeepLinkUri.getQueryParameter("type") : null;
        Uri mDeepLinkUri2 = deepLinkData.getMDeepLinkUri();
        String queryParameter2 = mDeepLinkUri2 != null ? mDeepLinkUri2.getQueryParameter("url") : null;
        String mDeepLinkUrl = deepLinkData.getMDeepLinkUrl();
        deepLinkData.setMUrlType(queryParameter);
        if ((StringsKt.equals(queryParameter, "homepage", true) || StringsKt.equals(queryParameter, "travelcampaign", true) || !fk0tr(queryParameter2)) && (mUrlType == null || queryParameter == null || mDeepLinkUrl == null || (mDeepLinkUrl = StringsKt.replace$default((queryParameter2 = mDeepLinkUrl), mUrlType, queryParameter, false, 4, (Object) null)) != null)) {
            queryParameter2 = mDeepLinkUrl;
        }
        deepLinkData.setMDeepLinkUrl(queryParameter2);
        deepLinkData.setMDeepLinkUri(Uri.parse(queryParameter2).buildUpon().build());
    }

    public final Set dUI84() {
        return SetsKt.hashSetOf(Wl27nX2.oZ7qYn());
    }

    public final JmXmcSi eImdmIyv(DeepLinkData deepLinkData, Context context) {
        String string;
        try {
            String mUrlType = deepLinkData.getMUrlType();
            if (mUrlType != null && StringsKt.equals(mUrlType, "travelhome", true)) {
                d3penA(deepLinkData);
            }
            Intent intentOZ7qYn = oZ7qYn(context, deepLinkData);
            if (intentOZ7qYn == null) {
                return new JmXmcSi.MY3jR("TravelDeeplinkHandler: Deeplink Intent is null");
            }
            if (!(context instanceof Activity)) {
                intentOZ7qYn.addFlags(268435456);
            }
            Bundle mBundle = deepLinkData.getMBundle();
            if (mBundle != null && (string = mBundle.getString("From")) != null) {
                intentOZ7qYn.putExtra("From", string);
            }
            String mUrlType2 = deepLinkData.getMUrlType();
            if (mUrlType2 == null || !StringsKt.equals(mUrlType2, "travelh5", true)) {
                context.startActivity(intentOZ7qYn);
                return JmXmcSi.AAnYcst.eszJ2B0a;
            }
            intentOZ7qYn.putExtra("paytmShowTitleBar", false);
            String mFormattedUrl = deepLinkData.getMFormattedUrl();
            if (mFormattedUrl == null) {
                return new JmXmcSi.MY3jR("TravelDeeplinkHandler: deepLinkData.mFormattedUrl is null");
            }
            UjGBKKw.qLLw0g().n84TFkA9("TRAVEL", "0c2ab9345b5aa5af83c5ba1d3c7fb81886c5ed1b", mFormattedUrl, intentOZ7qYn.getExtras(), deepLinkData.getMDeepLinkUrl(), false, context);
            return JmXmcSi.AAnYcst.eszJ2B0a;
        } catch (Exception e10) {
            return new JmXmcSi.MY3jR("TravelDeeplinkHandler: " + e10.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:182:0x026c  */
    public final boolean eLbhX59K(DeepLinkData deepLinkData, String str) {
        String mDeepLinkUrl = deepLinkData != null ? deepLinkData.getMDeepLinkUrl() : null;
        boolean z10 = false;
        if (str == null || mDeepLinkUrl == null) {
            return false;
        }
        if (StringsKt.equals(str, "order_summary", true)) {
            if (!StringsKt.contains$default((CharSequence) mDeepLinkUrl, (CharSequence) "bus", false, 2, (Object) null)) {
                return false;
            }
            deepLinkData.setMUrlType(p497q7.SFMiYa.URL_TYPE_BUS_ORDER_SUMMARY);
            deepLinkData.setMDeepLinkUrl("paytmmp://bus_order_summary?url=" + mDeepLinkUrl);
            return true;
        }
        if (StringsKt.equals(str, "travel_pass_order_summary", true)) {
            String strYxejkub = yxejkub(deepLinkData);
            if (!TextUtils.isEmpty(strYxejkub)) {
                deepLinkData.setMUrlType("order_summary");
                deepLinkData.setMDeepLinkUrl("paytmmp://order_summary?url=https://cart.paytm.com/v1/myOrders/" + strYxejkub);
            }
            return false;
        }
        if (StringsKt.equals(str, "embed", true)) {
            return false;
        }
        if (StringsKt.equals(str, "external", true)) {
            Bundle mBundle = deepLinkData.getMBundle();
            if (StringsKt.equals$default(mBundle != null ? mBundle.getString("bus_action_new", "") : null, "bus_rating_popup", false, 2, null)) {
                z10 = true;
            }
        }
        switch (str.hashCode()) {
            case -2060452099:
                if (str.equals(p497q7.SFMiYa.URL_TYPE_TRAIN_PNR_SEARCH)) {
                    z10 = true;
                }
                break;
            case -2044543567:
                if (str.equals(p497q7.SFMiYa.URL_TYPE_HOTEL_CITY_SEARCH)) {
                    z10 = true;
                }
                break;
            case -1871399148:
                if (str.equals(p497q7.SFMiYa.URL_TYPE_TRAIN)) {
                    z10 = true;
                }
                break;
            case -1812274106:
                if (str.equals("travel-webview")) {
                    z10 = true;
                }
                break;
            case -1805176726:
                if (str.equals("hotel_order_summary")) {
                    z10 = true;
                }
                break;
            case -1565513625:
                if (str.equals(p497q7.SFMiYa.URL_TYPE_BUSTICKETS)) {
                    z10 = true;
                }
                break;
            case -1493609548:
                if (str.equals("travel_metro")) {
                    z10 = true;
                }
                break;
            case -1373988810:
                if (str.equals(p497q7.SFMiYa.URL_TYPE_BUS_ORDER_SUMMARY)) {
                    z10 = true;
                }
                break;
            case -1358469176:
                if (str.equals("flightreview")) {
                    z10 = true;
                }
                break;
            case -1298080900:
                if (str.equals(p497q7.SFMiYa.URL_TYPE_FLIGHTTICKET)) {
                    z10 = true;
                }
                break;
            case -1041992399:
                if (str.equals("traveloffers")) {
                    z10 = true;
                }
                break;
            case -1015267906:
                if (str.equals(p497q7.SFMiYa.URL_TYPE_TRAIN_ORDER_SUMMARY)) {
                    z10 = true;
                }
                break;
            case -945926115:
                if (str.equals(p497q7.SFMiYa.URL_TYPE_BUS_RATING_GIVEN)) {
                    z10 = true;
                }
                break;
            case -881784436:
                if (str.equals(p497q7.SFMiYa.URL_TYPE_BUSTICKET)) {
                    z10 = true;
                }
                break;
            case -734236047:
                if (str.equals(lOwuPvixBgDWa.SDaUoebxIuzkwt)) {
                    z10 = true;
                }
                break;
            case -720274906:
                if (str.equals(p497q7.SFMiYa.URL_TYPE_FLIGHT_ORDER_SUMMARY)) {
                    z10 = true;
                }
                break;
            case -689634712:
                if (str.equals("hotel-listings")) {
                    z10 = true;
                }
                break;
            case -686394211:
                if (str.equals(p497q7.SFMiYa.URL_TYPE_TRAIN_NEW_ORDER_SUMMARY)) {
                    z10 = true;
                }
                break;
            case -637724340:
                if (str.equals("travel_pass_order_summary")) {
                    z10 = true;
                }
                break;
            case -507287662:
                if (str.equals("train-resume")) {
                    z10 = true;
                }
                break;
            case -507210051:
                if (str.equals(p497q7.SFMiYa.URL_TYPE_TRAIN_REVIEW_ITINERARY)) {
                    z10 = true;
                }
                break;
            case -479197939:
                if (str.equals("train-search")) {
                    z10 = true;
                }
                break;
            case -416630464:
                if (str.equals(p497q7.SFMiYa.URL_TYPE_HOTELS)) {
                    z10 = true;
                }
                break;
            case -312570305:
                if (str.equals("travelmetro")) {
                    z10 = true;
                }
                break;
            case -203983034:
                if (str.equals(p497q7.SFMiYa.URL_TYPE_TRAIN_LIVE_TRACK_HOME)) {
                    z10 = true;
                }
                break;
            case -141964386:
                if (str.equals(p497q7.SFMiYa.URL_TRAVEL_PREFERENCES)) {
                    z10 = true;
                }
                break;
            case -91543357:
                if (str.equals("bus_review_itinerary")) {
                    z10 = true;
                }
                break;
            case 1295914:
                if (str.equals("travelcampaign")) {
                    z10 = true;
                }
                break;
            case 53278217:
                if (str.equals("prioritycheckin")) {
                    z10 = true;
                }
                break;
            case 134087061:
                if (str.equals(p497q7.SFMiYa.URL_TYPE_BUS_SEARCH)) {
                    z10 = true;
                }
                break;
            case 167023366:
                if (str.equals(p497q7.SFMiYa.URL_TYPE_TRAIN_LIVE_TRACK)) {
                    z10 = true;
                }
                break;
            case 176324410:
                if (str.equals(p497q7.SFMiYa.URL_TYPE_TRAIN_TRAVELLER)) {
                    z10 = true;
                }
                break;
            case 421090708:
                if (str.equals("train-booking")) {
                    z10 = true;
                }
                break;
            case 530961629:
                if (str.equals(p497q7.SFMiYa.URL_TYPE_TRAIN_SEARCH_RESULT)) {
                    z10 = true;
                }
                break;
            case 616230109:
                if (str.equals("hotel-results")) {
                    z10 = true;
                }
                break;
            case 670141312:
                if (str.equals(p497q7.SFMiYa.URL_TRAVEL_MY_BOOKINGS)) {
                    z10 = true;
                }
                break;
            case 682504539:
                if (str.equals(p497q7.SFMiYa.URL_TRAVEL_HELP)) {
                    z10 = true;
                }
                break;
            case 682514169:
                if (str.equals("travelhome")) {
                    z10 = true;
                }
                break;
            case 692295555:
                if (str.equals("bus_details")) {
                    z10 = true;
                }
                break;
            case 903206127:
                if (str.equals(p497q7.SFMiYa.URL_TYPE_TRAIN_PNR_STATUS)) {
                    z10 = true;
                }
                break;
            case 1076405033:
                if (str.equals(p497q7.SFMiYa.URL_TYPE_HOTEL_DETAILS)) {
                    z10 = true;
                }
                break;
            case 1110890795:
                if (str.equals("bus_live_tracking")) {
                    z10 = true;
                }
                break;
            case 1176719504:
                if (str.equals("trainticketv2")) {
                    z10 = true;
                }
                break;
            case 1287859559:
                if (str.equals("travelh5")) {
                    z10 = true;
                }
                break;
            case 1332963589:
                if (str.equals("refer-earn")) {
                    z10 = true;
                }
                break;
            case 1824142565:
                if (str.equals(p497q7.SFMiYa.BUS_REVIEW_RATING)) {
                    z10 = true;
                }
                break;
            case 2007371289:
                if (str.equals("train_irctc_payment")) {
                    z10 = true;
                }
                break;
            case 2128330677:
                if (str.equals("internationalflights")) {
                    z10 = true;
                }
                break;
        }
        if (!z10) {
            try {
                String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("travel_dynamic_deeplinks_v2", "");
                if (!TextUtils.isEmpty(strKHUok5hr) && !TextUtils.isEmpty(str)) {
                    Iterator<String> itKeys = new JSONObject(strKHUok5hr).keys();
                    while (itKeys.hasNext()) {
                        if (StringsKt.equals(itKeys.next(), str, true)) {
                            return true;
                        }
                    }
                }
            } catch (Exception e10) {
                e10.getMessage();
                Ac.HicDZW.zDWsfFRp(e10);
            }
        }
        return z10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    public final boolean eTQUrp(String str) {
        boolean z10;
        if (!TextUtils.isEmpty(str) && str != null) {
            switch (str) {
                case "hotel-city-search":
                case "hotel_order_summary":
                case "hotel_order_summary_v2":
                case "hotel-listings":
                case "hotel-booking":
                case "hotel-results":
                case "hotel-details":
                    z10 = true;
                    break;
                default:
                    z10 = false;
                    break;
            }
        } else {
            z10 = false;
        }
        if (z10) {
            return z10;
        }
        String lowerCase = "HOTELS".toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return zDWsfFRp(lowerCase, str, "vertical_deeplink");
    }

    public final void egsKh(Context context, String str, String str2, String str3, JSONObject jSONObject, boolean z10, String str4) {
        String strBsO5Vo;
        String str5;
        JSONObject jSONObject2;
        String str6;
        String strEncodeToString = str;
        String H5Url = str2;
        String str7 = "";
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(H5Url, "H5Url");
        if (strEncodeToString != null) {
            try {
                if (strEncodeToString.length() != 0) {
                    if (!Uri.parse(strEncodeToString).getQueryParameterNames().contains("isAppLink") || (strBsO5Vo = bsO5Vo(strEncodeToString)) == null) {
                        strBsO5Vo = strEncodeToString;
                    }
                    byte[] bytes = strBsO5Vo.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    strEncodeToString = Base64.encodeToString(bytes, 2);
                }
            } catch (Exception unused) {
                return;
            }
        }
        String strOsx7Pl0E = Mn.MY3jR.zDWsfFRp().osx7Pl0E(str4);
        try {
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr(strOsx7Pl0E + "H5UserSegmentedValues", "");
            if (strKHUok5hr == null) {
                strKHUok5hr = "";
            }
            if (TextUtils.isEmpty(strKHUok5hr)) {
                str5 = str3;
            } else {
                str5 = str3;
                try {
                    Pair pairMTWLV = mTWLV(context, p497q7.Lx1jI.mdZSo(context), strKHUok5hr, new Pair(H5Url, str5));
                    if (TextUtils.isEmpty((CharSequence) pairMTWLV.getFirst())) {
                        str6 = H5Url;
                    } else {
                        str6 = (String) pairMTWLV.getFirst();
                        if (str6 == null) {
                            str6 = "";
                        }
                    }
                    try {
                        if (!TextUtils.isEmpty((CharSequence) pairMTWLV.getSecond())) {
                            String str8 = (String) pairMTWLV.getSecond();
                            if (str8 == null) {
                                str8 = "";
                            }
                            str5 = str8;
                        }
                    } catch (Exception unused2) {
                    }
                    H5Url = str6;
                } catch (Exception unused3) {
                }
            }
        } catch (Exception unused4) {
        }
        if (jSONObject == null) {
            jSONObject2 = new JSONObject();
            jSONObject2.put("pullRefresh", false);
            jSONObject2.put("showTitleBar", false);
            jSONObject2.put("canPullDown", false);
        } else {
            jSONObject2 = jSONObject;
        }
        URL url = new URL(H5Url);
        String str9 = url.getProtocol() + "://" + url.getHost();
        String path = url.getPath();
        if (GTMLoader.pGHyP().mK94T("is" + strOsx7Pl0E + "H5beta", false)) {
            String strMO2eijT = GTMLoader.pGHyP().mO2eijT(strOsx7Pl0E + "AidBeta");
            if (TextUtils.isEmpty(strMO2eijT)) {
                strMO2eijT = q1ORKN(strOsx7Pl0E);
            }
            str5 = strMO2eijT;
            String strKHUok5hr2 = GTMLoader.pGHyP().kHUok5hr(strOsx7Pl0E + "H5PathBeta", "");
            if (strKHUok5hr2 != null) {
                str7 = strKHUok5hr2;
            }
            str9 = TextUtils.isEmpty(str7) ? "https://beta.paytm.com" : str7;
            if (StringsKt.equals$default(str4, "internationalflights", false, 2, null)) {
                str9 = str9 + "?isIntl=true";
            }
        }
        JSONObject jSONObject3 = new JSONObject();
        String str10 = "?";
        String query = url.getQuery();
        if (query != null && query.length() != 0) {
            str10 = "?" + url.getQuery() + "&";
        }
        jSONObject3.put("params", str10 + "shouldReturnToPaytmHome=" + z10 + "&url=" + strEncodeToString);
        jSONObject3.put("path", path);
        jSONObject3.put("sparams", jSONObject2);
        String string = jSONObject3.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        byte[] bytes2 = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        String strEncodeToString2 = Base64.encodeToString(bytes2, 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString2, "encodeToString(...)");
        String str11 = "paytmmp://mini-app?aId=" + ((Object) str5) + "&data=" + strEncodeToString2 + "&url=" + str9;
        Gyx10a.MY3jR.qLLw0g(Gyx10a.eszJ2B0a, context, str11, null, null, 8, null);
        ceTXybVl(context, str4, str11, true);
        Mn.MY3jR.zDWsfFRp().uYRSwDm(context, "TRAVEL_H5", PI2oT3rO.RFQ3AA8.DeepLinkLog.stringValue, str11);
    }

    public final Bundle eszJ2B0a(Context context, Bundle bundle) {
        String string = bundle != null ? bundle.getString("description_message", "") : null;
        String string2 = bundle != null ? bundle.getString("title_message", "") : null;
        String string3 = bundle != null ? bundle.getString("url", "") : null;
        String string4 = bundle != null ? bundle.getString("rating_url", "") : null;
        String string5 = bundle != null ? bundle.getString(p497q7.SFMiYa.KEY_SECRET, "") : null;
        String string6 = bundle != null ? bundle.getString("order_id", "") : null;
        String string7 = bundle != null ? bundle.getString("channel", "") : null;
        Bundle bundle2 = new Bundle();
        bundle2.putString(p497q7.SFMiYa.UTILITY_KEY_DESCRIPTION, string);
        bundle2.putString("contentTitle", string2);
        bundle2.putString("ratingUrl", string4);
        bundle2.putString(p497q7.SFMiYa.EXTRA_INTENT_SECRET_KEY, string5);
        bundle2.putString(p497q7.SFMiYa.EXTRA_INTENT_ORDER_ID, string6);
        bundle2.putString("channel", string7);
        bundle2.putString("url", string3);
        return bundle2;
    }

    public final boolean fk0tr(String str) {
        if (str != null) {
            return StringsKt.startsWith(str, "paytmmp://", true);
        }
        return false;
    }

    public final boolean gA0EO(String str) {
        return StringsKt.contains$default((CharSequence) str, (CharSequence) "isfromorderhistory=0", false, 2, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:73:0x01b0  */
    public final CJRHomePageItem ivfTYNl(Context context, DeepLinkData deepLinkData) {
        boolean z10;
        CJRHomePageItem cJRHomePageItem = new CJRHomePageItem();
        if ((deepLinkData != null ? deepLinkData.getMDeepLinkUrl() : null) != null && deepLinkData.getUrlType() != null) {
            String mDeepLinkUrl = deepLinkData.getMDeepLinkUrl();
            if (mDeepLinkUrl != null && StringsKt.startsWith$default(mDeepLinkUrl, "http", false, 2, (Object) null)) {
                CJRHomePageItem cJRHomePageItemIvfTYNl = net.one97.paytm.utils.XbU7b.ivfTYNl(context, deepLinkData.getMDeepLinkUrl());
                Intrinsics.checkNotNullExpressionValue(cJRHomePageItemIvfTYNl, "handleDeepLinking(...)");
                return cJRHomePageItemIvfTYNl;
            }
            String mDeepLinkUrl2 = deepLinkData.getMDeepLinkUrl();
            String urlType = deepLinkData.getUrlType();
            if (urlType != null && StringsKt.contains$default((CharSequence) urlType, (CharSequence) p497q7.SFMiYa.PAYTM_COM, false, 2, (Object) null)) {
                int iIndexOf$default = mDeepLinkUrl2 != null ? StringsKt.indexOf$default((CharSequence) mDeepLinkUrl2, p497q7.SFMiYa.PAYTM_COM, 0, false, 6, (Object) null) : -1;
                int iIndexOf$default2 = mDeepLinkUrl2 != null ? StringsKt.indexOf$default((CharSequence) mDeepLinkUrl2, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, 0, false, 6, (Object) null) : -1;
                if (iIndexOf$default != -1) {
                    if (mDeepLinkUrl2 != null) {
                        urlType = mDeepLinkUrl2.substring(iIndexOf$default + 10, iIndexOf$default2);
                        Intrinsics.checkNotNullExpressionValue(urlType, "substring(...)");
                    } else {
                        urlType = null;
                    }
                }
            }
            if (!TextUtils.isEmpty(mDeepLinkUrl2) && mDeepLinkUrl2 != null && StringsKt.contains$default((CharSequence) mDeepLinkUrl2, (CharSequence) "$", false, 2, (Object) null)) {
                mDeepLinkUrl2 = new Regex("\\$").replace(mDeepLinkUrl2, "&");
            }
            if (!TextUtils.isEmpty(mDeepLinkUrl2)) {
                cJRHomePageItem.setUrl(mDeepLinkUrl2);
            }
            Uri uri = Uri.parse(mDeepLinkUrl2);
            cJRHomePageItem.setUrlType(urlType);
            cJRHomePageItem.setPushUtmSource(uri.getQueryParameter("utm_source"));
            if (!TextUtils.isEmpty(mDeepLinkUrl2) && uri.getQueryParameterNames() != null) {
                if (!TextUtils.isEmpty(mDeepLinkUrl2) && mDeepLinkUrl2 != null && StringsKt.contains$default((CharSequence) mDeepLinkUrl2, (CharSequence) "&", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) mDeepLinkUrl2, (CharSequence) "?", false, 2, (Object) null)) {
                    mDeepLinkUrl2 = new Regex("&").replaceFirst(mDeepLinkUrl2, "?");
                }
                if (!TextUtils.isEmpty(mDeepLinkUrl2) && mDeepLinkUrl2 != null && !StringsKt.contains$default((CharSequence) mDeepLinkUrl2, (CharSequence) "versionidentifier", false, 2, (Object) null) && !TextUtils.isEmpty(urlType) && !StringsKt.equals(urlType, p497q7.SFMiYa.URL_TYPE_TRAIN_ORDER_SUMMARY, true)) {
                    if (StringsKt.contains$default((CharSequence) mDeepLinkUrl2, (CharSequence) "?", false, 2, (Object) null)) {
                        mDeepLinkUrl2 = mDeepLinkUrl2 + "&versionidentifier=1";
                    } else {
                        mDeepLinkUrl2 = mDeepLinkUrl2 + "?versionidentifier=1";
                    }
                }
                cJRHomePageItem.setUrl(mDeepLinkUrl2);
            }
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
            String queryParameter = uri.getQueryParameter("showpopup");
            if (!TextUtils.isEmpty(queryParameter)) {
                z10 = queryParameter != null ? StringsKt.equals(queryParameter, "true", true) : false;
            }
            cJRHomePageItem.setPushShowPopup(z10);
            cJRHomePageItem.setPushCheckInDate(uri.getQueryParameter(p497q7.SFMiYa.PUSH_CHECK_IN_DATE));
            cJRHomePageItem.setPushCheckOutDate(uri.getQueryParameter(p497q7.SFMiYa.PUSH_CHECK_OUT_DATE));
            cJRHomePageItem.setPushCity(uri.getQueryParameter("city"));
            cJRHomePageItem.setPushCityValue(uri.getQueryParameter(p497q7.SFMiYa.PUSH_CITY_VALUE));
            cJRHomePageItem.setPushRoomDetailsJson(uri.getQueryParameter(p497q7.SFMiYa.PUSH_ROOMS_DETAILS));
            cJRHomePageItem.setQueryString(uri.getQueryParameter(p497q7.SFMiYa.PUSH_QUERY_STRING));
            cJRHomePageItem.setQrid(uri.getQueryParameter(p497q7.SFMiYa.PUSH_QRID));
            cJRHomePageItem.setPushHotelName(uri.getQueryParameter(p497q7.SFMiYa.PUSH_HOTEL_NAME));
            cJRHomePageItem.setPushHotelId(uri.getQueryParameter(p497q7.SFMiYa.PUSH_HOTEL_ID));
            cJRHomePageItem.setPushHotelExtras(uri.getQueryParameter(p497q7.SFMiYa.PUSH_HOTEL_EXTRAS));
            cJRHomePageItem.setPushHotelFinalPriceWithTax(uri.getQueryParameter(p497q7.SFMiYa.PUSH_HOTEL_FINAL_PRICE_WITH_TAX));
            cJRHomePageItem.setPushSourceCityName(uri.getQueryParameter("source_city_name"));
            cJRHomePageItem.setPushSourceCityShortName(uri.getQueryParameter(p497q7.SFMiYa.PUSH_SOURCE_CITY_SHORT_NAME));
            cJRHomePageItem.setPushDestinationCityName(uri.getQueryParameter("destination_city_name"));
            cJRHomePageItem.setPushDestinationCityShortName(uri.getQueryParameter(p497q7.SFMiYa.PUSH_DESTINATION_CITY_SHORT_NAME));
            cJRHomePageItem.setPushDate(uri.getQueryParameter("date"));
            cJRHomePageItem.setPushPassengerCount(uri.getQueryParameter(p497q7.SFMiYa.PUSH_PASSENGER_COUNT));
            cJRHomePageItem.setPushRechargeNumber(uri.getQueryParameter("recharge_number"));
            cJRHomePageItem.setPushRechargeAmount(uri.getQueryParameter("price"));
            cJRHomePageItem.setPushRechargePromo(uri.getQueryParameter(p497q7.SFMiYa.PUSH_RECHARGE_PROMO));
            cJRHomePageItem.setPushRechargeRoaming(uri.getQueryParameter(p497q7.SFMiYa.ROAMING_ENABLED));
            cJRHomePageItem.setPushType(uri.getQueryParameter("type"));
            cJRHomePageItem.setPushCode(uri.getQueryParameter("code"));
            cJRHomePageItem.setPushFlightClass(uri.getQueryParameter(p497q7.SFMiYa.PUSH_FLIGHT_CLASS));
            cJRHomePageItem.setPushFlightTripType(uri.getQueryParameter("flight_trip_type"));
            cJRHomePageItem.setPushFlightDepartDate(uri.getQueryParameter(p497q7.SFMiYa.PUSH_FLIGHT_DEPART_DATE));
            cJRHomePageItem.setPushFlightReturnDate(uri.getQueryParameter(p497q7.SFMiYa.PUSH_FLIGHT_RETURN_DATE));
            cJRHomePageItem.setTrainSourceCityCode(uri.getQueryParameter("source"));
            cJRHomePageItem.setTrainDestinationCityCode(uri.getQueryParameter("destination"));
            cJRHomePageItem.setTrainDepartureDate(uri.getQueryParameter("departureDate"));
            cJRHomePageItem.setTrainSourceCityName(uri.getQueryParameter("source_name"));
            cJRHomePageItem.setTrainDestinationCityName(uri.getQueryParameter("destination_name"));
            cJRHomePageItem.setTrainRoundTrip((uri.getQueryParameter("is_round_trip") != null ? Boolean.valueOf(uri.getQueryParameter("is_round_trip")) : Boolean.FALSE).booleanValue());
            cJRHomePageItem.setOrigin("deeplinking");
            cJRHomePageItem.setmFlightReferral(uri.getQueryParameter("referral"));
        }
        return cJRHomePageItem;
    }

    public final String jAM6dcNA(String urlType) {
        Intrinsics.checkNotNullParameter(urlType, "urlType");
        String strOsx7Pl0E = Mn.MY3jR.zDWsfFRp().osx7Pl0E(urlType);
        Intrinsics.checkNotNullExpressionValue(strOsx7Pl0E, "getRequiredUrlType(...)");
        return GTMLoader.pGHyP().mO2eijT(strOsx7Pl0E + "Aid");
    }

    public final boolean jdF33N(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        boolean z10 = true;
        if (!StringsKt.equals("hotel_order_summary", deepLinkData.getUrlType(), true) && !StringsKt.equals("bus_live_tracking", deepLinkData.getUrlType(), true)) {
            z10 = false;
        }
        return !z10 ? zDWsfFRp(null, deepLinkData.getUrlType(), "login_required") : z10;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    public final boolean mK94T(String str) {
        boolean z10;
        if (TextUtils.isEmpty(str)) {
            z10 = false;
        } else {
            z10 = true;
            if (!StringsKt.equals(str, p497q7.SFMiYa.URL_TYPE_BUSTICKET, true) && !StringsKt.equals(str, p497q7.SFMiYa.URL_TYPE_BUS_SEARCH, true) && !StringsKt.equals(str, p497q7.SFMiYa.URL_TYPE_BUSTICKETS, true) && !StringsKt.equals(str, p497q7.SFMiYa.URL_TYPE_BUS_ORDER_SUMMARY, true) && !StringsKt.equals(str, p497q7.SFMiYa.URL_TYPE_BUS_RATING_GIVEN, true) && !StringsKt.equals(str, "bus_live_tracking", true)) {
                z10 = false;
            }
        }
        if (z10) {
            return z10;
        }
        String lowerCase = "BUS".toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return zDWsfFRp(lowerCase, str, "vertical_deeplink");
    }

    public final Pair mTWLV(Context context, String str, String str2, Pair pair) {
        String strTakeLast;
        Integer intOrNull;
        try {
            JSONObject jSONObject = new JSONObject(str2);
            C6.AAnYcst aAnYcstOsx7Pl0E = C6.AAnYcst.aXYSYCVY.osx7Pl0E(context, CJRCommonNetworkCall.VerticalId.TRAVEL_HOME);
            if (TextUtils.isEmpty(str)) {
                if (aAnYcstOsx7Pl0E.dUI84("user_id_last_two_digits", false)) {
                    return n84TFkA9(jSONObject, pair, C6.AAnYcst.jAM6dcNA(aAnYcstOsx7Pl0E, "user_id_last_two_digits", 0, false, 4, null));
                }
                return pair;
            }
            int iIntValue = (str == null || (strTakeLast = StringsKt.takeLast(str, 2)) == null || (intOrNull = StringsKt.toIntOrNull(strTakeLast)) == null) ? 0 : intOrNull.intValue();
            aAnYcstOsx7Pl0E.eTQUrp("user_id_last_two_digits", iIntValue, false);
            return n84TFkA9(jSONObject, pair, iIntValue);
        } catch (Exception unused) {
        }
    }

    public final Pair n84TFkA9(JSONObject jSONObject, Pair pair, int i10) throws JSONException {
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (StringsKt.contains$default((CharSequence) next, (CharSequence) Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, false, 2, (Object) null)) {
                List listSplit$default = StringsKt.split$default((CharSequence) next, new String[]{Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER}, false, 0, 6, (Object) null);
                if (listSplit$default.size() == 2) {
                    int i11 = Integer.parseInt((String) listSplit$default.get(0));
                    int i12 = Integer.parseInt((String) listSplit$default.get(1));
                    if (i11 <= i10 && i10 < i12) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                        String strOptString = jSONObject2.optString("path", (String) pair.getFirst());
                        String str = (String) pair.getSecond();
                        if (str == null) {
                            str = "";
                        }
                        return new Pair(strOptString, jSONObject2.optString("aid", str));
                    }
                } else {
                    continue;
                }
            }
        }
        return pair;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0010  */
    public final boolean nyeBEo(String str) {
        boolean z10;
        if (!TextUtils.isEmpty(str)) {
            z10 = StringsKt.equals(str, p497q7.SFMiYa.URL_TYPE_FLIGHTTICKET, true);
        }
        if (z10) {
            return z10;
        }
        String lowerCase = "FLIGHT".toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return zDWsfFRp(lowerCase, str, "vertical_deeplink");
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0036  */
    public final Intent oZ7qYn(Context context, DeepLinkData deepLinkData) {
        Bundle bundleEszJ2B0a;
        String urlType = deepLinkData.getUrlType();
        if (StringsKt.equals(urlType, "external", true)) {
            Bundle mBundle = deepLinkData.getMBundle();
            if (StringsKt.equals$default(mBundle != null ? mBundle.getString("bus_action_new", "") : null, "bus_rating_popup", false, 2, null)) {
                bundleEszJ2B0a = eszJ2B0a(context, deepLinkData.getMBundle());
                urlType = p497q7.SFMiYa.BUS_REVIEW_RATING;
            } else {
                bundleEszJ2B0a = null;
            }
        } else {
            bundleEszJ2B0a = null;
        }
        Map mapOsx7Pl0E = osx7Pl0E();
        YcaGN ycaGN = mapOsx7Pl0E.containsKey(urlType) ? (YcaGN) mapOsx7Pl0E.get(urlType) : null;
        if (ycaGN != null) {
            Intent intentZPJpxWz = zPJpxWz(context, ycaGN, deepLinkData, null);
            if (intentZPJpxWz == null) {
                return null;
            }
            if (bundleEszJ2B0a != null) {
                intentZPJpxWz.putExtras(bundleEszJ2B0a);
            }
            return intentZPJpxWz;
        }
        if (!net.one97.paytm.dynamicModule.RFQ3AA8.jAM6dcNA().bsO5Vo("flight_dynamic")) {
            return null;
        }
        CJRHomePageItem cJRHomePageItemIvfTYNl = ivfTYNl(context, deepLinkData);
        Intent intent = new Intent(context, Class.forName("com.travel.travels.activity.AJRTravelsHomeActivity"));
        intent.putExtra("EXTRA_DEEP_LINK_DATA", deepLinkData);
        intent.putExtra("extra_home_data", cJRHomePageItemIvfTYNl);
        if (cJRHomePageItemIvfTYNl.getOrigin() != null) {
            intent.putExtra("origin", cJRHomePageItemIvfTYNl.getOrigin());
        }
        return intent;
    }

    public final Map osx7Pl0E() {
        HashMap map = new HashMap();
        map.put("train_irctc_payment", new YcaGN(Wl27nX2.ivfTYNl(), "travel_independent"));
        map.put("travel-webview", new YcaGN(Wl27nX2.oZ7qYn(), "travel_independent"));
        map.put("travelcampaign", new YcaGN(Wl27nX2.zPJpxWz(), "flight_dynamic"));
        map.put("travelhome", new YcaGN(Wl27nX2.zPJpxWz(), "flight_dynamic"));
        map.put("travelh5", new YcaGN(Wl27nX2.zPJpxWz(), "flight_dynamic"));
        map.put(p497q7.SFMiYa.URL_TRAVEL_HELP, new YcaGN(Wl27nX2.zPJpxWz(), "flight_dynamic"));
        return map;
    }

    public final String oyaOvpOs(String urlType, String str) {
        Intrinsics.checkNotNullParameter(urlType, "urlType");
        String strOsx7Pl0E = Mn.MY3jR.zDWsfFRp().osx7Pl0E(urlType);
        Intrinsics.checkNotNullExpressionValue(strOsx7Pl0E, "getRequiredUrlType(...)");
        if (StringsKt.contains$default((CharSequence) urlType, (CharSequence) "order_summary", false, 2, (Object) null)) {
            if (str == null || str.length() == 0 || !gA0EO(str)) {
                return GTMLoader.pGHyP().mO2eijT(strOsx7Pl0E + "ohH5Path");
            }
            return GTMLoader.pGHyP().mO2eijT(strOsx7Pl0E + "osH5Path");
        }
        String strMO2eijT = GTMLoader.pGHyP().mO2eijT(urlType + "H5Path");
        if (strMO2eijT != null && strMO2eijT.length() != 0) {
            return strMO2eijT;
        }
        return GTMLoader.pGHyP().mO2eijT(strOsx7Pl0E + "H5Path");
    }

    public final String q1ORKN(String str) {
        if (str == null) {
            return "";
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -1871399148) {
            return !str.equals(p497q7.SFMiYa.URL_TYPE_TRAIN) ? "" : "be053382a3c74ab2a7c5510f12da2348";
        }
        if (iHashCode != -1298080900) {
            return (iHashCode == -881784436 && str.equals(p497q7.SFMiYa.URL_TYPE_BUSTICKET)) ? "5a984a88ee4e4a928c697a9077d8ec63" : "";
        }
        return !str.equals(p497q7.SFMiYa.URL_TYPE_FLIGHTTICKET) ? "" : "8de9c30a7f31452e8934e2711bc39228";
    }

    public final String qLLw0g(String str) {
        switch (str.hashCode()) {
            case -1871399148:
                return !str.equals(p497q7.SFMiYa.URL_TYPE_TRAIN) ? "" : "9c096b8805524f86864512dffc110aef";
            case -1298080900:
                return !str.equals(p497q7.SFMiYa.URL_TYPE_FLIGHTTICKET) ? "" : "f072a9b15687410eba618f7fa23579bc";
            case -881784436:
                return !str.equals(p497q7.SFMiYa.URL_TYPE_BUSTICKET) ? "" : "42f6d9150143423f961c748a20010e7a";
            case -416630464:
                return !str.equals(p497q7.SFMiYa.URL_TYPE_HOTELS) ? "" : "c5bedbd2200f53aa3130252e283fd33895ff564c";
            default:
                return "";
        }
    }

    public final JSONObject rJCQt16(String str) {
        String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("travel_dynamic_deeplinks_v2", "");
        if (TextUtils.isEmpty(strKHUok5hr) || TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(strKHUok5hr);
        if (jSONObject.has(str)) {
            return jSONObject.optJSONObject(str);
        }
        return null;
    }

    public final Intent rjljd6i(Context context, YcaGN moduleActivityInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(moduleActivityInfo, "moduleActivityInfo");
        if (net.one97.paytm.dynamicModule.RFQ3AA8.jAM6dcNA().bsO5Vo(moduleActivityInfo.aXYSYCVY())) {
            return new Intent(context, Class.forName(moduleActivityInfo.eszJ2B0a()));
        }
        Intent intent = new Intent(context, (Class<?>) CommonDynamicLoaderActivity.class);
        intent.putExtra(CommonDynamicLoaderActivity.fdmP9GD, moduleActivityInfo.eszJ2B0a());
        intent.putExtra(CommonDynamicLoaderActivity.vskcqLTQ, moduleActivityInfo.aXYSYCVY());
        return intent;
    }

    public final String rtsRj(String urlType) {
        Intrinsics.checkNotNullParameter(urlType, "urlType");
        String strOsx7Pl0E = Mn.MY3jR.zDWsfFRp().osx7Pl0E(urlType);
        Intrinsics.checkNotNullExpressionValue(strOsx7Pl0E, "getRequiredUrlType(...)");
        return GTMLoader.pGHyP().mO2eijT(strOsx7Pl0E + "H5Sparam");
    }

    public final String sMxPLer(String str, boolean z10) {
        if (nyeBEo(str)) {
            return z10 ? "FLIGHT_H5" : "FLIGHT";
        }
        if (mK94T(str)) {
            return z10 ? "BUS_H5" : "BUS";
        }
        if (z3luKc(str)) {
            return z10 ? "TRAINS_H5" : "TRAIN";
        }
        if (wtGiK9b(str)) {
            return z10 ? "HOTELS_H5" : "HOTELS";
        }
        return z10 ? "travelh5" : "travelhome";
    }

    public final String uTIfLNK0(String str) {
        if (str == null) {
            return "";
        }
        switch (str.hashCode()) {
            case -1871399148:
                return !str.equals(p497q7.SFMiYa.URL_TYPE_TRAIN) ? "" : "https://tickets.paytm.com?isH5=true&isNew=true";
            case -1298080900:
                return !str.equals(p497q7.SFMiYa.URL_TYPE_FLIGHTTICKET) ? "" : "https://tickets.paytm.com/flights?cacheRefresh=true";
            case -881784436:
                return !str.equals(p497q7.SFMiYa.URL_TYPE_BUSTICKET) ? "" : "https://paytm.com?isBusH5=true";
            case -416630464:
                return !str.equals(p497q7.SFMiYa.URL_TYPE_HOTELS) ? "" : "https://paytm.com?aid=1316110";
            default:
                return "";
        }
    }

    public final String uYRSwDm(String str) {
        String lastPathSegment;
        if (!StringsKt.contains$default((CharSequence) str, (CharSequence) "myOrders/", false, 2, (Object) null)) {
            if (StringsKt.contains$default((CharSequence) str, (CharSequence) "orderid", false, 2, (Object) null)) {
                String queryParameter = Uri.parse(str).getQueryParameter("orderid");
                return queryParameter == null ? "" : queryParameter;
            }
            String queryParameter2 = Uri.parse(str).getQueryParameter("url");
            return (queryParameter2 == null || (lastPathSegment = Uri.parse(queryParameter2).getLastPathSegment()) == null) ? "" : lastPathSegment;
        }
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"myOrders/"}, false, 0, 6, (Object) null);
        if (listSplit$default.size() < 2) {
            return "";
        }
        String str2 = (String) listSplit$default.get(1);
        if (!StringsKt.contains$default((CharSequence) str2, (CharSequence) "&", false, 2, (Object) null)) {
            return str2;
        }
        String strSubstring = str2.substring(0, StringsKt.indexOf$default((CharSequence) str2, "&", 0, false, 6, (Object) null));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final boolean wtGiK9b(String str) {
        return eTQUrp(str);
    }

    public final String yxejkub(DeepLinkData deepLinkData) {
        Uri uriBuild = Uri.parse(deepLinkData != null ? deepLinkData.getMDeepLinkUrl() : null).buildUpon().build();
        Set<String> queryParameterNames = uriBuild.getQueryParameterNames();
        String strValueOf = "";
        for (String str : queryParameterNames) {
            for (String str2 : queryParameterNames) {
                String queryParameter = uriBuild.getQueryParameter(str2);
                if (StringsKt.equals(str2, "order_id", true)) {
                    strValueOf = String.valueOf(queryParameter);
                }
            }
        }
        return strValueOf;
    }

    public final boolean z3luKc(String str) {
        boolean z10 = true;
        if ((TextUtils.isEmpty(str) || (!StringsKt.equals(str, p497q7.SFMiYa.URL_TYPE_TRAIN_SEARCH_RESULT, true) && !StringsKt.equals(str, p497q7.SFMiYa.URL_TYPE_TRAIN_TRAVELLER, true) && !StringsKt.equals(str, p497q7.SFMiYa.URL_TYPE_TRAIN_REVIEW_ITINERARY, true) && !StringsKt.equals(str, p497q7.SFMiYa.URL_TYPE_TRAIN_LIVE_TRACK, true) && !StringsKt.equals(str, p497q7.SFMiYa.URL_TYPE_TRAIN_LIVE_TRACK_HOME, true) && !StringsKt.equals(str, p497q7.SFMiYa.URL_TYPE_TRAIN_PNR_STATUS, true) && !StringsKt.equals(str, p497q7.SFMiYa.URL_TYPE_TRAIN_PNR_SEARCH, true) && !StringsKt.equals(str, p497q7.SFMiYa.URL_TYPE_TRAIN_ORDER_SUMMARY, true) && !StringsKt.equals(str, p497q7.SFMiYa.URL_TYPE_TRAIN_NEW_ORDER_SUMMARY, true) && !StringsKt.equals(str, p497q7.SFMiYa.URL_TYPE_TRAIN, true) && !StringsKt.equals(str, "trainticketv2", true) && !StringsKt.equals(str, "train-resume", true) && !StringsKt.equals(str, "train_irctc_payment", true))) && !StringsKt.equals(str, "travel-webview", true)) {
            z10 = false;
        }
        if (z10) {
            return z10;
        }
        String lowerCase = "TRAIN".toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return zDWsfFRp(lowerCase, str, "vertical_deeplink");
    }

    public final boolean zDWsfFRp(String str, String str2, String str3) {
        try {
            JSONObject jSONObjectRJCQt16 = rJCQt16(str2);
            if (jSONObjectRJCQt16 != null) {
                if (Intrinsics.areEqual(str3, "login_required")) {
                    jSONObjectRJCQt16.optString("loginrequired").equals("1");
                } else if (Intrinsics.areEqual(str3, "vertical_deeplink") && !TextUtils.isEmpty(str)) {
                    StringsKt.equals(jSONObjectRJCQt16.optString("vertical"), str, true);
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public final Intent zPJpxWz(Context context, YcaGN ycaGN, DeepLinkData deepLinkData, CJRHomePageItem cJRHomePageItem) {
        boolean z10;
        Intent intent;
        String mDeepLinkUrl;
        Bundle bundle = new Bundle();
        if (deepLinkData != null) {
            cJRHomePageItem = ivfTYNl(context, deepLinkData);
            Uri uriBuild = Uri.parse(deepLinkData.getMDeepLinkUrl()).buildUpon().build();
            z10 = false;
            for (String str : uriBuild.getQueryParameterNames()) {
                List<String> queryParameters = uriBuild.getQueryParameters(str);
                if (queryParameters != null && queryParameters.size() > 0) {
                    bundle.putString(str, queryParameters.get(0));
                    if (StringsKt.equals(str, "from", true)) {
                        z10 = true;
                    }
                }
            }
        } else {
            z10 = false;
        }
        if (cJRHomePageItem != null) {
            bundle.putSerializable("extra_home_data", cJRHomePageItem);
            if (cJRHomePageItem.getOrigin() != null) {
                bundle.putSerializable("origin", cJRHomePageItem.getOrigin());
            }
        }
        if (net.one97.paytm.dynamicModule.RFQ3AA8.jAM6dcNA().bsO5Vo(ycaGN.aXYSYCVY()) || (!TextUtils.isEmpty(ycaGN.aXYSYCVY()) && ycaGN.aXYSYCVY().equals("travel_independent"))) {
            if (deepLinkData != null && (mDeepLinkUrl = deepLinkData.getMDeepLinkUrl()) != null && StringsKt.contains$default((CharSequence) mDeepLinkUrl, (CharSequence) "paytmmp", false, 2, (Object) null) && !z10 && !dUI84().contains(ycaGN.eszJ2B0a())) {
                Intent intentELbhX59K = net.one97.paytm.utils.YcaGN.eszJ2B0a.eLbhX59K(context);
                if (!(context instanceof Activity)) {
                    intentELbhX59K.addFlags(268435456);
                }
                context.startActivity(intentELbhX59K);
            }
            ycaGN.eszJ2B0a();
            try {
                intent = new Intent(context, Class.forName(ycaGN.eszJ2B0a()));
            } catch (ClassNotFoundException e10) {
                e10.getMessage();
                return null;
            }
        } else {
            intent = new Intent(context, (Class<?>) CommonDynamicLoaderActivity.class);
        }
        intent.putExtras(bundle);
        intent.putExtra("EXTRA_DEEP_LINK_DATA", deepLinkData);
        intent.putExtra("EXTRA_DEEP_LINK_FLAG", true);
        intent.putExtra(CommonDynamicLoaderActivity.fdmP9GD, ycaGN.eszJ2B0a());
        intent.putExtra(CommonDynamicLoaderActivity.vskcqLTQ, ycaGN.aXYSYCVY());
        intent.putExtra(CommonDynamicLoaderActivity.pz7TsV, bundle);
        return intent;
    }
}
