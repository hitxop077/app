package Fi;

import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class LNd998w {
    public final HashSet eszJ2B0a = new HashSet();

    public final void aXYSYCVY(String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.eszJ2B0a.add(action);
    }

    public final Iterator eszJ2B0a() {
        Iterator it2 = this.eszJ2B0a.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        return it2;
    }
}
