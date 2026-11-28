package com.google.android.exoplayer2;

import android.os.SystemClock;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AXWzg4r implements PI2oT3rO {
    public final float aXYSYCVY;
    public final float dUI84;
    public final long eLbhX59K;
    public final float eszJ2B0a;
    public final long ivfTYNl;
    public long jAM6dcNA;
    public float mTWLV;
    public long oZ7qYn;
    public final long osx7Pl0E;
    public long q1ORKN;
    public long qLLw0g;
    public long rJCQt16;
    public long rjljd6i;
    public long rtsRj;
    public long uTIfLNK0;
    public float uYRSwDm;
    public float yxejkub;
    public final float zDWsfFRp;
    public long zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public float eszJ2B0a = 0.97f;
        public float aXYSYCVY = 1.03f;
        public long eLbhX59K = 1000;
        public float zDWsfFRp = 1.0E-7f;
        public long ivfTYNl = t3jmd7k.YcaGN.asrpyB(20);
        public long osx7Pl0E = t3jmd7k.YcaGN.asrpyB(500);
        public float dUI84 = 0.999f;

        public AXWzg4r eszJ2B0a() {
            return new AXWzg4r(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84);
        }
    }

    public static long oZ7qYn(long j10, long j11, float f10) {
        return (long) ((j10 * f10) + ((1.0f - f10) * j11));
    }

    @Override // com.google.android.exoplayer2.PI2oT3rO
    public float aXYSYCVY(long j10, long j11) {
        if (this.oZ7qYn == -9223372036854775807L) {
            return 1.0f;
        }
        rjljd6i(j10, j11);
        if (this.rJCQt16 != -9223372036854775807L && SystemClock.elapsedRealtime() - this.rJCQt16 < this.eLbhX59K) {
            return this.mTWLV;
        }
        this.rJCQt16 = SystemClock.elapsedRealtime();
        osx7Pl0E(j10);
        long j12 = j10 - this.uTIfLNK0;
        if (Math.abs(j12) < this.ivfTYNl) {
            this.mTWLV = 1.0f;
        } else {
            this.mTWLV = t3jmd7k.YcaGN.yxejkub((this.zDWsfFRp * j12) + 1.0f, this.yxejkub, this.uYRSwDm);
        }
        return this.mTWLV;
    }

    public final void dUI84() {
        long j10 = this.oZ7qYn;
        if (j10 != -9223372036854775807L) {
            long j11 = this.rjljd6i;
            if (j11 != -9223372036854775807L) {
                j10 = j11;
            }
            long j12 = this.qLLw0g;
            if (j12 != -9223372036854775807L && j10 < j12) {
                j10 = j12;
            }
            long j13 = this.q1ORKN;
            if (j13 != -9223372036854775807L && j10 > j13) {
                j10 = j13;
            }
        } else {
            j10 = -9223372036854775807L;
        }
        if (this.zPJpxWz == j10) {
            return;
        }
        this.zPJpxWz = j10;
        this.uTIfLNK0 = j10;
        this.jAM6dcNA = -9223372036854775807L;
        this.rtsRj = -9223372036854775807L;
        this.rJCQt16 = -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.PI2oT3rO
    public long eLbhX59K() {
        return this.uTIfLNK0;
    }

    @Override // com.google.android.exoplayer2.PI2oT3rO
    public void eszJ2B0a(HUx1xD.W7Cnq5 w7Cnq5) {
        this.oZ7qYn = t3jmd7k.YcaGN.asrpyB(w7Cnq5.njNibPNp);
        this.qLLw0g = t3jmd7k.YcaGN.asrpyB(w7Cnq5.vo5p9AUA);
        this.q1ORKN = t3jmd7k.YcaGN.asrpyB(w7Cnq5.gmzPK);
        float f10 = w7Cnq5.zYD7SXW6;
        if (f10 == -3.4028235E38f) {
            f10 = this.eszJ2B0a;
        }
        this.yxejkub = f10;
        float f11 = w7Cnq5.xINpNt2d;
        if (f11 == -3.4028235E38f) {
            f11 = this.aXYSYCVY;
        }
        this.uYRSwDm = f11;
        if (f10 == 1.0f && f11 == 1.0f) {
            this.oZ7qYn = -9223372036854775807L;
        }
        dUI84();
    }

    @Override // com.google.android.exoplayer2.PI2oT3rO
    public void ivfTYNl(long j10) {
        this.rjljd6i = j10;
        dUI84();
    }

    public final void osx7Pl0E(long j10) {
        long j11 = this.jAM6dcNA + (this.rtsRj * 3);
        if (this.uTIfLNK0 > j11) {
            float fAsrpyB = t3jmd7k.YcaGN.asrpyB(this.eLbhX59K);
            this.uTIfLNK0 = com.google.common.primitives.XbU7b.aXYSYCVY(j11, this.zPJpxWz, this.uTIfLNK0 - (((long) ((this.mTWLV - 1.0f) * fAsrpyB)) + ((long) ((this.uYRSwDm - 1.0f) * fAsrpyB))));
            return;
        }
        long jRJCQt16 = t3jmd7k.YcaGN.rJCQt16(j10 - ((long) (Math.max(0.0f, this.mTWLV - 1.0f) / this.zDWsfFRp)), this.uTIfLNK0, j11);
        this.uTIfLNK0 = jRJCQt16;
        long j12 = this.q1ORKN;
        if (j12 == -9223372036854775807L || jRJCQt16 <= j12) {
            return;
        }
        this.uTIfLNK0 = j12;
    }

    public final void rjljd6i(long j10, long j11) {
        long j12 = j10 - j11;
        long j13 = this.jAM6dcNA;
        if (j13 == -9223372036854775807L) {
            this.jAM6dcNA = j12;
            this.rtsRj = 0L;
        } else {
            long jMax = Math.max(j12, oZ7qYn(j13, j12, this.dUI84));
            this.jAM6dcNA = jMax;
            this.rtsRj = oZ7qYn(this.rtsRj, Math.abs(j12 - jMax), this.dUI84);
        }
    }

    @Override // com.google.android.exoplayer2.PI2oT3rO
    public void zDWsfFRp() {
        long j10 = this.uTIfLNK0;
        if (j10 == -9223372036854775807L) {
            return;
        }
        long j11 = j10 + this.osx7Pl0E;
        this.uTIfLNK0 = j11;
        long j12 = this.q1ORKN;
        if (j12 != -9223372036854775807L && j11 > j12) {
            this.uTIfLNK0 = j12;
        }
        this.rJCQt16 = -9223372036854775807L;
    }

    public AXWzg4r(float f10, float f11, long j10, float f12, long j11, long j12, float f13) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f11;
        this.eLbhX59K = j10;
        this.zDWsfFRp = f12;
        this.ivfTYNl = j11;
        this.osx7Pl0E = j12;
        this.dUI84 = f13;
        this.oZ7qYn = -9223372036854775807L;
        this.rjljd6i = -9223372036854775807L;
        this.qLLw0g = -9223372036854775807L;
        this.q1ORKN = -9223372036854775807L;
        this.yxejkub = f10;
        this.uYRSwDm = f11;
        this.mTWLV = 1.0f;
        this.rJCQt16 = -9223372036854775807L;
        this.zPJpxWz = -9223372036854775807L;
        this.uTIfLNK0 = -9223372036854775807L;
        this.jAM6dcNA = -9223372036854775807L;
        this.rtsRj = -9223372036854775807L;
    }
}
