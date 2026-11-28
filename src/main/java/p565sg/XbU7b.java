package p565sg;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class XbU7b {
    public static final XbU7b eszJ2B0a = new XbU7b();
    public static final Map aXYSYCVY = MapsKt.mapOf(TuplesKt.to("oauth_auth_login_skip", "Skip"), TuplesKt.to("lbl_enter_mobile_number", "Enter Mobile Number"), TuplesKt.to("oauth_mobile_number", "Mobile Number"), TuplesKt.to("lbl_login_mobile_empty", "Enter your mobile number to continue."), TuplesKt.to("lbl_login_mobile_incomplete", "Enter a valid 10-digit mobile number to continue."), TuplesKt.to("enter_valid_mobile_international", "Please enter a valid mobile number or country code"), TuplesKt.to("lbl_consent_more", "More"), TuplesKt.to("lbl_ups_consent_short", "Get reminders and improve Paytm experience by giving... <a href=\"more\">More</a>"), TuplesKt.to("lbl_ups_consent_short_a11y", "Get reminders and improve Paytm experience by giving... More, Double tap to activate link"), TuplesKt.to("lbl_ups_checkbox_a11y", "UPS consent, Double tap to toggle"), TuplesKt.to("lbl_credit_checkbox_a11y", "Credit consent, Double tap to toggle"), TuplesKt.to("oauth_proceed_securely", "Proceed Securely"), TuplesKt.to("lbl_referral_code_cta", "Have a Referral Code?"), TuplesKt.to("lbl_need_help", "Need Help?"), TuplesKt.to("lbl_change_language", "Change Language"), TuplesKt.to("oauth_sprint_login_footer_markup", "By proceeding, you agree to our <a href=\"terms\">Terms & Conditions</a> and <a href=\"privacy\">Privacy Policy</a>."), TuplesKt.to("lbl_ups_consent_checkbox_text_android", "Enable secure UPI registration, verify OTP, receive bill reminders and financial product recommendations by allowing paytm to read and collect relevant SMS. Also receive updates on WhatsApp."), TuplesKt.to("lbl_tnc_credit_consent_checkbox_text", "I agree to the <a href=\"tnc\">T&Cs</a> & authorize One97 to access my credit report from any or all of the credit information companies."), TuplesKt.to("lbl_tnc_credit_consent_hyperlink", "T&Cs"), TuplesKt.to("lbl_a11y_select_country", "Select Country"), TuplesKt.to("hint_search_country", "Search Country"), TuplesKt.to("lbl_country_code_not_found", "Country code not found"), TuplesKt.to("lbl_a11y_close", "Close"), TuplesKt.to("oauth_tnc_txt_login_new", "Terms & Conditions"), TuplesKt.to("oauth_privacy_txt_login_new", "Privacy Policy"));
    public static final int eLbhX59K = 8;

    public final String eszJ2B0a(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (String) aXYSYCVY.get(key);
    }
}
