package com.paytmbank.walletnew;

import android.content.Context;
import android.content.DialogInterface;
import android.telephony.TelephonyManager;
import android.webkit.URLUtil;
import com.airbnb.lottie.LottieAnimationView;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface TEvGqa {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: renamed from: com.paytmbank.walletnew.TEvGqa$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1288MY3jR implements PBNetworkCommonApiListener {
            public final /* synthetic */ Continuation njNibPNp;

            public C1288MY3jR(Continuation continuation) {
                this.njNibPNp = continuation;
            }

            @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
            public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
                Continuation continuation = this.njNibPNp;
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m429constructorimpl(DztMZac.zDWsfFRp.aXYSYCVY(new Throwable(String.valueOf(pBNetworkCustomError)))));
            }

            @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
            public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
                DztMZac.MY3jR mY3jR = DztMZac.zDWsfFRp;
                Intrinsics.checkNotNull(pBNetworkDataModel, "null cannot be cast to non-null type com.paytmbank.walletnew.walletlanding.model.tokengeneration.ValidateTokenApiResponse");
                DztMZac dztMZacEszJ2B0a = mY3jR.eszJ2B0a((AWBQ0Hz) pBNetworkDataModel);
                String.valueOf(dztMZacEszJ2B0a);
                this.njNibPNp.resumeWith(Result.m429constructorimpl(dztMZacEszJ2B0a));
            }
        }

        public static boolean dUI84(TEvGqa tEvGqa, LottieAnimationView loader) {
            Intrinsics.checkNotNullParameter(loader, "loader");
            return loader.isShown();
        }

        public static String eLbhX59K(TEvGqa tEvGqa, String str, String str2) {
            HashMap map = new HashMap();
            map.put("typ", "JWT");
            map.put("alg", "HS256");
            HashMap map2 = new HashMap();
            map2.put("client-id", str);
            map2.put("iss", "bos");
            String strEszJ2B0a = ITxD9.eszJ2B0a.eszJ2B0a(map, map2, "", str2);
            return strEszJ2B0a != null ? strEszJ2B0a : "";
        }

        public static androidx.appcompat.app.AAnYcst eszJ2B0a(TEvGqa tEvGqa, Context context, androidx.appcompat.app.AAnYcst aAnYcst, DialogInterface.OnClickListener positiveClickListener, DialogInterface.OnClickListener onClickListener) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(positiveClickListener, "positiveClickListener");
            if (aAnYcst != null && aAnYcst.isShowing()) {
                aAnYcst.dismiss();
            }
            androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(context);
            mY3jR.setTitle(context.getString(KOcix7AQ.wallet_passbook_no_connection));
            mY3jR.osx7Pl0E(context.getString(KOcix7AQ.wallet_passbook_no_internet));
            mY3jR.qLLw0g(context.getString(KOcix7AQ.wallet_passbook_network_retry_yes), positiveClickListener);
            if (onClickListener != null) {
                mY3jR.dUI84(context.getString(KOcix7AQ.wallet_passbook_cancel), onClickListener);
                mY3jR.aXYSYCVY(false);
            }
            androidx.appcompat.app.AAnYcst aAnYcstCreate = mY3jR.create();
            Intrinsics.checkNotNullExpressionValue(aAnYcstCreate, "create(...)");
            aAnYcstCreate.show();
            return aAnYcstCreate;
        }

        public static void ivfTYNl(TEvGqa tEvGqa, LottieAnimationView walletLoader, Boolean bool) {
            Intrinsics.checkNotNullParameter(walletLoader, "walletLoader");
            if (bool != null) {
                if (bool.booleanValue()) {
                    walletLoader.setVisibility(0);
                    IXjeG.eszJ2B0a.eLbhX59K(walletLoader);
                } else {
                    walletLoader.setVisibility(8);
                    IXjeG.eszJ2B0a.ivfTYNl(walletLoader);
                }
            }
        }

        public static boolean osx7Pl0E(TEvGqa tEvGqa, androidx.appcompat.app.AAnYcst aAnYcst) {
            if (aAnYcst != null) {
                return aAnYcst.isShowing();
            }
            return false;
        }

        public static /* synthetic */ String zDWsfFRp(TEvGqa tEvGqa, String str, String str2, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getJWTAuthToken");
            }
            if ((i10 & 2) != 0) {
                str2 = QKbPMPy4.ivfTYNl().zDWsfFRp();
            }
            return eLbhX59K(tEvGqa, str, str2);
        }

        public static Object aXYSYCVY(TEvGqa tEvGqa, String str, Context context, Continuation continuation) throws JSONException {
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
            String strELbhX59K = QKbPMPy4.ivfTYNl().eLbhX59K();
            Intrinsics.checkNotNullExpressionValue(strELbhX59K, "getBankscopeClientId(...)");
            String strZDWsfFRp = zDWsfFRp(tEvGqa, strELbhX59K, null, 2, null);
            HashMap map = new HashMap();
            String strZDWsfFRp2 = p497q7.VVpVRy.zDWsfFRp(context);
            if (strZDWsfFRp2 == null) {
                strZDWsfFRp2 = "";
            }
            String bankSSOToken = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getBankSSOToken();
            String strRjljd6i = bankSSOToken != null ? com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken) : null;
            Object systemService = context != null ? context.getSystemService(p524r4.HicDZW.KEY_PHONE) : null;
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
            map.put("x-device-identifier", p497q7.Lx1jI.baBvqf(context, (TelephonyManager) systemService));
            map.put("Authorization", strZDWsfFRp);
            map.put("Client-Id", strELbhX59K);
            map.put("Platform", "ANDROID");
            map.put("Authorization-Type", "jwt_token");
            map.put("Scopes", "login");
            map.put("User-Token", strZDWsfFRp2);
            map.put("access-token", strRjljd6i);
            map.put(lLImZ.dGPTxtjK, "application/json");
            map.put("client", "ANDROID");
            map.put("channel", "channel");
            String strEszJ2B0a = QKbPMPy4.ivfTYNl().eszJ2B0a();
            if (!URLUtil.isValidUrl(strEszJ2B0a)) {
                strEszJ2B0a = "https://oauth.paytmbank.com/bank-oauth/ext/v1/client/token";
            }
            Map mapZDWsfFRp = p497q7.Bv3FS.zDWsfFRp(context, false);
            Intrinsics.checkNotNull(mapZDWsfFRp, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            JSONObject jSONObject = new JSONObject(mapZDWsfFRp);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("scopes", "login");
            jSONObject2.put("device_info", jSONObject);
            new HashMap();
            HashMap map2 = new HashMap();
            map2.put("flowName", p497q7.SFMiYa.OAUTH_LOGOUT);
            map2.put("errorMsg", "Custom message header: " + map + " , requestBody : " + jSONObject2 + " ");
            HawkEyeUtils.sendSilentHawkEyeEvent(p497q7.SFMiYa.OAUTH_LOGOUT, (HashMap<String, String>) map2, (String) null, (String) null);
            PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.eszJ2B0a().eszJ2B0a(new C1288MY3jR(safeContinuation)).setContext(context).setVerticalId(PBCommonNetworkCall.VerticalId.PB_WALLET).setUserFacing(PBCommonNetworkCall.UserFacing.USER_FACING).setUrl(strEszJ2B0a).setRetryCount(0).setType(PBCommonNetworkCall.MethodType.DELETE).setRequestHeaders(map).setRequestBody(jSONObject2.toString()).setModel(new AWBQ0Hz()).setScreenName(str).appendSimSubscriptionId(true).build();
            Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
            if (p497q7.Lx1jI.eGN7m5(context)) {
                pBCommonNetworkCallBuild.performNetworkRequest();
            } else {
                Result.Companion companion = Result.INSTANCE;
                safeContinuation.resumeWith(Result.m429constructorimpl(DztMZac.zDWsfFRp.aXYSYCVY(new Throwable("No Network Error"))));
            }
            Object orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return orThrow;
        }
    }
}
