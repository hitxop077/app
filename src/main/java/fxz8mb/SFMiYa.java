package fxz8mb;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class SFMiYa {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final long eLbhX59K = ivfTYNl(0);
    public final long eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long eszJ2B0a() {
            return SFMiYa.eLbhX59K;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ SFMiYa(long j10) {
        this.eszJ2B0a = j10;
    }

    public static final /* synthetic */ SFMiYa aXYSYCVY(long j10) {
        return new SFMiYa(j10);
    }

    public static /* synthetic */ long dUI84(long j10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = (int) (j10 >> 32);
        }
        if ((i12 & 2) != 0) {
            i11 = (int) (4294967295L & j10);
        }
        return osx7Pl0E(j10, i10, i11);
    }

    public static final int eLbhX59K(long j10) {
        return zPJpxWz(j10);
    }

    public static final long mTWLV(long j10) {
        int i10 = -((int) (j10 >> 32));
        return ivfTYNl((((long) (-((int) (j10 & 4294967295L)))) & 4294967295L) | (((long) i10) << 32));
    }

    public static boolean oZ7qYn(long j10, Object obj) {
        return (obj instanceof SFMiYa) && j10 == ((SFMiYa) obj).rJCQt16();
    }

    public static final long osx7Pl0E(long j10, int i10, int i11) {
        return ivfTYNl((((long) i10) << 32) | (((long) i11) & 4294967295L));
    }

    public static int q1ORKN(long j10) {
        return Long.hashCode(j10);
    }

    public static final int qLLw0g(long j10) {
        return (int) (j10 & 4294967295L);
    }

    public static final boolean rjljd6i(long j10, long j11) {
        return j10 == j11;
    }

    public static final long uTIfLNK0(long j10, long j11) {
        return ivfTYNl((((long) (((int) (j10 >> 32)) - ((int) (j11 >> 32)))) << 32) | (((long) (((int) (j10 & 4294967295L)) - ((int) (j11 & 4294967295L)))) & 4294967295L));
    }

    public static final long uYRSwDm(long j10, long j11) {
        return ivfTYNl((((long) (((int) (j10 >> 32)) + ((int) (j11 >> 32)))) << 32) | (((long) (((int) (j10 & 4294967295L)) + ((int) (j11 & 4294967295L)))) & 4294967295L));
    }

    public static String yxejkub(long j10) {
        return '(' + zPJpxWz(j10) + ", " + qLLw0g(j10) + ')';
    }

    public static final int zDWsfFRp(long j10) {
        return qLLw0g(j10);
    }

    public static final int zPJpxWz(long j10) {
        return (int) (j10 >> 32);
    }

    public boolean equals(Object obj) {
        return oZ7qYn(this.eszJ2B0a, obj);
    }

    public int hashCode() {
        return q1ORKN(this.eszJ2B0a);
    }

    public final /* synthetic */ long rJCQt16() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return yxejkub(this.eszJ2B0a);
    }

    public static long ivfTYNl(long j10) {
        return j10;
    }
}
