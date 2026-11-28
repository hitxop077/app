package net.one97.paytm.recharge;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.google.gson.Gson;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.CJRRechargeCart;
import net.one97.paytm.common.entity.recharge.CJRRechargePayment;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.instruments.upipush.pojo.VpaFetch;
import net.one97.paytm.recharge.common.utils.Qq2TyU2J;
import net.one97.paytm.recharge.common.utils.ZQB7k;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.utils.O0DWnU;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class N1vNRFSd implements ud.RFQ3AA8.AAnYcst {
    public final String aXYSYCVY;
    public final Context eszJ2B0a;
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static final int zDWsfFRp = 8;
    public static final String ivfTYNl = "rechargeCart";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY() {
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("cityBusH5Url", "");
            if (TextUtils.isEmpty(strKHUok5hr)) {
                strKHUok5hr = p480pl.MY3jR.mTWLV() ? "https://staging.paytm.com/city-bus" : "https://paytm.com/city-bus";
            }
            Intrinsics.checkNotNull(strKHUok5hr);
            return strKHUok5hr;
        }

        public final String bsO5Vo() {
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("h5_ru_utility_url", "");
            if (TextUtils.isEmpty(strKHUok5hr)) {
                strKHUok5hr = "https://webappsstatic.paytm.com/h5rechargeutility/v1/index.html";
            }
            Intrinsics.checkNotNull(strKHUok5hr);
            return strKHUok5hr;
        }

        public final String c1pvtY() {
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("h5_utility_url", "");
            if (TextUtils.isEmpty(strKHUok5hr)) {
                strKHUok5hr = p480pl.MY3jR.mTWLV() ? "https://staging.paytm.com/h5rechargeutility/staging/index.html" : "https://paytm.com/h5rechargeutility/beta/index.html";
            }
            Intrinsics.checkNotNull(strKHUok5hr);
            return strKHUok5hr;
        }

        public final String dUI84() {
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("h5_fastag_AppUniqueId", "");
            if (TextUtils.isEmpty(strKHUok5hr)) {
                strKHUok5hr = "9a4dd0f1ace8d7abbb3b9fb41b7af84d38cdf30a";
            }
            Intrinsics.checkNotNull(strKHUok5hr);
            return strKHUok5hr;
        }

        public final String eImdmIyv() {
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("h5_my_monthly_payment_AppUniqueId", "");
            if (TextUtils.isEmpty(strKHUok5hr)) {
                strKHUok5hr = "e997d4b57b7da2c48b6a76193a87f3eb956044d0";
            }
            Intrinsics.checkNotNull(strKHUok5hr);
            return strKHUok5hr;
        }

        public final String eLbhX59K() {
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("cityBusH5AId", "77a7aa36c00e469482a6219004fde717");
            Intrinsics.checkNotNull(strKHUok5hr);
            return strKHUok5hr;
        }

        public final String eTQUrp() {
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("h5_ott_subscription_AppUniqueId", "");
            if (TextUtils.isEmpty(strKHUok5hr)) {
                strKHUok5hr = "53677fc628566a71d23900a0b22eb577ac517036";
            }
            Intrinsics.checkNotNull(strKHUok5hr);
            return strKHUok5hr;
        }

        public final String eszJ2B0a() {
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("cityBusH5OrderSummaryUrl", "");
            if (TextUtils.isEmpty(strKHUok5hr)) {
                strKHUok5hr = p480pl.MY3jR.mTWLV() ? "https://staging.paytm.com/city-bus/orderSummary/" : "https://paytm.com/city-bus/orderSummary/";
            }
            Intrinsics.checkNotNull(strKHUok5hr);
            return strKHUok5hr;
        }

        public final void gA0EO(Activity activity, Bundle bundle, String targetKey) {
            CJRRechargeCart cJRRechargeCart;
            HashMap map;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(targetKey, "targetKey");
            try {
                CJRRechargePayment cJRRechargePayment = new CJRRechargePayment();
                if (!bundle.containsKey("checkoutResponse")) {
                    CJRRechargeUtilities.INSTANCE.debugLog("checkout response is required for " + targetKey);
                    return;
                }
                try {
                    Object obj = bundle.get("checkoutResponse");
                    Intrinsics.checkNotNull(obj);
                    cJRRechargePayment.parseJSONObject(obj.toString());
                } catch (Exception unused) {
                }
                if (!bundle.containsKey("verifyResponse")) {
                    CJRRechargeUtilities.INSTANCE.debugLog("verify response is required for " + targetKey);
                    return;
                }
                try {
                    Gson gson = new Gson();
                    Object obj2 = bundle.get("verifyResponse");
                    Intrinsics.checkNotNull(obj2);
                    cJRRechargeCart = (CJRRechargeCart) gson.fromJson(obj2.toString(), CJRRechargeCart.class);
                } catch (Exception unused2) {
                    cJRRechargeCart = null;
                }
                if (cJRRechargeCart == null) {
                    return;
                }
                if (!bundle.containsKey("events")) {
                    CJRRechargeUtilities.INSTANCE.debugLog("events response is required for " + targetKey);
                    return;
                }
                try {
                    Gson gson2 = new Gson();
                    Object obj3 = bundle.get("events");
                    Intrinsics.checkNotNull(obj3);
                    map = (HashMap) gson2.fromJson(obj3.toString(), (Class) new HashMap().getClass());
                } catch (Exception unused3) {
                    map = null;
                }
                if (cJRRechargeCart.getCart() != null && cJRRechargeCart.getCart().getPromoMetaData() != null) {
                    cJRRechargeCart.getCart().setPromoMetaData(null);
                }
                net.one97.paytm.recharge.common.utils.MY3jR.eszJ2B0a.dUI84(activity, cJRRechargePayment, cJRRechargeCart, map, null, null, null);
            } catch (Exception e10) {
                CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
                cJRRechargeUtilities.debugLog("Unable to get " + targetKey + " payment options");
                cJRRechargeUtilities.debugLogExceptions(e10);
            }
        }

        public final String ivfTYNl() {
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("h5_donation_AppUniqueId", "");
            Intrinsics.checkNotNullExpressionValue(strKHUok5hr, "getString(...)");
            return strKHUok5hr;
        }

        public final String jAM6dcNA() {
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("h5_mobile_AppUniqueId", "");
            if (TextUtils.isEmpty(strKHUok5hr)) {
                strKHUok5hr = "1bd09aff5e7e49498a4cc320d68b148a";
            }
            Intrinsics.checkNotNull(strKHUok5hr);
            return strKHUok5hr;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v7, types: [T, java.lang.Object] */
        public final void jdF33N(Activity activity, Bundle bundle, String targetKey) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(targetKey, "targetKey");
            try {
                CJRRechargePayment cJRRechargePayment = new CJRRechargePayment();
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                try {
                    if (!bundle.containsKey("response")) {
                        CJRRechargeUtilities.INSTANCE.debugLog("checkout response is required for " + targetKey);
                        return;
                    }
                    try {
                        Object obj = bundle.get("response");
                        Intrinsics.checkNotNull(obj);
                        cJRRechargePayment.parseJSONObject(obj.toString());
                    } catch (Exception unused) {
                    }
                    if (!bundle.containsKey("verifyResponse")) {
                        CJRRechargeUtilities.INSTANCE.debugLog("verify response is required for " + targetKey);
                        return;
                    }
                    try {
                        Gson gson = new Gson();
                        Object obj2 = bundle.get("verifyResponse");
                        Intrinsics.checkNotNull(obj2);
                        objectRef.element = gson.fromJson(obj2.toString(), CJRRechargeCart.class);
                    } catch (Exception unused2) {
                    }
                    if (objectRef.element == 0) {
                        return;
                    }
                    Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    if (bundle.containsKey("isBankOfferEnabled")) {
                        booleanRef.element = bundle.getBoolean("isBankOfferEnabled");
                    }
                    boolean z10 = bundle.containsKey("isS2SEnabled") ? bundle.getBoolean("isS2SEnabled") : false;
                    Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                    if (bundle.containsKey("requestBody")) {
                        Object obj3 = bundle.get("requestBody");
                        if (obj3 != null && !TextUtils.isEmpty(obj3.toString())) {
                            JSONObject jSONObject = new JSONObject(obj3.toString());
                            net.one97.paytm.recharge.common.utils.ItX6BnZf.eszJ2B0a.qLLw0g(jSONObject);
                            booleanRef2.element = wtGiK9b(jSONObject);
                        }
                        return;
                    }
                    if (!z10) {
                        O0DWnU.aXYSYCVY(activity, cJRRechargePayment, new C1953MY3jR(activity, objectRef, cJRRechargePayment, booleanRef, booleanRef2, targetKey));
                    } else {
                        ZQB7k.eszJ2B0a.gA0EO((CJRRechargeCart) objectRef.element);
                        net.one97.paytm.recharge.common.utils.MY3jR.eszJ2B0a.oZ7qYn(activity, "", (CJRRechargeCart) objectRef.element, null, null, null, null, null, booleanRef.element, booleanRef2.element);
                    }
                } catch (Exception e10) {
                    e = e10;
                    CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
                    cJRRechargeUtilities.debugLog("Unable to get " + targetKey + " payment options");
                    cJRRechargeUtilities.debugLogExceptions(e);
                }
            } catch (Exception e11) {
                e = e11;
            }
        }

        public final String mK94T() {
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("h5_my_monthly_payment_url", "");
            if (TextUtils.isEmpty(strKHUok5hr)) {
                strKHUok5hr = p480pl.MY3jR.mTWLV() ? "https://staging.paytm.com/rentalservices/v1/index.html" : "https://paytm.com/rentalservices/v1/index.html";
            }
            Intrinsics.checkNotNull(strKHUok5hr);
            return strKHUok5hr;
        }

        public final String mTWLV() {
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("h5_datacard_url", "");
            if (TextUtils.isEmpty(strKHUok5hr)) {
                strKHUok5hr = "https://webappsstatic.paytm.com/h5dthrecharge/beta/index.html";
            }
            Intrinsics.checkNotNull(strKHUok5hr);
            return strKHUok5hr;
        }

        public final String n84TFkA9() {
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("h5_ru_metro_url", "");
            if (TextUtils.isEmpty(strKHUok5hr)) {
                strKHUok5hr = "https://webappsstatic.paytm.com/h5metrorecharge/v1/index.html";
            }
            Intrinsics.checkNotNull(strKHUok5hr);
            return strKHUok5hr;
        }

        public final String nyeBEo() {
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("h5_ott_subscription_url", "");
            if (TextUtils.isEmpty(strKHUok5hr)) {
                strKHUok5hr = p480pl.MY3jR.mTWLV() ? "https://staging.paytm.com/ott/v1/index.html?pageRedirectUrl=subscription-list" : "https://paytm.com/ott/v1/index.html?pageRedirectUrl=subscription-list";
            }
            Intrinsics.checkNotNull(strKHUok5hr);
            return strKHUok5hr;
        }

        public final String oZ7qYn() {
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("h5_fastag_url", "");
            if (TextUtils.isEmpty(strKHUok5hr)) {
                strKHUok5hr = p480pl.MY3jR.mTWLV() ? "https://staging.paytm.com/h5fasttag/v1/index.html" : "https://paytm.com/h5fasttag/v1/index.html";
            }
            Intrinsics.checkNotNull(strKHUok5hr);
            return strKHUok5hr;
        }

        public final String osx7Pl0E() {
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("h5_donation_url", "");
            Intrinsics.checkNotNullExpressionValue(strKHUok5hr, "getString(...)");
            return strKHUok5hr;
        }

        public final String oyaOvpOs() {
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("h5_ru_utility_AppUniqueId", "");
            if (TextUtils.isEmpty(strKHUok5hr)) {
                strKHUok5hr = "01c52f85a351412fae839f7f3b63197a";
            }
            Intrinsics.checkNotNull(strKHUok5hr);
            return strKHUok5hr;
        }

        public final String q1ORKN() {
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("h5_credit_card_url", "");
            if (TextUtils.isEmpty(strKHUok5hr)) {
                strKHUok5hr = "https://webappsstatic.paytm.com/digital-credit-card/v1/index.html";
            }
            Intrinsics.checkNotNull(strKHUok5hr);
            return strKHUok5hr;
        }

        public final String qLLw0g() {
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("h5_credit_card_AppUniqueId", "");
            if (TextUtils.isEmpty(strKHUok5hr)) {
                strKHUok5hr = "00bcaeb14557446ba465bca7d5c050e6";
            }
            Intrinsics.checkNotNull(strKHUok5hr);
            return strKHUok5hr;
        }

        public final String rJCQt16() {
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("h5_ru_metro_AppUniqueId", "");
            if (TextUtils.isEmpty(strKHUok5hr)) {
                strKHUok5hr = "01c52f85a351412fae839f7f3b63197a";
            }
            Intrinsics.checkNotNull(strKHUok5hr);
            return strKHUok5hr;
        }

        public final String rjljd6i() {
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("h5_automatic_AppUniqueId", "");
            if (TextUtils.isEmpty(strKHUok5hr)) {
                strKHUok5hr = "01c52f85a351412fae839f7f3b63197a";
            }
            Intrinsics.checkNotNull(strKHUok5hr);
            return strKHUok5hr;
        }

        public final String rtsRj() {
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("h5_mobile_url", "");
            if (TextUtils.isEmpty(strKHUok5hr)) {
                strKHUok5hr = "https://webappsstatic.paytm.com/h5dthrecharge/beta/index.html";
            }
            Intrinsics.checkNotNull(strKHUok5hr);
            return strKHUok5hr;
        }

        public final String sMxPLer() {
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("h5_automatic_AppUniqueId", "");
            if (TextUtils.isEmpty(strKHUok5hr)) {
                strKHUok5hr = "01c52f85a351412fae839f7f3b63197a";
            }
            Intrinsics.checkNotNull(strKHUok5hr);
            return strKHUok5hr;
        }

        public final String uTIfLNK0() {
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("h5_dth_AppUniqueId", "");
            if (TextUtils.isEmpty(strKHUok5hr)) {
                strKHUok5hr = "1bd09aff5e7e49498a4cc320d68b148a";
            }
            Intrinsics.checkNotNull(strKHUok5hr);
            return strKHUok5hr;
        }

        public final String uYRSwDm() {
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("h5_dth_url", "");
            if (TextUtils.isEmpty(strKHUok5hr)) {
                strKHUok5hr = "https://webappsstatic.paytm.com/h5dthrecharge/v1/index.html";
            }
            Intrinsics.checkNotNull(strKHUok5hr);
            return strKHUok5hr;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0021  */
        public final boolean wtGiK9b(JSONObject jSONObject) {
            JSONObject jSONObject2;
            JSONObject jSONObject3;
            String string;
            if (jSONObject != null) {
                try {
                    JSONArray jSONArray = jSONObject.getJSONArray("cart_items");
                    if (jSONArray == null || (jSONObject2 = jSONArray.getJSONObject(0)) == null || (jSONObject3 = jSONObject2.getJSONObject("configuration")) == null) {
                        string = null;
                    } else {
                        string = jSONObject3.getString("PnS");
                    }
                } catch (Exception unused) {
                    return false;
                }
            } else {
                string = null;
            }
            return StringsKt.equals$default(string, "1", false, 2, null);
        }

        public final String yxejkub() {
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("h5_datacard_AppUniqueId", "");
            if (TextUtils.isEmpty(strKHUok5hr)) {
                strKHUok5hr = "1bd09aff5e7e49498a4cc320d68b148a";
            }
            Intrinsics.checkNotNull(strKHUok5hr);
            return strKHUok5hr;
        }

        public final String zDWsfFRp(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String strEszJ2B0a = p497q7.LNd998w.eszJ2B0a(context, "");
            String strBzHsCEa = p497q7.Lx1jI.bzHsCEa();
            if (Uri.parse(strEszJ2B0a).getQuery() != null) {
                return strEszJ2B0a + "&client_id=" + strBzHsCEa;
            }
            return strEszJ2B0a + "?client_id=" + strBzHsCEa;
        }

        public final String zPJpxWz() {
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("h5_automatic_url", "");
            if (TextUtils.isEmpty(strKHUok5hr)) {
                strKHUok5hr = p480pl.MY3jR.mTWLV() ? "https://staging.paytm.com/automatic-subscription/v1/index.html" : "https://paytm.com/automatic-subscription/v1/index.html";
            }
            Intrinsics.checkNotNull(strKHUok5hr);
            return strKHUok5hr;
        }

        public MY3jR() {
        }

        /* JADX INFO: renamed from: net.one97.paytm.recharge.N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1953MY3jR implements FetchPayOptionsListener {
            public final /* synthetic */ String fdmP9GD;
            public final /* synthetic */ CJRRechargePayment gmzPK;
            public final /* synthetic */ Activity njNibPNp;
            public final /* synthetic */ Ref.ObjectRef vo5p9AUA;
            public final /* synthetic */ Ref.BooleanRef xINpNt2d;
            public final /* synthetic */ Ref.BooleanRef zYD7SXW6;

            public C1953MY3jR(Activity activity, Ref.ObjectRef objectRef, CJRRechargePayment cJRRechargePayment, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, String str) {
                this.njNibPNp = activity;
                this.vo5p9AUA = objectRef;
                this.gmzPK = cJRRechargePayment;
                this.zYD7SXW6 = booleanRef;
                this.xINpNt2d = booleanRef2;
                this.fdmP9GD = str;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
            public void onRequestEnd(CJPayMethodResponse cJPayMethodResponse, VpaFetch vpaFetch) {
                PaytmSDK.setResponse(cJPayMethodResponse, vpaFetch);
                try {
                    net.one97.paytm.recharge.common.utils.MY3jR.eszJ2B0a.oZ7qYn(this.njNibPNp, "", (CJRRechargeCart) this.vo5p9AUA.element, this.gmzPK, null, null, null, null, this.zYD7SXW6.element, this.xINpNt2d.element);
                } catch (Exception e10) {
                    CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
                    cJRRechargeUtilities.debugLog("Unable to navigate Payment Gateway for " + this.fdmP9GD);
                    cJRRechargeUtilities.debugLogExceptions(e10);
                }
            }

            @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
            public void onPaymentOptionsError() {
            }

            @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
            public void onRequestStart() {
            }

            @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
            public void onPaymentOptionsReceived(CJPayMethodResponse cJPayMethodResponse) {
            }

            @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
            public void onVpaReceived(VpaFetch vpaFetch) {
            }
        }
    }

    public N1vNRFSd(Context context, String verticalName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        this.eszJ2B0a = context;
        this.aXYSYCVY = verticalName;
    }

    public final String aXYSYCVY(String appManagerKey, Context context, boolean z10) {
        String str;
        Intrinsics.checkNotNullParameter(appManagerKey, "appManagerKey");
        Intrinsics.checkNotNullParameter(context, "context");
        String strDUI84 = p480pl.MY3jR.mTWLV() ? "https://staging.paytm.com/api/v1/expresscart/checkout" : "https://paytm.com/api/v1/expresscart/checkout";
        String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr(appManagerKey, strDUI84);
        if (!TextUtils.isEmpty(strKHUok5hr)) {
            strDUI84 = strKHUok5hr;
        }
        if (URLUtil.isValidUrl(strDUI84)) {
            String strEszJ2B0a = p497q7.LNd998w.eszJ2B0a(context, strDUI84);
            String strBzHsCEa = p497q7.Lx1jI.bzHsCEa();
            if (Uri.parse(strEszJ2B0a).getQuery() != null) {
                str = strEszJ2B0a + "&client_id=" + strBzHsCEa;
            } else {
                str = strEszJ2B0a + "?client_id=" + strBzHsCEa;
            }
            if (z10) {
                str = str + "&withdraw=1";
            }
            strDUI84 = Qq2TyU2J.dUI84(p497q7.Lx1jI.jAMNa31d(str, "POST"));
        }
        return strDUI84 == null ? "" : strDUI84;
    }

    public final String eLbhX59K() {
        String str = this.aXYSYCVY;
        return (Intrinsics.areEqual(str, p497q7.SFMiYa.PAYTYPE_DONATION) || Intrinsics.areEqual(str, "Fastag")) ? "v1.0" : "";
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // ud.RFQ3AA8.AAnYcst
    public void eszJ2B0a(String key, p624ud.RFQ3AA8.InterfaceC2281RFQ3AA8 interfaceC2281RFQ3AA8) {
        Intrinsics.checkNotNullParameter(key, "key");
        switch (key.hashCode()) {
            case -1638015529:
                if (key.equals("emailId")) {
                    if (interfaceC2281RFQ3AA8 != null) {
                        interfaceC2281RFQ3AA8.onResult(p497q7.LNd998w.bsO5Vo(this.eszJ2B0a));
                        return;
                    }
                    return;
                }
                break;
            case -1581184615:
                if (key.equals(p497q7.SFMiYa.KEY_CAMEL_CASE_CUSTOMER_ID)) {
                    if (interfaceC2281RFQ3AA8 != null) {
                        interfaceC2281RFQ3AA8.onResult(p497q7.LNd998w.gOqrBax(this.eszJ2B0a));
                        return;
                    }
                    return;
                }
                break;
            case -1459599807:
                if (key.equals(p497q7.SFMiYa.KEY_SIGN_UP_LAST_NAME)) {
                    if (interfaceC2281RFQ3AA8 != null) {
                        interfaceC2281RFQ3AA8.onResult(p497q7.Lx1jI.pwNLHN6(this.eszJ2B0a));
                        return;
                    }
                    return;
                }
                break;
            case -1192969641:
                if (key.equals("phoneNumber")) {
                    if (interfaceC2281RFQ3AA8 != null) {
                        interfaceC2281RFQ3AA8.onResult(p497q7.LNd998w.fk0tr(this.eszJ2B0a));
                        return;
                    }
                    return;
                }
                break;
            case -1043086647:
                if (key.equals("checkoutUrlWithSignature")) {
                    if (interfaceC2281RFQ3AA8 != null) {
                        interfaceC2281RFQ3AA8.onResult(aXYSYCVY("reactCartCheckout", this.eszJ2B0a, false));
                        return;
                    }
                    return;
                }
                break;
            case -811857536:
                if (key.equals("walletToken")) {
                    if (interfaceC2281RFQ3AA8 != null) {
                        interfaceC2281RFQ3AA8.onResult(O0DWnU.rjljd6i(this.eszJ2B0a));
                        return;
                    }
                    return;
                }
                break;
            case -85904877:
                if (key.equals("environment")) {
                    if (interfaceC2281RFQ3AA8 != null) {
                        interfaceC2281RFQ3AA8.onResult(p480pl.MY3jR.eLbhX59K());
                        return;
                    }
                    return;
                }
                break;
            case 132835675:
                if (key.equals(p497q7.SFMiYa.KEY_SIGN_UP_FIRST_NAME)) {
                    if (interfaceC2281RFQ3AA8 != null) {
                        interfaceC2281RFQ3AA8.onResult(p497q7.Lx1jI.ax4dV(this.eszJ2B0a));
                        return;
                    }
                    return;
                }
                break;
            case 695062194:
                if (key.equals("fastForwardCheckoutUrlWithSignature")) {
                    if (interfaceC2281RFQ3AA8 != null) {
                        interfaceC2281RFQ3AA8.onResult(aXYSYCVY("reactCartCheckout", this.eszJ2B0a, true));
                        return;
                    }
                    return;
                }
                break;
            case 802258218:
                if (key.equals(SDKConstants.KEY_SSO_TOKEN)) {
                    if (interfaceC2281RFQ3AA8 != null) {
                        interfaceC2281RFQ3AA8.onResult(O0DWnU.oZ7qYn(this.eszJ2B0a));
                        return;
                    }
                    return;
                }
                break;
            case 870336295:
                if (key.equals("defaultParams")) {
                    if (interfaceC2281RFQ3AA8 != null) {
                        interfaceC2281RFQ3AA8.onResult(eLbhX59K.zDWsfFRp(this.eszJ2B0a));
                        return;
                    }
                    return;
                }
                break;
            case 1326405379:
                if (key.equals("fixVersion")) {
                    if (interfaceC2281RFQ3AA8 != null) {
                        interfaceC2281RFQ3AA8.onResult(eLbhX59K());
                        return;
                    }
                    return;
                }
                break;
        }
        if (interfaceC2281RFQ3AA8 != null) {
            interfaceC2281RFQ3AA8.onResult("");
        }
    }
}
