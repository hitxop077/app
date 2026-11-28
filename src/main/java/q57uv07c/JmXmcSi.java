package q57uv07c;

import com.google.android.exoplayer2.LzHtV;
import com.google.android.exoplayer2.Xad7syi;
import java.nio.ByteBuffer;
import w071tq0.CPitRVD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface JmXmcSi {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Exception {
        public final int audioTrackState;
        public final LzHtV format;
        public final boolean isRecoverable;

        public AAnYcst(int i10, int i11, int i12, int i13, LzHtV lzHtV, boolean z10, Exception exc) {
            String str = z10 ? " (recoverable)" : "";
            StringBuilder sb2 = new StringBuilder(str.length() + 80);
            sb2.append("AudioTrack init failed ");
            sb2.append(i10);
            sb2.append(" ");
            sb2.append("Config(");
            sb2.append(i11);
            sb2.append(", ");
            sb2.append(i12);
            sb2.append(", ");
            sb2.append(i13);
            sb2.append(")");
            sb2.append(str);
            super(sb2.toString(), exc);
            this.audioTrackState = i10;
            this.isRecoverable = z10;
            this.format = lzHtV;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Exception {
        public final long actualPresentationTimeUs;
        public final long expectedPresentationTimeUs;

        public LNd998w(long j10, long j11) {
            StringBuilder sb2 = new StringBuilder(103);
            sb2.append("Unexpected audio track timestamp discontinuity: expected ");
            sb2.append(j11);
            sb2.append(", got ");
            sb2.append(j10);
            super(sb2.toString());
            this.actualPresentationTimeUs = j10;
            this.expectedPresentationTimeUs = j11;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Exception {
        public final int errorCode;
        public final LzHtV format;
        public final boolean isRecoverable;

        public N1vNRFSd(int i10, LzHtV lzHtV, boolean z10) {
            StringBuilder sb2 = new StringBuilder(36);
            sb2.append("AudioTrack write failed: ");
            sb2.append(i10);
            super(sb2.toString());
            this.isRecoverable = z10;
            this.errorCode = i10;
            this.format = lzHtV;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void aXYSYCVY(long j10);

        void eLbhX59K(int i10, long j10, long j11);

        void eszJ2B0a(Exception exc);

        void ivfTYNl();

        void onSkipSilenceEnabledChanged(boolean z10);

        void osx7Pl0E();

        void zDWsfFRp(long j10);
    }

    boolean aXYSYCVY(LzHtV lzHtV);

    void bsO5Vo(LzHtV lzHtV, int i10, int[] iArr);

    void dUI84();

    boolean eLbhX59K();

    void eszJ2B0a();

    void flush();

    void ivfTYNl(Xad7syi xad7syi);

    int jAM6dcNA(LzHtV lzHtV);

    boolean mTWLV(ByteBuffer byteBuffer, long j10, int i10);

    void n84TFkA9();

    void oZ7qYn();

    Xad7syi osx7Pl0E();

    long oyaOvpOs(boolean z10);

    boolean q1ORKN();

    void qLLw0g();

    void rJCQt16(RFQ3AA8 rfq3aa8);

    void reset();

    void rjljd6i(q57uv07c.N1vNRFSd n1vNRFSd);

    void rtsRj();

    void sMxPLer(boolean z10);

    void uTIfLNK0(CPitRVD cPitRVD);

    void uYRSwDm(int i10);

    void yxejkub(H8UuVVi h8UuVVi);

    void zDWsfFRp();

    void zPJpxWz(float f10);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Exception {
        public final LzHtV format;

        public MY3jR(Throwable th2, LzHtV lzHtV) {
            super(th2);
            this.format = lzHtV;
        }

        public MY3jR(String str, LzHtV lzHtV) {
            super(str);
            this.format = lzHtV;
        }
    }
}
