package net.one97.paytm.oauth.h5;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.Base64;
import com.google.android.gms.auth.api.credentials.Credential;
import com.google.gson.Gson;
import com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Yul.fsCaRAQgJwKsm;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.utils.CJRAppUtility;
import com.paytm.network.utils.RedirectTrail;
import java.lang.ref.WeakReference;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.utils.OAuthPreferenceHelper;
import net.one97.paytm.oauth.utils.OAuthUtils;
import net.one97.paytm.oauth.utils.UjGBKKw;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p475pg.OauthModuleConfigModelForH5;
import p475pg.PaytmTraceHelperBridgeParams;
import r0kc3.RR.HKdYpEQOaC;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class AliKj1I {
    public static IDClkQ0 aXYSYCVY;
    public static final AliKj1I eszJ2B0a = new AliKj1I();
    public static String eLbhX59K = "";
    public static final int zDWsfFRp = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ Bundle gmzPK;
        public final /* synthetic */ WeakReference njNibPNp;
        public final /* synthetic */ Jg4Z0Io9 vo5p9AUA;
        public final /* synthetic */ String xINpNt2d;
        public final /* synthetic */ Bundle zYD7SXW6;

        public MY3jR(WeakReference weakReference, Jg4Z0Io9 jg4Z0Io9, Bundle bundle, Bundle bundle2, String str) {
            this.njNibPNp = weakReference;
            this.vo5p9AUA = jg4Z0Io9;
            this.gmzPK = bundle;
            this.zYD7SXW6 = bundle2;
            this.xINpNt2d = str;
        }

        public static final void eLbhX59K(String str, WeakReference weakReference, Jg4Z0Io9 jg4Z0Io9, Bundle bundle, Bundle bundle2, DialogInterface dialogInterface, int i10) {
            AliKj1I.eszJ2B0a.dUI84(str, weakReference, jg4Z0Io9, bundle, bundle2);
        }

        public static final void zDWsfFRp(WeakReference weakReference, NetworkCustomError networkCustomError, Jg4Z0Io9 jg4Z0Io9, Bundle bundle, DialogInterface dialogInterface) {
            String strName;
            NetworkCustomError.ErrorType errorType;
            Activity activity = (Activity) weakReference.get();
            if (activity != null) {
                OauthModule.uTIfLNK0().openHomePage(activity, false, "", false, bundle);
            }
            if (networkCustomError == null || (errorType = networkCustomError.getErrorType()) == null || (strName = errorType.name()) == null) {
                strName = "";
            }
            net.one97.paytm.oauth.utils.helper.N1vNRFSd.q1ORKN("LOGOUT_SV1_API_ERROR", strName);
            net.one97.paytm.oauth.utils.helper.N1vNRFSd.rtsRj(null, null, null, null, null, 31, null);
            XR9Xco xR9XcoAXYSYCVY = jg4Z0Io9.aXYSYCVY();
            if (xR9XcoAXYSYCVY != null) {
                xR9XcoAXYSYCVY.eszJ2B0a(new Bundle());
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, final NetworkCustomError networkCustomError) {
            String strName;
            NetworkCustomError.ErrorType errorType;
            if (i10 == 400) {
                if (((Activity) this.njNibPNp.get()) != null) {
                    OauthModule.uTIfLNK0().h5SignoutAndLogin((Activity) this.njNibPNp.get(), this.zYD7SXW6);
                }
                if (networkCustomError == null || (errorType = networkCustomError.getErrorType()) == null || (strName = errorType.name()) == null) {
                    strName = "";
                }
                net.one97.paytm.oauth.utils.helper.N1vNRFSd.q1ORKN("LOGOUT_SV1_API_ERROR", strName);
                net.one97.paytm.oauth.utils.helper.N1vNRFSd.rtsRj(null, null, null, null, null, 31, null);
                XR9Xco xR9XcoAXYSYCVY = this.vo5p9AUA.aXYSYCVY();
                if (xR9XcoAXYSYCVY != null) {
                    xR9XcoAXYSYCVY.onSuccess(this.gmzPK);
                    return;
                }
                return;
            }
            Context context = (Context) this.njNibPNp.get();
            Activity activity = (Activity) this.njNibPNp.get();
            String string = activity != null ? activity.getString(p261ig.NUIvmoc.error_4XX_title) : null;
            Activity activity2 = (Activity) this.njNibPNp.get();
            String string2 = activity2 != null ? activity2.getString(p261ig.NUIvmoc.error_4XX_text) : null;
            final String str = this.xINpNt2d;
            final WeakReference weakReference = this.njNibPNp;
            final Jg4Z0Io9 jg4Z0Io9 = this.vo5p9AUA;
            final Bundle bundle = this.zYD7SXW6;
            final Bundle bundle2 = this.gmzPK;
            DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: net.one97.paytm.oauth.h5.IMpOqqn
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    AliKj1I.MY3jR.eLbhX59K(str, weakReference, jg4Z0Io9, bundle, bundle2, dialogInterface, i11);
                }
            };
            final WeakReference weakReference2 = this.njNibPNp;
            final Jg4Z0Io9 jg4Z0Io10 = this.vo5p9AUA;
            final Bundle bundle3 = this.zYD7SXW6;
            OAuthUtils.gOqrBax(context, string, string2, onClickListener, new DialogInterface.OnCancelListener() { // from class: net.one97.paytm.oauth.h5.PGzD6265
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    AliKj1I.MY3jR.zDWsfFRp(weakReference2, networkCustomError, jg4Z0Io10, bundle3, dialogInterface);
                }
            });
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            net.one97.paytm.oauth.utils.helper.N1vNRFSd.rtsRj(null, null, null, null, null, 31, null);
            if (((Activity) this.njNibPNp.get()) != null) {
                WeakReference weakReference = this.njNibPNp;
                OauthModule.uTIfLNK0().h5SignoutAndLogin((Activity) weakReference.get(), this.zYD7SXW6);
            }
            XR9Xco xR9XcoAXYSYCVY = this.vo5p9AUA.aXYSYCVY();
            if (xR9XcoAXYSYCVY != null) {
                xR9XcoAXYSYCVY.onSuccess(this.gmzPK);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x00ec  */
    public static final void bsO5Vo(final Context activity, final String redirectType, final String mobileNumber, final Bundle bundle, final WeakReference callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(redirectType, "redirectType");
        Intrinsics.checkNotNullParameter(mobileNumber, "mobileNumber");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!CJRAppUtility.isNetworkAvailable(activity)) {
            String string = activity.getString(p261ig.NUIvmoc.no_connection);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = activity.getString(p261ig.NUIvmoc.no_internet);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            OAuthUtils.gOqrBax(activity, string, string2, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.oauth.h5.LksRT6
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    AliKj1I.sMxPLer(activity, redirectType, mobileNumber, bundle, callback, dialogInterface, i10);
                }
            }, new DialogInterface.OnCancelListener() { // from class: net.one97.paytm.oauth.h5.RkdvoZ
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    AliKj1I.c1pvtY(callback, dialogInterface);
                }
            });
            return;
        }
        wtGiK9b(CollectionsKt.arrayListOf("paytmOauthMobilePickerNumber", "paytmOauthSmsAutoRetriever"));
        eLbhX59K = "device_binding_wallet_2FA";
        p261ig.N1vNRFSd n1vNRFSdUTIfLNK0 = OauthModule.uTIfLNK0();
        Context applicationContext = OauthModule.uTIfLNK0().getApplicationContext();
        String string3 = bundle.getString("screen_name");
        if (string3 == null) {
            string3 = "";
        }
        p261ig.N1vNRFSd.aXYSYCVY(n1vNRFSdUTIfLNK0, applicationContext, "deb_service", "h5_page_invoked", CollectionsKt.arrayListOf(string3, redirectType), "login", "", "oauth", null, 128, null);
        Bundle bundleRjljd6i = rjljd6i("", false, mobileNumber, false, null, null, redirectType, bundle, null, null, 824, null);
        bundleRjljd6i.putBoolean("showTitleBar", false);
        bundleRjljd6i.putBoolean("isTransparentActivity", true);
        bundleRjljd6i.putBoolean("auto_focus_required", true);
        bundleRjljd6i.putInt("loader_opaqueness", 0);
        bundleRjljd6i.putString("paytmChangeStatusBarColor", "#0f0f0fb3");
        eszJ2B0a.eTQUrp();
        String strKOOHmYh = p261ig.LNd998w.bsO5Vo().kOOHmYh();
        if (TextUtils.isEmpty(strKOOHmYh)) {
            strKOOHmYh = p261ig.LNd998w.bsO5Vo().oyaOvpOs();
        } else {
            Intrinsics.checkNotNull(strKOOHmYh);
            if (StringsKt.trim((CharSequence) strKOOHmYh).toString().length() == 0) {
                strKOOHmYh = p261ig.LNd998w.bsO5Vo().oyaOvpOs();
            }
        }
        Intrinsics.checkNotNull(strKOOHmYh);
        if (uTIfLNK0(strKOOHmYh)) {
            SFMiYa sFMiYa = SFMiYa.eszJ2B0a;
            String strOyaOvpOs = p261ig.LNd998w.bsO5Vo().oyaOvpOs();
            Intrinsics.checkNotNullExpressionValue(strOyaOvpOs, "getH5LoginPageUrl(...)");
            sFMiYa.eTQUrp(strOyaOvpOs, bundleRjljd6i, "", true, OauthModule.uTIfLNK0().getApplicationContext());
        } else {
            bundleRjljd6i.putBoolean("phoenixPopup", true);
            Intrinsics.checkNotNull(strKOOHmYh);
            String strZDWsfFRp = zDWsfFRp(osx7Pl0E(bundleRjljd6i, strKOOHmYh));
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("is_login_required", true);
            p261ig.N1vNRFSd.eLbhX59K(OauthModule.uTIfLNK0(), strZDWsfFRp, bundle2, null, 4, null);
        }
        net.one97.paytm.oauth.utils.Gyx10a.eszJ2B0a.sMxPLer();
    }

    public static final void c1pvtY(WeakReference weakReference, DialogInterface dialogInterface) {
        p445og.RFQ3AA8 rfq3aa8 = (p445og.RFQ3AA8) weakReference.get();
        if (rfq3aa8 != null) {
            p475pg.Lx1jI lx1jI = p475pg.Lx1jI.NETWORK_ISSUE;
            Bundle EMPTY = Bundle.EMPTY;
            Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
            rfq3aa8.onFailure(false, "/network_issue", lx1jI, EMPTY);
        }
    }

    public static final void eImdmIyv(Jg4Z0Io9 h5BridgeRequest, String failureReason, int i10) {
        Intrinsics.checkNotNullParameter(h5BridgeRequest, "h5BridgeRequest");
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        Bundle bundle = new Bundle();
        bundle.putInt("failure", i10);
        bundle.putString("reason", failureReason);
        XR9Xco xR9XcoAXYSYCVY = h5BridgeRequest.aXYSYCVY();
        if (xR9XcoAXYSYCVY != null) {
            xR9XcoAXYSYCVY.eszJ2B0a(bundle);
        }
    }

    public static final void jAM6dcNA(int i10, Intent intent, Context context) {
        String strRjljd6i;
        Intrinsics.checkNotNullParameter(context, "context");
        if (i10 != -1) {
            p261ig.N1vNRFSd n1vNRFSdUTIfLNK0 = OauthModule.uTIfLNK0();
            Context applicationContext = OauthModule.uTIfLNK0().getApplicationContext();
            AliKj1I aliKj1I = eszJ2B0a;
            n1vNRFSdUTIfLNK0.sendGAMultipleLabelEvent(applicationContext, StringsKt.equals(aliKj1I.ivfTYNl(), "session_login", true) ? "session_expiry" : "login_signup", "mobile_number_list_popup_dismissed", new ArrayList(), null, StringsKt.equals(aliKj1I.ivfTYNl(), "session_login", true) ? "/session_expiry" : "/login_signup", "OAUTH_H5", null);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("success", false);
                jSONObject.put("reason", "popup_dismissed");
            } catch (JSONException e10) {
                e10.getMessage();
            }
            mK94T("paytmOauthMobilePickerNumber", jSONObject);
            return;
        }
        if (intent == null) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("success", false);
                jSONObject2.put("reason", "No data received from mobile number picker");
            } catch (JSONException e11) {
                e11.getMessage();
            }
            mK94T("paytmOauthMobilePickerNumber", jSONObject2);
            return;
        }
        if (OAuthUtils.gA0EO().booleanValue()) {
            Credential credential = (Credential) intent.getParcelableExtra("com.google.android.gms.credentials.Credential");
            strRjljd6i = credential != null ? credential.egsKh() : null;
        } else {
            try {
                strRjljd6i = yhxg440f.MY3jR.aXYSYCVY(context).rjljd6i(intent);
            } catch (Exception e12) {
                p261ig.N1vNRFSd n1vNRFSdUTIfLNK1 = OauthModule.uTIfLNK0();
                String message = e12.getMessage();
                String str = message == null ? "" : message;
                n1vNRFSdUTIfLNK1.logHawEyeEvent(new p475pg.Gyx10a("phone_number_hint", "/login_signup", "get_phone_number_failed", str, "", 200, CJRCommonNetworkCall.VerticalId.AUTH + "_" + CJRCommonNetworkCall.VerticalId.f809H5));
                Ac.HicDZW.zDWsfFRp(e12);
            }
        }
        p261ig.N1vNRFSd n1vNRFSdUTIfLNK2 = OauthModule.uTIfLNK0();
        Context applicationContext2 = OauthModule.uTIfLNK0().getApplicationContext();
        AliKj1I aliKj1I2 = eszJ2B0a;
        n1vNRFSdUTIfLNK2.sendGAMultipleLabelEvent(applicationContext2, StringsKt.equals(aliKj1I2.ivfTYNl(), "session_login", true) ? "session_expiry" : "login_signup", "mobile_number_selected", CollectionsKt.arrayListOf("", "", "", "", String.valueOf((System.currentTimeMillis() - SFMiYa.eszJ2B0a.sMxPLer()) / ((long) 1000))), null, StringsKt.equals(aliKj1I2.ivfTYNl(), "session_login", true) ? "/session_expiry" : "/login_signup", "OAUTH_H5", null);
        JSONObject jSONObject3 = new JSONObject();
        try {
            if (strRjljd6i != null) {
                OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("phone_number_hint", "/login_signup", "mobile_number_sent_to_h5", "", "", 200, CJRCommonNetworkCall.VerticalId.AUTH + "_" + CJRCommonNetworkCall.VerticalId.f809H5));
                jSONObject3.put("success", true);
                jSONObject3.put("mobile", strRjljd6i);
            } else {
                OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("phone_number_hint", "/login_signup", "mobile_number_send_failure", "", "", 200, CJRCommonNetworkCall.VerticalId.AUTH + "_" + CJRCommonNetworkCall.VerticalId.f809H5));
                jSONObject3.put("success", false);
                jSONObject3.put("reason", "No Phone Number data received from mobile number picker");
            }
        } catch (JSONException e13) {
            e13.getMessage();
        }
        mK94T("paytmOauthMobilePickerNumber", jSONObject3);
    }

    public static final void jdF33N(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "arrayList");
        Objects.toString(arrayList);
        OauthModule.uTIfLNK0().unsubscribeAllJSBridgeEvent(arrayList);
        p354lg.GU39Hcg.njNibPNp.osx7Pl0E();
        IDClkQ0 iDClkQ0 = aXYSYCVY;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
    }

    public static final void mK94T(String eventName, JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        OauthModule.uTIfLNK0().sendDataOnSubscribedJSBridgeEvent(eventName, jsonObject);
    }

    public static /* synthetic */ void n84TFkA9(Activity activity, boolean z10, String str, boolean z11, String str2, String str3, boolean z12, String str4, String str5, String str6, Bundle bundle, Bundle bundle2, String str7, int i10, Object obj) {
        if ((i10 & 128) != 0) {
            str4 = "";
        }
        if ((i10 & 256) != 0) {
            str5 = "";
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str6 = "";
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            bundle = new Bundle();
        }
        if ((i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
            bundle2 = null;
        }
        if ((i10 & 4096) != 0) {
            str7 = null;
        }
        oyaOvpOs(activity, z10, str, z11, str2, str3, z12, str4, str5, str6, bundle, bundle2, str7);
    }

    public static final Unit nyeBEo(boolean z10) {
        Object systemService = OauthModule.uTIfLNK0().getApplicationContext().getSystemService("power");
        PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
        if (z10) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("success", true);
                boolean z11 = false;
                if (powerManager != null && !powerManager.isInteractive()) {
                    z11 = true;
                }
                jSONObject.put("is_intervene_due_to_screen_lock", z11);
                jSONObject.put("app_in_background", true);
            } catch (JSONException e10) {
                e10.getMessage();
            }
            mK94T("paytmOauthAppBackgroundState", jSONObject);
        } else {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("success", true);
                jSONObject2.put("app_in_foreground", true);
            } catch (JSONException e11) {
                e11.getMessage();
            }
            mK94T("paytmOauthAppBackgroundState", jSONObject2);
        }
        return Unit.INSTANCE;
    }

    public static final Bundle oZ7qYn(String stateToken, boolean z10, String loginMobile, boolean z11, String countryIsdCode, String countryIsoCode, String h5RedirectionType, Bundle bundle, String previousScreenName, String str) {
        Intrinsics.checkNotNullParameter(stateToken, "stateToken");
        Intrinsics.checkNotNullParameter(loginMobile, "loginMobile");
        Intrinsics.checkNotNullParameter(countryIsdCode, "countryIsdCode");
        Intrinsics.checkNotNullParameter(countryIsoCode, "countryIsoCode");
        Intrinsics.checkNotNullParameter(h5RedirectionType, "h5RedirectionType");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(previousScreenName, "previousScreenName");
        String strZDWsfFRp = OauthModule.q1ORKN().zDWsfFRp();
        Intrinsics.checkNotNullExpressionValue(strZDWsfFRp, "getAuthorizationValue(...)");
        String strZPJpxWz = OauthModule.q1ORKN().zPJpxWz();
        String strOZ7qYn = OauthModule.q1ORKN().oZ7qYn();
        String strOsx7Pl0E = OauthModule.q1ORKN().osx7Pl0E();
        boolean zOyaOvpOs = OauthModule.q1ORKN().oyaOvpOs();
        boolean zBsO5Vo = OauthModule.q1ORKN().bsO5Vo();
        String strRjljd6i = OauthModule.q1ORKN().rjljd6i();
        Intrinsics.checkNotNullExpressionValue(strRjljd6i, "getSmsAppHash(...)");
        boolean zMTWLV = OauthModule.q1ORKN().mTWLV();
        boolean zQ1ORKN = OauthModule.q1ORKN().q1ORKN();
        boolean zQLLw0g = OauthModule.q1ORKN().qLLw0g();
        boolean zUYRSwDm = OauthModule.q1ORKN().uYRSwDm();
        boolean zUTIfLNK0 = OauthModule.q1ORKN().uTIfLNK0();
        boolean zYxejkub = OauthModule.q1ORKN().yxejkub();
        boolean zN84TFkA9 = OauthModule.q1ORKN().n84TFkA9();
        String strELbhX59K = OauthModule.q1ORKN().eLbhX59K();
        boolean zRtsRj = OauthModule.q1ORKN().rtsRj();
        boolean zRJCQt16 = OauthModule.q1ORKN().rJCQt16();
        String strMTWLV = OAuthPreferenceHelper.eszJ2B0a.mTWLV();
        if (strMTWLV == null) {
            strMTWLV = "";
        }
        String json = new Gson().toJson(new OauthModuleConfigModelForH5(strZDWsfFRp, strZPJpxWz, strOZ7qYn, strOsx7Pl0E, zOyaOvpOs, zBsO5Vo, strRjljd6i, zMTWLV, zQ1ORKN, zQLLw0g, zUYRSwDm, zUTIfLNK0, zYxejkub, zN84TFkA9, strELbhX59K, zRtsRj, zRJCQt16, stateToken, loginMobile, strMTWLV, z10, z11, h5RedirectionType, OauthModule.q1ORKN().jAM6dcNA(), countryIsoCode, countryIsdCode, previousScreenName, str));
        bundle.putAll(OauthModule.q1ORKN().ivfTYNl());
        bundle.putString("oauthModuleConfigData", json);
        bundle.putString("x-short-device-id", UjGBKKw.dUI84(null, 1, null));
        return bundle;
    }

    public static final void oyaOvpOs(Activity activity, boolean z10, String stateToken, boolean z11, String redirectType, String mobileNumber, boolean z12, String countryIsdCode, String countryIsoCode, String previousScreenName, Bundle bundle, Bundle bundle2, String str) {
        Intrinsics.checkNotNullParameter(stateToken, "stateToken");
        Intrinsics.checkNotNullParameter(redirectType, "redirectType");
        Intrinsics.checkNotNullParameter(mobileNumber, "mobileNumber");
        Intrinsics.checkNotNullParameter(countryIsdCode, "countryIsdCode");
        Intrinsics.checkNotNullParameter(countryIsoCode, "countryIsoCode");
        Intrinsics.checkNotNullParameter(previousScreenName, "previousScreenName");
        wtGiK9b(CollectionsKt.arrayListOf("paytmOauthMobilePickerNumber", "paytmOauthSmsAutoRetriever"));
        net.one97.paytm.oauth.utils.helper.N1vNRFSd.uTIfLNK0();
        net.one97.paytm.oauth.utils.helper.N1vNRFSd.mTWLV();
        eLbhX59K = redirectType;
        p261ig.N1vNRFSd.aXYSYCVY(OauthModule.uTIfLNK0(), activity, "h5_login_rt_navigation", "h5_page_invoked", CollectionsKt.arrayListOf("/login_signup", redirectType), z10 ? "signup" : "login", "", "oauth", null, 128, null);
        String str2 = net.one97.paytm.oauth.utils.helper.N1vNRFSd.RFQ3AA8.zDWsfFRp;
        String str3 = net.one97.paytm.oauth.utils.helper.N1vNRFSd.XbU7b.ivfTYNl;
        AliKj1I aliKj1I = eszJ2B0a;
        boolean zQ1ORKN = aliKj1I.q1ORKN(redirectType);
        if (StringsKt.equals(redirectType, "device_binding_otp", true)) {
            str2 = net.one97.paytm.oauth.utils.helper.N1vNRFSd.RFQ3AA8.ivfTYNl;
            str3 = net.one97.paytm.oauth.utils.helper.N1vNRFSd.XbU7b.eLbhX59K;
        } else if (StringsKt.equals(redirectType, "fullscreen_login", true) || zQ1ORKN) {
            str2 = net.one97.paytm.oauth.utils.helper.N1vNRFSd.RFQ3AA8.aXYSYCVY;
            str3 = net.one97.paytm.oauth.utils.helper.N1vNRFSd.XbU7b.aXYSYCVY;
            aliKj1I.eTQUrp();
            net.one97.paytm.oauth.utils.helper.N1vNRFSd.uYRSwDm(new D7.AAnYcst(str2, str3, str2, net.one97.paytm.oauth.utils.helper.N1vNRFSd.C1716N1vNRFSd.eImdmIyv));
            net.one97.paytm.oauth.utils.helper.N1vNRFSd.yxejkub();
        }
        net.one97.paytm.oauth.utils.helper.N1vNRFSd.dUI84(new D7.AAnYcst(str2, str3, net.one97.paytm.oauth.utils.helper.N1vNRFSd.RFQ3AA8.aXYSYCVY, net.one97.paytm.oauth.utils.helper.N1vNRFSd.C1716N1vNRFSd.fIz14cTt), null, 2, null);
        Bundle bundleRjljd6i = rjljd6i(stateToken, z10, mobileNumber, z11, countryIsdCode, countryIsoCode, redirectType, null, previousScreenName, str, 128, null);
        bundleRjljd6i.putBoolean("showTitleBar", false);
        JSONObject jSONObject = new JSONObject();
        if (bundle != null) {
            for (String str4 : bundle.keySet()) {
                try {
                    jSONObject.put(str4, JSONObject.wrap(bundle.get(str4)));
                } catch (JSONException e10) {
                    e10.toString();
                }
            }
        }
        bundleRjljd6i.putString("refresh_token", jSONObject.toString());
        bundleRjljd6i.putBoolean("auto_focus_required", true);
        bundleRjljd6i.putInt("loader_opaqueness", 0);
        bundleRjljd6i.putString("paytmChangeStatusBarColor", "#0f0f0fb3");
        if (bundle2 != null) {
            bundleRjljd6i.putAll(bundle2);
        }
        AliKj1I aliKj1I2 = eszJ2B0a;
        if (aliKj1I2.yxejkub(redirectType, bundle2)) {
            bundleRjljd6i.putBoolean("hideNativeLoader", true);
            bundleRjljd6i.putString("oauthNativeLandingMinVersion", p261ig.LNd998w.bsO5Vo().oFBLnx7());
        }
        bundleRjljd6i.putBoolean("isTransparentActivity", true);
        aliKj1I2.zPJpxWz(bundleRjljd6i, redirectType);
    }

    public static final void qLLw0g(PaytmTraceHelperBridgeParams paytmTraceHelperBridgeParams) {
        String attributeValues;
        Intrinsics.checkNotNullParameter(paytmTraceHelperBridgeParams, "paytmTraceHelperBridgeParams");
        net.one97.paytm.oauth.utils.helper.N1vNRFSd.uTIfLNK0();
        String traceHelperMethodName = paytmTraceHelperBridgeParams.getTraceHelperMethodName();
        if (Intrinsics.areEqual(traceHelperMethodName, net.one97.paytm.oauth.utils.helper.N1vNRFSd.LNd998w.aXYSYCVY)) {
            D7.AAnYcst hawkeyeTrace = paytmTraceHelperBridgeParams.getHawkeyeTrace();
            if (hawkeyeTrace != null) {
                net.one97.paytm.oauth.utils.helper.N1vNRFSd.uYRSwDm(hawkeyeTrace);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(traceHelperMethodName, net.one97.paytm.oauth.utils.helper.N1vNRFSd.LNd998w.eLbhX59K)) {
            if (paytmTraceHelperBridgeParams.getHawkeyeTrace() != null) {
                net.one97.paytm.oauth.utils.helper.N1vNRFSd.dUI84(paytmTraceHelperBridgeParams.getHawkeyeTrace(), null, 2, null);
                return;
            }
            String traceName = paytmTraceHelperBridgeParams.getTraceName();
            if (traceName == null) {
                traceName = "";
            }
            net.one97.paytm.oauth.utils.helper.N1vNRFSd.dUI84(null, traceName, 1, null);
            return;
        }
        if (Intrinsics.areEqual(traceHelperMethodName, net.one97.paytm.oauth.utils.helper.N1vNRFSd.LNd998w.zDWsfFRp)) {
            String attributeKeys = paytmTraceHelperBridgeParams.getAttributeKeys();
            if (attributeKeys == null || attributeKeys.length() == 0 || (attributeValues = paytmTraceHelperBridgeParams.getAttributeValues()) == null || attributeValues.length() == 0) {
                return;
            }
            List listSplit$default = StringsKt.split$default((CharSequence) paytmTraceHelperBridgeParams.getAttributeKeys(), new String[]{","}, false, 0, 6, (Object) null);
            List listSplit$default2 = StringsKt.split$default((CharSequence) paytmTraceHelperBridgeParams.getAttributeValues(), new String[]{","}, false, 0, 6, (Object) null);
            int size = listSplit$default.size();
            for (int i10 = 0; i10 < size; i10++) {
                String str = (String) listSplit$default.get(i10);
                if (listSplit$default2.size() > i10 && ((CharSequence) listSplit$default2.get(i10)).length() > 0 && str.length() > 0) {
                    net.one97.paytm.oauth.utils.helper.N1vNRFSd.q1ORKN(str, (String) listSplit$default2.get(i10));
                }
            }
            return;
        }
        if (Intrinsics.areEqual(traceHelperMethodName, net.one97.paytm.oauth.utils.helper.N1vNRFSd.LNd998w.ivfTYNl)) {
            net.one97.paytm.oauth.utils.helper.N1vNRFSd.yxejkub();
            return;
        }
        if (Intrinsics.areEqual(traceHelperMethodName, net.one97.paytm.oauth.utils.helper.N1vNRFSd.LNd998w.osx7Pl0E)) {
            net.one97.paytm.oauth.utils.helper.N1vNRFSd.rtsRj(null, null, null, null, "AUTH_H5", 15, null);
            return;
        }
        if (Intrinsics.areEqual(traceHelperMethodName, net.one97.paytm.oauth.utils.helper.N1vNRFSd.LNd998w.dUI84)) {
            net.one97.paytm.oauth.utils.helper.N1vNRFSd.eszJ2B0a();
            return;
        }
        if (Intrinsics.areEqual(traceHelperMethodName, net.one97.paytm.oauth.utils.helper.N1vNRFSd.LNd998w.oZ7qYn)) {
            if (net.one97.paytm.oauth.utils.helper.N1vNRFSd.eszJ2B0a.aXYSYCVY()) {
                return;
            }
            net.one97.paytm.oauth.utils.helper.N1vNRFSd.mTWLV();
            return;
        }
        if (Intrinsics.areEqual(traceHelperMethodName, net.one97.paytm.oauth.utils.helper.N1vNRFSd.LNd998w.rjljd6i)) {
            D7.AAnYcst hawkeyeTrace2 = paytmTraceHelperBridgeParams.getHawkeyeTrace();
            if (hawkeyeTrace2 != null) {
                net.one97.paytm.oauth.utils.helper.N1vNRFSd.rjljd6i(hawkeyeTrace2);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(traceHelperMethodName, net.one97.paytm.oauth.utils.helper.N1vNRFSd.LNd998w.zPJpxWz)) {
            net.one97.paytm.oauth.utils.helper.N1vNRFSd.oZ7qYn();
            return;
        }
        if (Intrinsics.areEqual(traceHelperMethodName, net.one97.paytm.oauth.utils.helper.N1vNRFSd.LNd998w.qLLw0g)) {
            net.one97.paytm.oauth.utils.helper.N1vNRFSd.qLLw0g(null, 1, null);
            return;
        }
        if (Intrinsics.areEqual(traceHelperMethodName, net.one97.paytm.oauth.utils.helper.N1vNRFSd.LNd998w.q1ORKN)) {
            net.one97.paytm.oauth.utils.helper.N1vNRFSd.bsO5Vo(paytmTraceHelperBridgeParams.getGroupName(), paytmTraceHelperBridgeParams.getSessionId(), paytmTraceHelperBridgeParams.getFlowName(), paytmTraceHelperBridgeParams.getTraceName());
            return;
        }
        if (Intrinsics.areEqual(traceHelperMethodName, net.one97.paytm.oauth.utils.helper.N1vNRFSd.LNd998w.uTIfLNK0)) {
            String traceName2 = paytmTraceHelperBridgeParams.getTraceName();
            if (traceName2 == null || traceName2.length() == 0) {
                return;
            }
            net.one97.paytm.oauth.utils.helper.N1vNRFSd.oyaOvpOs(paytmTraceHelperBridgeParams.getTraceName());
            return;
        }
        if (Intrinsics.areEqual(traceHelperMethodName, net.one97.paytm.oauth.utils.helper.N1vNRFSd.LNd998w.yxejkub)) {
            net.one97.paytm.oauth.utils.helper.N1vNRFSd.n84TFkA9();
        } else if (Intrinsics.areEqual(traceHelperMethodName, net.one97.paytm.oauth.utils.helper.N1vNRFSd.LNd998w.uYRSwDm)) {
            net.one97.paytm.oauth.utils.helper.N1vNRFSd.eLbhX59K();
        }
    }

    public static final void rJCQt16(int i10, Intent intent, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (i10 != -1) {
            p261ig.N1vNRFSd.aXYSYCVY(OauthModule.uTIfLNK0(), OauthModule.uTIfLNK0().getApplicationContext(), "add_email", "email_list_popup_dismissed", new ArrayList(), null, "/add_email_prompt", "OAUTH_H5", null, 128, null);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("success", false);
                jSONObject.put("reason", "popup_dismissed");
            } catch (JSONException e10) {
                e10.getMessage();
            }
            mK94T("paytmOauthEmailPicker", jSONObject);
            return;
        }
        if (intent == null) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("success", false);
                jSONObject2.put("reason", "No data received from email id picker");
            } catch (JSONException e11) {
                e11.getMessage();
            }
            mK94T("paytmOauthEmailPicker", jSONObject2);
            return;
        }
        Parcelable parcelableExtra = intent.getParcelableExtra("com.google.android.gms.credentials.Credential");
        Intrinsics.checkNotNull(parcelableExtra, "null cannot be cast to non-null type com.google.android.gms.auth.api.credentials.Credential");
        String strEgsKh = ((Credential) parcelableExtra).egsKh();
        Intrinsics.checkNotNullExpressionValue(strEgsKh, "getId(...)");
        p261ig.N1vNRFSd.aXYSYCVY(OauthModule.uTIfLNK0(), OauthModule.uTIfLNK0().getApplicationContext(), "add_email", "email_selected", new ArrayList(), null, "/add_email_prompt", "OAUTH_H5", null, 128, null);
        JSONObject jSONObject3 = new JSONObject();
        try {
            if (strEgsKh.length() > 0) {
                jSONObject3.put("success", true);
                jSONObject3.put("email", strEgsKh);
            } else {
                jSONObject3.put("success", false);
                jSONObject3.put("reason", "No Email ID received from credentials API");
            }
        } catch (JSONException e12) {
            e12.getMessage();
        }
        mK94T("paytmOauthEmailPicker", jSONObject3);
    }

    public static /* synthetic */ Bundle rjljd6i(String str, boolean z10, String str2, boolean z11, String str3, String str4, String str5, Bundle bundle, String str6, String str7, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z11 = false;
        }
        return oZ7qYn(str, z10, str2, z11, (i10 & 16) != 0 ? "" : str3, (i10 & 32) != 0 ? "" : str4, str5, (i10 & 128) != 0 ? new Bundle() : bundle, (i10 & 256) != 0 ? "" : str6, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str7);
    }

    public static final void rtsRj(Activity activity, boolean z10, String stateToken, boolean z11, String redirectType, String mobileNumber, boolean z12, String countryIsdCode, String countryIsoCode, String previousScreenName, Bundle bundle) {
        Intrinsics.checkNotNullParameter(stateToken, "stateToken");
        Intrinsics.checkNotNullParameter(redirectType, "redirectType");
        Intrinsics.checkNotNullParameter(mobileNumber, "mobileNumber");
        Intrinsics.checkNotNullParameter(countryIsdCode, "countryIsdCode");
        Intrinsics.checkNotNullParameter(countryIsoCode, "countryIsoCode");
        Intrinsics.checkNotNullParameter(previousScreenName, "previousScreenName");
        n84TFkA9(activity, z10, stateToken, z11, redirectType, mobileNumber, z12, countryIsdCode, countryIsoCode, previousScreenName, bundle, null, null, 6144, null);
    }

    public static final void sMxPLer(Context context, String str, String str2, Bundle bundle, WeakReference weakReference, DialogInterface dialogInterface, int i10) {
        eLbhX59K = "device_binding_wallet_2FA";
        bsO5Vo(context, str, str2, bundle, weakReference);
    }

    public static final boolean uTIfLNK0(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        AliKj1I aliKj1I = eszJ2B0a;
        return aliKj1I.uYRSwDm(input, "http") || aliKj1I.uYRSwDm(input, "https");
    }

    public static final String zDWsfFRp(String encodedSparamsWithPath) {
        Intrinsics.checkNotNullParameter(encodedSparamsWithPath, "encodedSparamsWithPath");
        return "paytmmp://mini-app?aId=86b957da98ca491aa8ca8a49fcfdfdcf&data=" + encodedSparamsWithPath;
    }

    public final void dUI84(String accessToken, WeakReference activityReference, Jg4Z0Io9 h5BridgeRequest, Bundle extraBundle, Bundle bundle) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(activityReference, "activityReference");
        Intrinsics.checkNotNullParameter(h5BridgeRequest, "h5BridgeRequest");
        Intrinsics.checkNotNullParameter(extraBundle, "extraBundle");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        p323kg.RFQ3AA8.osx7Pl0E(null, accessToken, new MY3jR(activityReference, h5BridgeRequest, bundle, extraBundle, accessToken), Boolean.TRUE);
    }

    public final void eTQUrp() {
        aXYSYCVY = p354lg.N1vNRFSd.ivfTYNl(p354lg.N1vNRFSd.njNibPNp, OauthModule.uTIfLNK0().getApplicationContext(), null, new Function1() { // from class: net.one97.paytm.oauth.h5.H8UuVVi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AliKj1I.nyeBEo(((Boolean) obj).booleanValue());
            }
        }, 2, null);
    }

    public final String ivfTYNl() {
        return eLbhX59K;
    }

    public final Bundle mTWLV(String json) throws JSONException {
        Intrinsics.checkNotNullParameter(json, "json");
        Bundle bundle = new Bundle();
        JSONObject jSONObject = new JSONObject(json);
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if (Intrinsics.areEqual(obj, JSONObject.NULL)) {
                bundle.putString(next, "");
            } else if (obj instanceof String) {
                bundle.putString(next, (String) obj);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(next, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(next, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(next, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(next, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(next, ((Number) obj).longValue());
            } else if (obj instanceof Number) {
                double dDoubleValue = ((Number) obj).doubleValue();
                int i10 = (int) dDoubleValue;
                if (dDoubleValue == i10) {
                    bundle.putInt(next, i10);
                } else {
                    bundle.putDouble(next, dDoubleValue);
                }
            } else {
                bundle.putString(next, obj.toString());
            }
        }
        return bundle;
    }

    public final boolean q1ORKN(String str) {
        return StringsKt.equals(str, "refresh_token", true) || StringsKt.equals(str, "session_login", true);
    }

    public final boolean uYRSwDm(String str, String str2) {
        String host;
        String string = StringsKt.trim((CharSequence) str).toString();
        if (string.length() == 0) {
            return false;
        }
        for (int i10 = 0; i10 < string.length(); i10++) {
            if (CharsKt.isWhitespace(string.charAt(i10))) {
                return false;
            }
        }
        try {
            URI uri = new URI(string);
            return uri.isAbsolute() && StringsKt.equals(uri.getScheme(), str2, true) && (host = uri.getHost()) != null && !StringsKt.isBlank(host);
        } catch (URISyntaxException unused) {
        }
    }

    public final boolean yxejkub(String redirectType, Bundle bundle) {
        Intrinsics.checkNotNullParameter(redirectType, "redirectType");
        return StringsKt.equals(redirectType, "fullscreen_login", true) && bundle != null && bundle.getBoolean("is_native_landing_rendered", false);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0042  */
    /* JADX WARN: Code duplicated, block: B:27:0x0074  */
    public final void zPJpxWz(Bundle bundle, String str) {
        String strAkPTh9t;
        int iHashCode = str.hashCode();
        if (iHashCode != -1976117787) {
            if (iHashCode != -1432035435) {
                if (iHashCode == 193989760 && str.equals("session_login")) {
                    strAkPTh9t = p261ig.LNd998w.bsO5Vo().wZvYQ();
                } else {
                    p261ig.LNd998w.bsO5Vo().oyaOvpOs();
                    strAkPTh9t = p261ig.LNd998w.bsO5Vo().oyaOvpOs();
                }
            } else if (str.equals("refresh_token")) {
                strAkPTh9t = p261ig.LNd998w.bsO5Vo().oqgjooY();
            } else {
                p261ig.LNd998w.bsO5Vo().oyaOvpOs();
                strAkPTh9t = p261ig.LNd998w.bsO5Vo().oyaOvpOs();
            }
        } else if (str.equals("fullscreen_login")) {
            strAkPTh9t = p261ig.LNd998w.bsO5Vo().akPTh9t();
        } else {
            p261ig.LNd998w.bsO5Vo().oyaOvpOs();
            strAkPTh9t = p261ig.LNd998w.bsO5Vo().oyaOvpOs();
        }
        if (TextUtils.isEmpty(strAkPTh9t)) {
            strAkPTh9t = p261ig.LNd998w.bsO5Vo().oyaOvpOs();
        } else {
            Intrinsics.checkNotNull(strAkPTh9t);
            if (StringsKt.trim((CharSequence) strAkPTh9t).toString().length() == 0) {
                strAkPTh9t = p261ig.LNd998w.bsO5Vo().oyaOvpOs();
            }
        }
        String str2 = strAkPTh9t;
        Intrinsics.checkNotNull(str2);
        if (uTIfLNK0(str2)) {
            SFMiYa sFMiYa = SFMiYa.eszJ2B0a;
            Intrinsics.checkNotNull(str2);
            sFMiYa.eTQUrp(str2, bundle, "", true, OauthModule.uTIfLNK0().getApplicationContext());
        } else {
            bundle.putBoolean("phoenixPopup", true);
            Intrinsics.checkNotNull(str2);
            String strZDWsfFRp = zDWsfFRp(osx7Pl0E(bundle, str2));
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("is_login_required", false);
            p261ig.N1vNRFSd.eLbhX59K(OauthModule.uTIfLNK0(), strZDWsfFRp, bundle2, null, 4, null);
        }
    }

    public static final void wtGiK9b(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, HKdYpEQOaC.sTuI);
        Objects.toString(arrayList);
        OauthModule.uTIfLNK0().subscribeAllJSBridgeEvent(arrayList);
    }

    public static final String osx7Pl0E(Bundle sParams, String path) {
        Object jSONArray;
        Intrinsics.checkNotNullParameter(sParams, "sParams");
        Intrinsics.checkNotNullParameter(path, "path");
        JSONObject jSONObject = new JSONObject();
        for (String str : sParams.keySet()) {
            try {
                Object objWrap = sParams.get(str);
                if (objWrap instanceof String) {
                    String string = StringsKt.trim((CharSequence) objWrap).toString();
                    try {
                        if (StringsKt.startsWith$default(string, "{", false, 2, (Object) null) && StringsKt.endsWith$default(string, "}", false, 2, (Object) null)) {
                            jSONArray = new JSONObject(string);
                        } else if (StringsKt.startsWith$default(string, "[", false, 2, (Object) null) && StringsKt.endsWith$default(string, "]", false, 2, (Object) null)) {
                            jSONArray = new JSONArray(string);
                        }
                        objWrap = jSONArray;
                    } catch (Exception unused) {
                    }
                } else {
                    objWrap = JSONObject.wrap(objWrap);
                }
                jSONObject.put(str, objWrap);
            } catch (JSONException e10) {
                if (e10.getMessage() == null) {
                    e10.toString();
                }
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("sparams", jSONObject);
            jSONObject2.put("path", path);
        } catch (JSONException e11) {
            if (e11.getMessage() == null) {
                e11.toString();
            }
        }
        String string2 = jSONObject2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        try {
            byte[] bytes = StringsKt.replace$default(string2, "\\/", "/", false, 4, (Object) null).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            String strEncodeToString = Base64.encodeToString(bytes, 2);
            Intrinsics.checkNotNull(strEncodeToString);
            return strEncodeToString;
        } catch (Exception e12) {
            Ac.HicDZW.zDWsfFRp(e12);
            return fsCaRAQgJwKsm.nLwQKg;
        }
    }
}
