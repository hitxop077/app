package B0;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class NUIvmoc extends PhantomReference implements MY3jR.InterfaceC0009MY3jR {
    public final Runnable aXYSYCVY;
    public final Set eszJ2B0a;

    public /* synthetic */ NUIvmoc(Object obj, ReferenceQueue referenceQueue, Set set, Runnable runnable, Gyx10a gyx10a) {
        super(obj, referenceQueue);
        this.eszJ2B0a = set;
        this.aXYSYCVY = runnable;
    }

    @Override // B0.MY3jR.InterfaceC0009MY3jR
    public final void eszJ2B0a() {
        if (this.eszJ2B0a.remove(this)) {
            clear();
            this.aXYSYCVY.run();
        }
    }
}
