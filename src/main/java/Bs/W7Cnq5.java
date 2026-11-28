package Bs;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class W7Cnq5 implements MY3jR {
    public final BigInteger eszJ2B0a;

    public W7Cnq5(BigInteger bigInteger) {
        this.eszJ2B0a = bigInteger;
    }

    @Override // Bs.MY3jR
    public BigInteger aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof W7Cnq5) {
            return this.eszJ2B0a.equals(((W7Cnq5) obj).eszJ2B0a);
        }
        return false;
    }

    @Override // Bs.MY3jR
    public int eszJ2B0a() {
        return 1;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }
}
