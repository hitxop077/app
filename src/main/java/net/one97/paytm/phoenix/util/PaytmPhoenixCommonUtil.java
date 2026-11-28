package net.one97.paytm.phoenix.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.aa.perfiossdk.PerfiosSDK;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.net.URI;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.dynamic.module.h5sdk.PaytmH5GtmDataLoader;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.analytics.PhoenixLaunchAnalytics;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PhoenixWhiteListAppDataProviderImpl;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class PaytmPhoenixCommonUtil {
    public static final Companion eszJ2B0a = new Companion(null);
    public static final List aXYSYCVY = CollectionsKt.mutableListOf("address", "get_cached_wallet_rbi_state", "get_cached_kyc_status", "get_kyc_details", "get_cached_kyc_details");
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.util.VI3TfJlk
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(PaytmPhoenixCommonUtil.oZ7qYn());
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void eImdmIyv(Companion companion, H5Event h5Event, Object obj, String str, Fi.RFQ3AA8 rfq3aa8, String str2, String str3, int i10, Object obj2) throws JSONException {
            if ((i10 & 16) != 0) {
                str2 = "";
            }
            if ((i10 & 32) != 0) {
                str3 = "";
            }
            companion.c1pvtY(h5Event, obj, str, rfq3aa8, str2, str3);
        }

        public static /* synthetic */ boolean osx7Pl0E(Companion companion, H5Event h5Event, Pi.MY3jR mY3jR, Activity activity, String str, boolean z10, int i10, Object obj) {
            if ((i10 & 8) != 0) {
                str = null;
            }
            String str2 = str;
            if ((i10 & 16) != 0) {
                z10 = false;
            }
            return companion.ivfTYNl(h5Event, mY3jR, activity, str2, z10);
        }

        public final boolean aXYSYCVY(String appUniqueId, String whitelistedAIDKey) {
            Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
            Intrinsics.checkNotNullParameter(whitelistedAIDKey, "whitelistedAIDKey");
            List<String> whitelistAid = PaytmH5GtmDataLoader.getInstance().getWhitelistAid(whitelistedAIDKey);
            if (whitelistAid != null) {
                return whitelistAid.contains(appUniqueId);
            }
            return false;
        }

        public final PhoenixLaunchAnalytics bsO5Vo(String str, String str2) {
            PhoenixLaunchAnalytics phoenixLaunchAnalytics = new PhoenixLaunchAnalytics(str, true, str2, null, null, false, false, 112, null);
            phoenixLaunchAnalytics.mTWLV();
            return phoenixLaunchAnalytics;
        }

        public final void c1pvtY(H5Event h5Event, Object error, String errorMsg, Fi.RFQ3AA8 rfq3aa8, String status, String invalidKey) throws JSONException {
            Intrinsics.checkNotNullParameter(error, "error");
            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(invalidKey, "invalidKey");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, error);
            jSONObject.put("message", errorMsg);
            jSONObject.put("success", false);
            if (status.length() > 0) {
                jSONObject.put("status", status);
            }
            if (invalidKey.length() > 0) {
                jSONObject.put("invalidKey", invalidKey);
            }
            if (h5Event == null || rfq3aa8 == null) {
                return;
            }
            rfq3aa8.zDWsfFRp(h5Event, jSONObject);
        }

        public final HashMap dUI84(String str) {
            Object objFromJson = new Gson().fromJson(str, new TypeToken<HashMap<String, Object>>() { // from class: net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil$Companion$createMapFromJson$typeToken$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return (HashMap) objFromJson;
        }

        public final boolean eLbhX59K(ArrayList permissionsToCheck, Activity activity) {
            Intrinsics.checkNotNullParameter(permissionsToCheck, "permissionsToCheck");
            Intrinsics.checkNotNullParameter(activity, "activity");
            Iterator it2 = permissionsToCheck.iterator();
            while (it2.hasNext()) {
                if (fc6oya3h.RFQ3AA8.eszJ2B0a(activity, (String) it2.next()) == 0) {
                    return true;
                }
            }
            return false;
        }

        public final void eTQUrp(H5Event h5Event, JSONObject dataJson, Fi.RFQ3AA8 rfq3aa8) throws JSONException {
            Intrinsics.checkNotNullParameter(dataJson, "dataJson");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", true);
            jSONObject.put("data", dataJson);
            if (h5Event == null || rfq3aa8 == null) {
                return;
            }
            rfq3aa8.zDWsfFRp(h5Event, jSONObject);
        }

        public final void eszJ2B0a(Intent intent, Map map) {
            Intent intentPutExtra;
            Intrinsics.checkNotNullParameter(intent, "intent");
            Intrinsics.checkNotNullParameter(map, "map");
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    try {
                        if (value instanceof Boolean) {
                            intentPutExtra = intent.putExtra(str, ((Boolean) value).booleanValue());
                        } else if (value instanceof Double) {
                            intentPutExtra = intent.putExtra(str, ((Number) value).doubleValue());
                        } else if (value instanceof Integer) {
                            intentPutExtra = intent.putExtra(str, ((Number) value).intValue());
                        } else if (value instanceof String) {
                            intentPutExtra = intent.putExtra(str, (String) value);
                        } else if (value instanceof Byte) {
                            intentPutExtra = intent.putExtra(str, ((Number) value).byteValue());
                        } else if (value instanceof Character) {
                            intentPutExtra = intent.putExtra(str, ((Character) value).charValue());
                        } else if (value instanceof Short) {
                            intentPutExtra = intent.putExtra(str, ((Number) value).shortValue());
                        } else if (value instanceof Long) {
                            intentPutExtra = intent.putExtra(str, ((Number) value).longValue());
                        } else if (value instanceof Float) {
                            intentPutExtra = intent.putExtra(str, ((Number) value).floatValue());
                        } else if (value instanceof BigDecimal) {
                            intentPutExtra = intent.putExtra(str, (Serializable) value);
                        } else {
                            intentPutExtra = value instanceof CharSequence ? intent.putExtra(str, (CharSequence) value) : intent.putExtra(str, value.toString());
                        }
                        Intrinsics.checkNotNull(intentPutExtra);
                    } catch (Exception unused) {
                    }
                }
            }
        }

        public final boolean ivfTYNl(H5Event h5Event, Pi.MY3jR mY3jR, Activity activity, String str, boolean z10) throws JSONException {
            net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
            Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN;
            String strFk0tr;
            String strD3penA;
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (mY3jR != null && (mY3jRDUI84 = mY3jR.dUI84()) != null && (mY3jRQ1ORKN = mY3jRDUI84.q1ORKN()) != null && (strFk0tr = mY3jRQ1ORKN.fk0tr()) != null) {
                if (str != null && !new PhoenixWhiteListAppDataProviderImpl().isAppWhitelisted(strFk0tr, str)) {
                    eImdmIyv(this, h5Event, Integer.valueOf(Fi.AAnYcst.FORBIDDEN.ordinal()), "Not authorized", mY3jR.aXYSYCVY(), null, null, 48, null);
                    return true;
                }
                if (!z10 && ((strD3penA = p497q7.LNd998w.d3penA(activity)) == null || strD3penA.length() == 0)) {
                    eImdmIyv(this, h5Event, 10, "user not logged in", mY3jR.aXYSYCVY(), null, null, 48, null);
                    return true;
                }
                if (!z10 && !p497q7.Lx1jI.eGN7m5(activity)) {
                    eImdmIyv(this, h5Event, Integer.valueOf(Fi.AAnYcst.UNKNOWN_ERROR.ordinal()), "Unable to process your request", mY3jR.aXYSYCVY(), null, null, 48, null);
                    return true;
                }
            }
            return false;
        }

        public final boolean jAM6dcNA(H5Event h5Event, Pi.MY3jR mY3jR, Activity activity, String str) throws JSONException {
            net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
            Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN;
            String strFk0tr;
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (mY3jR != null && (mY3jRDUI84 = mY3jR.dUI84()) != null && (mY3jRQ1ORKN = mY3jRDUI84.q1ORKN()) != null && (strFk0tr = mY3jRQ1ORKN.fk0tr()) != null) {
                if (str != null && !new PhoenixWhiteListAppDataProviderImpl().isAppWhitelisted(strFk0tr, str)) {
                    eImdmIyv(this, h5Event, Integer.valueOf(Fi.AAnYcst.FORBIDDEN.ordinal()), "Not authorized", mY3jR.aXYSYCVY(), null, null, 48, null);
                    return false;
                }
                String strD3penA = p497q7.LNd998w.d3penA(activity);
                if (strD3penA != null && strD3penA.length() != 0) {
                    return true;
                }
                eImdmIyv(this, h5Event, 10, "user not logged in", mY3jR.aXYSYCVY(), null, null, 48, null);
            }
            return false;
        }

        public final void mK94T(H5Event h5Event, Fi.RFQ3AA8 rfq3aa8) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", true);
            if (h5Event == null || rfq3aa8 == null) {
                return;
            }
            rfq3aa8.eszJ2B0a(h5Event, "data", jSONObject);
        }

        public final long mTWLV() {
            long jR5PETn = GTMLoader.pGHyP().r5PETn("localeDataFetchDelayThreshold", 12L);
            return TimeUnit.HOURS.toMillis(jR5PETn >= 1 ? jR5PETn : 12L);
        }

        public final boolean n84TFkA9() {
            return yxejkub();
        }

        public final void nyeBEo(H5Event h5Event, Fi.RFQ3AA8 rfq3aa8, String key, JSONObject jsonObj) throws JSONException {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
            jsonObj.put("success", true);
            if (h5Event == null || rfq3aa8 == null) {
                return;
            }
            rfq3aa8.eszJ2B0a(h5Event, "data", jsonObj);
        }

        public final String oZ7qYn(Uri uri) {
            if (uri == null || !uri.getQueryParameterNames().contains("aId")) {
                return null;
            }
            return uri.getQueryParameter("aId");
        }

        public final boolean oyaOvpOs(String deeplink) {
            Intrinsics.checkNotNullParameter(deeplink, "deeplink");
            return StringsKt.startsWith$default(deeplink, "paytmmp://mini-app?", false, 2, (Object) null);
        }

        public final List q1ORKN() {
            return PaytmPhoenixCommonUtil.aXYSYCVY;
        }

        public final String qLLw0g(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            String host = new URI(url).getHost();
            Intrinsics.checkNotNullExpressionValue(host, "getHost(...)");
            return StringsKt.removePrefix(host, (CharSequence) "www.");
        }

        public final boolean rJCQt16(H5Event h5Event, Pi.MY3jR mY3jR, String appManagerKey) throws JSONException {
            net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
            Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN;
            String strFk0tr;
            Intrinsics.checkNotNullParameter(appManagerKey, "appManagerKey");
            if (mY3jR == null || (mY3jRDUI84 = mY3jR.dUI84()) == null || (mY3jRQ1ORKN = mY3jRDUI84.q1ORKN()) == null || (strFk0tr = mY3jRQ1ORKN.fk0tr()) == null) {
                return false;
            }
            if (new PhoenixWhiteListAppDataProviderImpl().isAppWhitelisted(strFk0tr, appManagerKey)) {
                return true;
            }
            eImdmIyv(this, h5Event, Integer.valueOf(Fi.AAnYcst.FORBIDDEN.ordinal()), "Not authorized", mY3jR.aXYSYCVY(), null, null, 48, null);
            return false;
        }

        public final String rjljd6i(String str) {
            if (str == null) {
                return null;
            }
            try {
                return oZ7qYn(Uri.parse(str));
            } catch (Exception unused) {
                return null;
            }
        }

        public final boolean rtsRj(String appType) {
            Intrinsics.checkNotNullParameter(appType, "appType");
            if (!StringsKt.equals(appType, "EXTERNAL_TRANSACTIONAL", true) && !StringsKt.equals(appType, "EXTERNAL_NON_TRANSACTIONAL", true)) {
                if (Xi.AAnYcst.eszJ2B0a.zDWsfFRp()) {
                    return true;
                }
                if (p480pl.MY3jR.uTIfLNK0() && PGzD6265.eszJ2B0a.eszJ2B0a(TPlO3.PHOENIX_DNS_PREFETCH_ENABLED)) {
                    return true;
                }
            }
            return false;
        }

        public final void sMxPLer(H5Event event, Fi.AAnYcst error, String msg, Fi.RFQ3AA8 rfq3aa8) throws JSONException {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(error, "error");
            Intrinsics.checkNotNullParameter(msg, "msg");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("message", msg);
            jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, error.ordinal());
            if (rfq3aa8 != null) {
                rfq3aa8.zDWsfFRp(event, jSONObject);
            }
        }

        public final Map uTIfLNK0(JSONObject jsonObj) {
            Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
            HashMap map = new HashMap();
            Iterator<String> itKeys = jsonObj.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jsonObj.get(next));
            }
            return map;
        }

        public final HashMap uYRSwDm() {
            String strAXYSYCVY = PhoenixDomainControlHelper.aXYSYCVY(PhoenixDomainControlHelper.eszJ2B0a, null, 1, null);
            if (TextUtils.isEmpty(strAXYSYCVY)) {
                return null;
            }
            return (HashMap) new Gson().fromJson(strAXYSYCVY, new TypeToken<HashMap<String, Object>>() { // from class: net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil$Companion$getMappingDataFromAppManager$1
            }.getType());
        }

        public final void wtGiK9b(H5Event h5Event, JSONObject dataJson, Fi.RFQ3AA8 rfq3aa8, String str, PerfiosSDK.RequestType requestType) throws JSONException {
            Intrinsics.checkNotNullParameter(dataJson, "dataJson");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", true);
            jSONObject.put("data", dataJson);
            jSONObject.put("transactionId", str);
            jSONObject.put("type", String.valueOf(requestType));
            if (h5Event == null || rfq3aa8 == null) {
                return;
            }
            rfq3aa8.zDWsfFRp(h5Event, jSONObject);
        }

        public final boolean yxejkub() {
            return ((Boolean) PaytmPhoenixCommonUtil.eLbhX59K.getValue()).booleanValue();
        }

        public final void zDWsfFRp(String str) {
            CookieManager cookieManager;
            String cookie;
            List listEmptyList;
            List listEmptyList2;
            if (str == null || (cookie = (cookieManager = CookieManager.getInstance()).getCookie(str)) == null) {
                return;
            }
            List<String> listSplit = new Regex(";").split(cookie, 0);
            if (listSplit.isEmpty()) {
                listEmptyList = CollectionsKt.emptyList();
                break;
            }
            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    if (listIterator.previous().length() != 0) {
                        listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                    break;
                }
            }
            String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
            Arrays.toString(strArr);
            for (String str2 : strArr) {
                List<String> listSplit2 = new Regex(p497q7.SFMiYa.EQUAL_TO).split(str2, 0);
                if (listSplit2.isEmpty()) {
                    listEmptyList2 = CollectionsKt.emptyList();
                    break;
                }
                ListIterator<String> listIterator2 = listSplit2.listIterator(listSplit2.size());
                while (true) {
                    if (listIterator2.hasPrevious()) {
                        if (listIterator2.previous().length() != 0) {
                            listEmptyList2 = CollectionsKt.take(listSplit2, listIterator2.nextIndex() + 1);
                            break;
                        }
                    } else {
                        listEmptyList2 = CollectionsKt.emptyList();
                        break;
                    }
                }
                String[] strArr2 = (String[]) listEmptyList2.toArray(new String[0]);
                if (!(strArr2.length == 0)) {
                    String str3 = strArr2[0];
                    int length = str3.length() - 1;
                    int i10 = 0;
                    boolean z10 = false;
                    while (i10 <= length) {
                        boolean z11 = Intrinsics.compare((int) str3.charAt(!z10 ? i10 : length), 32) <= 0;
                        if (z10) {
                            if (!z11) {
                                break;
                            } else {
                                length--;
                            }
                        } else if (z11) {
                            i10++;
                        } else {
                            z10 = true;
                        }
                    }
                    cookieManager.setCookie(str, str3.subSequence(i10, length + 1).toString() + "=;expires=Sat, 1 Jan 2000 00:00:01 UTC");
                }
            }
            cookieManager.flush();
        }

        public final String zPJpxWz(Context context, boolean z10) {
            String str;
            Intrinsics.checkNotNullParameter(context, "context");
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(p524r4.HicDZW.KEY_PHONE);
            String strD3penA = p497q7.LNd998w.d3penA(context);
            try {
                str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            } catch (Exception e10) {
                Ac.HicDZW.zDWsfFRp(e10);
                str = null;
            }
            String str2 = Build.MANUFACTURER;
            String str3 = Build.MODEL;
            String strMTWLV = p497q7.LNd998w.mTWLV(context, telephonyManager);
            try {
                strMTWLV = URLEncoder.encode(strMTWLV, "UTF-8");
            } catch (UnsupportedEncodingException e11) {
                e11.getMessage();
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("?");
            if (z10 && strD3penA != null && strD3penA.length() > 0) {
                sb2.append("sso_token=" + strD3penA);
            }
            if (strMTWLV != null) {
                if (sb2.length() > 1) {
                    sb2.append("&deviceIdentifier=" + strMTWLV);
                } else {
                    sb2.append("deviceIdentifier=" + strMTWLV);
                }
            }
            try {
                Intrinsics.checkNotNull(str2);
                String strEncode = URLEncoder.encode(new Regex(" ").replace(str2, "_"), "UTF-8");
                if (strEncode != null) {
                    if (sb2.length() > 1) {
                        sb2.append("&deviceManufacturer=" + strEncode);
                    } else {
                        sb2.append("deviceManufacturer=" + strEncode);
                    }
                }
            } catch (UnsupportedEncodingException e12) {
                e12.getMessage();
            } catch (Exception e13) {
                e13.getMessage();
            }
            try {
                Intrinsics.checkNotNull(str3);
                String strEncode2 = URLEncoder.encode(new Regex(" ").replace(str3, "_"), "UTF-8");
                if (strEncode2 != null) {
                    if (sb2.length() > 1) {
                        sb2.append("&deviceName=" + strEncode2);
                    } else {
                        sb2.append("deviceName=" + strEncode2);
                    }
                }
            } catch (UnsupportedEncodingException e14) {
                e14.getMessage();
            } catch (Exception e15) {
                e15.getMessage();
            }
            if (p497q7.Bv3FS.zDWsfFRp != null) {
                if (sb2.length() > 1) {
                    sb2.append("&client=" + p497q7.Bv3FS.zDWsfFRp);
                } else {
                    sb2.append("client=" + p497q7.Bv3FS.zDWsfFRp);
                }
            }
            if (str != null) {
                if (sb2.length() > 1) {
                    sb2.append("&version=" + str);
                } else {
                    sb2.append("version=" + str);
                }
            }
            if (p497q7.Bv3FS.q1ORKN(context)) {
                if (sb2.length() > 1) {
                    sb2.append("&playStore=true");
                } else {
                    sb2.append("playStore=true");
                }
            } else if (sb2.length() > 1) {
                sb2.append("&playStore=false");
            } else {
                sb2.append("playStore=false");
            }
            String strMK94T = p497q7.LNd998w.mK94T(context);
            String strGA0EO = p497q7.LNd998w.gA0EO(context);
            long jEImdmIyv = p497q7.LNd998w.eImdmIyv(context);
            boolean zJdF33N = p497q7.LNd998w.jdF33N(context);
            if (!TextUtils.isEmpty(strMK94T) && !TextUtils.isEmpty(strGA0EO)) {
                if (sb2.length() > 1) {
                    sb2.append("&lat=" + strMK94T + "&long=" + strGA0EO + "&locTime=" + jEImdmIyv);
                } else {
                    sb2.append("lat=" + strMK94T + "&long=" + strGA0EO + "&locTime=" + jEImdmIyv);
                }
                if (!zJdF33N) {
                    sb2.append("&locIntegrity=false");
                }
            }
            String strRjljd6i = p497q7.LNd998w.rjljd6i(context);
            if (strRjljd6i != null) {
                int length = strRjljd6i.length() - 1;
                int i10 = 0;
                boolean z11 = false;
                while (i10 <= length) {
                    boolean z12 = Intrinsics.compare((int) strRjljd6i.charAt(!z11 ? i10 : length), 32) <= 0;
                    if (z11) {
                        if (!z12) {
                            break;
                        }
                        length--;
                    } else if (z12) {
                        i10++;
                    } else {
                        z11 = true;
                    }
                }
                if (strRjljd6i.subSequence(i10, length + 1).toString().length() > 0) {
                    if (sb2.length() > 1) {
                        sb2.append("&language=" + strRjljd6i);
                    } else {
                        sb2.append("language=" + strRjljd6i);
                    }
                }
            }
            String strRjljd6i2 = p497q7.Bv3FS.rjljd6i();
            if (!TextUtils.isEmpty(p497q7.Bv3FS.rjljd6i())) {
                if (sb2.length() > 1) {
                    sb2.append("&osVersion=" + strRjljd6i2);
                } else {
                    sb2.append("osVersion=" + strRjljd6i2);
                }
            }
            String strELbhX59K = p497q7.BgOcqi.eLbhX59K(context);
            if (strELbhX59K != null) {
                Integer num = p497q7.SFMiYa.LANGUAGE_MAP_ID.get(strELbhX59K);
                if (num == null || num.intValue() == 0) {
                    num = 1;
                }
                sb2.append("&lang_id=");
                sb2.append(num.intValue());
            }
            if (p497q7.Bv3FS.uTIfLNK0()) {
                String strZPJpxWz = p497q7.LNd998w.zPJpxWz(context);
                if (TextUtils.isEmpty(strZPJpxWz)) {
                    strZPJpxWz = SDKConstants.GA_LABEL_ENG_LANG;
                }
                if (strZPJpxWz != null) {
                    int length2 = strZPJpxWz.length() - 1;
                    int i11 = 0;
                    boolean z13 = false;
                    while (i11 <= length2) {
                        boolean z14 = Intrinsics.compare((int) strZPJpxWz.charAt(!z13 ? i11 : length2), 32) <= 0;
                        if (z13) {
                            if (!z14) {
                                break;
                            }
                            length2--;
                        } else if (z14) {
                            i11++;
                        } else {
                            z13 = true;
                        }
                    }
                    if (strZPJpxWz.subSequence(i11, length2 + 1).toString().length() > 0) {
                        if (sb2.length() > 1) {
                            sb2.append("&locale=" + strZPJpxWz);
                        } else {
                            sb2.append("locale=" + strZPJpxWz);
                        }
                    }
                }
            }
            String strDUI84 = p497q7.BgOcqi.dUI84(context);
            if (!TextUtils.isEmpty(strDUI84)) {
                if (sb2.length() > 1) {
                    sb2.append("&s_lang_id=" + p497q7.SFMiYa.LANGUAGE_MAP_ID.get(strDUI84));
                    sb2.append("&s_locale=" + p497q7.LNd998w.qLLw0g(strDUI84));
                } else {
                    sb2.append("s_lang_id=" + p497q7.SFMiYa.LANGUAGE_MAP_ID.get(strDUI84));
                    sb2.append("&s_locale=" + p497q7.LNd998w.qLLw0g(strDUI84));
                }
            }
            String strWsnPLH = p497q7.Lx1jI.wsnPLH(context);
            if (!TextUtils.isEmpty(strWsnPLH)) {
                if (sb2.length() > 1) {
                    sb2.append("&cCode=" + strWsnPLH);
                } else {
                    sb2.append("cCode=" + strWsnPLH);
                }
            }
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        public Companion() {
        }
    }

    public static final PhoenixLaunchAnalytics dUI84(String str, String str2) {
        return eszJ2B0a.bsO5Vo(str, str2);
    }

    public static final String ivfTYNl(String str) {
        return eszJ2B0a.rjljd6i(str);
    }

    public static final boolean oZ7qYn() {
        return GTMLoader.pGHyP().mK94T("phnx_plog", false);
    }

    public static final boolean osx7Pl0E() {
        return eszJ2B0a.n84TFkA9();
    }

    public static final String zDWsfFRp(Uri uri) {
        return eszJ2B0a.oZ7qYn(uri);
    }
}
