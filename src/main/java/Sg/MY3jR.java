package Sg;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final boolean eszJ2B0a(String str, String codesCsv) {
        Intrinsics.checkNotNullParameter(codesCsv, "codesCsv");
        if (str != null && !StringsKt.isBlank(str)) {
            List listSplit$default = StringsKt.split$default((CharSequence) codesCsv, new String[]{","}, false, 0, 6, (Object) null);
            if ((listSplit$default instanceof Collection) && listSplit$default.isEmpty()) {
                return false;
            }
            Iterator it2 = listSplit$default.iterator();
            while (it2.hasNext()) {
                if (Intrinsics.areEqual(StringsKt.trim((CharSequence) it2.next()).toString(), StringsKt.trim((CharSequence) str).toString())) {
                    return true;
                }
            }
        }
        return false;
    }
}
