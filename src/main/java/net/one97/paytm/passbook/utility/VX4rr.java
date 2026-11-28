package net.one97.paytm.passbook.utility;

import android.content.Context;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class VX4rr {
    public static final VX4rr eszJ2B0a = new VX4rr();

    public final String aXYSYCVY(Context context, String monthTitle, Mg.VVpVRy headerSummary) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(monthTitle, "monthTitle");
        Intrinsics.checkNotNullParameter(headerSummary, "headerSummary");
        String string = context.getString(net.one97.paytm.passbook.Gyx10a.a11y_monthly_spend_header, monthTitle, zDWsfFRp(context, headerSummary), eszJ2B0a(context, headerSummary.eszJ2B0a()));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final String dUI84(Context context, net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.RFQ3AA8 tagData) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tagData, "tagData");
        Double dELbhX59K = tagData.eLbhX59K();
        String strEszJ2B0a = eszJ2B0a(context, dELbhX59K != null ? dELbhX59K.doubleValue() : 0.0d);
        String string = context.getString(tagData.ivfTYNl() ? net.one97.paytm.passbook.Gyx10a.pb_received : net.one97.paytm.passbook.Gyx10a.pb_spent);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = context.getString(net.one97.paytm.passbook.Gyx10a.a11y_tag_category_item, tagData.aXYSYCVY(), eLbhX59K(context, tagData.zDWsfFRp()), strEszJ2B0a, string);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    public final String eLbhX59K(Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (i10 <= 1) {
            String string = context.getString(net.one97.paytm.passbook.Gyx10a.pb_tag_one_payment, Integer.valueOf(i10));
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = context.getString(net.one97.paytm.passbook.Gyx10a.pb_tag_n_payment, Integer.valueOf(i10));
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    public final String eszJ2B0a(Context context, double d10) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        String strOsx7Pl0E = NUIvmoc.osx7Pl0E(d10);
        if (strOsx7Pl0E == null) {
            strOsx7Pl0E = "0";
        }
        AAnYcst aAnYcst = AAnYcst.eszJ2B0a;
        StringBuilder sb2 = new StringBuilder();
        int length = strOsx7Pl0E.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = strOsx7Pl0E.charAt(i10);
            if (!CharsKt.isWhitespace(cCharAt)) {
                sb2.append(cCharAt);
            }
        }
        return aAnYcst.eLbhX59K(StringsKt.replace(sb2.toString(), "₹", "", true));
    }

    public final String ivfTYNl(Context context, Mg.VVpVRy item) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        String strZDWsfFRp = zDWsfFRp(context, item);
        String strEszJ2B0a = eszJ2B0a(context, item.eszJ2B0a());
        if (item.osx7Pl0E() > 0) {
            String string = context.getString(net.one97.paytm.passbook.Gyx10a.a11y_spend_summary_slot, strZDWsfFRp, strEszJ2B0a, eLbhX59K(context, item.osx7Pl0E()));
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = context.getString(net.one97.paytm.passbook.Gyx10a.a11y_spend_summary_slot_no_count, strZDWsfFRp, strEszJ2B0a);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    public final String osx7Pl0E(Context context, Mg.VVpVRy left, Mg.VVpVRy right, Integer num) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(left, "left");
        Intrinsics.checkNotNullParameter(right, "right");
        String string = context.getString(net.one97.paytm.passbook.Gyx10a.a11y_spend_summary_card, ivfTYNl(context, left), ivfTYNl(context, right));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (num != null) {
            String str = string + " " + context.getString(num.intValue());
            if (str != null) {
                return str;
            }
        }
        return string;
    }

    public final String zDWsfFRp(Context context, Mg.VVpVRy item) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.ivfTYNl() == -1) {
            return item.eLbhX59K();
        }
        String string = context.getString(item.ivfTYNl());
        Intrinsics.checkNotNull(string);
        return string;
    }
}
