package z4fg5;

import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 {
    public final LinkedHashMap eszJ2B0a;

    public RFQ3AA8(int i10, float f10) {
        this.eszJ2B0a = new LinkedHashMap(i10, f10, true);
    }

    public final Set aXYSYCVY() {
        Set setEntrySet = this.eszJ2B0a.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "map.entries");
        return setEntrySet;
    }

    public final boolean eLbhX59K() {
        return this.eszJ2B0a.isEmpty();
    }

    public final Object eszJ2B0a(Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.eszJ2B0a.get(key);
    }

    public final Object ivfTYNl(Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.eszJ2B0a.remove(key);
    }

    public final Object zDWsfFRp(Object key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return this.eszJ2B0a.put(key, value);
    }
}
