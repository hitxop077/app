package p323kg;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.google.gson.Gson;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.utils.CJRAppUtility;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.one97.paytm.common.entity.CJRUserInfoV2;
import net.one97.paytm.common.entity.shopping.CJRHomePageV2;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.activity.AJRChangePassword;
import net.one97.paytm.oauth.activity.OAuthMainActivity;
import net.one97.paytm.oauth.asynctask.SilentDebPollingWorker;
import net.one97.paytm.oauth.fragment.ForgotEnterNumberFragment;
import net.one97.paytm.oauth.fragment.SetNewPasswordFragment;
import net.one97.paytm.oauth.utils.AL02fFI;
import net.one97.paytm.oauth.utils.OAuthUtils;
import net.one97.paytm.oauth.utils.UjGBKKw;
import net.one97.paytm.oauth.utils.VX4rr;
import net.one97.paytm.oauth.viewmodel.ForgotPwdViewModel;
import net.one97.paytm.passbook.uthdetails.TransactionDetailsV2Fragment;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;
import org.json.JSONException;
import org.json.JSONObject;
import p261ig.LNd998w;
import p475pg.AAnYcst;
import p475pg.AXWzg4r;
import p475pg.AfGFIA;
import p475pg.AliKj1I;
import p475pg.Bv3FS;
import p475pg.N1vNRFSd;
import p475pg.O5Z56VT6;
import p475pg.Qq2TyU2J;
import p475pg.SaveTNCConsentResponseModel;
import p475pg.SaveTncConsentRequestModel;
import p475pg.TNCData;
import p475pg.VI3TfJlk;
import p475pg.W7Cnq5;
import p475pg.ZKBAd;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class RFQ3AA8 {
    public static void aXYSYCVY(PaytmCommonApiListener paytmCommonApiListener) {
        Context applicationContext = OauthModule.uTIfLNK0().getApplicationContext();
        String strDUI84 = LNd998w.bsO5Vo().dUI84();
        if (URLUtil.isValidUrl(strDUI84)) {
            String str = (Lx1jI.aXYSYCVY(applicationContext, strDUI84) + "&subscriptionIds" + SFMiYa.EQUAL_TO + OAuthUtils.jAM6dcNA(applicationContext)) + "&integrityGroupId" + SFMiYa.EQUAL_TO + UUID.randomUUID().toString();
            HashMap mapEszJ2B0a = AL02fFI.eszJ2B0a.eszJ2B0a();
            mapEszJ2B0a.put(SFMiYa.VERIFICATION_TYPE, "oauth_token");
            mapEszJ2B0a.put("session_token", OauthModule.uTIfLNK0().getSSOToken());
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = n84TFkA9("Integrity Check").setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setType(CJRCommonNetworkCall.MethodType.GET).setUrl(str).setRequestHeaders(mapEszJ2B0a).setPaytmCommonApiListener(paytmCommonApiListener).setModel(new O5Z56VT6()).setSendIntegrityToken(true).setSendDeviceFingerprint(true).setRetryCount(0).build();
            cJRCommonNetworkCallBuild.setShouldSkipCache(true);
            cJRCommonNetworkCallBuild.performNetworkRequest();
        }
    }

    public static CJRCommonNetworkCall bsO5Vo(PaytmCommonApiListener paytmCommonApiListener, String str) {
        Context applicationContext = OauthModule.uTIfLNK0().getApplicationContext();
        String strMTWLV = mTWLV(applicationContext);
        HashMap map = new HashMap();
        String strMdZSo = Lx1jI.mdZSo(applicationContext);
        String sSOToken = OauthModule.uTIfLNK0().getSSOToken();
        if (!TextUtils.isEmpty(strMdZSo) && OAuthUtils.fk0tr()) {
            map.put("user_id", strMdZSo);
        }
        if (!TextUtils.isEmpty(sSOToken)) {
            map.put("sso_token", sSOToken);
        }
        return n84TFkA9(str).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setType(CJRCommonNetworkCall.MethodType.POST).setUrl(Lx1jI.aXYSYCVY(applicationContext, LNd998w.bsO5Vo().asrpyB())).setRequestHeaders(map).setModel(new CJRHomePageV2()).setRequestBody(strMTWLV).setPaytmCommonApiListener(paytmCommonApiListener).setShouldAddSiteIdInUrl(true).build();
    }

    public static void c1pvtY(String str, PaytmCommonApiListener paytmCommonApiListener, String str2) {
        uYRSwDm(true, null, str, paytmCommonApiListener, str2);
    }

    public static void dUI84(PaytmCommonApiListener paytmCommonApiListener, String str, String str2, String str3) {
        Context applicationContext = OauthModule.uTIfLNK0().getApplicationContext();
        String strBzHsCEa = LNd998w.bsO5Vo().bzHsCEa();
        if (URLUtil.isValidUrl(strBzHsCEa)) {
            String strAXYSYCVY = Lx1jI.aXYSYCVY(applicationContext, strBzHsCEa);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("authenticationId", str);
                jSONObject.put("stateToken", str2);
                jSONObject.put("deviceId", UjGBKKw.eLbhX59K());
            } catch (JSONException e10) {
                e10.getMessage();
            }
            HashMap mapEszJ2B0a = AL02fFI.eszJ2B0a.eszJ2B0a();
            if (str3.isEmpty()) {
                mapEszJ2B0a.put("x-country-code", "91");
            } else {
                mapEszJ2B0a.put("x-country-code", str3);
            }
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = n84TFkA9(OAuthMainActivity.class.getName()).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setType(CJRCommonNetworkCall.MethodType.POST).setUrl(strAXYSYCVY).setRequestHeaders(mapEszJ2B0a).setRequestBody(jSONObject.toString()).setPaytmCommonApiListener(paytmCommonApiListener).setModel(new p475pg.LNd998w()).setRetryCount(0).build();
            cJRCommonNetworkCallBuild.setShouldSkipCache(true);
            if (CJRAppUtility.isNetworkAvailable(applicationContext)) {
                cJRCommonNetworkCallBuild.performNetworkRequest();
            } else {
                paytmCommonApiListener.handleErrorCode(-1, null, new NetworkCustomError());
            }
        }
    }

    public static void eImdmIyv(String str, PaytmCommonApiListener paytmCommonApiListener, String str2) {
        uYRSwDm(true, null, str, paytmCommonApiListener, str2);
    }

    public static void eLbhX59K(PaytmCommonApiListener paytmCommonApiListener, String str, String str2, String str3, Boolean bool) {
        Context applicationContext = OauthModule.uTIfLNK0().getApplicationContext();
        String strQ1ORKN = LNd998w.bsO5Vo().q1ORKN();
        if (URLUtil.isValidUrl(strQ1ORKN)) {
            String strAXYSYCVY = Lx1jI.aXYSYCVY(applicationContext, strQ1ORKN);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("sessionId", str2);
                jSONObject.put("method", "otp");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(HicDZW.KEY_PHONE, str3);
                jSONObject2.put("otpValue", str);
                jSONObject.put("meta", jSONObject2);
            } catch (JSONException e10) {
                e10.getMessage();
            }
            HashMap mapEszJ2B0a = AL02fFI.eszJ2B0a.eszJ2B0a();
            mapEszJ2B0a.put("otp-autoread", "true");
            mapEszJ2B0a.put("x-otpfallback-mandate", bool.toString());
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = n84TFkA9("SilentDeb").setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setType(CJRCommonNetworkCall.MethodType.POST).setUrl(strAXYSYCVY).setRequestHeaders(mapEszJ2B0a).setRequestBody(jSONObject.toString()).setPaytmCommonApiListener(paytmCommonApiListener).setModel(new AliKj1I()).setRetryCount(0).build();
            cJRCommonNetworkCallBuild.setShouldSkipCache(true);
            if (CJRAppUtility.isNetworkAvailable(applicationContext)) {
                cJRCommonNetworkCallBuild.performNetworkRequest();
            } else {
                paytmCommonApiListener.handleErrorCode(-1, null, new NetworkCustomError());
            }
        }
    }

    public static void eTQUrp(PaytmCommonApiListener paytmCommonApiListener, String str, String str2) {
        String strYRhi0ouT = LNd998w.bsO5Vo().yRhi0ouT();
        if (URLUtil.isValidUrl(strYRhi0ouT)) {
            String strAXYSYCVY = Lx1jI.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext(), strYRhi0ouT);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("stateToken", str);
                jSONObject.put("email", str2);
            } catch (JSONException e10) {
                e10.getMessage();
            }
            HashMap mapEszJ2B0a = AL02fFI.eszJ2B0a.eszJ2B0a();
            mapEszJ2B0a.put("autoReadHash", OauthModule.q1ORKN().rjljd6i());
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = n84TFkA9(RFQ3AA8.class.getName()).setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING).setType(CJRCommonNetworkCall.MethodType.PUT).setUrl(strAXYSYCVY).setRequestHeaders(mapEszJ2B0a).setRequestBody(jSONObject.toString()).setPaytmCommonApiListener(paytmCommonApiListener).setModel(new AfGFIA()).setRetryCount(0).build();
            cJRCommonNetworkCallBuild.setShouldSkipCache(true);
            if (CJRAppUtility.isNetworkAvailable(OauthModule.uTIfLNK0().getApplicationContext())) {
                cJRCommonNetworkCallBuild.performNetworkRequest();
            } else {
                paytmCommonApiListener.handleErrorCode(-1, null, new NetworkCustomError());
            }
        }
    }

    public static /* synthetic */ void eszJ2B0a(VX4rr vX4rr, CJRCommonNetworkCall cJRCommonNetworkCall) {
        vX4rr.ouycaSm();
        cJRCommonNetworkCall.performNetworkRequest();
    }

    public static void gA0EO(PaytmCommonApiListener paytmCommonApiListener, String str, String str2, String str3) {
        String strH50zL1N = LNd998w.bsO5Vo().h50zL1N();
        if (URLUtil.isValidUrl(strH50zL1N)) {
            String strAXYSYCVY = Lx1jI.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext(), strH50zL1N);
            HashMap mapEszJ2B0a = AL02fFI.eszJ2B0a.eszJ2B0a();
            if (!TextUtils.isEmpty(str3)) {
                mapEszJ2B0a.put("session_token", str3);
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("otp", str);
                jSONObject.put("state_token", str2);
            } catch (JSONException e10) {
                e10.getMessage();
            }
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = n84TFkA9(ForgotPwdViewModel.class.getName()).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setType(CJRCommonNetworkCall.MethodType.POST).setUrl(strAXYSYCVY).setRequestHeaders(mapEszJ2B0a).setRequestBody(jSONObject.toString()).setPaytmCommonApiListener(paytmCommonApiListener).setModel(new AfGFIA()).setRetryCount(0).build();
            cJRCommonNetworkCallBuild.setShouldSkipCache(true);
            if (CJRAppUtility.isNetworkAvailable(OauthModule.uTIfLNK0().getApplicationContext())) {
                cJRCommonNetworkCallBuild.performNetworkRequest();
            } else {
                paytmCommonApiListener.handleErrorCode(-1, null, new NetworkCustomError());
            }
        }
    }

    public static void ivfTYNl(PaytmCommonApiListener paytmCommonApiListener, String str, String str2) {
        String strJAM6dcNA = LNd998w.bsO5Vo().jAM6dcNA();
        if (URLUtil.isValidUrl(strJAM6dcNA)) {
            String strAXYSYCVY = Lx1jI.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext(), strJAM6dcNA);
            HashMap mapEszJ2B0a = AL02fFI.eszJ2B0a.eszJ2B0a();
            mapEszJ2B0a.put("loginId", str);
            mapEszJ2B0a.put("verificationType", str2);
            mapEszJ2B0a.put("autoReadHash", OauthModule.q1ORKN().rjljd6i());
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = n84TFkA9(ForgotEnterNumberFragment.class.getName()).setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING).setType(CJRCommonNetworkCall.MethodType.PUT).setUrl(strAXYSYCVY).setRequestHeaders(mapEszJ2B0a).setPaytmCommonApiListener(paytmCommonApiListener).setModel(new AliKj1I()).build();
            cJRCommonNetworkCallBuild.setShouldSkipCache(true);
            if (CJRAppUtility.isNetworkAvailable(OauthModule.uTIfLNK0().getApplicationContext())) {
                cJRCommonNetworkCallBuild.performNetworkRequest();
            } else {
                paytmCommonApiListener.handleErrorCode(-1, null, new NetworkCustomError());
            }
        }
    }

    public static void jAM6dcNA(PaytmCommonApiListener paytmCommonApiListener) {
        String strRJCQt16 = LNd998w.bsO5Vo().rJCQt16();
        if (URLUtil.isValidUrl(strRJCQt16)) {
            n84TFkA9("Encrypted Token").setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING).setType(CJRCommonNetworkCall.MethodType.GET).setUrl(Lx1jI.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext(), strRJCQt16)).setRequestHeaders(Lx1jI.nZaGFW(OauthModule.uTIfLNK0().getApplicationContext())).setPaytmCommonApiListener(paytmCommonApiListener).setModel(new AAnYcst()).build().performNetworkRequest();
        }
    }

    public static void jdF33N(PaytmCommonApiListener paytmCommonApiListener, String str, String str2) {
        String strBJd1xA = LNd998w.bsO5Vo().bJd1xA();
        if (URLUtil.isValidUrl(strBJd1xA)) {
            String strAXYSYCVY = Lx1jI.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext(), strBJd1xA);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("state_token", str);
                jSONObject.put("otp", str2);
            } catch (JSONException e10) {
                e10.getMessage();
            }
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = n84TFkA9(RFQ3AA8.class.getName()).setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING).setType(CJRCommonNetworkCall.MethodType.POST).setUrl(strAXYSYCVY).setRequestHeaders(AL02fFI.eszJ2B0a.eszJ2B0a()).setRequestBody(jSONObject.toString()).setPaytmCommonApiListener(paytmCommonApiListener).setModel(new AfGFIA()).setRetryCount(0).build();
            cJRCommonNetworkCallBuild.setShouldSkipCache(true);
            if (CJRAppUtility.isNetworkAvailable(OauthModule.uTIfLNK0().getApplicationContext())) {
                cJRCommonNetworkCallBuild.performNetworkRequest();
            } else {
                paytmCommonApiListener.handleErrorCode(-1, null, new NetworkCustomError());
            }
        }
    }

    public static void mK94T(PaytmCommonApiListener paytmCommonApiListener, String str, String str2) {
        String strQCP0O = LNd998w.bsO5Vo().qCP0O();
        if (URLUtil.isValidUrl(strQCP0O)) {
            String strAXYSYCVY = Lx1jI.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext(), strQCP0O);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("state_token", str);
                if (!TextUtils.isEmpty(str2)) {
                    jSONObject.put("otp_delivery_method", str2);
                }
            } catch (JSONException e10) {
                e10.getMessage();
            }
            HashMap mapEszJ2B0a = AL02fFI.eszJ2B0a.eszJ2B0a();
            mapEszJ2B0a.put("autoReadHash", OauthModule.q1ORKN().rjljd6i());
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = n84TFkA9(RFQ3AA8.class.getName()).setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING).setType(CJRCommonNetworkCall.MethodType.POST).setUrl(strAXYSYCVY).setRequestHeaders(mapEszJ2B0a).setRequestBody(jSONObject.toString()).setPaytmCommonApiListener(paytmCommonApiListener).setModel(new AfGFIA()).setRetryCount(0).build();
            cJRCommonNetworkCallBuild.setShouldSkipCache(true);
            if (CJRAppUtility.isNetworkAvailable(OauthModule.uTIfLNK0().getApplicationContext())) {
                cJRCommonNetworkCallBuild.performNetworkRequest();
            } else {
                paytmCommonApiListener.handleErrorCode(-1, null, new NetworkCustomError());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0083  */
    /* JADX WARN: Code duplicated, block: B:26:0x008d  */
    /* JADX WARN: Code duplicated, block: B:34:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b4 A[Catch: Exception -> 0x00ba, TryCatch #4 {Exception -> 0x00ba, blocks: (B:35:0x00ad, B:37:0x00b4, B:40:0x00bf, B:42:0x00c8, B:44:0x00cf, B:46:0x00d6, B:48:0x00dd, B:49:0x00e2, B:51:0x00e9, B:53:0x00f0, B:55:0x00f7, B:57:0x00fe, B:59:0x0107, B:61:0x0110, B:63:0x0119, B:65:0x0120, B:66:0x0127, B:68:0x013e, B:69:0x0143), top: B:85:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c8 A[Catch: Exception -> 0x00ba, TryCatch #4 {Exception -> 0x00ba, blocks: (B:35:0x00ad, B:37:0x00b4, B:40:0x00bf, B:42:0x00c8, B:44:0x00cf, B:46:0x00d6, B:48:0x00dd, B:49:0x00e2, B:51:0x00e9, B:53:0x00f0, B:55:0x00f7, B:57:0x00fe, B:59:0x0107, B:61:0x0110, B:63:0x0119, B:65:0x0120, B:66:0x0127, B:68:0x013e, B:69:0x0143), top: B:85:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00cf A[Catch: Exception -> 0x00ba, TryCatch #4 {Exception -> 0x00ba, blocks: (B:35:0x00ad, B:37:0x00b4, B:40:0x00bf, B:42:0x00c8, B:44:0x00cf, B:46:0x00d6, B:48:0x00dd, B:49:0x00e2, B:51:0x00e9, B:53:0x00f0, B:55:0x00f7, B:57:0x00fe, B:59:0x0107, B:61:0x0110, B:63:0x0119, B:65:0x0120, B:66:0x0127, B:68:0x013e, B:69:0x0143), top: B:85:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00d6 A[Catch: Exception -> 0x00ba, TryCatch #4 {Exception -> 0x00ba, blocks: (B:35:0x00ad, B:37:0x00b4, B:40:0x00bf, B:42:0x00c8, B:44:0x00cf, B:46:0x00d6, B:48:0x00dd, B:49:0x00e2, B:51:0x00e9, B:53:0x00f0, B:55:0x00f7, B:57:0x00fe, B:59:0x0107, B:61:0x0110, B:63:0x0119, B:65:0x0120, B:66:0x0127, B:68:0x013e, B:69:0x0143), top: B:85:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00dd A[Catch: Exception -> 0x00ba, TryCatch #4 {Exception -> 0x00ba, blocks: (B:35:0x00ad, B:37:0x00b4, B:40:0x00bf, B:42:0x00c8, B:44:0x00cf, B:46:0x00d6, B:48:0x00dd, B:49:0x00e2, B:51:0x00e9, B:53:0x00f0, B:55:0x00f7, B:57:0x00fe, B:59:0x0107, B:61:0x0110, B:63:0x0119, B:65:0x0120, B:66:0x0127, B:68:0x013e, B:69:0x0143), top: B:85:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e9 A[Catch: Exception -> 0x00ba, TryCatch #4 {Exception -> 0x00ba, blocks: (B:35:0x00ad, B:37:0x00b4, B:40:0x00bf, B:42:0x00c8, B:44:0x00cf, B:46:0x00d6, B:48:0x00dd, B:49:0x00e2, B:51:0x00e9, B:53:0x00f0, B:55:0x00f7, B:57:0x00fe, B:59:0x0107, B:61:0x0110, B:63:0x0119, B:65:0x0120, B:66:0x0127, B:68:0x013e, B:69:0x0143), top: B:85:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00f0 A[Catch: Exception -> 0x00ba, TryCatch #4 {Exception -> 0x00ba, blocks: (B:35:0x00ad, B:37:0x00b4, B:40:0x00bf, B:42:0x00c8, B:44:0x00cf, B:46:0x00d6, B:48:0x00dd, B:49:0x00e2, B:51:0x00e9, B:53:0x00f0, B:55:0x00f7, B:57:0x00fe, B:59:0x0107, B:61:0x0110, B:63:0x0119, B:65:0x0120, B:66:0x0127, B:68:0x013e, B:69:0x0143), top: B:85:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00f7 A[Catch: Exception -> 0x00ba, TryCatch #4 {Exception -> 0x00ba, blocks: (B:35:0x00ad, B:37:0x00b4, B:40:0x00bf, B:42:0x00c8, B:44:0x00cf, B:46:0x00d6, B:48:0x00dd, B:49:0x00e2, B:51:0x00e9, B:53:0x00f0, B:55:0x00f7, B:57:0x00fe, B:59:0x0107, B:61:0x0110, B:63:0x0119, B:65:0x0120, B:66:0x0127, B:68:0x013e, B:69:0x0143), top: B:85:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00fe A[Catch: Exception -> 0x00ba, TryCatch #4 {Exception -> 0x00ba, blocks: (B:35:0x00ad, B:37:0x00b4, B:40:0x00bf, B:42:0x00c8, B:44:0x00cf, B:46:0x00d6, B:48:0x00dd, B:49:0x00e2, B:51:0x00e9, B:53:0x00f0, B:55:0x00f7, B:57:0x00fe, B:59:0x0107, B:61:0x0110, B:63:0x0119, B:65:0x0120, B:66:0x0127, B:68:0x013e, B:69:0x0143), top: B:85:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0107 A[Catch: Exception -> 0x00ba, TryCatch #4 {Exception -> 0x00ba, blocks: (B:35:0x00ad, B:37:0x00b4, B:40:0x00bf, B:42:0x00c8, B:44:0x00cf, B:46:0x00d6, B:48:0x00dd, B:49:0x00e2, B:51:0x00e9, B:53:0x00f0, B:55:0x00f7, B:57:0x00fe, B:59:0x0107, B:61:0x0110, B:63:0x0119, B:65:0x0120, B:66:0x0127, B:68:0x013e, B:69:0x0143), top: B:85:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0110 A[Catch: Exception -> 0x00ba, TryCatch #4 {Exception -> 0x00ba, blocks: (B:35:0x00ad, B:37:0x00b4, B:40:0x00bf, B:42:0x00c8, B:44:0x00cf, B:46:0x00d6, B:48:0x00dd, B:49:0x00e2, B:51:0x00e9, B:53:0x00f0, B:55:0x00f7, B:57:0x00fe, B:59:0x0107, B:61:0x0110, B:63:0x0119, B:65:0x0120, B:66:0x0127, B:68:0x013e, B:69:0x0143), top: B:85:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0119 A[Catch: Exception -> 0x00ba, TryCatch #4 {Exception -> 0x00ba, blocks: (B:35:0x00ad, B:37:0x00b4, B:40:0x00bf, B:42:0x00c8, B:44:0x00cf, B:46:0x00d6, B:48:0x00dd, B:49:0x00e2, B:51:0x00e9, B:53:0x00f0, B:55:0x00f7, B:57:0x00fe, B:59:0x0107, B:61:0x0110, B:63:0x0119, B:65:0x0120, B:66:0x0127, B:68:0x013e, B:69:0x0143), top: B:85:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0120 A[Catch: Exception -> 0x00ba, TryCatch #4 {Exception -> 0x00ba, blocks: (B:35:0x00ad, B:37:0x00b4, B:40:0x00bf, B:42:0x00c8, B:44:0x00cf, B:46:0x00d6, B:48:0x00dd, B:49:0x00e2, B:51:0x00e9, B:53:0x00f0, B:55:0x00f7, B:57:0x00fe, B:59:0x0107, B:61:0x0110, B:63:0x0119, B:65:0x0120, B:66:0x0127, B:68:0x013e, B:69:0x0143), top: B:85:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:68:0x013e A[Catch: Exception -> 0x00ba, TryCatch #4 {Exception -> 0x00ba, blocks: (B:35:0x00ad, B:37:0x00b4, B:40:0x00bf, B:42:0x00c8, B:44:0x00cf, B:46:0x00d6, B:48:0x00dd, B:49:0x00e2, B:51:0x00e9, B:53:0x00f0, B:55:0x00f7, B:57:0x00fe, B:59:0x0107, B:61:0x0110, B:63:0x0119, B:65:0x0120, B:66:0x0127, B:68:0x013e, B:69:0x0143), top: B:85:0x00ad }] */
    public static String mTWLV(Context context) {
        String property;
        String str;
        String str2;
        String str3;
        long j10;
        JSONObject jSONObject;
        String strMdZSo;
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        JSONObject jSONObject6 = new JSONObject();
        JSONObject jSONObject7 = new JSONObject();
        String strH50zL1N = Lx1jI.h50zL1N(context);
        String strSxIF4R1 = Lx1jI.sxIF4R1(context);
        String str4 = Build.MANUFACTURER;
        String str5 = Build.MODEL;
        String str6 = Build.VERSION.RELEASE;
        String strNCkWf = Lx1jI.nCkWf(context);
        String str7 = Build.DEVICE;
        try {
            property = System.getProperty("http.agent");
        } catch (Exception e10) {
            e10.getMessage();
            property = null;
        }
        String str8 = property;
        String strGbFHS2 = Lx1jI.gbFHS2(context);
        String strCeTXybVl = Lx1jI.ceTXybVl(context);
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        String strR5PETn = Lx1jI.r5PETn(context);
        try {
            str = strGbFHS2;
            try {
                try {
                    try {
                        str2 = strNCkWf;
                        try {
                            str3 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                        } catch (PackageManager.NameNotFoundException e11) {
                            e = e11;
                            if (Lx1jI.jAM6dcNA) {
                                e.getMessage();
                            }
                            str3 = "";
                        }
                    } catch (PackageManager.NameNotFoundException e12) {
                        e = e12;
                        str2 = strNCkWf;
                        if (Lx1jI.jAM6dcNA) {
                            e.getMessage();
                        }
                        str3 = "";
                        if (OAuthUtils.fk0tr()) {
                            strMdZSo = Lx1jI.mdZSo(context);
                            if (TextUtils.isEmpty(strMdZSo)) {
                                j10 = 0;
                            } else {
                                j10 = 0;
                            }
                        } else {
                            j10 = 0;
                        }
                        jSONObject2.put("user_id", j10);
                        if (strCeTXybVl != null) {
                            jSONObject2.put("ga_id", strCeTXybVl);
                        }
                        jSONObject2.put("experiment_id", SFMiYa.EXPERIMENT_ID);
                        if (strH50zL1N != null) {
                            jSONObject4.put(SDKConstants.LATITUDE, strH50zL1N);
                        }
                        if (strSxIF4R1 != null) {
                            jSONObject4.put("long", strSxIF4R1);
                        }
                        if (str8 != null) {
                            jSONObject5.put("ua", str8);
                        }
                        if (strR5PETn != null) {
                            jSONObject5.put(ContactsConstant.IP, strR5PETn);
                        }
                        jSONObject5.put("ip_v6", "");
                        if (str4 != null) {
                            jSONObject5.put(SFMiYa.INSURANCE_MAKE, str4);
                        }
                        if (str5 != null) {
                            jSONObject5.put("model_1", str5);
                        }
                        if (str6 != null) {
                            jSONObject5.put("osv", str6);
                        }
                        if (str7 != null) {
                            jSONObject5.put("hwv", str7);
                        }
                        if (str2 != null) {
                            jSONObject5.put("connection_type", str2);
                        }
                        if (str != null) {
                            jSONObject5.put("carrier", str);
                        }
                        if (strCeTXybVl != null) {
                            jSONObject5.put("aaid", strCeTXybVl);
                        }
                        if (string != null) {
                            jSONObject5.put("browser_uuid", string);
                        }
                        jSONObject5.put("device_type", "PHONE");
                        jSONObject5.put("os", SDKConstants.OS_TYPE);
                        jSONObject3.put(PaytmDbTables$ContactLogColumns.USER, jSONObject2);
                        if (str3 != null) {
                            jSONObject3.put("version", str3);
                        }
                        jSONObject3.put(TransactionDetailsV2Fragment.GOOGLE_GEO, jSONObject4);
                        jSONObject3.put(SFMiYa.COUNTLY_KEY_DEVICE, jSONObject5);
                        jSONObject3.put("channel", SDKConstants.APP);
                        jSONObject7.put("referer_ui_element", "");
                        jSONObject = jSONObject6;
                        jSONObject.put("context", jSONObject3);
                        jSONObject.put("tracking", jSONObject7);
                        return jSONObject.toString();
                    }
                    jSONObject.put("context", jSONObject3);
                    jSONObject.put("tracking", jSONObject7);
                } catch (Exception e13) {
                    e = e13;
                    e.getMessage();
                }
                jSONObject2.put("user_id", j10);
                if (strCeTXybVl != null) {
                    jSONObject2.put("ga_id", strCeTXybVl);
                }
                jSONObject2.put("experiment_id", SFMiYa.EXPERIMENT_ID);
                if (strH50zL1N != null) {
                    jSONObject4.put(SDKConstants.LATITUDE, strH50zL1N);
                }
                if (strSxIF4R1 != null) {
                    jSONObject4.put("long", strSxIF4R1);
                }
                if (str8 != null) {
                    jSONObject5.put("ua", str8);
                }
                if (strR5PETn != null) {
                    jSONObject5.put(ContactsConstant.IP, strR5PETn);
                }
                jSONObject5.put("ip_v6", "");
                if (str4 != null) {
                    jSONObject5.put(SFMiYa.INSURANCE_MAKE, str4);
                }
                if (str5 != null) {
                    jSONObject5.put("model_1", str5);
                }
                if (str6 != null) {
                    jSONObject5.put("osv", str6);
                }
                if (str7 != null) {
                    jSONObject5.put("hwv", str7);
                }
                if (str2 != null) {
                    jSONObject5.put("connection_type", str2);
                }
                if (str != null) {
                    jSONObject5.put("carrier", str);
                }
                if (strCeTXybVl != null) {
                    jSONObject5.put("aaid", strCeTXybVl);
                }
                if (string != null) {
                    jSONObject5.put("browser_uuid", string);
                }
                jSONObject5.put("device_type", "PHONE");
                jSONObject5.put("os", SDKConstants.OS_TYPE);
                jSONObject3.put(PaytmDbTables$ContactLogColumns.USER, jSONObject2);
                if (str3 != null) {
                    jSONObject3.put("version", str3);
                }
                jSONObject3.put(TransactionDetailsV2Fragment.GOOGLE_GEO, jSONObject4);
                jSONObject3.put(SFMiYa.COUNTLY_KEY_DEVICE, jSONObject5);
                jSONObject3.put("channel", SDKConstants.APP);
                jSONObject7.put("referer_ui_element", "");
                jSONObject = jSONObject6;
            } catch (Exception e14) {
                e = e14;
                jSONObject = jSONObject6;
            }
        } catch (PackageManager.NameNotFoundException e15) {
            e = e15;
            str = strGbFHS2;
        }
        if (OAuthUtils.fk0tr()) {
            strMdZSo = Lx1jI.mdZSo(context);
            if (TextUtils.isEmpty(strMdZSo) || !TextUtils.isDigitsOnly(strMdZSo)) {
                j10 = 0;
            } else {
                try {
                    j10 = Long.parseLong(strMdZSo);
                } catch (NumberFormatException e16) {
                    e16.getMessage();
                    j10 = 0;
                }
            }
        } else {
            j10 = 0;
        }
        return jSONObject.toString();
    }

    public static CJRCommonNetworkCallBuilder n84TFkA9(String str) {
        return new CJRCommonNetworkCallBuilder().setContext(OauthModule.uTIfLNK0().getApplicationContext()).setScreenName(str).setVerticalId(CJRCommonNetworkCall.VerticalId.AUTH).setDefaultParamsNeeded(false).setShouldAddSiteIdInUrl(false);
    }

    public static void nyeBEo(PaytmCommonApiListener paytmCommonApiListener, String str, String str2) {
        String strIQPti = LNd998w.bsO5Vo().iQPti();
        if (URLUtil.isValidUrl(strIQPti)) {
            String strAXYSYCVY = Lx1jI.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext(), strIQPti);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("loginId", str);
                jSONObject.put("actionType", str2);
            } catch (JSONException e10) {
                e10.getMessage();
            }
            HashMap mapEszJ2B0a = AL02fFI.eszJ2B0a.eszJ2B0a();
            mapEszJ2B0a.put("autoReadHash", OauthModule.q1ORKN().rjljd6i());
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = n84TFkA9(RFQ3AA8.class.getName()).setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING).setType(CJRCommonNetworkCall.MethodType.POST).setUrl(strAXYSYCVY).setRequestHeaders(mapEszJ2B0a).setRequestBody(jSONObject.toString()).setPaytmCommonApiListener(paytmCommonApiListener).setModel(new AfGFIA()).setRetryCount(0).build();
            cJRCommonNetworkCallBuild.setShouldSkipCache(true);
            if (CJRAppUtility.isNetworkAvailable(OauthModule.uTIfLNK0().getApplicationContext())) {
                cJRCommonNetworkCallBuild.performNetworkRequest();
            } else {
                paytmCommonApiListener.handleErrorCode(-1, null, new NetworkCustomError());
            }
        }
    }

    public static void oZ7qYn(PaytmCommonApiListener paytmCommonApiListener, String str, String str2) {
        Context applicationContext = OauthModule.uTIfLNK0().getApplicationContext();
        String strJNLC3lHE = LNd998w.bsO5Vo().jNLC3lHE();
        if (URLUtil.isValidUrl(strJNLC3lHE)) {
            String strAXYSYCVY = Lx1jI.aXYSYCVY(applicationContext, strJNLC3lHE);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("authenticationValueType", str);
                jSONObject.put("stateToken", str2);
                jSONObject.put("deviceId", UjGBKKw.eLbhX59K());
            } catch (JSONException e10) {
                e10.getMessage();
            }
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = n84TFkA9(OAuthMainActivity.class.getName()).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setType(CJRCommonNetworkCall.MethodType.POST).setUrl(strAXYSYCVY).setRequestHeaders(AL02fFI.eszJ2B0a.eszJ2B0a()).setRequestBody(jSONObject.toString()).setPaytmCommonApiListener(paytmCommonApiListener).setModel(new N1vNRFSd()).setRetryCount(0).build();
            cJRCommonNetworkCallBuild.setShouldSkipCache(true);
            if (CJRAppUtility.isNetworkAvailable(applicationContext)) {
                cJRCommonNetworkCallBuild.performNetworkRequest();
            } else {
                paytmCommonApiListener.handleErrorCode(-1, null, new NetworkCustomError());
            }
        }
    }

    public static void osx7Pl0E(HashMap map, String str, PaytmCommonApiListener paytmCommonApiListener, Boolean bool) {
        Context applicationContext = OauthModule.uTIfLNK0().getApplicationContext();
        String strR5PETn = LNd998w.bsO5Vo().r5PETn();
        if (URLUtil.isValidUrl(strR5PETn)) {
            String strAXYSYCVY = Lx1jI.aXYSYCVY(applicationContext, strR5PETn);
            HashMap mapEszJ2B0a = AL02fFI.eszJ2B0a.eszJ2B0a();
            mapEszJ2B0a.put("session_token", str);
            if (bool.booleanValue()) {
                mapEszJ2B0a.put("isManualLogout", "true");
            } else {
                mapEszJ2B0a.put("isManualLogout", SDKConstants.FALSE);
            }
            if (map != null && !map.isEmpty()) {
                for (Map.Entry entry : map.entrySet()) {
                    mapEszJ2B0a.put((String) entry.getKey(), (String) entry.getValue());
                }
            }
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = n84TFkA9(OAuthMainActivity.class.getName()).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setType(CJRCommonNetworkCall.MethodType.DELETE).setUrl(strAXYSYCVY).setRequestHeaders(mapEszJ2B0a).setPaytmCommonApiListener(paytmCommonApiListener).setModel(new p475pg.SFMiYa()).build();
            if (CJRAppUtility.isNetworkAvailable(applicationContext)) {
                cJRCommonNetworkCallBuild.performNetworkRequest();
            } else {
                paytmCommonApiListener.handleErrorCode(-1, null, new NetworkCustomError());
            }
        }
    }

    public static void oyaOvpOs(String str, PaytmCommonApiListener paytmCommonApiListener) {
        uYRSwDm(false, str, null, paytmCommonApiListener, CJRCommonNetworkCall.VerticalId.AUTH.name());
    }

    public static void q1ORKN(PaytmCommonApiListener paytmCommonApiListener, String str, String str2, String str3, String str4) {
        Context applicationContext = OauthModule.uTIfLNK0().getApplicationContext();
        String strMyMyVU = LNd998w.bsO5Vo().myMyVU();
        if (URLUtil.isValidUrl(strMyMyVU)) {
            String strAXYSYCVY = Lx1jI.aXYSYCVY(applicationContext, strMyMyVU);
            HashMap mapEszJ2B0a = AL02fFI.eszJ2B0a.eszJ2B0a();
            mapEszJ2B0a.put("sessionToken", str2);
            mapEszJ2B0a.put("reqClientId", str);
            mapEszJ2B0a.put("x-device-identifier-requestor", str3);
            mapEszJ2B0a.put("x-public-key-requestor", str4);
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = n84TFkA9("Trust Login").setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setType(CJRCommonNetworkCall.MethodType.POST).setUrl(strAXYSYCVY).setRequestHeaders(mapEszJ2B0a).setPaytmCommonApiListener(paytmCommonApiListener).setModel(new Qq2TyU2J()).build();
            cJRCommonNetworkCallBuild.setShouldSkipCache(true);
            cJRCommonNetworkCallBuild.performNetworkRequest();
        }
    }

    public static void qLLw0g(PaytmCommonApiListener paytmCommonApiListener, String str, String str2) {
        Context applicationContext = OauthModule.uTIfLNK0().getApplicationContext();
        String strO2Yc6s8 = LNd998w.bsO5Vo().o2Yc6s8();
        if (URLUtil.isValidUrl(strO2Yc6s8)) {
            String strAXYSYCVY = Lx1jI.aXYSYCVY(applicationContext, strO2Yc6s8);
            HashMap mapEszJ2B0a = AL02fFI.eszJ2B0a.eszJ2B0a();
            mapEszJ2B0a.put("sessionToken", str2);
            mapEszJ2B0a.put("reqClientId", str);
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = n84TFkA9("Trust Login").setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setType(CJRCommonNetworkCall.MethodType.POST).setUrl(strAXYSYCVY).setRequestHeaders(mapEszJ2B0a).setPaytmCommonApiListener(paytmCommonApiListener).setModel(new Qq2TyU2J()).build();
            cJRCommonNetworkCallBuild.setShouldSkipCache(true);
            cJRCommonNetworkCallBuild.performNetworkRequest();
        }
    }

    public static void rJCQt16(Context context, final VX4rr vX4rr) {
        String strSVizei = LNd998w.bsO5Vo().sVizei();
        if (!URLUtil.isValidUrl(strSVizei) || context == null) {
            return;
        }
        String strAXYSYCVY = Lx1jI.aXYSYCVY(context, strSVizei);
        HashMap map = new HashMap();
        map.put("Authorization", OauthModule.q1ORKN().zDWsfFRp());
        map.put("Content-Type", "application/json");
        map.put("session_token", OauthModule.uTIfLNK0().getSSOToken());
        final CJRCommonNetworkCall cJRCommonNetworkCallBuild = n84TFkA9("Logout All devices").setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setType(CJRCommonNetworkCall.MethodType.DELETE).setUrl(strAXYSYCVY).setRequestHeaders(map).setPaytmCommonApiListener(vX4rr).setModel(new p475pg.SFMiYa()).build();
        OAuthUtils.qLLw0g(context, new OAuthUtils.XbU7b() { // from class: kg.AAnYcst
            @Override // net.one97.paytm.oauth.utils.OAuthUtils.XbU7b
            public final void eszJ2B0a() {
                RFQ3AA8.eszJ2B0a(vX4rr, cJRCommonNetworkCallBuild);
            }
        });
    }

    public static void rjljd6i(Context context, PaytmCommonApiListener paytmCommonApiListener, String str) {
        String strPGHyP = LNd998w.bsO5Vo().pGHyP();
        if (URLUtil.isValidUrl(strPGHyP)) {
            String strAXYSYCVY = Lx1jI.aXYSYCVY(context, strPGHyP);
            HashMap map = new HashMap();
            map.put("Content-Type", "application/json");
            map.put("Authorization", OauthModule.q1ORKN().zDWsfFRp());
            map.put("session_token", OauthModule.uTIfLNK0().getSSOToken());
            map.put("client_id", Lx1jI.bzHsCEa());
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("password", str);
                jSONObject.put(SFMiYa.KEY_CONFIRM_PASSWORD, str);
            } catch (JSONException e10) {
                e10.getMessage();
            }
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = n84TFkA9(p505qg.RFQ3AA8.class.getName()).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setType(CJRCommonNetworkCall.MethodType.PUT).setUrl(strAXYSYCVY).setRequestHeaders(map).setRequestBody(jSONObject.toString()).setPaytmCommonApiListener(paytmCommonApiListener).setModel(new AliKj1I()).build();
            cJRCommonNetworkCallBuild.setShouldSkipCache(true);
            if (CJRAppUtility.isNetworkAvailable(context)) {
                cJRCommonNetworkCallBuild.performNetworkRequest();
            } else {
                paytmCommonApiListener.handleErrorCode(-1, null, new NetworkCustomError());
            }
        }
    }

    public static void rtsRj(String str, PaytmCommonApiListener paytmCommonApiListener, String str2) {
        String strM7KrVcu = LNd998w.bsO5Vo().m7KrVcu();
        if (URLUtil.isValidUrl(strM7KrVcu)) {
            String strAXYSYCVY = Lx1jI.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext(), strM7KrVcu);
            HashMap map = new HashMap();
            map.put("Content-Type", "application/json");
            map.put("Authorization", OauthModule.q1ORKN().zDWsfFRp());
            map.put("token", str);
            n84TFkA9("SessionLogin").setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setType(CJRCommonNetworkCall.MethodType.POST).setSourceVerticalName(str2).setUrl(strAXYSYCVY).setRequestHeaders(map).setPaytmCommonApiListener(paytmCommonApiListener).setModel(new AXWzg4r()).build().performNetworkRequest();
        }
    }

    public static void sMxPLer(String str, String str2, Boolean bool, Boolean bool2, PaytmCommonApiListener paytmCommonApiListener) {
        Context applicationContext = OauthModule.uTIfLNK0().getApplicationContext();
        String strOsx7Pl0E = LNd998w.bsO5Vo().osx7Pl0E();
        if (URLUtil.isValidUrl(strOsx7Pl0E)) {
            String strAXYSYCVY = Lx1jI.aXYSYCVY(applicationContext, strOsx7Pl0E);
            HashMap mapEszJ2B0a = AL02fFI.eszJ2B0a.eszJ2B0a();
            mapEszJ2B0a.put("session_token", OauthModule.uTIfLNK0().getSSOToken());
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(SFMiYa.KEY_OLD_PASSWORD, str);
                jSONObject.put(SFMiYa.KEY_NEW_PASSWORD, str2);
                jSONObject.put(SFMiYa.KEY_CONFIRM_PASSWORD, str2);
                jSONObject.put("passwordUpgrade", bool2);
                if (bool.booleanValue()) {
                    jSONObject.put("userLogoutConsent", "LOGOUT_FROM_ALL_DEVICES");
                } else {
                    jSONObject.put("userLogoutConsent", "LOGOUT_FROM_NONE");
                }
                CJRCommonNetworkCall cJRCommonNetworkCallBuild = n84TFkA9(AJRChangePassword.class.getName()).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setType(CJRCommonNetworkCall.MethodType.POST).setUrl(Lx1jI.aXYSYCVY(applicationContext, strAXYSYCVY)).setRequestHeaders(mapEszJ2B0a).setRequestBody(jSONObject.toString()).setPaytmCommonApiListener(paytmCommonApiListener).setModel(new W7Cnq5()).build();
                if (CJRAppUtility.isNetworkAvailable(applicationContext)) {
                    cJRCommonNetworkCallBuild.performNetworkRequest();
                } else {
                    paytmCommonApiListener.handleErrorCode(-1, null, new NetworkCustomError());
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    public static void uTIfLNK0(PaytmCommonApiListener paytmCommonApiListener, String str, int i10) {
        Context applicationContext = OauthModule.uTIfLNK0().getApplicationContext();
        String strRD35B = (LNd998w.bsO5Vo().egsKh() && Lx1jI.m8rcW6()) ? LNd998w.bsO5Vo().rD35B() : LNd998w.bsO5Vo().oZuW0();
        if (URLUtil.isValidUrl(strRD35B)) {
            String strAXYSYCVY = Lx1jI.aXYSYCVY(applicationContext, strRD35B + "?fetch_strategy" + SFMiYa.EQUAL_TO + str + "&subscriptionIds" + SFMiYa.EQUAL_TO + OAuthUtils.jAM6dcNA(applicationContext));
            HashMap mapEszJ2B0a = AL02fFI.eszJ2B0a.eszJ2B0a();
            mapEszJ2B0a.put(SFMiYa.VERIFICATION_TYPE, "oauth_token");
            mapEszJ2B0a.put("data", OauthModule.uTIfLNK0().getSSOToken());
            CJRCommonNetworkCallBuilder model = n84TFkA9(OAuthMainActivity.class.getName()).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setType(CJRCommonNetworkCall.MethodType.GET).setUrl(strAXYSYCVY).setRequestHeaders(mapEszJ2B0a).setPaytmCommonApiListener(paytmCommonApiListener).setModel(new CJRUserInfoV2());
            if (i10 > 0) {
                model.setTimeOut(i10);
                model.setRetryCount(0);
            }
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = model.build();
            cJRCommonNetworkCallBuild.setShouldSkipCache(true);
            if (CJRAppUtility.isNetworkAvailable(applicationContext)) {
                cJRCommonNetworkCallBuild.performNetworkRequest();
            } else {
                paytmCommonApiListener.handleErrorCode(-1, null, new NetworkCustomError());
            }
        }
    }

    public static void uYRSwDm(boolean z10, String str, String str2, PaytmCommonApiListener paytmCommonApiListener, String str3) {
        Context applicationContext = OauthModule.uTIfLNK0().getApplicationContext();
        String strPwNLHN6 = LNd998w.bsO5Vo().pwNLHN6();
        if (URLUtil.isValidUrl(strPwNLHN6)) {
            String strAXYSYCVY = Lx1jI.aXYSYCVY(applicationContext, strPwNLHN6);
            HashMap mapEszJ2B0a = AL02fFI.eszJ2B0a.eszJ2B0a();
            VI3TfJlk vI3TfJlk = new VI3TfJlk(z10 ? "refresh_token" : "authorization_code", UjGBKKw.eLbhX59K());
            if (z10) {
                vI3TfJlk.aXYSYCVY(str2);
            } else {
                vI3TfJlk.eszJ2B0a(str);
            }
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = n84TFkA9(OauthModule.class.getName()).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setType(CJRCommonNetworkCall.MethodType.POST).setSourceVerticalName(str3).setVerticalId(CJRCommonNetworkCall.VerticalId.AUTH).setUrl(strAXYSYCVY).setRequestHeaders(mapEszJ2B0a).setRequestBody(new Gson().toJson(vI3TfJlk)).setPaytmCommonApiListener(paytmCommonApiListener).setModel(new ZKBAd()).setRetryCount(1).build();
            if (CJRAppUtility.isNetworkAvailable(applicationContext)) {
                cJRCommonNetworkCallBuild.performNetworkRequest();
            } else {
                paytmCommonApiListener.handleErrorCode(-1, null, new NetworkCustomError());
            }
        }
    }

    public static void wtGiK9b(PaytmCommonApiListener paytmCommonApiListener, String str, String str2, Boolean bool) {
        String strJAM6dcNA = LNd998w.bsO5Vo().jAM6dcNA();
        if (URLUtil.isValidUrl(strJAM6dcNA)) {
            String strAXYSYCVY = Lx1jI.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext(), strJAM6dcNA);
            HashMap mapEszJ2B0a = AL02fFI.eszJ2B0a.eszJ2B0a();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("stateToken", str);
                jSONObject.put(SFMiYa.KEY_NEW_PASSWORD, str2);
                jSONObject.put("confirmNewPassword", str2);
                if (bool.booleanValue()) {
                    jSONObject.put("userLogoutConsent", "LOGOUT_FROM_ALL_DEVICES");
                } else {
                    jSONObject.put("userLogoutConsent", "LOGOUT_FROM_NONE");
                }
            } catch (JSONException e10) {
                e10.getMessage();
            }
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = n84TFkA9(SetNewPasswordFragment.class.getName()).setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING).setType(CJRCommonNetworkCall.MethodType.POST).setUrl(strAXYSYCVY).setRequestHeaders(mapEszJ2B0a).setRequestBody(jSONObject.toString()).setPaytmCommonApiListener(paytmCommonApiListener).setModel(new AliKj1I()).build();
            cJRCommonNetworkCallBuild.setShouldSkipCache(true);
            if (CJRAppUtility.isNetworkAvailable(OauthModule.uTIfLNK0().getApplicationContext())) {
                cJRCommonNetworkCallBuild.performNetworkRequest();
            } else {
                paytmCommonApiListener.handleErrorCode(-1, null, new NetworkCustomError());
            }
        }
    }

    public static void yxejkub(PaytmCommonApiListener paytmCommonApiListener, String str) {
        Context applicationContext = OauthModule.uTIfLNK0().getApplicationContext();
        String strPfHToxF = LNd998w.bsO5Vo().pfHToxF();
        if (URLUtil.isValidUrl(strPfHToxF)) {
            String strAXYSYCVY = Lx1jI.aXYSYCVY(applicationContext, strPfHToxF);
            HashMap mapEszJ2B0a = AL02fFI.eszJ2B0a.eszJ2B0a();
            mapEszJ2B0a.put("requestorClientId", str);
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = n84TFkA9("Trust Login").setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setType(CJRCommonNetworkCall.MethodType.POST).setUrl(strAXYSYCVY).setRequestHeaders(mapEszJ2B0a).setPaytmCommonApiListener(paytmCommonApiListener).setModel(new Qq2TyU2J()).build();
            cJRCommonNetworkCallBuild.setShouldSkipCache(true);
            cJRCommonNetworkCallBuild.performNetworkRequest();
        }
    }

    public static void zDWsfFRp(PaytmCommonApiListener paytmCommonApiListener, String str, int i10, boolean z10, boolean z11, String str2, Boolean bool) {
        Context applicationContext = OauthModule.uTIfLNK0().getApplicationContext();
        String strUTIfLNK0 = LNd998w.bsO5Vo().uTIfLNK0();
        if (URLUtil.isValidUrl(strUTIfLNK0)) {
            String strAXYSYCVY = Lx1jI.aXYSYCVY(applicationContext, strUTIfLNK0);
            if (str.contains("&")) {
                str = str.replace("&", "%26");
            }
            String str3 = strAXYSYCVY + "&sessionId" + SFMiYa.EQUAL_TO + str + "&isSmsSentCheck" + SFMiYa.EQUAL_TO + z10 + "&isOutboxCheck" + SFMiYa.EQUAL_TO + z11 + "&pspId" + SFMiYa.EQUAL_TO + str2;
            HashMap mapEszJ2B0a = AL02fFI.eszJ2B0a.eszJ2B0a();
            mapEszJ2B0a.put("autoReadHash", OauthModule.q1ORKN().rjljd6i());
            mapEszJ2B0a.put("x-otpfallback-mandate", bool.toString());
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = n84TFkA9(SilentDebPollingWorker.INSTANCE.eszJ2B0a()).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setType(CJRCommonNetworkCall.MethodType.GET).setUrl(str3).setRequestHeaders(mapEszJ2B0a).setPaytmCommonApiListener(paytmCommonApiListener).setModel(new Bv3FS()).setRetryCount(0).setTimeOut(i10 * 1000).build();
            cJRCommonNetworkCallBuild.setShouldSkipCache(true);
            cJRCommonNetworkCallBuild.performNetworkRequest();
        }
    }

    public static void zPJpxWz(PaytmCommonApiListener paytmCommonApiListener) {
        Context applicationContext = OauthModule.uTIfLNK0().getApplicationContext();
        String strAjI4U = LNd998w.bsO5Vo().ajI4U();
        if (URLUtil.isValidUrl(strAjI4U)) {
            String sSOToken = OauthModule.uTIfLNK0().getSSOToken();
            HashMap mapEszJ2B0a = AL02fFI.eszJ2B0a.eszJ2B0a();
            mapEszJ2B0a.put("session_token", sSOToken);
            String strAXYSYCVY = Lx1jI.aXYSYCVY(applicationContext, strAjI4U);
            ArrayList arrayList = new ArrayList();
            arrayList.add(new TNCData("bureau_credit_score", 13, 1));
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = n84TFkA9("Login Screen").setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setType(CJRCommonNetworkCall.MethodType.PUT).setUrl(strAXYSYCVY).setRequestHeaders(mapEszJ2B0a).setRequestBody(new Gson().toJson(new SaveTncConsentRequestModel(SFMiYa.AUTOMATIC_TNC_MODE_CLICKTHROUGH, arrayList))).setPaytmCommonApiListener(paytmCommonApiListener).setModel(new SaveTNCConsentResponseModel()).build();
            cJRCommonNetworkCallBuild.setShouldSkipCache(true);
            if (CJRAppUtility.isNetworkAvailable(applicationContext)) {
                cJRCommonNetworkCallBuild.performNetworkRequest();
            } else {
                paytmCommonApiListener.handleErrorCode(-1, null, new NetworkCustomError());
            }
        }
    }
}
