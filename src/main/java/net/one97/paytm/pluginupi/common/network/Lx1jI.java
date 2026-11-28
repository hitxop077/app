package net.one97.paytm.pluginupi.common.network;

import Jq.nWf.npHpAFFKC;
import android.content.Context;
import android.text.TextUtils;
import com.android.volley.Header;
import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;
import com.paytm.network.CJRVolley;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import com.paytm.network.utils.BrotliUtils;
import com.paytm.network.utils.CJRNetworkConstants;
import com.paytm.network.utils.GzipUtils;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.U080F;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import org.json.JSONObject;
import p497q7.SFMiYa;
import p688wj.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class Lx1jI {
    public static final Lx1jI eszJ2B0a = new Lx1jI();

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        RETRY,
        FINISH,
        DISMISS;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    public static final boolean uYRSwDm(String str) {
        if (str != null) {
            return StringsKt.equals(str, "401", true) || StringsKt.equals(str, "403", true) || StringsKt.equals(str, "410", true) || StringsKt.equals(str, "INT-1031", true) || StringsKt.equals(str, "I-1144", true);
        }
        return false;
    }

    public final String aXYSYCVY(Context context, String mainUrl, Map params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mainUrl, "mainUrl");
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry entry : params.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            sb2.append("&");
            sb2.append(str);
            sb2.append(SFMiYa.EQUAL_TO);
            sb2.append(str2);
        }
        return mainUrl + ((Object) sb2);
    }

    public final String dUI84(Context context) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("?");
        String strMK94T = p497q7.LNd998w.mK94T(context);
        String strGA0EO = p497q7.LNd998w.gA0EO(context);
        if (TextUtils.isEmpty(strMK94T)) {
            strMK94T = CJRNetworkConstants.LOCATION_DEFAULT_VALUE;
        }
        if (TextUtils.isEmpty(strGA0EO)) {
            strGA0EO = CJRNetworkConstants.LOCATION_DEFAULT_VALUE;
        }
        if (!TextUtils.isEmpty(strMK94T) && !TextUtils.isEmpty(strGA0EO)) {
            if (sb2.length() > 1) {
                sb2.append("&latitude=" + strMK94T + "&longitude=" + strGA0EO);
            } else {
                sb2.append("latitude=" + strMK94T + "&longitude=" + strGA0EO);
            }
        }
        String strRjljd6i = rjljd6i();
        if (!TextUtils.isEmpty(strRjljd6i)) {
            if (sb2.length() > 1) {
                sb2.append("&timestamp=" + strRjljd6i);
            } else {
                sb2.append("timestamp=" + strRjljd6i);
            }
        }
        String strRtsRj = Gyx10a.rtsRj(context);
        if (!TextUtils.isEmpty(strRtsRj)) {
            if (sb2.length() > 1) {
                sb2.append("&deviceId=" + strRtsRj);
            } else {
                sb2.append("deviceId=" + strRtsRj);
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void eLbhX59K(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        CJRVolley.getRequestQueue(context).cancelAll(str);
    }

    public final String eszJ2B0a(Context context, String mainUrl) {
        Intrinsics.checkNotNullParameter(mainUrl, "mainUrl");
        String strDUI84 = dUI84(context);
        if (!TextUtils.isEmpty(mainUrl) && StringsKt.contains$default((CharSequence) mainUrl, (CharSequence) "?", false, 2, (Object) null)) {
            String strSubstring = strDUI84.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            strDUI84 = "&" + strSubstring;
        }
        return mainUrl + strDUI84;
    }

    public final String ivfTYNl(U080F requestModel) {
        String str;
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        HashMap<String, String> headers = requestModel.getHeaders();
        return (headers == null || (str = headers.get("x-psp-name")) == null) ? "" : str;
    }

    public final void jAM6dcNA(IJRPaytmDataModel iJRPaytmDataModel) {
        String strOZ7qYn = oZ7qYn(iJRPaytmDataModel);
        if (strOZ7qYn == null || strOZ7qYn.length() == 0) {
            return;
        }
        Gyx10a.eszJ2B0a.akPTh9t(strOZ7qYn);
    }

    public final void mTWLV(Context context, U080F requestModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        try {
            O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
            p688wj.HicDZW hicDZW = p688wj.HicDZW.REMOTE;
            p688wj.GU39Hcg gU39Hcg = p688wj.GU39Hcg.ApiRequest;
            p688wj.N1vNRFSd n1vNRFSd = p688wj.N1vNRFSd.SUCCESS;
            try {
                O5Z56VT6.dUI84(o5z56vt6, context, hicDZW, gU39Hcg, "UpiNetworkRequestHandler", n1vNRFSd, new p688wj.MY3jR(osx7Pl0E(requestModel.getUrl()), "type [" + requestModel.getType() + "]"), null, null, null, null, null, 1984, null);
            } catch (Exception e10) {
                e = e10;
                ZKBAd.zDWsfFRp(e);
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    public final ArrayList n84TFkA9(Map map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(map.size());
        for (Object obj : map.entrySet()) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map.Entry<*, *>");
            Map.Entry entry = (Map.Entry) obj;
            arrayList.add(new Header((String) entry.getKey(), (String) entry.getValue()));
        }
        return arrayList;
    }

    public final String oZ7qYn(IJRPaytmDataModel iJRPaytmDataModel) {
        NetworkResponse networkResponse;
        Map<String, String> map;
        Map<String, String> map2;
        if (iJRPaytmDataModel == null || (networkResponse = iJRPaytmDataModel.getNetworkResponse()) == null || (map = networkResponse.headers) == null || !map.containsKey(UpiGTMLoader.pv6OM().lfkSI())) {
            return "";
        }
        NetworkResponse networkResponse2 = iJRPaytmDataModel.getNetworkResponse();
        String orDefault = (networkResponse2 == null || (map2 = networkResponse2.headers) == null) ? null : map2.getOrDefault(UpiGTMLoader.pv6OM().lfkSI(), "");
        O0DWnU.eszJ2B0a("Reason_UPIDeB", "Deb_Reason = " + orDefault);
        return orDefault;
    }

    public final String osx7Pl0E(String str) {
        if (str.length() == 0) {
            return "";
        }
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, '?', 0, false, 6, (Object) null);
        if (iIndexOf$default <= 0 || iIndexOf$default >= str.length()) {
            iIndexOf$default = 0;
        }
        String strSubstring = str.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final String qLLw0g(IJRPaytmDataModel paytmDataModel) {
        Intrinsics.checkNotNullParameter(paytmDataModel, "paytmDataModel");
        try {
            NetworkResponse networkResponse = paytmDataModel.getNetworkResponse();
            String str = networkResponse.headers.get("Content-Encoding");
            if (networkResponse.data == null) {
                return "";
            }
            if (TextUtils.isEmpty(str)) {
                byte[] data = networkResponse.data;
                Intrinsics.checkNotNullExpressionValue(data, "data");
                return new String(data, Charsets.UTF_8);
            }
            if (Intrinsics.areEqual(str, "gzip")) {
                return GzipUtils.convertString(GzipUtils.convertReader(networkResponse.data));
            }
            if (!Intrinsics.areEqual(str, "br")) {
                byte[] data2 = networkResponse.data;
                Intrinsics.checkNotNullExpressionValue(data2, "data");
                return new String(data2, Charsets.UTF_8);
            }
            byte[] data3 = networkResponse.data;
            Intrinsics.checkNotNullExpressionValue(data3, "data");
            Reader readerConvertReader = BrotliUtils.convertReader(data3);
            return readerConvertReader != null ? BrotliUtils.convertString(readerConvertReader) : "";
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
            return "";
        }
    }

    public final void rJCQt16(Context context, IJRPaytmDataModel iJRPaytmDataModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (iJRPaytmDataModel != null) {
            try {
                int i10 = iJRPaytmDataModel.getNetworkResponse().statusCode;
                String uniqueRequestId = iJRPaytmDataModel.getUniqueRequestId();
                O5Z56VT6.dUI84(O5Z56VT6.eszJ2B0a, context, p688wj.HicDZW.REMOTE, p688wj.GU39Hcg.ApiResponse, "UpiNetworkRequestHandler", p688wj.N1vNRFSd.SUCCESS, new p688wj.AAnYcst("", String.valueOf(i10), "", iJRPaytmDataModel.getNetworkResponse().cacheHit ? "YES" : "NO", "requestID::" + uniqueRequestId), null, null, null, null, null, 1984, null);
            } catch (Exception e10) {
                ZKBAd.zDWsfFRp(e10);
            }
        }
    }

    public final String rjljd6i() {
        return String.valueOf(System.currentTimeMillis());
    }

    public final ArrayList rtsRj(NetworkResponse networkResponse) {
        Intrinsics.checkNotNullParameter(networkResponse, "networkResponse");
        ArrayList arrayListN84TFkA9 = n84TFkA9(networkResponse.headers);
        if (arrayListN84TFkA9 == null) {
            arrayListN84TFkA9 = new ArrayList();
        }
        List<com.paytm.network.model.Header> allHeaders = networkResponse.allHeaders;
        Intrinsics.checkNotNullExpressionValue(allHeaders, "allHeaders");
        for (com.paytm.network.model.Header header : allHeaders) {
            arrayListN84TFkA9.add(new Header(header.getName(), header.getValue()));
        }
        return arrayListN84TFkA9;
    }

    public final Object uTIfLNK0(JSONObject respInJSON, List possibleKeys) {
        Intrinsics.checkNotNullParameter(respInJSON, "respInJSON");
        Intrinsics.checkNotNullParameter(possibleKeys, "possibleKeys");
        for (Object obj : possibleKeys) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            String str = (String) obj;
            if (respInJSON.has(str)) {
                return respInJSON.get(str);
            }
        }
        return null;
    }

    public final void yxejkub(Context context, int i10, NetworkCustomError networkCustomError) {
        NetworkResponse networkResponse;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
            p688wj.HicDZW hicDZW = p688wj.HicDZW.REMOTE;
            p688wj.GU39Hcg gU39Hcg = p688wj.GU39Hcg.ApiResponse;
            p688wj.N1vNRFSd n1vNRFSd = p688wj.N1vNRFSd.FAIL;
            Integer numValueOf = null;
            String url = networkCustomError != null ? networkCustomError.getUrl() : null;
            if (networkCustomError != null && (networkResponse = networkCustomError.networkResponse) != null) {
                numValueOf = Integer.valueOf(networkResponse.statusCode);
            }
            O5Z56VT6.dUI84(o5z56vt6, context, hicDZW, gU39Hcg, "UpiNetworkRequestHandler", n1vNRFSd, new p688wj.AAnYcst(url, String.valueOf(numValueOf), String.valueOf(i10), "", ""), null, null, null, null, null, 1984, null);
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
    }

    public final String zDWsfFRp(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String str = url;
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"?"}, false, 0, 6, (Object) null);
        if (!listSplit$default.isEmpty()) {
            str = (String) listSplit$default.get(0);
            List listSplit$default2 = StringsKt.split$default((CharSequence) listSplit$default.get(0), new String[]{".com"}, false, 0, 6, (Object) null);
            if (listSplit$default2.size() > 1) {
                return (String) listSplit$default2.get(1);
            }
        }
        return str;
    }

    public final String zPJpxWz(Map map) throws UnsupportedEncodingException {
        Set<Map.Entry> setEntrySet;
        String str = "";
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            for (Map.Entry entry : setEntrySet) {
                if (entry.getValue() != null) {
                    str = ((Object) str) + entry.getKey() + SFMiYa.EQUAL_TO + URLEncoder.encode((String) entry.getValue(), Constants.PROTOCOL_CHARSET) + "&";
                }
            }
        }
        return str;
    }

    public final void oyaOvpOs(String url, String str, String str2) {
        Context applicationContext;
        Intrinsics.checkNotNullParameter(url, "url");
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
        if (rfq3aa8Osx7Pl0E == null || (applicationContext = rfq3aa8Osx7Pl0E.getApplicationContext()) == null) {
            return;
        }
        try {
            O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
            p688wj.HicDZW hicDZW = p688wj.HicDZW.LOCAL;
            p688wj.GU39Hcg gU39Hcg = p688wj.GU39Hcg.ImplicitEvent;
            O5Z56VT6.zDWsfFRp(o5z56vt6, applicationContext, hicDZW, gU39Hcg, "UpiNetworkReqHandler", p688wj.N1vNRFSd.SUCCESS, new p688wj.Lx1jI("device_binding onError", ",reason = " + str + ",subReason = " + str2 + ",screenName = NetworkUtils,url =" + url), null, 64, null);
            O0DWnU.eszJ2B0a("NetworkUtils [PULSE]", "pulse[device_binding onError]=[category = Pulse Event,\naction = " + gU39Hcg + ",\nreason = " + str + DxFIWmn.dwzCThUyRLZprxN + str2 + ",\nlabel=" + url + ",\nscreenName= NetworkUtils]");
        } catch (Exception e10) {
            O0DWnU.eszJ2B0a("NetworkUtils [Exception]", e10.getMessage());
        }
    }

    public final String q1ORKN() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strReplace$default = StringsKt.replace$default(string, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, "", false, 4, (Object) null);
        int length = strReplace$default.length();
        if (length >= 32) {
            strReplace$default = strReplace$default.substring(0, 32);
            Intrinsics.checkNotNullExpressionValue(strReplace$default, npHpAFFKC.yJoVCdeOHKH);
        } else {
            int i10 = 32 - length;
            int i11 = 1;
            if (1 <= i10) {
                while (true) {
                    strReplace$default = strReplace$default + (i11 + 97);
                    if (i11 == i10) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return "PTM" + strReplace$default;
    }
}
