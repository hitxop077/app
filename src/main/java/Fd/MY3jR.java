package Fd;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final List aXYSYCVY(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        List listELbhX59K = eLbhX59K(raw);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listELbhX59K) {
            if (eszJ2B0a.eszJ2B0a((String) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List eLbhX59K(String str) {
        String string = StringsKt.trim((CharSequence) str).toString();
        if (string.length() == 0) {
            return CollectionsKt.emptyList();
        }
        if (StringsKt.startsWith$default(string, "[", false, 2, (Object) null) && StringsKt.endsWith$default(string, "]", false, 2, (Object) null)) {
            string = string.substring(1, string.length() - 1);
            Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
        }
        List listSplit$default = StringsKt.split$default((CharSequence) string, new char[]{','}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) StringsKt.removeSurrounding(StringsKt.trim((CharSequence) it2.next()).toString(), (CharSequence) "\"")).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public final boolean eszJ2B0a(String str) {
        if (StringsKt.startsWith$default(str, "https://", false, 2, (Object) null)) {
            return str.length() > 8;
        }
        return StringsKt.startsWith$default(str, "//", false, 2, (Object) null) && str.length() > 2;
    }
}
