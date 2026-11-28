package net.one97.paytm.passbook.v2.util;

import android.content.Context;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class VVpVRy {
    public static final VVpVRy eszJ2B0a = new VVpVRy();
    public static final Regex aXYSYCVY = new Regex("^([A-Z]{2,})");
    public static final int eLbhX59K = 8;

    public static final CharSequence osx7Pl0E(MatchResult match) {
        Intrinsics.checkNotNullParameter(match, "match");
        char[] charArray = match.getValue().toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        return ArraysKt.joinToString$default(charArray, (CharSequence) " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    public final String aXYSYCVY(String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        if (line.length() == 0) {
            return line;
        }
        return net.one97.paytm.passbook.utility.AAnYcst.eszJ2B0a.zDWsfFRp(new Regex("(?i)\\bA/c\\b").replace(new Regex("(?i)A/c\\s*No\\.?\\s*:?\\s*").replace(line, "Account number "), p497q7.SFMiYa.WISH_LIST_SOURCE_ACCOUNT));
    }

    public final boolean dUI84(String str) {
        return Intrinsics.areEqual(str, "UPI_CREDIT_LINE_POSTPAID_ONBOARDING") || Intrinsics.areEqual(str, "UPI_CIRCLE_ONBOARDING") || Intrinsics.areEqual(str, "ADD_UPI_CREDIT_ACCOUNT");
    }

    public final String eLbhX59K(Context context, String str, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(zDWsfFRp(str, z10));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final String ivfTYNl(String displayName) {
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        String string = StringsKt.trim((CharSequence) displayName).toString();
        return StringsKt.isBlank(string) ? displayName : aXYSYCVY.replace(string, new Function1() { // from class: net.one97.paytm.passbook.v2.util.Bv3FS
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VVpVRy.osx7Pl0E((MatchResult) obj);
            }
        });
    }

    public final int zDWsfFRp(String str, boolean z10) {
        if (Intrinsics.areEqual(str, "ADD_UPI_ACCOUNT") || Intrinsics.areEqual(str, "ZERO_UPI_STATE_ADD_ACCOUNT")) {
            return net.one97.paytm.passbook.Gyx10a.pb_add_ac_on_upi;
        }
        if (z10 && Intrinsics.areEqual(str, "UPI_CREDIT_LINE_POSTPAID_ONBOARDING")) {
            return net.one97.paytm.passbook.Gyx10a.pb_add_paytm_postpaid;
        }
        if (z10 && Intrinsics.areEqual(str, "UPI_CIRCLE_ONBOARDING")) {
            return net.one97.paytm.passbook.Gyx10a.pb_setup_pocket_money;
        }
        if (z10 && Intrinsics.areEqual(str, "ADD_UPI_CREDIT_ACCOUNT")) {
            return net.one97.paytm.passbook.Gyx10a.pb_add_rupay_credit_card;
        }
        return Intrinsics.areEqual(str, "ADD_UPI_CREDIT_ACCOUNT") ? net.one97.paytm.passbook.Gyx10a.pb_add_rupay_cc : net.one97.paytm.passbook.Gyx10a.pb_fb_add_account;
    }
}
