package androidx.compose.ui.platform;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class QwG7ExJ {
    public final androidx.compose.runtime.collection.AAnYcst eszJ2B0a = new androidx.compose.runtime.collection.AAnYcst(new Reference[16], 0);
    public final ReferenceQueue aXYSYCVY = new ReferenceQueue();

    public final Object aXYSYCVY() {
        eszJ2B0a();
        while (this.eszJ2B0a.eImdmIyv()) {
            androidx.compose.runtime.collection.AAnYcst aAnYcst = this.eszJ2B0a;
            Object obj = ((Reference) aAnYcst.jdF33N(aAnYcst.bsO5Vo() - 1)).get();
            if (obj != null) {
                return obj;
            }
        }
        return null;
    }

    public final void eLbhX59K(Object obj) {
        eszJ2B0a();
        this.eszJ2B0a.eLbhX59K(new WeakReference(obj, this.aXYSYCVY));
    }

    public final void eszJ2B0a() {
        Reference referencePoll;
        do {
            referencePoll = this.aXYSYCVY.poll();
            if (referencePoll != null) {
                this.eszJ2B0a.nyeBEo(referencePoll);
            }
        } while (referencePoll != null);
    }
}
