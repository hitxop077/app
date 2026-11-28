package p409na;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class IMpOqqn {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final String eszJ2B0a;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public static final IMpOqqn ivfTYNl = new IMpOqqn("HTTP", 2, 0);
    public static final IMpOqqn osx7Pl0E = new IMpOqqn("HTTP", 1, 1);
    public static final IMpOqqn dUI84 = new IMpOqqn("HTTP", 1, 0);
    public static final IMpOqqn oZ7qYn = new IMpOqqn("SPDY", 3, 0);
    public static final IMpOqqn rjljd6i = new IMpOqqn("QUIC", 1, 0);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final IMpOqqn eszJ2B0a() {
            return IMpOqqn.osx7Pl0E;
        }

        public MY3jR() {
        }
    }

    public IMpOqqn(String name, int i10, int i11) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.eszJ2B0a = name;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IMpOqqn)) {
            return false;
        }
        IMpOqqn iMpOqqn = (IMpOqqn) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, iMpOqqn.eszJ2B0a) && this.aXYSYCVY == iMpOqqn.aXYSYCVY && this.eLbhX59K == iMpOqqn.eLbhX59K;
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Integer.hashCode(this.eLbhX59K);
    }

    public String toString() {
        return this.eszJ2B0a + '/' + this.aXYSYCVY + '.' + this.eLbhX59K;
    }
}
