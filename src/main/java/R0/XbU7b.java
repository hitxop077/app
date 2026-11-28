package R0;

import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b {
    public static final XbU7b ivfTYNl = new XbU7b(W7Cnq5.aXYSYCVY, 0, 0, 0);
    public final W7Cnq5 aXYSYCVY;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public final int zDWsfFRp;

    public XbU7b(W7Cnq5 w7Cnq5, int i10, int i11, int i12) {
        this.aXYSYCVY = w7Cnq5;
        this.eszJ2B0a = i10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = i12;
    }

    public XbU7b aXYSYCVY(int i10) {
        int i11 = this.eLbhX59K;
        return i11 == 0 ? this : new XbU7b(this.aXYSYCVY.aXYSYCVY(i10 - i11, i11), this.eszJ2B0a, 0, this.zDWsfFRp);
    }

    public XbU7b dUI84(int i10, int i11) {
        int i12 = this.zDWsfFRp;
        W7Cnq5 w7Cnq5EszJ2B0a = this.aXYSYCVY;
        int i13 = this.eszJ2B0a;
        if (i10 != i13) {
            int i14 = LNd998w.eLbhX59K[i13][i10];
            int i15 = 65535 & i14;
            int i16 = i14 >> 16;
            w7Cnq5EszJ2B0a = w7Cnq5EszJ2B0a.eszJ2B0a(i15, i16);
            i12 += i16;
        }
        int i17 = i10 == 2 ? 4 : 5;
        return new XbU7b(w7Cnq5EszJ2B0a.eszJ2B0a(i11, i17), i10, 0, i12 + i17);
    }

    public int eLbhX59K() {
        return this.eLbhX59K;
    }

    public XbU7b eszJ2B0a(int i10) {
        int i11;
        W7Cnq5 w7Cnq5EszJ2B0a = this.aXYSYCVY;
        int i12 = this.eszJ2B0a;
        int i13 = this.zDWsfFRp;
        if (i12 == 4 || i12 == 2) {
            int i14 = LNd998w.eLbhX59K[i12][0];
            int i15 = 65535 & i14;
            int i16 = i14 >> 16;
            w7Cnq5EszJ2B0a = w7Cnq5EszJ2B0a.eszJ2B0a(i15, i16);
            i13 += i16;
            i12 = 0;
        }
        int i17 = this.eLbhX59K;
        if (i17 == 0 || i17 == 31) {
            i11 = 18;
        } else {
            i11 = i17 == 62 ? 9 : 8;
        }
        XbU7b xbU7b = new XbU7b(w7Cnq5EszJ2B0a, i12, i17 + 1, i13 + i11);
        return xbU7b.eLbhX59K == 2078 ? xbU7b.aXYSYCVY(i10 + 1) : xbU7b;
    }

    public int ivfTYNl() {
        return this.eszJ2B0a;
    }

    public XbU7b oZ7qYn(int i10, int i11) {
        W7Cnq5 w7Cnq5 = this.aXYSYCVY;
        int i12 = this.eszJ2B0a;
        int i13 = i12 == 2 ? 4 : 5;
        return new XbU7b(w7Cnq5.eszJ2B0a(LNd998w.ivfTYNl[i12][i10], i13).eszJ2B0a(i11, 5), this.eszJ2B0a, 0, this.zDWsfFRp + i13 + 5);
    }

    public boolean osx7Pl0E(XbU7b xbU7b) {
        int i10;
        int i11 = this.zDWsfFRp + (LNd998w.eLbhX59K[this.eszJ2B0a][xbU7b.eszJ2B0a] >> 16);
        int i12 = xbU7b.eLbhX59K;
        if (i12 > 0 && ((i10 = this.eLbhX59K) == 0 || i10 > i12)) {
            i11 += 10;
        }
        return i11 <= xbU7b.zDWsfFRp;
    }

    public p095d1.MY3jR rjljd6i(byte[] bArr) {
        LinkedList linkedList = new LinkedList();
        for (W7Cnq5 w7Cnq5ZDWsfFRp = aXYSYCVY(bArr.length).aXYSYCVY; w7Cnq5ZDWsfFRp != null; w7Cnq5ZDWsfFRp = w7Cnq5ZDWsfFRp.zDWsfFRp()) {
            linkedList.addFirst(w7Cnq5ZDWsfFRp);
        }
        p095d1.MY3jR mY3jR = new p095d1.MY3jR();
        Iterator it2 = linkedList.iterator();
        while (it2.hasNext()) {
            ((W7Cnq5) it2.next()).eLbhX59K(mY3jR, bArr);
        }
        return mY3jR;
    }

    public String toString() {
        return String.format("%s bits=%d bytes=%d", LNd998w.aXYSYCVY[this.eszJ2B0a], Integer.valueOf(this.zDWsfFRp), Integer.valueOf(this.eLbhX59K));
    }

    public int zDWsfFRp() {
        return this.zDWsfFRp;
    }
}
