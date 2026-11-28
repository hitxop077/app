package btej7;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class JQAVH implements LNd998w {
    public int dUI84;
    public final Thread eszJ2B0a;
    public final W7Cnq5[] ivfTYNl;
    public int oZ7qYn;
    public final GU39Hcg[] osx7Pl0E;
    public boolean q1ORKN;
    public boolean qLLw0g;
    public W7Cnq5 rjljd6i;
    public int uTIfLNK0;
    public XbU7b zPJpxWz;
    public final Object aXYSYCVY = new Object();
    public final ArrayDeque eLbhX59K = new ArrayDeque();
    public final ArrayDeque zDWsfFRp = new ArrayDeque();

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends Thread {
        public MY3jR(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            JQAVH.this.oyaOvpOs();
        }
    }

    public JQAVH(W7Cnq5[] w7Cnq5Arr, GU39Hcg[] gU39HcgArr) {
        this.ivfTYNl = w7Cnq5Arr;
        this.dUI84 = w7Cnq5Arr.length;
        for (int i10 = 0; i10 < this.dUI84; i10++) {
            this.ivfTYNl[i10] = dUI84();
        }
        this.osx7Pl0E = gU39HcgArr;
        this.oZ7qYn = gU39HcgArr.length;
        for (int i11 = 0; i11 < this.oZ7qYn; i11++) {
            this.osx7Pl0E[i11] = oZ7qYn();
        }
        MY3jR mY3jR = new MY3jR("ExoPlayer:SimpleDecoder");
        this.eszJ2B0a = mY3jR;
        mY3jR.start();
    }

    public abstract W7Cnq5 dUI84();

    @Override // btej7.LNd998w
    public final void flush() {
        synchronized (this.aXYSYCVY) {
            try {
                this.qLLw0g = true;
                this.uTIfLNK0 = 0;
                W7Cnq5 w7Cnq5 = this.rjljd6i;
                if (w7Cnq5 != null) {
                    rJCQt16(w7Cnq5);
                    this.rjljd6i = null;
                }
                while (!this.eLbhX59K.isEmpty()) {
                    rJCQt16((W7Cnq5) this.eLbhX59K.removeFirst());
                }
                while (!this.zDWsfFRp.isEmpty()) {
                    ((GU39Hcg) this.zDWsfFRp.removeFirst()).rtsRj();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void jAM6dcNA(GU39Hcg gU39Hcg) {
        synchronized (this.aXYSYCVY) {
            rtsRj(gU39Hcg);
            uYRSwDm();
        }
    }

    @Override // btej7.LNd998w
    /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
    public final void zDWsfFRp(W7Cnq5 w7Cnq5) {
        synchronized (this.aXYSYCVY) {
            yxejkub();
            t3jmd7k.MY3jR.eszJ2B0a(w7Cnq5 == this.rjljd6i);
            this.eLbhX59K.addLast(w7Cnq5);
            uYRSwDm();
            this.rjljd6i = null;
        }
    }

    public final void n84TFkA9(int i10) {
        t3jmd7k.MY3jR.osx7Pl0E(this.dUI84 == this.ivfTYNl.length);
        for (W7Cnq5 w7Cnq5 : this.ivfTYNl) {
            w7Cnq5.oyaOvpOs(i10);
        }
    }

    public abstract GU39Hcg oZ7qYn();

    public final boolean osx7Pl0E() {
        return !this.eLbhX59K.isEmpty() && this.oZ7qYn > 0;
    }

    public final void oyaOvpOs() {
        do {
            try {
            } catch (InterruptedException e10) {
                throw new IllegalStateException(e10);
            }
        } while (qLLw0g());
    }

    @Override // btej7.LNd998w
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public final W7Cnq5 eszJ2B0a() {
        W7Cnq5 w7Cnq5;
        synchronized (this.aXYSYCVY) {
            yxejkub();
            t3jmd7k.MY3jR.osx7Pl0E(this.rjljd6i == null);
            int i10 = this.dUI84;
            if (i10 == 0) {
                w7Cnq5 = null;
            } else {
                W7Cnq5[] w7Cnq5Arr = this.ivfTYNl;
                int i11 = i10 - 1;
                this.dUI84 = i11;
                w7Cnq5 = w7Cnq5Arr[i11];
            }
            this.rjljd6i = w7Cnq5;
        }
        return w7Cnq5;
    }

    public final boolean qLLw0g() {
        XbU7b xbU7bRjljd6i;
        synchronized (this.aXYSYCVY) {
            while (!this.q1ORKN && !osx7Pl0E()) {
                try {
                    this.aXYSYCVY.wait();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (this.q1ORKN) {
                return false;
            }
            W7Cnq5 w7Cnq5 = (W7Cnq5) this.eLbhX59K.removeFirst();
            GU39Hcg[] gU39HcgArr = this.osx7Pl0E;
            int i10 = this.oZ7qYn - 1;
            this.oZ7qYn = i10;
            GU39Hcg gU39Hcg = gU39HcgArr[i10];
            boolean z10 = this.qLLw0g;
            this.qLLw0g = false;
            if (w7Cnq5.yxejkub()) {
                gU39Hcg.rjljd6i(4);
            } else {
                if (w7Cnq5.uYRSwDm()) {
                    gU39Hcg.rjljd6i(Integer.MIN_VALUE);
                }
                try {
                    xbU7bRjljd6i = zPJpxWz(w7Cnq5, gU39Hcg, z10);
                } catch (OutOfMemoryError e10) {
                    xbU7bRjljd6i = rjljd6i(e10);
                } catch (RuntimeException e11) {
                    xbU7bRjljd6i = rjljd6i(e11);
                }
                if (xbU7bRjljd6i != null) {
                    synchronized (this.aXYSYCVY) {
                        this.zPJpxWz = xbU7bRjljd6i;
                    }
                    return false;
                }
            }
            synchronized (this.aXYSYCVY) {
                try {
                    if (this.qLLw0g) {
                        gU39Hcg.rtsRj();
                    } else if (gU39Hcg.uYRSwDm()) {
                        this.uTIfLNK0++;
                        gU39Hcg.rtsRj();
                    } else {
                        gU39Hcg.gmzPK = this.uTIfLNK0;
                        this.uTIfLNK0 = 0;
                        this.zDWsfFRp.addLast(gU39Hcg);
                    }
                    rJCQt16(w7Cnq5);
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            return true;
        }
    }

    public final void rJCQt16(W7Cnq5 w7Cnq5) {
        w7Cnq5.zPJpxWz();
        W7Cnq5[] w7Cnq5Arr = this.ivfTYNl;
        int i10 = this.dUI84;
        this.dUI84 = i10 + 1;
        w7Cnq5Arr[i10] = w7Cnq5;
    }

    @Override // btej7.LNd998w
    public void release() {
        synchronized (this.aXYSYCVY) {
            this.q1ORKN = true;
            this.aXYSYCVY.notify();
        }
        try {
            this.eszJ2B0a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    public abstract XbU7b rjljd6i(Throwable th2);

    public final void rtsRj(GU39Hcg gU39Hcg) {
        gU39Hcg.zPJpxWz();
        GU39Hcg[] gU39HcgArr = this.osx7Pl0E;
        int i10 = this.oZ7qYn;
        this.oZ7qYn = i10 + 1;
        gU39HcgArr[i10] = gU39Hcg;
    }

    @Override // btej7.LNd998w
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public final GU39Hcg eLbhX59K() {
        synchronized (this.aXYSYCVY) {
            try {
                yxejkub();
                if (this.zDWsfFRp.isEmpty()) {
                    return null;
                }
                return (GU39Hcg) this.zDWsfFRp.removeFirst();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void uYRSwDm() {
        if (osx7Pl0E()) {
            this.aXYSYCVY.notify();
        }
    }

    public final void yxejkub() throws XbU7b {
        XbU7b xbU7b = this.zPJpxWz;
        if (xbU7b != null) {
            throw xbU7b;
        }
    }

    public abstract XbU7b zPJpxWz(W7Cnq5 w7Cnq5, GU39Hcg gU39Hcg, boolean z10);
}
