package p639ut;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst {
    public int aXYSYCVY;
    public int eszJ2B0a;

    public AAnYcst(byte[] bArr) {
        this.eszJ2B0a = 0;
        if (bArr.length != 4) {
            throw new IllegalArgumentException("byte array is not an encoded finite field");
        }
        int iZDWsfFRp = XbU7b.zDWsfFRp(bArr);
        this.aXYSYCVY = iZDWsfFRp;
        if (!JQAVH.eLbhX59K(iZDWsfFRp)) {
            throw new IllegalArgumentException("byte array is not an encoded finite field");
        }
        this.eszJ2B0a = JQAVH.eszJ2B0a(this.aXYSYCVY);
    }

    public static String rjljd6i(int i10) {
        if (i10 == 0) {
            return "0";
        }
        String str = ((byte) (i10 & 1)) == 1 ? "1" : "";
        int i11 = i10 >>> 1;
        int i12 = 1;
        while (i11 != 0) {
            if (((byte) (i11 & 1)) == 1) {
                str = str + "+x^" + i12;
            }
            i11 >>>= 1;
            i12++;
        }
        return str;
    }

    public String aXYSYCVY(int i10) {
        StringBuilder sb2;
        String str;
        String string = "";
        for (int i11 = 0; i11 < this.eszJ2B0a; i11++) {
            if ((((byte) i10) & 1) == 0) {
                sb2 = new StringBuilder();
                str = "0";
            } else {
                sb2 = new StringBuilder();
                str = "1";
            }
            sb2.append(str);
            sb2.append(string);
            string = sb2.toString();
            i10 >>>= 1;
        }
        return string;
    }

    public boolean dUI84(int i10) {
        int i11 = this.eszJ2B0a;
        if (i11 == 31) {
            return i10 >= 0;
        }
        return i10 >= 0 && i10 < (1 << i11);
    }

    public int eLbhX59K(int i10, int i11) {
        if (i11 == 0) {
            return 1;
        }
        if (i10 == 0) {
            return 0;
        }
        if (i10 == 1) {
            return 1;
        }
        if (i11 < 0) {
            i10 = osx7Pl0E(i10);
            i11 = -i11;
        }
        int iOZ7qYn = 1;
        while (i11 != 0) {
            if ((i11 & 1) == 1) {
                iOZ7qYn = oZ7qYn(iOZ7qYn, i10);
            }
            i10 = oZ7qYn(i10, i10);
            i11 >>>= 1;
        }
        return iOZ7qYn;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof AAnYcst)) {
            AAnYcst aAnYcst = (AAnYcst) obj;
            if (this.eszJ2B0a == aAnYcst.eszJ2B0a && this.aXYSYCVY == aAnYcst.aXYSYCVY) {
                return true;
            }
        }
        return false;
    }

    public int eszJ2B0a(int i10, int i11) {
        return i10 ^ i11;
    }

    public int hashCode() {
        return this.aXYSYCVY;
    }

    public byte[] ivfTYNl() {
        return XbU7b.eLbhX59K(this.aXYSYCVY);
    }

    public int oZ7qYn(int i10, int i11) {
        return JQAVH.zDWsfFRp(i10, i11, this.aXYSYCVY);
    }

    public int osx7Pl0E(int i10) {
        return eLbhX59K(i10, (1 << this.eszJ2B0a) - 2);
    }

    public String toString() {
        return "Finite Field GF(2^" + this.eszJ2B0a + ") = GF(2)[X]/<" + rjljd6i(this.aXYSYCVY) + "> ";
    }

    public int zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
