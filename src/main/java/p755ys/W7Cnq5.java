package p755ys;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class W7Cnq5 {
    public final BigInteger aXYSYCVY;
    public final int dUI84;
    public final BigInteger eLbhX59K;
    public final BigInteger eszJ2B0a;
    public final BigInteger ivfTYNl;
    public final BigInteger osx7Pl0E;
    public final BigInteger zDWsfFRp;

    public W7Cnq5(BigInteger[] bigIntegerArr, BigInteger[] bigIntegerArr2, BigInteger bigInteger, BigInteger bigInteger2, int i10) {
        eszJ2B0a(bigIntegerArr, "v1");
        eszJ2B0a(bigIntegerArr2, "v2");
        this.eszJ2B0a = bigIntegerArr[0];
        this.aXYSYCVY = bigIntegerArr[1];
        this.eLbhX59K = bigIntegerArr2[0];
        this.zDWsfFRp = bigIntegerArr2[1];
        this.ivfTYNl = bigInteger;
        this.osx7Pl0E = bigInteger2;
        this.dUI84 = i10;
    }

    public static void eszJ2B0a(BigInteger[] bigIntegerArr, String str) {
        if (bigIntegerArr == null || bigIntegerArr.length != 2 || bigIntegerArr[0] == null || bigIntegerArr[1] == null) {
            throw new IllegalArgumentException("'" + str + "' must consist of exactly 2 (non-null) values");
        }
    }

    public int aXYSYCVY() {
        return this.dUI84;
    }

    public BigInteger dUI84() {
        return this.eLbhX59K;
    }

    public BigInteger eLbhX59K() {
        return this.ivfTYNl;
    }

    public BigInteger ivfTYNl() {
        return this.eszJ2B0a;
    }

    public BigInteger oZ7qYn() {
        return this.zDWsfFRp;
    }

    public BigInteger osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public BigInteger zDWsfFRp() {
        return this.osx7Pl0E;
    }
}
