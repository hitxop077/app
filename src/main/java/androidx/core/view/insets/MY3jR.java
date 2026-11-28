package androidx.core.view.insets;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import xg1i86h.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR {
    public static final Interpolator q1ORKN = new PathInterpolator(0.0f, 0.0f, 0.0f, 1.0f);
    public static final Interpolator uTIfLNK0 = new PathInterpolator(0.6f, 0.0f, 1.0f, 1.0f);
    public static final Interpolator uYRSwDm = new PathInterpolator(0.0f, 0.0f, 0.2f, 1.0f);
    public static final Interpolator yxejkub = new PathInterpolator(0.4f, 0.0f, 1.0f, 1.0f);
    public final C0581MY3jR aXYSYCVY = new C0581MY3jR();
    public float dUI84;
    public N1vNRFSd eLbhX59K;
    public final int eszJ2B0a;
    public float ivfTYNl;
    public float oZ7qYn;
    public float osx7Pl0E;
    public ValueAnimator qLLw0g;
    public Object rjljd6i;
    public N1vNRFSd zDWsfFRp;
    public ValueAnimator zPJpxWz;

    /* JADX INFO: renamed from: androidx.core.view.insets.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C0581MY3jR {
        public InterfaceC0582MY3jR rjljd6i;
        public int eszJ2B0a = -1;
        public int aXYSYCVY = -1;
        public N1vNRFSd eLbhX59K = N1vNRFSd.ivfTYNl;
        public boolean zDWsfFRp = false;
        public Drawable ivfTYNl = null;
        public float osx7Pl0E = 0.0f;
        public float dUI84 = 0.0f;
        public float oZ7qYn = 1.0f;

        /* JADX INFO: renamed from: androidx.core.view.insets.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public interface InterfaceC0582MY3jR {
            void aXYSYCVY(Drawable drawable);

            void dUI84(float f10);

            void eLbhX59K(int i10);

            void eszJ2B0a(boolean z10);

            void ivfTYNl(int i10);

            void oZ7qYn(N1vNRFSd n1vNRFSd);

            void osx7Pl0E(float f10);

            void zDWsfFRp(float f10);
        }

        public final void bsO5Vo(int i10) {
            if (this.aXYSYCVY != i10) {
                this.aXYSYCVY = i10;
                InterfaceC0582MY3jR interfaceC0582MY3jR = this.rjljd6i;
                if (interfaceC0582MY3jR != null) {
                    interfaceC0582MY3jR.eLbhX59K(i10);
                }
            }
        }

        public final void c1pvtY(float f10) {
            if (this.osx7Pl0E != f10) {
                this.osx7Pl0E = f10;
                InterfaceC0582MY3jR interfaceC0582MY3jR = this.rjljd6i;
                if (interfaceC0582MY3jR != null) {
                    interfaceC0582MY3jR.osx7Pl0E(f10);
                }
            }
        }

        public final void eImdmIyv(float f10) {
            if (this.dUI84 != f10) {
                this.dUI84 = f10;
                InterfaceC0582MY3jR interfaceC0582MY3jR = this.rjljd6i;
                if (interfaceC0582MY3jR != null) {
                    interfaceC0582MY3jR.dUI84(f10);
                }
            }
        }

        public final void eTQUrp(int i10) {
            if (this.eszJ2B0a != i10) {
                this.eszJ2B0a = i10;
                InterfaceC0582MY3jR interfaceC0582MY3jR = this.rjljd6i;
                if (interfaceC0582MY3jR != null) {
                    interfaceC0582MY3jR.ivfTYNl(i10);
                }
            }
        }

        public boolean jAM6dcNA() {
            return this.zDWsfFRp;
        }

        public final void mK94T(boolean z10) {
            if (this.zDWsfFRp != z10) {
                this.zDWsfFRp = z10;
                InterfaceC0582MY3jR interfaceC0582MY3jR = this.rjljd6i;
                if (interfaceC0582MY3jR != null) {
                    interfaceC0582MY3jR.eszJ2B0a(z10);
                }
            }
        }

        public float mTWLV() {
            return this.dUI84;
        }

        public final void n84TFkA9(Drawable drawable) {
            this.ivfTYNl = drawable;
            InterfaceC0582MY3jR interfaceC0582MY3jR = this.rjljd6i;
            if (interfaceC0582MY3jR != null) {
                interfaceC0582MY3jR.aXYSYCVY(drawable);
            }
        }

        public void oyaOvpOs(InterfaceC0582MY3jR interfaceC0582MY3jR) {
            if (this.rjljd6i != null && interfaceC0582MY3jR != null) {
                throw new IllegalStateException("Trying to overwrite the existing callback. Did you send one protection to multiple ProtectionLayouts?");
            }
            this.rjljd6i = interfaceC0582MY3jR;
        }

        public Drawable q1ORKN() {
            return this.ivfTYNl;
        }

        public float qLLw0g() {
            return this.oZ7qYn;
        }

        public int rJCQt16() {
            return this.eszJ2B0a;
        }

        public final void rtsRj(float f10) {
            if (this.oZ7qYn != f10) {
                this.oZ7qYn = f10;
                InterfaceC0582MY3jR interfaceC0582MY3jR = this.rjljd6i;
                if (interfaceC0582MY3jR != null) {
                    interfaceC0582MY3jR.zDWsfFRp(f10);
                }
            }
        }

        public final void sMxPLer(N1vNRFSd n1vNRFSd) {
            if (this.eLbhX59K.equals(n1vNRFSd)) {
                return;
            }
            this.eLbhX59K = n1vNRFSd;
            InterfaceC0582MY3jR interfaceC0582MY3jR = this.rjljd6i;
            if (interfaceC0582MY3jR != null) {
                interfaceC0582MY3jR.oZ7qYn(n1vNRFSd);
            }
        }

        public int uTIfLNK0() {
            return this.aXYSYCVY;
        }

        public N1vNRFSd uYRSwDm() {
            return this.eLbhX59K;
        }

        public float yxejkub() {
            return this.osx7Pl0E;
        }
    }

    public MY3jR(int i10) {
        N1vNRFSd n1vNRFSd = N1vNRFSd.ivfTYNl;
        this.eLbhX59K = n1vNRFSd;
        this.zDWsfFRp = n1vNRFSd;
        this.ivfTYNl = 1.0f;
        this.osx7Pl0E = 1.0f;
        this.dUI84 = 1.0f;
        this.oZ7qYn = 1.0f;
        this.rjljd6i = null;
        this.zPJpxWz = null;
        this.qLLw0g = null;
        if (i10 == 1 || i10 == 2 || i10 == 4 || i10 == 8) {
            this.eszJ2B0a = i10;
            return;
        }
        throw new IllegalArgumentException("Unexpected side: " + i10);
    }

    public N1vNRFSd aXYSYCVY(N1vNRFSd n1vNRFSd, N1vNRFSd n1vNRFSd2, N1vNRFSd n1vNRFSd3) {
        this.eLbhX59K = n1vNRFSd;
        this.zDWsfFRp = n1vNRFSd2;
        this.aXYSYCVY.sMxPLer(n1vNRFSd3);
        return yxejkub();
    }

    public abstract boolean dUI84();

    public C0581MY3jR eLbhX59K() {
        return this.aXYSYCVY;
    }

    public abstract void eszJ2B0a(int i10);

    public int ivfTYNl() {
        return this.eszJ2B0a;
    }

    public void oZ7qYn(Object obj) {
        this.rjljd6i = obj;
    }

    public void q1ORKN(boolean z10) {
        this.aXYSYCVY.mK94T(z10);
    }

    public void qLLw0g(float f10) {
        this.dUI84 = f10;
        uYRSwDm();
    }

    public void rjljd6i(Drawable drawable) {
        this.aXYSYCVY.n84TFkA9(drawable);
    }

    public final void uTIfLNK0() {
        this.aXYSYCVY.rtsRj(this.ivfTYNl * this.osx7Pl0E);
    }

    public final void uYRSwDm() {
        float f10 = this.oZ7qYn * this.dUI84;
        int i10 = this.eszJ2B0a;
        if (i10 == 1) {
            C0581MY3jR c0581MY3jR = this.aXYSYCVY;
            c0581MY3jR.c1pvtY((-(1.0f - f10)) * c0581MY3jR.eszJ2B0a);
            return;
        }
        if (i10 == 2) {
            C0581MY3jR c0581MY3jR2 = this.aXYSYCVY;
            c0581MY3jR2.eImdmIyv((-(1.0f - f10)) * c0581MY3jR2.aXYSYCVY);
        } else if (i10 == 4) {
            C0581MY3jR c0581MY3jR3 = this.aXYSYCVY;
            c0581MY3jR3.c1pvtY((1.0f - f10) * c0581MY3jR3.eszJ2B0a);
        } else {
            if (i10 != 8) {
                return;
            }
            C0581MY3jR c0581MY3jR4 = this.aXYSYCVY;
            c0581MY3jR4.eImdmIyv((1.0f - f10) * c0581MY3jR4.aXYSYCVY);
        }
    }

    public N1vNRFSd yxejkub() {
        int i10;
        N1vNRFSd n1vNRFSdELbhX59K = N1vNRFSd.ivfTYNl;
        int i11 = this.eszJ2B0a;
        if (i11 == 1) {
            i10 = this.eLbhX59K.eszJ2B0a;
            this.aXYSYCVY.eTQUrp(osx7Pl0E(this.zDWsfFRp.eszJ2B0a));
            if (dUI84()) {
                n1vNRFSdELbhX59K = N1vNRFSd.eLbhX59K(osx7Pl0E(i10), 0, 0, 0);
            }
        } else if (i11 == 2) {
            i10 = this.eLbhX59K.aXYSYCVY;
            this.aXYSYCVY.bsO5Vo(osx7Pl0E(this.zDWsfFRp.aXYSYCVY));
            if (dUI84()) {
                n1vNRFSdELbhX59K = N1vNRFSd.eLbhX59K(0, osx7Pl0E(i10), 0, 0);
            }
        } else if (i11 == 4) {
            i10 = this.eLbhX59K.eLbhX59K;
            this.aXYSYCVY.eTQUrp(osx7Pl0E(this.zDWsfFRp.eLbhX59K));
            if (dUI84()) {
                n1vNRFSdELbhX59K = N1vNRFSd.eLbhX59K(0, 0, osx7Pl0E(i10), 0);
            }
        } else if (i11 != 8) {
            i10 = 0;
        } else {
            i10 = this.eLbhX59K.zDWsfFRp;
            this.aXYSYCVY.bsO5Vo(osx7Pl0E(this.zDWsfFRp.zDWsfFRp));
            if (dUI84()) {
                n1vNRFSdELbhX59K = N1vNRFSd.eLbhX59K(0, 0, 0, osx7Pl0E(i10));
            }
        }
        q1ORKN(i10 > 0);
        zPJpxWz(i10 > 0 ? 1.0f : 0.0f);
        qLLw0g(i10 > 0 ? 1.0f : 0.0f);
        return n1vNRFSdELbhX59K;
    }

    public Object zDWsfFRp() {
        return this.rjljd6i;
    }

    public void zPJpxWz(float f10) {
        this.ivfTYNl = f10;
        uTIfLNK0();
    }

    public int osx7Pl0E(int i10) {
        return i10;
    }
}
