package p211gr;

/* JADX INFO: loaded from: classes5.dex */
public class W7Cnq5 {
    public static final XbU7b[] zDWsfFRp = new XbU7b[0];
    public int aXYSYCVY;
    public boolean eLbhX59K;
    public XbU7b[] eszJ2B0a;

    public W7Cnq5() {
        this(10);
    }

    public static XbU7b[] aXYSYCVY(XbU7b[] xbU7bArr) {
        return xbU7bArr.length < 1 ? zDWsfFRp : (XbU7b[]) xbU7bArr.clone();
    }

    public XbU7b[] dUI84() {
        int i10 = this.aXYSYCVY;
        if (i10 == 0) {
            return zDWsfFRp;
        }
        XbU7b[] xbU7bArr = this.eszJ2B0a;
        if (xbU7bArr.length == i10) {
            this.eLbhX59K = true;
            return xbU7bArr;
        }
        XbU7b[] xbU7bArr2 = new XbU7b[i10];
        System.arraycopy(xbU7bArr, 0, xbU7bArr2, 0, i10);
        return xbU7bArr2;
    }

    public XbU7b[] eLbhX59K() {
        int i10 = this.aXYSYCVY;
        if (i10 == 0) {
            return zDWsfFRp;
        }
        XbU7b[] xbU7bArr = new XbU7b[i10];
        System.arraycopy(this.eszJ2B0a, 0, xbU7bArr, 0, i10);
        return xbU7bArr;
    }

    public void eszJ2B0a(XbU7b xbU7b) {
        if (xbU7b == null) {
            throw new NullPointerException("'element' cannot be null");
        }
        int length = this.eszJ2B0a.length;
        int i10 = this.aXYSYCVY + 1;
        if (this.eLbhX59K | (i10 > length)) {
            ivfTYNl(i10);
        }
        this.eszJ2B0a[this.aXYSYCVY] = xbU7b;
        this.aXYSYCVY = i10;
    }

    public final void ivfTYNl(int i10) {
        XbU7b[] xbU7bArr = new XbU7b[Math.max(this.eszJ2B0a.length, i10 + (i10 >> 1))];
        System.arraycopy(this.eszJ2B0a, 0, xbU7bArr, 0, this.aXYSYCVY);
        this.eszJ2B0a = xbU7bArr;
        this.eLbhX59K = false;
    }

    public int osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public XbU7b zDWsfFRp(int i10) {
        if (i10 < this.aXYSYCVY) {
            return this.eszJ2B0a[i10];
        }
        throw new ArrayIndexOutOfBoundsException(i10 + " >= " + this.aXYSYCVY);
    }

    public W7Cnq5(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("'initialCapacity' must not be negative");
        }
        this.eszJ2B0a = i10 == 0 ? zDWsfFRp : new XbU7b[i10];
        this.aXYSYCVY = 0;
        this.eLbhX59K = false;
    }
}
