package p565sg;

import com.paytm.sprint.sdk.localization.SprintLocalizationDelegateKt;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class W7Cnq5 {
    public static final W7Cnq5 eszJ2B0a = new W7Cnq5();
    public static final Set aXYSYCVY = SetsKt.setOf((Object[]) new String[]{"oauth_auth_login_skip", "lbl_enter_mobile_number", "oauth_mobile_number", "oauth_proceed_securely", "lbl_referral_code_cta", "lbl_need_help", "lbl_login_mobile_empty", "lbl_login_mobile_incomplete", "enter_valid_mobile_international", "oauth_sprint_login_footer_markup", "lbl_ups_consent_checkbox_text_android", "lbl_tnc_credit_consent_checkbox_text", "lbl_tnc_credit_consent_hyperlink", "oauth_tnc_txt_login_new", "oauth_privacy_txt_login_new", "lbl_a11y_select_country", "hint_search_country", "lbl_country_code_not_found", "lbl_a11y_close"});
    public static final int eLbhX59K = 8;

    public final String eszJ2B0a(String key, String englishDefault) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(englishDefault, "englishDefault");
        return SprintLocalizationDelegateKt.I18N_PREFIX + key + "||" + englishDefault;
    }
}
