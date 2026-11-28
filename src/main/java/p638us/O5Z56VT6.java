package p638us;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class O5Z56VT6 {
    public final int aXYSYCVY;
    public final BigInteger eszJ2B0a;

    public O5Z56VT6(BigInteger bigInteger, int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("scale may not be negative");
        }
        this.eszJ2B0a = bigInteger;
        this.aXYSYCVY = i10;
    }

    public O5Z56VT6 aXYSYCVY(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("scale may not be negative");
        }
        int i11 = this.aXYSYCVY;
        return i10 == i11 ? this : new O5Z56VT6(this.eszJ2B0a.shiftLeft(i10 - i11), i10);
    }

    public O5Z56VT6 dUI84() {
        return new O5Z56VT6(this.eszJ2B0a.negate(), this.aXYSYCVY);
    }

    public final void eLbhX59K(O5Z56VT6 o5z56vt6) {
        if (this.aXYSYCVY != o5z56vt6.aXYSYCVY) {
            throw new IllegalArgumentException("Only SimpleBigDecimal of same scale allowed in arithmetic operations");
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O5Z56VT6)) {
            return false;
        }
        O5Z56VT6 o5z56vt6 = (O5Z56VT6) obj;
        return this.eszJ2B0a.equals(o5z56vt6.eszJ2B0a) && this.aXYSYCVY == o5z56vt6.aXYSYCVY;
    }

    public O5Z56VT6 eszJ2B0a(O5Z56VT6 o5z56vt6) {
        eLbhX59K(o5z56vt6);
        return new O5Z56VT6(this.eszJ2B0a.add(o5z56vt6.eszJ2B0a), this.aXYSYCVY);
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode() ^ this.aXYSYCVY;
    }

    public BigInteger ivfTYNl() {
        return this.eszJ2B0a.shiftRight(this.aXYSYCVY);
    }

    public BigInteger oZ7qYn() {
        return eszJ2B0a(new O5Z56VT6(LNd998w.aXYSYCVY, 1).aXYSYCVY(this.aXYSYCVY)).ivfTYNl();
    }

    public int osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public O5Z56VT6 rjljd6i(BigInteger bigInteger) {
        return new O5Z56VT6(this.eszJ2B0a.subtract(bigInteger.shiftLeft(this.aXYSYCVY)), this.aXYSYCVY);
    }

    public String toString() {
        if (this.aXYSYCVY == 0) {
            return this.eszJ2B0a.toString();
        }
        BigInteger bigIntegerIvfTYNl = ivfTYNl();
        BigInteger bigIntegerSubtract = this.eszJ2B0a.subtract(bigIntegerIvfTYNl.shiftLeft(this.aXYSYCVY));
        if (this.eszJ2B0a.signum() == -1) {
            bigIntegerSubtract = LNd998w.aXYSYCVY.shiftLeft(this.aXYSYCVY).subtract(bigIntegerSubtract);
        }
        if (bigIntegerIvfTYNl.signum() == -1 && !bigIntegerSubtract.equals(LNd998w.eszJ2B0a)) {
            bigIntegerIvfTYNl = bigIntegerIvfTYNl.add(LNd998w.aXYSYCVY);
        }
        String string = bigIntegerIvfTYNl.toString();
        char[] cArr = new char[this.aXYSYCVY];
        String string2 = bigIntegerSubtract.toString(2);
        int length = string2.length();
        int i10 = this.aXYSYCVY - length;
        for (int i11 = 0; i11 < i10; i11++) {
            cArr[i11] = '0';
        }
        for (int i12 = 0; i12 < length; i12++) {
            cArr[i10 + i12] = string2.charAt(i12);
        }
        String str = new String(cArr);
        StringBuffer stringBuffer = new StringBuffer(string);
        stringBuffer.append(".");
        stringBuffer.append(str);
        return stringBuffer.toString();
    }

    public int zDWsfFRp(BigInteger bigInteger) {
        return this.eszJ2B0a.compareTo(bigInteger.shiftLeft(this.aXYSYCVY));
    }

    public O5Z56VT6 zPJpxWz(O5Z56VT6 o5z56vt6) {
        return eszJ2B0a(o5z56vt6.dUI84());
    }
}
