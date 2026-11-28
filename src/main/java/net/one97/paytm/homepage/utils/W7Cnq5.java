package net.one97.paytm.homepage.utils;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class W7Cnq5 {
    public static final W7Cnq5 eszJ2B0a = new W7Cnq5();

    public final List aXYSYCVY(int[] muteHours, Context context) {
        Intrinsics.checkNotNullParameter(muteHours, "muteHours");
        List<Integer> listTake = ArraysKt.take(muteHours, 4);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
        int i10 = 0;
        for (Object obj : listTake) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            int iIntValue = ((Number) obj).intValue();
            arrayList.add(new Nd.W7Cnq5(i10, context != null ? eszJ2B0a.eszJ2B0a(context, iIntValue) : null, iIntValue, i10 == 0));
            i10 = i11;
        }
        return arrayList;
    }

    public final String eLbhX59K(Context context, Nd.W7Cnq5 option) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(option, "option");
        String strAXYSYCVY = option.aXYSYCVY();
        String string = strAXYSYCVY != null ? StringsKt.trim((CharSequence) strAXYSYCVY).toString() : null;
        if (string == null) {
            string = "";
        }
        return string.length() == 0 ? eszJ2B0a.eszJ2B0a(context, option.eszJ2B0a()) : string;
    }

    public final String eszJ2B0a(Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (i10 == -1) {
            String string = context.getResources().getString(p229he.JQAVH.jr_mute_always);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (i10 == 168) {
            String string2 = context.getResources().getString(p229he.JQAVH.jr_mute_week);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (i10 == 1) {
            String string3 = context.getResources().getString(p229he.JQAVH.jr_mute_hour);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        if (i10 % 24 != 0) {
            if (i10 < 24) {
                String string4 = context.getResources().getString(p229he.JQAVH.jr_home_mute_hours, String.valueOf(i10));
                Intrinsics.checkNotNull(string4);
                return string4;
            }
            String string5 = context.getResources().getString(p229he.JQAVH.jr_home_mute_hours, String.valueOf(i10));
            Intrinsics.checkNotNull(string5);
            return string5;
        }
        int i11 = i10 / 24;
        if (i11 == 1) {
            String string6 = context.getResources().getString(p229he.JQAVH.jr_mute_day);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            return string6;
        }
        String string7 = context.getResources().getString(p229he.JQAVH.jr_home_mute_days, String.valueOf(i11));
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        return string7;
    }
}
