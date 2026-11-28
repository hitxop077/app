package net.one97.paytm.deeplink;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmmoney.lite.mod.util.PMConstants;
import java.io.Serializable;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import net.one97.paytm.AJROrderSummaryActivity;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.recharge.CJRFrequentOrderList;
import net.one97.paytm.common.entity.recharge.v2.CJRUtilityLocationModel;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.recharge.common.activity.AJRRechargeUtilityActivity;
import net.one97.paytm.recharge.common.broadcast_reciever.RechargeLoginBroadcastReciever;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.paytm.recharge.model.rechargeutility.CJRRechargeHomePageItem;
import net.one97.paytm.recharge.model.v4.CJRProductsItemMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class RechargeAndUtilityDeepLinkHandler {
    public static final RechargeAndUtilityDeepLinkHandler eszJ2B0a = new RechargeAndUtilityDeepLinkHandler();
    public static final String aXYSYCVY = "recharge_order_summary";
    public static final String eLbhX59K = "is_bulk_call_executed";
    public static final String zDWsfFRp = "paytmOpenPromoSDKSubscription";
    public static final String ivfTYNl = "paytmUtilitySubscription";
    public static final String osx7Pl0E = "paytmSmsConsentSubscription";
    public static final String dUI84 = "156705";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Ml.JQAVH {
        public final /* synthetic */ Context njNibPNp;
        public final /* synthetic */ Ref.ObjectRef vo5p9AUA;

        public AAnYcst(Context context, Ref.ObjectRef objectRef) {
            this.njNibPNp = context;
            this.vo5p9AUA = objectRef;
        }

        @Override // Ml.JQAVH
        public void pz7TsV(String tag, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (obj instanceof p451om.AAnYcst) {
                p451om.AAnYcst aAnYcst = (p451om.AAnYcst) obj;
                aAnYcst.rJCQt16(networkCustomError != null ? Integer.valueOf(networkCustomError.getStatusCode()).toString() : null);
                aAnYcst.c1pvtY(networkCustomError != null ? networkCustomError.getUrl() : null);
                new net.one97.paytm.recharge.EY5bX().sendEventToPaytmAnalytics(aAnYcst, this.njNibPNp);
            }
        }

        @Override // Ml.JQAVH
        public void sisiEl(String tag, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (iJRPaytmDataModel instanceof CJRProductsItemMap) {
                CJRRechargeHomePageItem cJRRechargeHomePageItem = new CJRRechargeHomePageItem();
                cJRRechargeHomePageItem.setDeepLinking(true);
                CJRProductsItemMap cJRProductsItemMap = (CJRProductsItemMap) iJRPaytmDataModel;
                HashMap<String, String> productHashMap = cJRProductsItemMap.getProductHashMap();
                Intrinsics.checkNotNull(productHashMap, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.Any>");
                Object obj2 = productHashMap.get("categoryId");
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Double");
                int iDoubleValue = (int) ((Double) obj2).doubleValue();
                String str = GTMLoader.eszJ2B0a.jAM6dcNA() + "/category/ " + iDoubleValue + "/getcategory?isBBPSPaylink=1";
                HashMap<String, String> productHashMap2 = cJRProductsItemMap.getProductHashMap();
                if (productHashMap2 != null) {
                    for (Map.Entry<String, String> entry : productHashMap2.entrySet()) {
                        try {
                            str = ((Object) str) + "&" + ((Object) entry.getKey()) + p497q7.SFMiYa.EQUAL_TO + ((Object) entry.getValue());
                        } catch (Exception unused) {
                        }
                    }
                }
                cJRRechargeHomePageItem.setUrl(((Object) str) + "&" + this.vo5p9AUA.element);
                cJRRechargeHomePageItem.setCategoryId(String.valueOf(iDoubleValue));
                Intent intent = new Intent(this.njNibPNp, (Class<?>) AJRRechargeUtilityActivity.class);
                intent.putExtra("extra_home_data", cJRRechargeHomePageItem);
                if (!(this.njNibPNp instanceof Activity)) {
                    intent.setFlags(268435456);
                }
                this.njNibPNp.startActivity(intent);
            }
        }
    }

    public final JSONObject aXYSYCVY(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        El.MY3jR mY3jR = El.MY3jR.eszJ2B0a;
        if (str == null) {
            str = "";
        }
        return new JSONObject(mY3jR.eLbhX59K(context, str));
    }

    public final void bsO5Vo(Context context, DeepLinkData deepLinkData) {
        Set<String> queryParameterNames;
        net.one97.paytm.recharge.XR9Xco.eszJ2B0a.eszJ2B0a(context);
        CJRHomePageItem cJRHomePageItemZDWsfFRp = zDWsfFRp(deepLinkData);
        Bundle bundle = new Bundle();
        bundle.putString("environment", "release");
        bundle.putString("defaultParams", net.one97.paytm.recharge.N1vNRFSd.eLbhX59K.zDWsfFRp(context));
        bundle.putString("source", SDKConstants.OS_TYPE);
        bundle.putBoolean("showTitleBar", false);
        bundle.putBoolean("auto_focus_required", true);
        try {
            bundle.putString("rechargeItem", new Gson().toJson(cJRHomePageItemZDWsfFRp).toString());
            Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
            if (mDeepLinkUri != null && (queryParameterNames = mDeepLinkUri.getQueryParameterNames()) != null) {
                for (String str : queryParameterNames) {
                    Uri mDeepLinkUri2 = deepLinkData.getMDeepLinkUri();
                    bundle.putString(str, mDeepLinkUri2 != null ? mDeepLinkUri2.getQueryParameter(str) : null);
                }
            }
            Uri mDeepLinkUri3 = deepLinkData.getMDeepLinkUri();
            if (mDeepLinkUri3 != null) {
                Uri uri = Uri.parse(mDeepLinkUri3.getQueryParameter("url"));
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                Set<String> queryParameterNames2 = uri.getQueryParameterNames();
                if (queryParameterNames2 != null) {
                    for (String str2 : queryParameterNames2) {
                        bundle.putString(str2, uri.getQueryParameter(str2));
                    }
                }
            }
            bundle.putLong("invoke_load_page_time", System.currentTimeMillis());
        } catch (Exception unused) {
        }
        UjGBKKw ujGBKKwQLLw0g = UjGBKKw.qLLw0g();
        net.one97.paytm.recharge.N1vNRFSd.MY3jR mY3jR = net.one97.paytm.recharge.N1vNRFSd.eLbhX59K;
        ujGBKKwQLLw0g.n84TFkA9("H5Mobile", mY3jR.jAM6dcNA(), mY3jR.rtsRj(), bundle, "", false, context);
    }

    /* JADX WARN: Type inference failed for: r4v10, types: [T, java.lang.Object, java.lang.String] */
    public final void c1pvtY(Context context, DeepLinkData deepLinkData) throws JSONException {
        int iIndexOf$default;
        int iIndexOf$default2;
        String str = GTMLoader.eszJ2B0a.jAM6dcNA() + "/category/getpaylinkproduct";
        p451om.AAnYcst aAnYcstRtsRj = p481pm.AAnYcst.eszJ2B0a.rtsRj();
        p451om.LNd998w lNd998wRjljd6i = aAnYcstRtsRj.rjljd6i();
        if (lNd998wRjljd6i == null) {
            lNd998wRjljd6i = new p451om.LNd998w(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null);
        }
        aAnYcstRtsRj.n84TFkA9(lNd998wRjljd6i);
        p451om.LNd998w lNd998wRjljd6i2 = aAnYcstRtsRj.rjljd6i();
        if (lNd998wRjljd6i2 != null) {
            lNd998wRjljd6i2.oyaOvpOs("fetch_product_list");
        }
        p451om.LNd998w lNd998wRjljd6i3 = aAnYcstRtsRj.rjljd6i();
        if (lNd998wRjljd6i3 != null) {
            lNd998wRjljd6i3.q1ORKN("UNDEFINED");
        }
        p451om.LNd998w lNd998wRjljd6i4 = aAnYcstRtsRj.rjljd6i();
        if (lNd998wRjljd6i4 != null) {
            lNd998wRjljd6i4.zPJpxWz("DEEPLINK");
        }
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        String str2 = p497q7.Lx1jI.eLbhX59K(context, str) + "&channel=android";
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String mDeepLinkUrl = deepLinkData.getMDeepLinkUrl();
        if (mDeepLinkUrl != null && StringsKt.contains$default((CharSequence) mDeepLinkUrl, (CharSequence) p497q7.SFMiYa.EQUAL_TO, false, 2, (Object) null) && (iIndexOf$default = StringsKt.indexOf$default((CharSequence) mDeepLinkUrl, p497q7.SFMiYa.EQUAL_TO, 0, false, 6, (Object) null) + 1) < mDeepLinkUrl.length()) {
            String strSubstring = mDeepLinkUrl.substring(iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (StringsKt.contains$default((CharSequence) strSubstring, (CharSequence) "?", false, 2, (Object) null) && (iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) strSubstring, "?", 0, false, 6, (Object) null) + 1) < strSubstring.length()) {
                ?? Substring = strSubstring.substring(iIndexOf$default2);
                Intrinsics.checkNotNullExpressionValue(Substring, "substring(...)");
                objectRef.element = Substring;
            }
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("requestParams", objectRef.element);
        if (p497q7.LNd998w.dhljW(context) && URLUtil.isValidUrl(str2)) {
            Nl.LNd998w.zDWsfFRp(context).eszJ2B0a(new Nl.RFQ3AA8("fetch_product_list", str2, new AAnYcst(context, objectRef), new CJRProductsItemMap(), null, map, jSONObject.toString(), null, null, null, null, null, aAnYcstRtsRj, 0, 0, 28560, null));
        }
    }

    public final String dUI84(String categoryId, Context context) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(context, "context");
        return net.one97.paytm.recharge.common.utils.ZQB7k.q1ORKN(categoryId, context);
    }

    public final void eLbhX59K(Activity activity, com.google.android.gms.common.api.N1vNRFSd googleApiClient, H5Event h5Event, net.one97.paytm.phoenix.core.AAnYcst phoenixBasePlugin) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(googleApiClient, "googleApiClient");
        Intrinsics.checkNotNullParameter(h5Event, "h5Event");
        Intrinsics.checkNotNullParameter(phoenixBasePlugin, "phoenixBasePlugin");
        new net.one97.paytm.recharge.common.utils.VI3TfJlk(activity, activity, googleApiClient, new MY3jR(h5Event, activity), null, activity.getClass().getName()).mTWLV();
    }

    public final void eTQUrp(Context activity, String str, String str2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = new Intent(activity, (Class<?>) Ql.MY3jR.eszJ2B0a.osx7Pl0E());
        intent.putExtra("url", str2);
        intent.putExtra("title", str);
        activity.startActivity(intent);
    }

    public final boolean eszJ2B0a(Context context, DeepLinkData deepLinkData) {
        List<String> allSupportedUrlTypes;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        String urlType = deepLinkData.getUrlType();
        Rl.AAnYcst aAnYcstOyaOvpOs = GTMLoader.eszJ2B0a.oyaOvpOs();
        return !(aAnYcstOyaOvpOs == null || (allSupportedUrlTypes = aAnYcstOyaOvpOs.getAllSupportedUrlTypes()) == null || !CollectionsKt.contains(allSupportedUrlTypes, urlType)) || StringsKt.equals(urlType, p497q7.SFMiYa.URL_TYPE_CREDIT_CARD, true) || StringsKt.equals(urlType, "automatic", true) || StringsKt.equals(urlType, "utility", true) || StringsKt.equals(urlType, "dth", true) || StringsKt.equals(urlType, "DTH", true) || StringsKt.equals(urlType, "challan", true) || StringsKt.equals(urlType, "mobile_prepaid", true) || StringsKt.equals(urlType, p497q7.SFMiYa.URL_TYPE_DATACARD_POSTPAID_1, true) || StringsKt.equals(urlType, p497q7.SFMiYa.URL_TYPE_DATACARD_PREPAID_1, true) || StringsKt.equals(urlType, "mobile-postpaid", true) || StringsKt.equals(urlType, "mobile-prepaid", true) || StringsKt.equals(urlType, p497q7.SFMiYa.URL_TYPE_DATACARD_PREPAID_2, true) || StringsKt.equals(urlType, p497q7.SFMiYa.URL_TYPE_DATACARD_POSTPAID_2, true) || StringsKt.equals(urlType, p497q7.SFMiYa.URL_TYPE_TOLLCARD, true) || StringsKt.equals(urlType, p497q7.SFMiYa.UTILITY_LOAN_PROVIDER, true) || StringsKt.equals(urlType, aXYSYCVY, true) || StringsKt.equals(urlType, "order_summary", true) || StringsKt.equals(urlType, "mobile_postpaid", true) || StringsKt.equals(urlType, "utility_donation", true) || StringsKt.equals(urlType, "fastag-recharge", true) || StringsKt.equals(urlType, "ottsubscription-recharge", true) || StringsKt.equals(urlType, "mymonthlypayment", true) || StringsKt.equals(urlType, "automatic-h5", true) || StringsKt.equals(urlType, "utility-h5", true);
    }

    public final String ivfTYNl() {
        return ivfTYNl;
    }

    public final void jAM6dcNA(Context context, DeepLinkData deepLinkData) {
        net.one97.paytm.recharge.XR9Xco.eszJ2B0a.eszJ2B0a(context);
        Bundle bundle = new Bundle();
        bundle.putString("environment", p480pl.MY3jR.eLbhX59K());
        bundle.putString("fixVersion", "v1.0");
        net.one97.paytm.recharge.N1vNRFSd.MY3jR mY3jR = net.one97.paytm.recharge.N1vNRFSd.eLbhX59K;
        bundle.putString("defaultParams", mY3jR.zDWsfFRp(context));
        bundle.putString("source", SDKConstants.OS_TYPE);
        bundle.putBoolean("showTitleBar", false);
        bundle.putBoolean("auto_focus_required", true);
        Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
        net.one97.paytm.recharge.XbU7b xbU7b = new net.one97.paytm.recharge.XbU7b();
        String string = mDeepLinkUri != null ? mDeepLinkUri.toString() : null;
        if (string != null && string.length() != 0) {
            xbU7b.setUrl(mDeepLinkUri.toString());
            xbU7b.setParam(mDeepLinkUri.getQueryParameter(PMConstants.PARAM));
            xbU7b.setId(mDeepLinkUri.getQueryParameter("id"));
        }
        PhoenixManager.addSubscribeBridges(CollectionsKt.mutableListOf(zDWsfFRp));
        bundle.putLong("startUpTime", System.currentTimeMillis());
        UjGBKKw.qLLw0g().n84TFkA9("OTTSubscription", mY3jR.eImdmIyv(), mY3jR.mK94T(), bundle, new Gson().toJson(xbU7b), false, context);
    }

    public final void mK94T(String categoryId, String location, Context context) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(context, "context");
        net.one97.paytm.recharge.common.utils.ZQB7k.fk0tr(categoryId, location, context);
    }

    public final void mTWLV(Context context, DeepLinkData deepLinkData) {
        net.one97.paytm.recharge.XR9Xco.eszJ2B0a.eszJ2B0a(context);
        Bundle bundle = new Bundle();
        bundle.putString("environment", p480pl.MY3jR.eLbhX59K());
        bundle.putString("fixVersion", "v1.0");
        net.one97.paytm.recharge.N1vNRFSd.MY3jR mY3jR = net.one97.paytm.recharge.N1vNRFSd.eLbhX59K;
        bundle.putString("defaultParams", mY3jR.zDWsfFRp(context));
        bundle.putString("source", SDKConstants.OS_TYPE);
        bundle.putBoolean("showTitleBar", false);
        bundle.putBoolean("auto_focus_required", true);
        Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
        net.one97.paytm.recharge.XbU7b xbU7b = new net.one97.paytm.recharge.XbU7b();
        String string = mDeepLinkUri != null ? mDeepLinkUri.toString() : null;
        if (string != null && string.length() != 0) {
            xbU7b.setUrl(mDeepLinkUri.toString());
            xbU7b.setParam(mDeepLinkUri.getQueryParameter(PMConstants.PARAM));
            xbU7b.setId(mDeepLinkUri.getQueryParameter("id"));
        }
        UjGBKKw.qLLw0g().n84TFkA9("Fastag", mY3jR.dUI84(), mY3jR.oZ7qYn(), bundle, new Gson().toJson(xbU7b), false, context);
    }

    public final void n84TFkA9(Context context, DeepLinkData deepLinkData) {
        Set<String> queryParameterNames;
        String queryParameter;
        net.one97.paytm.recharge.XR9Xco.eszJ2B0a.eszJ2B0a(context);
        Bundle bundle = new Bundle();
        bundle.putString("environment", "release");
        bundle.putString("defaultParams", net.one97.paytm.recharge.N1vNRFSd.eLbhX59K.zDWsfFRp(context));
        bundle.putString("source", SDKConstants.OS_TYPE);
        bundle.putBoolean("showTitleBar", false);
        bundle.putBoolean("auto_focus_required", true);
        try {
            Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
            bundle.putInt("category_id", (mDeepLinkUri == null || (queryParameter = mDeepLinkUri.getQueryParameter("category_id")) == null) ? 0 : Integer.parseInt(queryParameter));
            Uri mDeepLinkUri2 = deepLinkData.getMDeepLinkUri();
            bundle.putBoolean("verify", mDeepLinkUri2 != null ? mDeepLinkUri2.getBooleanQueryParameter("verify", false) : false);
            Uri mDeepLinkUri3 = deepLinkData.getMDeepLinkUri();
            bundle.putBoolean("settings_page", mDeepLinkUri3 != null ? mDeepLinkUri3.getBooleanQueryParameter("settings_page", false) : false);
            Bundle mBundle = deepLinkData.getMBundle();
            Serializable serializable = mBundle != null ? mBundle.getSerializable("recharge_home_page_item") : null;
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type net.one97.paytm.recharge.model.rechargeutility.CJRRechargeHomePageItem");
            CJRRechargeHomePageItem cJRRechargeHomePageItem = (CJRRechargeHomePageItem) serializable;
            if (cJRRechargeHomePageItem.getVerifyResponse() != null) {
                bundle.putSerializable("verify_response", (Serializable) new Gson().fromJson(new Gson().toJson(cJRRechargeHomePageItem.getVerifyResponse()), new TypeToken<HashMap<?, ?>>() { // from class: net.one97.paytm.deeplink.RechargeAndUtilityDeepLinkHandler$invokeH5UtilityPageVariant$1
                }.getType()));
            }
        } catch (Exception unused) {
        }
        Uri mDeepLinkUri4 = deepLinkData.getMDeepLinkUri();
        if (mDeepLinkUri4 != null && (queryParameterNames = mDeepLinkUri4.getQueryParameterNames()) != null) {
            for (String str : queryParameterNames) {
                if (!StringsKt.equals(str, "category_id", true) && !StringsKt.equals(str, "verify", true) && !StringsKt.equals(str, "settings_page", true)) {
                    Uri mDeepLinkUri5 = deepLinkData.getMDeepLinkUri();
                    bundle.putString(str, mDeepLinkUri5 != null ? mDeepLinkUri5.getQueryParameter(str) : null);
                }
            }
        }
        PhoenixManager.addSubscribeBridges(CollectionsKt.mutableListOf(ivfTYNl));
        UjGBKKw ujGBKKwQLLw0g = UjGBKKw.qLLw0g();
        net.one97.paytm.recharge.N1vNRFSd.MY3jR mY3jR = net.one97.paytm.recharge.N1vNRFSd.eLbhX59K;
        ujGBKKwQLLw0g.n84TFkA9("H5Utility", mY3jR.sMxPLer(), mY3jR.c1pvtY(), bundle, "", false, context);
    }

    public final JmXmcSi oZ7qYn(Context context, DeepLinkData deepLinkData) throws JSONException {
        Uri mDeepLinkUri;
        String string;
        Uri mDeepLinkUri2;
        String queryParameter;
        String queryParameter2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        Intent intent = new Intent();
        CJRHomePageItem cJRHomePageItemZDWsfFRp = zDWsfFRp(deepLinkData);
        String mUrlType = deepLinkData.getMUrlType();
        if (Intrinsics.areEqual(mUrlType, "mobile_prepaid") || Intrinsics.areEqual(mUrlType, "mobile-prepaid") || Intrinsics.areEqual(mUrlType, "mobile_postpaid") || Intrinsics.areEqual(mUrlType, "mobile-postpaid")) {
            bsO5Vo(context, deepLinkData);
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (Intrinsics.areEqual(mUrlType, p497q7.SFMiYa.URL_TYPE_DATACARD_PREPAID_1) || Intrinsics.areEqual(mUrlType, p497q7.SFMiYa.URL_TYPE_DATACARD_PREPAID_2) || Intrinsics.areEqual(mUrlType, p497q7.SFMiYa.URL_TYPE_DATACARD_POSTPAID_1) || Intrinsics.areEqual(mUrlType, p497q7.SFMiYa.URL_TYPE_DATACARD_POSTPAID_2)) {
            uYRSwDm(context, deepLinkData);
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (Intrinsics.areEqual(mUrlType, p497q7.SFMiYa.URL_TYPE_CREDIT_CARD)) {
            q1ORKN(context, deepLinkData);
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (Intrinsics.areEqual(mUrlType, "dth") || Intrinsics.areEqual(mUrlType, "DTH")) {
            uTIfLNK0(context, deepLinkData);
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (Intrinsics.areEqual(mUrlType, "utility") || Intrinsics.areEqual(mUrlType, p497q7.SFMiYa.UTILITY_LOAN_PROVIDER) || Intrinsics.areEqual(mUrlType, "challan") || Intrinsics.areEqual(mUrlType, p497q7.SFMiYa.URL_TYPE_TOLLCARD)) {
            if (StringsKt.equals(dUI84, cJRHomePageItemZDWsfFRp != null ? cJRHomePageItemZDWsfFRp.getCategoryId() : null, true)) {
                q1ORKN(context, deepLinkData);
                return JmXmcSi.AAnYcst.eszJ2B0a;
            }
            Iterator it2 = GTMLoader.eszJ2B0a.pIeOLUO0().iterator();
            boolean z10 = false;
            while (it2.hasNext()) {
                long jLongValue = ((Number) it2.next()).longValue();
                if (StringsKt.equals("utility", deepLinkData.getUrlType(), true) && (mDeepLinkUri = deepLinkData.getMDeepLinkUri()) != null && (string = mDeepLinkUri.toString()) != null && StringsKt.contains$default((CharSequence) string, (CharSequence) String.valueOf(jLongValue), false, 2, (Object) null)) {
                    z10 = true;
                }
            }
            if (z10) {
                yxejkub(context, deepLinkData);
                return JmXmcSi.AAnYcst.eszJ2B0a;
            }
            if (p497q7.Lx1jI.nTsRtF9(deepLinkData.getMDeepLinkUrl())) {
                Gyx10a.MY3jR.qLLw0g(Gyx10a.eszJ2B0a, context, "paytmmp://buypayinsurance", null, null, 8, null);
                return JmXmcSi.AAnYcst.eszJ2B0a;
            }
            if (rjljd6i(context, deepLinkData, cJRHomePageItemZDWsfFRp != null ? cJRHomePageItemZDWsfFRp.getCategoryId() : null)) {
                return JmXmcSi.AAnYcst.eszJ2B0a;
            }
        } else {
            if (Intrinsics.areEqual(mUrlType, "automatic")) {
                zPJpxWz(context, deepLinkData);
                return JmXmcSi.AAnYcst.eszJ2B0a;
            }
            if (Intrinsics.areEqual(mUrlType, "utility_donation")) {
                yxejkub(context, deepLinkData);
                return JmXmcSi.AAnYcst.eszJ2B0a;
            }
            if (Intrinsics.areEqual(mUrlType, "fastag-recharge")) {
                mTWLV(context, deepLinkData);
                return JmXmcSi.AAnYcst.eszJ2B0a;
            }
            if (Intrinsics.areEqual(mUrlType, "ottsubscription-recharge")) {
                rtsRj(context, deepLinkData);
                return JmXmcSi.AAnYcst.eszJ2B0a;
            }
            if (Intrinsics.areEqual(mUrlType, "mymonthlypayment")) {
                jAM6dcNA(context, deepLinkData);
                return JmXmcSi.AAnYcst.eszJ2B0a;
            }
            if (Intrinsics.areEqual(mUrlType, "automatic-h5")) {
                qLLw0g(context, deepLinkData);
                return JmXmcSi.AAnYcst.eszJ2B0a;
            }
            if (Intrinsics.areEqual(mUrlType, "utility-h5")) {
                n84TFkA9(context, deepLinkData);
                return JmXmcSi.AAnYcst.eszJ2B0a;
            }
            if (!Intrinsics.areEqual(mUrlType, aXYSYCVY)) {
                Intrinsics.areEqual(mUrlType, "order_summary");
            }
        }
        String urlType = deepLinkData.getUrlType();
        if (Intrinsics.areEqual(urlType, net.one97.paytm.scanner.utils.MY3jR.dUI84)) {
            if (eszJ2B0a.sMxPLer(GTMLoader.eszJ2B0a.uTIfLNK0(), cJRHomePageItemZDWsfFRp != null ? cJRHomePageItemZDWsfFRp.getCategoryId() : null)) {
                intent.setClass(context, AJRRechargeUtilityActivity.class);
            }
            Unit unit = Unit.INSTANCE;
        } else {
            if (!Intrinsics.areEqual(urlType, aXYSYCVY) && !Intrinsics.areEqual(urlType, "order_summary")) {
                return new JmXmcSi.MY3jR("Invalid Deeplink URL Type");
            }
            Intrinsics.checkNotNullExpressionValue(intent.setClass(context, AJROrderSummaryActivity.class), "setClass(...)");
        }
        RechargeAndUtilityDeepLinkHandler rechargeAndUtilityDeepLinkHandler = eszJ2B0a;
        intent.putExtra("extra_home_data", rechargeAndUtilityDeepLinkHandler.zDWsfFRp(deepLinkData));
        Uri mDeepLinkUri3 = deepLinkData.getMDeepLinkUri();
        if (mDeepLinkUri3 != null && (queryParameter2 = mDeepLinkUri3.getQueryParameter("url")) != null && !StringsKt.isBlank(queryParameter2)) {
            Uri uri = Uri.parse(queryParameter2);
            if (StringsKt.equals("1", uri != null ? uri.getQueryParameter("isBBPSPaylink") : null, true)) {
                rechargeAndUtilityDeepLinkHandler.c1pvtY(context, deepLinkData);
                return JmXmcSi.AAnYcst.eszJ2B0a;
            }
        }
        String urlType2 = deepLinkData.getUrlType();
        if (!Intrinsics.areEqual(urlType2, aXYSYCVY) && !Intrinsics.areEqual(urlType2, "order_summary") && ((mDeepLinkUri2 = deepLinkData.getMDeepLinkUri()) == null || (queryParameter = mDeepLinkUri2.getQueryParameter("update_recent")) == null || !queryParameter.equals("0"))) {
            eImdmIyv(context);
        }
        if (!(context instanceof Activity)) {
            intent.setFlags(268435456);
        }
        context.startActivity(intent);
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }

    public final String osx7Pl0E() {
        return aXYSYCVY;
    }

    public final void oyaOvpOs(Context context, DeepLinkData deepLinkData) {
        Set<String> queryParameterNames;
        net.one97.paytm.recharge.XR9Xco.eszJ2B0a.eszJ2B0a(context);
        CJRHomePageItem cJRHomePageItemZDWsfFRp = zDWsfFRp(deepLinkData);
        Bundle bundle = new Bundle();
        bundle.putString("environment", "release");
        bundle.putString("defaultParams", net.one97.paytm.recharge.N1vNRFSd.eLbhX59K.zDWsfFRp(context));
        bundle.putString("source", SDKConstants.OS_TYPE);
        bundle.putBoolean("showTitleBar", false);
        bundle.putBoolean("auto_focus_required", true);
        try {
            bundle.putString("rechargeItem", new Gson().toJson(cJRHomePageItemZDWsfFRp).toString());
            Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
            if (mDeepLinkUri != null && (queryParameterNames = mDeepLinkUri.getQueryParameterNames()) != null) {
                for (String str : queryParameterNames) {
                    Uri mDeepLinkUri2 = deepLinkData.getMDeepLinkUri();
                    bundle.putString(str, mDeepLinkUri2 != null ? mDeepLinkUri2.getQueryParameter(str) : null);
                }
            }
            Uri mDeepLinkUri3 = deepLinkData.getMDeepLinkUri();
            if (mDeepLinkUri3 != null) {
                Uri uri = Uri.parse(mDeepLinkUri3.getQueryParameter("url"));
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                Set<String> queryParameterNames2 = uri.getQueryParameterNames();
                if (queryParameterNames2 != null) {
                    for (String str2 : queryParameterNames2) {
                        bundle.putString(str2, uri.getQueryParameter(str2));
                    }
                }
            }
        } catch (Exception unused) {
        }
        if (!bundle.containsKey("home")) {
            bundle.putBoolean("home", true);
        }
        PhoenixManager.addSubscribeBridges(CollectionsKt.mutableListOf(ivfTYNl));
        UjGBKKw ujGBKKwQLLw0g = UjGBKKw.qLLw0g();
        net.one97.paytm.recharge.N1vNRFSd.MY3jR mY3jR = net.one97.paytm.recharge.N1vNRFSd.eLbhX59K;
        ujGBKKwQLLw0g.n84TFkA9("H5RechargeUtility", mY3jR.oyaOvpOs(), mY3jR.bsO5Vo(), bundle, "", false, context);
    }

    public final void q1ORKN(Context context, DeepLinkData deepLinkData) {
        Set<String> queryParameterNames;
        net.one97.paytm.recharge.XR9Xco.eszJ2B0a.eszJ2B0a(context);
        CJRHomePageItem cJRHomePageItemZDWsfFRp = zDWsfFRp(deepLinkData);
        Bundle bundle = new Bundle();
        bundle.putString("environment", "release");
        bundle.putString("defaultParams", net.one97.paytm.recharge.N1vNRFSd.eLbhX59K.zDWsfFRp(context));
        bundle.putString("source", SDKConstants.OS_TYPE);
        bundle.putBoolean("showTitleBar", false);
        bundle.putBoolean("auto_focus_required", true);
        try {
            bundle.putString("rechargeItem", new Gson().toJson(cJRHomePageItemZDWsfFRp).toString());
            Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
            if (mDeepLinkUri != null && (queryParameterNames = mDeepLinkUri.getQueryParameterNames()) != null) {
                for (String str : queryParameterNames) {
                    Uri mDeepLinkUri2 = deepLinkData.getMDeepLinkUri();
                    bundle.putString(str, mDeepLinkUri2 != null ? mDeepLinkUri2.getQueryParameter(str) : null);
                }
            }
            Uri mDeepLinkUri3 = deepLinkData.getMDeepLinkUri();
            if (mDeepLinkUri3 != null) {
                Uri uri = Uri.parse(mDeepLinkUri3.getQueryParameter("url"));
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                Set<String> queryParameterNames2 = uri.getQueryParameterNames();
                if (queryParameterNames2 != null) {
                    for (String str2 : queryParameterNames2) {
                        bundle.putString(str2, uri.getQueryParameter(str2));
                    }
                }
            }
            bundle.putBoolean("showBillReminderBottomSheet", GTMLoader.eszJ2B0a.jQ1un5PA());
        } catch (Exception unused) {
        }
        PhoenixManager.addSubscribeBridges(CollectionsKt.mutableListOf(osx7Pl0E));
        UjGBKKw ujGBKKwQLLw0g = UjGBKKw.qLLw0g();
        net.one97.paytm.recharge.N1vNRFSd.MY3jR mY3jR = net.one97.paytm.recharge.N1vNRFSd.eLbhX59K;
        ujGBKKwQLLw0g.n84TFkA9("H5CreditCard", mY3jR.qLLw0g(), mY3jR.q1ORKN(), bundle, "", false, context);
    }

    public final void qLLw0g(Context context, DeepLinkData deepLinkData) {
        net.one97.paytm.recharge.XR9Xco.eszJ2B0a.eszJ2B0a(context);
        Bundle bundle = new Bundle();
        bundle.putString("environment", p480pl.MY3jR.eLbhX59K());
        bundle.putString("fixVersion", "v1.0");
        net.one97.paytm.recharge.N1vNRFSd.MY3jR mY3jR = net.one97.paytm.recharge.N1vNRFSd.eLbhX59K;
        bundle.putString("defaultParams", mY3jR.zDWsfFRp(context));
        bundle.putString("source", SDKConstants.OS_TYPE);
        bundle.putBoolean("showTitleBar", false);
        bundle.putBoolean("auto_focus_required", true);
        Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
        net.one97.paytm.recharge.XbU7b xbU7b = new net.one97.paytm.recharge.XbU7b();
        String string = mDeepLinkUri != null ? mDeepLinkUri.toString() : null;
        if (string != null && string.length() != 0) {
            xbU7b.setUrl(mDeepLinkUri.toString());
            xbU7b.setParam(mDeepLinkUri.getQueryParameter(PMConstants.PARAM));
            xbU7b.setId(mDeepLinkUri.getQueryParameter("id"));
        }
        UjGBKKw.qLLw0g().n84TFkA9("H5Automatic", mY3jR.rjljd6i(), mY3jR.zPJpxWz(), bundle, new Gson().toJson(xbU7b), false, context);
    }

    public final void rJCQt16(Context context, DeepLinkData deepLinkData) {
        Set<String> queryParameterNames;
        net.one97.paytm.recharge.XR9Xco.eszJ2B0a.eszJ2B0a(context);
        CJRHomePageItem cJRHomePageItemZDWsfFRp = zDWsfFRp(deepLinkData);
        Bundle bundle = new Bundle();
        bundle.putString("environment", "release");
        bundle.putString("defaultParams", net.one97.paytm.recharge.N1vNRFSd.eLbhX59K.zDWsfFRp(context));
        bundle.putString("source", SDKConstants.OS_TYPE);
        bundle.putBoolean("showTitleBar", false);
        bundle.putBoolean("auto_focus_required", true);
        try {
            bundle.putString("rechargeItem", new Gson().toJson(cJRHomePageItemZDWsfFRp).toString());
            Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
            if (mDeepLinkUri != null && (queryParameterNames = mDeepLinkUri.getQueryParameterNames()) != null) {
                for (String str : queryParameterNames) {
                    Uri mDeepLinkUri2 = deepLinkData.getMDeepLinkUri();
                    bundle.putString(str, mDeepLinkUri2 != null ? mDeepLinkUri2.getQueryParameter(str) : null);
                }
            }
            Uri mDeepLinkUri3 = deepLinkData.getMDeepLinkUri();
            if (mDeepLinkUri3 != null) {
                Uri uri = Uri.parse(mDeepLinkUri3.getQueryParameter("url"));
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                Set<String> queryParameterNames2 = uri.getQueryParameterNames();
                if (queryParameterNames2 != null) {
                    for (String str2 : queryParameterNames2) {
                        bundle.putString(str2, uri.getQueryParameter(str2));
                    }
                }
            }
        } catch (Exception unused) {
        }
        PhoenixManager.addSubscribeBridges(CollectionsKt.mutableListOf(ivfTYNl));
        UjGBKKw ujGBKKwQLLw0g = UjGBKKw.qLLw0g();
        net.one97.paytm.recharge.N1vNRFSd.MY3jR mY3jR = net.one97.paytm.recharge.N1vNRFSd.eLbhX59K;
        ujGBKKwQLLw0g.n84TFkA9("H5RechargeUtility", mY3jR.rJCQt16(), mY3jR.n84TFkA9(), bundle, "", false, context);
    }

    public final boolean rjljd6i(Context context, DeepLinkData deepLinkData, String str) {
        if (sMxPLer(GTMLoader.eszJ2B0a.uTIfLNK0(), str)) {
            rJCQt16(context, deepLinkData);
            return true;
        }
        oyaOvpOs(context, deepLinkData);
        return true;
    }

    public final void rtsRj(Context context, DeepLinkData deepLinkData) {
        net.one97.paytm.recharge.XR9Xco.eszJ2B0a.eszJ2B0a(context);
        Bundle bundle = new Bundle();
        bundle.putString("environment", p480pl.MY3jR.eLbhX59K());
        bundle.putString("fixVersion", "v1.0");
        net.one97.paytm.recharge.N1vNRFSd.MY3jR mY3jR = net.one97.paytm.recharge.N1vNRFSd.eLbhX59K;
        bundle.putString("defaultParams", mY3jR.zDWsfFRp(context));
        bundle.putString("source", SDKConstants.OS_TYPE);
        bundle.putBoolean("showTitleBar", false);
        bundle.putBoolean("auto_focus_required", true);
        Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
        net.one97.paytm.recharge.XbU7b xbU7b = new net.one97.paytm.recharge.XbU7b();
        String string = mDeepLinkUri != null ? mDeepLinkUri.toString() : null;
        if (string != null && string.length() != 0) {
            xbU7b.setUrl(mDeepLinkUri.toString());
            xbU7b.setParam(mDeepLinkUri.getQueryParameter(PMConstants.PARAM));
            xbU7b.setId(mDeepLinkUri.getQueryParameter("id"));
        }
        UjGBKKw.qLLw0g().n84TFkA9("OTTSubscription", mY3jR.eTQUrp(), mY3jR.nyeBEo(), bundle, new Gson().toJson(xbU7b), false, context);
    }

    public final boolean sMxPLer(String str, String str2) {
        if (str2 == null) {
            return false;
        }
        try {
            String[] strArr = (String[]) new Gson().fromJson(new JSONObject(str).optString(p497q7.SFMiYa.URL_TYPE_METRO), String[].class);
            if (strArr != null) {
                if ((!(strArr.length == 0)) && ArraysKt.contains(strArr, str2)) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public final void uTIfLNK0(Context context, DeepLinkData deepLinkData) {
        Set<String> queryParameterNames;
        net.one97.paytm.recharge.XR9Xco.eszJ2B0a.eszJ2B0a(context);
        CJRHomePageItem cJRHomePageItemZDWsfFRp = zDWsfFRp(deepLinkData);
        Bundle bundle = new Bundle();
        bundle.putString("environment", "release");
        bundle.putString("defaultParams", net.one97.paytm.recharge.N1vNRFSd.eLbhX59K.zDWsfFRp(context));
        bundle.putString("source", SDKConstants.OS_TYPE);
        bundle.putBoolean("showTitleBar", false);
        bundle.putBoolean("auto_focus_required", true);
        try {
            bundle.putString("rechargeItem", new Gson().toJson(cJRHomePageItemZDWsfFRp).toString());
            Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
            if (mDeepLinkUri != null && (queryParameterNames = mDeepLinkUri.getQueryParameterNames()) != null) {
                for (String str : queryParameterNames) {
                    Uri mDeepLinkUri2 = deepLinkData.getMDeepLinkUri();
                    bundle.putString(str, mDeepLinkUri2 != null ? mDeepLinkUri2.getQueryParameter(str) : null);
                }
            }
            Uri mDeepLinkUri3 = deepLinkData.getMDeepLinkUri();
            if (mDeepLinkUri3 != null) {
                Uri uri = Uri.parse(mDeepLinkUri3.getQueryParameter("url"));
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                Set<String> queryParameterNames2 = uri.getQueryParameterNames();
                if (queryParameterNames2 != null) {
                    for (String str2 : queryParameterNames2) {
                        bundle.putString(str2, uri.getQueryParameter(str2));
                    }
                }
            }
        } catch (Exception unused) {
        }
        UjGBKKw ujGBKKwQLLw0g = UjGBKKw.qLLw0g();
        net.one97.paytm.recharge.N1vNRFSd.MY3jR mY3jR = net.one97.paytm.recharge.N1vNRFSd.eLbhX59K;
        ujGBKKwQLLw0g.n84TFkA9("H5DTH", mY3jR.uTIfLNK0(), mY3jR.uYRSwDm(), bundle, "", false, context);
    }

    public final void uYRSwDm(Context context, DeepLinkData deepLinkData) {
        Set<String> queryParameterNames;
        net.one97.paytm.recharge.XR9Xco.eszJ2B0a.eszJ2B0a(context);
        CJRHomePageItem cJRHomePageItemZDWsfFRp = zDWsfFRp(deepLinkData);
        Bundle bundle = new Bundle();
        bundle.putString("environment", "release");
        bundle.putString("defaultParams", net.one97.paytm.recharge.N1vNRFSd.eLbhX59K.zDWsfFRp(context));
        bundle.putString("source", SDKConstants.OS_TYPE);
        bundle.putBoolean("showTitleBar", false);
        bundle.putBoolean("auto_focus_required", true);
        try {
            bundle.putString("rechargeItem", new Gson().toJson(cJRHomePageItemZDWsfFRp).toString());
            Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
            if (mDeepLinkUri != null && (queryParameterNames = mDeepLinkUri.getQueryParameterNames()) != null) {
                for (String str : queryParameterNames) {
                    Uri mDeepLinkUri2 = deepLinkData.getMDeepLinkUri();
                    bundle.putString(str, mDeepLinkUri2 != null ? mDeepLinkUri2.getQueryParameter(str) : null);
                }
            }
            Uri mDeepLinkUri3 = deepLinkData.getMDeepLinkUri();
            if (mDeepLinkUri3 != null) {
                Uri uri = Uri.parse(mDeepLinkUri3.getQueryParameter("url"));
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                Set<String> queryParameterNames2 = uri.getQueryParameterNames();
                if (queryParameterNames2 != null) {
                    for (String str2 : queryParameterNames2) {
                        bundle.putString(str2, uri.getQueryParameter(str2));
                    }
                }
            }
        } catch (Exception unused) {
        }
        UjGBKKw ujGBKKwQLLw0g = UjGBKKw.qLLw0g();
        net.one97.paytm.recharge.N1vNRFSd.MY3jR mY3jR = net.one97.paytm.recharge.N1vNRFSd.eLbhX59K;
        ujGBKKwQLLw0g.n84TFkA9("H5Datacard", mY3jR.yxejkub(), mY3jR.mTWLV(), bundle, "", false, context);
    }

    public final void yxejkub(Context context, DeepLinkData deepLinkData) {
        net.one97.paytm.recharge.XR9Xco.eszJ2B0a.eszJ2B0a(context);
        Bundle bundle = new Bundle();
        bundle.putString("environment", p480pl.MY3jR.eLbhX59K());
        bundle.putString("fixVersion", "v1.0");
        net.one97.paytm.recharge.N1vNRFSd.MY3jR mY3jR = net.one97.paytm.recharge.N1vNRFSd.eLbhX59K;
        bundle.putString("defaultParams", mY3jR.zDWsfFRp(context));
        bundle.putString("source", SDKConstants.OS_TYPE);
        bundle.putBoolean("showTitleBar", false);
        bundle.putBoolean("auto_focus_required", true);
        Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
        Uri.Builder builderBuildUpon = mDeepLinkUri != null ? mDeepLinkUri.buildUpon() : null;
        if (builderBuildUpon != null) {
            builderBuildUpon.authority("utility_donation");
        }
        Uri uriBuild = builderBuildUpon != null ? builderBuildUpon.build() : null;
        net.one97.paytm.recharge.XbU7b xbU7b = new net.one97.paytm.recharge.XbU7b();
        String string = uriBuild != null ? uriBuild.toString() : null;
        if (string != null && string.length() != 0) {
            xbU7b.setUrl(uriBuild.toString());
            xbU7b.setParam(uriBuild.getQueryParameter(PMConstants.PARAM));
            xbU7b.setId(uriBuild.getQueryParameter("id"));
        }
        UjGBKKw.qLLw0g().n84TFkA9(p497q7.SFMiYa.PAYTYPE_DONATION, mY3jR.ivfTYNl(), mY3jR.osx7Pl0E(), bundle, new Gson().toJson(xbU7b), false, context);
    }

    /* JADX WARN: Code duplicated, block: B:153:0x028b  */
    /* JADX WARN: Code duplicated, block: B:156:0x02a0 A[Catch: Exception -> 0x002d, TryCatch #0 {Exception -> 0x002d, blocks: (B:7:0x001b, B:9:0x0021, B:13:0x0031, B:16:0x0038, B:20:0x0040, B:23:0x004b, B:25:0x0056, B:26:0x0059, B:29:0x0075, B:33:0x0080, B:40:0x009a, B:51:0x00c5, B:69:0x00fd, B:71:0x010b, B:75:0x0115, B:89:0x013c, B:91:0x0144, B:92:0x0147, B:94:0x014d, B:96:0x0157, B:97:0x015e, B:99:0x0164, B:101:0x016a, B:102:0x0170, B:105:0x017a, B:107:0x0187, B:109:0x0191, B:113:0x01a0, B:115:0x01a7, B:118:0x01c4, B:119:0x01dd, B:122:0x01e5, B:125:0x01f1, B:128:0x01f8, B:130:0x0203, B:132:0x0213, B:133:0x0223, B:136:0x022b, B:139:0x0238, B:141:0x023e, B:143:0x0247, B:146:0x0251, B:148:0x025a, B:152:0x0287, B:154:0x028d, B:156:0x02a0, B:157:0x02a3, B:159:0x02bf, B:161:0x02c5, B:166:0x02d5, B:168:0x031d, B:170:0x0323, B:172:0x032a, B:174:0x0330, B:176:0x0336, B:150:0x0270, B:80:0x0123, B:83:0x012a, B:85:0x0130, B:87:0x0136, B:56:0x00d6, B:59:0x00dd, B:61:0x00e3, B:63:0x00e9, B:65:0x00ef, B:67:0x00f7, B:38:0x0093, B:41:0x00a0, B:43:0x00a6, B:44:0x00aa, B:46:0x00b0, B:47:0x00b4, B:49:0x00c0), top: B:180:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:159:0x02bf A[Catch: Exception -> 0x002d, TryCatch #0 {Exception -> 0x002d, blocks: (B:7:0x001b, B:9:0x0021, B:13:0x0031, B:16:0x0038, B:20:0x0040, B:23:0x004b, B:25:0x0056, B:26:0x0059, B:29:0x0075, B:33:0x0080, B:40:0x009a, B:51:0x00c5, B:69:0x00fd, B:71:0x010b, B:75:0x0115, B:89:0x013c, B:91:0x0144, B:92:0x0147, B:94:0x014d, B:96:0x0157, B:97:0x015e, B:99:0x0164, B:101:0x016a, B:102:0x0170, B:105:0x017a, B:107:0x0187, B:109:0x0191, B:113:0x01a0, B:115:0x01a7, B:118:0x01c4, B:119:0x01dd, B:122:0x01e5, B:125:0x01f1, B:128:0x01f8, B:130:0x0203, B:132:0x0213, B:133:0x0223, B:136:0x022b, B:139:0x0238, B:141:0x023e, B:143:0x0247, B:146:0x0251, B:148:0x025a, B:152:0x0287, B:154:0x028d, B:156:0x02a0, B:157:0x02a3, B:159:0x02bf, B:161:0x02c5, B:166:0x02d5, B:168:0x031d, B:170:0x0323, B:172:0x032a, B:174:0x0330, B:176:0x0336, B:150:0x0270, B:80:0x0123, B:83:0x012a, B:85:0x0130, B:87:0x0136, B:56:0x00d6, B:59:0x00dd, B:61:0x00e3, B:63:0x00e9, B:65:0x00ef, B:67:0x00f7, B:38:0x0093, B:41:0x00a0, B:43:0x00a6, B:44:0x00aa, B:46:0x00b0, B:47:0x00b4, B:49:0x00c0), top: B:180:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:164:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:168:0x031d A[Catch: Exception -> 0x002d, TryCatch #0 {Exception -> 0x002d, blocks: (B:7:0x001b, B:9:0x0021, B:13:0x0031, B:16:0x0038, B:20:0x0040, B:23:0x004b, B:25:0x0056, B:26:0x0059, B:29:0x0075, B:33:0x0080, B:40:0x009a, B:51:0x00c5, B:69:0x00fd, B:71:0x010b, B:75:0x0115, B:89:0x013c, B:91:0x0144, B:92:0x0147, B:94:0x014d, B:96:0x0157, B:97:0x015e, B:99:0x0164, B:101:0x016a, B:102:0x0170, B:105:0x017a, B:107:0x0187, B:109:0x0191, B:113:0x01a0, B:115:0x01a7, B:118:0x01c4, B:119:0x01dd, B:122:0x01e5, B:125:0x01f1, B:128:0x01f8, B:130:0x0203, B:132:0x0213, B:133:0x0223, B:136:0x022b, B:139:0x0238, B:141:0x023e, B:143:0x0247, B:146:0x0251, B:148:0x025a, B:152:0x0287, B:154:0x028d, B:156:0x02a0, B:157:0x02a3, B:159:0x02bf, B:161:0x02c5, B:166:0x02d5, B:168:0x031d, B:170:0x0323, B:172:0x032a, B:174:0x0330, B:176:0x0336, B:150:0x0270, B:80:0x0123, B:83:0x012a, B:85:0x0130, B:87:0x0136, B:56:0x00d6, B:59:0x00dd, B:61:0x00e3, B:63:0x00e9, B:65:0x00ef, B:67:0x00f7, B:38:0x0093, B:41:0x00a0, B:43:0x00a6, B:44:0x00aa, B:46:0x00b0, B:47:0x00b4, B:49:0x00c0), top: B:180:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:174:0x0330 A[Catch: Exception -> 0x002d, TryCatch #0 {Exception -> 0x002d, blocks: (B:7:0x001b, B:9:0x0021, B:13:0x0031, B:16:0x0038, B:20:0x0040, B:23:0x004b, B:25:0x0056, B:26:0x0059, B:29:0x0075, B:33:0x0080, B:40:0x009a, B:51:0x00c5, B:69:0x00fd, B:71:0x010b, B:75:0x0115, B:89:0x013c, B:91:0x0144, B:92:0x0147, B:94:0x014d, B:96:0x0157, B:97:0x015e, B:99:0x0164, B:101:0x016a, B:102:0x0170, B:105:0x017a, B:107:0x0187, B:109:0x0191, B:113:0x01a0, B:115:0x01a7, B:118:0x01c4, B:119:0x01dd, B:122:0x01e5, B:125:0x01f1, B:128:0x01f8, B:130:0x0203, B:132:0x0213, B:133:0x0223, B:136:0x022b, B:139:0x0238, B:141:0x023e, B:143:0x0247, B:146:0x0251, B:148:0x025a, B:152:0x0287, B:154:0x028d, B:156:0x02a0, B:157:0x02a3, B:159:0x02bf, B:161:0x02c5, B:166:0x02d5, B:168:0x031d, B:170:0x0323, B:172:0x032a, B:174:0x0330, B:176:0x0336, B:150:0x0270, B:80:0x0123, B:83:0x012a, B:85:0x0130, B:87:0x0136, B:56:0x00d6, B:59:0x00dd, B:61:0x00e3, B:63:0x00e9, B:65:0x00ef, B:67:0x00f7, B:38:0x0093, B:41:0x00a0, B:43:0x00a6, B:44:0x00aa, B:46:0x00b0, B:47:0x00b4, B:49:0x00c0), top: B:180:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:175:0x0335  */
    /* JADX WARN: Code duplicated, block: B:71:0x010b A[Catch: Exception -> 0x002d, TRY_LEAVE, TryCatch #0 {Exception -> 0x002d, blocks: (B:7:0x001b, B:9:0x0021, B:13:0x0031, B:16:0x0038, B:20:0x0040, B:23:0x004b, B:25:0x0056, B:26:0x0059, B:29:0x0075, B:33:0x0080, B:40:0x009a, B:51:0x00c5, B:69:0x00fd, B:71:0x010b, B:75:0x0115, B:89:0x013c, B:91:0x0144, B:92:0x0147, B:94:0x014d, B:96:0x0157, B:97:0x015e, B:99:0x0164, B:101:0x016a, B:102:0x0170, B:105:0x017a, B:107:0x0187, B:109:0x0191, B:113:0x01a0, B:115:0x01a7, B:118:0x01c4, B:119:0x01dd, B:122:0x01e5, B:125:0x01f1, B:128:0x01f8, B:130:0x0203, B:132:0x0213, B:133:0x0223, B:136:0x022b, B:139:0x0238, B:141:0x023e, B:143:0x0247, B:146:0x0251, B:148:0x025a, B:152:0x0287, B:154:0x028d, B:156:0x02a0, B:157:0x02a3, B:159:0x02bf, B:161:0x02c5, B:166:0x02d5, B:168:0x031d, B:170:0x0323, B:172:0x032a, B:174:0x0330, B:176:0x0336, B:150:0x0270, B:80:0x0123, B:83:0x012a, B:85:0x0130, B:87:0x0136, B:56:0x00d6, B:59:0x00dd, B:61:0x00e3, B:63:0x00e9, B:65:0x00ef, B:67:0x00f7, B:38:0x0093, B:41:0x00a0, B:43:0x00a6, B:44:0x00aa, B:46:0x00b0, B:47:0x00b4, B:49:0x00c0), top: B:180:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0112  */
    /* JADX WARN: Code duplicated, block: B:77:0x011c  */
    /* JADX WARN: Code duplicated, block: B:78:0x011d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0144 A[Catch: Exception -> 0x002d, TryCatch #0 {Exception -> 0x002d, blocks: (B:7:0x001b, B:9:0x0021, B:13:0x0031, B:16:0x0038, B:20:0x0040, B:23:0x004b, B:25:0x0056, B:26:0x0059, B:29:0x0075, B:33:0x0080, B:40:0x009a, B:51:0x00c5, B:69:0x00fd, B:71:0x010b, B:75:0x0115, B:89:0x013c, B:91:0x0144, B:92:0x0147, B:94:0x014d, B:96:0x0157, B:97:0x015e, B:99:0x0164, B:101:0x016a, B:102:0x0170, B:105:0x017a, B:107:0x0187, B:109:0x0191, B:113:0x01a0, B:115:0x01a7, B:118:0x01c4, B:119:0x01dd, B:122:0x01e5, B:125:0x01f1, B:128:0x01f8, B:130:0x0203, B:132:0x0213, B:133:0x0223, B:136:0x022b, B:139:0x0238, B:141:0x023e, B:143:0x0247, B:146:0x0251, B:148:0x025a, B:152:0x0287, B:154:0x028d, B:156:0x02a0, B:157:0x02a3, B:159:0x02bf, B:161:0x02c5, B:166:0x02d5, B:168:0x031d, B:170:0x0323, B:172:0x032a, B:174:0x0330, B:176:0x0336, B:150:0x0270, B:80:0x0123, B:83:0x012a, B:85:0x0130, B:87:0x0136, B:56:0x00d6, B:59:0x00dd, B:61:0x00e3, B:63:0x00e9, B:65:0x00ef, B:67:0x00f7, B:38:0x0093, B:41:0x00a0, B:43:0x00a6, B:44:0x00aa, B:46:0x00b0, B:47:0x00b4, B:49:0x00c0), top: B:180:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:94:0x014d A[Catch: Exception -> 0x002d, TryCatch #0 {Exception -> 0x002d, blocks: (B:7:0x001b, B:9:0x0021, B:13:0x0031, B:16:0x0038, B:20:0x0040, B:23:0x004b, B:25:0x0056, B:26:0x0059, B:29:0x0075, B:33:0x0080, B:40:0x009a, B:51:0x00c5, B:69:0x00fd, B:71:0x010b, B:75:0x0115, B:89:0x013c, B:91:0x0144, B:92:0x0147, B:94:0x014d, B:96:0x0157, B:97:0x015e, B:99:0x0164, B:101:0x016a, B:102:0x0170, B:105:0x017a, B:107:0x0187, B:109:0x0191, B:113:0x01a0, B:115:0x01a7, B:118:0x01c4, B:119:0x01dd, B:122:0x01e5, B:125:0x01f1, B:128:0x01f8, B:130:0x0203, B:132:0x0213, B:133:0x0223, B:136:0x022b, B:139:0x0238, B:141:0x023e, B:143:0x0247, B:146:0x0251, B:148:0x025a, B:152:0x0287, B:154:0x028d, B:156:0x02a0, B:157:0x02a3, B:159:0x02bf, B:161:0x02c5, B:166:0x02d5, B:168:0x031d, B:170:0x0323, B:172:0x032a, B:174:0x0330, B:176:0x0336, B:150:0x0270, B:80:0x0123, B:83:0x012a, B:85:0x0130, B:87:0x0136, B:56:0x00d6, B:59:0x00dd, B:61:0x00e3, B:63:0x00e9, B:65:0x00ef, B:67:0x00f7, B:38:0x0093, B:41:0x00a0, B:43:0x00a6, B:44:0x00aa, B:46:0x00b0, B:47:0x00b4, B:49:0x00c0), top: B:180:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0157 A[Catch: Exception -> 0x002d, TryCatch #0 {Exception -> 0x002d, blocks: (B:7:0x001b, B:9:0x0021, B:13:0x0031, B:16:0x0038, B:20:0x0040, B:23:0x004b, B:25:0x0056, B:26:0x0059, B:29:0x0075, B:33:0x0080, B:40:0x009a, B:51:0x00c5, B:69:0x00fd, B:71:0x010b, B:75:0x0115, B:89:0x013c, B:91:0x0144, B:92:0x0147, B:94:0x014d, B:96:0x0157, B:97:0x015e, B:99:0x0164, B:101:0x016a, B:102:0x0170, B:105:0x017a, B:107:0x0187, B:109:0x0191, B:113:0x01a0, B:115:0x01a7, B:118:0x01c4, B:119:0x01dd, B:122:0x01e5, B:125:0x01f1, B:128:0x01f8, B:130:0x0203, B:132:0x0213, B:133:0x0223, B:136:0x022b, B:139:0x0238, B:141:0x023e, B:143:0x0247, B:146:0x0251, B:148:0x025a, B:152:0x0287, B:154:0x028d, B:156:0x02a0, B:157:0x02a3, B:159:0x02bf, B:161:0x02c5, B:166:0x02d5, B:168:0x031d, B:170:0x0323, B:172:0x032a, B:174:0x0330, B:176:0x0336, B:150:0x0270, B:80:0x0123, B:83:0x012a, B:85:0x0130, B:87:0x0136, B:56:0x00d6, B:59:0x00dd, B:61:0x00e3, B:63:0x00e9, B:65:0x00ef, B:67:0x00f7, B:38:0x0093, B:41:0x00a0, B:43:0x00a6, B:44:0x00aa, B:46:0x00b0, B:47:0x00b4, B:49:0x00c0), top: B:180:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0164 A[Catch: Exception -> 0x002d, TryCatch #0 {Exception -> 0x002d, blocks: (B:7:0x001b, B:9:0x0021, B:13:0x0031, B:16:0x0038, B:20:0x0040, B:23:0x004b, B:25:0x0056, B:26:0x0059, B:29:0x0075, B:33:0x0080, B:40:0x009a, B:51:0x00c5, B:69:0x00fd, B:71:0x010b, B:75:0x0115, B:89:0x013c, B:91:0x0144, B:92:0x0147, B:94:0x014d, B:96:0x0157, B:97:0x015e, B:99:0x0164, B:101:0x016a, B:102:0x0170, B:105:0x017a, B:107:0x0187, B:109:0x0191, B:113:0x01a0, B:115:0x01a7, B:118:0x01c4, B:119:0x01dd, B:122:0x01e5, B:125:0x01f1, B:128:0x01f8, B:130:0x0203, B:132:0x0213, B:133:0x0223, B:136:0x022b, B:139:0x0238, B:141:0x023e, B:143:0x0247, B:146:0x0251, B:148:0x025a, B:152:0x0287, B:154:0x028d, B:156:0x02a0, B:157:0x02a3, B:159:0x02bf, B:161:0x02c5, B:166:0x02d5, B:168:0x031d, B:170:0x0323, B:172:0x032a, B:174:0x0330, B:176:0x0336, B:150:0x0270, B:80:0x0123, B:83:0x012a, B:85:0x0130, B:87:0x0136, B:56:0x00d6, B:59:0x00dd, B:61:0x00e3, B:63:0x00e9, B:65:0x00ef, B:67:0x00f7, B:38:0x0093, B:41:0x00a0, B:43:0x00a6, B:44:0x00aa, B:46:0x00b0, B:47:0x00b4, B:49:0x00c0), top: B:180:0x001b }] */
    public final CJRHomePageItem zDWsfFRp(DeepLinkData deepLinkData) {
        String str;
        boolean z10;
        boolean z11;
        int i10;
        Object obj;
        boolean z12;
        int i11;
        Object obj2;
        boolean z13;
        String str2;
        boolean z14;
        boolean z15;
        Bundle mBundle;
        Bundle mBundle2;
        String string;
        String mDeepLinkUrl;
        Set<String> queryParameterNames;
        String str3;
        String queryParameter;
        String queryParameter2;
        String strJdF33N;
        boolean z16;
        int i12;
        Object obj3;
        String str4 = "url";
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        if (deepLinkData.getMDeepLinkUrl() == null && deepLinkData.getMUrlType() == null) {
            return null;
        }
        try {
            String mDeepLinkUrl2 = deepLinkData.getMDeepLinkUrl();
            String strReplace$default = mDeepLinkUrl2 != null ? StringsKt.replace$default(mDeepLinkUrl2, Typography.dollar, Typography.amp, false, 4, (Object) null) : null;
            Uri uri = Uri.parse(strReplace$default);
            if (uri == null) {
                return null;
            }
            String queryParameter3 = uri.getQueryParameter("url");
            if (queryParameter3 != null) {
                strReplace$default = queryParameter3;
            }
            String mUrlType = deepLinkData.getMUrlType();
            if (TextUtils.isEmpty(mUrlType)) {
                return null;
            }
            CJRHomePageItem cJRHomePageItem = new CJRHomePageItem();
            if (!TextUtils.isEmpty(strReplace$default)) {
                cJRHomePageItem.setUrl(strReplace$default);
            }
            cJRHomePageItem.setDeeplink(deepLinkData.getMDeepLinkUrl());
            cJRHomePageItem.setUrlType(mUrlType);
            if (StringsKt.equals(mUrlType, "utility", true) || StringsKt.equals(mUrlType, p497q7.SFMiYa.URL_TYPE_CREDIT_CARD, true)) {
                str = strReplace$default;
                String queryParameter4 = uri.getQueryParameter("title");
                if (!TextUtils.isEmpty(queryParameter4)) {
                    cJRHomePageItem.setName(queryParameter4);
                }
            } else {
                if (mUrlType != null) {
                    str = strReplace$default;
                    i12 = 2;
                    obj3 = null;
                    z16 = true;
                    if (StringsKt.contains$default((CharSequence) mUrlType, (CharSequence) "prepaid", false, 2, (Object) null)) {
                    }
                    cJRHomePageItem.setName(p497q7.SFMiYa.MOBILE_TYPE);
                } else {
                    str = strReplace$default;
                    z16 = true;
                    i12 = 2;
                    obj3 = null;
                }
                if (mUrlType != null && StringsKt.contains$default((CharSequence) mUrlType, (CharSequence) "postpaid", false, i12, obj3) == z16) {
                    cJRHomePageItem.setName(p497q7.SFMiYa.MOBILE_TYPE);
                } else if (StringsKt.equals(mUrlType, "dth", z16)) {
                    cJRHomePageItem.setName("dth");
                } else if (StringsKt.equals("automatic", mUrlType, z16)) {
                    cJRHomePageItem.setName("automatic");
                }
            }
            if (mUrlType != null) {
                z10 = false;
                i10 = 2;
                obj = null;
                z11 = true;
                if (StringsKt.contains$default((CharSequence) mUrlType, (CharSequence) "prepaid", false, 2, (Object) null)) {
                }
                strJdF33N = net.one97.paytm.utils.PGzD6265.jdF33N(cJRHomePageItem);
                if (p497q7.Lx1jI.lfkSI(strJdF33N).booleanValue()) {
                    cJRHomePageItem.setCategoryId(strJdF33N);
                }
                if (mUrlType != null) {
                    z12 = false;
                    i11 = 2;
                    obj2 = null;
                    z13 = true;
                    if (StringsKt.contains$default((CharSequence) mUrlType, (CharSequence) "prepaid", false, 2, (Object) null)) {
                    }
                    queryParameter = uri.getQueryParameter("label");
                    if (queryParameter != null) {
                        cJRHomePageItem.setLabel(queryParameter);
                    }
                    if (uri.getQueryParameter("related_category") != null) {
                        queryParameter2 = uri.getQueryParameter("related_category");
                        if (net.one97.paytm.utils.U080F.eszJ2B0a(queryParameter2) != null) {
                            cJRHomePageItem.setRelatedCategories(net.one97.paytm.utils.U080F.eszJ2B0a(queryParameter2));
                        }
                    }
                    if (!TextUtils.isEmpty(str) || (queryParameterNames = uri.getQueryParameterNames()) == null) {
                        str2 = str;
                    } else {
                        String strSubstring = str;
                        for (String str5 : queryParameterNames) {
                            if (!StringsKt.equals(str5, str4, true)) {
                                String queryParameter5 = uri.getQueryParameter(str5);
                                if (StringsKt.equals(str5, "related_category", true)) {
                                    queryParameter5 = URLEncoder.encode(queryParameter5, Constants.PROTOCOL_CHARSET);
                                }
                                if (strSubstring != null) {
                                    str3 = str4;
                                    if (StringsKt.contains$default((CharSequence) strSubstring, (CharSequence) "?", false, 2, (Object) null)) {
                                        strSubstring = strSubstring + "&" + str5 + p497q7.SFMiYa.EQUAL_TO + queryParameter5;
                                    }
                                    str4 = str3;
                                } else {
                                    str3 = str4;
                                }
                                strSubstring = strSubstring + "?" + str5 + p497q7.SFMiYa.EQUAL_TO + queryParameter5;
                                str4 = str3;
                            }
                        }
                        if (!TextUtils.isEmpty(strSubstring) && strSubstring != null && StringsKt.contains$default((CharSequence) strSubstring, (CharSequence) "&", false, 2, (Object) null) && (strSubstring == null || !StringsKt.contains$default((CharSequence) strSubstring, (CharSequence) "?", false, 2, (Object) null))) {
                            strSubstring = new Regex("&").replaceFirst(strSubstring, "?");
                        }
                        if (strSubstring != null && strSubstring.charAt(strSubstring.length() - 1) == '/') {
                            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        }
                        if (TextUtils.isEmpty(strSubstring) || ((strSubstring != null && StringsKt.contains$default((CharSequence) strSubstring, (CharSequence) "versionidentifier", false, 2, (Object) null)) || TextUtils.isEmpty(mUrlType) || StringsKt.equals(mUrlType, p497q7.SFMiYa.URL_TYPE_TRAIN_ORDER_SUMMARY, true) || StringsKt.equals(mUrlType, p497q7.SFMiYa.URL_TYPE_TRAIN_NEW_ORDER_SUMMARY, true))) {
                            str2 = strSubstring;
                        } else {
                            str2 = (strSubstring == null || !StringsKt.contains$default((CharSequence) strSubstring, (CharSequence) "?", false, 2, (Object) null)) ? strSubstring + "?versionidentifier=1" : strSubstring + "&versionidentifier=1";
                        }
                        cJRHomePageItem.setUrl(str2);
                    }
                    if (StringsKt.equals("1", Uri.parse(str2).getQueryParameter("isAppLink"), true)) {
                        cJRHomePageItem.setAppLink(true);
                    }
                    cJRHomePageItem.setPushPromoCode(uri.getQueryParameter("promo_code"));
                    cJRHomePageItem.setPushProductId(uri.getQueryParameter("product_id"));
                    if (TextUtils.isEmpty(deepLinkData.getMDeepLinkUrl()) && (mDeepLinkUrl = deepLinkData.getMDeepLinkUrl()) != null) {
                        z14 = false;
                        if (StringsKt.startsWith$default(mDeepLinkUrl, "paytmmp://", false, 2, (Object) null)) {
                            z15 = true;
                        }
                        cJRHomePageItem.setDeepLinking(z15);
                        cJRHomePageItem.setPushRechargeNumber(uri.getQueryParameter("recharge_number"));
                        cJRHomePageItem.setPushRechargeAmount(uri.getQueryParameter("price"));
                        cJRHomePageItem.setPushRechargePromo(uri.getQueryParameter(p497q7.SFMiYa.PUSH_RECHARGE_PROMO));
                        cJRHomePageItem.setPushRechargeRoaming(uri.getQueryParameter(p497q7.SFMiYa.ROAMING_ENABLED));
                        cJRHomePageItem.setVertical(uri.getQueryParameter(net.one97.paytm.scanner.utils.MY3jR.aXYSYCVY));
                        cJRHomePageItem.setMtTitle(uri.getQueryParameter(net.one97.paytm.scanner.utils.MY3jR.zDWsfFRp));
                        cJRHomePageItem.setVerticalId(uri.getQueryParameter(p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID));
                        if (deepLinkData.getMBundle() != null && (mBundle = deepLinkData.getMBundle()) != null && mBundle.containsKey("origin")) {
                            mBundle2 = deepLinkData.getMBundle();
                            if (mBundle2 != null) {
                                string = mBundle2.getString("origin");
                            } else {
                                string = null;
                            }
                            cJRHomePageItem.setOrigin(string);
                        }
                        return cJRHomePageItem;
                    }
                    z14 = false;
                    z15 = z14;
                    cJRHomePageItem.setDeepLinking(z15);
                    cJRHomePageItem.setPushRechargeNumber(uri.getQueryParameter("recharge_number"));
                    cJRHomePageItem.setPushRechargeAmount(uri.getQueryParameter("price"));
                    cJRHomePageItem.setPushRechargePromo(uri.getQueryParameter(p497q7.SFMiYa.PUSH_RECHARGE_PROMO));
                    cJRHomePageItem.setPushRechargeRoaming(uri.getQueryParameter(p497q7.SFMiYa.ROAMING_ENABLED));
                    cJRHomePageItem.setVertical(uri.getQueryParameter(net.one97.paytm.scanner.utils.MY3jR.aXYSYCVY));
                    cJRHomePageItem.setMtTitle(uri.getQueryParameter(net.one97.paytm.scanner.utils.MY3jR.zDWsfFRp));
                    cJRHomePageItem.setVerticalId(uri.getQueryParameter(p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID));
                    if (deepLinkData.getMBundle() != null) {
                        mBundle2 = deepLinkData.getMBundle();
                        if (mBundle2 != null) {
                            string = mBundle2.getString("origin");
                        } else {
                            string = null;
                        }
                        cJRHomePageItem.setOrigin(string);
                    }
                    return cJRHomePageItem;
                }
                z12 = false;
                i11 = 2;
                obj2 = null;
                z13 = true;
                if ((mUrlType == null && StringsKt.contains$default(mUrlType, "postpaid", z12, i11, obj2) == z13) || StringsKt.equals(mUrlType, "utility", z13) || StringsKt.equals(mUrlType, p497q7.SFMiYa.URL_TYPE_CREDIT_CARD, z13) || StringsKt.equals("automatic", mUrlType, z13)) {
                    queryParameter = uri.getQueryParameter("label");
                    if (queryParameter != null) {
                        cJRHomePageItem.setLabel(queryParameter);
                    }
                    if (uri.getQueryParameter("related_category") != null) {
                        queryParameter2 = uri.getQueryParameter("related_category");
                        if (net.one97.paytm.utils.U080F.eszJ2B0a(queryParameter2) != null) {
                            cJRHomePageItem.setRelatedCategories(net.one97.paytm.utils.U080F.eszJ2B0a(queryParameter2));
                        }
                    }
                }
                if (TextUtils.isEmpty(str)) {
                    str2 = str;
                } else {
                    str2 = str;
                }
                if (StringsKt.equals("1", Uri.parse(str2).getQueryParameter("isAppLink"), true)) {
                    cJRHomePageItem.setAppLink(true);
                }
                cJRHomePageItem.setPushPromoCode(uri.getQueryParameter("promo_code"));
                cJRHomePageItem.setPushProductId(uri.getQueryParameter("product_id"));
                if (TextUtils.isEmpty(deepLinkData.getMDeepLinkUrl())) {
                    z14 = false;
                    z15 = z14;
                } else {
                    z14 = false;
                    z15 = z14;
                }
                cJRHomePageItem.setDeepLinking(z15);
                cJRHomePageItem.setPushRechargeNumber(uri.getQueryParameter("recharge_number"));
                cJRHomePageItem.setPushRechargeAmount(uri.getQueryParameter("price"));
                cJRHomePageItem.setPushRechargePromo(uri.getQueryParameter(p497q7.SFMiYa.PUSH_RECHARGE_PROMO));
                cJRHomePageItem.setPushRechargeRoaming(uri.getQueryParameter(p497q7.SFMiYa.ROAMING_ENABLED));
                cJRHomePageItem.setVertical(uri.getQueryParameter(net.one97.paytm.scanner.utils.MY3jR.aXYSYCVY));
                cJRHomePageItem.setMtTitle(uri.getQueryParameter(net.one97.paytm.scanner.utils.MY3jR.zDWsfFRp));
                cJRHomePageItem.setVerticalId(uri.getQueryParameter(p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID));
                if (deepLinkData.getMBundle() != null) {
                    mBundle2 = deepLinkData.getMBundle();
                    if (mBundle2 != null) {
                        string = mBundle2.getString("origin");
                    } else {
                        string = null;
                    }
                    cJRHomePageItem.setOrigin(string);
                }
                return cJRHomePageItem;
            }
            z10 = false;
            z11 = true;
            i10 = 2;
            obj = null;
            if ((mUrlType != null && StringsKt.contains$default(mUrlType, "postpaid", z10, i10, obj) == z11) || StringsKt.equals(mUrlType, "utility", z11) || StringsKt.equals(mUrlType, "dth", z11) || StringsKt.equals(mUrlType, p497q7.SFMiYa.URL_TYPE_CREDIT_CARD, z11) || StringsKt.equals(mUrlType, "challan", z11) || StringsKt.equals("automatic", mUrlType, z11)) {
                strJdF33N = net.one97.paytm.utils.PGzD6265.jdF33N(cJRHomePageItem);
                if (p497q7.Lx1jI.lfkSI(strJdF33N).booleanValue()) {
                    cJRHomePageItem.setCategoryId(strJdF33N);
                }
            }
            if (mUrlType != null) {
                z12 = false;
                i11 = 2;
                obj2 = null;
                z13 = true;
                if (StringsKt.contains$default((CharSequence) mUrlType, (CharSequence) "prepaid", false, 2, (Object) null)) {
                }
                queryParameter = uri.getQueryParameter("label");
                if (queryParameter != null) {
                    cJRHomePageItem.setLabel(queryParameter);
                }
                if (uri.getQueryParameter("related_category") != null) {
                    queryParameter2 = uri.getQueryParameter("related_category");
                    if (net.one97.paytm.utils.U080F.eszJ2B0a(queryParameter2) != null) {
                        cJRHomePageItem.setRelatedCategories(net.one97.paytm.utils.U080F.eszJ2B0a(queryParameter2));
                    }
                }
                if (TextUtils.isEmpty(str)) {
                    str2 = str;
                } else {
                    str2 = str;
                }
                if (StringsKt.equals("1", Uri.parse(str2).getQueryParameter("isAppLink"), true)) {
                    cJRHomePageItem.setAppLink(true);
                }
                cJRHomePageItem.setPushPromoCode(uri.getQueryParameter("promo_code"));
                cJRHomePageItem.setPushProductId(uri.getQueryParameter("product_id"));
                if (TextUtils.isEmpty(deepLinkData.getMDeepLinkUrl())) {
                    z14 = false;
                    z15 = z14;
                } else {
                    z14 = false;
                    z15 = z14;
                }
                cJRHomePageItem.setDeepLinking(z15);
                cJRHomePageItem.setPushRechargeNumber(uri.getQueryParameter("recharge_number"));
                cJRHomePageItem.setPushRechargeAmount(uri.getQueryParameter("price"));
                cJRHomePageItem.setPushRechargePromo(uri.getQueryParameter(p497q7.SFMiYa.PUSH_RECHARGE_PROMO));
                cJRHomePageItem.setPushRechargeRoaming(uri.getQueryParameter(p497q7.SFMiYa.ROAMING_ENABLED));
                cJRHomePageItem.setVertical(uri.getQueryParameter(net.one97.paytm.scanner.utils.MY3jR.aXYSYCVY));
                cJRHomePageItem.setMtTitle(uri.getQueryParameter(net.one97.paytm.scanner.utils.MY3jR.zDWsfFRp));
                cJRHomePageItem.setVerticalId(uri.getQueryParameter(p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID));
                if (deepLinkData.getMBundle() != null) {
                    mBundle2 = deepLinkData.getMBundle();
                    if (mBundle2 != null) {
                        string = mBundle2.getString("origin");
                    } else {
                        string = null;
                    }
                    cJRHomePageItem.setOrigin(string);
                }
                return cJRHomePageItem;
            }
            z12 = false;
            i11 = 2;
            obj2 = null;
            z13 = true;
            if (mUrlType == null) {
                queryParameter = uri.getQueryParameter("label");
                if (queryParameter != null) {
                    cJRHomePageItem.setLabel(queryParameter);
                }
                if (uri.getQueryParameter("related_category") != null) {
                    queryParameter2 = uri.getQueryParameter("related_category");
                    if (net.one97.paytm.utils.U080F.eszJ2B0a(queryParameter2) != null) {
                        cJRHomePageItem.setRelatedCategories(net.one97.paytm.utils.U080F.eszJ2B0a(queryParameter2));
                    }
                }
            } else {
                queryParameter = uri.getQueryParameter("label");
                if (queryParameter != null) {
                    cJRHomePageItem.setLabel(queryParameter);
                }
                if (uri.getQueryParameter("related_category") != null) {
                    queryParameter2 = uri.getQueryParameter("related_category");
                    if (net.one97.paytm.utils.U080F.eszJ2B0a(queryParameter2) != null) {
                        cJRHomePageItem.setRelatedCategories(net.one97.paytm.utils.U080F.eszJ2B0a(queryParameter2));
                    }
                }
            }
            if (TextUtils.isEmpty(str)) {
                str2 = str;
            } else {
                str2 = str;
            }
            if (StringsKt.equals("1", Uri.parse(str2).getQueryParameter("isAppLink"), true)) {
                cJRHomePageItem.setAppLink(true);
            }
            cJRHomePageItem.setPushPromoCode(uri.getQueryParameter("promo_code"));
            cJRHomePageItem.setPushProductId(uri.getQueryParameter("product_id"));
            if (TextUtils.isEmpty(deepLinkData.getMDeepLinkUrl())) {
                z14 = false;
                z15 = z14;
            } else {
                z14 = false;
                z15 = z14;
            }
            cJRHomePageItem.setDeepLinking(z15);
            cJRHomePageItem.setPushRechargeNumber(uri.getQueryParameter("recharge_number"));
            cJRHomePageItem.setPushRechargeAmount(uri.getQueryParameter("price"));
            cJRHomePageItem.setPushRechargePromo(uri.getQueryParameter(p497q7.SFMiYa.PUSH_RECHARGE_PROMO));
            cJRHomePageItem.setPushRechargeRoaming(uri.getQueryParameter(p497q7.SFMiYa.ROAMING_ENABLED));
            cJRHomePageItem.setVertical(uri.getQueryParameter(net.one97.paytm.scanner.utils.MY3jR.aXYSYCVY));
            cJRHomePageItem.setMtTitle(uri.getQueryParameter(net.one97.paytm.scanner.utils.MY3jR.zDWsfFRp));
            cJRHomePageItem.setVerticalId(uri.getQueryParameter(p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID));
            if (deepLinkData.getMBundle() != null) {
                mBundle2 = deepLinkData.getMBundle();
                if (mBundle2 != null) {
                    string = mBundle2.getString("origin");
                } else {
                    string = null;
                }
                cJRHomePageItem.setOrigin(string);
            }
            return cJRHomePageItem;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public final void zPJpxWz(Context context, DeepLinkData deepLinkData) throws JSONException {
        Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
        if (mDeepLinkUri != null) {
            Set<String> queryParameterNames = mDeepLinkUri.getQueryParameterNames();
            if (queryParameterNames != null && !queryParameterNames.isEmpty()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (String str : queryParameterNames) {
                    String queryParameter = mDeepLinkUri.getQueryParameter(str);
                    if (queryParameter != null && !TextUtils.isEmpty(queryParameter)) {
                        linkedHashMap.put(str, queryParameter);
                    }
                }
                if (!linkedHashMap.isEmpty()) {
                    net.one97.paytm.recharge.common.utils.ZQB7k.bsO5Vo(context, linkedHashMap);
                    return;
                }
            }
            if (queryParameterNames != null && !queryParameterNames.isEmpty() && queryParameterNames.contains("recharge_number") && !TextUtils.isEmpty(mDeepLinkUri.getQueryParameter("recharge_number"))) {
                String queryParameter2 = mDeepLinkUri.getQueryParameter("recharge_number");
                net.one97.paytm.recharge.common.utils.ZQB7k.n84TFkA9(context, queryParameter2 != null ? queryParameter2 : "");
                return;
            }
        }
        net.one97.paytm.recharge.common.utils.ZQB7k.n84TFkA9(context, "");
    }

    public final void eImdmIyv(Context context) {
        String strSMxPLer;
        if (p497q7.VVpVRy.osx7Pl0E(context.getApplicationContext()) && (strSMxPLer = GTMLoader.eszJ2B0a.sMxPLer()) != null) {
            String str = strSMxPLer + p497q7.Bv3FS.eLbhX59K(context, false);
            p451om.AAnYcst aAnYcstRtsRj = p481pm.AAnYcst.eszJ2B0a.rtsRj();
            p451om.LNd998w lNd998wRjljd6i = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i == null) {
                lNd998wRjljd6i = new p451om.LNd998w(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null);
            }
            aAnYcstRtsRj.n84TFkA9(lNd998wRjljd6i);
            p451om.LNd998w lNd998wRjljd6i2 = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i2 != null) {
                lNd998wRjljd6i2.oyaOvpOs("frequent_api");
            }
            p451om.LNd998w lNd998wRjljd6i3 = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i3 != null) {
                lNd998wRjljd6i3.q1ORKN(lqJkkIVotwJU.oSXEXuvY);
            }
            p451om.LNd998w lNd998wRjljd6i4 = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i4 != null) {
                lNd998wRjljd6i4.zPJpxWz("FETCH_RECENTS");
            }
            if (p497q7.LNd998w.dhljW(context) && URLUtil.isValidUrl(str)) {
                Nl.LNd998w.zDWsfFRp(context).eszJ2B0a(new Nl.AAnYcst("frequent_api", str.toString(), new RFQ3AA8(context), new CJRFrequentOrderList(), p497q7.Lx1jI.nZaGFW(context), aAnYcstRtsRj));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements net.one97.paytm.recharge.common.utils.VI3TfJlk.RFQ3AA8 {
        public final /* synthetic */ Activity aXYSYCVY;
        public final /* synthetic */ H5Event eszJ2B0a;

        public MY3jR(H5Event h5Event, Activity activity) {
            this.eszJ2B0a = h5Event;
            this.aXYSYCVY = activity;
        }

        @Override // net.one97.paytm.recharge.common.utils.VI3TfJlk.RFQ3AA8
        public void eszJ2B0a(CJRUtilityLocationModel cJRUtilityLocationModel) throws JSONException {
            Activity activity = this.aXYSYCVY;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("state", cJRUtilityLocationModel != null ? cJRUtilityLocationModel.getState() : null);
            jSONObject.put("city", cJRUtilityLocationModel != null ? cJRUtilityLocationModel.getCity() : null);
            jSONObject.put("locationFetched", true);
            PhoenixManager.sendDataOnSubscribeEvent(RechargeAndUtilityDeepLinkHandler.eszJ2B0a.ivfTYNl(), jSONObject, activity);
        }

        @Override // net.one97.paytm.recharge.common.utils.VI3TfJlk.RFQ3AA8
        public void aXYSYCVY() {
        }

        @Override // net.one97.paytm.recharge.common.utils.VI3TfJlk.RFQ3AA8
        public void eLbhX59K(String str, String str2) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Ml.JQAVH {
        public final /* synthetic */ Context njNibPNp;

        public RFQ3AA8(Context context) {
            this.njNibPNp = context;
        }

        @Override // Ml.JQAVH
        public void pz7TsV(String tag, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (obj instanceof p451om.AAnYcst) {
                p451om.AAnYcst aAnYcst = (p451om.AAnYcst) obj;
                aAnYcst.rJCQt16(networkCustomError != null ? Integer.valueOf(networkCustomError.getStatusCode()).toString() : null);
                aAnYcst.c1pvtY(networkCustomError != null ? networkCustomError.getUrl() : null);
                new net.one97.paytm.recharge.EY5bX().sendEventToPaytmAnalytics(aAnYcst, this.njNibPNp);
                if (CJRRechargeUtilities.INSTANCE.isAuthError(networkCustomError)) {
                    OauthModule.rJCQt16(new MY3jR(this.njNibPNp), "RECHARGES");
                }
            }
        }

        @Override // Ml.JQAVH
        public void sisiEl(String tag, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Context applicationContext = this.njNibPNp.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type net.one97.paytm.app.CJRJarvisApplication");
            Intrinsics.checkNotNull(iJRPaytmDataModel, "null cannot be cast to non-null type net.one97.paytm.common.entity.recharge.CJRFrequentOrderList");
            ((CJRJarvisApplication) applicationContext).setFrequentOrderList((CJRFrequentOrderList) iJRPaytmDataModel);
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements p497q7.XbU7b {
            public final /* synthetic */ Context eszJ2B0a;

            public MY3jR(Context context) {
                this.eszJ2B0a = context;
            }

            public static final void aXYSYCVY(Context context) {
                aedbszp.MY3jR.aXYSYCVY(context).zDWsfFRp(new Intent(RechargeLoginBroadcastReciever.INSTANCE.eszJ2B0a()));
            }

            @Override // p497q7.XbU7b
            public void onFailure(p497q7.N1vNRFSd data) {
                Intrinsics.checkNotNullParameter(data, "data");
                Handler handler = new Handler();
                final Context context = this.eszJ2B0a;
                handler.postDelayed(new Runnable() { // from class: net.one97.paytm.deeplink.AjKBk
                    @Override // java.lang.Runnable
                    public final void run() {
                        RechargeAndUtilityDeepLinkHandler.RFQ3AA8.MY3jR.aXYSYCVY(context);
                    }
                }, 2000L);
            }

            @Override // p497q7.XbU7b
            public void onSuccess(boolean z10) {
            }
        }
    }
}
