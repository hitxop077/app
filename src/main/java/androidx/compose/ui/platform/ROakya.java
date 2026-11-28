package androidx.compose.ui.platform;

import android.os.Parcel;
import android.util.Base64;
import androidx.compose.ui.graphics.IY86dI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ROakya {
    public Parcel eszJ2B0a = Parcel.obtain();

    public final void aXYSYCVY(float f10) {
        this.eszJ2B0a.writeFloat(f10);
    }

    public final void dUI84(androidx.compose.ui.text.style.Lx1jI lx1jI) {
        eLbhX59K(lx1jI.ivfTYNl());
    }

    public final void eLbhX59K(int i10) {
        this.eszJ2B0a.writeInt(i10);
    }

    public final void eszJ2B0a(byte b10) {
        this.eszJ2B0a.writeByte(b10);
    }

    public final void ivfTYNl(androidx.compose.ui.text.EY5bX eY5bX) {
        long jDUI84 = eY5bX.dUI84();
        androidx.compose.ui.graphics.ANa7XE.MY3jR mY3jR = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY;
        if (!androidx.compose.ui.graphics.ANa7XE.yxejkub(jDUI84, mY3jR.osx7Pl0E())) {
            eszJ2B0a((byte) 1);
            uTIfLNK0(eY5bX.dUI84());
        }
        long jQLLw0g = eY5bX.qLLw0g();
        fxz8mb.Jg4Z0Io9.MY3jR mY3jR2 = fxz8mb.Jg4Z0Io9.aXYSYCVY;
        if (!fxz8mb.Jg4Z0Io9.ivfTYNl(jQLLw0g, mY3jR2.eszJ2B0a())) {
            eszJ2B0a((byte) 2);
            zPJpxWz(eY5bX.qLLw0g());
        }
        androidx.compose.ui.text.font.ZKBAd zKBAdUYRSwDm = eY5bX.uYRSwDm();
        if (zKBAdUYRSwDm != null) {
            eszJ2B0a((byte) 3);
            osx7Pl0E(zKBAdUYRSwDm);
        }
        androidx.compose.ui.text.font.IMpOqqn iMpOqqnQ1ORKN = eY5bX.q1ORKN();
        if (iMpOqqnQ1ORKN != null) {
            int iRjljd6i = iMpOqqnQ1ORKN.rjljd6i();
            eszJ2B0a((byte) 4);
            yxejkub(iRjljd6i);
        }
        androidx.compose.ui.text.font.PGzD6265 pGzD6265UTIfLNK0 = eY5bX.uTIfLNK0();
        if (pGzD6265UTIfLNK0 != null) {
            int iUTIfLNK0 = pGzD6265UTIfLNK0.uTIfLNK0();
            eszJ2B0a((byte) 5);
            q1ORKN(iUTIfLNK0);
        }
        String strZPJpxWz = eY5bX.zPJpxWz();
        if (strZPJpxWz != null) {
            eszJ2B0a((byte) 6);
            rjljd6i(strZPJpxWz);
        }
        if (!fxz8mb.Jg4Z0Io9.ivfTYNl(eY5bX.yxejkub(), mY3jR2.eszJ2B0a())) {
            eszJ2B0a((byte) 7);
            zPJpxWz(eY5bX.yxejkub());
        }
        androidx.compose.ui.text.style.MY3jR mY3jRIvfTYNl = eY5bX.ivfTYNl();
        if (mY3jRIvfTYNl != null) {
            float fZPJpxWz = mY3jRIvfTYNl.zPJpxWz();
            eszJ2B0a((byte) 8);
            qLLw0g(fZPJpxWz);
        }
        androidx.compose.ui.text.style.U080F u080fN84TFkA9 = eY5bX.n84TFkA9();
        if (u080fN84TFkA9 != null) {
            eszJ2B0a((byte) 9);
            oZ7qYn(u080fN84TFkA9);
        }
        if (!androidx.compose.ui.graphics.ANa7XE.yxejkub(eY5bX.zDWsfFRp(), mY3jR.osx7Pl0E())) {
            eszJ2B0a((byte) 10);
            uTIfLNK0(eY5bX.zDWsfFRp());
        }
        androidx.compose.ui.text.style.Lx1jI lx1jIRtsRj = eY5bX.rtsRj();
        if (lx1jIRtsRj != null) {
            eszJ2B0a((byte) 11);
            dUI84(lx1jIRtsRj);
        }
        IY86dI iY86dIJAM6dcNA = eY5bX.jAM6dcNA();
        if (iY86dIJAM6dcNA != null) {
            eszJ2B0a((byte) 12);
            zDWsfFRp(iY86dIJAM6dcNA);
        }
    }

    public final String mTWLV() {
        return Base64.encodeToString(this.eszJ2B0a.marshall(), 0);
    }

    public final void oZ7qYn(androidx.compose.ui.text.style.U080F u080f) {
        aXYSYCVY(u080f.aXYSYCVY());
        aXYSYCVY(u080f.eLbhX59K());
    }

    public final void osx7Pl0E(androidx.compose.ui.text.font.ZKBAd zKBAd) {
        eLbhX59K(zKBAd.n84TFkA9());
    }

    public final void q1ORKN(int i10) {
        androidx.compose.ui.text.font.PGzD6265.MY3jR mY3jR = androidx.compose.ui.text.font.PGzD6265.aXYSYCVY;
        byte b10 = 0;
        if (!androidx.compose.ui.text.font.PGzD6265.oZ7qYn(i10, mY3jR.aXYSYCVY())) {
            if (androidx.compose.ui.text.font.PGzD6265.oZ7qYn(i10, mY3jR.eszJ2B0a())) {
                b10 = 1;
            } else if (androidx.compose.ui.text.font.PGzD6265.oZ7qYn(i10, mY3jR.zDWsfFRp())) {
                b10 = 2;
            } else if (androidx.compose.ui.text.font.PGzD6265.oZ7qYn(i10, mY3jR.eLbhX59K())) {
                b10 = 3;
            }
        }
        eszJ2B0a(b10);
    }

    public final void qLLw0g(float f10) {
        aXYSYCVY(f10);
    }

    public final void rJCQt16() {
        this.eszJ2B0a.recycle();
        this.eszJ2B0a = Parcel.obtain();
    }

    public final void rjljd6i(String str) {
        this.eszJ2B0a.writeString(str);
    }

    public final void uTIfLNK0(long j10) {
        uYRSwDm(j10);
    }

    public final void uYRSwDm(long j10) {
        this.eszJ2B0a.writeLong(j10);
    }

    public final void yxejkub(int i10) {
        androidx.compose.ui.text.font.IMpOqqn.MY3jR mY3jR = androidx.compose.ui.text.font.IMpOqqn.aXYSYCVY;
        byte b10 = 0;
        if (!androidx.compose.ui.text.font.IMpOqqn.osx7Pl0E(i10, mY3jR.aXYSYCVY()) && androidx.compose.ui.text.font.IMpOqqn.osx7Pl0E(i10, mY3jR.eszJ2B0a())) {
            b10 = 1;
        }
        eszJ2B0a(b10);
    }

    public final void zDWsfFRp(IY86dI iY86dI) {
        uTIfLNK0(iY86dI.eLbhX59K());
        aXYSYCVY(fu36n3.W7Cnq5.uTIfLNK0(iY86dI.zDWsfFRp()));
        aXYSYCVY(fu36n3.W7Cnq5.uYRSwDm(iY86dI.zDWsfFRp()));
        aXYSYCVY(iY86dI.aXYSYCVY());
    }

    public final void zPJpxWz(long j10) {
        long jDUI84 = fxz8mb.Jg4Z0Io9.dUI84(j10);
        fxz8mb.H8UuVVi.MY3jR mY3jR = fxz8mb.H8UuVVi.aXYSYCVY;
        byte b10 = 0;
        if (!fxz8mb.H8UuVVi.dUI84(jDUI84, mY3jR.eLbhX59K())) {
            if (fxz8mb.H8UuVVi.dUI84(jDUI84, mY3jR.aXYSYCVY())) {
                b10 = 1;
            } else if (fxz8mb.H8UuVVi.dUI84(jDUI84, mY3jR.eszJ2B0a())) {
                b10 = 2;
            }
        }
        eszJ2B0a(b10);
        if (fxz8mb.H8UuVVi.dUI84(fxz8mb.Jg4Z0Io9.dUI84(j10), mY3jR.eLbhX59K())) {
            return;
        }
        aXYSYCVY(fxz8mb.Jg4Z0Io9.oZ7qYn(j10));
    }
}
