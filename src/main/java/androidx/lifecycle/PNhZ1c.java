package androidx.lifecycle;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class PNhZ1c {
    public final Map eszJ2B0a = new LinkedHashMap();

    public final Q5YIo aXYSYCVY(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (Q5YIo) this.eszJ2B0a.get(key);
    }

    public final Set eLbhX59K() {
        return new HashSet(this.eszJ2B0a.keySet());
    }

    public final void eszJ2B0a() {
        Iterator it2 = this.eszJ2B0a.values().iterator();
        while (it2.hasNext()) {
            ((Q5YIo) it2.next()).clear$lifecycle_viewmodel_release();
        }
        this.eszJ2B0a.clear();
    }

    public final void zDWsfFRp(String key, Q5YIo viewModel) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Q5YIo q5YIo = (Q5YIo) this.eszJ2B0a.put(key, viewModel);
        if (q5YIo != null) {
            q5YIo.clear$lifecycle_viewmodel_release();
        }
    }
}
