package p577ss;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class SFMiYa {
    public BigInteger aXYSYCVY;
    public BigInteger eLbhX59K;
    public BigInteger eszJ2B0a;

    public SFMiYa(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.eszJ2B0a = bigInteger;
        this.aXYSYCVY = bigInteger2;
        this.eLbhX59K = bigInteger3;
    }

    public BigInteger aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public BigInteger eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (obj instanceof SFMiYa) {
            SFMiYa sFMiYa = (SFMiYa) obj;
            if (this.eLbhX59K.equals(sFMiYa.eLbhX59K) && this.eszJ2B0a.equals(sFMiYa.eszJ2B0a) && this.aXYSYCVY.equals(sFMiYa.aXYSYCVY)) {
                return true;
            }
        }
        return false;
    }

    public BigInteger eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return (this.eLbhX59K.hashCode() ^ this.eszJ2B0a.hashCode()) ^ this.aXYSYCVY.hashCode();
    }
}
