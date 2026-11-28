package m4vzy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst implements N1vNRFSd, LNd998w {
    public final N1vNRFSd aXYSYCVY;
    public volatile LNd998w eLbhX59K;
    public final Object eszJ2B0a;
    public N1vNRFSd.MY3jR ivfTYNl;
    public N1vNRFSd.MY3jR osx7Pl0E;
    public volatile LNd998w zDWsfFRp;

    public AAnYcst(Object obj, N1vNRFSd n1vNRFSd) {
        N1vNRFSd.MY3jR mY3jR = N1vNRFSd.MY3jR.CLEARED;
        this.ivfTYNl = mY3jR;
        this.osx7Pl0E = mY3jR;
        this.eszJ2B0a = obj;
        this.aXYSYCVY = n1vNRFSd;
    }

    @Override // m4vzy.N1vNRFSd, m4vzy.LNd998w
    public boolean aXYSYCVY() {
        boolean z10;
        synchronized (this.eszJ2B0a) {
            try {
                z10 = this.eLbhX59K.aXYSYCVY() || this.zDWsfFRp.aXYSYCVY();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // m4vzy.LNd998w
    public void clear() {
        synchronized (this.eszJ2B0a) {
            try {
                N1vNRFSd.MY3jR mY3jR = N1vNRFSd.MY3jR.CLEARED;
                this.ivfTYNl = mY3jR;
                this.eLbhX59K.clear();
                if (this.osx7Pl0E != mY3jR) {
                    this.osx7Pl0E = mY3jR;
                    this.zDWsfFRp.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // m4vzy.LNd998w
    public boolean dUI84() {
        boolean z10;
        synchronized (this.eszJ2B0a) {
            try {
                N1vNRFSd.MY3jR mY3jR = this.ivfTYNl;
                N1vNRFSd.MY3jR mY3jR2 = N1vNRFSd.MY3jR.CLEARED;
                z10 = mY3jR == mY3jR2 && this.osx7Pl0E == mY3jR2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // m4vzy.N1vNRFSd
    public boolean eLbhX59K(LNd998w lNd998w) {
        boolean z10;
        synchronized (this.eszJ2B0a) {
            try {
                z10 = uYRSwDm() && q1ORKN(lNd998w);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // m4vzy.LNd998w
    public void eszJ2B0a() {
        synchronized (this.eszJ2B0a) {
            try {
                N1vNRFSd.MY3jR mY3jR = this.ivfTYNl;
                N1vNRFSd.MY3jR mY3jR2 = N1vNRFSd.MY3jR.RUNNING;
                if (mY3jR == mY3jR2) {
                    this.ivfTYNl = N1vNRFSd.MY3jR.PAUSED;
                    this.eLbhX59K.eszJ2B0a();
                }
                if (this.osx7Pl0E == mY3jR2) {
                    this.osx7Pl0E = N1vNRFSd.MY3jR.PAUSED;
                    this.zDWsfFRp.eszJ2B0a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // m4vzy.N1vNRFSd
    public N1vNRFSd getRoot() {
        N1vNRFSd root;
        synchronized (this.eszJ2B0a) {
            try {
                N1vNRFSd n1vNRFSd = this.aXYSYCVY;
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
        synchronized (this.eszJ2B0a) {
            try {
                N1vNRFSd.MY3jR mY3jR = this.ivfTYNl;
                N1vNRFSd.MY3jR mY3jR2 = N1vNRFSd.MY3jR.RUNNING;
                z10 = mY3jR == mY3jR2 || this.osx7Pl0E == mY3jR2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // m4vzy.LNd998w
    public boolean ivfTYNl(LNd998w lNd998w) {
        if (lNd998w instanceof AAnYcst) {
            AAnYcst aAnYcst = (AAnYcst) lNd998w;
            if (this.eLbhX59K.ivfTYNl(aAnYcst.eLbhX59K) && this.zDWsfFRp.ivfTYNl(aAnYcst.zDWsfFRp)) {
                return true;
            }
        }
        return false;
    }

    public void mTWLV(LNd998w lNd998w, LNd998w lNd998w2) {
        this.eLbhX59K = lNd998w;
        this.zDWsfFRp = lNd998w2;
    }

    @Override // m4vzy.LNd998w
    public boolean oZ7qYn() {
        boolean z10;
        synchronized (this.eszJ2B0a) {
            try {
                N1vNRFSd.MY3jR mY3jR = this.ivfTYNl;
                N1vNRFSd.MY3jR mY3jR2 = N1vNRFSd.MY3jR.SUCCESS;
                z10 = mY3jR == mY3jR2 || this.osx7Pl0E == mY3jR2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // m4vzy.N1vNRFSd
    public void osx7Pl0E(LNd998w lNd998w) {
        synchronized (this.eszJ2B0a) {
            try {
                if (lNd998w.equals(this.zDWsfFRp)) {
                    this.osx7Pl0E = N1vNRFSd.MY3jR.FAILED;
                    N1vNRFSd n1vNRFSd = this.aXYSYCVY;
                    if (n1vNRFSd != null) {
                        n1vNRFSd.osx7Pl0E(this);
                    }
                    return;
                }
                this.ivfTYNl = N1vNRFSd.MY3jR.FAILED;
                N1vNRFSd.MY3jR mY3jR = this.osx7Pl0E;
                N1vNRFSd.MY3jR mY3jR2 = N1vNRFSd.MY3jR.RUNNING;
                if (mY3jR != mY3jR2) {
                    this.osx7Pl0E = mY3jR2;
                    this.zDWsfFRp.qLLw0g();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean q1ORKN(LNd998w lNd998w) {
        N1vNRFSd.MY3jR mY3jR = this.ivfTYNl;
        N1vNRFSd.MY3jR mY3jR2 = N1vNRFSd.MY3jR.FAILED;
        if (mY3jR != mY3jR2) {
            return lNd998w.equals(this.eLbhX59K);
        }
        if (!lNd998w.equals(this.zDWsfFRp)) {
            return false;
        }
        N1vNRFSd.MY3jR mY3jR3 = this.osx7Pl0E;
        return mY3jR3 == N1vNRFSd.MY3jR.SUCCESS || mY3jR3 == mY3jR2;
    }

    @Override // m4vzy.LNd998w
    public void qLLw0g() {
        synchronized (this.eszJ2B0a) {
            try {
                N1vNRFSd.MY3jR mY3jR = this.ivfTYNl;
                N1vNRFSd.MY3jR mY3jR2 = N1vNRFSd.MY3jR.RUNNING;
                if (mY3jR != mY3jR2) {
                    this.ivfTYNl = mY3jR2;
                    this.eLbhX59K.qLLw0g();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // m4vzy.N1vNRFSd
    public boolean rjljd6i(LNd998w lNd998w) {
        boolean zYxejkub;
        synchronized (this.eszJ2B0a) {
            zYxejkub = yxejkub();
        }
        return zYxejkub;
    }

    public final boolean uTIfLNK0() {
        N1vNRFSd n1vNRFSd = this.aXYSYCVY;
        return n1vNRFSd == null || n1vNRFSd.zDWsfFRp(this);
    }

    public final boolean uYRSwDm() {
        N1vNRFSd n1vNRFSd = this.aXYSYCVY;
        return n1vNRFSd == null || n1vNRFSd.eLbhX59K(this);
    }

    public final boolean yxejkub() {
        N1vNRFSd n1vNRFSd = this.aXYSYCVY;
        return n1vNRFSd == null || n1vNRFSd.rjljd6i(this);
    }

    @Override // m4vzy.N1vNRFSd
    public boolean zDWsfFRp(LNd998w lNd998w) {
        boolean z10;
        synchronized (this.eszJ2B0a) {
            try {
                z10 = uTIfLNK0() && lNd998w.equals(this.eLbhX59K);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // m4vzy.N1vNRFSd
    public void zPJpxWz(LNd998w lNd998w) {
        synchronized (this.eszJ2B0a) {
            try {
                if (lNd998w.equals(this.eLbhX59K)) {
                    this.ivfTYNl = N1vNRFSd.MY3jR.SUCCESS;
                } else if (lNd998w.equals(this.zDWsfFRp)) {
                    this.osx7Pl0E = N1vNRFSd.MY3jR.SUCCESS;
                }
                N1vNRFSd n1vNRFSd = this.aXYSYCVY;
                if (n1vNRFSd != null) {
                    n1vNRFSd.zPJpxWz(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
