package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR implements XbU7b {
    public final List aXYSYCVY = new ArrayList();
    public Object eLbhX59K;
    public final Object eszJ2B0a;

    public MY3jR(Object obj) {
        this.eszJ2B0a = obj;
        this.eLbhX59K = obj;
    }

    @Override // androidx.compose.runtime.XbU7b
    public Object aXYSYCVY() {
        return this.eLbhX59K;
    }

    @Override // androidx.compose.runtime.XbU7b
    public final void clear() {
        this.aXYSYCVY.clear();
        q1ORKN(this.eszJ2B0a);
        qLLw0g();
    }

    @Override // androidx.compose.runtime.XbU7b
    public void oZ7qYn(Object obj) {
        this.aXYSYCVY.add(aXYSYCVY());
        q1ORKN(obj);
    }

    public void q1ORKN(Object obj) {
        this.eLbhX59K = obj;
    }

    public abstract void qLLw0g();

    @Override // androidx.compose.runtime.XbU7b
    public void rjljd6i() {
        if (this.aXYSYCVY.isEmpty()) {
            CpUzy.aXYSYCVY("empty stack");
        }
        List list = this.aXYSYCVY;
        q1ORKN(list.remove(list.size() - 1));
    }

    public final Object zPJpxWz() {
        return this.eszJ2B0a;
    }
}
