package fu36n3;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Lx1jI {
    public static final MY3jR rjljd6i = new MY3jR(null);
    public static final Lx1jI zPJpxWz = Bv3FS.zDWsfFRp(0.0f, 0.0f, 0.0f, 0.0f, fu36n3.MY3jR.eszJ2B0a.eszJ2B0a());
    public final float aXYSYCVY;
    public final long dUI84;
    public final float eLbhX59K;
    public final float eszJ2B0a;
    public final long ivfTYNl;
    public final long oZ7qYn;
    public final long osx7Pl0E;
    public final float zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ Lx1jI(float f10, float f11, float f12, float f13, long j10, long j11, long j12, long j13, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13, j10, j11, j12, j13);
    }

    public final long aXYSYCVY() {
        return this.oZ7qYn;
    }

    public final float dUI84() {
        return this.aXYSYCVY;
    }

    public final long eLbhX59K() {
        return this.dUI84;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Lx1jI)) {
            return false;
        }
        Lx1jI lx1jI = (Lx1jI) obj;
        return Float.compare(this.eszJ2B0a, lx1jI.eszJ2B0a) == 0 && Float.compare(this.aXYSYCVY, lx1jI.aXYSYCVY) == 0 && Float.compare(this.eLbhX59K, lx1jI.eLbhX59K) == 0 && Float.compare(this.zDWsfFRp, lx1jI.zDWsfFRp) == 0 && fu36n3.MY3jR.eLbhX59K(this.ivfTYNl, lx1jI.ivfTYNl) && fu36n3.MY3jR.eLbhX59K(this.osx7Pl0E, lx1jI.osx7Pl0E) && fu36n3.MY3jR.eLbhX59K(this.dUI84, lx1jI.dUI84) && fu36n3.MY3jR.eLbhX59K(this.oZ7qYn, lx1jI.oZ7qYn);
    }

    public final float eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public int hashCode() {
        return (((((((((((((Float.hashCode(this.eszJ2B0a) * 31) + Float.hashCode(this.aXYSYCVY)) * 31) + Float.hashCode(this.eLbhX59K)) * 31) + Float.hashCode(this.zDWsfFRp)) * 31) + fu36n3.MY3jR.osx7Pl0E(this.ivfTYNl)) * 31) + fu36n3.MY3jR.osx7Pl0E(this.osx7Pl0E)) * 31) + fu36n3.MY3jR.osx7Pl0E(this.dUI84)) * 31) + fu36n3.MY3jR.osx7Pl0E(this.oZ7qYn);
    }

    public final float ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final long oZ7qYn() {
        return this.ivfTYNl;
    }

    public final float osx7Pl0E() {
        return this.eLbhX59K;
    }

    public final long rjljd6i() {
        return this.osx7Pl0E;
    }

    public String toString() {
        long j10 = this.ivfTYNl;
        long j11 = this.osx7Pl0E;
        long j12 = this.dUI84;
        long j13 = this.oZ7qYn;
        String str = RFQ3AA8.eszJ2B0a(this.eszJ2B0a, 1) + ", " + RFQ3AA8.eszJ2B0a(this.aXYSYCVY, 1) + ", " + RFQ3AA8.eszJ2B0a(this.eLbhX59K, 1) + ", " + RFQ3AA8.eszJ2B0a(this.zDWsfFRp, 1);
        if (!fu36n3.MY3jR.eLbhX59K(j10, j11) || !fu36n3.MY3jR.eLbhX59K(j11, j12) || !fu36n3.MY3jR.eLbhX59K(j12, j13)) {
            return "RoundRect(rect=" + str + ", topLeft=" + ((Object) fu36n3.MY3jR.dUI84(j10)) + ", topRight=" + ((Object) fu36n3.MY3jR.dUI84(j11)) + ", bottomRight=" + ((Object) fu36n3.MY3jR.dUI84(j12)) + ", bottomLeft=" + ((Object) fu36n3.MY3jR.dUI84(j13)) + ')';
        }
        if (fu36n3.MY3jR.zDWsfFRp(j10) == fu36n3.MY3jR.ivfTYNl(j10)) {
            return "RoundRect(rect=" + str + ", radius=" + RFQ3AA8.eszJ2B0a(fu36n3.MY3jR.zDWsfFRp(j10), 1) + ')';
        }
        return "RoundRect(rect=" + str + ", x=" + RFQ3AA8.eszJ2B0a(fu36n3.MY3jR.zDWsfFRp(j10), 1) + ", y=" + RFQ3AA8.eszJ2B0a(fu36n3.MY3jR.ivfTYNl(j10), 1) + ')';
    }

    public final float zDWsfFRp() {
        return this.zDWsfFRp - this.aXYSYCVY;
    }

    public final float zPJpxWz() {
        return this.eLbhX59K - this.eszJ2B0a;
    }

    public Lx1jI(float f10, float f11, float f12, float f13, long j10, long j11, long j12, long j13) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f11;
        this.eLbhX59K = f12;
        this.zDWsfFRp = f13;
        this.ivfTYNl = j10;
        this.osx7Pl0E = j11;
        this.dUI84 = j12;
        this.oZ7qYn = j13;
    }
}
