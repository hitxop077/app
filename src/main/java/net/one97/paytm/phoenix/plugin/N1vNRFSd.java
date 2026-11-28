package net.one97.paytm.phoenix.plugin;

import android.text.TextUtils;
import android.util.Base64;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.data.H5EventHttpRequest;
import net.one97.paytm.phoenix.provider.PhoenixHttpProvider;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class N1vNRFSd extends net.one97.paytm.phoenix.core.AAnYcst {
    public static final MY3jR njNibPNp = new MY3jR(null);
    public static final int vo5p9AUA = 12;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int eszJ2B0a() {
            return N1vNRFSd.vo5p9AUA;
        }

        public MY3jR() {
        }
    }

    public N1vNRFSd() {
        super("httpRequest", "paytmHttpRequest", "paytmAdditionalNetworkLogging");
    }

    public static final void c1pvtY(N1vNRFSd n1vNRFSd, Wi.MY3jR mY3jR, H5EventHttpRequest h5EventHttpRequest, H5Event h5Event, Fi.RFQ3AA8 rfq3aa8, Map map) throws JSONException {
        n1vNRFSd.mK94T(mY3jR, h5EventHttpRequest, h5Event, rfq3aa8, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void eImdmIyv(Ref.ObjectRef objectRef, N1vNRFSd n1vNRFSd, H5Event h5Event, Fi.RFQ3AA8 rfq3aa8, H5EventHttpRequest h5EventHttpRequest, Wi.AAnYcst aAnYcst) throws JSONException {
        N1vNRFSd n1vNRFSd2;
        H5Event h5Event2;
        Fi.RFQ3AA8 rfq3aa9;
        String str;
        String strValueOf;
        JSONObject jSONObject = new JSONObject();
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a("HttpRequestPlugin", "response=" + aAnYcst);
        ycaGN.eszJ2B0a("HttpRequestPlugin", "requestId=" + objectRef.element);
        Si.MY3jR.oyaOvpOs(jSONObject, "requestId", objectRef.element);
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
                        n1vNRFSd.nyeBEo(h5Event, i10, rfq3aa8, aAnYcst.zDWsfFRp(), (String) objectRef.element);
                        return;
                    }
                }
            }
            n1vNRFSd2 = n1vNRFSd;
            h5Event2 = h5Event;
            rfq3aa9 = rfq3aa8;
            byte[] bArrEszJ2B0a = aAnYcst.eszJ2B0a();
            if (bArrEszJ2B0a != null) {
                if (Intrinsics.areEqual("base64", h5EventHttpRequest.getResponseType())) {
                    str = Base64.encodeToString(bArrEszJ2B0a, 2);
                    Intrinsics.checkNotNull(str);
                } else {
                    String responseCharset = h5EventHttpRequest.getResponseCharset();
                    if (responseCharset == null || StringsKt.isBlank(responseCharset)) {
                        str = new String(bArrEszJ2B0a, Charsets.UTF_8);
                    } else {
                        Charset charsetForName = Charset.forName(h5EventHttpRequest.getResponseCharset());
                        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                        str = new String(bArrEszJ2B0a, charsetForName);
                    }
                }
                jSONObject.put("data", str);
            }
            Map mapAXYSYCVY = aAnYcst.aXYSYCVY();
            if (mapAXYSYCVY != null && !mapAXYSYCVY.isEmpty()) {
                Map mapOyaOvpOs = n1vNRFSd2.oyaOvpOs(mapAXYSYCVY);
                jSONObject.put("headersStr", n1vNRFSd2.n84TFkA9(mapOyaOvpOs));
                jSONObject.put("headers", new JSONObject(mapOyaOvpOs));
            }
        } else {
            n1vNRFSd2 = n1vNRFSd;
            h5Event2 = h5Event;
            rfq3aa9 = rfq3aa8;
        }
        n1vNRFSd2.fk0tr(h5Event2, rfq3aa9, jSONObject);
    }

    public static final void egsKh(N1vNRFSd n1vNRFSd, H5Event h5Event, JSONObject jSONObject, Fi.RFQ3AA8 rfq3aa8) {
        Intrinsics.checkNotNull(h5Event);
        n1vNRFSd.sendSuccessResult(h5Event, jSONObject, true, rfq3aa8);
    }

    private final void fk0tr(final H5Event h5Event, final Fi.RFQ3AA8 rfq3aa8, final JSONObject jSONObject) {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("HttpRequestPlugin", "sendBridgeResult");
        p052bj.MY3jR.eLbhX59K().aXYSYCVY().execute(new Runnable() { // from class: net.one97.paytm.phoenix.plugin.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                N1vNRFSd.egsKh(this.njNibPNp, h5Event, jSONObject, rfq3aa8);
            }
        });
    }

    private final void jdF33N(final H5Event h5Event, Fi.RFQ3AA8 rfq3aa8) {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("HttpRequestPlugin", "sendBridgeResult");
        p052bj.MY3jR.eLbhX59K().aXYSYCVY().execute(new Runnable() { // from class: net.one97.paytm.phoenix.plugin.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                N1vNRFSd.z3luKc(this.njNibPNp, h5Event);
            }
        });
    }

    private final String n84TFkA9(Map map) {
        StringBuilder sb2 = new StringBuilder();
        for (Object obj : map.keySet()) {
            Object obj2 = map.get(obj);
            if (obj2 != null) {
                List list = (List) obj2;
                if (!list.isEmpty()) {
                    int size = ((Collection) obj2).size();
                    for (int i10 = 0; i10 < size; i10++) {
                        Object obj3 = list.get(i10);
                        String str = obj3 instanceof String ? (String) obj3 : null;
                        if (str != null && !StringsKt.isBlank(str) && !StringsKt.isBlank((CharSequence) obj)) {
                            sb2.append((String) obj);
                            sb2.append(p497q7.SFMiYa.COLON);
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

    private final Map oyaOvpOs(Map map) {
        List list;
        HashMap map2 = new HashMap();
        for (String str : map.keySet()) {
            if (!TextUtils.isEmpty(str) && (list = (List) map.get(str)) != null) {
                map2.put(str, list);
            }
        }
        return map2;
    }

    public static /* synthetic */ void wtGiK9b(N1vNRFSd n1vNRFSd, H5Event h5Event, int i10, Fi.RFQ3AA8 rfq3aa8, String str, String str2, int i11, Object obj) throws JSONException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendFailed");
        }
        if ((i11 & 8) != 0) {
            str = null;
        }
        if ((i11 & 16) != 0) {
            str2 = null;
        }
        n1vNRFSd.nyeBEo(h5Event, i10, rfq3aa8, str, str2);
    }

    public static final void z3luKc(N1vNRFSd n1vNRFSd, H5Event h5Event) {
        Intrinsics.checkNotNull(h5Event);
        n1vNRFSd.sendSuccessResult(h5Event, null, true);
    }

    public final boolean bsO5Vo(H5Event h5Event) throws JSONException {
        H5Event h5Event2;
        JSONObject params = h5Event.getParams();
        String strOptString = params != null ? params.optString("requestId") : null;
        if (strOptString == null || StringsKt.isBlank(strOptString)) {
            sendErrorWithAdditionalMessage(h5Event, Fi.AAnYcst.INVALID_PARAM, "requestId is required");
            return false;
        }
        JSONObject jSONObjectOptJSONObject = params.optJSONObject(p497q7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY);
        if (!Si.MY3jR.uTIfLNK0(jSONObjectOptJSONObject)) {
            sendErrorWithAdditionalMessage(h5Event, Fi.AAnYcst.INVALID_PARAM, "extraData is required");
            return false;
        }
        String strOptString2 = jSONObjectOptJSONObject.optString("KEY1");
        String strOptString3 = jSONObjectOptJSONObject.optString("KEY2");
        if ((strOptString2 == null || StringsKt.isBlank(strOptString2)) && (strOptString3 == null || StringsKt.isBlank(strOptString3))) {
            sendErrorWithAdditionalMessage(h5Event, Fi.AAnYcst.INVALID_PARAM, "either KEY1 or KEY2 is required");
            return false;
        }
        PhoenixHttpProvider phoenixHttpProvider = (PhoenixHttpProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixHttpProvider.class.getName());
        if (phoenixHttpProvider == null) {
            sendErrorWithAdditionalMessage(h5Event, Fi.AAnYcst.NOT_FOUND, "PhoenixHttpProvider not found");
            return false;
        }
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        Intrinsics.checkNotNull(strOptString2);
        if (!StringsKt.isBlank(strOptString2)) {
            mapCreateMapBuilder.put("KEY1", strOptString2);
        }
        Intrinsics.checkNotNull(strOptString3);
        if (!StringsKt.isBlank(strOptString3)) {
            mapCreateMapBuilder.put("KEY2", strOptString3);
        }
        try {
            phoenixHttpProvider.logAdditionalNetworkData(strOptString, MapsKt.build(mapCreateMapBuilder));
            addDataInResult("success", Boolean.TRUE);
            h5Event2 = h5Event;
            try {
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event2, null, false, 6, null);
                return true;
            } catch (Exception e10) {
                e = e10;
                Exception exc = e;
                Fi.AAnYcst aAnYcst = Fi.AAnYcst.UNKNOWN_ERROR;
                String message = exc.getMessage();
                if (message == null) {
                    message = "Unknown error";
                }
                sendErrorWithAdditionalMessage(h5Event2, aAnYcst, message);
                return false;
            }
        } catch (Exception e11) {
            e = e11;
            h5Event2 = h5Event;
        }
    }

    public abstract String eTQUrp(Wi.MY3jR mY3jR, Si.RFQ3AA8 rfq3aa8, Map map);

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003e, code lost:
    
        if (r0.equals("httpRequest") == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0057, code lost:
    
        if (r0.equals("paytmHttpRequest") == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        return sMxPLer(r5, r6);
     */
    @Override // net.one97.paytm.phoenix.core.AAnYcst
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean handleEvent(net.one97.paytm.phoenix.api.H5Event r5, Fi.RFQ3AA8 r6) {
        /*
            r4 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "bridgeContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            super.handleEvent(r5, r6)
            net.one97.paytm.phoenix.util.YcaGN r0 = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a
            java.lang.String r1 = "HttpRequestPlugin"
            java.lang.String r2 = "handleEvent"
            r0.eszJ2B0a(r1, r2)
            boolean r0 = r4.isValidParam(r5)
            r1 = 0
            if (r0 != 0) goto L1e
            return r1
        L1e:
            java.lang.String r0 = r5.getBridgeName()
            if (r0 == 0) goto L5f
            int r2 = r0.hashCode()
            r3 = -1351484154(0xffffffffaf71fd06, float:-2.2008714E-10)
            if (r2 == r3) goto L50
            r3 = 1068438425(0x3faf1399, float:1.3677856)
            if (r2 == r3) goto L41
            r3 = 1950177511(0x743d58e7, float:6.0006547E31)
            if (r2 == r3) goto L38
            goto L5f
        L38:
            java.lang.String r2 = "httpRequest"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L5a
            goto L5f
        L41:
            java.lang.String r6 = "paytmAdditionalNetworkLogging"
            boolean r6 = r0.equals(r6)
            if (r6 != 0) goto L4b
            goto L5f
        L4b:
            boolean r5 = r4.bsO5Vo(r5)
            return r5
        L50:
            java.lang.String r2 = "paytmHttpRequest"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L5a
            goto L5f
        L5a:
            boolean r5 = r4.sMxPLer(r5, r6)
            return r5
        L5f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.phoenix.plugin.N1vNRFSd.handleEvent(net.one97.paytm.phoenix.api.H5Event, Fi.RFQ3AA8):boolean");
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.String] */
    public final void mK94T(Wi.MY3jR request, final H5EventHttpRequest requestModel, final H5Event event, final Fi.RFQ3AA8 bridgeContext, Map map) throws JSONException {
        String str;
        boolean zOptBoolean;
        boolean zOptBoolean2;
        boolean zOptBoolean3;
        boolean zOptBoolean4;
        boolean zOptBoolean5;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        try {
            JSONObject params = event.getParams();
            String strR5PETn = null;
            if (params != null) {
                zOptBoolean5 = params.has("setDefaultParamsNeeded") ? params.optBoolean("setDefaultParamsNeeded") : true;
                String strOptString = params.has("screenName") ? params.optString("screenName") : null;
                zOptBoolean2 = params.has("skipSiteIdInUrl") ? params.optBoolean("skipSiteIdInUrl") : false;
                zOptBoolean3 = params.has("appendSimSubscriptionId") ? params.optBoolean("appendSimSubscriptionId") : false;
                zOptBoolean4 = params.has("setNoNetworkCacheEnabled") ? params.optBoolean("setNoNetworkCacheEnabled") : false;
                zOptBoolean = params.has("shouldSendIntegrityToken") ? params.optBoolean("shouldSendIntegrityToken") : false;
                str = strOptString;
            } else {
                str = null;
                zOptBoolean = false;
                zOptBoolean2 = false;
                zOptBoolean3 = false;
                zOptBoolean4 = false;
                zOptBoolean5 = true;
            }
            if (map != null) {
                map.put("setDefaultParamsNeeded", Boolean.valueOf(zOptBoolean5));
            }
            JSONObject params2 = event.getParams();
            String strOptString2 = params2 != null ? params2.optString("verticalName") : null;
            if (strOptString2 == null || strOptString2.length() == 0) {
                strOptString2 = null;
            }
            if (strOptString2 == null) {
                Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
                if (archServiceProviderImpl != null && (mY3jRDUI84 = archServiceProviderImpl.dUI84()) != null && (mY3jRQ1ORKN = mY3jRDUI84.q1ORKN()) != null) {
                    strR5PETn = mY3jRQ1ORKN.r5PETn();
                }
                strOptString2 = strR5PETn == null ? "H5" : strR5PETn;
            }
            if (map != null) {
                map.put("verticalName", strOptString2);
            }
            if (map != null) {
                map.put("timeOut", requestModel.getTimeout());
            }
            if (map != null) {
                map.put("skipSiteIdInUrl", Boolean.valueOf(zOptBoolean2));
            }
            if (map != null) {
                map.put("screenName", str);
            }
            if (map != null) {
                map.put("appendSimSubscriptionId", Boolean.valueOf(zOptBoolean3));
            }
            if (map != null) {
                map.put("setNoNetworkCacheEnabled", Boolean.valueOf(zOptBoolean4));
            }
            if (map != null) {
                map.put("Is_custom_deeplink", Boolean.valueOf(!PhoenixManager.INSTANCE.isFromDeepLinkStatus$phoenix_release()));
            }
            if (map != null) {
                map.put("shouldSendIntegrityToken", Boolean.valueOf(zOptBoolean));
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            try {
                objectRef.element = eTQUrp(request, new Si.RFQ3AA8() { // from class: net.one97.paytm.phoenix.plugin.RFQ3AA8
                    @Override // Si.RFQ3AA8
                    public final void eszJ2B0a(Wi.AAnYcst aAnYcst) throws JSONException {
                        N1vNRFSd.eImdmIyv(objectRef, this, event, bridgeContext, requestModel, aAnYcst);
                    }
                }, map);
            } catch (Exception e10) {
                e = e10;
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eLbhX59K("HttpRequestPlugin", "decode response", e);
                wtGiK9b(this, event, 12, bridgeContext, null, null, 24, null);
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    public final void nyeBEo(H5Event event, int i10, Fi.RFQ3AA8 bridgeContext, String str, String str2) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("HttpRequestPlugin", "sendFailed");
        addDataInResult(AddMoneyConstants.THIRD_PARTY_ERROR, Integer.valueOf(i10));
        if (str != null) {
            addDataInResult("errorMessage", str);
        }
        if (str2 != null) {
            addDataInResult("requestId", str2);
        }
        jdF33N(event, bridgeContext);
    }

    /* JADX WARN: Code duplicated, block: B:121:0x023b  */
    /* JADX WARN: Code duplicated, block: B:122:0x0243  */
    /* JADX WARN: Code duplicated, block: B:124:0x0247  */
    /* JADX WARN: Code duplicated, block: B:127:0x0256  */
    /* JADX WARN: Code duplicated, block: B:128:0x0297  */
    /* JADX WARN: Code duplicated, block: B:146:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:148:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:149:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:151:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:152:0x02e1  */
    public final boolean sMxPLer(final H5Event h5Event, final Fi.RFQ3AA8 rfq3aa8) throws JSONException {
        Object obj;
        Boolean bool;
        Object obj2;
        ArrayList arrayList;
        final LinkedHashMap linkedHashMap;
        Boolean bool2;
        Boolean bool3;
        Boolean bool4;
        Boolean bool5;
        Boolean bool6;
        Boolean bool7;
        Boolean bool8;
        String str;
        Boolean bool9;
        String str2;
        Integer num;
        String str3;
        boolean z10;
        int size;
        final H5EventHttpRequest h5EventHttpRequest;
        String url;
        JSONArray jSONArrayOptJSONArray;
        String strOptString;
        JSONObject params = h5Event.getParams();
        String strOptString2 = params != null ? params.optString("url") : null;
        String strOptString3 = params != null ? params.optString("method") : null;
        Object objOpt = params != null ? params.opt("data") : null;
        Integer numValueOf = params != null ? Integer.valueOf(params.optInt("timeout")) : null;
        String strOptString4 = params != null ? params.optString(p497q7.SFMiYa.KEY_RESPONSE_TYPE) : null;
        String strOptString5 = params != null ? params.optString("responseCharset") : null;
        JSONObject jSONObjectOptJSONObject = params != null ? params.optJSONObject("headers") : null;
        String strOptString6 = params != null ? params.optString("uniqueCacheKey") : null;
        String strOptString7 = params != null ? params.optString("apiPriority") : null;
        String strOptString8 = params != null ? params.optString("sourceVerticalName") : null;
        Boolean boolValueOf = params != null ? Boolean.valueOf(params.optBoolean("handleGzipErrorResponse", false)) : null;
        Object obj3 = objOpt;
        Boolean boolValueOf2 = params != null ? Boolean.valueOf(params.optBoolean("shouldHandleError", true)) : null;
        String str4 = strOptString4;
        String strOptString9 = params != null ? params.optString("ssoKey") : null;
        JSONObject jSONObject = jSONObjectOptJSONObject;
        String str5 = strOptString2;
        Boolean boolValueOf3 = params != null ? Boolean.valueOf(params.optBoolean("enableAdditionalLogging", false)) : null;
        Integer num2 = numValueOf;
        Boolean boolValueOf4 = params != null ? Boolean.valueOf(params.optBoolean("shouldSendDeviceFingerprint", false)) : null;
        String str6 = strOptString3;
        Boolean boolValueOf5 = params != null ? Boolean.valueOf(params.optBoolean("enableIpv6", false)) : null;
        Boolean boolValueOf6 = params != null ? Boolean.valueOf(params.optBoolean("enableOkhttp", false)) : null;
        Boolean boolValueOf7 = params != null ? Boolean.valueOf(params.optBoolean("enableNetworkSwitch", false)) : null;
        Boolean boolValueOf8 = params != null ? Boolean.valueOf(params.optBoolean("setZrt", false)) : null;
        Boolean boolValueOf9 = params != null ? Boolean.valueOf(params.optBoolean("setApt", false)) : null;
        Boolean boolValueOf10 = params != null ? Boolean.valueOf(params.optBoolean("setE2EEncryption", false)) : null;
        String str7 = (params == null || (strOptString = params.optString("setNonce", "")) == null || StringsKt.isBlank(strOptString)) ? null : strOptString;
        Boolean boolValueOf11 = params != null ? Boolean.valueOf(params.optBoolean("enableSigner", false)) : null;
        if (params != null && (jSONArrayOptJSONArray = params.optJSONArray("signerHeaders")) != null) {
            obj = "signerHeaders";
            bool = boolValueOf11;
            arrayList = new ArrayList(jSONArrayOptJSONArray.length());
            int length = jSONArrayOptJSONArray.length();
            obj2 = "enableAdditionalLogging";
            int i10 = 0;
            while (i10 < length) {
                String strOptString10 = jSONArrayOptJSONArray.optString(i10, "");
                Intrinsics.checkNotNull(strOptString10);
                String str8 = !StringsKt.isBlank(strOptString10) ? strOptString10 : null;
                if (str8 != null) {
                    arrayList.add(str8);
                }
                i10++;
                jSONArrayOptJSONArray = jSONArrayOptJSONArray;
            }
            if (arrayList.isEmpty()) {
            }
            linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("volleyCacheKey", strOptString6);
            linkedHashMap.put("handleGzipErrorResponse", boolValueOf);
            linkedHashMap.put("shouldHandleError", boolValueOf2);
            linkedHashMap.put("apiPriority", strOptString7);
            linkedHashMap.put("sourceVerticalName", strOptString8);
            linkedHashMap.put("ssoKey", strOptString9);
            linkedHashMap.put(obj2, boolValueOf3);
            linkedHashMap.put("shouldSendDeviceFingerprint", boolValueOf4);
            bool2 = boolValueOf5;
            linkedHashMap.put("enableIpv6", bool2);
            bool3 = boolValueOf6;
            linkedHashMap.put("enableOkhttp", bool3);
            bool4 = boolValueOf7;
            linkedHashMap.put("enableNetworkSwitch", bool4);
            bool5 = boolValueOf8;
            linkedHashMap.put("setZrt", bool5);
            bool6 = boolValueOf9;
            linkedHashMap.put("setApt", bool6);
            bool7 = boolValueOf10;
            linkedHashMap.put("setE2EEncryption", bool7);
            bool8 = bool;
            linkedHashMap.put("enableSigner", bool8);
            if (str7 != null) {
                str = str7;
                linkedHashMap.put("setNonce", str);
            } else {
                str = str7;
            }
            if (arrayList != null) {
                linkedHashMap.put(obj, arrayList);
            }
            bool9 = Boolean.TRUE;
            if (Intrinsics.areEqual(bool4, bool9)) {
                net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("[httpBridge] enableNetworkSwitch=true enableOkhttp=");
                sb2.append(bool3);
                sb2.append(" enableIpv6=");
                sb2.append(bool2);
                sb2.append(" method=");
                str3 = str6;
                sb2.append(str3);
                sb2.append(" timeout=");
                num = num2;
                sb2.append(num);
                sb2.append(" url=");
                str2 = str5;
                sb2.append(str2);
                ycaGN.eszJ2B0a("NwCellSw", sb2.toString());
            } else {
                str2 = str5;
                num = num2;
                str3 = str6;
            }
            if (Intrinsics.areEqual(bool2, bool9) || Intrinsics.areEqual(bool3, bool9) || Intrinsics.areEqual(bool4, bool9) || Intrinsics.areEqual(bool5, bool9) || Intrinsics.areEqual(bool6, bool9) || str != null || Intrinsics.areEqual(bool7, bool9) || Intrinsics.areEqual(bool8, bool9)) {
                net.one97.paytm.phoenix.util.YcaGN ycaGN2 = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
                if (str != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (arrayList != 0) {
                    size = arrayList.size();
                } else {
                    size = 0;
                }
                ycaGN2.eszJ2B0a("HttpRequestPlugin", "[HttpBridge] enableIpv6=" + bool2 + " enableOkhttp=" + bool3 + " enableNetworkSwitch=" + bool4 + " setZrt=" + bool5 + " setApt=" + bool6 + " setNonce=" + z10 + " setE2EEncryption=" + bool7 + " enableSigner=" + bool8 + " signerHeaders=" + size + " url=" + str2);
            }
            h5EventHttpRequest = new H5EventHttpRequest(str2, str3, obj3, num, str4, strOptString5, jSONObject);
            if (num == null && num.intValue() < 0) {
                wtGiK9b(this, h5Event, 3, rfq3aa8, null, null, 24, null);
                return false;
            }
            url = h5EventHttpRequest.getUrl();
            if (url != null || StringsKt.isBlank(url)) {
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("HttpRequestPlugin", "handleEvent fail");
                wtGiK9b(this, h5Event, 2, rfq3aa8, null, null, 24, null);
                return false;
            }
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            JSONObject headers = h5EventHttpRequest.getHeaders();
            JSONObject jSONObject3 = headers != null ? headers : jSONObject2;
            HashMap map = new HashMap();
            String responseCharset = h5EventHttpRequest.getResponseCharset();
            map.put("Accept-Charset", (responseCharset == null || StringsKt.isBlank(responseCharset)) ? "UTF-8" : h5EventHttpRequest.getResponseCharset());
            if (h5EventHttpRequest.getData() == null) {
                h5EventHttpRequest.setData(new JSONObject());
            }
            final Wi.MY3jR mY3jR = new Wi.MY3jR(h5EventHttpRequest.getUrl(), h5EventHttpRequest.getTimeout(), jSONArray, jSONObject3, map, h5EventHttpRequest.getMethod(), String.valueOf(h5EventHttpRequest.getData()));
            p052bj.MY3jR.eLbhX59K().eszJ2B0a().execute(new Runnable() { // from class: net.one97.paytm.phoenix.plugin.MY3jR
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    N1vNRFSd.c1pvtY(this.njNibPNp, mY3jR, h5EventHttpRequest, h5Event, rfq3aa8, linkedHashMap);
                }
            });
            return true;
        }
        obj = "signerHeaders";
        bool = boolValueOf11;
        obj2 = "enableAdditionalLogging";
        arrayList = null;
        linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("volleyCacheKey", strOptString6);
        linkedHashMap.put("handleGzipErrorResponse", boolValueOf);
        linkedHashMap.put("shouldHandleError", boolValueOf2);
        linkedHashMap.put("apiPriority", strOptString7);
        linkedHashMap.put("sourceVerticalName", strOptString8);
        linkedHashMap.put("ssoKey", strOptString9);
        linkedHashMap.put(obj2, boolValueOf3);
        linkedHashMap.put("shouldSendDeviceFingerprint", boolValueOf4);
        bool2 = boolValueOf5;
        linkedHashMap.put("enableIpv6", bool2);
        bool3 = boolValueOf6;
        linkedHashMap.put("enableOkhttp", bool3);
        bool4 = boolValueOf7;
        linkedHashMap.put("enableNetworkSwitch", bool4);
        bool5 = boolValueOf8;
        linkedHashMap.put("setZrt", bool5);
        bool6 = boolValueOf9;
        linkedHashMap.put("setApt", bool6);
        bool7 = boolValueOf10;
        linkedHashMap.put("setE2EEncryption", bool7);
        bool8 = bool;
        linkedHashMap.put("enableSigner", bool8);
        if (str7 != null) {
            str = str7;
            linkedHashMap.put("setNonce", str);
        } else {
            str = str7;
        }
        if (arrayList != null) {
            linkedHashMap.put(obj, arrayList);
        }
        bool9 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool4, bool9)) {
            net.one97.paytm.phoenix.util.YcaGN ycaGN3 = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
            StringBuilder sb3 = new StringBuilder();
            sb3.append("[httpBridge] enableNetworkSwitch=true enableOkhttp=");
            sb3.append(bool3);
            sb3.append(" enableIpv6=");
            sb3.append(bool2);
            sb3.append(" method=");
            str3 = str6;
            sb3.append(str3);
            sb3.append(" timeout=");
            num = num2;
            sb3.append(num);
            sb3.append(" url=");
            str2 = str5;
            sb3.append(str2);
            ycaGN3.eszJ2B0a("NwCellSw", sb3.toString());
        } else {
            str2 = str5;
            num = num2;
            str3 = str6;
        }
        if (Intrinsics.areEqual(bool2, bool9)) {
            net.one97.paytm.phoenix.util.YcaGN ycaGN4 = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
            if (str != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (arrayList != 0) {
                size = arrayList.size();
            } else {
                size = 0;
            }
            ycaGN4.eszJ2B0a("HttpRequestPlugin", "[HttpBridge] enableIpv6=" + bool2 + " enableOkhttp=" + bool3 + " enableNetworkSwitch=" + bool4 + " setZrt=" + bool5 + " setApt=" + bool6 + " setNonce=" + z10 + " setE2EEncryption=" + bool7 + " enableSigner=" + bool8 + " signerHeaders=" + size + " url=" + str2);
        } else {
            net.one97.paytm.phoenix.util.YcaGN ycaGN5 = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
            if (str != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (arrayList != 0) {
                size = arrayList.size();
            } else {
                size = 0;
            }
            ycaGN5.eszJ2B0a("HttpRequestPlugin", "[HttpBridge] enableIpv6=" + bool2 + " enableOkhttp=" + bool3 + " enableNetworkSwitch=" + bool4 + " setZrt=" + bool5 + " setApt=" + bool6 + " setNonce=" + z10 + " setE2EEncryption=" + bool7 + " enableSigner=" + bool8 + " signerHeaders=" + size + " url=" + str2);
        }
        h5EventHttpRequest = new H5EventHttpRequest(str2, str3, obj3, num, str4, strOptString5, jSONObject);
        if (num == null) {
        }
        url = h5EventHttpRequest.getUrl();
        if (url != null) {
        }
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("HttpRequestPlugin", "handleEvent fail");
        wtGiK9b(this, h5Event, 2, rfq3aa8, null, null, 24, null);
        return false;
    }
}
