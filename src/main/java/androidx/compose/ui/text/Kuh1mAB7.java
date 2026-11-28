package androidx.compose.ui.text;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Kuh1mAB7 {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final long eLbhX59K = ECK8f.eszJ2B0a(0);
    public final long eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long eszJ2B0a() {
            return Kuh1mAB7.eLbhX59K;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ Kuh1mAB7(long j10) {
        this.eszJ2B0a = j10;
    }

    public static final /* synthetic */ Kuh1mAB7 aXYSYCVY(long j10) {
        return new Kuh1mAB7(j10);
    }

    public static final boolean dUI84(long j10, long j11) {
        return j10 == j11;
    }

    public static final boolean ivfTYNl(long j10, int i10) {
        return i10 < qLLw0g(j10) && q1ORKN(j10) <= i10;
    }

    public static final boolean mTWLV(long j10, long j11) {
        return q1ORKN(j10) < qLLw0g(j11) && q1ORKN(j11) < qLLw0g(j10);
    }

    public static final boolean oZ7qYn(long j10) {
        return uYRSwDm(j10) == rjljd6i(j10);
    }

    public static boolean osx7Pl0E(long j10, Object obj) {
        return (obj instanceof Kuh1mAB7) && j10 == ((Kuh1mAB7) obj).jAM6dcNA();
    }

    public static final int q1ORKN(long j10) {
        return uYRSwDm(j10) > rjljd6i(j10) ? rjljd6i(j10) : uYRSwDm(j10);
    }

    public static final int qLLw0g(long j10) {
        return uYRSwDm(j10) > rjljd6i(j10) ? uYRSwDm(j10) : rjljd6i(j10);
    }

    public static String rJCQt16(long j10) {
        return "TextRange(" + uYRSwDm(j10) + ", " + rjljd6i(j10) + ')';
    }

    public static final int rjljd6i(long j10) {
        return (int) (j10 & 4294967295L);
    }

    public static final boolean uTIfLNK0(long j10) {
        return uYRSwDm(j10) > rjljd6i(j10);
    }

    public static final int uYRSwDm(long j10) {
        return (int) (j10 >> 32);
    }

    public static int yxejkub(long j10) {
        return Long.hashCode(j10);
    }

    public static final boolean zDWsfFRp(long j10, long j11) {
        return q1ORKN(j10) <= q1ORKN(j11) && qLLw0g(j11) <= qLLw0g(j10);
    }

    public static final int zPJpxWz(long j10) {
        return qLLw0g(j10) - q1ORKN(j10);
    }

    public boolean equals(Object obj) {
        return osx7Pl0E(this.eszJ2B0a, obj);
    }

    public int hashCode() {
        return yxejkub(this.eszJ2B0a);
    }

    public final /* synthetic */ long jAM6dcNA() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return rJCQt16(this.eszJ2B0a);
    }

    public static long eLbhX59K(long j10) {
        return j10;
    }
}
