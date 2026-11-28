package zu;

import Z9.RB7yZ;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.NetworkResponse;
import com.android.volley.ParseError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyLog;
import com.android.volley.toolbox.HttpHeaderParser;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import klo.yui.bnm.NativeInteractor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.APIRequest;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ClientInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class LksRT6 extends Request {
    public static final String vskcqLTQ;
    public final U9.AAnYcst fdmP9GD;
    public final String gmzPK;
    public final Class njNibPNp;
    public final Response.Listener vo5p9AUA;
    public final String xINpNt2d;
    public final Gson zYD7SXW6;

    static {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("application/json; charset=%s", Arrays.copyOf(new Object[]{Constants.PROTOCOL_CHARSET}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        vskcqLTQ = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LksRT6(String url, Class myClass, String requestBody, Response.Listener listener, Response.ErrorListener errorListener) {
        String json;
        super(1, url, errorListener);
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(myClass, "myClass");
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(errorListener, "errorListener");
        this.njNibPNp = myClass;
        this.vo5p9AUA = listener;
        String TAG = LksRT6.class.getSimpleName();
        this.gmzPK = TAG;
        this.zYD7SXW6 = new Gson();
        setRetryPolicy(new DefaultRetryPolicy(5000, 0, 1.0f));
        U9.AAnYcst aAnYcst = new U9.AAnYcst();
        this.fdmP9GD = aAnYcst;
        LogUtil logUtil = LogUtil.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        logUtil.getClass();
        if (requestBody.length() == 0) {
            this.xINpNt2d = requestBody;
        } else {
            APIRequest aPIRequest = new APIRequest(null, null, null, null, null, 31, null);
            try {
                Intrinsics.checkNotNull(aAnYcst);
                String strOsx7Pl0E = osx7Pl0E();
                NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
                aPIRequest.setEncryptedRequest(aAnYcst.aXYSYCVY(requestBody, strOsx7Pl0E, nativeInteractor.getGetIvKey()));
                ClientInfo clientInfo = N5ObrQe.tJtGp6b;
                Integer numValueOf = clientInfo != null ? Integer.valueOf(clientInfo.getChannelId()) : null;
                Intrinsics.checkNotNull(numValueOf);
                aPIRequest.setChannelId(String.valueOf(numValueOf.intValue()));
                String url2 = getUrl();
                Intrinsics.checkNotNullExpressionValue(url2, "getUrl(...)");
                if (StringsKt.endsWith$default(url2, "validatedevice", false, 2, (Object) null)) {
                    aPIRequest.setKey(nativeInteractor.getIntegrityRsaKey());
                } else {
                    String url3 = getUrl();
                    Intrinsics.checkNotNullExpressionValue(url3, "getUrl(...)");
                    if (StringsKt.endsWith$default(url3, "api/rulesresultnew", false, 2, (Object) null)) {
                        aPIRequest.setKey(nativeInteractor.getCloseRuleResultRsaKey());
                    } else {
                        String url4 = getUrl();
                        Intrinsics.checkNotNullExpressionValue(url4, "getUrl(...)");
                        if (StringsKt.endsWith$default(url4, "fetchserverconfig", false, 2, (Object) null)) {
                            aPIRequest.setKey(dUI84());
                        } else {
                            String url5 = getUrl();
                            Intrinsics.checkNotNullExpressionValue(url5, "getUrl(...)");
                            if (StringsKt.endsWith$default(url5, nativeInteractor.analyticsEndpoint(), false, 2, (Object) null)) {
                                aPIRequest.setKey(eszJ2B0a());
                            } else {
                                aPIRequest.setKey(nativeInteractor.getEncryptedAESKey());
                            }
                        }
                    }
                }
                aPIRequest.setSessionId(nativeInteractor.getSessionToken());
                aPIRequest.setFlag("4.29.3");
                json = new Gson().toJson(aPIRequest);
            } catch (Exception e10) {
                LogUtil logUtil2 = LogUtil.INSTANCE;
                String TAG2 = this.gmzPK;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                logUtil2.error(TAG2, e10.toString(), e10);
                json = "";
            }
            Intrinsics.checkNotNull(json);
            this.xINpNt2d = json;
        }
        LogUtil logUtil3 = LogUtil.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(this.gmzPK, "TAG");
        logUtil3.getClass();
        setShouldCache(false);
        Z9.ANa7XE aNa7XE = Z9.ANa7XE.eszJ2B0a;
        Intrinsics.checkNotNullParameter(url, "url");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new RB7yZ(url, null), 2, null);
    }

    public static String dUI84() throws NoSuchAlgorithmException {
        NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
        if (nativeInteractor.getServerConfigKey().length() == 0) {
            SecureRandom secureRandom = new SecureRandom();
            KeyGenerator keyGenerator = KeyGenerator.getInstance(easypay.manager.Constants.ALGTHM_TYPE_AES);
            keyGenerator.init(128, secureRandom);
            SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
            LogUtil logUtil = LogUtil.INSTANCE;
            secretKeyGenerateKey.toString();
            logUtil.getClass();
            secretKeyGenerateKey.getEncoded().toString();
            Intrinsics.checkNotNullExpressionValue(p164fa.RFQ3AA8.zDWsfFRp(secretKeyGenerateKey.getEncoded()), "asHex(...)");
            String strZDWsfFRp = p164fa.RFQ3AA8.zDWsfFRp(secretKeyGenerateKey.getEncoded());
            Intrinsics.checkNotNullExpressionValue(strZDWsfFRp, "asHex(...)");
            nativeInteractor.setServerConfigKey(strZDWsfFRp);
        }
        return p164fa.AAnYcst.eLbhX59K(nativeInteractor.getServerConfigKey(), p164fa.AAnYcst.osx7Pl0E(nativeInteractor.getGetpublickey()));
    }

    public static String eszJ2B0a() throws NoSuchAlgorithmException {
        NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
        if (nativeInteractor.getAnalyticsKey().length() == 0) {
            SecureRandom secureRandom = new SecureRandom();
            KeyGenerator keyGenerator = KeyGenerator.getInstance(easypay.manager.Constants.ALGTHM_TYPE_AES);
            keyGenerator.init(128, secureRandom);
            SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
            LogUtil logUtil = LogUtil.INSTANCE;
            secretKeyGenerateKey.toString();
            logUtil.getClass();
            secretKeyGenerateKey.getEncoded().toString();
            Intrinsics.checkNotNullExpressionValue(p164fa.RFQ3AA8.zDWsfFRp(secretKeyGenerateKey.getEncoded()), "asHex(...)");
            String strZDWsfFRp = p164fa.RFQ3AA8.zDWsfFRp(secretKeyGenerateKey.getEncoded());
            Intrinsics.checkNotNullExpressionValue(strZDWsfFRp, "asHex(...)");
            nativeInteractor.setAnalyticsKey(strZDWsfFRp);
        }
        return p164fa.AAnYcst.eLbhX59K(nativeInteractor.getAnalyticsKey(), p164fa.AAnYcst.osx7Pl0E(nativeInteractor.getGetpublickey()));
    }

    @Override // com.android.volley.Request
    public final void deliverResponse(Object obj) {
        try {
            if (!Intrinsics.areEqual(obj, "") && obj != null) {
                LogUtil logUtil = LogUtil.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(this.gmzPK, "TAG");
                logUtil.getClass();
                this.vo5p9AUA.onResponse(obj);
                return;
            }
            LogUtil logUtil2 = LogUtil.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(this.gmzPK, "TAG");
            logUtil2.getClass();
            Response.ErrorListener errorListener = getErrorListener();
            if (errorListener != null) {
                errorListener.onErrorResponse(null);
            }
        } catch (Exception e10) {
            LogUtil logUtil3 = LogUtil.INSTANCE;
            logUtil3.getClass();
            String TAG = this.gmzPK;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            logUtil3.error(TAG, e10.toString(), e10);
        }
    }

    @Override // com.android.volley.Request
    public final byte[] getBody() {
        try {
            LogUtil logUtil = LogUtil.INSTANCE;
            String TAG = this.gmzPK;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            Intrinsics.checkNotNull(this.xINpNt2d);
            logUtil.getClass();
            String str = this.xINpNt2d;
            Charset charsetForName = Charset.forName(Constants.PROTOCOL_CHARSET);
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
            byte[] bytes = str.getBytes(charsetForName);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return bytes;
        } catch (UnsupportedEncodingException unused) {
            VolleyLog.wtf("Unsupported Encoding while trying to get the bytes of %s using %s", this.xINpNt2d, Constants.PROTOCOL_CHARSET);
            return null;
        }
    }

    @Override // com.android.volley.Request
    public final String getBodyContentType() {
        return vskcqLTQ;
    }

    @Override // com.android.volley.Request
    public final Map getHeaders() {
        HashMap map = new HashMap();
        String url = getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
        if (!StringsKt.contains$default((CharSequence) url, (CharSequence) "handshake", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) url, (CharSequence) FtzTzIH2.eszJ2B0a, false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) url, (CharSequence) "validatedevice", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) url, (CharSequence) "fetchserverconfig", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) url, (CharSequence) "analytics/signallogs", false, 2, (Object) null)) {
            map.put("Authorization", "Bearer " + vu.U080F.zPJpxWz());
            LogUtil logUtil = LogUtil.INSTANCE;
            map.toString();
            logUtil.getClass();
        }
        return map;
    }

    public final String osx7Pl0E() throws NoSuchAlgorithmException {
        String url = getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
        if (!StringsKt.endsWith$default(url, "handshake", false, 2, (Object) null)) {
            String url2 = getUrl();
            Intrinsics.checkNotNullExpressionValue(url2, "getUrl(...)");
            if (!StringsKt.endsWith$default(url2, FtzTzIH2.eszJ2B0a, false, 2, (Object) null)) {
                String url3 = getUrl();
                Intrinsics.checkNotNullExpressionValue(url3, "getUrl(...)");
                if (!StringsKt.endsWith$default(url3, "analytics/signallogs", false, 2, (Object) null)) {
                    String url4 = getUrl();
                    Intrinsics.checkNotNullExpressionValue(url4, "getUrl(...)");
                    if (StringsKt.endsWith$default(url4, "validatedevice", false, 2, (Object) null)) {
                        return NativeInteractor.INSTANCE.getIntegrityAESKey();
                    }
                    String url5 = getUrl();
                    Intrinsics.checkNotNullExpressionValue(url5, "getUrl(...)");
                    if (StringsKt.endsWith$default(url5, "api/rulesresultnew", false, 2, (Object) null)) {
                        return NativeInteractor.INSTANCE.getCloseRuleResultAESKey();
                    }
                    String url6 = getUrl();
                    Intrinsics.checkNotNullExpressionValue(url6, "getUrl(...)");
                    if (StringsKt.endsWith$default(url6, "fetchserverconfig", false, 2, (Object) null)) {
                        dUI84();
                        return NativeInteractor.INSTANCE.getServerConfigKey();
                    }
                    String url7 = getUrl();
                    Intrinsics.checkNotNullExpressionValue(url7, "getUrl(...)");
                    NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
                    if (!StringsKt.endsWith$default(url7, nativeInteractor.analyticsEndpoint(), false, 2, (Object) null)) {
                        return nativeInteractor.getAESKey();
                    }
                    eszJ2B0a();
                    return nativeInteractor.getAnalyticsKey();
                }
            }
        }
        return NativeInteractor.INSTANCE.getGetGcmKey();
    }

    @Override // com.android.volley.Request
    public final Response parseNetworkResponse(NetworkResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            byte[] data = response.data;
            Intrinsics.checkNotNullExpressionValue(data, "data");
            Charset charsetForName = Charset.forName(HttpHeaderParser.parseCharset(response.headers));
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
            String str = new String(data, charsetForName);
            if (!StringsKt.contains$default((CharSequence) str, (CharSequence) "response", false, 2, (Object) null)) {
                LogUtil logUtil = LogUtil.INSTANCE;
                StringsKt.isBlank(str);
                logUtil.getClass();
                Response responseSuccess = Response.success(this.zYD7SXW6.fromJson(str, this.njNibPNp), N1vNRFSd.eszJ2B0a(response));
                Intrinsics.checkNotNull(responseSuccess);
                return responseSuccess;
            }
            LogUtil logUtil2 = LogUtil.INSTANCE;
            getUrl();
            logUtil2.getClass();
            try {
                JsonObject asJsonObject = new JsonParser().parse(str).getAsJsonObject();
                Intrinsics.checkNotNullExpressionValue(this.gmzPK, "TAG");
                asJsonObject.get("response").getAsString();
                U9.AAnYcst aAnYcst = this.fdmP9GD;
                Intrinsics.checkNotNull(aAnYcst);
                str = aAnYcst.eszJ2B0a(asJsonObject.get("response").getAsString(), osx7Pl0E(), NativeInteractor.INSTANCE.getGetIvKey());
            } catch (Exception e10) {
                LogUtil logUtil3 = LogUtil.INSTANCE;
                String TAG = this.gmzPK;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                logUtil3.error(TAG, "Server ->>> Response decryption - url: " + getUrl() + " & error:  " + e10, e10);
            }
            LogUtil logUtil4 = LogUtil.INSTANCE;
            getUrl();
            logUtil4.getClass();
            Response responseSuccess2 = Response.success(this.zYD7SXW6.fromJson(str, this.njNibPNp), N1vNRFSd.eszJ2B0a(response));
            Intrinsics.checkNotNull(responseSuccess2);
            return responseSuccess2;
        } catch (JsonSyntaxException e11) {
            LogUtil logUtil5 = LogUtil.INSTANCE;
            String TAG2 = this.gmzPK;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            logUtil5.exception(TAG2, e11);
            Response responseError = Response.error(new ParseError(e11));
            Intrinsics.checkNotNullExpressionValue(responseError, "error(...)");
            return responseError;
        } catch (UnsupportedEncodingException e12) {
            LogUtil logUtil6 = LogUtil.INSTANCE;
            String TAG3 = this.gmzPK;
            Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
            logUtil6.exception(TAG3, e12);
            Response responseError2 = Response.error(new ParseError(e12));
            Intrinsics.checkNotNullExpressionValue(responseError2, "error(...)");
            return responseError2;
        }
    }
}
