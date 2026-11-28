package Oq;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class LNd998w {
    public static final p090cr.GU39Hcg dUI84;
    public static final p090cr.GU39Hcg ivfTYNl;
    public static final p090cr.GU39Hcg oZ7qYn;
    public static final p090cr.GU39Hcg osx7Pl0E;
    public static final p090cr.GU39Hcg rjljd6i;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public static final p090cr.GU39Hcg zPJpxWz;
    public final p090cr.GU39Hcg aXYSYCVY;
    public final int eLbhX59K;
    public final p090cr.GU39Hcg eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    static {
        cr.GU39Hcg.MY3jR mY3jR = p090cr.GU39Hcg.Companion;
        ivfTYNl = mY3jR.zDWsfFRp(p497q7.SFMiYa.COLON);
        osx7Pl0E = mY3jR.zDWsfFRp(":status");
        dUI84 = mY3jR.zDWsfFRp(":method");
        oZ7qYn = mY3jR.zDWsfFRp(":path");
        rjljd6i = mY3jR.zDWsfFRp(":scheme");
        zPJpxWz = mY3jR.zDWsfFRp(":authority");
    }

    public LNd998w(p090cr.GU39Hcg name, p090cr.GU39Hcg value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.eszJ2B0a = name;
        this.aXYSYCVY = value;
        this.eLbhX59K = name.size() + 32 + value.size();
    }

    public final p090cr.GU39Hcg aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY);
    }

    public final p090cr.GU39Hcg eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return this.eszJ2B0a.utf8() + ": " + this.aXYSYCVY.utf8();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LNd998w(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        cr.GU39Hcg.MY3jR mY3jR = p090cr.GU39Hcg.Companion;
        this(mY3jR.zDWsfFRp(name), mY3jR.zDWsfFRp(value));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LNd998w(p090cr.GU39Hcg name, String value) {
        this(name, p090cr.GU39Hcg.Companion.zDWsfFRp(value));
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
    }
}
