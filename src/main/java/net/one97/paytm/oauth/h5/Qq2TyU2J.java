package net.one97.paytm.oauth.h5;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.activity.ForgotPasswordContainerActivity;
import net.one97.paytm.oauth.models.OAuthResponse;
import net.one97.paytm.oauth.utils.OAuthPreferenceHelper;
import net.one97.paytm.oauth.utils.RNKsLmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Qq2TyU2J {
    public static final Qq2TyU2J eszJ2B0a = new Qq2TyU2J();
    public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.oauth.h5.ItX6BnZf
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Qq2TyU2J.oZ7qYn();
        }
    });
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.oauth.h5.GMtmhHQ
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Qq2TyU2J.rjljd6i();
        }
    });
    public static final int zDWsfFRp = 8;

    public static final RNKsLmd dUI84() {
        return (RNKsLmd) eLbhX59K.getValue();
    }

    public static final net.one97.paytm.oauth.utils.AfGFIA ivfTYNl() {
        return osx7Pl0E();
    }

    public static final net.one97.paytm.oauth.utils.AfGFIA oZ7qYn() {
        return new net.one97.paytm.oauth.utils.AfGFIA();
    }

    public static final net.one97.paytm.oauth.utils.AfGFIA osx7Pl0E() {
        return (net.one97.paytm.oauth.utils.AfGFIA) aXYSYCVY.getValue();
    }

    public static final Unit q1ORKN(FragmentActivity fragmentActivity) {
        p535rg.W7Cnq5.aXYSYCVY(fragmentActivity);
        return Unit.INSTANCE;
    }

    public static final RNKsLmd rjljd6i() {
        return new RNKsLmd();
    }

    public static final void uTIfLNK0(Function0 function0) {
        function0.invoke();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:60:0x010e  */
    public static final boolean zPJpxWz(Activity activity, String str, Bundle bundle, boolean z10, boolean z11) {
        Activity activity2;
        boolean z12;
        String string;
        String strQ1ORKN;
        String localClassName;
        String localClassName2;
        String string2;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (str == null) {
            return false;
        }
        switch (str.hashCode()) {
            case -815345289:
                if (!str.equals("h5_login")) {
                    return false;
                }
                if (bundle.containsKey("redirectionType")) {
                    String string3 = bundle.getString("redirectionType");
                    p261ig.N1vNRFSd n1vNRFSdUTIfLNK0 = OauthModule.uTIfLNK0();
                    String string4 = bundle.getString("previous_screen");
                    if (string4 == null) {
                        string4 = "";
                    }
                    String str2 = string3 == null ? "" : string3;
                    String str3 = Intrinsics.areEqual(string3, "h5_login_success") ? "flow_success" : "flow_failure";
                    if (!Intrinsics.areEqual(string3, "h5_login_failure") || (string = bundle.getString("reason")) == null) {
                        string = "";
                    }
                    z12 = true;
                    p261ig.N1vNRFSd.aXYSYCVY(n1vNRFSdUTIfLNK0, activity, "h5_login_rt_navigation", "native_flow_invoked", CollectionsKt.arrayListOf(string4, str2, str3, string), bundle.getBoolean("is_signup") ? "signup" : "login", "", "oauth", null, 128, null);
                    if (string3 != null) {
                        switch (string3.hashCode()) {
                            case -865115815:
                                activity2 = activity;
                                if (string3.equals("refresh_token_success")) {
                                    osx7Pl0E().eszJ2B0a(bundle);
                                }
                                break;
                            case -249933509:
                                if (!string3.equals("h5_login_success")) {
                                    activity2 = activity;
                                } else {
                                    eszJ2B0a.qLLw0g(activity);
                                    String string5 = bundle.getString(p497q7.SFMiYa.COUNTLY_KEY_MOBILE_NUMBER);
                                    if (string5 == null) {
                                        string5 = "";
                                    }
                                    p497q7.Lx1jI.bxY7oY(activity, string5);
                                    AliKj1I.jdF33N(CollectionsKt.arrayListOf("paytmOauthMobilePickerNumber", "paytmOauthSmsAutoRetriever"));
                                    String sSOToken = OauthModule.uTIfLNK0().getSSOToken();
                                    String str4 = sSOToken == null ? "" : sSOToken;
                                    String string6 = bundle.getString(p497q7.SFMiYa.COUNTLY_KEY_MOBILE_NUMBER);
                                    OAuthResponse.Builder builderZDWsfFRp = new OAuthResponse.Builder(str4, string6 == null ? "" : string6, null, null, false, false, false, 124, null).zDWsfFRp(bundle.getBoolean("is_signup"));
                                    OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
                                    OAuthResponse oAuthResponseEszJ2B0a = builderZDWsfFRp.eLbhX59K(oAuthPreferenceHelper.f4bPf()).aXYSYCVY(oAuthPreferenceHelper.myMyVU()).eszJ2B0a();
                                    Bundle bundle2 = new Bundle();
                                    p261ig.N1vNRFSd n1vNRFSdUTIfLNK1 = OauthModule.uTIfLNK0();
                                    String str5 = (activity == null || (localClassName = activity.getLocalClassName()) == null) ? "" : localClassName;
                                    String string7 = bundle.getString(p497q7.SFMiYa.COUNTLY_KEY_MOBILE_NUMBER);
                                    if (string7 == null) {
                                        string7 = "";
                                    }
                                    n1vNRFSdUTIfLNK1.logHawEyeEvent(new p475pg.Gyx10a("h5_login_success", str5, "Login number : " + string7 + " Is Signup : " + bundle.getBoolean("is_signup") + " Previous Screen : " + bundle.getString("previous_screen"), "", (String) null, 0, (String) null, 112, (DefaultConstructorMarker) null));
                                    bundle2.putString("redirectionType", "h5_login_success");
                                    bundle2.putParcelable("oauth_response", oAuthResponseEszJ2B0a);
                                    bundle2.putBoolean("is_session_login", bundle.getBoolean("is_session_login", false));
                                    bundle2.putString(p497q7.SFMiYa.OAUTH_EXTRA_PREVIOUS_SCREEN_NAME, bundle.getString("previous_screen", ""));
                                    bundle2.putString("previous_screen", bundle.getString("previous_screen", ""));
                                    bundle2.putBoolean("is_new_signup", bundle.getBoolean("is_signup", false));
                                    bundle2.putString("login_mobile", bundle.getString(p497q7.SFMiYa.COUNTLY_KEY_MOBILE_NUMBER, ""));
                                    String string8 = bundle.getString("country_isd_code", "");
                                    if (string8 == null) {
                                        string8 = "";
                                    }
                                    oAuthPreferenceHelper.aB0u11(string8);
                                    String string9 = bundle.getString("country_iso_code", "");
                                    if (string9 == null) {
                                        string9 = "";
                                    }
                                    oAuthPreferenceHelper.sgCXktTD(string9);
                                    bundle2.putBoolean("ups_consent", bundle.getBoolean("ups_consent_provided", false));
                                    bundle2.putBoolean("ups_consent_box_visible", bundle.getBoolean("ups_consent_box_visible", false));
                                    bundle2.putBoolean("tnc_credit_consent", bundle.getBoolean("tnc_credit_consent_provided", false));
                                    oAuthPreferenceHelper.oqgjooY(bundle.getBoolean("is_signup", false));
                                    oAuthPreferenceHelper.zgyCN88q(-1L);
                                    if (!bundle.getBoolean("is_signup")) {
                                        net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a.yxejkub();
                                    }
                                    if (!p261ig.LNd998w.bsO5Vo().cSo0B() || !p261ig.LNd998w.bsO5Vo().eTQUrp()) {
                                        activity2 = activity;
                                        oAuthPreferenceHelper.cNOKsX(net.one97.paytm.oauth.utils.helper.JQAVH.eszJ2B0a.oZ7qYn(activity2));
                                    } else if (TextUtils.isEmpty(oAuthPreferenceHelper.nyeBEo())) {
                                        activity2 = activity;
                                        oAuthPreferenceHelper.cNOKsX(net.one97.paytm.oauth.utils.helper.JQAVH.eszJ2B0a.oZ7qYn(activity2));
                                    } else {
                                        activity2 = activity;
                                    }
                                    String string10 = bundle.getString("login_method_type", "");
                                    if (string10 != null && (StringsKt.contains$default((CharSequence) string10, (CharSequence) p497q7.SFMiYa.SIMPLE_LOGIN, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) string10, (CharSequence) SDKConstants.DEVICE_BINDING_UI_LOGGER_EVENT, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) string10, (CharSequence) "device_binding_otp", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) string10, (CharSequence) "device_binding_intervene", false, 2, (Object) null))) {
                                        oAuthPreferenceHelper.oFBLnx7(string10);
                                    }
                                    boolean z13 = bundle.getBoolean("is_device_binding_2fa", false);
                                    if (bundle.getBoolean("is_deb_otp_fullpage", false)) {
                                        strQ1ORKN = "deb_otp_fullpage";
                                    } else {
                                        net.one97.paytm.oauth.utils.Jg4Z0Io9 jg4Z0Io9 = net.one97.paytm.oauth.utils.Jg4Z0Io9.eszJ2B0a;
                                        String strMTWLV = oAuthPreferenceHelper.mTWLV();
                                        if (strMTWLV == null) {
                                            strMTWLV = "";
                                        }
                                        strQ1ORKN = jg4Z0Io9.q1ORKN(strMTWLV, z13, net.one97.paytm.oauth.utils.Qq2TyU2J.DEFAULT);
                                    }
                                    bundle2.putString("is_device_binding_2fa", strQ1ORKN);
                                    oAuthPreferenceHelper.gbFHS2(bundle.getString(Ac.RFQ3AA8.GTM_KEY_BUS_OPERATOR_NAME, ""));
                                    oAuthPreferenceHelper.u4hrVG5i(bundle.getInt(SDKConstants.GA_SUBS_ID, 0));
                                    osx7Pl0E().eszJ2B0a(bundle2);
                                }
                                break;
                            case -84520224:
                                if (!string3.equals("refresh_token_failure")) {
                                    activity2 = activity;
                                } else {
                                    activity2 = activity;
                                    osx7Pl0E().eszJ2B0a(bundle);
                                }
                                break;
                            case -72847349:
                                if (string3.equals("reload_login_page")) {
                                    AliKj1I.jdF33N(CollectionsKt.arrayListOf("paytmOauthMobilePickerNumber", "paytmOauthSmsAutoRetriever"));
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putString("login_mobile", bundle.getString(p497q7.SFMiYa.COUNTLY_KEY_MOBILE_NUMBER));
                                    bundle3.putString("redirectionType", "reload_login_page");
                                    osx7Pl0E().eszJ2B0a(bundle3);
                                }
                                activity2 = activity;
                                break;
                            case 530662082:
                                if (string3.equals("h5_login_failure")) {
                                    AliKj1I.jdF33N(CollectionsKt.arrayListOf("paytmOauthMobilePickerNumber", "paytmOauthSmsAutoRetriever"));
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putBoolean("close_pop_up", bundle.getBoolean("close_pop_up"));
                                    bundle4.putString("redirectionType", "h5_login_failure");
                                    p261ig.N1vNRFSd n1vNRFSdUTIfLNK2 = OauthModule.uTIfLNK0();
                                    String str6 = (activity == null || (localClassName2 = activity.getLocalClassName()) == null) ? "" : localClassName2;
                                    String string11 = bundle.getString("reason");
                                    n1vNRFSdUTIfLNK2.logHawEyeEvent(new p475pg.Gyx10a("h5_login_failure", str6, "", string11 == null ? "" : string11, (String) null, 0, (String) null, 112, (DefaultConstructorMarker) null));
                                    osx7Pl0E().eszJ2B0a(bundle4);
                                }
                                activity2 = activity;
                                break;
                            case 651900317:
                                if (string3.equals("invoke_forgot_password_flow")) {
                                    Intent intent = new Intent(activity, (Class<?>) ForgotPasswordContainerActivity.class);
                                    intent.putExtra("login_mobile", bundle.getString(p497q7.SFMiYa.COUNTLY_KEY_MOBILE_NUMBER));
                                    intent.putExtra(p497q7.SFMiYa.OAUTH_EXTRA_PREVIOUS_SCREEN_NAME, Ac.RFQ3AA8.GTM_KEY_SCREEN_LOGIN);
                                    if (activity != null) {
                                        activity.startActivity(intent);
                                    }
                                }
                                activity2 = activity;
                                break;
                            default:
                                activity2 = activity;
                                break;
                        }
                    } else {
                        activity2 = activity;
                    }
                } else {
                    activity2 = activity;
                    z12 = true;
                }
                if (z11 && activity2 != null) {
                    activity2.finish();
                }
                return z12;
            case -610702170:
                return str.equals("update_email");
            case -600678792:
                if (!str.equals("update_phone")) {
                    return false;
                }
                if (activity instanceof FragmentActivity) {
                    Bundle bundle5 = new Bundle();
                    bundle5.putBoolean("isBotFlow", false);
                    OauthModule.bsO5Vo((FragmentActivity) activity, bundle5);
                }
                return true;
            case 446926906:
                if (!str.equals("h5_wallet_2fa_navigation")) {
                    return false;
                }
                if (bundle.containsKey("redirectionType") && (string2 = bundle.getString("redirectionType")) != null && string2.length() != 0) {
                    dUI84().eszJ2B0a(bundle);
                }
                if (z11 && activity != null) {
                    activity.finish();
                }
                return true;
            default:
                return false;
        }
    }

    public final void qLLw0g(Activity activity) {
        final FragmentActivity fragmentActivityAXYSYCVY = net.one97.paytm.oauth.sprint.login.handoff.XbU7b.eszJ2B0a.aXYSYCVY();
        if (fragmentActivityAXYSYCVY == null) {
            return;
        }
        final Function0 function0 = new Function0() { // from class: net.one97.paytm.oauth.h5.ZKBAd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Qq2TyU2J.q1ORKN(fragmentActivityAXYSYCVY);
            }
        };
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            function0.invoke();
        } else {
            fragmentActivityAXYSYCVY.runOnUiThread(new Runnable() { // from class: net.one97.paytm.oauth.h5.EY5bX
                @Override // java.lang.Runnable
                public final void run() {
                    Qq2TyU2J.uTIfLNK0(function0);
                }
            });
        }
    }
}
