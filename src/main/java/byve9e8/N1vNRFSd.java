package byve9e8;

import java.util.Arrays;
import l1vhbl.Lx1jI;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd {
    public boolean ivfTYNl;
    public int zDWsfFRp;
    public final XbU7b eszJ2B0a = new XbU7b();
    public final ZKBAd aXYSYCVY = new ZKBAd(new byte[65025], 0);
    public int eLbhX59K = -1;

    public XbU7b aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public ZKBAd eLbhX59K() {
        return this.aXYSYCVY;
    }

    public final int eszJ2B0a(int i10) {
        int i11;
        int i12 = 0;
        this.zDWsfFRp = 0;
        do {
            int i13 = this.zDWsfFRp;
            int i14 = i10 + i13;
            XbU7b xbU7b = this.eszJ2B0a;
            if (i14 >= xbU7b.dUI84) {
                break;
            }
            int[] iArr = xbU7b.zPJpxWz;
            this.zDWsfFRp = i13 + 1;
            i11 = iArr[i13 + i10];
            i12 += i11;
        } while (i11 == 255);
        return i12;
    }

    public void ivfTYNl() {
        this.eszJ2B0a.aXYSYCVY();
        this.aXYSYCVY.myMyVU(0);
        this.eLbhX59K = -1;
        this.ivfTYNl = false;
    }

    public void osx7Pl0E() {
        if (this.aXYSYCVY.zDWsfFRp().length == 65025) {
            return;
        }
        ZKBAd zKBAd = this.aXYSYCVY;
        zKBAd.ydGaB1bU(Arrays.copyOf(zKBAd.zDWsfFRp(), Math.max(65025, this.aXYSYCVY.osx7Pl0E())), this.aXYSYCVY.osx7Pl0E());
    }

    public boolean zDWsfFRp(l1vhbl.HicDZW hicDZW) {
        int i10;
        t3jmd7k.MY3jR.osx7Pl0E(hicDZW != null);
        if (this.ivfTYNl) {
            this.ivfTYNl = false;
            this.aXYSYCVY.myMyVU(0);
        }
        while (!this.ivfTYNl) {
            if (this.eLbhX59K < 0) {
                if (!this.eszJ2B0a.eLbhX59K(hicDZW) || !this.eszJ2B0a.eszJ2B0a(hicDZW, true)) {
                    return false;
                }
                XbU7b xbU7b = this.eszJ2B0a;
                int iEszJ2B0a = xbU7b.oZ7qYn;
                if ((xbU7b.aXYSYCVY & 1) == 1 && this.aXYSYCVY.osx7Pl0E() == 0) {
                    iEszJ2B0a += eszJ2B0a(0);
                    i10 = this.zDWsfFRp;
                } else {
                    i10 = 0;
                }
                if (!Lx1jI.ivfTYNl(hicDZW, iEszJ2B0a)) {
                    return false;
                }
                this.eLbhX59K = i10;
            }
            int iEszJ2B0a2 = eszJ2B0a(this.eLbhX59K);
            int i11 = this.eLbhX59K + this.zDWsfFRp;
            if (iEszJ2B0a2 > 0) {
                ZKBAd zKBAd = this.aXYSYCVY;
                zKBAd.eLbhX59K(zKBAd.osx7Pl0E() + iEszJ2B0a2);
                if (!Lx1jI.zDWsfFRp(hicDZW, this.aXYSYCVY.zDWsfFRp(), this.aXYSYCVY.osx7Pl0E(), iEszJ2B0a2)) {
                    return false;
                }
                ZKBAd zKBAd2 = this.aXYSYCVY;
                zKBAd2.aNB31q(zKBAd2.osx7Pl0E() + iEszJ2B0a2);
                this.ivfTYNl = this.eszJ2B0a.zPJpxWz[i11 + (-1)] != 255;
            }
            if (i11 == this.eszJ2B0a.dUI84) {
                i11 = -1;
            }
            this.eLbhX59K = i11;
        }
        return true;
    }
}
