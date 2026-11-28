package d14g6x;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Bv3FS implements GU39Hcg.AAnYcst, ujcld.MY3jR.XbU7b {
    public static final RFQ3AA8 unpHX = new RFQ3AA8();
    public GU39Hcg aunfN;
    public boolean bBHqyf;
    public boolean c7YX1WU9;
    public boolean cOkM2;
    public wtq3v5k.XbU7b ca3iT;
    public final i050z.MY3jR dNE3s;
    public final VVpVRy fdmP9GD;
    public final VI3TfJlk.MY3jR gmzPK;
    public VI3TfJlk gzG2nSGx;
    public final i050z.MY3jR i2VlO;
    public Gyx10a kEFka3;
    public wtq3v5k.MY3jR lw3QOa;
    public volatile boolean lxTJQA;
    public boolean nhkrxQ;
    public final N1vNRFSd njNibPNp;
    public final i050z.MY3jR pz7TsV;
    public boolean qLTwSRg;
    public boolean sRtu3PUY;
    public final ujcld.RFQ3AA8 vo5p9AUA;
    public final i050z.MY3jR vskcqLTQ;
    public final RFQ3AA8 xINpNt2d;
    public boolean xnFvJEz;
    public Jg4Z0Io9 ytgMq;
    public final wodoxfe.XbU7b zYD7SXW6;
    public final AtomicInteger zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Runnable {
        public final m4vzy.HicDZW njNibPNp;

        public AAnYcst(m4vzy.HicDZW hicDZW) {
            this.njNibPNp = hicDZW;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.njNibPNp.rjljd6i()) {
                synchronized (Bv3FS.this) {
                    try {
                        if (Bv3FS.this.njNibPNp.eLbhX59K(this.njNibPNp)) {
                            Bv3FS.this.gzG2nSGx.zDWsfFRp();
                            Bv3FS.this.dUI84(this.njNibPNp);
                            Bv3FS.this.jAM6dcNA(this.njNibPNp);
                        }
                        Bv3FS.this.rjljd6i();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public final Executor aXYSYCVY;
        public final m4vzy.HicDZW eszJ2B0a;

        public LNd998w(m4vzy.HicDZW hicDZW, Executor executor) {
            this.eszJ2B0a = hicDZW;
            this.aXYSYCVY = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof LNd998w) {
                return this.eszJ2B0a.equals(((LNd998w) obj).eszJ2B0a);
            }
            return false;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class MY3jR implements Runnable {
        public final m4vzy.HicDZW njNibPNp;

        public MY3jR(m4vzy.HicDZW hicDZW) {
            this.njNibPNp = hicDZW;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.njNibPNp.rjljd6i()) {
                synchronized (Bv3FS.this) {
                    try {
                        if (Bv3FS.this.njNibPNp.eLbhX59K(this.njNibPNp)) {
                            Bv3FS.this.aXYSYCVY(this.njNibPNp);
                        }
                        Bv3FS.this.rjljd6i();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Iterable {
        public final List njNibPNp;

        public N1vNRFSd() {
            this(new ArrayList(2));
        }

        public static LNd998w ivfTYNl(m4vzy.HicDZW hicDZW) {
            return new LNd998w(hicDZW, wjvz9nzo.N1vNRFSd.eszJ2B0a());
        }

        public void aXYSYCVY(m4vzy.HicDZW hicDZW, Executor executor) {
            this.njNibPNp.add(new LNd998w(hicDZW, executor));
        }

        public void clear() {
            this.njNibPNp.clear();
        }

        public void dUI84(m4vzy.HicDZW hicDZW) {
            this.njNibPNp.remove(ivfTYNl(hicDZW));
        }

        public boolean eLbhX59K(m4vzy.HicDZW hicDZW) {
            return this.njNibPNp.contains(ivfTYNl(hicDZW));
        }

        public boolean isEmpty() {
            return this.njNibPNp.isEmpty();
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this.njNibPNp.iterator();
        }

        public int size() {
            return this.njNibPNp.size();
        }

        public N1vNRFSd zDWsfFRp() {
            return new N1vNRFSd(new ArrayList(this.njNibPNp));
        }

        public N1vNRFSd(List list) {
            this.njNibPNp = list;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public VI3TfJlk eszJ2B0a(Jg4Z0Io9 jg4Z0Io9, boolean z10, wtq3v5k.XbU7b xbU7b, VI3TfJlk.MY3jR mY3jR) {
            return new VI3TfJlk(jg4Z0Io9, z10, true, xbU7b, mY3jR);
        }
    }

    public Bv3FS(i050z.MY3jR mY3jR, i050z.MY3jR mY3jR2, i050z.MY3jR mY3jR3, i050z.MY3jR mY3jR4, VVpVRy vVpVRy, VI3TfJlk.MY3jR mY3jR5, wodoxfe.XbU7b xbU7b) {
        this(mY3jR, mY3jR2, mY3jR3, mY3jR4, vVpVRy, mY3jR5, xbU7b, unpHX);
    }

    private synchronized void rJCQt16() {
        if (this.ca3iT == null) {
            throw new IllegalArgumentException();
        }
        this.njNibPNp.clear();
        this.ca3iT = null;
        this.gzG2nSGx = null;
        this.ytgMq = null;
        this.nhkrxQ = false;
        this.lxTJQA = false;
        this.qLTwSRg = false;
        this.c7YX1WU9 = false;
        this.aunfN.wtGiK9b(false);
        this.aunfN = null;
        this.kEFka3 = null;
        this.lw3QOa = null;
        this.zYD7SXW6.eszJ2B0a(this);
    }

    private boolean uTIfLNK0() {
        return this.nhkrxQ || this.qLTwSRg || this.lxTJQA;
    }

    public void aXYSYCVY(m4vzy.HicDZW hicDZW) {
        try {
            hicDZW.eLbhX59K(this.kEFka3);
        } catch (Throwable th2) {
            throw new d14g6x.AAnYcst(th2);
        }
    }

    public void dUI84(m4vzy.HicDZW hicDZW) {
        try {
            hicDZW.zDWsfFRp(this.gzG2nSGx, this.lw3QOa, this.c7YX1WU9);
        } catch (Throwable th2) {
            throw new d14g6x.AAnYcst(th2);
        }
    }

    @Override // d14g6x.GU39Hcg.AAnYcst
    public void eLbhX59K(Gyx10a gyx10a) {
        synchronized (this) {
            this.kEFka3 = gyx10a;
        }
        uYRSwDm();
    }

    public synchronized void eszJ2B0a(m4vzy.HicDZW hicDZW, Executor executor) {
        try {
            this.vo5p9AUA.eLbhX59K();
            this.njNibPNp.aXYSYCVY(hicDZW, executor);
            if (this.qLTwSRg) {
                qLLw0g(1);
                executor.execute(new AAnYcst(hicDZW));
            } else if (this.nhkrxQ) {
                qLLw0g(1);
                executor.execute(new MY3jR(hicDZW));
            } else {
                wjvz9nzo.Lx1jI.eszJ2B0a(!this.lxTJQA, "Cannot add callbacks to a cancelled EngineJob");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // d14g6x.GU39Hcg.AAnYcst
    public void ivfTYNl(GU39Hcg gU39Hcg) {
        zPJpxWz().execute(gU39Hcg);
    }

    public synchronized void jAM6dcNA(m4vzy.HicDZW hicDZW) {
        try {
            this.vo5p9AUA.eLbhX59K();
            this.njNibPNp.dUI84(hicDZW);
            if (this.njNibPNp.isEmpty()) {
                oZ7qYn();
                if (this.qLTwSRg || this.nhkrxQ) {
                    if (this.zigsCJW.get() == 0) {
                        rJCQt16();
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public boolean mTWLV() {
        return this.sRtu3PUY;
    }

    public void oZ7qYn() {
        if (uTIfLNK0()) {
            return;
        }
        this.lxTJQA = true;
        this.aunfN.eszJ2B0a();
        this.fdmP9GD.eLbhX59K(this, this.ca3iT);
    }

    @Override // ujcld.MY3jR.XbU7b
    public ujcld.RFQ3AA8 osx7Pl0E() {
        return this.vo5p9AUA;
    }

    public synchronized Bv3FS q1ORKN(wtq3v5k.XbU7b xbU7b, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.ca3iT = xbU7b;
        this.bBHqyf = z10;
        this.xnFvJEz = z11;
        this.cOkM2 = z12;
        this.sRtu3PUY = z13;
        return this;
    }

    public synchronized void qLLw0g(int i10) {
        VI3TfJlk vI3TfJlk;
        wjvz9nzo.Lx1jI.eszJ2B0a(uTIfLNK0(), "Not yet complete!");
        if (this.zigsCJW.getAndAdd(i10) == 0 && (vI3TfJlk = this.gzG2nSGx) != null) {
            vI3TfJlk.zDWsfFRp();
        }
    }

    public void rjljd6i() {
        VI3TfJlk vI3TfJlk;
        synchronized (this) {
            try {
                this.vo5p9AUA.eLbhX59K();
                wjvz9nzo.Lx1jI.eszJ2B0a(uTIfLNK0(), "Not yet complete!");
                int iDecrementAndGet = this.zigsCJW.decrementAndGet();
                wjvz9nzo.Lx1jI.eszJ2B0a(iDecrementAndGet >= 0, "Can't decrement below 0");
                if (iDecrementAndGet == 0) {
                    vI3TfJlk = this.gzG2nSGx;
                    rJCQt16();
                } else {
                    vI3TfJlk = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (vI3TfJlk != null) {
            vI3TfJlk.dUI84();
        }
    }

    public synchronized void rtsRj(GU39Hcg gU39Hcg) {
        try {
            this.aunfN = gU39Hcg;
            (gU39Hcg.d3penA() ? this.vskcqLTQ : zPJpxWz()).execute(gU39Hcg);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void uYRSwDm() {
        synchronized (this) {
            try {
                this.vo5p9AUA.eLbhX59K();
                if (this.lxTJQA) {
                    rJCQt16();
                    return;
                }
                if (this.njNibPNp.isEmpty()) {
                    throw new IllegalStateException("Received an exception without any callbacks to notify");
                }
                if (this.nhkrxQ) {
                    throw new IllegalStateException("Already failed once");
                }
                this.nhkrxQ = true;
                wtq3v5k.XbU7b xbU7b = this.ca3iT;
                N1vNRFSd<LNd998w> n1vNRFSdZDWsfFRp = this.njNibPNp.zDWsfFRp();
                qLLw0g(n1vNRFSdZDWsfFRp.size() + 1);
                this.fdmP9GD.aXYSYCVY(this, xbU7b, null);
                for (LNd998w lNd998w : n1vNRFSdZDWsfFRp) {
                    lNd998w.aXYSYCVY.execute(new MY3jR(lNd998w.eszJ2B0a));
                }
                rjljd6i();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void yxejkub() {
        synchronized (this) {
            try {
                this.vo5p9AUA.eLbhX59K();
                if (this.lxTJQA) {
                    this.ytgMq.eszJ2B0a();
                    rJCQt16();
                    return;
                }
                if (this.njNibPNp.isEmpty()) {
                    throw new IllegalStateException("Received a resource without any callbacks to notify");
                }
                if (this.qLTwSRg) {
                    throw new IllegalStateException("Already have resource");
                }
                this.gzG2nSGx = this.xINpNt2d.eszJ2B0a(this.ytgMq, this.bBHqyf, this.ca3iT, this.gmzPK);
                this.qLTwSRg = true;
                N1vNRFSd<LNd998w> n1vNRFSdZDWsfFRp = this.njNibPNp.zDWsfFRp();
                qLLw0g(n1vNRFSdZDWsfFRp.size() + 1);
                this.fdmP9GD.aXYSYCVY(this, this.ca3iT, this.gzG2nSGx);
                for (LNd998w lNd998w : n1vNRFSdZDWsfFRp) {
                    lNd998w.aXYSYCVY.execute(new AAnYcst(lNd998w.eszJ2B0a));
                }
                rjljd6i();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // d14g6x.GU39Hcg.AAnYcst
    public void zDWsfFRp(Jg4Z0Io9 jg4Z0Io9, wtq3v5k.MY3jR mY3jR, boolean z10) {
        synchronized (this) {
            this.ytgMq = jg4Z0Io9;
            this.lw3QOa = mY3jR;
            this.c7YX1WU9 = z10;
        }
        yxejkub();
    }

    public final i050z.MY3jR zPJpxWz() {
        if (this.xnFvJEz) {
            return this.dNE3s;
        }
        return this.cOkM2 ? this.i2VlO : this.pz7TsV;
    }

    public Bv3FS(i050z.MY3jR mY3jR, i050z.MY3jR mY3jR2, i050z.MY3jR mY3jR3, i050z.MY3jR mY3jR4, VVpVRy vVpVRy, VI3TfJlk.MY3jR mY3jR5, wodoxfe.XbU7b xbU7b, RFQ3AA8 rfq3aa8) {
        this.njNibPNp = new N1vNRFSd();
        this.vo5p9AUA = ujcld.RFQ3AA8.eszJ2B0a();
        this.zigsCJW = new AtomicInteger();
        this.vskcqLTQ = mY3jR;
        this.pz7TsV = mY3jR2;
        this.dNE3s = mY3jR3;
        this.i2VlO = mY3jR4;
        this.fdmP9GD = vVpVRy;
        this.gmzPK = mY3jR5;
        this.zYD7SXW6 = xbU7b;
        this.xINpNt2d = rfq3aa8;
    }
}
