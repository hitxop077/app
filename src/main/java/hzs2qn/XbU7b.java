package hzs2qn;

import java.util.ArrayList;
import java.util.List;
import wtq3v5k.Bv3FS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class XbU7b {
    public final List eszJ2B0a = new ArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final Bv3FS aXYSYCVY;
        public final Class eszJ2B0a;

        public MY3jR(Class cls, Bv3FS bv3FS) {
            this.eszJ2B0a = cls;
            this.aXYSYCVY = bv3FS;
        }

        public boolean eszJ2B0a(Class cls) {
            return this.eszJ2B0a.isAssignableFrom(cls);
        }
    }

    public synchronized Bv3FS aXYSYCVY(Class cls) {
        int size = this.eszJ2B0a.size();
        for (int i10 = 0; i10 < size; i10++) {
            MY3jR mY3jR = (MY3jR) this.eszJ2B0a.get(i10);
            if (mY3jR.eszJ2B0a(cls)) {
                return mY3jR.aXYSYCVY;
            }
        }
        return null;
    }

    public synchronized void eLbhX59K(Class cls, Bv3FS bv3FS) {
        this.eszJ2B0a.add(0, new MY3jR(cls, bv3FS));
    }

    public synchronized void eszJ2B0a(Class cls, Bv3FS bv3FS) {
        this.eszJ2B0a.add(new MY3jR(cls, bv3FS));
    }
}
