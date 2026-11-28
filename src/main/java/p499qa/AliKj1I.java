package p499qa;

import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AliKj1I {
    public static final LksRT6 eLbhX59K(LksRT6 lksRT6, LksRT6 builder) {
        Intrinsics.checkNotNullParameter(lksRT6, "<this>");
        Intrinsics.checkNotNullParameter(builder, "builder");
        for (Map.Entry entry : builder.entries()) {
            lksRT6.eLbhX59K((String) entry.getKey(), (List) entry.getValue());
        }
        return lksRT6;
    }

    public static final int ivfTYNl(Set set, int i10) {
        return (i10 * 31) + set.hashCode();
    }

    public static final boolean zDWsfFRp(Set set, Set set2) {
        return Intrinsics.areEqual(set, set2);
    }
}
