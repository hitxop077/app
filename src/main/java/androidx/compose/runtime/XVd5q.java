package androidx.compose.runtime;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XVd5q {
    public Object eLbhX59K;
    public final AtomicReference eszJ2B0a = new AtomicReference(androidx.compose.runtime.internal.HicDZW.eszJ2B0a());
    public final Object aXYSYCVY = new Object();

    public final void aXYSYCVY(Object obj) {
        long id2 = Thread.currentThread().getId();
        if (id2 == AAnYcst.ivfTYNl()) {
            this.eLbhX59K = obj;
            return;
        }
        synchronized (this.aXYSYCVY) {
            androidx.compose.runtime.internal.GU39Hcg gU39Hcg = (androidx.compose.runtime.internal.GU39Hcg) this.eszJ2B0a.get();
            if (gU39Hcg.zDWsfFRp(id2, obj)) {
                return;
            }
            this.eszJ2B0a.set(gU39Hcg.eLbhX59K(id2, obj));
            Unit unit = Unit.INSTANCE;
        }
    }

    public final Object eszJ2B0a() {
        long id2 = Thread.currentThread().getId();
        return id2 == AAnYcst.ivfTYNl() ? this.eLbhX59K : ((androidx.compose.runtime.internal.GU39Hcg) this.eszJ2B0a.get()).aXYSYCVY(id2);
    }
}
