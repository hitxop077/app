package net.one97.paytm.phoenix;

import Vi.PhoenixMerchantQRModel;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.google.gson.Gson;
import com.google.gson.internal.LinkedTreeMap;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.net.URI;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.deeplink.UjGBKKw;
import net.one97.paytm.dynamic.module.h5sdk.H5InternalDeeplinkHandler;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.model.Response;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;
import net.one97.paytm.phoenix.util.ZTkvew3;
import net.one97.paytm.utils.Db8eU7XV;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Lx1jI {
    public static boolean aXYSYCVY;
    public static final Lx1jI eszJ2B0a = new Lx1jI();
    public static HashMap eLbhX59K = new HashMap();
    public static HashMap zDWsfFRp = new HashMap();
    public static HashMap ivfTYNl = new HashMap();
    public static Set osx7Pl0E = new LinkedHashSet();
    public static final int dUI84 = 8;

    public static final void eLbhX59K(String str) {
        String strReplace$default;
        HashMap map;
        if (!TextUtils.isEmpty(str)) {
            if (str != null) {
                try {
                    strReplace$default = StringsKt.replace$default(str, "\\", "", false, 4, (Object) null);
                } catch (Exception e10) {
                    e10.getMessage();
                }
            } else {
                strReplace$default = null;
            }
            Object objFromJson = new Gson().fromJson(new JSONObject(strReplace$default).toString(), (Class<Object>) HashMap.class);
            HashMap map2 = objFromJson instanceof HashMap ? (HashMap) objFromJson : null;
            eszJ2B0a.aXYSYCVY(map2);
            if (map2 != null && (map = eLbhX59K) != null) {
                map.putAll(map2);
            }
        }
        HashMap map3 = eLbhX59K;
        if (map3 != null) {
            map3.size();
        }
    }

    public static final void osx7Pl0E(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strYxejkub = net.one97.paytm.phoenix.util.SFMiYa.eszJ2B0a.yxejkub();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(SDKConstants.content_type, "application/json");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("volleyCacheKey", "cachingkey");
        linkedHashMap2.put(p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, CJRCommonNetworkCall.VerticalId.f809H5);
        CJRCommonNetworkCall cJRCommonNetworkCallEszJ2B0a = new ZTkvew3().eszJ2B0a(context, strYxejkub, new MY3jR(), linkedHashMap, null, CJRCommonNetworkCall.MethodType.GET, null, new PhoenixMerchantQRModel(null, null, null, null, 15, null), CJRCommonNetworkCall.UserFacing.SILENT, linkedHashMap2);
        if (cJRCommonNetworkCallEszJ2B0a != null) {
            cJRCommonNetworkCallEszJ2B0a.performNetworkRequest();
        }
    }

    public static final void rjljd6i(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Db8eU7XV.eszJ2B0a.qLLw0g(null);
        if (zDWsfFRp.containsKey(url)) {
            String str = (String) zDWsfFRp.get(url);
            byte[] bytes = ("{\"params\":\"?qr_data=" + URLEncoder.encode((String) ivfTYNl.get(str), "UTF-8") + "\",\"sparams\" : { \"mergeParams\" : true }}").getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            String str2 = "paytmmp://mini-app?aId=" + str + "&data=" + Base64.encodeToString(bytes, 0) + "&source=Universal_QR";
            H5InternalDeeplinkHandler.handleDeeplink$default(context, str2, false, null, PaytmPhoenixCommonUtil.eszJ2B0a.bsO5Vo(str, str2), 12, null);
            DeepLinkData deepLinkDataEszJ2B0a = net.one97.paytm.deeplink.NUIvmoc.eszJ2B0a(context, str2, null);
            if (deepLinkDataEszJ2B0a != null) {
                UjGBKKw.qLLw0g().sMxPLer(context, deepLinkDataEszJ2B0a);
            }
        }
    }

    public static final boolean zDWsfFRp(String mUrl) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String scheme = "";
        Intrinsics.checkNotNullParameter(mUrl, "mUrl");
        eszJ2B0a.ivfTYNl();
        String lowerCase = mUrl.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        HashMap map = eLbhX59K;
        if (map == null || map.isEmpty()) {
            return false;
        }
        try {
            URI uri = new URI(lowerCase);
            int port = uri.getPort();
            String path = uri.getPath();
            String host = uri.getHost();
            try {
                scheme = uri.getScheme();
                if (port != -1) {
                    host = uri.getHost() + p497q7.SFMiYa.COLON + port;
                }
                String str6 = host + (path != null ? StringsKt.removeSuffix(path, (CharSequence) "/") : null);
                try {
                    lowerCase = scheme + "://" + host;
                    str4 = scheme;
                    str5 = str6;
                    str3 = host;
                } catch (Exception e10) {
                    e = e10;
                    str2 = str6;
                    str = scheme;
                    scheme = host;
                    e.getMessage();
                    str3 = scheme;
                    str4 = str;
                    str5 = str2;
                }
            } catch (Exception e11) {
                e = e11;
                str = scheme;
                str2 = lowerCase;
            }
        } catch (Exception e12) {
            e = e12;
            str = "";
            str2 = lowerCase;
        }
        return eszJ2B0a.oZ7qYn(str3, mUrl, str5, lowerCase, str4);
    }

    public final void aXYSYCVY(HashMap map) {
        ArrayList arrayList;
        Collection collectionValues;
        if (map == null || (collectionValues = map.values()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                if (obj instanceof Map) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList != null) {
            for (Object obj2 : arrayList) {
                if (obj2 instanceof Map) {
                    for (Map.Entry entry : ((Map) obj2).entrySet()) {
                        entry.getKey();
                        Object value = entry.getValue();
                        if (value instanceof Map) {
                            Map map2 = (Map) value;
                            for (Map.Entry entry2 : map2.entrySet()) {
                                entry2.getKey();
                                entry2.getValue();
                                if (map2.containsKey("uri")) {
                                    Object obj3 = map2.get("uri");
                                    String str = obj3 instanceof String ? (String) obj3 : null;
                                    if (str != null) {
                                        osx7Pl0E.add(str);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        Objects.toString(osx7Pl0E);
    }

    public final HashMap dUI84() {
        return eLbhX59K;
    }

    public final synchronized void ivfTYNl() {
        if (!aXYSYCVY) {
            eLbhX59K(GTMLoader.pGHyP().mO2eijT("h5_QR_mapping"));
            aXYSYCVY = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean oZ7qYn(String str, String str2, String str3, String str4, String str5) {
        HashMap map = eLbhX59K;
        if (map != null) {
            if (map.containsKey(str)) {
                Object obj = map.get(str);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.google.gson.internal.LinkedTreeMap<*, *>");
                LinkedTreeMap linkedTreeMap = (LinkedTreeMap) obj;
                if (linkedTreeMap.containsKey("app_id")) {
                    return eszJ2B0a.qLLw0g(linkedTreeMap, str2);
                }
                if (linkedTreeMap.containsKey(str3)) {
                    V v10 = linkedTreeMap.get(str3);
                    Intrinsics.checkNotNull(v10, "null cannot be cast to non-null type com.google.gson.internal.LinkedTreeMap<*, *>");
                    LinkedTreeMap linkedTreeMap2 = (LinkedTreeMap) v10;
                    if (linkedTreeMap2.containsKey("app_id")) {
                        return eszJ2B0a.qLLw0g(linkedTreeMap2, str2);
                    }
                    return false;
                }
                if (linkedTreeMap.containsKey(str4)) {
                    V v11 = linkedTreeMap.get(str4);
                    Intrinsics.checkNotNull(v11, "null cannot be cast to non-null type com.google.gson.internal.LinkedTreeMap<*, *>");
                    LinkedTreeMap linkedTreeMap3 = (LinkedTreeMap) v11;
                    Lx1jI lx1jI = eszJ2B0a;
                    if (lx1jI.zPJpxWz(str5) && linkedTreeMap3.containsKey("app_id")) {
                        return lx1jI.qLLw0g(linkedTreeMap3, str2);
                    }
                }
                return false;
            }
            try {
                int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, ".", 0, false, 6, (Object) null);
                if (iIndexOf$default == -1) {
                    return false;
                }
                Lx1jI lx1jI2 = eszJ2B0a;
                String strSubstring = str.substring(iIndexOf$default + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                return lx1jI2.oZ7qYn(strSubstring, str2, str3, str4, str5);
            } catch (Throwable th2) {
                th2.getMessage();
                Ac.HicDZW.zDWsfFRp(th2);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean qLLw0g(LinkedTreeMap linkedTreeMap, String str) {
        V v10 = linkedTreeMap.get("app_id");
        Intrinsics.checkNotNull(v10, "null cannot be cast to non-null type kotlin.String");
        String str2 = (String) v10;
        zDWsfFRp.put(str, str2);
        if (!linkedTreeMap.containsKey("qr_data")) {
            ivfTYNl.put(str2, str);
            return true;
        }
        HashMap map = ivfTYNl;
        V v11 = linkedTreeMap.get("qr_data");
        Intrinsics.checkNotNull(v11, "null cannot be cast to non-null type kotlin.String");
        map.put(str2, (String) v11);
        return true;
    }

    public final boolean zPJpxWz(String str) {
        return CollectionsKt.contains(osx7Pl0E, str);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements PaytmCommonApiListener {
        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            HashMap mappings;
            if (iJRPaytmDataModel != null) {
                iJRPaytmDataModel.getNetworkResponse();
            }
            if (iJRPaytmDataModel instanceof PhoenixMerchantQRModel) {
                Response response = ((PhoenixMerchantQRModel) iJRPaytmDataModel).getResponse();
                if (response != null && (mappings = response.getMappings()) != null) {
                    Lx1jI lx1jI = Lx1jI.eszJ2B0a;
                    HashMap mapDUI84 = lx1jI.dUI84();
                    if (mapDUI84 != null) {
                        mapDUI84.putAll(mappings);
                    }
                    lx1jI.aXYSYCVY(lx1jI.dUI84());
                }
                HashMap mapDUI85 = Lx1jI.eszJ2B0a.dUI84();
                if (mapDUI85 != null) {
                    mapDUI85.size();
                }
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        }
    }
}
