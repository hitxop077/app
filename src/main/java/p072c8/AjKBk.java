package p072c8;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.TypedValue;
import com.paytmbank.contactDiscovery.contact.activity.PBWebViewActivity;
import com.paytmbank.contactDiscovery.contact.communicator.ContactCommManager;
import com.paytmbank.contactDiscovery.contact.communicator.ContactInterface;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AjKBk {
    public static final String aXYSYCVY;
    public static final AjKBk eszJ2B0a = new AjKBk();

    static {
        String simpleName = AjKBk.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        aXYSYCVY = simpleName;
    }

    public final String aXYSYCVY(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            return "";
        }
        String strValueOf = String.valueOf(oZ7qYn(str));
        if (strValueOf.length() <= 10) {
            return strValueOf;
        }
        String string = context.getString(CWlPQz9u.mobile_number_prefix_91);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        int i10 = 2;
        if (StringsKt.startsWith$default(strValueOf, string, false, 2, (Object) null)) {
            i10 = 3;
        } else {
            String string2 = context.getString(CWlPQz9u.mobile_number_prefix_91_without_plus);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            if (!StringsKt.startsWith$default(strValueOf, string2, false, 2, (Object) null)) {
                String string3 = context.getString(CWlPQz9u.mobile_number_prefix_0);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                i10 = StringsKt.startsWith$default(strValueOf, string3, false, 2, (Object) null) ? 1 : 0;
            }
        }
        String strSubstring = strValueOf.substring(i10);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        int length = strSubstring.length() - 1;
        int i11 = 0;
        boolean z10 = false;
        while (i11 <= length) {
            boolean z11 = Intrinsics.compare((int) strSubstring.charAt(!z10 ? i11 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i11++;
            } else {
                z10 = true;
            }
        }
        return new Regex(" ").replace(strSubstring.subSequence(i11, length + 1).toString(), "");
    }

    public final String dUI84(String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        return new Regex("^0+(?!$)").replaceFirst(query, "");
    }

    public final void eLbhX59K(Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) PBWebViewActivity.class);
        ContactInterface contactDiscoveryCommunicator = ContactCommManager.getContactDiscoveryCommunicator();
        String strValueOf = String.valueOf(contactDiscoveryCommunicator != null ? contactDiscoveryCommunicator.getStringFromGTM("pbSyncContactConcentPageURL", "https://kyc.paytmbank.com/kyc/tnc/get/1002") : null);
        if (TextUtils.isEmpty(strValueOf)) {
            strValueOf = "https://kyc.paytmbank.com/kyc/tnc/get/1000";
        }
        intent.putExtra("url", strValueOf);
        intent.putExtra("KEY_HIDE_TITLE", z10);
        context.startActivity(intent);
    }

    public final int eszJ2B0a(float f10, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) TypedValue.applyDimension(1, f10, context.getResources().getDisplayMetrics());
    }

    public final boolean ivfTYNl(String mobileNumber) {
        Intrinsics.checkNotNullParameter(mobileNumber, "mobileNumber");
        return Pattern.compile("^([6,7,8,9]{1}+[0-9]{9})$").matcher(mobileNumber).find();
    }

    public final String oZ7qYn(String number) {
        Intrinsics.checkNotNullParameter(number, "number");
        if (TextUtils.isEmpty(number)) {
            return number;
        }
        int length = number.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = Intrinsics.compare((int) number.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        return new Regex(" ").replace(new Regex("[^\\d+]").replace(number.subSequence(i10, length + 1).toString(), ""), "");
    }

    public final boolean osx7Pl0E(String vpa) {
        Intrinsics.checkNotNullParameter(vpa, "vpa");
        if (TextUtils.isEmpty(vpa) || vpa.length() > 249) {
            return false;
        }
        if (!new Regex("[0-9]+").matches(vpa) || vpa.length() < 10 || vpa.length() > 12) {
            return StringsKt.contains$default((CharSequence) vpa, (CharSequence) "@", false, 2, (Object) null);
        }
        return false;
    }

    public final String rjljd6i(String words) {
        char cCharAt;
        Intrinsics.checkNotNullParameter(words, "words");
        int length = words.length();
        String str = "";
        boolean z10 = false;
        for (int i10 = 0; i10 < length; i10++) {
            if (z10) {
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String upperCase = words.toUpperCase(locale);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                cCharAt = upperCase.charAt(i10);
            } else if (i10 == 0) {
                Locale locale2 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                String upperCase2 = words.toUpperCase(locale2);
                Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                cCharAt = upperCase2.charAt(i10);
            } else {
                Locale locale3 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale3, "getDefault(...)");
                String lowerCase = words.toLowerCase(locale3);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                cCharAt = lowerCase.charAt(i10);
            }
            str = str + cCharAt;
            z10 = words.charAt(i10) == ' ';
        }
        return str;
    }

    public final boolean zDWsfFRp(String pastedText) {
        Intrinsics.checkNotNullParameter(pastedText, "pastedText");
        return new Regex(".*[a-zA-Z]+.*").matches(pastedText);
    }
}
