package p319kc;

import Fi.RFQ3AA8;
import android.text.TextUtils;
import android.util.Base64;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.core.AAnYcst;
import net.one97.paytm.phoenix.data.H5EventHttpRequest;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class N1vNRFSd extends AAnYcst {
    public static final MY3jR njNibPNp = new MY3jR(null);
    public static final int vo5p9AUA = 12;
    public static final String gmzPK = "PaytmBankHttpRequestPlugin";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY() {
            return N1vNRFSd.gmzPK;
        }

        public final int eszJ2B0a() {
            return N1vNRFSd.vo5p9AUA;
        }

        public MY3jR() {
        }
    }

    public N1vNRFSd() {
        super("bankhttpRequest");
    }

    public static final void eImdmIyv(N1vNRFSd n1vNRFSd, H5Event h5Event, RFQ3AA8 rfq3aa8, H5EventHttpRequest h5EventHttpRequest, Wi.AAnYcst aAnYcst) throws JSONException {
        String str;
        String strValueOf;
        JSONObject jSONObject = new JSONObject();
        Objects.toString(aAnYcst);
        if (aAnYcst != null) {
            Integer numELbhX59K = aAnYcst.eLbhX59K();
            if (numELbhX59K != null) {
                int iIntValue = numELbhX59K.intValue();
                jSONObject.put("status", iIntValue);
                if (iIntValue == -1) {
                    if (StringsKt.equals(aAnYcst.zDWsfFRp(), "NoConnectionError", true)) {
                        strValueOf = "no internet";
                    } else {
                        strValueOf = StringsKt.equals(aAnYcst.zDWsfFRp(), "TimeOutError", true) ? "session timeout" : String.valueOf(aAnYcst.zDWsfFRp());
                    }
                    jSONObject.put("errorMessage", strValueOf);
                } else {
                    int i10 = vo5p9AUA;
                    if (iIntValue == i10) {
                        n1vNRFSd.eTQUrp(h5Event, i10, rfq3aa8, aAnYcst.zDWsfFRp());
                        return;
                    }
                }
            }
            byte[] bArrEszJ2B0a = aAnYcst.eszJ2B0a();
            if (bArrEszJ2B0a != null) {
                if (Intrinsics.areEqual("base64", h5EventHttpRequest.getResponseType())) {
                    str = Base64.encodeToString(bArrEszJ2B0a, 2);
                    Intrinsics.checkNotNull(str);
                } else if (TextUtils.isEmpty(h5EventHttpRequest.getResponseCharset())) {
                    str = new String(bArrEszJ2B0a, Charsets.UTF_8);
                } else {
                    Charset charsetForName = Charset.forName(h5EventHttpRequest.getResponseCharset());
                    Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                    str = new String(bArrEszJ2B0a, charsetForName);
                }
                jSONObject.put("data", str);
            }
            Map mapAXYSYCVY = aAnYcst.aXYSYCVY();
            if (mapAXYSYCVY != null && !mapAXYSYCVY.isEmpty()) {
                Map mapN84TFkA9 = n1vNRFSd.n84TFkA9(mapAXYSYCVY);
                jSONObject.put("headersStr", n1vNRFSd.bsO5Vo(mapN84TFkA9));
                jSONObject.put("headers", new JSONObject(mapN84TFkA9));
            }
        }
        n1vNRFSd.jdF33N(h5Event, rfq3aa8, jSONObject);
    }

    public static final void fk0tr(N1vNRFSd n1vNRFSd, H5Event h5Event) {
        Intrinsics.checkNotNull(h5Event);
        n1vNRFSd.sendSuccessResult(h5Event, null, true);
    }

    public static /* synthetic */ void nyeBEo(N1vNRFSd n1vNRFSd, H5Event h5Event, int i10, RFQ3AA8 rfq3aa8, String str, int i11, Object obj) throws JSONException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendFailed");
        }
        if ((i11 & 8) != 0) {
            str = null;
        }
        n1vNRFSd.eTQUrp(h5Event, i10, rfq3aa8, str);
    }

    public static final void sMxPLer(N1vNRFSd n1vNRFSd, Wi.MY3jR mY3jR, H5EventHttpRequest h5EventHttpRequest, H5Event h5Event, RFQ3AA8 rfq3aa8, Map map) throws JSONException {
        n1vNRFSd.c1pvtY(mY3jR, h5EventHttpRequest, h5Event, rfq3aa8, map);
    }

    public static final void z3luKc(N1vNRFSd n1vNRFSd, H5Event h5Event, JSONObject jSONObject, RFQ3AA8 rfq3aa8) {
        Intrinsics.checkNotNull(h5Event);
        n1vNRFSd.sendSuccessResult(h5Event, jSONObject, true, rfq3aa8);
    }

    public final String bsO5Vo(Map map) {
        StringBuilder sb2 = new StringBuilder();
        for (Object obj : map.keySet()) {
            Object obj2 = map.get(obj);
            if (obj2 != null) {
                List list = (List) obj2;
                if (!list.isEmpty()) {
                    int size = ((Collection) obj2).size();
                    for (int i10 = 0; i10 < size; i10++) {
                        Object obj3 = list.get(i10);
                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.CharSequence");
                        if (!TextUtils.isEmpty((CharSequence) obj3) && !TextUtils.isEmpty((CharSequence) obj)) {
                            sb2.append((String) obj);
                            sb2.append(SFMiYa.COLON);
                            Object obj4 = list.get(i10);
                            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.String");
                            sb2.append((String) obj4);
                            sb2.append("\\r\\n");
                        }
                    }
                }
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void c1pvtY(Wi.MY3jR request, final H5EventHttpRequest requestModel, final H5Event event, final RFQ3AA8 bridgeContext, Map map) throws JSONException {
        boolean zOptBoolean;
        boolean zOptBoolean2;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        try {
            JSONObject params = event.getParams();
            boolean z10 = false;
            boolean zOptBoolean3 = true;
            String strOptString = null;
            if (params != null) {
                zOptBoolean3 = params.has("setDefaultParamsNeeded") ? params.optBoolean("setDefaultParamsNeeded") : true;
                strOptString = params.has("screenName") ? params.optString("screenName") : null;
                boolean zOptBoolean4 = params.has("skipSiteIdInUrl") ? params.optBoolean("skipSiteIdInUrl") : false;
                zOptBoolean2 = params.has("appendSimSubscriptionId") ? params.optBoolean("appendSimSubscriptionId") : false;
                zOptBoolean = params.has("setNoNetworkCacheEnabled") ? params.optBoolean("setNoNetworkCacheEnabled") : false;
                z10 = zOptBoolean4;
            } else {
                zOptBoolean = false;
                zOptBoolean2 = false;
            }
            if (map != null) {
                map.put("setDefaultParamsNeeded", Boolean.valueOf(zOptBoolean3));
            }
            if (map != null) {
                map.put("verticalName", "H5");
            }
            if (map != null) {
                map.put("timeOut", requestModel.getTimeout());
            }
            if (map != null) {
                map.put("skipSiteIdInUrl", Boolean.valueOf(z10));
            }
            if (map != null) {
                map.put("screenName", strOptString);
            }
            if (map != null) {
                map.put("appendSimSubscriptionId", Boolean.valueOf(zOptBoolean2));
            }
            if (map != null) {
                map.put("setNoNetworkCacheEnabled", Boolean.valueOf(zOptBoolean));
            }
            if (map != null) {
                map.put("Is_custom_deeplink", Boolean.FALSE);
            }
            mK94T(request, new Si.RFQ3AA8() { // from class: kc.RFQ3AA8
                @Override // Si.RFQ3AA8
                public final void eszJ2B0a(Wi.AAnYcst aAnYcst) throws JSONException {
                    N1vNRFSd.eImdmIyv(this.eszJ2B0a, event, bridgeContext, requestModel, aAnYcst);
                }
            }, map);
        } catch (Exception unused) {
            nyeBEo(this, event, 12, bridgeContext, null, 8, null);
        }
    }

    public final void eTQUrp(H5Event event, int i10, RFQ3AA8 bridgeContext, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        addDataInResult(AddMoneyConstants.THIRD_PARTY_ERROR, Integer.valueOf(i10));
        if (str != null) {
            addDataInResult("errorMessage", str);
        }
        wtGiK9b(event, bridgeContext);
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(final H5Event event, final RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        JSONObject params = event.getParams();
        String strOptString = params != null ? params.optString("url") : null;
        String strOptString2 = params != null ? params.optString("method") : null;
        Object objOpt = params != null ? params.opt("data") : null;
        Integer numValueOf = params != null ? Integer.valueOf(params.optInt("timeout")) : null;
        String strOptString3 = params != null ? params.optString(SFMiYa.KEY_RESPONSE_TYPE) : null;
        String strOptString4 = params != null ? params.optString("responseCharset") : null;
        JSONObject jSONObjectOptJSONObject = params != null ? params.optJSONObject("headers") : null;
        String strOptString5 = params != null ? params.optString("uniqueCacheKey") : null;
        String strOptString6 = params != null ? params.optString("apiPriority") : null;
        Boolean boolValueOf = params != null ? Boolean.valueOf(params.optBoolean("handleGzipErrorResponse", false)) : null;
        Boolean boolValueOf2 = params != null ? Boolean.valueOf(params.optBoolean("shouldHandleError", true)) : null;
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("volleyCacheKey", strOptString5);
        linkedHashMap.put("handleGzipErrorResponse", boolValueOf);
        linkedHashMap.put("shouldHandleError", boolValueOf2);
        linkedHashMap.put("apiPriority", strOptString6);
        final H5EventHttpRequest h5EventHttpRequest = new H5EventHttpRequest(strOptString, strOptString2, objOpt, numValueOf, strOptString3, strOptString4, jSONObjectOptJSONObject);
        if (numValueOf != null && numValueOf.intValue() < 0) {
            nyeBEo(this, event, 3, bridgeContext, null, 8, null);
            return true;
        }
        if (TextUtils.isEmpty(h5EventHttpRequest.getUrl())) {
            nyeBEo(this, event, 2, bridgeContext, null, 8, null);
            return true;
        }
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        JSONObject headers = h5EventHttpRequest.getHeaders();
        JSONObject jSONObject2 = headers != null ? headers : jSONObject;
        HashMap map = new HashMap();
        map.put("Accept-Charset", TextUtils.isEmpty(h5EventHttpRequest.getResponseCharset()) ? "UTF-8" : h5EventHttpRequest.getResponseCharset());
        if (h5EventHttpRequest.getData() == null) {
            h5EventHttpRequest.setData(new JSONObject());
        }
        final Wi.MY3jR mY3jR = new Wi.MY3jR(h5EventHttpRequest.getUrl(), h5EventHttpRequest.getTimeout(), jSONArray, jSONObject2, map, h5EventHttpRequest.getMethod(), String.valueOf(h5EventHttpRequest.getData()));
        p052bj.MY3jR.eLbhX59K().eszJ2B0a().execute(new Runnable() { // from class: kc.MY3jR
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                N1vNRFSd.sMxPLer(this.njNibPNp, mY3jR, h5EventHttpRequest, event, bridgeContext, linkedHashMap);
            }
        });
        return true;
    }

    public final void jdF33N(final H5Event h5Event, final RFQ3AA8 rfq3aa8, final JSONObject jSONObject) {
        p052bj.MY3jR.eLbhX59K().aXYSYCVY().execute(new Runnable() { // from class: kc.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                N1vNRFSd.z3luKc(this.njNibPNp, h5Event, jSONObject, rfq3aa8);
            }
        });
    }

    public abstract void mK94T(Wi.MY3jR mY3jR, Si.RFQ3AA8 rfq3aa8, Map map);

    public final Map n84TFkA9(Map map) {
        List list;
        HashMap map2 = new HashMap();
        for (String str : map.keySet()) {
            if (!TextUtils.isEmpty(str) && (list = (List) map.get(str)) != null) {
                map2.put(str, list);
            }
        }
        return map2;
    }

    public final void wtGiK9b(final H5Event h5Event, RFQ3AA8 rfq3aa8) {
        p052bj.MY3jR.eLbhX59K().aXYSYCVY().execute(new Runnable() { // from class: kc.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                N1vNRFSd.fk0tr(this.njNibPNp, h5Event);
            }
        });
    }
}
