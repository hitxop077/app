package tbabm;

import android.os.Handler;
import android.os.SystemClock;
import com.google.android.exoplayer2.LzHtV;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface H8UuVVi {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final H8UuVVi aXYSYCVY;
        public final Handler eszJ2B0a;

        public MY3jR(Handler handler, H8UuVVi h8UuVVi) {
            this.eszJ2B0a = h8UuVVi != null ? (Handler) t3jmd7k.MY3jR.ivfTYNl(handler) : null;
            this.aXYSYCVY = h8UuVVi;
        }

        public static /* synthetic */ void eLbhX59K(MY3jR mY3jR, btej7.N1vNRFSd n1vNRFSd) {
            mY3jR.getClass();
            n1vNRFSd.eLbhX59K();
            ((H8UuVVi) YcaGN.zPJpxWz(mY3jR.aXYSYCVY)).oZ7qYn(n1vNRFSd);
        }

        public static /* synthetic */ void rjljd6i(MY3jR mY3jR, LzHtV lzHtV, btej7.HicDZW hicDZW) {
            ((H8UuVVi) YcaGN.zPJpxWz(mY3jR.aXYSYCVY)).eImdmIyv(lzHtV);
            ((H8UuVVi) YcaGN.zPJpxWz(mY3jR.aXYSYCVY)).rtsRj(lzHtV, hicDZW);
        }

        public void jAM6dcNA(final long j10, final int i10) {
            Handler handler = this.eszJ2B0a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: tbabm.XR9Xco
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((H8UuVVi) YcaGN.zPJpxWz(this.njNibPNp.aXYSYCVY)).dUI84(j10, i10);
                    }
                });
            }
        }

        public void mTWLV(final LzHtV lzHtV, final btej7.HicDZW hicDZW) {
            Handler handler = this.eszJ2B0a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: tbabm.Jg4Z0Io9
                    @Override // java.lang.Runnable
                    public final void run() {
                        H8UuVVi.MY3jR.rjljd6i(this.njNibPNp, lzHtV, hicDZW);
                    }
                });
            }
        }

        public void oyaOvpOs(final RkdvoZ rkdvoZ) {
            Handler handler = this.eszJ2B0a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: tbabm.SFMiYa
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((H8UuVVi) YcaGN.zPJpxWz(this.njNibPNp.aXYSYCVY)).onVideoSizeChanged(rkdvoZ);
                    }
                });
            }
        }

        public void q1ORKN(final String str) {
            Handler handler = this.eszJ2B0a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: tbabm.Gyx10a
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((H8UuVVi) YcaGN.zPJpxWz(this.njNibPNp.aXYSYCVY)).aXYSYCVY(str);
                    }
                });
            }
        }

        public void qLLw0g(final String str, final long j10, final long j11) {
            Handler handler = this.eszJ2B0a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: tbabm.AXWzg4r
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((H8UuVVi) YcaGN.zPJpxWz(this.njNibPNp.aXYSYCVY)).rjljd6i(str, j10, j11);
                    }
                });
            }
        }

        public void rJCQt16(final Object obj) {
            if (this.eszJ2B0a != null) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.eszJ2B0a.post(new Runnable() { // from class: tbabm.VI3TfJlk
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((H8UuVVi) YcaGN.zPJpxWz(this.njNibPNp.aXYSYCVY)).mTWLV(obj, jElapsedRealtime);
                    }
                });
            }
        }

        public void rtsRj(final Exception exc) {
            Handler handler = this.eszJ2B0a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: tbabm.O5Z56VT6
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((H8UuVVi) YcaGN.zPJpxWz(this.njNibPNp.aXYSYCVY)).uTIfLNK0(exc);
                    }
                });
            }
        }

        public void uTIfLNK0(final btej7.N1vNRFSd n1vNRFSd) {
            n1vNRFSd.eLbhX59K();
            Handler handler = this.eszJ2B0a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: tbabm.NUIvmoc
                    @Override // java.lang.Runnable
                    public final void run() {
                        H8UuVVi.MY3jR.eLbhX59K(this.njNibPNp, n1vNRFSd);
                    }
                });
            }
        }

        public void uYRSwDm(final int i10, final long j10) {
            Handler handler = this.eszJ2B0a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: tbabm.U080F
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((H8UuVVi) YcaGN.zPJpxWz(this.njNibPNp.aXYSYCVY)).ivfTYNl(i10, j10);
                    }
                });
            }
        }

        public void yxejkub(final btej7.N1vNRFSd n1vNRFSd) {
            Handler handler = this.eszJ2B0a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: tbabm.JmXmcSi
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((H8UuVVi) YcaGN.zPJpxWz(this.njNibPNp.aXYSYCVY)).zPJpxWz(n1vNRFSd);
                    }
                });
            }
        }
    }

    void aXYSYCVY(String str);

    void dUI84(long j10, int i10);

    void ivfTYNl(int i10, long j10);

    void mTWLV(Object obj, long j10);

    void oZ7qYn(btej7.N1vNRFSd n1vNRFSd);

    void onVideoSizeChanged(RkdvoZ rkdvoZ);

    void rjljd6i(String str, long j10, long j11);

    void rtsRj(LzHtV lzHtV, btej7.HicDZW hicDZW);

    void uTIfLNK0(Exception exc);

    void zPJpxWz(btej7.N1vNRFSd n1vNRFSd);

    default void eImdmIyv(LzHtV lzHtV) {
    }
}
