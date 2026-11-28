package p558s8;

import A8.MY3jR;
import C8.JQAVH;
import C8.LNd998w;
import android.content.Context;
import android.os.Build;
import android.webkit.URLUtil;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.PBCommonNetworkCallBuilder;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.utils.PBNetworkAppUtility;
import com.paytmbank.oauth.OauthModule;
import com.paytmbank.oauth.login.LoginActivity;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p497q7.VVpVRy;
import p588t8.LoginTokenResModel;
import p588t8.ResponseData;
import p588t8.WorkflowInitiationResModel;
import p765z8.DebStatusAPIModel;
import p765z8.FetchUserDetailsModel;
import p765z8.InitiateDebAPIModel;
import p765z8.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    public final void aXYSYCVY(Context context, PBNetworkCommonApiListener listener, String mobile, String ssId, String operator) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        Intrinsics.checkNotNullParameter(ssId, "ssId");
        Intrinsics.checkNotNullParameter(operator, "operator");
        String strUTIfLNK0 = p498q8.AAnYcst.eszJ2B0a.eszJ2B0a().uTIfLNK0();
        if (URLUtil.isValidUrl(strUTIfLNK0)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("requestId=" + eszJ2B0a.zPJpxWz());
            sb2.append("&");
            sb2.append("simSubscriptionId=" + ssId);
            sb2.append("&");
            String MANUFACTURER = Build.MANUFACTURER;
            Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
            sb2.append("deviceManufacturer=" + StringsKt.replace$default(MANUFACTURER, " ", "_", false, 4, (Object) null));
            sb2.append("&");
            String MODEL = Build.MODEL;
            Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
            sb2.append("deviceName=" + StringsKt.replace$default(MODEL, " ", "_", false, 4, (Object) null));
            String str = strUTIfLNK0 + "?" + sb2.toString();
            Map mapOsx7Pl0E = osx7Pl0E(context);
            HashMap map = new HashMap();
            LNd998w lNd998w = LNd998w.eszJ2B0a;
            map.put("clientId", lNd998w.eszJ2B0a());
            map.put("workflowName", SDKConstants.RISK_VERIFICATION_METHOD_DEVICE_BINDING);
            map.put("iss", "bos");
            mapOsx7Pl0E.put("authorization", lNd998w.zPJpxWz(map));
            mapOsx7Pl0E.put("Authorization-Type", "jwt_token");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("workflowName", SDKConstants.RISK_VERIFICATION_METHOD_DEVICE_BINDING);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("phoneNumber", mobile);
                jSONObject2.put("operator", operator);
                jSONObject2.put("isRootedDevice", OauthModule.getOathDataProvider().isRootedDevice());
                jSONObject2.put("token", OauthModule.getOathDataProvider().getSessionToken());
                jSONObject.put("inputParams", jSONObject2);
            } catch (JSONException e10) {
                e10.getMessage();
            }
            String name = AAnYcst.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            PBCommonNetworkCallBuilder requestBody = dUI84(context, name).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT).setType(PBCommonNetworkCall.MethodType.POST).setUrl(str).setRequestHeaders(mapOsx7Pl0E).setRequestBody(jSONObject.toString());
            Intrinsics.checkNotNullExpressionValue(requestBody, "setRequestBody(...)");
            PBCommonNetworkCall pBCommonNetworkCallBuild = MY3jR.eszJ2B0a(requestBody, listener).setModel(new InitiateDebAPIModel(null, null, null, null, null, null, null, null, 255, null)).setRetryCount(0).build();
            Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
            pBCommonNetworkCallBuild.setShouldSkipCache(true);
            if (PBNetworkAppUtility.isNetworkAvailable(context)) {
                pBCommonNetworkCallBuild.performNetworkRequest();
            } else {
                listener.handleErrorCode(-1, null, new PBNetworkCustomError());
            }
        }
    }

    public final PBCommonNetworkCallBuilder dUI84(Context context, String str) {
        PBCommonNetworkCallBuilder pBCommonNetworkCallBuilderAppendSimSubscriptionId = new PBCommonNetworkCallBuilder().setContext(context).setScreenName(str).setVerticalId(PBCommonNetworkCall.VerticalId.PB_OAUTH).setDefaultParamsNeeded(false).setShouldAddSiteIdInUrl(false).appendSimSubscriptionId(true);
        Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuilderAppendSimSubscriptionId, "appendSimSubscriptionId(...)");
        return pBCommonNetworkCallBuilderAppendSimSubscriptionId;
    }

    public final void eLbhX59K(Context context, PBNetworkCommonApiListener listener, String userName, String password) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(userName, "userName");
        Intrinsics.checkNotNullParameter(password, "password");
        String strYxejkub = p498q8.AAnYcst.eszJ2B0a.eszJ2B0a().yxejkub();
        if (URLUtil.isValidUrl(strYxejkub)) {
            String str = Lx1jI.aXYSYCVY(context, strYxejkub) + "&requestId=" + zPJpxWz();
            Map mapOsx7Pl0E = osx7Pl0E(context);
            mapOsx7Pl0E.put("Client-Public-Key-Version", "v3");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("workflowName", "RETAIL_APP_CUSTOM_USERNAME_LOGIN");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(SFMiYa.KEY_RESPONSE_TYPE, "authorization_code");
                jSONObject2.put("redirectUri", rjljd6i());
                jSONObject2.put("state", "1234");
                jSONObject2.put("scope", "login");
                jSONObject2.put("username", userName);
                jSONObject2.put("loginSecret", JQAVH.eszJ2B0a.eszJ2B0a(oZ7qYn(), password));
                jSONObject2.put("loginSecretType", "password");
                jSONObject.put("inputParams", jSONObject2);
            } catch (JSONException e10) {
                e10.getMessage();
            }
            String name = LoginActivity.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            PBCommonNetworkCallBuilder requestBody = dUI84(context, name).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT).setType(PBCommonNetworkCall.MethodType.POST).setUrl(str).setRequestHeaders(mapOsx7Pl0E).setRequestBody(jSONObject.toString());
            Intrinsics.checkNotNullExpressionValue(requestBody, "setRequestBody(...)");
            PBCommonNetworkCall pBCommonNetworkCallBuild = MY3jR.eszJ2B0a(requestBody, listener).setModel(new WorkflowInitiationResModel(null, null, null, 7, null)).setRetryCount(0).build();
            Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
            pBCommonNetworkCallBuild.setShouldSkipCache(true);
            if (PBNetworkAppUtility.isNetworkAvailable(context)) {
                pBCommonNetworkCallBuild.performNetworkRequest();
            } else {
                listener.handleErrorCode(-1, null, new PBNetworkCustomError());
            }
        }
    }

    public final void eszJ2B0a(Context context, PBNetworkCommonApiListener listener, RFQ3AA8 debRequestData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(debRequestData, "debRequestData");
        String strQLLw0g = p498q8.AAnYcst.eszJ2B0a.eszJ2B0a().qLLw0g();
        if (URLUtil.isValidUrl(strQLLw0g)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("requestId=" + eszJ2B0a.zPJpxWz());
            sb2.append("&");
            sb2.append("simSubscriptionId=" + debRequestData.eszJ2B0a());
            sb2.append("&");
            String MANUFACTURER = Build.MANUFACTURER;
            Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
            sb2.append("deviceManufacturer=" + StringsKt.replace$default(MANUFACTURER, " ", "_", false, 4, (Object) null));
            sb2.append("&");
            String MODEL = Build.MODEL;
            Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
            sb2.append("deviceName=" + StringsKt.replace$default(MODEL, " ", "_", false, 4, (Object) null));
            sb2.append("&");
            sb2.append("isSmsSentCheck=" + debRequestData.oZ7qYn());
            sb2.append("&");
            sb2.append("isOutboxCheck=" + debRequestData.dUI84());
            String str = strQLLw0g + "?" + sb2.toString();
            Map mapOsx7Pl0E = osx7Pl0E(context);
            HashMap map = new HashMap();
            LNd998w lNd998w = LNd998w.eszJ2B0a;
            map.put("clientId", lNd998w.eszJ2B0a());
            map.put("workflowName", SDKConstants.RISK_VERIFICATION_METHOD_DEVICE_BINDING);
            map.put("workflowId", debRequestData.zDWsfFRp());
            map.put("iss", "bos");
            mapOsx7Pl0E.put("authorization", lNd998w.zPJpxWz(map));
            mapOsx7Pl0E.put("Authorization-Type", "jwt_token");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("workflowName", SDKConstants.RISK_VERIFICATION_METHOD_DEVICE_BINDING);
                jSONObject.put("workflowId", debRequestData.zDWsfFRp());
                jSONObject.put("step", debRequestData.ivfTYNl());
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("verificationCode", debRequestData.aXYSYCVY());
                jSONObject2.put("vmn", debRequestData.eLbhX59K());
                jSONObject2.put("isRootedDevice", OauthModule.getOathDataProvider().isRootedDevice());
                jSONObject2.put("isIntervene", debRequestData.osx7Pl0E());
                jSONObject.put("inputParams", jSONObject2);
            } catch (JSONException e10) {
                e10.getMessage();
            }
            String name = AAnYcst.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            PBCommonNetworkCallBuilder requestBody = dUI84(context, name).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT).setType(PBCommonNetworkCall.MethodType.POST).setUrl(str).setRequestHeaders(mapOsx7Pl0E).setRequestBody(jSONObject.toString());
            Intrinsics.checkNotNullExpressionValue(requestBody, "setRequestBody(...)");
            PBCommonNetworkCall pBCommonNetworkCallBuild = MY3jR.eszJ2B0a(requestBody, listener).setModel(new DebStatusAPIModel(null, null, null, null, null, null, null, 127, null)).setRetryCount(0).build();
            Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
            pBCommonNetworkCallBuild.setShouldSkipCache(true);
            if (PBNetworkAppUtility.isNetworkAvailable(context)) {
                pBCommonNetworkCallBuild.performNetworkRequest();
            } else {
                listener.handleErrorCode(-1, null, new PBNetworkCustomError());
            }
        }
    }

    public final void ivfTYNl(PBNetworkCommonApiListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Context applicationContext = OauthModule.getOathDataProvider().getApplicationContext();
        String strAXYSYCVY = p498q8.AAnYcst.eszJ2B0a.eszJ2B0a().aXYSYCVY();
        if (URLUtil.isValidUrl(strAXYSYCVY)) {
            String str = strAXYSYCVY + "?fetch_strategy=USERID,DEFAULT";
            try {
                LNd998w lNd998w = LNd998w.eszJ2B0a;
                HashMap mapOZ7qYn = lNd998w.oZ7qYn();
                mapOZ7qYn.put("authorization", lNd998w.ivfTYNl());
                mapOZ7qYn.put("data", VVpVRy.zDWsfFRp(applicationContext));
                mapOZ7qYn.put(SFMiYa.VERIFICATION_TYPE, "oauth_token");
                String name = LoginActivity.class.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                PBCommonNetworkCallBuilder requestBody = dUI84(applicationContext, name).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT).setType(PBCommonNetworkCall.MethodType.GET).setUrl(str).setRequestHeaders(mapOZ7qYn).setRequestBody("");
                Intrinsics.checkNotNullExpressionValue(requestBody, "setRequestBody(...)");
                PBCommonNetworkCall pBCommonNetworkCallBuild = MY3jR.eszJ2B0a(requestBody, listener).setModel(new FetchUserDetailsModel(null, null, 3, null)).setRetryCount(0).build();
                Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
                pBCommonNetworkCallBuild.setShouldSkipCache(true);
                if (PBNetworkAppUtility.isNetworkAvailable(applicationContext)) {
                    pBCommonNetworkCallBuild.performNetworkRequest();
                } else {
                    listener.handleErrorCode(-1, null, new PBNetworkCustomError());
                }
            } catch (Exception e10) {
                e10.getMessage();
                listener.handleErrorCode(-1, null, new PBNetworkCustomError(e10.getMessage()));
            }
        }
    }

    public final String oZ7qYn() {
        return OauthModule.getConfig().isStaging() ? "" : "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAz81ZC2x1dGG66X0PWnLhJJoaRrKabOKQquPCGKsLGDBOnJwBYU88ZmFjgk2kFM09NeBMab7FYoa0g4gVJqUlg0wnUkK9NQJsm6ixIOy6AgQwa4UilPUSW/zDXm7uWu8qKkhIzWQ383/3D4CU+ETvuqd4B72+aZqFjf3dIDH6Hhldf2XoZFYY/XMYT8OYQ/YVuFY/lG2TvyEWNILq6YNk/q6Sbpdbcek1aYI6NAQMxnlnRmmuswT9aExfm/Fx1R+0y+fqoWOLDzvMAqWsxvmVVMuFDOGHhWYfgqGNvugEcbzEsJyCyVPMcjGjr1qUnQtlXaQ/1KwNkSdr1VXSf44AXQIDAQAB";
    }

    public final Map osx7Pl0E(Context context) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("channel", "paytmbank");
        linkedHashMap.put("Client-Id", LNd998w.eszJ2B0a.eszJ2B0a());
        linkedHashMap.put("Platform", "ANDROID");
        linkedHashMap.put("x-device-identifier", RFQ3AA8.eszJ2B0a.eszJ2B0a(context));
        return linkedHashMap;
    }

    public final String rjljd6i() {
        return OauthModule.getConfig().isStaging() ? "" : "https://bankapp.paytmbank.com/ppbl/oauth-sdk-redirection";
    }

    public final void zDWsfFRp(Context context, PBNetworkCommonApiListener listener, ResponseData responseData) {
        String authCode;
        String authCode2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        String strUYRSwDm = p498q8.AAnYcst.eszJ2B0a.eszJ2B0a().uYRSwDm();
        if (URLUtil.isValidUrl(strUYRSwDm)) {
            String str = Lx1jI.aXYSYCVY(context, strUYRSwDm) + "&requestId=" + zPJpxWz() + "&state=1234&flowType=RETAIL_APP_CUSTOM_USERNAME_LOGIN";
            Map mapOsx7Pl0E = osx7Pl0E(context);
            String str2 = "";
            if (responseData == null || (authCode = responseData.getAuthCode()) == null) {
                authCode = "";
            }
            mapOsx7Pl0E.put("Authorization-Code", authCode);
            HashMap map = new HashMap();
            LNd998w lNd998w = LNd998w.eszJ2B0a;
            map.put("clientId", lNd998w.eszJ2B0a());
            if (responseData != null && (authCode2 = responseData.getAuthCode()) != null) {
                str2 = authCode2;
            }
            map.put(SFMiYa.AUTH_CODE_PARAM, str2);
            map.put("iss", "bos");
            mapOsx7Pl0E.put("authorization", lNd998w.zPJpxWz(map));
            mapOsx7Pl0E.put("Authorization-Type", "jwt_token");
            mapOsx7Pl0E.put("Content-Type", "application/json");
            mapOsx7Pl0E.put("Grant-Type", "authorization_code");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("scopes", "login");
            } catch (JSONException e10) {
                e10.getMessage();
            }
            String name = LoginActivity.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            PBCommonNetworkCallBuilder requestBody = dUI84(context, name).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT).setType(PBCommonNetworkCall.MethodType.POST).setUrl(str).setRequestHeaders(mapOsx7Pl0E).setRequestBody(jSONObject.toString());
            Intrinsics.checkNotNullExpressionValue(requestBody, "setRequestBody(...)");
            PBCommonNetworkCall pBCommonNetworkCallBuild = MY3jR.eszJ2B0a(requestBody, listener).setModel(new LoginTokenResModel(null, null, 3, null)).setRetryCount(0).build();
            Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
            pBCommonNetworkCallBuild.setShouldSkipCache(true);
            if (PBNetworkAppUtility.isNetworkAvailable(context)) {
                pBCommonNetworkCallBuild.performNetworkRequest();
            } else {
                listener.handleErrorCode(-1, null, new PBNetworkCustomError());
            }
        }
    }

    public final String zPJpxWz() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strReplace$default = StringsKt.replace$default(string, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, "", false, 4, (Object) null);
        int length = strReplace$default.length();
        if (length < 32) {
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
        } else {
            strReplace$default = strReplace$default.substring(0, 32);
            Intrinsics.checkNotNullExpressionValue(strReplace$default, "substring(...)");
        }
        return "PPBL" + strReplace$default;
    }
}
