package p314k7;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class XbU7b {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static final String zDWsfFRp = XbU7b.class.getSimpleName();
    public HicDZW aXYSYCVY;
    public HicDZW eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public final HicDZW aXYSYCVY() {
        HicDZW hicDZW = this.aXYSYCVY;
        if (hicDZW != null) {
            return hicDZW;
        }
        Intrinsics.throwUninitializedPropertyAccessException("finalMetric");
        return null;
    }

    public final void dUI84() throws IllegalAccessException {
        if (this.eszJ2B0a == null) {
            throw new IllegalAccessException("Initial Snapshot not taken");
        }
        ivfTYNl(new HicDZW());
    }

    public final HicDZW eLbhX59K() {
        HicDZW hicDZW = this.eszJ2B0a;
        if (hicDZW != null) {
            return hicDZW;
        }
        Intrinsics.throwUninitializedPropertyAccessException("initialMetric");
        return null;
    }

    public final Long eszJ2B0a() throws IllegalAccessException {
        if (this.aXYSYCVY == null) {
            throw new IllegalAccessException("Final Snapshot not taken");
        }
        Long lZDWsfFRp = zDWsfFRp();
        if (lZDWsfFRp == null) {
            return null;
        }
        long jLongValue = lZDWsfFRp.longValue() / ((long) Runtime.getRuntime().availableProcessors());
        HicDZW.q1ORKN.eszJ2B0a();
        return Long.valueOf(jLongValue);
    }

    public final void ivfTYNl(HicDZW hicDZW) {
        Intrinsics.checkNotNullParameter(hicDZW, "<set-?>");
        this.aXYSYCVY = hicDZW;
    }

    public final void oZ7qYn() {
        osx7Pl0E(new HicDZW());
    }

    public final void osx7Pl0E(HicDZW hicDZW) {
        Intrinsics.checkNotNullParameter(hicDZW, "<set-?>");
        this.eszJ2B0a = hicDZW;
    }

    public final Long zDWsfFRp() {
        if (eLbhX59K().qLLw0g() != null && aXYSYCVY().qLLw0g() != null) {
            Long lQLLw0g = aXYSYCVY().qLLw0g();
            Intrinsics.checkNotNull(lQLLw0g);
            long jLongValue = lQLLw0g.longValue();
            Long lQLLw0g2 = eLbhX59K().qLLw0g();
            Intrinsics.checkNotNull(lQLLw0g2);
            long jLongValue2 = jLongValue - lQLLw0g2.longValue();
            Long lUYRSwDm = aXYSYCVY().uYRSwDm();
            Intrinsics.checkNotNull(lUYRSwDm);
            long jLongValue3 = lUYRSwDm.longValue();
            Long lUYRSwDm2 = eLbhX59K().uYRSwDm();
            Intrinsics.checkNotNull(lUYRSwDm2);
            try {
                return Long.valueOf((jLongValue2 * ((long) 100)) / (jLongValue3 - lUYRSwDm2.longValue()));
            } catch (ArithmeticException e10) {
                e10.getMessage();
            }
        }
        return null;
    }
}
