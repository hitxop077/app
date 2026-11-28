package androidx.camera.core.impl;

import android.util.Range;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class CuakH3s9 {
    public final D4KLUvX aXYSYCVY;
    public final JnxaAci dUI84;
    public final int eLbhX59K;
    public final List eszJ2B0a;
    public final List ivfTYNl;
    public final PGzD6265 oZ7qYn;
    public final boolean osx7Pl0E;
    public final boolean zDWsfFRp;
    public static final D4KLUvX.MY3jR rjljd6i = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.captureConfig.rotation", Integer.TYPE);
    public static final D4KLUvX.MY3jR zPJpxWz = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.captureConfig.jpegQuality", Integer.class);
    public static final D4KLUvX.MY3jR qLLw0g = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.captureConfig.resolvedFrameRate", Range.class);

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface AAnYcst {
        void eszJ2B0a(Ncz6mJ ncz6mJ, MY3jR mY3jR);
    }

    public CuakH3s9(List list, D4KLUvX d4KLUvX, int i10, boolean z10, List list2, boolean z11, JnxaAci jnxaAci, PGzD6265 pGzD6265) {
        this.eszJ2B0a = list;
        this.aXYSYCVY = d4KLUvX;
        this.eLbhX59K = i10;
        this.ivfTYNl = Collections.unmodifiableList(list2);
        this.osx7Pl0E = z11;
        this.dUI84 = jnxaAci;
        this.oZ7qYn = pGzD6265;
        this.zDWsfFRp = z10;
    }

    public static CuakH3s9 aXYSYCVY() {
        return new MY3jR().oZ7qYn();
    }

    public D4KLUvX dUI84() {
        return this.aXYSYCVY;
    }

    public List eLbhX59K() {
        return this.ivfTYNl;
    }

    public Range ivfTYNl() {
        Range range = (Range) this.aXYSYCVY.zDWsfFRp(qLLw0g, GAJbYy.eszJ2B0a);
        Objects.requireNonNull(range);
        return range;
    }

    public int oZ7qYn() {
        Integer num = (Integer) this.aXYSYCVY.zDWsfFRp(Ncz6mJ.egsKh, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    public int osx7Pl0E() {
        Object objZDWsfFRp = this.dUI84.zDWsfFRp("CAPTURE_CONFIG_ID_KEY");
        if (objZDWsfFRp == null) {
            return -1;
        }
        return ((Integer) objZDWsfFRp).intValue();
    }

    public int q1ORKN() {
        Integer num = (Integer) this.aXYSYCVY.zDWsfFRp(Ncz6mJ.ceTXybVl, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    public int qLLw0g() {
        return this.eLbhX59K;
    }

    public List rjljd6i() {
        return Collections.unmodifiableList(this.eszJ2B0a);
    }

    public boolean uTIfLNK0() {
        return this.osx7Pl0E;
    }

    public PGzD6265 zDWsfFRp() {
        return this.oZ7qYn;
    }

    public JnxaAci zPJpxWz() {
        return this.dUI84;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public MkXy0K3 aXYSYCVY;
        public Wl27nX2 dUI84;
        public int eLbhX59K;
        public final Set eszJ2B0a;
        public List ivfTYNl;
        public PGzD6265 oZ7qYn;
        public boolean osx7Pl0E;
        public boolean zDWsfFRp;

        public MY3jR() {
            this.eszJ2B0a = new HashSet();
            this.aXYSYCVY = B7jyquGm.zlPyDfl();
            this.eLbhX59K = -1;
            this.zDWsfFRp = false;
            this.ivfTYNl = new ArrayList();
            this.osx7Pl0E = false;
            this.dUI84 = Wl27nX2.dUI84();
        }

        public static MY3jR qLLw0g(CuakH3s9 cuakH3s9) {
            return new MY3jR(cuakH3s9);
        }

        public static MY3jR zPJpxWz(Ncz6mJ ncz6mJ) {
            AAnYcst aAnYcstMTWLV = ncz6mJ.mTWLV(null);
            if (aAnYcstMTWLV != null) {
                MY3jR mY3jR = new MY3jR();
                aAnYcstMTWLV.eszJ2B0a(ncz6mJ, mY3jR);
                return mY3jR;
            }
            throw new IllegalStateException("Implementation is missing option unpacker for " + ncz6mJ.jAM6dcNA(ncz6mJ.toString()));
        }

        public void aXYSYCVY(JnxaAci jnxaAci) {
            this.dUI84.osx7Pl0E(jnxaAci);
        }

        public void bsO5Vo(int i10) {
            this.eLbhX59K = i10;
        }

        public void c1pvtY(int i10) {
            if (i10 != 0) {
                zDWsfFRp(Ncz6mJ.ceTXybVl, Integer.valueOf(i10));
            }
        }

        public void dUI84(String str, Object obj) {
            this.dUI84.rjljd6i(str, obj);
        }

        public void eLbhX59K(NUIvmoc nUIvmoc) {
            if (this.ivfTYNl.contains(nUIvmoc)) {
                return;
            }
            this.ivfTYNl.add(nUIvmoc);
        }

        public void eszJ2B0a(Collection collection) {
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                eLbhX59K((NUIvmoc) it2.next());
            }
        }

        public void ivfTYNl(D4KLUvX d4KLUvX) {
            for (D4KLUvX.MY3jR mY3jR : d4KLUvX.dUI84()) {
                this.aXYSYCVY.zDWsfFRp(mY3jR, null);
                this.aXYSYCVY.uYRSwDm(mY3jR, d4KLUvX.oZ7qYn(mY3jR), d4KLUvX.eszJ2B0a(mY3jR));
            }
        }

        public void jAM6dcNA(int i10) {
            this.dUI84.rjljd6i("CAPTURE_CONFIG_ID_KEY", Integer.valueOf(i10));
        }

        public void mTWLV(PGzD6265 pGzD6265) {
            this.oZ7qYn = pGzD6265;
        }

        public void n84TFkA9(int i10) {
            if (i10 != 0) {
                zDWsfFRp(Ncz6mJ.egsKh, Integer.valueOf(i10));
            }
        }

        public CuakH3s9 oZ7qYn() {
            return new CuakH3s9(new ArrayList(this.eszJ2B0a), OTtpwH.baBvqf(this.aXYSYCVY), this.eLbhX59K, this.zDWsfFRp, new ArrayList(this.ivfTYNl), this.osx7Pl0E, JnxaAci.eLbhX59K(this.dUI84), this.oZ7qYn);
        }

        public void osx7Pl0E(BcXKTU bcXKTU) {
            this.eszJ2B0a.add(bcXKTU);
        }

        public void oyaOvpOs(boolean z10) {
            this.zDWsfFRp = z10;
        }

        public Range q1ORKN() {
            return (Range) this.aXYSYCVY.zDWsfFRp(CuakH3s9.qLLw0g, GAJbYy.eszJ2B0a);
        }

        public void rJCQt16(Range range) {
            zDWsfFRp(CuakH3s9.qLLw0g, range);
        }

        public void rjljd6i() {
            this.eszJ2B0a.clear();
        }

        public void rtsRj(D4KLUvX d4KLUvX) {
            this.aXYSYCVY = B7jyquGm.oFBLnx7(d4KLUvX);
        }

        public void sMxPLer(boolean z10) {
            this.osx7Pl0E = z10;
        }

        public Set uTIfLNK0() {
            return this.eszJ2B0a;
        }

        public int uYRSwDm() {
            return this.eLbhX59K;
        }

        public boolean yxejkub(NUIvmoc nUIvmoc) {
            return this.ivfTYNl.remove(nUIvmoc);
        }

        public void zDWsfFRp(D4KLUvX.MY3jR mY3jR, Object obj) {
            this.aXYSYCVY.f4bPf(mY3jR, obj);
        }

        public MY3jR(CuakH3s9 cuakH3s9) {
            HashSet hashSet = new HashSet();
            this.eszJ2B0a = hashSet;
            this.aXYSYCVY = B7jyquGm.zlPyDfl();
            this.eLbhX59K = -1;
            this.zDWsfFRp = false;
            this.ivfTYNl = new ArrayList();
            this.osx7Pl0E = false;
            this.dUI84 = Wl27nX2.dUI84();
            hashSet.addAll(cuakH3s9.eszJ2B0a);
            this.aXYSYCVY = B7jyquGm.oFBLnx7(cuakH3s9.aXYSYCVY);
            this.eLbhX59K = cuakH3s9.eLbhX59K;
            this.ivfTYNl.addAll(cuakH3s9.eLbhX59K());
            this.osx7Pl0E = cuakH3s9.uTIfLNK0();
            this.dUI84 = Wl27nX2.oZ7qYn(cuakH3s9.zPJpxWz());
            this.zDWsfFRp = cuakH3s9.zDWsfFRp;
        }
    }
}
