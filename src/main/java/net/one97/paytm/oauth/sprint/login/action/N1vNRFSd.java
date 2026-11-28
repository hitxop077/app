package net.one97.paytm.oauth.sprint.login.action;

import android.content.Context;
import com.paytm.sprint.sdk.debug.DataTraceBuffer;
import com.paytm.sprint.sdk.sdui.actions.StateProvider;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.oauth.OauthModule;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

    public static /* synthetic */ void eLbhX59K(N1vNRFSd n1vNRFSd, String str, List list, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        n1vNRFSd.aXYSYCVY(str, list);
    }

    public static /* synthetic */ void n84TFkA9(N1vNRFSd n1vNRFSd, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = "";
        }
        if ((i10 & 8) != 0) {
            str4 = "";
        }
        if ((i10 & 16) != 0) {
            str5 = "";
        }
        n1vNRFSd.oyaOvpOs(str, str2, str3, str4, str5);
    }

    public final void aXYSYCVY(String str, List list) {
        p261ig.N1vNRFSd n1vNRFSdUTIfLNK0 = OauthModule.uTIfLNK0();
        n1vNRFSdUTIfLNK0.sendGAMultipleLabelEvent(n1vNRFSdUTIfLNK0.getApplicationContext(), "login_signup", str, new ArrayList(list), null, "/login_signup", "oauth", null);
    }

    public final void bsO5Vo(String upsConsentStatus, String messageResName) {
        Intrinsics.checkNotNullParameter(upsConsentStatus, "upsConsentStatus");
        Intrinsics.checkNotNullParameter(messageResName, "messageResName");
        zDWsfFRp("", upsConsentStatus, Intrinsics.areEqual(messageResName, "lbl_login_mobile_empty") ? "number_not_filled" : "number_incomplete", CJRConstants.APP, "");
    }

    public final void c1pvtY(String str) {
        eLbhX59K(this, "referral_flux_event_received", null, 2, null);
        if (str == null || StringsKt.isBlank(str)) {
            return;
        }
        aXYSYCVY("REFERRAL_CLICKED", CollectionsKt.listOf("returned"));
    }

    public final String dUI84(String mobileFieldState) {
        Intrinsics.checkNotNullParameter(mobileFieldState, "mobileFieldState");
        return "mobile number field state: " + osx7Pl0E(mobileFieldState);
    }

    public final void eImdmIyv(String referralLink) {
        Intrinsics.checkNotNullParameter(referralLink, "referralLink");
        aXYSYCVY("referral_link_found", CollectionsKt.listOf((Object[]) new String[]{"", referralLink}));
    }

    public final String eszJ2B0a(String str) {
        List listMutableListOf = CollectionsKt.mutableListOf(String.valueOf(W7Cnq5.eszJ2B0a.zDWsfFRp()));
        if (str.length() > 0) {
            listMutableListOf.add(str);
        }
        return CollectionsKt.joinToString$default(listMutableListOf, "/", null, null, 0, null, null, 62, null);
    }

    public final String ivfTYNl(String mobileNumberSource) {
        Intrinsics.checkNotNullParameter(mobileNumberSource, "mobileNumberSource");
        return mobileNumberSource;
    }

    public final void jAM6dcNA(String iso, String source) {
        Intrinsics.checkNotNullParameter(iso, "iso");
        Intrinsics.checkNotNullParameter(source, "source");
        aXYSYCVY("COUNTRY_CODE_PRESELECTED", CollectionsKt.listOf((Object[]) new String[]{iso, source}));
    }

    public final void mK94T() {
        eLbhX59K(this, "Tnc_clicked", null, 2, null);
    }

    public final void mTWLV() {
        p261ig.N1vNRFSd n1vNRFSdUTIfLNK0 = OauthModule.uTIfLNK0();
        Context applicationContext = n1vNRFSdUTIfLNK0.getApplicationContext();
        n1vNRFSdUTIfLNK0.sendGAMultipleLabelEvent(applicationContext, "login_signup", "change_lang_clicked", new ArrayList(), null, "/login_signup", "oauth", null);
        n1vNRFSdUTIfLNK0.sendGAMultipleLabelEvent(applicationContext, "login_signup", "login_change_language_clicked", new ArrayList(), null, "/login_signup", "oauth", null);
    }

    public final String oZ7qYn(StateProvider stateProvider) {
        if (Intrinsics.areEqual(stateProvider != null ? stateProvider.getValue("showUpsConsent") : null, "true")) {
            return !Intrinsics.areEqual(stateProvider.getValue("ups_consent_checked"), SDKConstants.FALSE) ? "checked" : "unchecked";
        }
        return "";
    }

    public final String osx7Pl0E(String mobileFieldState) {
        Intrinsics.checkNotNullParameter(mobileFieldState, "mobileFieldState");
        int iHashCode = mobileFieldState.hashCode();
        if (iHashCode != -487409716) {
            if (iHashCode != 94416770) {
                if (iHashCode == 96634189) {
                    mobileFieldState.equals(DataTraceBuffer.STATUS_EMPTY);
                    return DataTraceBuffer.STATUS_EMPTY;
                }
            } else if (mobileFieldState.equals(SFMiYa.ORDER_SUMMARY_IS_FROM_CACHE)) {
                return SFMiYa.ORDER_SUMMARY_IS_FROM_CACHE;
            }
        } else if (mobileFieldState.equals("pre-filled")) {
            return "pre-filled";
        }
        return DataTraceBuffer.STATUS_EMPTY;
    }

    public final void oyaOvpOs(String mobileNumberSource, String upsConsentStatus, String apiErrMsg, String errorSource, String apiErrCode) {
        Intrinsics.checkNotNullParameter(mobileNumberSource, "mobileNumberSource");
        Intrinsics.checkNotNullParameter(upsConsentStatus, "upsConsentStatus");
        Intrinsics.checkNotNullParameter(apiErrMsg, "apiErrMsg");
        Intrinsics.checkNotNullParameter(errorSource, "errorSource");
        Intrinsics.checkNotNullParameter(apiErrCode, "apiErrCode");
        zDWsfFRp(mobileNumberSource, upsConsentStatus, apiErrMsg, errorSource, apiErrCode);
        W7Cnq5.eszJ2B0a.eLbhX59K();
    }

    public final void q1ORKN(String phoneRawDigits) {
        Intrinsics.checkNotNullParameter(phoneRawDigits, "phoneRawDigits");
        aXYSYCVY("countryCode_PreSelected", CollectionsKt.listOf((Object[]) new String[]{"location_flow_disabled", "", Intrinsics.areEqual(phoneRawDigits, "") ? "is_phone_number_empty:True" : "is_phone_number_empty:False"}));
    }

    public final void qLLw0g() {
        eLbhX59K(this, "consent_expanded", null, 2, null);
    }

    public final void rJCQt16(Context context, String previousScreen, String mobileFieldState) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(previousScreen, "previousScreen");
        Intrinsics.checkNotNullParameter(mobileFieldState, "mobileFieldState");
        String strEszJ2B0a = XbU7b.eszJ2B0a.eszJ2B0a(context, GU39Hcg.eszJ2B0a.eszJ2B0a(context));
        String strDUI84 = dUI84(mobileFieldState);
        W7Cnq5.eszJ2B0a.aXYSYCVY();
        aXYSYCVY("login_signup_screen_loaded", CollectionsKt.listOf((Object[]) new String[]{previousScreen, strEszJ2B0a, strDUI84}));
    }

    public final void rjljd6i() {
        eLbhX59K(this, "BURUEAU_LINK_CLICKED", null, 2, null);
    }

    public final void rtsRj() {
        eLbhX59K(this, "privacy_policy_clicked", null, 2, null);
    }

    public final void sMxPLer(String variant) {
        Intrinsics.checkNotNullParameter(variant, "variant");
        aXYSYCVY("REFERRAL_CLICKED", CollectionsKt.listOf(variant));
    }

    public final void uTIfLNK0() {
        eLbhX59K(this, StringsKt.trim((CharSequence) "countrycode_dropdown_clicked ").toString(), null, 2, null);
    }

    public final void uYRSwDm() {
        p261ig.N1vNRFSd n1vNRFSdUTIfLNK0 = OauthModule.uTIfLNK0();
        n1vNRFSdUTIfLNK0.sendGAMultipleLabelEvent(n1vNRFSdUTIfLNK0.getApplicationContext(), "login_signup", "countrycode_list_need_help_clicked", new ArrayList(), null, "/Country_codelistview", "oauth", null);
    }

    public final void yxejkub(long j10) {
        aXYSYCVY("login_landing_to_h5", CollectionsKt.listOf(String.valueOf(j10)));
    }

    public final void zDWsfFRp(String str, String str2, String str3, String str4, String str5) {
        aXYSYCVY("proceed_clicked", CollectionsKt.listOf((Object[]) new String[]{ivfTYNl(str), eszJ2B0a(str2), str3, str4, str5}));
    }

    public final void zPJpxWz() {
        eLbhX59K(this, "consent_collapsed", null, 2, null);
    }
}
