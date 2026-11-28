package muq3905x;

import android.os.Handler;
import com.google.android.exoplayer2.LzHtV;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface EY5bX {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public final IMpOqqn.AAnYcst aXYSYCVY;
        public final CopyOnWriteArrayList eLbhX59K;
        public final int eszJ2B0a;
        public final long zDWsfFRp;

        /* JADX INFO: renamed from: muq3905x.EY5bX$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1568MY3jR {
            public EY5bX aXYSYCVY;
            public Handler eszJ2B0a;

            public C1568MY3jR(Handler handler, EY5bX eY5bX) {
                this.eszJ2B0a = handler;
                this.aXYSYCVY = eY5bX;
            }
        }

        public MY3jR() {
            this(new CopyOnWriteArrayList(), 0, null, 0L);
        }

        public final long dUI84(long j10) {
            long jRD35B = t3jmd7k.YcaGN.rD35B(j10);
            if (jRD35B == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return this.zDWsfFRp + jRD35B;
        }

        public void jAM6dcNA(EY5bX eY5bX) {
            for (C1568MY3jR c1568MY3jR : this.eLbhX59K) {
                if (c1568MY3jR.aXYSYCVY == eY5bX) {
                    this.eLbhX59K.remove(c1568MY3jR);
                }
            }
        }

        public void mTWLV(JmXmcSi jmXmcSi, int i10, int i11, LzHtV lzHtV, int i12, Object obj, long j10, long j11) {
            rJCQt16(jmXmcSi, new H8UuVVi(i10, i11, lzHtV, i12, obj, dUI84(j10), dUI84(j11)));
        }

        public void oZ7qYn(int i10, LzHtV lzHtV, int i11, Object obj, long j10) {
            rjljd6i(new H8UuVVi(1, i10, lzHtV, i11, obj, dUI84(j10), -9223372036854775807L));
        }

        public void osx7Pl0E(Handler handler, EY5bX eY5bX) {
            t3jmd7k.MY3jR.ivfTYNl(handler);
            t3jmd7k.MY3jR.ivfTYNl(eY5bX);
            this.eLbhX59K.add(new C1568MY3jR(handler, eY5bX));
        }

        public void q1ORKN(JmXmcSi jmXmcSi, int i10, int i11, LzHtV lzHtV, int i12, Object obj, long j10, long j11) {
            uTIfLNK0(jmXmcSi, new H8UuVVi(i10, i11, lzHtV, i12, obj, dUI84(j10), dUI84(j11)));
        }

        public void qLLw0g(final JmXmcSi jmXmcSi, final H8UuVVi h8UuVVi) {
            for (C1568MY3jR c1568MY3jR : this.eLbhX59K) {
                final EY5bX eY5bX = c1568MY3jR.aXYSYCVY;
                t3jmd7k.YcaGN.sgCXktTD(c1568MY3jR.eszJ2B0a, new Runnable() { // from class: muq3905x.ItX6BnZf
                    @Override // java.lang.Runnable
                    public final void run() {
                        EY5bX.MY3jR mY3jR = this.njNibPNp;
                        eY5bX.fk0tr(mY3jR.eszJ2B0a, mY3jR.aXYSYCVY, jmXmcSi, h8UuVVi);
                    }
                });
            }
        }

        public void rJCQt16(final JmXmcSi jmXmcSi, final H8UuVVi h8UuVVi) {
            for (C1568MY3jR c1568MY3jR : this.eLbhX59K) {
                final EY5bX eY5bX = c1568MY3jR.aXYSYCVY;
                t3jmd7k.YcaGN.sgCXktTD(c1568MY3jR.eszJ2B0a, new Runnable() { // from class: muq3905x.GMtmhHQ
                    @Override // java.lang.Runnable
                    public final void run() {
                        EY5bX.MY3jR mY3jR = this.njNibPNp;
                        eY5bX.egsKh(mY3jR.eszJ2B0a, mY3jR.aXYSYCVY, jmXmcSi, h8UuVVi);
                    }
                });
            }
        }

        public void rjljd6i(final H8UuVVi h8UuVVi) {
            for (C1568MY3jR c1568MY3jR : this.eLbhX59K) {
                final EY5bX eY5bX = c1568MY3jR.aXYSYCVY;
                t3jmd7k.YcaGN.sgCXktTD(c1568MY3jR.eszJ2B0a, new Runnable() { // from class: muq3905x.ZKBAd
                    @Override // java.lang.Runnable
                    public final void run() {
                        EY5bX.MY3jR mY3jR = this.njNibPNp;
                        eY5bX.oyaOvpOs(mY3jR.eszJ2B0a, mY3jR.aXYSYCVY, h8UuVVi);
                    }
                });
            }
        }

        public MY3jR rtsRj(int i10, IMpOqqn.AAnYcst aAnYcst, long j10) {
            return new MY3jR(this.eLbhX59K, i10, aAnYcst, j10);
        }

        public void uTIfLNK0(final JmXmcSi jmXmcSi, final H8UuVVi h8UuVVi) {
            for (C1568MY3jR c1568MY3jR : this.eLbhX59K) {
                final EY5bX eY5bX = c1568MY3jR.aXYSYCVY;
                t3jmd7k.YcaGN.sgCXktTD(c1568MY3jR.eszJ2B0a, new Runnable() { // from class: muq3905x.PGzD6265
                    @Override // java.lang.Runnable
                    public final void run() {
                        EY5bX.MY3jR mY3jR = this.njNibPNp;
                        eY5bX.sMxPLer(mY3jR.eszJ2B0a, mY3jR.aXYSYCVY, jmXmcSi, h8UuVVi);
                    }
                });
            }
        }

        public void uYRSwDm(JmXmcSi jmXmcSi, int i10, int i11, LzHtV lzHtV, int i12, Object obj, long j10, long j11, IOException iOException, boolean z10) {
            yxejkub(jmXmcSi, new H8UuVVi(i10, i11, lzHtV, i12, obj, dUI84(j10), dUI84(j11)), iOException, z10);
        }

        public void yxejkub(final JmXmcSi jmXmcSi, final H8UuVVi h8UuVVi, final IOException iOException, final boolean z10) {
            for (C1568MY3jR c1568MY3jR : this.eLbhX59K) {
                final EY5bX eY5bX = c1568MY3jR.aXYSYCVY;
                t3jmd7k.YcaGN.sgCXktTD(c1568MY3jR.eszJ2B0a, new Runnable() { // from class: muq3905x.AliKj1I
                    @Override // java.lang.Runnable
                    public final void run() {
                        EY5bX.MY3jR mY3jR = this.njNibPNp;
                        eY5bX.mK94T(mY3jR.eszJ2B0a, mY3jR.aXYSYCVY, jmXmcSi, h8UuVVi, iOException, z10);
                    }
                });
            }
        }

        public void zPJpxWz(JmXmcSi jmXmcSi, int i10, int i11, LzHtV lzHtV, int i12, Object obj, long j10, long j11) {
            qLLw0g(jmXmcSi, new H8UuVVi(i10, i11, lzHtV, i12, obj, dUI84(j10), dUI84(j11)));
        }

        public MY3jR(CopyOnWriteArrayList copyOnWriteArrayList, int i10, IMpOqqn.AAnYcst aAnYcst, long j10) {
            this.eLbhX59K = copyOnWriteArrayList;
            this.eszJ2B0a = i10;
            this.aXYSYCVY = aAnYcst;
            this.zDWsfFRp = j10;
        }
    }

    void egsKh(int i10, IMpOqqn.AAnYcst aAnYcst, JmXmcSi jmXmcSi, H8UuVVi h8UuVVi);

    void fk0tr(int i10, IMpOqqn.AAnYcst aAnYcst, JmXmcSi jmXmcSi, H8UuVVi h8UuVVi);

    void mK94T(int i10, IMpOqqn.AAnYcst aAnYcst, JmXmcSi jmXmcSi, H8UuVVi h8UuVVi, IOException iOException, boolean z10);

    void oyaOvpOs(int i10, IMpOqqn.AAnYcst aAnYcst, H8UuVVi h8UuVVi);

    void sMxPLer(int i10, IMpOqqn.AAnYcst aAnYcst, JmXmcSi jmXmcSi, H8UuVVi h8UuVVi);
}
