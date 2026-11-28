package A6;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst {
    public N1vNRFSd aXYSYCVY;
    public N1vNRFSd eszJ2B0a;
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static final int zDWsfFRp = 8;
    public static final String ivfTYNl = AAnYcst.class.getSimpleName();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public final N1vNRFSd aXYSYCVY() {
        N1vNRFSd n1vNRFSd = this.aXYSYCVY;
        if (n1vNRFSd != null) {
            return n1vNRFSd;
        }
        Intrinsics.throwUninitializedPropertyAccessException("finalMetric");
        return null;
    }

    public final void dUI84() throws IllegalAccessException {
        if (this.eszJ2B0a == null) {
            throw new IllegalAccessException("Initial Snapshot not taken");
        }
        ivfTYNl(new N1vNRFSd());
    }

    public final N1vNRFSd eLbhX59K() {
        N1vNRFSd n1vNRFSd = this.eszJ2B0a;
        if (n1vNRFSd != null) {
            return n1vNRFSd;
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
        N1vNRFSd.q1ORKN.eszJ2B0a();
        return Long.valueOf(jLongValue);
    }

    public final void ivfTYNl(N1vNRFSd n1vNRFSd) {
        Intrinsics.checkNotNullParameter(n1vNRFSd, "<set-?>");
        this.aXYSYCVY = n1vNRFSd;
    }

    public final void oZ7qYn() {
        osx7Pl0E(new N1vNRFSd());
    }

    public final void osx7Pl0E(N1vNRFSd n1vNRFSd) {
        Intrinsics.checkNotNullParameter(n1vNRFSd, "<set-?>");
        this.eszJ2B0a = n1vNRFSd;
    }

    public final Long zDWsfFRp() {
        if (eLbhX59K().qLLw0g() == null || aXYSYCVY().qLLw0g() == null) {
            return null;
        }
        Long lQLLw0g = aXYSYCVY().qLLw0g();
        Intrinsics.checkNotNull(lQLLw0g);
        long jLongValue = lQLLw0g.longValue();
        Long lQLLw0g2 = eLbhX59K().qLLw0g();
        Intrinsics.checkNotNull(lQLLw0g2);
        long jLongValue2 = jLongValue - lQLLw0g2.longValue();
        Long lUTIfLNK0 = aXYSYCVY().uTIfLNK0();
        Intrinsics.checkNotNull(lUTIfLNK0);
        long jLongValue3 = lUTIfLNK0.longValue();
        Long lUTIfLNK1 = eLbhX59K().uTIfLNK0();
        Intrinsics.checkNotNull(lUTIfLNK1);
        long jLongValue4 = jLongValue3 - lUTIfLNK1.longValue();
        if (jLongValue4 == 0) {
            return null;
        }
        return Long.valueOf((jLongValue2 * ((long) 100)) / jLongValue4);
    }
}
