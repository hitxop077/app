package net.one97.paytm.deeplink;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.navigation.internal.BX.meAnPBps;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.R;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.activity.AJRChangePassword;
import net.one97.paytm.oauth.activity.ForgotPasswordContainerActivity;
import net.one97.paytm.oauth.utils.OAuthPreferenceHelper;
import net.one97.paytm.oauth.utils.OAuthUtils;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class ECK8f {
    public static final ECK8f eszJ2B0a = new ECK8f();
    public static final String aXYSYCVY = "screen";
    public static final String eLbhX59K = "troubleLogin";
    public static final String zDWsfFRp = "forgotPassword";
    public static final String ivfTYNl = "changePassword";
    public static final String osx7Pl0E = "updateEmail";
    public static final String dUI84 = "createAccount";
    public static final String oZ7qYn = "loginMobile";
    public static final String rjljd6i = "signOutLogin";
    public static final String zPJpxWz = "setAppLock";
    public static final String qLLw0g = "confirmAppLock";
    public static final String q1ORKN = "activateAppLock";
    public static final String uTIfLNK0 = "deactivateAppLock";
    public static final String uYRSwDm = "setDeviceAndPaytmLock";
    public static final String yxejkub = "closePaytmApp";
    public static final String mTWLV = CJRWalletConstants.REQUEST_CODE;
    public static final String rJCQt16 = "appLockRequestId";
    public static final String jAM6dcNA = "isInvokedFromAppLockOnDemandFlow";
    public static final String rtsRj = "verticalName";
    public static final String oyaOvpOs = "flowName";
    public static final String n84TFkA9 = "setPassword";
    public static final String bsO5Vo = "mobileNumber";
    public static final String sMxPLer = "title";
    public static final String c1pvtY = p497q7.SFMiYa.UTILITY_KEY_DESCRIPTION;
    public static final String eImdmIyv = "cta_text";
    public static final String mK94T = "selfiedata";
    public static final String eTQUrp = "upgradePassword";
    public static final String nyeBEo = "updatePhone";
    public static final String wtGiK9b = "updatePhoneLoggedIn";
    public static final String jdF33N = "checkAndInitiateDeviceBinding";
    public static final String gA0EO = "verifyOrActivateOrSetAppLock";
    public static final String fk0tr = "googleSignIn";
    public static final String z3luKc = "deb_deeplink";
    public static final String egsKh = "eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2UsInBob2VuaXhQb3B1cCI6dHJ1ZSwibG9hZGVyX29wYXF1ZW5lc3MiOjB9LCJwYXRoIjoiL2g1L2xvZ2luIy9yZXF1ZXN0UGVybWlzc2lvbnMifQ==";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements p445og.RFQ3AA8 {
        public final /* synthetic */ Function1 eszJ2B0a;

        public MY3jR(Function1 function1) {
            this.eszJ2B0a = function1;
        }

        @Override // p445og.RFQ3AA8
        public void onContinueWithOtpClicked() {
            Function1 function1 = this.eszJ2B0a;
            if (function1 != null) {
            }
        }

        @Override // p445og.RFQ3AA8
        public void onFailure(boolean z10, String previousScreen, p475pg.Lx1jI errorType, Bundle metaInfo) {
            Intrinsics.checkNotNullParameter(previousScreen, "previousScreen");
            Intrinsics.checkNotNullParameter(errorType, "errorType");
            Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
            Function1 function1 = this.eszJ2B0a;
            if (function1 != null) {
            }
        }

        @Override // p445og.RFQ3AA8
        public void onSuccess(Bundle metaInfo) {
            Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
            Function1 function1 = this.eszJ2B0a;
            if (function1 != null) {
            }
        }
    }

    public static /* synthetic */ void zDWsfFRp(ECK8f eCK8f, Context context, DeepLinkData deepLinkData, Function1 function1, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            function1 = null;
        }
        eCK8f.eLbhX59K(context, deepLinkData, function1);
    }

    public final boolean aXYSYCVY(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        return StringsKt.equals("login", deepLinkData.getUrlType(), true);
    }

    public final void eLbhX59K(Context context, DeepLinkData data, Function1 function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        Uri mDeepLinkUri = data.getMDeepLinkUri();
        String queryParameter = mDeepLinkUri != null ? mDeepLinkUri.getQueryParameter(oyaOvpOs) : null;
        if (queryParameter == null) {
            queryParameter = "";
        }
        Uri mDeepLinkUri2 = data.getMDeepLinkUri();
        String queryParameter2 = mDeepLinkUri2 != null ? mDeepLinkUri2.getQueryParameter(rtsRj) : null;
        if (queryParameter2 == null) {
            queryParameter2 = "";
        }
        Uri mDeepLinkUri3 = data.getMDeepLinkUri();
        String queryParameter3 = mDeepLinkUri3 != null ? mDeepLinkUri3.getQueryParameter("psp_ids") : null;
        if (queryParameter3 == null) {
            queryParameter3 = "";
        }
        Uri mDeepLinkUri4 = data.getMDeepLinkUri();
        boolean booleanQueryParameter = mDeepLinkUri4 != null ? mDeepLinkUri4.getBooleanQueryParameter("is_force_device_binding", false) : false;
        Uri mDeepLinkUri5 = data.getMDeepLinkUri();
        boolean booleanQueryParameter2 = mDeepLinkUri5 != null ? mDeepLinkUri5.getBooleanQueryParameter("auto_device_binding", false) : false;
        Uri mDeepLinkUri6 = data.getMDeepLinkUri();
        String queryParameter4 = mDeepLinkUri6 != null ? mDeepLinkUri6.getQueryParameter("deb_init_reason") : null;
        if (queryParameter4 == null) {
            queryParameter4 = "";
        }
        Uri mDeepLinkUri7 = data.getMDeepLinkUri();
        String queryParameter5 = mDeepLinkUri7 != null ? mDeepLinkUri7.getQueryParameter("deb_init_sub_reason") : null;
        if (queryParameter5 == null) {
            queryParameter5 = "";
        }
        if (queryParameter.length() == 0) {
            queryParameter = z3luKc;
        }
        if (queryParameter2.length() == 0) {
            queryParameter2 = "deeplink";
        }
        net.one97.paytm.oauth.utils.SFMiYa sFMiYaAXYSYCVY = new net.one97.paytm.oauth.utils.SFMiYa.MY3jR(queryParameter, queryParameter2, "/deb_deeplink", queryParameter3).dUI84(booleanQueryParameter).eszJ2B0a(booleanQueryParameter2).eLbhX59K(queryParameter4).zDWsfFRp(queryParameter5).aXYSYCVY();
        p261ig.N1vNRFSd n1vNRFSdUTIfLNK0 = OauthModule.uTIfLNK0();
        String mDeepLinkUrl = data.getMDeepLinkUrl();
        n1vNRFSdUTIfLNK0.sendGAMultipleLabelEvent(context, "deb_deeplink", "deeplink_clicked", CollectionsKt.arrayListOf(mDeepLinkUrl == null ? "" : mDeepLinkUrl, "", "", "/deb_deeplink", "", queryParameter2 + "_" + queryParameter), null, "/deb_deeplink", "oauth", null);
        net.one97.paytm.oauth.utils.Gyx10a.zPJpxWz(net.one97.paytm.oauth.utils.Gyx10a.eszJ2B0a, (AppCompatActivity) context, sFMiYaAXYSYCVY, new MY3jR(function1), false, 8, null);
    }

    public final String ivfTYNl() {
        return jdF33N;
    }

    public final JmXmcSi osx7Pl0E(Context context, DeepLinkData deepLinkData) {
        String string;
        Boolean boolValueOf;
        String str;
        String str2;
        int i10;
        String str3;
        String queryParameter;
        Boolean boolValueOf2;
        int i11;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        if (deepLinkData.getPushBundle() == null && deepLinkData.getMDeepLinkUri() == null) {
            return new JmXmcSi.MY3jR("Invalid deeplink data");
        }
        Intent intent = null;
        String queryParameter2 = "";
        if (deepLinkData.getMDeepLinkUri() != null) {
            Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
            string = mDeepLinkUri != null ? mDeepLinkUri.getQueryParameter(aXYSYCVY) : null;
            if (mDeepLinkUri != null) {
                mDeepLinkUri.getQueryParameter(bsO5Vo);
            }
        } else {
            Bundle pushBundle = deepLinkData.getPushBundle();
            string = pushBundle != null ? pushBundle.getString(aXYSYCVY, "") : null;
        }
        if (Intrinsics.areEqual(ivfTYNl, string)) {
            intent = new Intent(context, (Class<?>) AJRChangePassword.class);
        } else {
            if (Intrinsics.areEqual(eLbhX59K, string)) {
                p745yi.MY3jR.aXYSYCVY(context, "paytmmp://cst_flow?featuretype=vertical_detail&verticalId=15");
                return JmXmcSi.AAnYcst.eszJ2B0a;
            }
            if (Intrinsics.areEqual(zDWsfFRp, string)) {
                intent = new Intent(context, (Class<?>) ForgotPasswordContainerActivity.class);
            } else {
                if (Intrinsics.areEqual(eTQUrp, string) || Intrinsics.areEqual(nyeBEo, string)) {
                    return JmXmcSi.AAnYcst.eszJ2B0a;
                }
                if (Intrinsics.areEqual(osx7Pl0E, string)) {
                    boolean z10 = context instanceof FragmentActivity;
                    if (z10 && p497q7.Lx1jI.rJZoEBN(context)) {
                        Bundle bundle = new Bundle();
                        bundle.putString("diy_flow_type", net.one97.paytm.oauth.utils.VVpVRy.UPDATE_EMAIL.toString());
                        OauthModule.oyaOvpOs(((FragmentActivity) context).getSupportFragmentManager(), bundle);
                        return JmXmcSi.AAnYcst.eszJ2B0a;
                    }
                    if (z10 && !(context instanceof AJRAuthActivity)) {
                        rjljd6i(context, "UPDATE_EMAIL", "paytmmp://mini-app?aId=cce79c95d1544eca9f20a2ba0f7a27db&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2V9LCJwYXRoIjoiL2g1L2xvZ2luLyMvZW1haWxVcGRhdGUifQ==");
                        return JmXmcSi.AAnYcst.eszJ2B0a;
                    }
                    intent = net.one97.paytm.utils.YcaGN.eszJ2B0a.eLbhX59K(context);
                    Intrinsics.checkNotNull(intent.putExtra("urlToCheck", deepLinkData.getMDeepLinkUrl()));
                } else {
                    int i12 = 0;
                    if (Intrinsics.areEqual(n84TFkA9, string)) {
                        if (p497q7.Lx1jI.ywA25jds(context) && !OAuthPreferenceHelper.eszJ2B0a.f4bPf()) {
                            if ((context instanceof AppCompatActivity) && !(context instanceof AJRAuthActivity)) {
                                OauthModule.n84TFkA9((AppCompatActivity) context, new p445og.N1vNRFSd() { // from class: net.one97.paytm.deeplink.FsJiNjAN
                                }, new p445og.XbU7b() { // from class: net.one97.paytm.deeplink.Kuh1mAB7
                                    @Override // p445og.XbU7b
                                    public final void eszJ2B0a() {
                                        ECK8f.dUI84();
                                    }
                                }, true, false);
                                return JmXmcSi.AAnYcst.eszJ2B0a;
                            }
                            intent = net.one97.paytm.utils.YcaGN.eszJ2B0a.eLbhX59K(context);
                            intent.putExtra("urlToCheck", deepLinkData.getMDeepLinkUrl());
                        }
                    } else {
                        if (Intrinsics.areEqual(zPJpxWz, string)) {
                            Uri mDeepLinkUri2 = deepLinkData.getMDeepLinkUri();
                            if (mDeepLinkUri2 != null) {
                                String queryParameter3 = mDeepLinkUri2.getQueryParameter(mTWLV);
                                i12 = queryParameter3 != null ? Integer.parseInt(queryParameter3) : 0;
                                mDeepLinkUri2.getQueryParameter(rtsRj);
                            }
                            int i13 = i12;
                            if (context instanceof AppCompatActivity) {
                                net.one97.paytm.oauth.utils.HicDZW.n84TFkA9(net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a, (AppCompatActivity) context, i13, null, false, false, false, null, true, 124, null);
                            }
                            return JmXmcSi.AAnYcst.eszJ2B0a;
                        }
                        if (Intrinsics.areEqual(qLLw0g, string)) {
                            Boolean bool = Boolean.FALSE;
                            Uri mDeepLinkUri3 = deepLinkData.getMDeepLinkUri();
                            if (mDeepLinkUri3 != null) {
                                String queryParameter4 = mDeepLinkUri3.getQueryParameter(mTWLV);
                                int i14 = queryParameter4 != null ? Integer.parseInt(queryParameter4) : 0;
                                queryParameter2 = mDeepLinkUri3.getQueryParameter(rtsRj);
                                boolValueOf2 = Boolean.valueOf(mDeepLinkUri3.getBooleanQueryParameter(jAM6dcNA, false));
                                i11 = i14;
                            } else {
                                boolValueOf2 = bool;
                                i11 = 0;
                            }
                            String str4 = queryParameter2;
                            if (context instanceof Activity) {
                                net.one97.paytm.oauth.utils.HicDZW.rtsRj(net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a, (Activity) context, i11, "confirm", false, false, null, true, null, null, null, null, str4, boolValueOf2, null, 10168, null);
                            }
                            return JmXmcSi.AAnYcst.eszJ2B0a;
                        }
                        if (Intrinsics.areEqual(q1ORKN, string)) {
                            Uri mDeepLinkUri4 = deepLinkData.getMDeepLinkUri();
                            if (mDeepLinkUri4 != null) {
                                String queryParameter5 = mDeepLinkUri4.getQueryParameter(mTWLV);
                                i12 = queryParameter5 != null ? Integer.parseInt(queryParameter5) : 0;
                                mDeepLinkUri4.getQueryParameter(rtsRj);
                            }
                            int i15 = i12;
                            if (context instanceof Activity) {
                                net.one97.paytm.oauth.utils.HicDZW.rtsRj(net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a, (Activity) context, i15, "activate", false, false, null, true, context.getString(R.string.enable_paytm_security_shield), null, null, null, null, null, null, 16184, null);
                            }
                            return JmXmcSi.AAnYcst.eszJ2B0a;
                        }
                        if (Intrinsics.areEqual(uYRSwDm, string)) {
                            Uri mDeepLinkUri5 = deepLinkData.getMDeepLinkUri();
                            if (mDeepLinkUri5 != null) {
                                String queryParameter6 = mDeepLinkUri5.getQueryParameter(mTWLV);
                                i12 = queryParameter6 != null ? Integer.parseInt(queryParameter6) : 0;
                                mDeepLinkUri5.getQueryParameter(rtsRj);
                            }
                            int i16 = i12;
                            if (context instanceof Activity) {
                                net.one97.paytm.oauth.utils.HicDZW.rtsRj(net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a, (Activity) context, i16, CJRConstants.KEY_ACTION_SET, false, false, null, false, null, null, null, null, null, null, null, 16376, null);
                            }
                            return JmXmcSi.AAnYcst.eszJ2B0a;
                        }
                        if (Intrinsics.areEqual(yxejkub, string)) {
                            if (context instanceof Activity) {
                                net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a.qLLw0g((Activity) context);
                            }
                            return JmXmcSi.AAnYcst.eszJ2B0a;
                        }
                        if (Intrinsics.areEqual(uTIfLNK0, string)) {
                            Uri mDeepLinkUri6 = deepLinkData.getMDeepLinkUri();
                            if (mDeepLinkUri6 != null && (queryParameter = mDeepLinkUri6.getQueryParameter(mTWLV)) != null) {
                                i12 = Integer.parseInt(queryParameter);
                            }
                            int i17 = i12;
                            if (context instanceof Activity) {
                                net.one97.paytm.oauth.utils.HicDZW.fk0tr(net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a, (Activity) context, i17, context.getString(R.string.disable_paytm_security_shield), null, false, null, null, null, null, null, 1008, null);
                            }
                            return JmXmcSi.AAnYcst.eszJ2B0a;
                        }
                        if (Intrinsics.areEqual(rjljd6i, string)) {
                            if (context instanceof Activity) {
                                OauthModule.uTIfLNK0().signOutAndLogin((Activity) context, true, OAuthUtils.GU39Hcg.DEFAULT);
                            }
                            return JmXmcSi.AAnYcst.eszJ2B0a;
                        }
                        if (Intrinsics.areEqual(wtGiK9b, string)) {
                            if ((context instanceof FragmentActivity) && !(context instanceof AJRAuthActivity)) {
                                Bundle bundle2 = new Bundle();
                                bundle2.putBoolean("isBotFlow", true);
                                OauthModule.bsO5Vo((AppCompatActivity) context, bundle2);
                                return JmXmcSi.AAnYcst.eszJ2B0a;
                            }
                            intent = net.one97.paytm.utils.YcaGN.eszJ2B0a.eLbhX59K(context);
                            Intrinsics.checkNotNull(intent.putExtra("urlToCheck", deepLinkData.getMDeepLinkUrl()));
                        } else {
                            if (Intrinsics.areEqual(gA0EO, string)) {
                                Boolean bool2 = Boolean.FALSE;
                                Uri mDeepLinkUri7 = deepLinkData.getMDeepLinkUri();
                                if (mDeepLinkUri7 != null) {
                                    String queryParameter7 = mDeepLinkUri7.getQueryParameter(mTWLV);
                                    int i18 = queryParameter7 != null ? Integer.parseInt(queryParameter7) : 0;
                                    String queryParameter8 = mDeepLinkUri7.getQueryParameter(sMxPLer);
                                    if (queryParameter8 == null) {
                                        queryParameter8 = "";
                                    }
                                    String queryParameter9 = mDeepLinkUri7.getQueryParameter(rtsRj);
                                    queryParameter2 = queryParameter9 != null ? queryParameter9 : "";
                                    String queryParameter10 = mDeepLinkUri7.getQueryParameter(rJCQt16);
                                    boolValueOf = Boolean.valueOf(mDeepLinkUri7.getBooleanQueryParameter(jAM6dcNA, false));
                                    i10 = i18;
                                    str2 = queryParameter8;
                                    str3 = queryParameter2;
                                    str = queryParameter10;
                                } else {
                                    boolValueOf = bool2;
                                    str = null;
                                    str2 = "";
                                    i10 = 0;
                                    str3 = str2;
                                }
                                if (context instanceof Activity) {
                                    net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a.bzHsCEa((Activity) context, i10, str2, str3, boolValueOf, str);
                                }
                                return JmXmcSi.AAnYcst.eszJ2B0a;
                            }
                            if (Intrinsics.areEqual(jdF33N, string)) {
                                zDWsfFRp(this, context, deepLinkData, null, 4, null);
                                return JmXmcSi.AAnYcst.eszJ2B0a;
                            }
                            if (Intrinsics.areEqual(fk0tr, string)) {
                                p261ig.RFQ3AA8.eszJ2B0a.eLbhX59K();
                            } else if (!OAuthUtils.fk0tr()) {
                                intent = new Intent(context, (Class<?>) AJRAuthActivity.class);
                                intent.addFlags(67108864);
                                intent.addFlags(268435456);
                                intent.putExtra(p497q7.SFMiYa.OAUTH_EXTRA_SHOW_FULL_SCREEN, true);
                            }
                        }
                    }
                }
            }
        }
        if (oZ7qYn(deepLinkData) && intent == null) {
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (intent == null) {
            return new JmXmcSi.MY3jR("Deeplink didn't match any screen");
        }
        if (deepLinkData.getPushBundle() != null) {
            intent.addFlags(67108864);
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
        return (string == null || string.length() == 0) ? new JmXmcSi.MY3jR("Deeplink didn't match any screen") : JmXmcSi.AAnYcst.eszJ2B0a;
    }

    public final void rjljd6i(Context context, String str, String str2) {
        OauthModule.uTIfLNK0().invokeCustomFlow(context, OAuthUtils.mTWLV(str, str2));
    }

    public final boolean oZ7qYn(DeepLinkData deepLinkData) {
        String mDeepLinkUrl;
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        String string = null;
        if (StringsKt.equals("login", deepLinkData.getUrlType(), true)) {
            if (deepLinkData.getMDeepLinkUri() != null) {
                Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
                if (mDeepLinkUri != null) {
                    string = mDeepLinkUri.getQueryParameter(aXYSYCVY);
                }
            } else {
                Bundle pushBundle = deepLinkData.getPushBundle();
                if (pushBundle != null) {
                    string = pushBundle.getString(aXYSYCVY, "");
                }
            }
            return Intrinsics.areEqual(ivfTYNl, string) || Intrinsics.areEqual(osx7Pl0E, string) || Intrinsics.areEqual(eTQUrp, string) || Intrinsics.areEqual(wtGiK9b, string) || Intrinsics.areEqual(jdF33N, string) || Intrinsics.areEqual(dUI84, string) || Intrinsics.areEqual(oZ7qYn, string) || Intrinsics.areEqual(fk0tr, string);
        }
        if (StringsKt.startsWith$default(String.valueOf(deepLinkData.getMDeepLinkUri()), "paytmmp://mini-app?", false, 2, (Object) null)) {
            Bundle mBundle = deepLinkData.getMBundle();
            boolean z10 = mBundle != null ? mBundle.getBoolean(meAnPBps.VYlaWCRb, true) : true;
            String strOZ7qYn = PaytmPhoenixCommonUtil.eszJ2B0a.oZ7qYn(deepLinkData.getMDeepLinkUri());
            boolean zEquals = strOZ7qYn != null ? strOZ7qYn.equals("86b957da98ca491aa8ca8a49fcfdfdcf") : false;
            if ((p480pl.MY3jR.zPJpxWz() || (mDeepLinkUrl = deepLinkData.getMDeepLinkUrl()) == null || !StringsKt.contains$default((CharSequence) mDeepLinkUrl, (CharSequence) egsKh, false, 2, (Object) null) || !zEquals) && zEquals && z10) {
                return true;
            }
        }
        return false;
    }

    public static final void dUI84() {
    }
}
