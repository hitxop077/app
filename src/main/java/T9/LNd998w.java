package T9;

import java.util.Comparator;
import kotlin.Pair;
import kotlin.comparisons.ComparisonsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LNd998w implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Integer intOrNull = StringsKt.toIntOrNull(StringsKt.replace$default(StringsKt.replace$default((String) ((Pair) obj).getFirst(), "classes", "", false, 4, (Object) null), ".dex", "", false, 4, (Object) null));
        Integer num = 0;
        if (intOrNull == null) {
            intOrNull = num;
        }
        Integer intOrNull2 = StringsKt.toIntOrNull(StringsKt.replace$default(StringsKt.replace$default((String) ((Pair) obj2).getFirst(), "classes", "", false, 4, (Object) null), ".dex", "", false, 4, (Object) null));
        return ComparisonsKt.compareValues(intOrNull, intOrNull2 != null ? intOrNull2 : 0);
    }
}
