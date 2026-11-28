package p261ig;

import android.text.TextUtils;
import net.one97.paytm.oauth.OauthModule;
import p323kg.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class LNd998w {
    public static LNd998w eszJ2B0a;

    public static LNd998w bsO5Vo() {
        if (eszJ2B0a == null) {
            eszJ2B0a = new LNd998w();
        }
        return eszJ2B0a;
    }

    public boolean aB0u11() {
        return ivfTYNl("oauthSkipAppLockOnAppLaunch", true);
    }

    public String aNB31q() {
        return rE2D9ww("oauthLocationPermissionVersion");
    }

    public String aXYSYCVY() {
        return rE2D9ww("oauthEnableAppLockPopup");
    }

    public String ajI4U() {
        return rE2D9ww("oauthSaveTNCConsentUrl");
    }

    public String akPTh9t() {
        return rE2D9ww("OAH5_FLS_URL");
    }

    public String asrpyB() {
        return rE2D9ww("signUpStoreFrontUrl");
    }

    public String ax4dV() {
        return rE2D9ww("signUpPopUpIntervals");
    }

    public String bJd1xA() {
        return rE2D9ww("OauthUserValidateOTPSV1");
    }

    public boolean bYzRfh() {
        return ivfTYNl("oAuthNativeLoginLoadHealthLogEn", true);
    }

    public String baBvqf() {
        return rE2D9ww("oauthLoginNeedHelpDeeplink");
    }

    public String bzHsCEa() {
        return rE2D9ww("oauthauthorizeinitSv1");
    }

    public int c1pvtY() {
        return sMxPLer("oauthIntegrityApiRetryCount", 2);
    }

    public int cNOKsX() {
        return sMxPLer("oauthSIMMismatchV2userTimeout", 60000);
    }

    public boolean cSo0B() {
        return ivfTYNl("upi_device_binding_ssid_flow", false);
    }

    public int ceTXybVl() {
        return sMxPLer("nthAppLaunch", 0);
    }

    public String cn2fu() {
        return rE2D9ww("privacyPolicyUrl");
    }

    public int d3penA() {
        return sMxPLer("nthAppLogin", 0);
    }

    public boolean dSqtT() {
        return ivfTYNl("oauthVerifyLockOnAppLaunch", true);
    }

    public String dUI84() {
        return rE2D9ww("oauthCheckDeviceIntegrityStatus");
    }

    public String dhljW() {
        return rE2D9ww("OAUTH_INTERNATIONAL_SUPPORT");
    }

    public boolean e0iijGfH() {
        return ivfTYNl("oauthOtpManualEntryEnabled", true);
    }

    public boolean e13FQ6() {
        return ivfTYNl("oauthSaveTNCConsent", true);
    }

    public Boolean eImdmIyv() {
        return Boolean.valueOf(ivfTYNl("oauthIntegrityBlockMandatory", false));
    }

    public int eLbhX59K() {
        return sMxPLer("appLockBgThresholdTimeInSecs", 180);
    }

    public boolean eS7gMnr() {
        return ivfTYNl("oauthSetAppLockLogin", true);
    }

    public boolean eTQUrp() {
        return ivfTYNl("oauthUpdateSubscriptionIdOnLogin", false);
    }

    public boolean egsKh() {
        return ivfTYNl("oauthMigrateToUserSV1http3Url", false);
    }

    public boolean elpzZmY() {
        return ivfTYNl("oauthEnableAppLockThirdParty", false);
    }

    public String eszJ2B0a() {
        return rE2D9ww("oauthH5LoginPageVersion");
    }

    public int f4bPf() {
        return sMxPLer("securityDialogDailyLimit", 0);
    }

    public boolean fDw2PHn() {
        return ivfTYNl("oAHideSkipBtn", true);
    }

    public String fIz14cTt() {
        return rE2D9ww("oauthLocationRollOutSet");
    }

    public boolean fJF5ikJ() {
        return ivfTYNl("oauthEnableOtpReadViaPermission", true);
    }

    public boolean fk0tr() {
        return ivfTYNl("isSecurityShieldOptionalForNthLogin", true);
    }

    public boolean g6RGH0() {
        return ivfTYNl("oauthEnableMinKycOnboardingSignUp", true);
    }

    public boolean gA0EO() {
        return ivfTYNl("isSecurityShieldOptionalForNthAppLaunch", true);
    }

    public String gGesuy64() {
        return rE2D9ww("oauthTestClientAuthorization");
    }

    public String gOqrBax() {
        return rE2D9ww("oauthNativeLandingLayoutUrl");
    }

    public int gbFHS2() {
        int iSMxPLer = sMxPLer("authOtpTimer", 20);
        if (iSMxPLer == 0) {
            return 20;
        }
        return iSMxPLer;
    }

    public String h50zL1N() {
        return rE2D9ww("OauthValidateOTPV4SV1");
    }

    public boolean hFmLjv() {
        return ivfTYNl("oauthEnableAppLock", true);
    }

    public String hOK23P5() {
        return rE2D9ww("oauthNativeCountryPickerLayoutUrl");
    }

    public String htsFy() {
        return rE2D9ww("OAH5_WARMUP_URL");
    }

    public boolean iQJlO() {
        return ivfTYNl("showMobilePrefillHint", true);
    }

    public String iQPti() {
        return rE2D9ww("oauthSendOtpV3");
    }

    public boolean iqeJCB() {
        return ivfTYNl("oauthEnableUpiOnboarding", true);
    }

    public final boolean ivfTYNl(String str, boolean z10) {
        try {
            return OauthModule.uTIfLNK0().getBooleanFromGTM(str, z10);
        } catch (Exception e10) {
            e10.getMessage();
            return z10;
        }
    }

    public boolean ixFdeR() {
        return ivfTYNl("oauthHideSkipButton", true);
    }

    public String jAM6dcNA() {
        return rE2D9ww("forgetpasswordSv1");
    }

    public String jNLC3lHE() {
        return rE2D9ww("oauthV2authorizeSv1");
    }

    public boolean jQ1un5PA() {
        return ivfTYNl("oauthChangePermissionOrder", false);
    }

    public String jdF33N() {
        return rE2D9ww("oauthH5Wallet2FAVersion");
    }

    public String jwHWK() {
        return rE2D9ww("oauthThirdPartyPaymentActivityList");
    }

    public int k1RnCK1W() {
        String strRE2D9ww = rE2D9ww("simChangePopUpCount");
        if (TextUtils.isEmpty(strRE2D9ww)) {
            return 1;
        }
        return Integer.parseInt(strRE2D9ww);
    }

    public boolean k3b39g5() {
        return ivfTYNl("readMoreLinkVisible", true);
    }

    public boolean k85yoboL() {
        return ivfTYNl("oaDebSentCreator", false);
    }

    public String kOOHmYh() {
        return rE2D9ww("OAH5_DEB_URL");
    }

    public boolean kuaYnerb() {
        return ivfTYNl("oauthShowPermissionConsentDialog", false);
    }

    public boolean leZeY() {
        return ivfTYNl("oauthUpsConsentVisible", true);
    }

    public String m7KrVcu() {
        return rE2D9ww("logoutIfRequired");
    }

    public Boolean mK94T() {
        return Boolean.valueOf(ivfTYNl("oauthIsLogoutUserOnIntegrityBreak", false));
    }

    public boolean mTWLV() {
        return ivfTYNl("enableSimChangePopUp", false);
    }

    public String myMyVU() {
        return rE2D9ww("oauthTrustLoginV2Sv1");
    }

    public String n84TFkA9() {
        return rE2D9ww("oauthH5PhoneUpdateFlowDeeplink");
    }

    public boolean nCkWf() {
        return ivfTYNl("oauthLoginShowCardTitle", true);
    }

    public int nZaGFW() {
        return sMxPLer("oauthStatusApiTimeout", 10);
    }

    public String nyeBEo() {
        return rE2D9ww("oauthH5RefreshTokenVersion");
    }

    public String o2Yc6s8() {
        return rE2D9ww("oauthTrustLoginSv1");
    }

    public String oFBLnx7() {
        return rE2D9ww("oauthNativeLandingMinVersion");
    }

    public String oG3PNj() {
        return rE2D9ww("termsAndConditionsUrl");
    }

    public boolean oZ7qYn() {
        return ivfTYNl("oauthComsTermsConditions", true);
    }

    public String oZuW0() {
        return rE2D9ww("oauthV2UserSv1");
    }

    public String oqgjooY() {
        return rE2D9ww("OAH5_RT_URL");
    }

    public String osx7Pl0E() {
        return rE2D9ww("changePasswordV2Sv1");
    }

    public boolean owktvLvb() {
        return ivfTYNl("oauthVerifyLockOnLogin", true);
    }

    public String oyaOvpOs() {
        return rE2D9ww("oauthH5LoginUrl");
    }

    public boolean pCNha() {
        return ivfTYNl("oauthSetAppLockSignUp", true);
    }

    public String pGHyP() {
        return rE2D9ww("userPassword");
    }

    public String pIeOLUO0() {
        return rE2D9ww("simChangePopUpIntervals");
    }

    public String pXVfQS() {
        return rE2D9ww("oauthLoginChangeLangDeeplink");
    }

    public boolean pe41HzYS() {
        return ivfTYNl("oauthTncCreditConsentVisible", true);
    }

    public String pfHToxF() {
        return rE2D9ww("requestor_client_permission_url");
    }

    public boolean pjLCAo() {
        return ivfTYNl("OAUTH_H5_REFERRAL_CODE_CONFIG", true);
    }

    public int pv6OM() {
        return sMxPLer("oauthSkipAppLockTextCount", 10);
    }

    public String pwNLHN6() {
        return rE2D9ww("oauthTokenV3");
    }

    public String q1ORKN() {
        return rE2D9ww("oauthdevicebindingConfirmSv1");
    }

    public String qCP0O() {
        return rE2D9ww("OauthResendOTPSV1");
    }

    public String qLLw0g() {
        return rE2D9ww("oauthDebSenderIdAutoReadOtp");
    }

    public String qTUhfZ() {
        return rE2D9ww("oauthCallV2UserForDebErrorsVersion");
    }

    public Boolean r1Qlf() {
        return Boolean.valueOf(ivfTYNl("oauthSendSilentDebEvents", true));
    }

    public String r5PETn() {
        return rE2D9ww("oauthTokenSv1");
    }

    public int rCZ0V() {
        return sMxPLer("oauthSetAppLockInterval", 90);
    }

    public String rD35B() {
        return rE2D9ww("oauthV2UserSv1ForHttp3");
    }

    public final String rE2D9ww(String str) {
        String stringFromGTM;
        try {
            stringFromGTM = OauthModule.uTIfLNK0().getStringFromGTM(str);
        } catch (Exception e10) {
            e10.getMessage();
            stringFromGTM = null;
        }
        return (stringFromGTM == null || stringFromGTM.trim().isEmpty()) ? MY3jR.eszJ2B0a.ivfTYNl(str, OauthModule.q1ORKN().bsO5Vo()) : stringFromGTM;
    }

    public String rJCQt16() {
        return rE2D9ww("encryptedTokenUrl");
    }

    public boolean rjljd6i() {
        return ivfTYNl("oauthComsUserConsent", true);
    }

    public String rrOpSI() {
        return rE2D9ww("oauthNativeCountryPickerDataUrl");
    }

    public String rtsRj() {
        return rE2D9ww("key_forgot_password_ivr");
    }

    public boolean rxiMtKDl() {
        return ivfTYNl("oaBioAppLock", true);
    }

    public final int sMxPLer(String str, int i10) {
        int intFromGTM;
        try {
            intFromGTM = OauthModule.uTIfLNK0().getIntFromGTM(str, i10);
        } catch (Exception e10) {
            e10.getMessage();
            intFromGTM = 0;
        }
        return intFromGTM == 0 ? MY3jR.eszJ2B0a.zDWsfFRp(str, i10) : intFromGTM;
    }

    public String sVizei() {
        return rE2D9ww("logout_all_devices_sso");
    }

    public int sgCXktTD() {
        return sMxPLer("oauthSkipAppLockSeconds", 30);
    }

    public int sgXstV() {
        return sMxPLer("oauthLaunchSetDeviceLockInterval", 14);
    }

    public String supclA() {
        return rE2D9ww("oauthPhoneNumberHintApiUpdate");
    }

    public boolean sxIF4R1() {
        return ivfTYNl("oauthHideProceedAnywayCta", false);
    }

    public boolean tF6en9aP() {
        return ivfTYNl("oauthUpsConsentChecked", true);
    }

    public boolean tLvuDX9() {
        return ivfTYNl("oauthSIMMismatchV2userLoader", true);
    }

    public String tV9jQB5() {
        return rE2D9ww("oauthH5DeviceBindingOtpVersion");
    }

    public boolean u4hrVG5i() {
        return ivfTYNl("oauthSkipAppLockForThirdParty", true);
    }

    public String uTIfLNK0() {
        return rE2D9ww("oauthDeviceBindingStatusV2Sv1");
    }

    public String uYRSwDm() {
        return rE2D9ww("deviceBindingVersionName");
    }

    public String wZvYQ() {
        return rE2D9ww("OAH5_BLS_URL");
    }

    public String wtGiK9b() {
        return rE2D9ww("oauthH5SessionLoginVersion");
    }

    public boolean wzitIAJ8() {
        return ivfTYNl("oauthEnableMinKycOnboarding", true);
    }

    public String xAepMXB() {
        return rE2D9ww("oauthCountryList");
    }

    public boolean xtDvlagA() {
        return ivfTYNl("oauthCheckboxPassword", true);
    }

    public boolean yRR2N() {
        return ivfTYNl("oauthEnableUpiOnboardingSignUp", true);
    }

    public String yRhi0ouT() {
        return rE2D9ww("OauthsendOTPUserEmailV4SV1");
    }

    public int ydGaB1bU() {
        return sMxPLer("oauthlaunchSetLockInterval", 7);
    }

    public boolean yeAakhkZ() {
        return ivfTYNl("oauthInitiateDebForSimMismatch", true);
    }

    public String yiLiUsMh() {
        return rE2D9ww("oauthNativeLandingDataUrl");
    }

    public boolean yxejkub() {
        return ivfTYNl("oauthEnableAppLockDataTracking", true);
    }

    public boolean z3luKc() {
        return ivfTYNl("oauthIsSecurityShieldDisableSettingsActive", false);
    }

    public String zDWsfFRp() {
        return rE2D9ww("oauthAppLockSkipList");
    }

    public String zPJpxWz() {
        return rE2D9ww("creditPullTncUrl");
    }

    public Boolean zgyCN88q() {
        return Boolean.valueOf(ivfTYNl("oauthIntegrityAlertForApiError", false));
    }

    public String zlPyDfl() {
        return rE2D9ww("oauthLoginReferralDeeplink");
    }
}
