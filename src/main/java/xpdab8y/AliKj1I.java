package xpdab8y;

import t3jmd7k.QChIE25g;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AliKj1I implements AfGFIA {
    public final t3jmd7k.ZKBAd aXYSYCVY = new t3jmd7k.ZKBAd(32);
    public int eLbhX59K;
    public final PGzD6265 eszJ2B0a;
    public boolean ivfTYNl;
    public boolean osx7Pl0E;
    public int zDWsfFRp;

    public AliKj1I(PGzD6265 pGzD6265) {
        this.eszJ2B0a = pGzD6265;
    }

    @Override // xpdab8y.AfGFIA
    public void aXYSYCVY(QChIE25g qChIE25g, l1vhbl.JQAVH jqavh, AfGFIA.LNd998w lNd998w) {
        this.eszJ2B0a.aXYSYCVY(qChIE25g, jqavh, lNd998w);
        this.osx7Pl0E = true;
    }

    @Override // xpdab8y.AfGFIA
    public void eLbhX59K() {
        this.osx7Pl0E = true;
    }

    @Override // xpdab8y.AfGFIA
    public void eszJ2B0a(t3jmd7k.ZKBAd zKBAd, int i10) {
        int iIvfTYNl;
        boolean z10 = (i10 & 1) != 0;
        if (z10) {
            iIvfTYNl = zKBAd.ivfTYNl() + zKBAd.jdF33N();
        } else {
            iIvfTYNl = -1;
        }
        if (this.osx7Pl0E) {
            if (!z10) {
                return;
            }
            this.osx7Pl0E = false;
            zKBAd.fIz14cTt(iIvfTYNl);
            this.zDWsfFRp = 0;
        }
        while (zKBAd.eszJ2B0a() > 0) {
            int i11 = this.zDWsfFRp;
            if (i11 < 3) {
                if (i11 == 0) {
                    int iJdF33N = zKBAd.jdF33N();
                    zKBAd.fIz14cTt(zKBAd.ivfTYNl() - 1);
                    if (iJdF33N == 255) {
                        this.osx7Pl0E = true;
                        return;
                    }
                }
                int iMin = Math.min(zKBAd.eszJ2B0a(), 3 - this.zDWsfFRp);
                zKBAd.zPJpxWz(this.aXYSYCVY.zDWsfFRp(), this.zDWsfFRp, iMin);
                int i12 = this.zDWsfFRp + iMin;
                this.zDWsfFRp = i12;
                if (i12 == 3) {
                    this.aXYSYCVY.fIz14cTt(0);
                    this.aXYSYCVY.aNB31q(3);
                    this.aXYSYCVY.sVizei(1);
                    int iJdF33N2 = this.aXYSYCVY.jdF33N();
                    int iJdF33N3 = this.aXYSYCVY.jdF33N();
                    this.ivfTYNl = (iJdF33N2 & 128) != 0;
                    this.eLbhX59K = (((iJdF33N2 & 15) << 8) | iJdF33N3) + 3;
                    int iAXYSYCVY = this.aXYSYCVY.aXYSYCVY();
                    int i13 = this.eLbhX59K;
                    if (iAXYSYCVY < i13) {
                        this.aXYSYCVY.eLbhX59K(Math.min(4098, Math.max(i13, this.aXYSYCVY.aXYSYCVY() * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(zKBAd.eszJ2B0a(), this.eLbhX59K - this.zDWsfFRp);
                zKBAd.zPJpxWz(this.aXYSYCVY.zDWsfFRp(), this.zDWsfFRp, iMin2);
                int i14 = this.zDWsfFRp + iMin2;
                this.zDWsfFRp = i14;
                int i15 = this.eLbhX59K;
                if (i14 != i15) {
                    continue;
                } else {
                    if (!this.ivfTYNl) {
                        this.aXYSYCVY.aNB31q(i15);
                    } else {
                        if (YcaGN.jAM6dcNA(this.aXYSYCVY.zDWsfFRp(), 0, this.eLbhX59K, -1) != 0) {
                            this.osx7Pl0E = true;
                            return;
                        }
                        this.aXYSYCVY.aNB31q(this.eLbhX59K - 4);
                    }
                    this.aXYSYCVY.fIz14cTt(0);
                    this.eszJ2B0a.eszJ2B0a(this.aXYSYCVY);
                    this.zDWsfFRp = 0;
                }
            }
        }
    }
}
