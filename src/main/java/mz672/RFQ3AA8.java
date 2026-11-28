package mz672;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 {
    public final ArrayList eszJ2B0a = new ArrayList();

    public final void aXYSYCVY() {
        for (int lastIndex = CollectionsKt.getLastIndex(this.eszJ2B0a); -1 < lastIndex; lastIndex--) {
            ((AAnYcst) this.eszJ2B0a.get(lastIndex)).eszJ2B0a();
        }
    }

    public final void eLbhX59K(AAnYcst listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.eszJ2B0a.remove(listener);
    }

    public final void eszJ2B0a(AAnYcst listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.eszJ2B0a.add(listener);
    }
}
