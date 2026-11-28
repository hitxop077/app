package net.one97.paytm.searchv2.utils;

import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import com.paytm.utility.CustomTypefaceSpan;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class JQAVH {
    public static final JQAVH eszJ2B0a = new JQAVH();

    public final SpannableString eszJ2B0a(String str, String str2, Typeface typeface) {
        SpannableString spannableString = null;
        if (str != null && str.length() != 0 && str2 != null && !StringsKt.isBlank(str2)) {
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, str2, 0, true, 2, (Object) null);
            if (iIndexOf$default < 0) {
                return null;
            }
            int length = str2.length() + iIndexOf$default;
            spannableString = new SpannableString(str);
            spannableString.setSpan(typeface != null ? new CustomTypefaceSpan(typeface) : new StyleSpan(1), iIndexOf$default, length, 33);
        }
        return spannableString;
    }
}
