package p596tg;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final boolean aXYSYCVY(String str, String str2) {
        return (str2 == null || StringsKt.isBlank(str2) || StringsKt.startsWith$default(str2, "99.", false, 2, (Object) null) || str == null || StringsKt.isBlank(str) || eszJ2B0a(str, str2) < 0) ? false : true;
    }

    public final int eszJ2B0a(String str, String str2) throws IOException {
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it2 = listSplit$default.iterator();
        while (true) {
            int iIntValue = 0;
            if (!it2.hasNext()) {
                break;
            }
            String str3 = (String) it2.next();
            StringBuilder sb2 = new StringBuilder();
            int length = str3.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = str3.charAt(i10);
                if (Character.isDigit(cCharAt)) {
                    sb2.append(cCharAt);
                }
            }
            Integer intOrNull = StringsKt.toIntOrNull(sb2.toString());
            if (intOrNull != null) {
                iIntValue = intOrNull.intValue();
            }
            arrayList.add(Integer.valueOf(iIntValue));
        }
        List<String> listSplit$default2 = StringsKt.split$default((CharSequence) str2, new String[]{"."}, false, 0, 6, (Object) null);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default2, 10));
        for (String str4 : listSplit$default2) {
            StringBuilder sb3 = new StringBuilder();
            int length2 = str4.length();
            for (int i11 = 0; i11 < length2; i11++) {
                char cCharAt2 = str4.charAt(i11);
                if (Character.isDigit(cCharAt2)) {
                    sb3.append(cCharAt2);
                }
            }
            Integer intOrNull2 = StringsKt.toIntOrNull(sb3.toString());
            arrayList2.add(Integer.valueOf(intOrNull2 != null ? intOrNull2.intValue() : 0));
        }
        int iMax = Math.max(arrayList.size(), arrayList2.size());
        int i12 = 0;
        while (i12 < iMax) {
            int iIntValue2 = ((Number) ((i12 < 0 || i12 >= arrayList.size()) ? 0 : arrayList.get(i12))).intValue();
            int iIntValue3 = ((Number) ((i12 < 0 || i12 >= arrayList2.size()) ? 0 : arrayList2.get(i12))).intValue();
            if (iIntValue2 != iIntValue3) {
                return Intrinsics.compare(iIntValue2, iIntValue3);
            }
            i12++;
        }
        return 0;
    }
}
