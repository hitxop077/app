package androidx.camera.core;

import android.media.ImageReader;
import android.util.LongSparseArray;
import android.view.Surface;
import androidx.camera.core.impl.IGmZk;
import androidx.camera.core.impl.NUIvmoc;
import androidx.camera.core.impl.PGzD6265;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import nuw20tz.BcXKTU;
import nuw20tz.FtzTzIH2;
import nuw20tz.Q5YIo;
import p021ai.protectt.app.security.attestation.RkpDetection;
import wodoxfe.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class N1vNRFSd implements IGmZk, AAnYcst.MY3jR {
    public NUIvmoc aXYSYCVY;
    public IGmZk.MY3jR dUI84;
    public int eLbhX59K;
    public final Object eszJ2B0a;
    public boolean ivfTYNl;
    public Executor oZ7qYn;
    public final IGmZk osx7Pl0E;
    public final List q1ORKN;
    public int qLLw0g;
    public final LongSparseArray rjljd6i;
    public final List uTIfLNK0;
    public IGmZk.MY3jR zDWsfFRp;
    public final LongSparseArray zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends NUIvmoc {
        public MY3jR() {
        }

        @Override // androidx.camera.core.impl.NUIvmoc
        public void aXYSYCVY(int i10, PGzD6265 pGzD6265) {
            super.aXYSYCVY(i10, pGzD6265);
            N1vNRFSd.this.rJCQt16(pGzD6265);
        }
    }

    public N1vNRFSd(int i10, int i11, int i12, int i13) {
        this(zPJpxWz(i10, i11, i12, i13));
    }

    public static /* synthetic */ void oZ7qYn(N1vNRFSd n1vNRFSd, IGmZk.MY3jR mY3jR) {
        n1vNRFSd.getClass();
        mY3jR.eszJ2B0a(n1vNRFSd);
    }

    public static /* synthetic */ void rjljd6i(N1vNRFSd n1vNRFSd, IGmZk iGmZk) {
        synchronized (n1vNRFSd.eszJ2B0a) {
            n1vNRFSd.eLbhX59K++;
        }
        n1vNRFSd.uYRSwDm(iGmZk);
    }

    public static IGmZk zPJpxWz(int i10, int i11, int i12, int i13) {
        return new nuw20tz.RFQ3AA8(ImageReader.newInstance(i10, i11, i12, i13));
    }

    @Override // androidx.camera.core.impl.IGmZk
    public int aXYSYCVY() {
        int iAXYSYCVY;
        synchronized (this.eszJ2B0a) {
            iAXYSYCVY = this.osx7Pl0E.aXYSYCVY();
        }
        return iAXYSYCVY;
    }

    @Override // androidx.camera.core.impl.IGmZk
    public void close() {
        synchronized (this.eszJ2B0a) {
            try {
                if (this.ivfTYNl) {
                    return;
                }
                Iterator it2 = new ArrayList(this.q1ORKN).iterator();
                while (it2.hasNext()) {
                    ((LNd998w) it2.next()).close();
                }
                this.q1ORKN.clear();
                this.osx7Pl0E.close();
                this.ivfTYNl = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.impl.IGmZk
    public void dUI84(IGmZk.MY3jR mY3jR, Executor executor) {
        synchronized (this.eszJ2B0a) {
            this.dUI84 = (IGmZk.MY3jR) HicDZW.dUI84(mY3jR);
            this.oZ7qYn = (Executor) HicDZW.dUI84(executor);
            this.osx7Pl0E.dUI84(this.zDWsfFRp, executor);
        }
    }

    @Override // androidx.camera.core.impl.IGmZk
    public LNd998w eLbhX59K() {
        synchronized (this.eszJ2B0a) {
            try {
                if (this.q1ORKN.isEmpty()) {
                    return null;
                }
                if (this.qLLw0g >= this.q1ORKN.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                List list = this.q1ORKN;
                int i10 = this.qLLw0g;
                this.qLLw0g = i10 + 1;
                LNd998w lNd998w = (LNd998w) list.get(i10);
                this.uTIfLNK0.add(lNd998w);
                return lNd998w;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.impl.IGmZk
    public int eszJ2B0a() {
        int iEszJ2B0a;
        synchronized (this.eszJ2B0a) {
            iEszJ2B0a = this.osx7Pl0E.eszJ2B0a();
        }
        return iEszJ2B0a;
    }

    @Override // androidx.camera.core.impl.IGmZk
    public int getHeight() {
        int height;
        synchronized (this.eszJ2B0a) {
            height = this.osx7Pl0E.getHeight();
        }
        return height;
    }

    @Override // androidx.camera.core.impl.IGmZk
    public Surface getSurface() {
        Surface surface;
        synchronized (this.eszJ2B0a) {
            surface = this.osx7Pl0E.getSurface();
        }
        return surface;
    }

    @Override // androidx.camera.core.impl.IGmZk
    public int getWidth() {
        int width;
        synchronized (this.eszJ2B0a) {
            width = this.osx7Pl0E.getWidth();
        }
        return width;
    }

    @Override // androidx.camera.core.impl.IGmZk
    public void ivfTYNl() {
        synchronized (this.eszJ2B0a) {
            this.osx7Pl0E.ivfTYNl();
            this.dUI84 = null;
            this.oZ7qYn = null;
            this.eLbhX59K = 0;
        }
    }

    public final void mTWLV() {
        synchronized (this.eszJ2B0a) {
            try {
                if (this.zPJpxWz.size() != 0 && this.rjljd6i.size() != 0) {
                    long jKeyAt = this.zPJpxWz.keyAt(0);
                    Long lValueOf = Long.valueOf(jKeyAt);
                    long jKeyAt2 = this.rjljd6i.keyAt(0);
                    HicDZW.eszJ2B0a(!Long.valueOf(jKeyAt2).equals(lValueOf));
                    if (jKeyAt2 > jKeyAt) {
                        for (int size = this.zPJpxWz.size() - 1; size >= 0; size--) {
                            if (this.zPJpxWz.keyAt(size) < jKeyAt2) {
                                ((LNd998w) this.zPJpxWz.valueAt(size)).close();
                                this.zPJpxWz.removeAt(size);
                            }
                        }
                    } else {
                        for (int size2 = this.rjljd6i.size() - 1; size2 >= 0; size2--) {
                            if (this.rjljd6i.keyAt(size2) < jKeyAt) {
                                this.rjljd6i.removeAt(size2);
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.AAnYcst.MY3jR
    public void osx7Pl0E(LNd998w lNd998w) {
        synchronized (this.eszJ2B0a) {
            qLLw0g(lNd998w);
        }
    }

    public final void q1ORKN(FtzTzIH2 ftzTzIH2) {
        final IGmZk.MY3jR mY3jR;
        Executor executor;
        synchronized (this.eszJ2B0a) {
            try {
                if (this.q1ORKN.size() < aXYSYCVY()) {
                    ftzTzIH2.eszJ2B0a(this);
                    this.q1ORKN.add(ftzTzIH2);
                    mY3jR = this.dUI84;
                    executor = this.oZ7qYn;
                } else {
                    BcXKTU.eszJ2B0a(RkpDetection.RKP_TAG, "Maximum image number reached.");
                    ftzTzIH2.close();
                    mY3jR = null;
                    executor = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (mY3jR != null) {
            if (executor != null) {
                executor.execute(new Runnable() { // from class: nuw20tz.Wg91SLQ
                    @Override // java.lang.Runnable
                    public final void run() {
                        androidx.camera.core.N1vNRFSd.oZ7qYn(this.njNibPNp, mY3jR);
                    }
                });
            } else {
                mY3jR.eszJ2B0a(this);
            }
        }
    }

    public final void qLLw0g(LNd998w lNd998w) {
        synchronized (this.eszJ2B0a) {
            try {
                int iIndexOf = this.q1ORKN.indexOf(lNd998w);
                if (iIndexOf >= 0) {
                    this.q1ORKN.remove(iIndexOf);
                    int i10 = this.qLLw0g;
                    if (iIndexOf <= i10) {
                        this.qLLw0g = i10 - 1;
                    }
                }
                this.uTIfLNK0.remove(lNd998w);
                if (this.eLbhX59K > 0) {
                    uYRSwDm(this.osx7Pl0E);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void rJCQt16(PGzD6265 pGzD6265) {
        synchronized (this.eszJ2B0a) {
            try {
                if (this.ivfTYNl) {
                    return;
                }
                this.rjljd6i.put(pGzD6265.eszJ2B0a(), new o6e1e5.RFQ3AA8(pGzD6265));
                yxejkub();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public NUIvmoc uTIfLNK0() {
        return this.aXYSYCVY;
    }

    public void uYRSwDm(IGmZk iGmZk) {
        LNd998w lNd998wELbhX59K;
        synchronized (this.eszJ2B0a) {
            try {
                if (this.ivfTYNl) {
                    return;
                }
                int size = this.zPJpxWz.size() + this.q1ORKN.size();
                if (size >= iGmZk.aXYSYCVY()) {
                    BcXKTU.eszJ2B0a("MetadataImageReader", "Skip to acquire the next image because the acquired image count has reached the max images count.");
                    return;
                }
                do {
                    try {
                        lNd998wELbhX59K = iGmZk.eLbhX59K();
                        if (lNd998wELbhX59K != null) {
                            this.eLbhX59K--;
                            size++;
                            this.zPJpxWz.put(lNd998wELbhX59K.nCkWf().eszJ2B0a(), lNd998wELbhX59K);
                            yxejkub();
                        }
                    } catch (IllegalStateException e10) {
                        BcXKTU.aXYSYCVY("MetadataImageReader", "Failed to acquire next image.", e10);
                        lNd998wELbhX59K = null;
                    }
                    if (lNd998wELbhX59K == null || this.eLbhX59K <= 0) {
                        break;
                    }
                } while (size < iGmZk.aXYSYCVY());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void yxejkub() {
        synchronized (this.eszJ2B0a) {
            try {
                for (int size = this.rjljd6i.size() - 1; size >= 0; size--) {
                    Q5YIo q5YIo = (Q5YIo) this.rjljd6i.valueAt(size);
                    long jEszJ2B0a = q5YIo.eszJ2B0a();
                    LNd998w lNd998w = (LNd998w) this.zPJpxWz.get(jEszJ2B0a);
                    if (lNd998w != null) {
                        this.zPJpxWz.remove(jEszJ2B0a);
                        this.rjljd6i.removeAt(size);
                        q1ORKN(new FtzTzIH2(lNd998w, q5YIo));
                    }
                }
                mTWLV();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.impl.IGmZk
    public LNd998w zDWsfFRp() {
        synchronized (this.eszJ2B0a) {
            try {
                if (this.q1ORKN.isEmpty()) {
                    return null;
                }
                if (this.qLLw0g >= this.q1ORKN.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < this.q1ORKN.size() - 1; i10++) {
                    if (!this.uTIfLNK0.contains(this.q1ORKN.get(i10))) {
                        arrayList.add((LNd998w) this.q1ORKN.get(i10));
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((LNd998w) it2.next()).close();
                }
                int size = this.q1ORKN.size();
                List list = this.q1ORKN;
                this.qLLw0g = size;
                LNd998w lNd998w = (LNd998w) list.get(size - 1);
                this.uTIfLNK0.add(lNd998w);
                return lNd998w;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public N1vNRFSd(IGmZk iGmZk) {
        this.eszJ2B0a = new Object();
        this.aXYSYCVY = new MY3jR();
        this.eLbhX59K = 0;
        this.zDWsfFRp = new IGmZk.MY3jR() { // from class: nuw20tz.AjKBk
            @Override // androidx.camera.core.impl.IGmZk.MY3jR
            public final void eszJ2B0a(androidx.camera.core.impl.IGmZk iGmZk2) {
                androidx.camera.core.N1vNRFSd.rjljd6i(this.eszJ2B0a, iGmZk2);
            }
        };
        this.ivfTYNl = false;
        this.rjljd6i = new LongSparseArray();
        this.zPJpxWz = new LongSparseArray();
        this.uTIfLNK0 = new ArrayList();
        this.osx7Pl0E = iGmZk;
        this.qLLw0g = 0;
        this.q1ORKN = new ArrayList(aXYSYCVY());
    }
}
