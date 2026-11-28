package com.google.android.exoplayer2.drm;

import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;
import muq3905x.IMpOqqn;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface N1vNRFSd {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public final IMpOqqn.AAnYcst aXYSYCVY;
        public final CopyOnWriteArrayList eLbhX59K;
        public final int eszJ2B0a;

        /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0843MY3jR {
            public N1vNRFSd aXYSYCVY;
            public Handler eszJ2B0a;

            public C0843MY3jR(Handler handler, N1vNRFSd n1vNRFSd) {
                this.eszJ2B0a = handler;
                this.aXYSYCVY = n1vNRFSd;
            }
        }

        public MY3jR() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        public static /* synthetic */ void zDWsfFRp(MY3jR mY3jR, N1vNRFSd n1vNRFSd, int i10) {
            n1vNRFSd.ceTXybVl(mY3jR.eszJ2B0a, mY3jR.aXYSYCVY);
            n1vNRFSd.bsO5Vo(mY3jR.eszJ2B0a, mY3jR.aXYSYCVY, i10);
        }

        public void dUI84(Handler handler, N1vNRFSd n1vNRFSd) {
            t3jmd7k.MY3jR.ivfTYNl(handler);
            t3jmd7k.MY3jR.ivfTYNl(n1vNRFSd);
            this.eLbhX59K.add(new C0843MY3jR(handler, n1vNRFSd));
        }

        public void oZ7qYn() {
            for (C0843MY3jR c0843MY3jR : this.eLbhX59K) {
                final N1vNRFSd n1vNRFSd = c0843MY3jR.aXYSYCVY;
                YcaGN.sgCXktTD(c0843MY3jR.eszJ2B0a, new Runnable() { // from class: zy642j.U080F
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR mY3jR = this.njNibPNp;
                        n1vNRFSd.eTQUrp(mY3jR.eszJ2B0a, mY3jR.aXYSYCVY);
                    }
                });
            }
        }

        public void q1ORKN(final Exception exc) {
            for (C0843MY3jR c0843MY3jR : this.eLbhX59K) {
                final N1vNRFSd n1vNRFSd = c0843MY3jR.aXYSYCVY;
                YcaGN.sgCXktTD(c0843MY3jR.eszJ2B0a, new Runnable() { // from class: zy642j.JQAVH
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR mY3jR = this.njNibPNp;
                        n1vNRFSd.c1pvtY(mY3jR.eszJ2B0a, mY3jR.aXYSYCVY, exc);
                    }
                });
            }
        }

        public void qLLw0g(final int i10) {
            for (C0843MY3jR c0843MY3jR : this.eLbhX59K) {
                final N1vNRFSd n1vNRFSd = c0843MY3jR.aXYSYCVY;
                YcaGN.sgCXktTD(c0843MY3jR.eszJ2B0a, new Runnable() { // from class: zy642j.Bv3FS
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR.zDWsfFRp(this.njNibPNp, n1vNRFSd, i10);
                    }
                });
            }
        }

        public void rjljd6i() {
            for (C0843MY3jR c0843MY3jR : this.eLbhX59K) {
                final N1vNRFSd n1vNRFSd = c0843MY3jR.aXYSYCVY;
                YcaGN.sgCXktTD(c0843MY3jR.eszJ2B0a, new Runnable() { // from class: zy642j.VVpVRy
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR mY3jR = this.njNibPNp;
                        n1vNRFSd.d3penA(mY3jR.eszJ2B0a, mY3jR.aXYSYCVY);
                    }
                });
            }
        }

        public void uTIfLNK0() {
            for (C0843MY3jR c0843MY3jR : this.eLbhX59K) {
                final N1vNRFSd n1vNRFSd = c0843MY3jR.aXYSYCVY;
                YcaGN.sgCXktTD(c0843MY3jR.eszJ2B0a, new Runnable() { // from class: zy642j.Lx1jI
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR mY3jR = this.njNibPNp;
                        n1vNRFSd.nyeBEo(mY3jR.eszJ2B0a, mY3jR.aXYSYCVY);
                    }
                });
            }
        }

        public void uYRSwDm(N1vNRFSd n1vNRFSd) {
            for (C0843MY3jR c0843MY3jR : this.eLbhX59K) {
                if (c0843MY3jR.aXYSYCVY == n1vNRFSd) {
                    this.eLbhX59K.remove(c0843MY3jR);
                }
            }
        }

        public MY3jR yxejkub(int i10, IMpOqqn.AAnYcst aAnYcst) {
            return new MY3jR(this.eLbhX59K, i10, aAnYcst);
        }

        public void zPJpxWz() {
            for (C0843MY3jR c0843MY3jR : this.eLbhX59K) {
                final N1vNRFSd n1vNRFSd = c0843MY3jR.aXYSYCVY;
                YcaGN.sgCXktTD(c0843MY3jR.eszJ2B0a, new Runnable() { // from class: zy642j.SFMiYa
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR mY3jR = this.njNibPNp;
                        n1vNRFSd.eImdmIyv(mY3jR.eszJ2B0a, mY3jR.aXYSYCVY);
                    }
                });
            }
        }

        public MY3jR(CopyOnWriteArrayList copyOnWriteArrayList, int i10, IMpOqqn.AAnYcst aAnYcst) {
            this.eLbhX59K = copyOnWriteArrayList;
            this.eszJ2B0a = i10;
            this.aXYSYCVY = aAnYcst;
        }
    }

    void bsO5Vo(int i10, IMpOqqn.AAnYcst aAnYcst, int i11);

    void c1pvtY(int i10, IMpOqqn.AAnYcst aAnYcst, Exception exc);

    void d3penA(int i10, IMpOqqn.AAnYcst aAnYcst);

    void eImdmIyv(int i10, IMpOqqn.AAnYcst aAnYcst);

    void eTQUrp(int i10, IMpOqqn.AAnYcst aAnYcst);

    void nyeBEo(int i10, IMpOqqn.AAnYcst aAnYcst);

    default void ceTXybVl(int i10, IMpOqqn.AAnYcst aAnYcst) {
    }
}
