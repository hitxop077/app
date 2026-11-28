package net.one97.paytm.searchv2.utils;

import android.graphics.Typeface;
import android.text.SpannableString;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    public final SpannableString eszJ2B0a(String primary, String secondary, Typeface typeface) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(secondary, "secondary");
        String str = primary + " " + secondary;
        SpannableString spannableString = new SpannableString(str);
        int length = primary.length() + 1;
        int length2 = str.length();
        if (length >= length2) {
            return spannableString;
        }
        spannableString.setSpan(new RFQ3AA8(typeface), length, length2, 33);
        return spannableString;
    }
}
