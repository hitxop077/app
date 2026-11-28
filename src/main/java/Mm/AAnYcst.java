package Mm;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AAnYcst {
    public static final boolean aXYSYCVY(String str, Integer num, String str2) {
        if (TextUtils.isEmpty(str) || !TextUtils.isDigitsOnly(str)) {
            return false;
        }
        if (eszJ2B0a(str2, str)) {
            return true;
        }
        return eLbhX59K(num, str);
    }

    public static final boolean eLbhX59K(Integer num, String str) {
        Long longOrNull;
        if (num != null && num.intValue() >= 0) {
            if (num.intValue() == 100) {
                return true;
            }
            if (((str == null || (longOrNull = StringsKt.toLongOrNull(str)) == null) ? 0L : longOrNull.longValue()) % ((long) 100) <= num.intValue()) {
                return true;
            }
        }
        return false;
    }

    public static final boolean eszJ2B0a(String str, String str2) {
        if (str == null || str.length() == 0) {
            return false;
        }
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it2.next()).toString());
        }
        return CollectionsKt.contains(arrayList, str2);
    }
}
