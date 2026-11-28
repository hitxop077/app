package m4vzy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class Lx1jI implements N1vNRFSd, LNd998w {
    public final Object aXYSYCVY;
    public boolean dUI84;
    public volatile LNd998w eLbhX59K;
    public final N1vNRFSd eszJ2B0a;
    public N1vNRFSd.MY3jR ivfTYNl;
    public N1vNRFSd.MY3jR osx7Pl0E;
    public volatile LNd998w zDWsfFRp;

    public Lx1jI(Object obj, N1vNRFSd n1vNRFSd) {
        N1vNRFSd.MY3jR mY3jR = N1vNRFSd.MY3jR.CLEARED;
        this.ivfTYNl = mY3jR;
        this.osx7Pl0E = mY3jR;
        this.aXYSYCVY = obj;
        this.eszJ2B0a = n1vNRFSd;
    }

    private boolean q1ORKN() {
        N1vNRFSd n1vNRFSd = this.eszJ2B0a;
        return n1vNRFSd == null || n1vNRFSd.zDWsfFRp(this);
    }

    private boolean uTIfLNK0() {
        N1vNRFSd n1vNRFSd = this.eszJ2B0a;
        return n1vNRFSd == null || n1vNRFSd.eLbhX59K(this);
    }

    private boolean uYRSwDm() {
        N1vNRFSd n1vNRFSd = this.eszJ2B0a;
        return n1vNRFSd == null || n1vNRFSd.rjljd6i(this);
    }

    @Override // m4vzy.N1vNRFSd, m4vzy.LNd998w
    public boolean aXYSYCVY() {
        boolean z10;
        synchronized (this.aXYSYCVY) {
            try {
                z10 = this.zDWsfFRp.aXYSYCVY() || this.eLbhX59K.aXYSYCVY();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // m4vzy.LNd998w
    public void clear() {
        synchronized (this.aXYSYCVY) {
            this.dUI84 = false;
            N1vNRFSd.MY3jR mY3jR = N1vNRFSd.MY3jR.CLEARED;
            this.ivfTYNl = mY3jR;
            this.osx7Pl0E = mY3jR;
            this.zDWsfFRp.clear();
            this.eLbhX59K.clear();
        }
    }

    @Override // m4vzy.LNd998w
    public boolean dUI84() {
        boolean z10;
        synchronized (this.aXYSYCVY) {
            z10 = this.ivfTYNl == N1vNRFSd.MY3jR.CLEARED;
        }
        return z10;
    }

    @Override // m4vzy.N1vNRFSd
    public boolean eLbhX59K(LNd998w lNd998w) {
        boolean z10;
        synchronized (this.aXYSYCVY) {
            try {
                z10 = uTIfLNK0() && lNd998w.equals(this.eLbhX59K) && !aXYSYCVY();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // m4vzy.LNd998w
    public void eszJ2B0a() {
        synchronized (this.aXYSYCVY) {
            try {
                if (!this.osx7Pl0E.isComplete()) {
                    this.osx7Pl0E = N1vNRFSd.MY3jR.PAUSED;
                    this.zDWsfFRp.eszJ2B0a();
                }
                if (!this.ivfTYNl.isComplete()) {
                    this.ivfTYNl = N1vNRFSd.MY3jR.PAUSED;
                    this.eLbhX59K.eszJ2B0a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // m4vzy.N1vNRFSd
    public N1vNRFSd getRoot() {
        N1vNRFSd root;
        synchronized (this.aXYSYCVY) {
            try {
                N1vNRFSd n1vNRFSd = this.eszJ2B0a;
                root = n1vNRFSd != null ? n1vNRFSd.getRoot() : this;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return root;
    }

    @Override // m4vzy.LNd998w
    public boolean isRunning() {
        boolean z10;
        synchronized (this.aXYSYCVY) {
            z10 = this.ivfTYNl == N1vNRFSd.MY3jR.RUNNING;
        }
        return z10;
    }

    @Override // m4vzy.LNd998w
    public boolean ivfTYNl(LNd998w lNd998w) {
        if (lNd998w instanceof Lx1jI) {
            Lx1jI lx1jI = (Lx1jI) lNd998w;
            if (this.eLbhX59K != null ? this.eLbhX59K.ivfTYNl(lx1jI.eLbhX59K) : lx1jI.eLbhX59K == null) {
                if (this.zDWsfFRp == null) {
                    if (lx1jI.zDWsfFRp == null) {
                        return true;
                    }
                } else if (this.zDWsfFRp.ivfTYNl(lx1jI.zDWsfFRp)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // m4vzy.LNd998w
    public boolean oZ7qYn() {
        boolean z10;
        synchronized (this.aXYSYCVY) {
            z10 = this.ivfTYNl == N1vNRFSd.MY3jR.SUCCESS;
        }
        return z10;
    }

    @Override // m4vzy.N1vNRFSd
    public void osx7Pl0E(LNd998w lNd998w) {
        synchronized (this.aXYSYCVY) {
            try {
                if (!lNd998w.equals(this.eLbhX59K)) {
                    this.osx7Pl0E = N1vNRFSd.MY3jR.FAILED;
                    return;
                }
                this.ivfTYNl = N1vNRFSd.MY3jR.FAILED;
                N1vNRFSd n1vNRFSd = this.eszJ2B0a;
                if (n1vNRFSd != null) {
                    n1vNRFSd.osx7Pl0E(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // m4vzy.LNd998w
    public void qLLw0g() {
        synchronized (this.aXYSYCVY) {
            try {
                this.dUI84 = true;
                try {
                    if (this.ivfTYNl != N1vNRFSd.MY3jR.SUCCESS) {
                        N1vNRFSd.MY3jR mY3jR = this.osx7Pl0E;
                        N1vNRFSd.MY3jR mY3jR2 = N1vNRFSd.MY3jR.RUNNING;
                        if (mY3jR != mY3jR2) {
                            this.osx7Pl0E = mY3jR2;
                            this.zDWsfFRp.qLLw0g();
                        }
                    }
                    if (this.dUI84) {
                        N1vNRFSd.MY3jR mY3jR3 = this.ivfTYNl;
                        N1vNRFSd.MY3jR mY3jR4 = N1vNRFSd.MY3jR.RUNNING;
                        if (mY3jR3 != mY3jR4) {
                            this.ivfTYNl = mY3jR4;
                            this.eLbhX59K.qLLw0g();
                        }
                    }
                    this.dUI84 = false;
                } catch (Throwable th2) {
                    this.dUI84 = false;
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // m4vzy.N1vNRFSd
    public boolean rjljd6i(LNd998w lNd998w) {
        boolean z10;
        synchronized (this.aXYSYCVY) {
            try {
                z10 = uYRSwDm() && (lNd998w.equals(this.eLbhX59K) || this.ivfTYNl != N1vNRFSd.MY3jR.SUCCESS);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    public void yxejkub(LNd998w lNd998w, LNd998w lNd998w2) {
        this.eLbhX59K = lNd998w;
        this.zDWsfFRp = lNd998w2;
    }

    @Override // m4vzy.N1vNRFSd
    public boolean zDWsfFRp(LNd998w lNd998w) {
        boolean z10;
        synchronized (this.aXYSYCVY) {
            try {
                z10 = q1ORKN() && lNd998w.equals(this.eLbhX59K) && this.ivfTYNl != N1vNRFSd.MY3jR.PAUSED;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // m4vzy.N1vNRFSd
    public void zPJpxWz(LNd998w lNd998w) {
        synchronized (this.aXYSYCVY) {
            try {
                if (lNd998w.equals(this.zDWsfFRp)) {
                    this.osx7Pl0E = N1vNRFSd.MY3jR.SUCCESS;
                    return;
                }
                this.ivfTYNl = N1vNRFSd.MY3jR.SUCCESS;
                N1vNRFSd n1vNRFSd = this.eszJ2B0a;
                if (n1vNRFSd != null) {
                    n1vNRFSd.zPJpxWz(this);
                }
                if (!this.osx7Pl0E.isComplete()) {
                    this.zDWsfFRp.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
