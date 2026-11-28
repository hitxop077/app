package net.one97.paytm.home.threePWebView;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static final Regex aXYSYCVY = new Regex("(?i)<br\\s*/?>");
    public static final int eLbhX59K = 8;

    public final List eszJ2B0a(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return CollectionsKt.emptyList();
        }
        List listSplit$default = Regex.split$default(aXYSYCVY, str, 0, 2, null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it2.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }
}
