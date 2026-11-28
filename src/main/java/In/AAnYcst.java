package In;

import easypay.manager.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p497q7.SFMiYa;
import p524r4.SuggestionCacheConfig;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static final Map aXYSYCVY = MapsKt.mapOf(TuplesKt.to("Jan", 1), TuplesKt.to("Feb", 2), TuplesKt.to("Mar", 3), TuplesKt.to("Apr", 4), TuplesKt.to("May", 5), TuplesKt.to("Jun", 6), TuplesKt.to("Jul", 7), TuplesKt.to("Aug", 8), TuplesKt.to("Sep", 9), TuplesKt.to("Oct", 10), TuplesKt.to("Nov", 11), TuplesKt.to("Dec", 12));

    public final boolean aXYSYCVY(String str, long j10) {
        if (str == null || str.length() == 0) {
            return false;
        }
        Long lELbhX59K = eLbhX59K(str);
        return lELbhX59K == null || lELbhX59K.longValue() - j10 <= 0;
    }

    public final Long eLbhX59K(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) value).toString(), new String[]{" "}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSplit$default) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() < 6) {
                return null;
            }
            int i10 = Integer.parseInt((String) arrayList.get(1));
            Integer num = (Integer) aXYSYCVY.get(arrayList.get(2));
            if (num != null) {
                int iIntValue = num.intValue();
                int i11 = Integer.parseInt((String) arrayList.get(3));
                List listSplit$default2 = StringsKt.split$default((CharSequence) arrayList.get(4), new String[]{SFMiYa.COLON}, false, 0, 6, (Object) null);
                if (listSplit$default2.size() < 3) {
                    return null;
                }
                return Long.valueOf(((eszJ2B0a(i11, iIntValue, i10) * SuggestionCacheConfig.DEFAULT_TTL_SECONDS) + (((long) Integer.parseInt((String) listSplit$default2.get(0))) * 3600) + (((long) Integer.parseInt((String) listSplit$default2.get(1))) * 60) + ((long) Integer.parseInt((String) listSplit$default2.get(2)))) * 1000);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final long eszJ2B0a(int i10, int i11, int i12) {
        if (i11 <= 2) {
            i10--;
        }
        int i13 = (i10 >= 0 ? i10 : i10 - 399) / 400;
        long j10 = i10 - (i13 * 400);
        return ((((long) i13) * ((long) 146097)) + ((((((long) 365) * j10) + (j10 / ((long) 4))) - (j10 / ((long) 100))) + ((long) ((((((i11 > 2 ? i11 - 3 : i11 + 9) * Constants.ACTION_REMOVE_NB_LAYOUT) + 2) / 5) + i12) - 1)))) - ((long) 719468);
    }
}
