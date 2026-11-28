package q57uv07c;

import android.media.AudioTrack;
import android.os.SystemClock;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XR9Xco {
    public final long[] aXYSYCVY;
    public int bsO5Vo;
    public long c1pvtY;
    public int dUI84;
    public long eImdmIyv;
    public AudioTrack eLbhX59K;
    public long eTQUrp;
    public final MY3jR eszJ2B0a;
    public long fk0tr;
    public long gA0EO;
    public int ivfTYNl;
    public long jAM6dcNA;
    public boolean jdF33N;
    public long mK94T;
    public boolean mTWLV;
    public long n84TFkA9;
    public long nyeBEo;
    public boolean oZ7qYn;
    public Jg4Z0Io9 osx7Pl0E;
    public long oyaOvpOs;
    public long q1ORKN;
    public boolean qLLw0g;
    public boolean rJCQt16;
    public long rjljd6i;
    public long rtsRj;
    public int sMxPLer;
    public long uTIfLNK0;
    public Method uYRSwDm;
    public long wtGiK9b;
    public long yxejkub;
    public int zDWsfFRp;
    public float zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void aXYSYCVY(long j10);

        void eLbhX59K(long j10, long j11, long j12, long j13);

        void eszJ2B0a(long j10, long j11, long j12, long j13);

        void ivfTYNl(long j10);

        void zDWsfFRp(int i10, long j10);
    }

    public XR9Xco(MY3jR mY3jR) {
        this.eszJ2B0a = (MY3jR) t3jmd7k.MY3jR.ivfTYNl(mY3jR);
        if (t3jmd7k.YcaGN.eszJ2B0a >= 18) {
            try {
                this.uYRSwDm = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.aXYSYCVY = new long[10];
    }

    public static boolean mTWLV(int i10) {
        if (t3jmd7k.YcaGN.eszJ2B0a < 23) {
            return i10 == 5 || i10 == 6;
        }
        return false;
    }

    public final long aXYSYCVY(long j10) {
        return (j10 * 1000000) / ((long) this.dUI84);
    }

    public void bsO5Vo() {
        ((Jg4Z0Io9) t3jmd7k.MY3jR.ivfTYNl(this.osx7Pl0E)).dUI84();
    }

    public final long dUI84() {
        return aXYSYCVY(osx7Pl0E());
    }

    public int eLbhX59K(long j10) {
        return this.ivfTYNl - ((int) (j10 - (osx7Pl0E() * ((long) this.zDWsfFRp))));
    }

    public final boolean eszJ2B0a() {
        return this.oZ7qYn && ((AudioTrack) t3jmd7k.MY3jR.ivfTYNl(this.eLbhX59K)).getPlayState() == 2 && osx7Pl0E() == 0;
    }

    public long ivfTYNl(long j10) {
        return t3jmd7k.YcaGN.rD35B(aXYSYCVY(j10 - osx7Pl0E()));
    }

    public void jAM6dcNA() {
        rtsRj();
        this.eLbhX59K = null;
        this.osx7Pl0E = null;
    }

    public void n84TFkA9(float f10) {
        this.zPJpxWz = f10;
        Jg4Z0Io9 jg4Z0Io9 = this.osx7Pl0E;
        if (jg4Z0Io9 != null) {
            jg4Z0Io9.dUI84();
        }
    }

    public void oZ7qYn(long j10) {
        this.mK94T = osx7Pl0E();
        this.c1pvtY = SystemClock.elapsedRealtime() * 1000;
        this.eTQUrp = j10;
    }

    public final long osx7Pl0E() {
        AudioTrack audioTrack = (AudioTrack) t3jmd7k.MY3jR.ivfTYNl(this.eLbhX59K);
        if (this.c1pvtY != -9223372036854775807L) {
            return Math.min(this.eTQUrp, this.mK94T + ((((SystemClock.elapsedRealtime() * 1000) - this.c1pvtY) * ((long) this.dUI84)) / 1000000));
        }
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
        if (this.oZ7qYn) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.n84TFkA9 = this.rtsRj;
            }
            playbackHeadPosition += this.n84TFkA9;
        }
        if (t3jmd7k.YcaGN.eszJ2B0a <= 29) {
            if (playbackHeadPosition == 0 && this.rtsRj > 0 && playState == 3) {
                if (this.eImdmIyv == -9223372036854775807L) {
                    this.eImdmIyv = SystemClock.elapsedRealtime();
                }
                return this.rtsRj;
            }
            this.eImdmIyv = -9223372036854775807L;
        }
        if (this.rtsRj > playbackHeadPosition) {
            this.oyaOvpOs++;
        }
        this.rtsRj = playbackHeadPosition;
        return playbackHeadPosition + (this.oyaOvpOs << 32);
    }

    public void oyaOvpOs(AudioTrack audioTrack, boolean z10, int i10, int i11, int i12) {
        this.eLbhX59K = audioTrack;
        this.zDWsfFRp = i11;
        this.ivfTYNl = i12;
        this.osx7Pl0E = new Jg4Z0Io9(audioTrack);
        this.dUI84 = audioTrack.getSampleRate();
        this.oZ7qYn = z10 && mTWLV(i10);
        boolean zYRhi0ouT = t3jmd7k.YcaGN.yRhi0ouT(i10);
        this.rJCQt16 = zYRhi0ouT;
        this.rjljd6i = zYRhi0ouT ? aXYSYCVY(i12 / i11) : -9223372036854775807L;
        this.rtsRj = 0L;
        this.oyaOvpOs = 0L;
        this.n84TFkA9 = 0L;
        this.mTWLV = false;
        this.c1pvtY = -9223372036854775807L;
        this.eImdmIyv = -9223372036854775807L;
        this.jAM6dcNA = 0L;
        this.yxejkub = 0L;
        this.zPJpxWz = 1.0f;
    }

    public boolean q1ORKN(long j10) {
        int playState = ((AudioTrack) t3jmd7k.MY3jR.ivfTYNl(this.eLbhX59K)).getPlayState();
        if (this.oZ7qYn) {
            if (playState == 2) {
                this.mTWLV = false;
                return false;
            }
            if (playState == 1 && osx7Pl0E() == 0) {
                return false;
            }
        }
        boolean z10 = this.mTWLV;
        boolean zRjljd6i = rjljd6i(j10);
        this.mTWLV = zRjljd6i;
        if (z10 && !zRjljd6i && playState != 1) {
            this.eszJ2B0a.zDWsfFRp(this.ivfTYNl, t3jmd7k.YcaGN.rD35B(this.rjljd6i));
        }
        return true;
    }

    public boolean qLLw0g(long j10) {
        return this.eImdmIyv != -9223372036854775807L && j10 > 0 && SystemClock.elapsedRealtime() - this.eImdmIyv >= 200;
    }

    public boolean rJCQt16() {
        rtsRj();
        if (this.c1pvtY != -9223372036854775807L) {
            return false;
        }
        ((Jg4Z0Io9) t3jmd7k.MY3jR.ivfTYNl(this.osx7Pl0E)).dUI84();
        return true;
    }

    public boolean rjljd6i(long j10) {
        return j10 > osx7Pl0E() || eszJ2B0a();
    }

    public final void rtsRj() {
        this.q1ORKN = 0L;
        this.sMxPLer = 0;
        this.bsO5Vo = 0;
        this.uTIfLNK0 = 0L;
        this.wtGiK9b = 0L;
        this.fk0tr = 0L;
        this.qLLw0g = false;
    }

    public final void uTIfLNK0(long j10, long j11) {
        Jg4Z0Io9 jg4Z0Io9 = (Jg4Z0Io9) t3jmd7k.MY3jR.ivfTYNl(this.osx7Pl0E);
        if (jg4Z0Io9.ivfTYNl(j10)) {
            long jELbhX59K = jg4Z0Io9.eLbhX59K();
            long jAXYSYCVY = jg4Z0Io9.aXYSYCVY();
            if (Math.abs(jELbhX59K - j10) > 5000000) {
                this.eszJ2B0a.eLbhX59K(jAXYSYCVY, jELbhX59K, j10, j11);
                jg4Z0Io9.osx7Pl0E();
            } else if (Math.abs(aXYSYCVY(jAXYSYCVY) - j11) <= 5000000) {
                jg4Z0Io9.eszJ2B0a();
            } else {
                this.eszJ2B0a.eszJ2B0a(jAXYSYCVY, jELbhX59K, j10, j11);
                jg4Z0Io9.osx7Pl0E();
            }
        }
    }

    public final void uYRSwDm() {
        long jDUI84 = dUI84();
        if (jDUI84 == 0) {
            return;
        }
        long jNanoTime = System.nanoTime() / 1000;
        if (jNanoTime - this.uTIfLNK0 >= 30000) {
            long[] jArr = this.aXYSYCVY;
            int i10 = this.bsO5Vo;
            jArr[i10] = jDUI84 - jNanoTime;
            this.bsO5Vo = (i10 + 1) % 10;
            int i11 = this.sMxPLer;
            if (i11 < 10) {
                this.sMxPLer = i11 + 1;
            }
            this.uTIfLNK0 = jNanoTime;
            this.q1ORKN = 0L;
            int i12 = 0;
            while (true) {
                int i13 = this.sMxPLer;
                if (i12 >= i13) {
                    break;
                }
                this.q1ORKN += this.aXYSYCVY[i12] / ((long) i13);
                i12++;
            }
        }
        if (this.oZ7qYn) {
            return;
        }
        uTIfLNK0(jNanoTime, jDUI84);
        yxejkub(jNanoTime);
    }

    public final void yxejkub(long j10) {
        Method method;
        if (!this.rJCQt16 || (method = this.uYRSwDm) == null || j10 - this.jAM6dcNA < 500000) {
            return;
        }
        try {
            long jIntValue = (((long) ((Integer) t3jmd7k.YcaGN.zPJpxWz((Integer) method.invoke(t3jmd7k.MY3jR.ivfTYNl(this.eLbhX59K), null))).intValue()) * 1000) - this.rjljd6i;
            this.yxejkub = jIntValue;
            long jMax = Math.max(jIntValue, 0L);
            this.yxejkub = jMax;
            if (jMax > 5000000) {
                this.eszJ2B0a.ivfTYNl(jMax);
                this.yxejkub = 0L;
            }
        } catch (Exception unused) {
            this.uYRSwDm = null;
        }
        this.jAM6dcNA = j10;
    }

    public long zDWsfFRp(boolean z10) {
        long jDUI84;
        if (((AudioTrack) t3jmd7k.MY3jR.ivfTYNl(this.eLbhX59K)).getPlayState() == 3) {
            uYRSwDm();
        }
        long jNanoTime = System.nanoTime() / 1000;
        Jg4Z0Io9 jg4Z0Io9 = (Jg4Z0Io9) t3jmd7k.MY3jR.ivfTYNl(this.osx7Pl0E);
        boolean zZDWsfFRp = jg4Z0Io9.zDWsfFRp();
        if (zZDWsfFRp) {
            jDUI84 = aXYSYCVY(jg4Z0Io9.aXYSYCVY()) + t3jmd7k.YcaGN.yiLiUsMh(jNanoTime - jg4Z0Io9.eLbhX59K(), this.zPJpxWz);
        } else {
            jDUI84 = this.sMxPLer == 0 ? dUI84() : this.q1ORKN + jNanoTime;
            if (!z10) {
                jDUI84 = Math.max(0L, jDUI84 - this.yxejkub);
            }
        }
        if (this.jdF33N != zZDWsfFRp) {
            this.fk0tr = this.wtGiK9b;
            this.gA0EO = this.nyeBEo;
        }
        long j10 = jNanoTime - this.fk0tr;
        if (j10 < 1000000) {
            long jYiLiUsMh = this.gA0EO + t3jmd7k.YcaGN.yiLiUsMh(j10, this.zPJpxWz);
            long j11 = (j10 * 1000) / 1000000;
            jDUI84 = ((jDUI84 * j11) + ((1000 - j11) * jYiLiUsMh)) / 1000;
        }
        if (!this.qLLw0g) {
            long j12 = this.nyeBEo;
            if (jDUI84 > j12) {
                this.qLLw0g = true;
                this.eszJ2B0a.aXYSYCVY(System.currentTimeMillis() - t3jmd7k.YcaGN.rD35B(t3jmd7k.YcaGN.wZvYQ(t3jmd7k.YcaGN.rD35B(jDUI84 - j12), this.zPJpxWz)));
            }
        }
        this.wtGiK9b = jNanoTime;
        this.nyeBEo = jDUI84;
        this.jdF33N = zZDWsfFRp;
        return jDUI84;
    }

    public boolean zPJpxWz() {
        return ((AudioTrack) t3jmd7k.MY3jR.ivfTYNl(this.eLbhX59K)).getPlayState() == 3;
    }
}
