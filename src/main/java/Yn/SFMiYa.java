package Yn;

import android.content.Context;
import android.text.TextUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.upi.Gyx10a;
import net.one97.paytm.upi.onboarding.profile.adhaar.utils.AOTPBottomSheetDetails;
import net.one97.paytm.upi.onboarding.profile.adhaar.utils.ButtonDetails;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class SFMiYa {
    public static final SFMiYa eszJ2B0a = new SFMiYa();

    public final AOTPBottomSheetDetails aXYSYCVY(Context context, String subHeading, Function0 primaryButtonClick, Function0 secondaryButtonClick, Function0 onGreyAreaClick, Function0 onBackClick, Function0 onCloseClick, String str, boolean z10, Function0 willDoItLaterClick) {
        ButtonDetails buttonDetails;
        ButtonDetails buttonDetails2;
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(subHeading, "subHeading");
        Intrinsics.checkNotNullParameter(primaryButtonClick, "primaryButtonClick");
        Intrinsics.checkNotNullParameter(secondaryButtonClick, "secondaryButtonClick");
        Intrinsics.checkNotNullParameter(onGreyAreaClick, "onGreyAreaClick");
        Intrinsics.checkNotNullParameter(onBackClick, "onBackClick");
        Intrinsics.checkNotNullParameter(onCloseClick, "onCloseClick");
        Intrinsics.checkNotNullParameter(willDoItLaterClick, "willDoItLaterClick");
        if (z10) {
            String string = Intrinsics.areEqual(str, "CREDIT") ? context.getString(Gyx10a.upi_aotp_primary_button_bank_no_response_cc) : context.getString(Gyx10a.upi_aotp_primary_button_attempts_exhausted);
            Intrinsics.checkNotNull(string);
            buttonDetails = new ButtonDetails(string, N1vNRFSd.WITH_BACKGROUND, primaryButtonClick);
        } else {
            buttonDetails = new ButtonDetails(U080F.eLbhX59K(context), N1vNRFSd.WITH_BACKGROUND, willDoItLaterClick);
        }
        if (z10) {
            String string2 = context.getString(Gyx10a.upi_aotp_secondary_button_attempts_exhausted);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            buttonDetails2 = new ButtonDetails(string2, N1vNRFSd.WITHOUT_BACKGROUND, secondaryButtonClick);
        } else {
            buttonDetails2 = null;
        }
        ButtonDetails buttonDetails3 = buttonDetails2;
        String string3 = context.getString(Gyx10a.upi_aotp_heading_attempts_exhausted);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        if (TextUtils.isEmpty(subHeading)) {
            String string4 = context.getString(Gyx10a.upi_aotp_subheading_attempts_exhausted);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            str2 = string4;
        } else {
            str2 = subHeading;
        }
        return new AOTPBottomSheetDetails(string3, str2, XbU7b.ERROR, net.one97.paytm.upi.Lx1jI.ic_upi_aotp_aadhar, buttonDetails, buttonDetails3, false, onCloseClick, true, onBackClick, onGreyAreaClick, false, 2112, null);
    }

    public final AOTPBottomSheetDetails dUI84(Context context, String subHeading, Function0 primaryButtonClick, Function0 secondaryButtonClick, Function0 onBackClick, Function0 onGreyAreaClick, Function0 onCloseClick, String str, boolean z10, Function0 willDoItLaterClick) {
        ButtonDetails buttonDetails;
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(subHeading, "subHeading");
        Intrinsics.checkNotNullParameter(primaryButtonClick, "primaryButtonClick");
        Intrinsics.checkNotNullParameter(secondaryButtonClick, "secondaryButtonClick");
        Intrinsics.checkNotNullParameter(onBackClick, "onBackClick");
        Intrinsics.checkNotNullParameter(onGreyAreaClick, "onGreyAreaClick");
        Intrinsics.checkNotNullParameter(onCloseClick, "onCloseClick");
        Intrinsics.checkNotNullParameter(willDoItLaterClick, "willDoItLaterClick");
        if (z10) {
            String string = Intrinsics.areEqual(str, "CREDIT") ? context.getString(Gyx10a.upi_aotp_primary_button_bank_no_response_cc) : context.getString(Gyx10a.upi_aotp_generate_OTP_fail_secondary_cta);
            Intrinsics.checkNotNull(string);
            buttonDetails = new ButtonDetails(string, N1vNRFSd.WITH_BORDER, secondaryButtonClick);
        } else {
            buttonDetails = new ButtonDetails(U080F.eLbhX59K(context), N1vNRFSd.WITH_BORDER, willDoItLaterClick);
        }
        String string2 = context.getString(Gyx10a.upi_aotp_heading_generate_otp_to_refresh_failed_retry);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        if (TextUtils.isEmpty(subHeading)) {
            String string3 = context.getString(Gyx10a.upi_aotp_subheading_generate_otp_to_refresh_failed_retry);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            str2 = string3;
        } else {
            str2 = subHeading;
        }
        XbU7b xbU7b = XbU7b.ERROR;
        int i10 = net.one97.paytm.upi.Lx1jI.ic_upi_aotp_phone_otp;
        String string4 = context.getString(Gyx10a.upi_aotp_primary_button_generate_otp_to_refresh_failed_retry);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        return new AOTPBottomSheetDetails(string2, str2, xbU7b, i10, new ButtonDetails(string4, N1vNRFSd.WITH_BACKGROUND, primaryButtonClick), buttonDetails, false, onCloseClick, true, onBackClick, onGreyAreaClick, false, EmiUtil.EMI_PLAN_REQUEST_CODE, null);
    }

    public final AOTPBottomSheetDetails eLbhX59K(Context context, String str, Function0 primaryButtonClick, Function0 secondaryButtonClick, Function0 closeButtonClick, Function0 onBackButtonClick, Function0 onGreyAreaClick, String bank, String str2, boolean z10, Function0 willDoItLaterClick) {
        ButtonDetails buttonDetails;
        ButtonDetails buttonDetails2;
        Intrinsics.checkNotNullParameter(context, "context");
        String subHeading = str;
        Intrinsics.checkNotNullParameter(subHeading, "subHeading");
        Intrinsics.checkNotNullParameter(primaryButtonClick, "primaryButtonClick");
        Intrinsics.checkNotNullParameter(secondaryButtonClick, "secondaryButtonClick");
        Intrinsics.checkNotNullParameter(closeButtonClick, "closeButtonClick");
        Intrinsics.checkNotNullParameter(onBackButtonClick, "onBackButtonClick");
        Intrinsics.checkNotNullParameter(onGreyAreaClick, "onGreyAreaClick");
        Intrinsics.checkNotNullParameter(bank, "bank");
        Intrinsics.checkNotNullParameter(willDoItLaterClick, "willDoItLaterClick");
        if (z10) {
            String string = Intrinsics.areEqual(str2, "CREDIT") ? context.getString(Gyx10a.upi_aotp_primary_button_bank_no_response_cc) : context.getString(Gyx10a.upi_aotp_primary_button_bank_no_response);
            Intrinsics.checkNotNull(string);
            buttonDetails = new ButtonDetails(string, N1vNRFSd.WITH_BACKGROUND, primaryButtonClick);
        } else {
            String string2 = context.getString(Gyx10a.upi_aotp_secondary_button_bank_no_response);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            buttonDetails = new ButtonDetails(string2, N1vNRFSd.WITH_BACKGROUND, secondaryButtonClick);
        }
        ButtonDetails buttonDetails3 = buttonDetails;
        if (z10) {
            String string3 = context.getString(Gyx10a.upi_aotp_secondary_button_bank_no_response);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            buttonDetails2 = new ButtonDetails(string3, N1vNRFSd.WITH_BORDER, secondaryButtonClick);
        } else {
            buttonDetails2 = new ButtonDetails(U080F.eLbhX59K(context), N1vNRFSd.WITH_BORDER, willDoItLaterClick);
        }
        ButtonDetails buttonDetails4 = buttonDetails2;
        String string4 = context.getString(Gyx10a.upi_aotp_heading_bank_no_response);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        if (TextUtils.isEmpty(subHeading)) {
            String string5 = Intrinsics.areEqual(str2, "CREDIT") ? context.getString(Gyx10a.upi_aotp_subheading_bank_no_response, bank, Ac.RFQ3AA8.GTM_EVENT_LABEL_PAYMENT_OPTION_CREDIT) : context.getString(Gyx10a.upi_aotp_subheading_bank_no_response, bank, Ac.RFQ3AA8.GTM_EVENT_LABEL_PAYMENT_OPTION_DEBIT);
            Intrinsics.checkNotNull(string5);
            subHeading = string5;
        }
        return new AOTPBottomSheetDetails(string4, subHeading, XbU7b.ERROR, net.one97.paytm.upi.Lx1jI.ic_upi_aotp_aadhar, buttonDetails3, buttonDetails4, true, closeButtonClick, true, onBackButtonClick, onGreyAreaClick, false, EmiUtil.EMI_PLAN_REQUEST_CODE, null);
    }

    public final AOTPBottomSheetDetails eszJ2B0a(Context context, String str, String bank, Function0 primaryButtonClick, Function0 secondaryButtonClick, Function0 onBackClick, Function0 onCloseClick, Function0 onGreyAreaClick, String str2, boolean z10, Function0 willDoItLaterClick) {
        ButtonDetails buttonDetails;
        ButtonDetails buttonDetails2;
        Intrinsics.checkNotNullParameter(context, "context");
        String subHeading = str;
        Intrinsics.checkNotNullParameter(subHeading, "subHeading");
        Intrinsics.checkNotNullParameter(bank, "bank");
        Intrinsics.checkNotNullParameter(primaryButtonClick, "primaryButtonClick");
        Intrinsics.checkNotNullParameter(secondaryButtonClick, "secondaryButtonClick");
        Intrinsics.checkNotNullParameter(onBackClick, "onBackClick");
        Intrinsics.checkNotNullParameter(onCloseClick, "onCloseClick");
        Intrinsics.checkNotNullParameter(onGreyAreaClick, "onGreyAreaClick");
        Intrinsics.checkNotNullParameter(willDoItLaterClick, "willDoItLaterClick");
        if (z10) {
            String string = Intrinsics.areEqual(str2, "CREDIT") ? context.getString(Gyx10a.upi_aotp_primary_button_bank_no_response_cc) : context.getString(Gyx10a.upi_aotp_primary_button_aadhar_not_linked);
            Intrinsics.checkNotNull(string);
            buttonDetails = new ButtonDetails(string, N1vNRFSd.WITH_BACKGROUND, primaryButtonClick);
        } else {
            buttonDetails = new ButtonDetails(U080F.eLbhX59K(context), N1vNRFSd.WITH_BACKGROUND, willDoItLaterClick);
        }
        if (z10) {
            String string2 = context.getString(Gyx10a.upi_aotp_secondary_button_aadhar_not_linked);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            buttonDetails2 = new ButtonDetails(string2, N1vNRFSd.WITHOUT_BACKGROUND, secondaryButtonClick);
        } else {
            buttonDetails2 = null;
        }
        ButtonDetails buttonDetails3 = buttonDetails2;
        String string3 = context.getString(Gyx10a.upi_aotp_heading_aadhar_not_linked);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        if (TextUtils.isEmpty(subHeading)) {
            String string4 = Intrinsics.areEqual(str2, "CREDIT") ? context.getString(Gyx10a.upi_aotp_subheading_aadhar_not_linked_cc, ZTkvew3.fk0tr(context, Boolean.FALSE), bank) : context.getString(Gyx10a.upi_aotp_subheading_aadhar_not_linked, ZTkvew3.fk0tr(context, Boolean.FALSE), bank);
            Intrinsics.checkNotNull(string4);
            subHeading = string4;
        }
        return new AOTPBottomSheetDetails(string3, subHeading, XbU7b.ERROR, net.one97.paytm.upi.Lx1jI.ic_upi_aotp_aadhar, buttonDetails, buttonDetails3, true, onCloseClick, true, onBackClick, onGreyAreaClick, false, EmiUtil.EMI_PLAN_REQUEST_CODE, null);
    }

    public final AOTPBottomSheetDetails ivfTYNl(Context context, Function0 primaryButtonClick, Function0 secondaryButtonClick, Function0 onGreyAreaClick, Function0 onBackClick, Function0 onCloseClick, String str, boolean z10, Function0 willDoItLaterClick) {
        ButtonDetails buttonDetails;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(primaryButtonClick, "primaryButtonClick");
        Intrinsics.checkNotNullParameter(secondaryButtonClick, "secondaryButtonClick");
        Intrinsics.checkNotNullParameter(onGreyAreaClick, "onGreyAreaClick");
        Intrinsics.checkNotNullParameter(onBackClick, "onBackClick");
        Intrinsics.checkNotNullParameter(onCloseClick, "onCloseClick");
        Intrinsics.checkNotNullParameter(willDoItLaterClick, "willDoItLaterClick");
        if (z10) {
            String string = Intrinsics.areEqual(str, "CREDIT") ? context.getString(Gyx10a.upi_aotp_primary_button_bank_no_response_cc) : context.getString(Gyx10a.upi_aotp_generate_OTP_fail_secondary_cta);
            Intrinsics.checkNotNull(string);
            buttonDetails = new ButtonDetails(string, N1vNRFSd.WITH_BORDER, secondaryButtonClick);
        } else {
            buttonDetails = new ButtonDetails(U080F.eLbhX59K(context), N1vNRFSd.WITH_BORDER, willDoItLaterClick);
        }
        String string2 = context.getString(Gyx10a.upi_aotp_generate_OTP_to_refresh_fail_header);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = context.getString(Gyx10a.upi_aotp_generate_OTP_to_refresh_fail_sub_header);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        XbU7b xbU7b = XbU7b.ERROR;
        int i10 = net.one97.paytm.upi.Lx1jI.ic_upi_aotp_aadhar;
        String string4 = context.getString(Gyx10a.upi_aotp_generate_OTP_to_refresh_fail_primary_cta);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        return new AOTPBottomSheetDetails(string2, string3, xbU7b, i10, new ButtonDetails(string4, N1vNRFSd.WITH_BACKGROUND, primaryButtonClick), buttonDetails, false, onCloseClick, true, onBackClick, onGreyAreaClick, false, EmiUtil.EMI_PLAN_REQUEST_CODE, null);
    }

    public final AOTPBottomSheetDetails oZ7qYn(Context context, String str, Function0 primaryButtonClick, Function0 secondaryButtonClick, Function0 closeButtonClick, Function0 onGreyAreaClick, Function0 onBackClick, String str2, boolean z10, Function0 willDoItLaterClick) {
        ButtonDetails buttonDetails;
        ButtonDetails buttonDetails2;
        Intrinsics.checkNotNullParameter(context, "context");
        String subHeading = str;
        Intrinsics.checkNotNullParameter(subHeading, "subHeading");
        Intrinsics.checkNotNullParameter(primaryButtonClick, "primaryButtonClick");
        Intrinsics.checkNotNullParameter(secondaryButtonClick, "secondaryButtonClick");
        Intrinsics.checkNotNullParameter(closeButtonClick, "closeButtonClick");
        Intrinsics.checkNotNullParameter(onGreyAreaClick, "onGreyAreaClick");
        Intrinsics.checkNotNullParameter(onBackClick, "onBackClick");
        Intrinsics.checkNotNullParameter(willDoItLaterClick, "willDoItLaterClick");
        if (z10) {
            String string = Intrinsics.areEqual(str2, "CREDIT") ? context.getString(Gyx10a.upi_aotp_primary_button_bank_no_response_cc) : context.getString(Gyx10a.upi_aotp_primary_button_generate_otp_failed_terminal);
            Intrinsics.checkNotNull(string);
            buttonDetails = new ButtonDetails(string, N1vNRFSd.WITH_BACKGROUND, primaryButtonClick);
        } else {
            buttonDetails = new ButtonDetails(U080F.eLbhX59K(context), N1vNRFSd.WITH_BACKGROUND, willDoItLaterClick);
        }
        if (z10) {
            String string2 = context.getString(Gyx10a.upi_aotp_secondary_button_generate_otp_failed_terminal);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            buttonDetails2 = new ButtonDetails(string2, N1vNRFSd.WITHOUT_BACKGROUND, secondaryButtonClick);
        } else {
            buttonDetails2 = null;
        }
        ButtonDetails buttonDetails3 = buttonDetails2;
        String string3 = context.getString(Gyx10a.upi_aotp_heading_generate_otp_failed_terminal);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        if (TextUtils.isEmpty(subHeading)) {
            String string4 = Intrinsics.areEqual(str2, "CREDIT") ? context.getString(Gyx10a.upi_aotp_subheading_generate_otp_failed_terminal_cc) : context.getString(Gyx10a.upi_aotp_subheading_generate_otp_failed_terminal);
            Intrinsics.checkNotNull(string4);
            subHeading = string4;
        }
        return new AOTPBottomSheetDetails(string3, subHeading, XbU7b.ERROR, net.one97.paytm.upi.Lx1jI.ic_upi_aotp_phone_otp, buttonDetails, buttonDetails3, false, closeButtonClick, false, onBackClick, onGreyAreaClick, false, EmiUtil.EMI_PLAN_REQUEST_CODE, null);
    }

    public final AOTPBottomSheetDetails osx7Pl0E(Context context, String subHeading, Function0 primaryButtonClick, Function0 secondaryButtonClick, Function0 onGreyAreaClick, Function0 closeButtonClick, Function0 onBackClick, String str, boolean z10, Function0 willDoItLaterClick) {
        ButtonDetails buttonDetails;
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(subHeading, "subHeading");
        Intrinsics.checkNotNullParameter(primaryButtonClick, "primaryButtonClick");
        Intrinsics.checkNotNullParameter(secondaryButtonClick, "secondaryButtonClick");
        Intrinsics.checkNotNullParameter(onGreyAreaClick, "onGreyAreaClick");
        Intrinsics.checkNotNullParameter(closeButtonClick, "closeButtonClick");
        Intrinsics.checkNotNullParameter(onBackClick, "onBackClick");
        Intrinsics.checkNotNullParameter(willDoItLaterClick, "willDoItLaterClick");
        if (z10) {
            String string = Intrinsics.areEqual(str, "CREDIT") ? context.getString(Gyx10a.upi_aotp_primary_button_bank_no_response_cc) : context.getString(Gyx10a.upi_aotp_secondary_button_generate_otp_failed_retry);
            Intrinsics.checkNotNull(string);
            buttonDetails = new ButtonDetails(string, N1vNRFSd.WITH_BORDER, secondaryButtonClick);
        } else {
            buttonDetails = new ButtonDetails(U080F.eLbhX59K(context), N1vNRFSd.WITH_BORDER, willDoItLaterClick);
        }
        String string2 = context.getString(Gyx10a.upi_aotp_heading_generate_otp_failed_retry);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        if (TextUtils.isEmpty(subHeading)) {
            String string3 = context.getString(Gyx10a.upi_aotp_subheading_generate_otp_failed_retry);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            str2 = string3;
        } else {
            str2 = subHeading;
        }
        XbU7b xbU7b = XbU7b.ERROR;
        int i10 = net.one97.paytm.upi.Lx1jI.ic_upi_aotp_phone_otp;
        String string4 = context.getString(Gyx10a.upi_aotp_primary_button_generate_otp_failed_retry);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        return new AOTPBottomSheetDetails(string2, str2, xbU7b, i10, new ButtonDetails(string4, N1vNRFSd.WITH_BACKGROUND, primaryButtonClick), buttonDetails, true, closeButtonClick, true, onBackClick, onGreyAreaClick, false, EmiUtil.EMI_PLAN_REQUEST_CODE, null);
    }

    public final AOTPBottomSheetDetails q1ORKN(Context context, String subHeading) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(subHeading, "subHeading");
        String string = context.getString(Gyx10a.upi_aotp_heading_aadhar_waiting_otp);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (TextUtils.isEmpty(subHeading)) {
            String string2 = context.getString(Gyx10a.upi_aotp_subheading_aadhar_waiting_otp);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            str = string2;
        } else {
            str = subHeading;
        }
        return new AOTPBottomSheetDetails(string, str, XbU7b.PROGRESS, net.one97.paytm.upi.Lx1jI.ic_upi_aotp_phone_otp, null, null, false, null, false, null, null, false, 4080, null);
    }

    public final AOTPBottomSheetDetails qLLw0g(Context context, String subHeading) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(subHeading, "subHeading");
        String string = context.getString(Gyx10a.upi_aotp_heading_aadhar_validating);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (TextUtils.isEmpty(subHeading)) {
            String string2 = context.getString(Gyx10a.upi_aotp_subheading_aadhar_validating);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            str = string2;
        } else {
            str = subHeading;
        }
        return new AOTPBottomSheetDetails(string, str, XbU7b.PROGRESS, net.one97.paytm.upi.Lx1jI.ic_upi_aotp_aadhar, null, null, false, null, false, null, null, false, 4080, null);
    }

    public final AOTPBottomSheetDetails rjljd6i(Context context, Function0 primaryButtonClick, Function0 secondaryButtonClick, Function0 closeButtonClick, Function0 onGreyAreaClick, Function0 onBackClick) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(primaryButtonClick, "primaryButtonClick");
        Intrinsics.checkNotNullParameter(secondaryButtonClick, "secondaryButtonClick");
        Intrinsics.checkNotNullParameter(closeButtonClick, "closeButtonClick");
        Intrinsics.checkNotNullParameter(onGreyAreaClick, "onGreyAreaClick");
        Intrinsics.checkNotNullParameter(onBackClick, "onBackClick");
        String string = context.getString(Gyx10a.upi_aotp_token_fail_header);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = context.getString(Gyx10a.upi_aotp_token_fail_sub_header);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        XbU7b xbU7b = XbU7b.ERROR;
        int i10 = net.one97.paytm.upi.Lx1jI.ic_upi_aotp_aadhar;
        String string3 = context.getString(Gyx10a.upi_aotp_token_fail_primary_cta);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        ButtonDetails buttonDetails = new ButtonDetails(string3, N1vNRFSd.WITH_BACKGROUND, primaryButtonClick);
        String string4 = context.getString(Gyx10a.upi_aotp_token_fail_secondary_cta);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        return new AOTPBottomSheetDetails(string, string2, xbU7b, i10, buttonDetails, new ButtonDetails(string4, N1vNRFSd.WITH_BORDER, secondaryButtonClick), true, closeButtonClick, true, onBackClick, onGreyAreaClick, true);
    }

    public final AOTPBottomSheetDetails zDWsfFRp(Context context, Function0 primaryButtonClick, Function0 secondaryButtonClick, Function0 closeButtonClick, Function0 onGreyAreaClick, Function0 onBackClick, String str, boolean z10, Function0 willDoItLaterClick) {
        ButtonDetails buttonDetails;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(primaryButtonClick, "primaryButtonClick");
        Intrinsics.checkNotNullParameter(secondaryButtonClick, "secondaryButtonClick");
        Intrinsics.checkNotNullParameter(closeButtonClick, "closeButtonClick");
        Intrinsics.checkNotNullParameter(onGreyAreaClick, "onGreyAreaClick");
        Intrinsics.checkNotNullParameter(onBackClick, "onBackClick");
        Intrinsics.checkNotNullParameter(willDoItLaterClick, "willDoItLaterClick");
        if (z10) {
            String string = Intrinsics.areEqual(str, "CREDIT") ? context.getString(Gyx10a.upi_aotp_primary_button_bank_no_response_cc) : context.getString(Gyx10a.upi_aotp_generate_OTP_fail_secondary_cta);
            Intrinsics.checkNotNull(string);
            buttonDetails = new ButtonDetails(string, N1vNRFSd.WITH_BORDER, secondaryButtonClick);
        } else {
            buttonDetails = new ButtonDetails(U080F.eLbhX59K(context), N1vNRFSd.WITH_BORDER, willDoItLaterClick);
        }
        String string2 = context.getString(Gyx10a.upi_aotp_generate_OTP_fail_header);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = context.getString(Gyx10a.upi_aotp_generate_OTP_fail_sub_header);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        XbU7b xbU7b = XbU7b.ERROR;
        int i10 = net.one97.paytm.upi.Lx1jI.ic_upi_aotp_aadhar;
        String string4 = context.getString(Gyx10a.upi_aotp_generate_OTP_fail_primary_cta);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        return new AOTPBottomSheetDetails(string2, string3, xbU7b, i10, new ButtonDetails(string4, N1vNRFSd.WITH_BACKGROUND, primaryButtonClick), buttonDetails, true, closeButtonClick, true, onBackClick, onGreyAreaClick, false, EmiUtil.EMI_PLAN_REQUEST_CODE, null);
    }

    public final AOTPBottomSheetDetails zPJpxWz(Context context, String subHeading, Function0 primaryButtonClick, Function0 secondaryButtonClick, Function0 closeButtonClick, Function0 onGreyAreaClick, Function0 onBackClick, String str, boolean z10, Function0 willDoItLaterClick) {
        ButtonDetails buttonDetails;
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(subHeading, "subHeading");
        Intrinsics.checkNotNullParameter(primaryButtonClick, "primaryButtonClick");
        Intrinsics.checkNotNullParameter(secondaryButtonClick, "secondaryButtonClick");
        Intrinsics.checkNotNullParameter(closeButtonClick, "closeButtonClick");
        Intrinsics.checkNotNullParameter(onGreyAreaClick, "onGreyAreaClick");
        Intrinsics.checkNotNullParameter(onBackClick, "onBackClick");
        Intrinsics.checkNotNullParameter(willDoItLaterClick, "willDoItLaterClick");
        if (z10) {
            String string = Intrinsics.areEqual(str, "CREDIT") ? context.getString(Gyx10a.upi_aotp_primary_button_bank_no_response_cc) : context.getString(Gyx10a.upi_aotp_secondary_button_incorrect_aadhar);
            Intrinsics.checkNotNull(string);
            buttonDetails = new ButtonDetails(string, N1vNRFSd.WITH_BORDER, secondaryButtonClick);
        } else {
            buttonDetails = new ButtonDetails(U080F.eLbhX59K(context), N1vNRFSd.WITH_BORDER, willDoItLaterClick);
        }
        String string2 = context.getString(Gyx10a.upi_aotp_heading_incorrect_aadhar);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        if (TextUtils.isEmpty(subHeading)) {
            String string3 = context.getString(Gyx10a.upi_aotp_subheading_incorrect_aadhar);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            str2 = string3;
        } else {
            str2 = subHeading;
        }
        XbU7b xbU7b = XbU7b.ERROR;
        int i10 = net.one97.paytm.upi.Lx1jI.ic_upi_aotp_aadhar;
        String string4 = context.getString(Gyx10a.upi_aotp_primary_button_incorrect_aadhar);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        return new AOTPBottomSheetDetails(string2, str2, xbU7b, i10, new ButtonDetails(string4, N1vNRFSd.WITH_BACKGROUND, primaryButtonClick), buttonDetails, true, closeButtonClick, true, onBackClick, onGreyAreaClick, false, EmiUtil.EMI_PLAN_REQUEST_CODE, null);
    }
}
