package net.one97.paytm.oauth.utils.helper;

import com.paytm.network.utils.ErrorUtility;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.oauth.OauthModule;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class N1vNRFSd {
    public static D7.AAnYcst aXYSYCVY;
    public static D7.RFQ3AA8 eLbhX59K;
    public static D7.AAnYcst osx7Pl0E;
    public static boolean q1ORKN;
    public static D7.AAnYcst qLLw0g;
    public static boolean uTIfLNK0;
    public static D7.AAnYcst uYRSwDm;
    public static boolean zPJpxWz;
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();
    public static final String zDWsfFRp = "PaytmTraceHelper";
    public static ArrayList ivfTYNl = new ArrayList();
    public static String dUI84 = "";
    public static String oZ7qYn = "";
    public static String rjljd6i = "";
    public static final int yxejkub = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static final AAnYcst eszJ2B0a = new AAnYcst();
        public static final String aXYSYCVY = "ProceedClick_to_HomePageLanding";
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class LNd998w {
        public static final LNd998w eszJ2B0a = new LNd998w();
        public static final String aXYSYCVY = "setParentTraceWithPushPop";
        public static final String eLbhX59K = "initialiseSubTrace";
        public static final String zDWsfFRp = "setAttribute";
        public static final String ivfTYNl = "startParentTrace";
        public static final String osx7Pl0E = "stopParentTrace";
        public static final String dUI84 = "cancelParentTrace";
        public static final String oZ7qYn = "stopLastSubTrace";
        public static final String rjljd6i = "popSubTrace";
        public static final String zPJpxWz = "popLastSubTrace";
        public static final String qLLw0g = "pushSubTraces";
        public static final String q1ORKN = "updateSubTraces";
        public static final String uTIfLNK0 = "updateLastSubTraceName";
        public static final String uYRSwDm = "deleteOtpRetrieverTrace";
        public static final String yxejkub = "updateLastToLastSubTraceEndTime";
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final MY3jR eszJ2B0a = new MY3jR();
        public static final String aXYSYCVY = "isSignup";
        public static final String eLbhX59K = "create_a_new_account";
        public static final String zDWsfFRp = "is_claim_v2_enabled";
        public static final String ivfTYNl = "login_to_existing_account";
        public static final String osx7Pl0E = "cst_flow_invoked";
        public static final String dUI84 = "is_simple_login";
        public static final String oZ7qYn = "is_no_claim_method";
        public static final String rjljd6i = "claim_verify_method_selected";
        public static final String zPJpxWz = "is_account_blocked";
        public static final String qLLw0g = "api_error_message";
        public static final String q1ORKN = "is_otp_auto_read";
        public static final String uTIfLNK0 = "resend_otp_method";
        public static final String uYRSwDm = "sms_sent_on_vmn_number";
        public static final String yxejkub = "login_number";
        public static final String mTWLV = "is_vertical_login";
        public static final String rJCQt16 = "is_retry_attempt";
        public static final String jAM6dcNA = "session_expired";
        public static final String rtsRj = "sms_sent_count";
        public static final String oyaOvpOs = "is_device_binding_2fa";
        public static final String n84TFkA9 = "error_message";
        public static final String bsO5Vo = "is_sms_delivered_checked";
        public static final String sMxPLer = "api_recommended_flow_change";
        public static final String c1pvtY = "login_to_different_account";
        public static final String eImdmIyv = "is_limit_exceeded";
    }

    /* JADX INFO: renamed from: net.one97.paytm.oauth.utils.helper.N1vNRFSd$N1vNRFSd, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1716N1vNRFSd {
        public static final C1716N1vNRFSd eszJ2B0a = new C1716N1vNRFSd();
        public static final String aXYSYCVY = "FullscreenProceedClick_to_SMSsending";
        public static final String eLbhX59K = "SessionProceedClick_to_SMSsending";
        public static final String zDWsfFRp = "FullscreenProceedClick_to_InitApiCall";
        public static final String ivfTYNl = "SessionProceedClick_to_InitApiCall";
        public static final String osx7Pl0E = "FullscreenProceedClick_to_SelectSimCard";
        public static final String dUI84 = "SessionProceedClick_to_SelectSimCard";
        public static final String oZ7qYn = "FullscreenProceedClick_to_DualSimMismatchScreen";
        public static final String rjljd6i = "SessionProceedClick_to_DualSimMismatchScreen";
        public static final String zPJpxWz = "DeviceBindingExist_to_HomeLanding";
        public static final String qLLw0g = "SMSsending_to_SMSdelivered";
        public static final String q1ORKN = "SMSsending_to_SMSSendingFailed";
        public static final String uTIfLNK0 = "SMSdelivered_to_SMSverification";
        public static final String uYRSwDm = "SMSdelivered_to_Top6SmsCheck";
        public static final String yxejkub = "Top6SmsCheck_to_SmsVerification";
        public static final String mTWLV = "Top6SmsCheck_to_GenericSimMismatch";
        public static final String rJCQt16 = "Top6SmsCheck_to_DualSimMismatch";
        public static final String jAM6dcNA = "Top6SmsCheck_to_SMSverificationFailed";
        public static final String rtsRj = "SMSverificationSuccessful_to_AutoReadOtpSentFor2FA";
        public static final String oyaOvpOs = "SMSverificationSuccessful_to_DebFallbackAutoReadOtp";
        public static final String n84TFkA9 = "AutoReadOtpSentFor2FA_to_HomeLanding";
        public static final String bsO5Vo = "SMSverificationSuccessful_to_Homelanding";
        public static final String sMxPLer = "RetryWithSmsClicked_to_SmsSending";
        public static final String c1pvtY = "ContinueWithOtp_to_OtpSent";
        public static final String eImdmIyv = "Final";
        public static final String mK94T = "FullscreenProceedClick_to_PasswordScreen";
        public static final String eTQUrp = "SessionProceedClick_to_PasswordScreen";
        public static final String nyeBEo = "PasswordScreen_to_OtpScreen";
        public static final String wtGiK9b = "OTPVerificationSuccess_to_Homelanding";
        public static final String jdF33N = "OTPread_to_OTPVerificationSuccess";
        public static final String gA0EO = "OTPConfirmClicked_to_OTPVerificationSuccess";
        public static final String fk0tr = "OTPRead_to_OTPVerificationFailed";
        public static final String z3luKc = "OTPConfirmClicked_to_OTPVerificationFailed";
        public static final String egsKh = "LogoutClicked_to_LoginScreenLanding";
        public static final String ceTXybVl = "FullscreenProceedClick_to_H5ScreenInvoked";
        public static final String d3penA = "FullscreenProceedClick_to_FullscreenOtpScreen";
        public static final String f4bPf = "SessionProceedClick_to_SessionOtpScreen";
        public static final String myMyVU = "VerifyPasswordScreen_to_Homelanding";
        public static final String sgXstV = "LogoutClicked_to_AppLockVerification";
        public static final String ydGaB1bU = "ResendOtp_to_OtpReceived";
        public static final String aNB31q = "OtpRetrieverStarted_to_ResendClicked";
        public static final String fIz14cTt = "H5ScreenInvoked_to_H5ScreenLoaded";
        public static final String sVizei = "NativeScreenInvoked_to_NativeScreenLoaded";
        public static final String m7KrVcu = "SelectSimCard_to_DontHaveSimAccess";
        public static final String rrOpSI = "SelectSimCard_to_SmsSendingScreen";
        public static final String hOK23P5 = "SelectSimCard_to_InitApiFailed";
        public static final String yiLiUsMh = "TryWithNextSim_to_SendingSmsScreen";
        public static final String gOqrBax = "RetryTryWithSameSim_to_SendingSmsScreen";
        public static final String bzHsCEa = "DualSimMismatchProceed_to_InitApiFailed";
        public static final String jNLC3lHE = "OtpRetrieverStarted_to_OtpRead";
        public static final String kOOHmYh = "OtpRetrieverStarted_to_OtpReadTimeOut";
        public static final String wZvYQ = "SmsVerification_to_VerificationPopupClosed";
        public static final String akPTh9t = "CreateANewAccountClicked_to_HomePageLanding";
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
        public static final String aXYSYCVY = "login";
        public static final String eLbhX59K = SFMiYa.OAUTH_LOGOUT;
        public static String zDWsfFRp = SFMiYa.SIMPLE_LOGIN;
        public static final String ivfTYNl = "login_with_otp";
        public static final String osx7Pl0E = "normal_logout";
        public static final String dUI84 = "soft_logout";
        public static final String oZ7qYn = "logout_all_devices";
        public static final int rjljd6i = 8;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b {
        public static final XbU7b eszJ2B0a = new XbU7b();
        public static final String aXYSYCVY = "1";
        public static final String eLbhX59K = "2";
        public static final String zDWsfFRp = "3";
        public static final String ivfTYNl = "5";
        public static final String osx7Pl0E = "6";
        public static final String dUI84 = "8";
        public static final String oZ7qYn = "7";
        public static final String rjljd6i = "9";
        public static final String zPJpxWz = "10";
    }

    public static final void bsO5Vo(String str, String str2, String str3, String str4) {
        D7.AAnYcst aAnYcst;
        HashMap<String, String> map;
        if (str3 != null && str3.length() != 0) {
            rjljd6i = str3;
        }
        if (str2 != null && str2.length() != 0) {
            dUI84 = str2;
        }
        if (str != null && str.length() != 0) {
            oZ7qYn = str;
            D7.RFQ3AA8 rfq3aa8 = eLbhX59K;
            if (rfq3aa8 != null) {
                rfq3aa8.aXYSYCVY("group_name", str);
            }
        }
        if (ivfTYNl.size() > 1) {
            int size = ivfTYNl.size() - 1;
            if (size >= 0) {
                int i10 = 0;
                while (true) {
                    Object obj = ivfTYNl.get(i10);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    D7.AAnYcst aAnYcst2 = (D7.AAnYcst) obj;
                    String traceSessionId = aAnYcst2.getTraceSessionId();
                    String str5 = dUI84;
                    if (str5 == null) {
                        str5 = "";
                    }
                    if (!StringsKt.equals$default(traceSessionId, str5, false, 2, null)) {
                        D7.AAnYcst aAnYcst3 = new D7.AAnYcst(oZ7qYn, dUI84, rjljd6i, (str4 == null || str4.length() == 0 || i10 != ivfTYNl.size() - 1) ? aAnYcst2.getTraceName() : str4);
                        aAnYcst3.setTraceStartTime(aAnYcst2.getTraceStartTime());
                        aAnYcst3.setTraceTime(aAnYcst2.getTraceTime());
                        aAnYcst3.setTraceEndTime(aAnYcst2.getTraceEndTime());
                        for (Map.Entry<String, String> entry : aAnYcst2.getTraceDynamicAttributes().entrySet()) {
                            String key = entry.getKey();
                            String value = entry.getValue();
                            D7.AAnYcst aAnYcst4 = aXYSYCVY;
                            if (aAnYcst4 != null) {
                                aAnYcst4.putAttribute(key, value);
                            }
                        }
                        if (ivfTYNl.size() > i10) {
                            ivfTYNl.set(i10, aAnYcst3);
                        }
                        if (i10 == ivfTYNl.size() - 1) {
                            osx7Pl0E = aAnYcst3;
                        }
                    }
                    if (i10 == size) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
        } else if (ivfTYNl.size() == 1) {
            String str6 = oZ7qYn;
            String str7 = dUI84;
            String str8 = rjljd6i;
            if ((str4 == null || str4.length() == 0) && ((aAnYcst = osx7Pl0E) == null || (str4 = aAnYcst.getTraceName()) == null)) {
                str4 = "";
            }
            D7.AAnYcst aAnYcst5 = new D7.AAnYcst(str6, str7, str8, str4);
            D7.AAnYcst aAnYcst6 = osx7Pl0E;
            aAnYcst5.setTraceStartTime(aAnYcst6 != null ? aAnYcst6.getTraceStartTime() : 0L);
            D7.AAnYcst aAnYcst7 = osx7Pl0E;
            aAnYcst5.setTraceTime(aAnYcst7 != null ? aAnYcst7.getTraceTime() : 0L);
            D7.AAnYcst aAnYcst8 = osx7Pl0E;
            aAnYcst5.setTraceEndTime(aAnYcst8 != null ? aAnYcst8.getTraceEndTime() : 0L);
            TypeIntrinsics.asMutableCollection(ivfTYNl).remove(osx7Pl0E);
            ivfTYNl.add(aAnYcst5);
            osx7Pl0E = aAnYcst5;
        }
        D7.AAnYcst aAnYcst9 = new D7.AAnYcst(oZ7qYn, dUI84, rjljd6i, C1716N1vNRFSd.eImdmIyv);
        D7.AAnYcst aAnYcst10 = aXYSYCVY;
        aAnYcst9.setTraceStartTime(aAnYcst10 != null ? aAnYcst10.getTraceStartTime() : 0L);
        D7.AAnYcst aAnYcst11 = aXYSYCVY;
        if (aAnYcst11 == null || (map = aAnYcst11.getTraceDynamicAttributes()) == null) {
            map = new HashMap<>();
        }
        for (Map.Entry<String, String> entry2 : map.entrySet()) {
            aAnYcst9.putAttribute(entry2.getKey(), entry2.getValue());
        }
        aXYSYCVY = aAnYcst9;
    }

    public static /* synthetic */ void dUI84(D7.AAnYcst aAnYcst, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aAnYcst = null;
        }
        if ((i10 & 2) != 0) {
            str = "";
        }
        osx7Pl0E(aAnYcst, str);
    }

    public static final void eLbhX59K() {
        D7.AAnYcst aAnYcst;
        D7.AAnYcst aAnYcst2;
        String traceName;
        String traceName2;
        String traceName3;
        D7.AAnYcst aAnYcst3 = uYRSwDm;
        if (aAnYcst3 != null) {
            aAnYcst3.getTraceName();
        }
        D7.AAnYcst aAnYcst4 = osx7Pl0E;
        if (aAnYcst4 != null) {
            aAnYcst4.getTraceName();
        }
        D7.AAnYcst aAnYcst5 = uYRSwDm;
        if (aAnYcst5 != null) {
            TypeIntrinsics.asMutableCollection(ivfTYNl).remove(aAnYcst5);
            D7.AAnYcst aAnYcst6 = osx7Pl0E;
            if ((aAnYcst6 == null || (traceName3 = aAnYcst6.getTraceName()) == null || !traceName3.equals(C1716N1vNRFSd.jNLC3lHE)) && (((aAnYcst = osx7Pl0E) == null || (traceName2 = aAnYcst.getTraceName()) == null || !traceName2.equals(C1716N1vNRFSd.kOOHmYh)) && ((aAnYcst2 = osx7Pl0E) == null || (traceName = aAnYcst2.getTraceName()) == null || !traceName.equals(C1716N1vNRFSd.aNB31q)))) {
                return;
            }
            osx7Pl0E = qLLw0g;
        }
    }

    public static final void eszJ2B0a() {
        ivfTYNl.clear();
        aXYSYCVY = null;
        osx7Pl0E = null;
        eLbhX59K = null;
        qLLw0g = null;
    }

    public static final void ivfTYNl(D7.AAnYcst aAnYcst) {
        dUI84(aAnYcst, null, 2, null);
    }

    public static final void jAM6dcNA(String str, String str2, String str3, String str4, String verticalName) {
        HashMap<String, String> map;
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        if (aXYSYCVY == null || q1ORKN) {
            return;
        }
        q1ORKN = true;
        if (eLbhX59K != null) {
            OauthModule.uTIfLNK0().stopFirebaseTrace(eLbhX59K);
        }
        D7.AAnYcst aAnYcst = osx7Pl0E;
        if ((aAnYcst != null ? aAnYcst.getTraceTime() : 0L) == 0) {
            D7.AAnYcst aAnYcst2 = osx7Pl0E;
            if (aAnYcst2 != null) {
                aAnYcst2.setTraceEndTime(System.currentTimeMillis() - OauthModule.uTIfLNK0().getAppSessionTime());
            }
            D7.AAnYcst aAnYcst3 = osx7Pl0E;
            if (aAnYcst3 != null) {
                long traceEndTime = aAnYcst3 != null ? aAnYcst3.getTraceEndTime() : 0L;
                D7.AAnYcst aAnYcst4 = osx7Pl0E;
                aAnYcst3.setTraceTime(traceEndTime - (aAnYcst4 != null ? aAnYcst4.getTraceStartTime() : 0L));
            }
            zPJpxWz = true;
        }
        Iterator it2 = ivfTYNl.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        long traceTime = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            D7.AAnYcst aAnYcst5 = (D7.AAnYcst) next;
            if (aAnYcst5.getTraceTime() == 0) {
                aAnYcst5.setTraceEndTime(System.currentTimeMillis() - OauthModule.uTIfLNK0().getAppSessionTime());
                aAnYcst5.setTraceTime(aAnYcst5.getTraceEndTime() - aAnYcst5.getTraceStartTime());
            }
            traceTime += aAnYcst5.getTraceTime();
        }
        qLLw0g(null, 1, null);
        D7.AAnYcst aAnYcst6 = aXYSYCVY;
        if (aAnYcst6 != null) {
            aAnYcst6.setTraceEndTime(System.currentTimeMillis() - OauthModule.uTIfLNK0().getAppSessionTime());
        }
        D7.AAnYcst aAnYcst7 = aXYSYCVY;
        if (aAnYcst7 != null) {
            long traceEndTime2 = aAnYcst7 != null ? aAnYcst7.getTraceEndTime() : 0L;
            D7.AAnYcst aAnYcst8 = aXYSYCVY;
            aAnYcst7.setTraceTime(traceEndTime2 - (aAnYcst8 != null ? aAnYcst8.getTraceStartTime() : 0L));
        }
        if (str == null) {
            str = oZ7qYn;
        }
        if (str2 == null) {
            str2 = dUI84;
        }
        if (str3 == null) {
            str3 = rjljd6i;
        }
        if (str4 == null || str4.length() == 0) {
            str4 = C1716N1vNRFSd.eImdmIyv;
        }
        D7.AAnYcst aAnYcst9 = new D7.AAnYcst(str, str2, str3, str4);
        D7.AAnYcst aAnYcst10 = aXYSYCVY;
        aAnYcst9.setTraceStartTime(aAnYcst10 != null ? aAnYcst10.getTraceStartTime() : 0L);
        D7.AAnYcst aAnYcst11 = aXYSYCVY;
        aAnYcst9.setTraceEndTime(aAnYcst11 != null ? aAnYcst11.getTraceEndTime() : 0L);
        aAnYcst9.setTraceTime(traceTime);
        D7.AAnYcst aAnYcst12 = aXYSYCVY;
        if (aAnYcst12 == null || (map = aAnYcst12.getTraceDynamicAttributes()) == null) {
            map = new HashMap<>();
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            aAnYcst9.putAttribute(entry.getKey(), entry.getValue());
        }
        p261ig.N1vNRFSd n1vNRFSdUTIfLNK0 = OauthModule.uTIfLNK0();
        if (uTIfLNK0) {
            verticalName = "AUTH_H5";
        }
        n1vNRFSdUTIfLNK0.pushTracesToHawkeye(aAnYcst9, verticalName);
        aXYSYCVY = null;
        ivfTYNl.clear();
        osx7Pl0E = null;
        eLbhX59K = null;
        qLLw0g = null;
    }

    public static final void mTWLV() {
        D7.AAnYcst aAnYcst = osx7Pl0E;
        if (aAnYcst != null) {
            aAnYcst.setTraceEndTime(System.currentTimeMillis() - OauthModule.uTIfLNK0().getAppSessionTime());
        }
        D7.AAnYcst aAnYcst2 = osx7Pl0E;
        if (aAnYcst2 != null) {
            long traceEndTime = aAnYcst2 != null ? aAnYcst2.getTraceEndTime() : 0L;
            D7.AAnYcst aAnYcst3 = osx7Pl0E;
            aAnYcst2.setTraceTime(traceEndTime - (aAnYcst3 != null ? aAnYcst3.getTraceStartTime() : 0L));
        }
        zPJpxWz = true;
    }

    public static final void n84TFkA9() {
        D7.AAnYcst aAnYcst = qLLw0g;
        if (aAnYcst != null) {
            aAnYcst.getTraceName();
        }
        D7.AAnYcst aAnYcst2 = qLLw0g;
        if (aAnYcst2 != null) {
            aAnYcst2.setTraceEndTime(System.currentTimeMillis() - OauthModule.uTIfLNK0().getAppSessionTime());
        }
        D7.AAnYcst aAnYcst3 = qLLw0g;
        if (aAnYcst3 != null) {
            D7.AAnYcst aAnYcst4 = osx7Pl0E;
            long traceEndTime = aAnYcst4 != null ? aAnYcst4.getTraceEndTime() : 0L;
            D7.AAnYcst aAnYcst5 = osx7Pl0E;
            aAnYcst3.setTraceTime(traceEndTime - (aAnYcst5 != null ? aAnYcst5.getTraceStartTime() : 0L));
        }
        zPJpxWz = true;
        ArrayList arrayList = ivfTYNl;
        if (arrayList != null) {
            TypeIntrinsics.asMutableCollection(arrayList).remove(osx7Pl0E);
        }
        osx7Pl0E = qLLw0g;
    }

    public static final void oZ7qYn() {
        if (zPJpxWz) {
            return;
        }
        ArrayList arrayList = ivfTYNl;
        TypeIntrinsics.asMutableCollection(arrayList).remove(osx7Pl0E);
        osx7Pl0E = qLLw0g;
    }

    public static final void osx7Pl0E(D7.AAnYcst aAnYcst, String addTraceWithName) {
        Intrinsics.checkNotNullParameter(addTraceWithName, "addTraceWithName");
        qLLw0g = osx7Pl0E;
        if (aAnYcst != null) {
            aAnYcst.getTraceSessionId();
        }
        if (aXYSYCVY != null) {
            if (aAnYcst != null) {
                ivfTYNl.add(aAnYcst);
                osx7Pl0E = aAnYcst;
                if (Intrinsics.areEqual(aAnYcst.getTraceName(), C1716N1vNRFSd.jNLC3lHE)) {
                    uYRSwDm = aAnYcst;
                }
            } else {
                D7.AAnYcst aAnYcst2 = new D7.AAnYcst(oZ7qYn, dUI84, rjljd6i, addTraceWithName);
                ivfTYNl.add(aAnYcst2);
                osx7Pl0E = aAnYcst2;
                if (Intrinsics.areEqual(addTraceWithName, C1716N1vNRFSd.jNLC3lHE)) {
                    uYRSwDm = osx7Pl0E;
                }
            }
            D7.AAnYcst aAnYcst3 = osx7Pl0E;
            if (aAnYcst3 != null) {
                aAnYcst3.startTrace();
            }
            zPJpxWz = false;
            D7.AAnYcst aAnYcst4 = osx7Pl0E;
            if (aAnYcst4 != null) {
                aAnYcst4.getTraceStartTime();
            }
        }
    }

    public static final void oyaOvpOs(String traceName) {
        String traceGroupName;
        String traceSessionId;
        String flowName;
        Intrinsics.checkNotNullParameter(traceName, "traceName");
        D7.AAnYcst aAnYcst = osx7Pl0E;
        String str = "";
        if (aAnYcst == null || (traceGroupName = aAnYcst.getTraceGroupName()) == null) {
            traceGroupName = "";
        }
        D7.AAnYcst aAnYcst2 = osx7Pl0E;
        if (aAnYcst2 == null || (traceSessionId = aAnYcst2.getTraceSessionId()) == null) {
            traceSessionId = "";
        }
        D7.AAnYcst aAnYcst3 = osx7Pl0E;
        if (aAnYcst3 != null && (flowName = aAnYcst3.getFlowName()) != null) {
            str = flowName;
        }
        D7.AAnYcst aAnYcst4 = new D7.AAnYcst(traceGroupName, traceSessionId, str, traceName);
        D7.AAnYcst aAnYcst5 = osx7Pl0E;
        aAnYcst4.setTraceStartTime(aAnYcst5 != null ? aAnYcst5.getTraceStartTime() : 0L);
        if (traceName.equals(C1716N1vNRFSd.kOOHmYh) || traceName.equals(C1716N1vNRFSd.aNB31q)) {
            uYRSwDm = aAnYcst4;
        }
        if (ivfTYNl.size() > 0) {
            ArrayList arrayList = ivfTYNl;
            arrayList.set(arrayList.size() - 1, aAnYcst4);
            osx7Pl0E = aAnYcst4;
        }
    }

    public static final void q1ORKN(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        D7.AAnYcst aAnYcst = aXYSYCVY;
        if (aAnYcst != null) {
            aAnYcst.putAttribute(key, value);
        }
        D7.RFQ3AA8 rfq3aa8 = eLbhX59K;
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY(key, value);
        }
    }

    public static /* synthetic */ void qLLw0g(String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = ErrorUtility.AUTH;
        }
        zPJpxWz(str);
    }

    public static final void rJCQt16() {
        rtsRj(null, null, null, null, null, 31, null);
    }

    public static final void rjljd6i(D7.AAnYcst aAnYcst) {
        TypeIntrinsics.asMutableCollection(ivfTYNl).remove(aAnYcst);
        osx7Pl0E = qLLw0g;
    }

    public static /* synthetic */ void rtsRj(String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        if ((i10 & 8) != 0) {
            str4 = null;
        }
        if ((i10 & 16) != 0) {
            str5 = ErrorUtility.AUTH;
        }
        jAM6dcNA(str, str2, str3, str4, str5);
    }

    public static final void uTIfLNK0() {
        uTIfLNK0 = true;
    }

    public static final void uYRSwDm(D7.AAnYcst hawkeyeTrace) {
        Intrinsics.checkNotNullParameter(hawkeyeTrace, "hawkeyeTrace");
        eszJ2B0a();
        uTIfLNK0 = false;
        q1ORKN = false;
        if (hawkeyeTrace.getFlowName().equals(RFQ3AA8.aXYSYCVY)) {
            eLbhX59K = OauthModule.uTIfLNK0().startFirebaseTrace(AAnYcst.aXYSYCVY);
        } else {
            eLbhX59K = OauthModule.uTIfLNK0().startFirebaseTrace(C1716N1vNRFSd.egsKh);
        }
        hawkeyeTrace.getTraceSessionId();
        String traceSessionId = hawkeyeTrace.getTraceSessionId();
        if (traceSessionId == null) {
            traceSessionId = "";
        }
        dUI84 = traceSessionId;
        rjljd6i = hawkeyeTrace.getFlowName();
        oZ7qYn = hawkeyeTrace.getTraceGroupName();
        aXYSYCVY = hawkeyeTrace;
    }

    public static final void yxejkub() {
        D7.AAnYcst aAnYcst = aXYSYCVY;
        if (aAnYcst != null) {
            aAnYcst.startTrace();
        }
        D7.AAnYcst aAnYcst2 = aXYSYCVY;
        if (aAnYcst2 != null) {
            aAnYcst2.getTraceStartTime();
        }
    }

    public static final D7.AAnYcst zDWsfFRp() {
        return aXYSYCVY;
    }

    public static final void zPJpxWz(String verticalName) {
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Iterator it2 = ivfTYNl.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            OauthModule.uTIfLNK0().pushTracesToHawkeye((D7.AAnYcst) next, uTIfLNK0 ? "AUTH_H5" : verticalName);
        }
    }

    public final boolean aXYSYCVY() {
        D7.AAnYcst aAnYcst;
        D7.AAnYcst aAnYcst2 = qLLw0g;
        if (!Intrinsics.areEqual(aAnYcst2 != null ? aAnYcst2.getTraceName() : null, C1716N1vNRFSd.fIz14cTt) || (aAnYcst = qLLw0g) == null) {
            return false;
        }
        if (aAnYcst.getTraceEndTime() != 0) {
            return false;
        }
        D7.AAnYcst aAnYcst3 = qLLw0g;
        if (aAnYcst3 != null) {
            aAnYcst3.setTraceEndTime(System.currentTimeMillis() - OauthModule.uTIfLNK0().getAppSessionTime());
        }
        D7.AAnYcst aAnYcst4 = qLLw0g;
        if (aAnYcst4 == null) {
            return true;
        }
        long traceEndTime = aAnYcst4 != null ? aAnYcst4.getTraceEndTime() : 0L;
        D7.AAnYcst aAnYcst5 = qLLw0g;
        aAnYcst4.setTraceTime(traceEndTime - (aAnYcst5 != null ? aAnYcst5.getTraceStartTime() : 0L));
        return true;
    }
}
