package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class O5Z56VT6 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends NUIvmoc {
        public final List eszJ2B0a = new ArrayList();

        public MY3jR(List list) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                NUIvmoc nUIvmoc = (NUIvmoc) it2.next();
                if (!(nUIvmoc instanceof AAnYcst)) {
                    this.eszJ2B0a.add(nUIvmoc);
                }
            }
        }

        @Override // androidx.camera.core.impl.NUIvmoc
        public void aXYSYCVY(int i10, PGzD6265 pGzD6265) {
            Iterator it2 = this.eszJ2B0a.iterator();
            while (it2.hasNext()) {
                ((NUIvmoc) it2.next()).aXYSYCVY(i10, pGzD6265);
            }
        }

        @Override // androidx.camera.core.impl.NUIvmoc
        public void eLbhX59K(int i10, AXWzg4r aXWzg4r) {
            Iterator it2 = this.eszJ2B0a.iterator();
            while (it2.hasNext()) {
                ((NUIvmoc) it2.next()).eLbhX59K(i10, aXWzg4r);
            }
        }

        @Override // androidx.camera.core.impl.NUIvmoc
        public void eszJ2B0a(int i10) {
            Iterator it2 = this.eszJ2B0a.iterator();
            while (it2.hasNext()) {
                ((NUIvmoc) it2.next()).eszJ2B0a(i10);
            }
        }

        public List ivfTYNl() {
            return this.eszJ2B0a;
        }

        @Override // androidx.camera.core.impl.NUIvmoc
        public void zDWsfFRp(int i10) {
            Iterator it2 = this.eszJ2B0a.iterator();
            while (it2.hasNext()) {
                ((NUIvmoc) it2.next()).zDWsfFRp(i10);
            }
        }
    }

    public static NUIvmoc aXYSYCVY(NUIvmoc... nUIvmocArr) {
        return eszJ2B0a(Arrays.asList(nUIvmocArr));
    }

    public static NUIvmoc eLbhX59K() {
        return new AAnYcst();
    }

    public static NUIvmoc eszJ2B0a(List list) {
        if (list.isEmpty()) {
            return eLbhX59K();
        }
        return list.size() == 1 ? (NUIvmoc) list.get(0) : new MY3jR(list);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends NUIvmoc {
        @Override // androidx.camera.core.impl.NUIvmoc
        public void zDWsfFRp(int i10) {
        }

        @Override // androidx.camera.core.impl.NUIvmoc
        public void aXYSYCVY(int i10, PGzD6265 pGzD6265) {
        }

        @Override // androidx.camera.core.impl.NUIvmoc
        public void eLbhX59K(int i10, AXWzg4r aXWzg4r) {
        }
    }
}
