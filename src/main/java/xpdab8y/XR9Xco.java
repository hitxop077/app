package xpdab8y;

import t3jmd7k.QChIE25g;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XR9Xco implements AfGFIA {
    public boolean dUI84;
    public final VVpVRy eszJ2B0a;
    public QChIE25g ivfTYNl;
    public boolean oZ7qYn;
    public boolean osx7Pl0E;
    public long q1ORKN;
    public boolean qLLw0g;
    public int rjljd6i;
    public int zDWsfFRp;
    public int zPJpxWz;
    public final t3jmd7k.GMtmhHQ aXYSYCVY = new t3jmd7k.GMtmhHQ(new byte[10]);
    public int eLbhX59K = 0;

    public XR9Xco(VVpVRy vVpVRy) {
        this.eszJ2B0a = vVpVRy;
    }

    @Override // xpdab8y.AfGFIA
    public void aXYSYCVY(QChIE25g qChIE25g, l1vhbl.JQAVH jqavh, AfGFIA.LNd998w lNd998w) {
        this.ivfTYNl = qChIE25g;
        this.eszJ2B0a.ivfTYNl(jqavh, lNd998w);
    }

    public final void dUI84(int i10) {
        this.eLbhX59K = i10;
        this.zDWsfFRp = 0;
    }

    @Override // xpdab8y.AfGFIA
    public final void eLbhX59K() {
        this.eLbhX59K = 0;
        this.zDWsfFRp = 0;
        this.oZ7qYn = false;
        this.eszJ2B0a.eLbhX59K();
    }

    @Override // xpdab8y.AfGFIA
    public final void eszJ2B0a(t3jmd7k.ZKBAd zKBAd, int i10) {
        t3jmd7k.MY3jR.oZ7qYn(this.ivfTYNl);
        if ((i10 & 1) != 0) {
            int i11 = this.eLbhX59K;
            if (i11 != 0 && i11 != 1) {
                if (i11 == 2) {
                    t3jmd7k.O5Z56VT6.rjljd6i("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i11 != 3) {
                        throw new IllegalStateException();
                    }
                    int i12 = this.zPJpxWz;
                    if (i12 != -1) {
                        StringBuilder sb2 = new StringBuilder(59);
                        sb2.append("Unexpected start indicator: expected ");
                        sb2.append(i12);
                        sb2.append(" more bytes");
                        t3jmd7k.O5Z56VT6.rjljd6i("PesReader", sb2.toString());
                    }
                    this.eszJ2B0a.zDWsfFRp();
                }
            }
            dUI84(1);
        }
        while (zKBAd.eszJ2B0a() > 0) {
            int i13 = this.eLbhX59K;
            if (i13 != 0) {
                if (i13 != 1) {
                    if (i13 == 2) {
                        if (zDWsfFRp(zKBAd, this.aXYSYCVY.eszJ2B0a, Math.min(10, this.rjljd6i)) && zDWsfFRp(zKBAd, null, this.rjljd6i)) {
                            osx7Pl0E();
                            i10 |= this.qLLw0g ? 4 : 0;
                            this.eszJ2B0a.osx7Pl0E(this.q1ORKN, i10);
                            dUI84(3);
                        }
                    } else {
                        if (i13 != 3) {
                            throw new IllegalStateException();
                        }
                        int iEszJ2B0a = zKBAd.eszJ2B0a();
                        int i14 = this.zPJpxWz;
                        int i15 = i14 != -1 ? iEszJ2B0a - i14 : 0;
                        if (i15 > 0) {
                            iEszJ2B0a -= i15;
                            zKBAd.aNB31q(zKBAd.ivfTYNl() + iEszJ2B0a);
                        }
                        this.eszJ2B0a.eszJ2B0a(zKBAd);
                        int i16 = this.zPJpxWz;
                        if (i16 != -1) {
                            int i17 = i16 - iEszJ2B0a;
                            this.zPJpxWz = i17;
                            if (i17 == 0) {
                                this.eszJ2B0a.zDWsfFRp();
                                dUI84(1);
                            }
                        }
                    }
                } else if (zDWsfFRp(zKBAd, this.aXYSYCVY.eszJ2B0a, 9)) {
                    dUI84(ivfTYNl() ? 2 : 0);
                }
            } else {
                zKBAd.sVizei(zKBAd.eszJ2B0a());
            }
        }
    }

    public final boolean ivfTYNl() {
        this.aXYSYCVY.mTWLV(0);
        int iOZ7qYn = this.aXYSYCVY.oZ7qYn(24);
        if (iOZ7qYn != 1) {
            StringBuilder sb2 = new StringBuilder(41);
            sb2.append("Unexpected start code prefix: ");
            sb2.append(iOZ7qYn);
            t3jmd7k.O5Z56VT6.rjljd6i("PesReader", sb2.toString());
            this.zPJpxWz = -1;
            return false;
        }
        this.aXYSYCVY.jAM6dcNA(8);
        int iOZ7qYn2 = this.aXYSYCVY.oZ7qYn(16);
        this.aXYSYCVY.jAM6dcNA(5);
        this.qLLw0g = this.aXYSYCVY.dUI84();
        this.aXYSYCVY.jAM6dcNA(2);
        this.osx7Pl0E = this.aXYSYCVY.dUI84();
        this.dUI84 = this.aXYSYCVY.dUI84();
        this.aXYSYCVY.jAM6dcNA(6);
        int iOZ7qYn3 = this.aXYSYCVY.oZ7qYn(8);
        this.rjljd6i = iOZ7qYn3;
        if (iOZ7qYn2 == 0) {
            this.zPJpxWz = -1;
        } else {
            int i10 = (iOZ7qYn2 - 3) - iOZ7qYn3;
            this.zPJpxWz = i10;
            if (i10 < 0) {
                StringBuilder sb3 = new StringBuilder(47);
                sb3.append("Found negative packet payload size: ");
                sb3.append(i10);
                t3jmd7k.O5Z56VT6.rjljd6i("PesReader", sb3.toString());
                this.zPJpxWz = -1;
            }
        }
        return true;
    }

    public final void osx7Pl0E() {
        this.aXYSYCVY.mTWLV(0);
        this.q1ORKN = -9223372036854775807L;
        if (this.osx7Pl0E) {
            this.aXYSYCVY.jAM6dcNA(4);
            long jOZ7qYn = ((long) this.aXYSYCVY.oZ7qYn(3)) << 30;
            this.aXYSYCVY.jAM6dcNA(1);
            long jOZ7qYn2 = jOZ7qYn | ((long) (this.aXYSYCVY.oZ7qYn(15) << 15));
            this.aXYSYCVY.jAM6dcNA(1);
            long jOZ7qYn3 = jOZ7qYn2 | ((long) this.aXYSYCVY.oZ7qYn(15));
            this.aXYSYCVY.jAM6dcNA(1);
            if (!this.oZ7qYn && this.dUI84) {
                this.aXYSYCVY.jAM6dcNA(4);
                long jOZ7qYn4 = ((long) this.aXYSYCVY.oZ7qYn(3)) << 30;
                this.aXYSYCVY.jAM6dcNA(1);
                long jOZ7qYn5 = jOZ7qYn4 | ((long) (this.aXYSYCVY.oZ7qYn(15) << 15));
                this.aXYSYCVY.jAM6dcNA(1);
                long jOZ7qYn6 = jOZ7qYn5 | ((long) this.aXYSYCVY.oZ7qYn(15));
                this.aXYSYCVY.jAM6dcNA(1);
                this.ivfTYNl.aXYSYCVY(jOZ7qYn6);
                this.oZ7qYn = true;
            }
            this.q1ORKN = this.ivfTYNl.aXYSYCVY(jOZ7qYn3);
        }
    }

    public final boolean zDWsfFRp(t3jmd7k.ZKBAd zKBAd, byte[] bArr, int i10) {
        int iMin = Math.min(zKBAd.eszJ2B0a(), i10 - this.zDWsfFRp);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            zKBAd.sVizei(iMin);
        } else {
            zKBAd.zPJpxWz(bArr, this.zDWsfFRp, iMin);
        }
        int i11 = this.zDWsfFRp + iMin;
        this.zDWsfFRp = i11;
        return i11 == i10;
    }
}
