package org.npci.upi.security.pinactivitycomponent.util;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ForegroundColorSpan;
import android.text.style.TypefaceSpan;
import java.util.ArrayList;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.npci.upi.security.pinactivitycomponent.R;
import p497q7.SFMiYa;
import z6zhp7pd.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class UIHelper {
    public static UIHelper OooO00o;

    /* JADX INFO: compiled from: Obfuscated */
    public static class CustomTypefaceSpan extends TypefaceSpan {
        public final Typeface OooO00o;

        public CustomTypefaceSpan(Typeface typeface) {
            super("");
            this.OooO00o = typeface;
        }

        public final void OooO00o(Paint paint, Typeface typeface) {
            Typeface typeface2 = paint.getTypeface();
            int style = (typeface2 == null ? 0 : typeface2.getStyle()) & (~typeface.getStyle());
            if ((style & 1) != 0) {
                paint.setFakeBoldText(true);
            }
            if ((style & 2) != 0) {
                paint.setTextSkewX(-0.25f);
            }
            paint.setTypeface(typeface);
        }

        @Override // android.text.style.TypefaceSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            OooO00o(textPaint, this.OooO00o);
        }

        @Override // android.text.style.TypefaceSpan, android.text.style.MetricAffectingSpan
        public void updateMeasureState(TextPaint textPaint) {
            OooO00o(textPaint, this.OooO00o);
        }
    }

    public static UIHelper OooO00o() {
        if (OooO00o == null) {
            OooO00o = new UIHelper();
        }
        return OooO00o;
    }

    public String OooO0O0(Context context, String str, String str2, String str3) {
        if (str2.equalsIgnoreCase("AADHAAR") && str3.equalsIgnoreCase("UIDFACE")) {
            return "";
        }
        if (str.equalsIgnoreCase("setBioAuth") && (str3.equalsIgnoreCase("initial") || str3.equalsIgnoreCase("rotate"))) {
            return "";
        }
        if (str.equalsIgnoreCase("pay") && str3.equalsIgnoreCase("DS")) {
            return "";
        }
        if (str.equalsIgnoreCase("pay") && str2.equalsIgnoreCase("ARQC") && str3.equalsIgnoreCase("SIGNATURE")) {
            return "";
        }
        return (str2.equalsIgnoreCase("PIN") || str.equalsIgnoreCase("changeMpin")) ? "PIN" : "EDITTEXT";
    }

    public String OooO0OO(Context context, String str, String str2, String str3, String str4) {
        if (str.equalsIgnoreCase("changeMpin") && str3.equalsIgnoreCase(CJRPGTransactionRequestUtils.PAYER_UPI_MPIN)) {
            return context.getResources().getString(R.string.title_enter_old_upi_pin);
        }
        if ((str.equalsIgnoreCase("setMpin") || str.equalsIgnoreCase("changeMpin")) && (str3.equalsIgnoreCase(CJRPGTransactionRequestUtils.PAYER_UPI_MPIN) || str3.equalsIgnoreCase("NMPIN"))) {
            return context.getResources().getString(R.string.title_enter_new_upi_pin);
        }
        if (str2.equalsIgnoreCase(SFMiYa.KEY_VAL_OTP) && str3.equalsIgnoreCase("AADHAAR")) {
            return context.getResources().getString(R.string.title_enter_aadhaar_otp);
        }
        if (str2.equalsIgnoreCase("PIN") && str3.equalsIgnoreCase("ATMPIN")) {
            return context.getResources().getString(R.string.title_enter_atm_pin);
        }
        if (str2.equalsIgnoreCase(SFMiYa.KEY_VAL_OTP) && str3.equalsIgnoreCase("SMS")) {
            return context.getResources().getString(R.string.npci_bank_otp_title, Integer.valueOf(Integer.parseInt(str4)));
        }
        if (str2.equalsIgnoreCase("PIN")) {
            return context.getResources().getString(R.string.title_enter_pin);
        }
        return str2.equalsIgnoreCase("pay") ? context.getResources().getString(R.string.title_pay) : "";
    }

    public SpannableString OooO00o(Context context, int i10, int i11, int i12, String str) {
        Typeface typefaceOZ7qYn = GU39Hcg.oZ7qYn(context, R.font.nunito_sans_10pt_bold);
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(i12), i10, i11, 33);
        spannableString.setSpan(new CustomTypefaceSpan(typefaceOZ7qYn), i10, i11, 33);
        return spannableString;
    }

    public String OooO00o(Context context, String str, String str2, String str3) {
        if (!str.equalsIgnoreCase("pay") && !str.equalsIgnoreCase("reqUserAuth") && !str.equalsIgnoreCase("reqBalEnq") && !str.equalsIgnoreCase("auth") && !str.equalsIgnoreCase("mandate")) {
            return "";
        }
        return context.getResources().getString(R.string.message_pay_info);
    }

    public String OooO0O0(Context context, String str, String str2, String str3, String str4) {
        if (str.equalsIgnoreCase("mandate")) {
            str4.getClass();
            switch (str4) {
                case "createMandatePay":
                case "create":
                case "liteCreate":
                    return context.getResources().getString(R.string.button_pay);
                case "modify":
                case "revoke":
                case "litePause":
                case "unpause":
                case "view":
                case "pause":
                case "reservePayCreate":
                case "reservePayModify":
                case "reservePayRevoke":
                case "transfer":
                case "liteModify":
                case "liteRevoke":
                case "circleModify":
                case "circleRevoke":
                case "liteUnpause":
                    return context.getResources().getString(R.string.button_done);
                case "circleCreate":
                    return context.getResources().getString(R.string.button_set);
                default:
                    return context.getResources().getString(R.string.button_next);
            }
        }
        if (!str.equalsIgnoreCase("pay") && !str.equalsIgnoreCase("auth") && !str.equalsIgnoreCase(SDKConstants.PUSH_FROM_COLLECT) && !str.equalsIgnoreCase("reqBalChk")) {
            if (str.equalsIgnoreCase("reqBalEnq")) {
                return context.getResources().getString(R.string.button_check);
            }
            if (!str.equalsIgnoreCase("setInternationalFlow") && !str.equalsIgnoreCase("reqUserAuth")) {
                return context.getResources().getString(R.string.button_next);
            }
            return context.getResources().getString(R.string.button_done);
        }
        return context.getResources().getString(R.string.button_pay);
    }

    public String OooO00o(Context context, String str, String str2, String str3, String str4) {
        if (str.equalsIgnoreCase("RE-ENTER PIN")) {
            return context.getResources().getString(R.string.alert_input_re_enter_pin);
        }
        if (str.equalsIgnoreCase("changeMpin") && str3.equalsIgnoreCase(CJRPGTransactionRequestUtils.PAYER_UPI_MPIN)) {
            return context.getResources().getString(R.string.alert_input_old_pin);
        }
        if ((!str.equalsIgnoreCase("setMpin") && !str.equalsIgnoreCase("changeMpin")) || (!str3.equalsIgnoreCase(CJRPGTransactionRequestUtils.PAYER_UPI_MPIN) && !str3.equalsIgnoreCase("NMPIN"))) {
            if (str2.equalsIgnoreCase(SFMiYa.KEY_VAL_OTP) && str3.equalsIgnoreCase("AADHAAR")) {
                return context.getResources().getString(R.string.alert_input_aadhaar_otp);
            }
            if (str2.equalsIgnoreCase("PIN") && str3.equalsIgnoreCase("ATMPIN")) {
                return context.getResources().getString(R.string.alert_input_atm_pin);
            }
            if (str2.equalsIgnoreCase(SFMiYa.KEY_VAL_OTP) && str3.equalsIgnoreCase("SMS")) {
                return context.getResources().getString(R.string.alert_input_bank_otp);
            }
            if (str2.equalsIgnoreCase("CARD") && str3.equalsIgnoreCase("CARDDETAILS") && str4.equalsIgnoreCase("4")) {
                return context.getResources().getString(R.string.alert_input_card_validity);
            }
            if (str2.equalsIgnoreCase("CARD") && str3.equalsIgnoreCase("CARDDETAILS")) {
                return context.getResources().getString(R.string.alert_input_debit_card);
            }
            if (str2.equalsIgnoreCase("PIN")) {
                return context.getResources().getString(R.string.alert_input_upi_pin);
            }
            return "";
        }
        return context.getResources().getString(R.string.alert_input_new_pin);
    }

    public Object OooO00o(ArrayList arrayList, int i10) {
        if (i10 < 0 || i10 >= arrayList.size()) {
            return null;
        }
        return arrayList.remove(i10);
    }

    public void OooO00o(ArrayList arrayList, int i10, Object obj) {
        if (i10 < 0 || i10 > arrayList.size()) {
            return;
        }
        arrayList.add(i10, obj);
    }
}
