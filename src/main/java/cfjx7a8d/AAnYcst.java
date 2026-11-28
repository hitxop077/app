package cfjx7a8d;

import com.google.android.gms.internal.time.XR9Xco;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst {
    public final long aXYSYCVY;
    public final XR9Xco eszJ2B0a;

    public AAnYcst(XR9Xco xR9Xco, long j10) {
        Objects.requireNonNull(xR9Xco);
        this.eszJ2B0a = xR9Xco;
        this.aXYSYCVY = j10;
    }

    public static AAnYcst osx7Pl0E(XR9Xco xR9Xco, long j10) {
        return new AAnYcst(xR9Xco, j10);
    }

    public MY3jR aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final void dUI84(AAnYcst aAnYcst) {
        if (this.eszJ2B0a != aAnYcst.eszJ2B0a) {
            throw new IllegalArgumentException("Ticks must be from the same origin");
        }
    }

    public boolean eLbhX59K(AAnYcst aAnYcst) {
        dUI84(aAnYcst);
        return this.aXYSYCVY > aAnYcst.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return this.aXYSYCVY == aAnYcst.aXYSYCVY && Objects.equals(this.eszJ2B0a, aAnYcst.eszJ2B0a);
    }

    public Long eszJ2B0a(AAnYcst aAnYcst) {
        return this.eszJ2B0a.ivfTYNl(this, aAnYcst);
    }

    public int hashCode() {
        return Objects.hash(this.eszJ2B0a, Long.valueOf(this.aXYSYCVY));
    }

    public final long ivfTYNl() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "Ticks{originalTicker=" + String.valueOf(this.eszJ2B0a) + ", value=" + this.aXYSYCVY + "}";
    }

    public long zDWsfFRp(AAnYcst aAnYcst) {
        return aXYSYCVY().eszJ2B0a(this, aAnYcst);
    }
}
