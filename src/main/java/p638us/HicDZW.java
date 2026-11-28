package p638us;

import java.math.BigInteger;
import java.util.Hashtable;
import org.bouncycastle.crypto.Gyx10a;

/* JADX INFO: loaded from: classes5.dex */
public abstract class HicDZW {
    public static final XbU7b[] osx7Pl0E = new XbU7b[0];
    public XbU7b aXYSYCVY;
    public XbU7b eLbhX59K;
    public p638us.N1vNRFSd eszJ2B0a;
    public Hashtable ivfTYNl;
    public XbU7b[] zDWsfFRp;

    public static abstract class AAnYcst extends HicDZW {
        public AAnYcst(p638us.N1vNRFSd n1vNRFSd, XbU7b xbU7b, XbU7b xbU7b2) {
            super(n1vNRFSd, xbU7b, xbU7b2);
        }

        @Override // p638us.HicDZW
        public HicDZW fk0tr(XbU7b xbU7b) {
            if (n84TFkA9()) {
                return this;
            }
            int iZPJpxWz = zPJpxWz();
            if (iZPJpxWz != 5 && iZPJpxWz != 6) {
                return super.fk0tr(xbU7b);
            }
            XbU7b xbU7bUYRSwDm = uYRSwDm();
            return rjljd6i().zPJpxWz(xbU7bUYRSwDm, yxejkub().eszJ2B0a(xbU7bUYRSwDm).zPJpxWz(xbU7b).eszJ2B0a(xbU7bUYRSwDm), mTWLV());
        }

        @Override // p638us.HicDZW
        public HicDZW gA0EO(XbU7b xbU7b) {
            if (n84TFkA9()) {
                return this;
            }
            int iZPJpxWz = zPJpxWz();
            if (iZPJpxWz == 5) {
                XbU7b xbU7bUYRSwDm = uYRSwDm();
                XbU7b xbU7bYxejkub = yxejkub();
                return rjljd6i().zPJpxWz(xbU7bUYRSwDm, xbU7bYxejkub.eszJ2B0a(xbU7bUYRSwDm).zDWsfFRp(xbU7b).eszJ2B0a(xbU7bUYRSwDm.zPJpxWz(xbU7b)), mTWLV());
            }
            if (iZPJpxWz != 6) {
                return super.gA0EO(xbU7b);
            }
            XbU7b xbU7bUYRSwDm2 = uYRSwDm();
            XbU7b xbU7bYxejkub2 = yxejkub();
            XbU7b xbU7b2 = mTWLV()[0];
            XbU7b xbU7bZPJpxWz = xbU7bUYRSwDm2.zPJpxWz(xbU7b.yxejkub());
            return rjljd6i().zPJpxWz(xbU7bZPJpxWz, xbU7bYxejkub2.eszJ2B0a(xbU7bUYRSwDm2).eszJ2B0a(xbU7bZPJpxWz), new XbU7b[]{xbU7b2.zPJpxWz(xbU7b)});
        }

        @Override // p638us.HicDZW
        public boolean jdF33N() {
            BigInteger bigIntegerRJCQt16 = this.eszJ2B0a.rJCQt16();
            if (p638us.LNd998w.eLbhX59K.equals(bigIntegerRJCQt16)) {
                return ((XbU7b.MY3jR) eTQUrp().osx7Pl0E()).sMxPLer() != 0;
            }
            if (!p638us.LNd998w.ivfTYNl.equals(bigIntegerRJCQt16)) {
                return super.jdF33N();
            }
            HicDZW hicDZWETQUrp = eTQUrp();
            XbU7b xbU7bOsx7Pl0E = hicDZWETQUrp.osx7Pl0E();
            p638us.N1vNRFSd n1vNRFSd = this.eszJ2B0a;
            XbU7b xbU7bMyMyVU = ((us.N1vNRFSd.AAnYcst) n1vNRFSd).myMyVU(xbU7bOsx7Pl0E.eszJ2B0a(n1vNRFSd.yxejkub()));
            if (xbU7bMyMyVU == null) {
                return false;
            }
            return ((XbU7b.MY3jR) xbU7bOsx7Pl0E.zPJpxWz(xbU7bMyMyVU).eszJ2B0a(hicDZWETQUrp.dUI84())).sMxPLer() == 0;
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0043  */
        public AAnYcst myMyVU(int i10) {
            HicDZW hicDZWRjljd6i;
            if (n84TFkA9()) {
                return this;
            }
            p638us.N1vNRFSd n1vNRFSdRjljd6i = rjljd6i();
            int iJAM6dcNA = n1vNRFSdRjljd6i.jAM6dcNA();
            XbU7b xbU7b = this.aXYSYCVY;
            if (iJAM6dcNA == 0) {
                hicDZWRjljd6i = n1vNRFSdRjljd6i.rjljd6i(xbU7b.rJCQt16(i10), this.eLbhX59K.rJCQt16(i10));
            } else {
                if (iJAM6dcNA != 1) {
                    if (iJAM6dcNA == 5) {
                        hicDZWRjljd6i = n1vNRFSdRjljd6i.rjljd6i(xbU7b.rJCQt16(i10), this.eLbhX59K.rJCQt16(i10));
                    } else if (iJAM6dcNA != 6) {
                        throw new IllegalStateException("unsupported coordinate system");
                    }
                }
                hicDZWRjljd6i = n1vNRFSdRjljd6i.zPJpxWz(xbU7b.rJCQt16(i10), this.eLbhX59K.rJCQt16(i10), new XbU7b[]{this.zDWsfFRp[0].rJCQt16(i10)});
            }
            return (AAnYcst) hicDZWRjljd6i;
        }

        @Override // p638us.HicDZW
        public boolean wtGiK9b() {
            XbU7b xbU7bQ1ORKN;
            XbU7b xbU7bMTWLV;
            p638us.N1vNRFSd n1vNRFSdRjljd6i = rjljd6i();
            XbU7b xbU7b = this.aXYSYCVY;
            XbU7b xbU7bYxejkub = n1vNRFSdRjljd6i.yxejkub();
            XbU7b xbU7bMTWLV2 = n1vNRFSdRjljd6i.mTWLV();
            int iJAM6dcNA = n1vNRFSdRjljd6i.jAM6dcNA();
            if (iJAM6dcNA != 6) {
                XbU7b xbU7b2 = this.eLbhX59K;
                XbU7b xbU7bZPJpxWz = xbU7b2.eszJ2B0a(xbU7b).zPJpxWz(xbU7b2);
                if (iJAM6dcNA != 0) {
                    if (iJAM6dcNA != 1) {
                        throw new IllegalStateException("unsupported coordinate system");
                    }
                    XbU7b xbU7b3 = this.zDWsfFRp[0];
                    if (!xbU7b3.oZ7qYn()) {
                        XbU7b xbU7bZPJpxWz2 = xbU7b3.zPJpxWz(xbU7b3.yxejkub());
                        xbU7bZPJpxWz = xbU7bZPJpxWz.zPJpxWz(xbU7b3);
                        xbU7bYxejkub = xbU7bYxejkub.zPJpxWz(xbU7b3);
                        xbU7bMTWLV2 = xbU7bMTWLV2.zPJpxWz(xbU7bZPJpxWz2);
                    }
                }
                return xbU7bZPJpxWz.equals(xbU7b.eszJ2B0a(xbU7bYxejkub).zPJpxWz(xbU7b.yxejkub()).eszJ2B0a(xbU7bMTWLV2));
            }
            XbU7b xbU7b4 = this.zDWsfFRp[0];
            boolean zOZ7qYn = xbU7b4.oZ7qYn();
            if (xbU7b.rjljd6i()) {
                XbU7b xbU7bYxejkub2 = this.eLbhX59K.yxejkub();
                if (!zOZ7qYn) {
                    xbU7bMTWLV2 = xbU7bMTWLV2.zPJpxWz(xbU7b4.yxejkub());
                }
                return xbU7bYxejkub2.equals(xbU7bMTWLV2);
            }
            XbU7b xbU7b5 = this.eLbhX59K;
            XbU7b xbU7bYxejkub3 = xbU7b.yxejkub();
            if (zOZ7qYn) {
                xbU7bQ1ORKN = xbU7b5.yxejkub().eszJ2B0a(xbU7b5).eszJ2B0a(xbU7bYxejkub);
                xbU7bMTWLV = xbU7bYxejkub3.yxejkub().eszJ2B0a(xbU7bMTWLV2);
            } else {
                XbU7b xbU7bYxejkub4 = xbU7b4.yxejkub();
                XbU7b xbU7bYxejkub5 = xbU7bYxejkub4.yxejkub();
                xbU7bQ1ORKN = xbU7b5.eszJ2B0a(xbU7b4).q1ORKN(xbU7b5, xbU7bYxejkub, xbU7bYxejkub4);
                xbU7bMTWLV = xbU7bYxejkub3.mTWLV(xbU7bMTWLV2, xbU7bYxejkub5);
            }
            return xbU7bQ1ORKN.zPJpxWz(xbU7bYxejkub3).equals(xbU7bMTWLV);
        }

        @Override // p638us.HicDZW
        public HicDZW z3luKc(HicDZW hicDZW) {
            return hicDZW.n84TFkA9() ? this : eszJ2B0a(hicDZW.mK94T());
        }

        public AAnYcst(p638us.N1vNRFSd n1vNRFSd, XbU7b xbU7b, XbU7b xbU7b2, XbU7b[] xbU7bArr) {
            super(n1vNRFSd, xbU7b, xbU7b2, xbU7bArr);
        }
    }

    public static class LNd998w extends AAnYcst {
        public LNd998w(p638us.N1vNRFSd n1vNRFSd, XbU7b xbU7b, XbU7b xbU7b2) {
            super(n1vNRFSd, xbU7b, xbU7b2);
        }

        @Override // p638us.HicDZW
        public HicDZW d3penA() {
            XbU7b xbU7bEszJ2B0a;
            if (n84TFkA9()) {
                return this;
            }
            p638us.N1vNRFSd n1vNRFSdRjljd6i = rjljd6i();
            XbU7b xbU7bZPJpxWz = this.aXYSYCVY;
            if (xbU7bZPJpxWz.rjljd6i()) {
                return n1vNRFSdRjljd6i.bsO5Vo();
            }
            int iJAM6dcNA = n1vNRFSdRjljd6i.jAM6dcNA();
            if (iJAM6dcNA == 0) {
                XbU7b xbU7bEszJ2B0a2 = this.eLbhX59K.zDWsfFRp(xbU7bZPJpxWz).eszJ2B0a(xbU7bZPJpxWz);
                XbU7b xbU7bEszJ2B0a3 = xbU7bEszJ2B0a2.yxejkub().eszJ2B0a(xbU7bEszJ2B0a2).eszJ2B0a(n1vNRFSdRjljd6i.yxejkub());
                return new LNd998w(n1vNRFSdRjljd6i, xbU7bEszJ2B0a3, xbU7bZPJpxWz.mTWLV(xbU7bEszJ2B0a3, xbU7bEszJ2B0a2.aXYSYCVY()));
            }
            if (iJAM6dcNA == 1) {
                XbU7b xbU7bZPJpxWz2 = this.eLbhX59K;
                XbU7b xbU7b = this.zDWsfFRp[0];
                boolean zOZ7qYn = xbU7b.oZ7qYn();
                XbU7b xbU7bZPJpxWz3 = zOZ7qYn ? xbU7bZPJpxWz : xbU7bZPJpxWz.zPJpxWz(xbU7b);
                if (!zOZ7qYn) {
                    xbU7bZPJpxWz2 = xbU7bZPJpxWz2.zPJpxWz(xbU7b);
                }
                XbU7b xbU7bYxejkub = xbU7bZPJpxWz.yxejkub();
                XbU7b xbU7bEszJ2B0a4 = xbU7bYxejkub.eszJ2B0a(xbU7bZPJpxWz2);
                XbU7b xbU7bYxejkub2 = xbU7bZPJpxWz3.yxejkub();
                XbU7b xbU7bEszJ2B0a5 = xbU7bEszJ2B0a4.eszJ2B0a(xbU7bZPJpxWz3);
                XbU7b xbU7bQ1ORKN = xbU7bEszJ2B0a5.q1ORKN(xbU7bEszJ2B0a4, xbU7bYxejkub2, n1vNRFSdRjljd6i.yxejkub());
                return new LNd998w(n1vNRFSdRjljd6i, xbU7bZPJpxWz3.zPJpxWz(xbU7bQ1ORKN), xbU7bYxejkub.yxejkub().q1ORKN(xbU7bZPJpxWz3, xbU7bQ1ORKN, xbU7bEszJ2B0a5), new XbU7b[]{xbU7bZPJpxWz3.zPJpxWz(xbU7bYxejkub2)});
            }
            if (iJAM6dcNA != 6) {
                throw new IllegalStateException("unsupported coordinate system");
            }
            XbU7b xbU7b2 = this.eLbhX59K;
            XbU7b xbU7b3 = this.zDWsfFRp[0];
            boolean zOZ7qYn2 = xbU7b3.oZ7qYn();
            XbU7b xbU7bZPJpxWz4 = zOZ7qYn2 ? xbU7b2 : xbU7b2.zPJpxWz(xbU7b3);
            XbU7b xbU7bYxejkub3 = zOZ7qYn2 ? xbU7b3 : xbU7b3.yxejkub();
            XbU7b xbU7bYxejkub4 = n1vNRFSdRjljd6i.yxejkub();
            XbU7b xbU7bZPJpxWz5 = zOZ7qYn2 ? xbU7bYxejkub4 : xbU7bYxejkub4.zPJpxWz(xbU7bYxejkub3);
            XbU7b xbU7bEszJ2B0a6 = xbU7b2.yxejkub().eszJ2B0a(xbU7bZPJpxWz4).eszJ2B0a(xbU7bZPJpxWz5);
            if (xbU7bEszJ2B0a6.rjljd6i()) {
                return new LNd998w(n1vNRFSdRjljd6i, xbU7bEszJ2B0a6, n1vNRFSdRjljd6i.mTWLV().uYRSwDm());
            }
            XbU7b xbU7bYxejkub5 = xbU7bEszJ2B0a6.yxejkub();
            XbU7b xbU7bZPJpxWz6 = zOZ7qYn2 ? xbU7bEszJ2B0a6 : xbU7bEszJ2B0a6.zPJpxWz(xbU7bYxejkub3);
            XbU7b xbU7bMTWLV = n1vNRFSdRjljd6i.mTWLV();
            if (xbU7bMTWLV.eLbhX59K() < (n1vNRFSdRjljd6i.n84TFkA9() >> 1)) {
                XbU7b xbU7bYxejkub6 = xbU7b2.eszJ2B0a(xbU7bZPJpxWz).yxejkub();
                xbU7bEszJ2B0a = xbU7bYxejkub6.eszJ2B0a(xbU7bEszJ2B0a6).eszJ2B0a(xbU7bYxejkub3).zPJpxWz(xbU7bYxejkub6).eszJ2B0a(xbU7bMTWLV.oZ7qYn() ? xbU7bZPJpxWz5.eszJ2B0a(xbU7bYxejkub3).yxejkub() : xbU7bZPJpxWz5.mTWLV(xbU7bMTWLV, xbU7bYxejkub3.yxejkub())).eszJ2B0a(xbU7bYxejkub5);
                if (!xbU7bYxejkub4.rjljd6i()) {
                    if (!xbU7bYxejkub4.oZ7qYn()) {
                        xbU7bEszJ2B0a = xbU7bEszJ2B0a.eszJ2B0a(xbU7bYxejkub4.aXYSYCVY().zPJpxWz(xbU7bZPJpxWz6));
                    }
                }
                return new LNd998w(n1vNRFSdRjljd6i, xbU7bYxejkub5, xbU7bEszJ2B0a, new XbU7b[]{xbU7bZPJpxWz6});
            }
            if (!zOZ7qYn2) {
                xbU7bZPJpxWz = xbU7bZPJpxWz.zPJpxWz(xbU7b3);
            }
            xbU7bEszJ2B0a = xbU7bZPJpxWz.mTWLV(xbU7bEszJ2B0a6, xbU7bZPJpxWz4).eszJ2B0a(xbU7bYxejkub5);
            xbU7bEszJ2B0a = xbU7bEszJ2B0a.eszJ2B0a(xbU7bZPJpxWz6);
            return new LNd998w(n1vNRFSdRjljd6i, xbU7bYxejkub5, xbU7bEszJ2B0a, new XbU7b[]{xbU7bZPJpxWz6});
        }

        @Override // p638us.HicDZW
        public HicDZW eszJ2B0a(HicDZW hicDZW) {
            XbU7b xbU7bZPJpxWz;
            XbU7b xbU7bZPJpxWz2;
            XbU7b xbU7bZPJpxWz3;
            XbU7b xbU7bUYRSwDm;
            XbU7b xbU7bEszJ2B0a;
            XbU7b xbU7bEszJ2B0a2;
            if (n84TFkA9()) {
                return hicDZW;
            }
            if (hicDZW.n84TFkA9()) {
                return this;
            }
            p638us.N1vNRFSd n1vNRFSdRjljd6i = rjljd6i();
            int iJAM6dcNA = n1vNRFSdRjljd6i.jAM6dcNA();
            XbU7b xbU7bZPJpxWz4 = this.aXYSYCVY;
            XbU7b xbU7b = hicDZW.aXYSYCVY;
            if (iJAM6dcNA == 0) {
                XbU7b xbU7b2 = this.eLbhX59K;
                XbU7b xbU7b3 = hicDZW.eLbhX59K;
                XbU7b xbU7bEszJ2B0a3 = xbU7bZPJpxWz4.eszJ2B0a(xbU7b);
                XbU7b xbU7bEszJ2B0a4 = xbU7b2.eszJ2B0a(xbU7b3);
                if (xbU7bEszJ2B0a3.rjljd6i()) {
                    return xbU7bEszJ2B0a4.rjljd6i() ? d3penA() : n1vNRFSdRjljd6i.bsO5Vo();
                }
                XbU7b xbU7bZDWsfFRp = xbU7bEszJ2B0a4.zDWsfFRp(xbU7bEszJ2B0a3);
                XbU7b xbU7bEszJ2B0a5 = xbU7bZDWsfFRp.yxejkub().eszJ2B0a(xbU7bZDWsfFRp).eszJ2B0a(xbU7bEszJ2B0a3).eszJ2B0a(n1vNRFSdRjljd6i.yxejkub());
                return new LNd998w(n1vNRFSdRjljd6i, xbU7bEszJ2B0a5, xbU7bZDWsfFRp.zPJpxWz(xbU7bZPJpxWz4.eszJ2B0a(xbU7bEszJ2B0a5)).eszJ2B0a(xbU7bEszJ2B0a5).eszJ2B0a(xbU7b2));
            }
            if (iJAM6dcNA == 1) {
                XbU7b xbU7b4 = this.eLbhX59K;
                XbU7b xbU7bZPJpxWz5 = this.zDWsfFRp[0];
                XbU7b xbU7b5 = hicDZW.eLbhX59K;
                XbU7b xbU7b6 = hicDZW.zDWsfFRp[0];
                boolean zOZ7qYn = xbU7b6.oZ7qYn();
                XbU7b xbU7bEszJ2B0a6 = xbU7bZPJpxWz5.zPJpxWz(xbU7b5).eszJ2B0a(zOZ7qYn ? xbU7b4 : xbU7b4.zPJpxWz(xbU7b6));
                XbU7b xbU7bEszJ2B0a7 = xbU7bZPJpxWz5.zPJpxWz(xbU7b).eszJ2B0a(zOZ7qYn ? xbU7bZPJpxWz4 : xbU7bZPJpxWz4.zPJpxWz(xbU7b6));
                if (xbU7bEszJ2B0a7.rjljd6i()) {
                    return xbU7bEszJ2B0a6.rjljd6i() ? d3penA() : n1vNRFSdRjljd6i.bsO5Vo();
                }
                XbU7b xbU7bYxejkub = xbU7bEszJ2B0a7.yxejkub();
                XbU7b xbU7bZPJpxWz6 = xbU7bYxejkub.zPJpxWz(xbU7bEszJ2B0a7);
                if (!zOZ7qYn) {
                    xbU7bZPJpxWz5 = xbU7bZPJpxWz5.zPJpxWz(xbU7b6);
                }
                XbU7b xbU7bEszJ2B0a8 = xbU7bEszJ2B0a6.eszJ2B0a(xbU7bEszJ2B0a7);
                XbU7b xbU7bEszJ2B0a9 = xbU7bEszJ2B0a8.q1ORKN(xbU7bEszJ2B0a6, xbU7bYxejkub, n1vNRFSdRjljd6i.yxejkub()).zPJpxWz(xbU7bZPJpxWz5).eszJ2B0a(xbU7bZPJpxWz6);
                XbU7b xbU7bZPJpxWz7 = xbU7bEszJ2B0a7.zPJpxWz(xbU7bEszJ2B0a9);
                if (!zOZ7qYn) {
                    xbU7bYxejkub = xbU7bYxejkub.zPJpxWz(xbU7b6);
                }
                return new LNd998w(n1vNRFSdRjljd6i, xbU7bZPJpxWz7, xbU7bEszJ2B0a6.q1ORKN(xbU7bZPJpxWz4, xbU7bEszJ2B0a7, xbU7b4).q1ORKN(xbU7bYxejkub, xbU7bEszJ2B0a8, xbU7bEszJ2B0a9), new XbU7b[]{xbU7bZPJpxWz6.zPJpxWz(xbU7bZPJpxWz5)});
            }
            if (iJAM6dcNA != 6) {
                throw new IllegalStateException("unsupported coordinate system");
            }
            if (xbU7bZPJpxWz4.rjljd6i()) {
                return xbU7b.rjljd6i() ? n1vNRFSdRjljd6i.bsO5Vo() : hicDZW.eszJ2B0a(this);
            }
            XbU7b xbU7b7 = this.eLbhX59K;
            XbU7b xbU7b8 = this.zDWsfFRp[0];
            XbU7b xbU7b9 = hicDZW.eLbhX59K;
            XbU7b xbU7b10 = hicDZW.zDWsfFRp[0];
            boolean zOZ7qYn2 = xbU7b8.oZ7qYn();
            if (zOZ7qYn2) {
                xbU7bZPJpxWz = xbU7b;
                xbU7bZPJpxWz2 = xbU7b9;
            } else {
                xbU7bZPJpxWz = xbU7b.zPJpxWz(xbU7b8);
                xbU7bZPJpxWz2 = xbU7b9.zPJpxWz(xbU7b8);
            }
            boolean zOZ7qYn3 = xbU7b10.oZ7qYn();
            if (zOZ7qYn3) {
                xbU7bZPJpxWz3 = xbU7b7;
            } else {
                xbU7bZPJpxWz4 = xbU7bZPJpxWz4.zPJpxWz(xbU7b10);
                xbU7bZPJpxWz3 = xbU7b7.zPJpxWz(xbU7b10);
            }
            XbU7b xbU7bEszJ2B0a10 = xbU7bZPJpxWz3.eszJ2B0a(xbU7bZPJpxWz2);
            XbU7b xbU7bEszJ2B0a11 = xbU7bZPJpxWz4.eszJ2B0a(xbU7bZPJpxWz);
            if (xbU7bEszJ2B0a11.rjljd6i()) {
                return xbU7bEszJ2B0a10.rjljd6i() ? d3penA() : n1vNRFSdRjljd6i.bsO5Vo();
            }
            if (xbU7b.rjljd6i()) {
                HicDZW hicDZWETQUrp = eTQUrp();
                XbU7b xbU7bRJCQt16 = hicDZWETQUrp.rJCQt16();
                XbU7b xbU7bJAM6dcNA = hicDZWETQUrp.jAM6dcNA();
                XbU7b xbU7bZDWsfFRp2 = xbU7bJAM6dcNA.eszJ2B0a(xbU7b9).zDWsfFRp(xbU7bRJCQt16);
                xbU7bEszJ2B0a2 = xbU7bZDWsfFRp2.yxejkub().eszJ2B0a(xbU7bZDWsfFRp2).eszJ2B0a(xbU7bRJCQt16).eszJ2B0a(n1vNRFSdRjljd6i.yxejkub());
                if (xbU7bEszJ2B0a2.rjljd6i()) {
                    return new LNd998w(n1vNRFSdRjljd6i, xbU7bEszJ2B0a2, n1vNRFSdRjljd6i.mTWLV().uYRSwDm());
                }
                xbU7bEszJ2B0a = xbU7bZDWsfFRp2.zPJpxWz(xbU7bRJCQt16.eszJ2B0a(xbU7bEszJ2B0a2)).eszJ2B0a(xbU7bEszJ2B0a2).eszJ2B0a(xbU7bJAM6dcNA).zDWsfFRp(xbU7bEszJ2B0a2).eszJ2B0a(xbU7bEszJ2B0a2);
                xbU7bUYRSwDm = n1vNRFSdRjljd6i.uYRSwDm(p638us.LNd998w.aXYSYCVY);
            } else {
                XbU7b xbU7bYxejkub2 = xbU7bEszJ2B0a11.yxejkub();
                XbU7b xbU7bZPJpxWz8 = xbU7bEszJ2B0a10.zPJpxWz(xbU7bZPJpxWz4);
                XbU7b xbU7bZPJpxWz9 = xbU7bEszJ2B0a10.zPJpxWz(xbU7bZPJpxWz);
                XbU7b xbU7bZPJpxWz10 = xbU7bZPJpxWz8.zPJpxWz(xbU7bZPJpxWz9);
                if (xbU7bZPJpxWz10.rjljd6i()) {
                    return new LNd998w(n1vNRFSdRjljd6i, xbU7bZPJpxWz10, n1vNRFSdRjljd6i.mTWLV().uYRSwDm());
                }
                XbU7b xbU7bZPJpxWz11 = xbU7bEszJ2B0a10.zPJpxWz(xbU7bYxejkub2);
                XbU7b xbU7bZPJpxWz12 = !zOZ7qYn3 ? xbU7bZPJpxWz11.zPJpxWz(xbU7b10) : xbU7bZPJpxWz11;
                XbU7b xbU7bMTWLV = xbU7bZPJpxWz9.eszJ2B0a(xbU7bYxejkub2).mTWLV(xbU7bZPJpxWz12, xbU7b7.eszJ2B0a(xbU7b8));
                if (!zOZ7qYn2) {
                    xbU7bZPJpxWz12 = xbU7bZPJpxWz12.zPJpxWz(xbU7b8);
                }
                xbU7bUYRSwDm = xbU7bZPJpxWz12;
                xbU7bEszJ2B0a = xbU7bMTWLV;
                xbU7bEszJ2B0a2 = xbU7bZPJpxWz10;
            }
            return new LNd998w(n1vNRFSdRjljd6i, xbU7bEszJ2B0a2, xbU7bEszJ2B0a, new XbU7b[]{xbU7bUYRSwDm});
        }

        @Override // p638us.HicDZW
        public HicDZW f4bPf(HicDZW hicDZW) {
            if (n84TFkA9()) {
                return hicDZW;
            }
            if (hicDZW.n84TFkA9()) {
                return d3penA();
            }
            p638us.N1vNRFSd n1vNRFSdRjljd6i = rjljd6i();
            XbU7b xbU7b = this.aXYSYCVY;
            if (xbU7b.rjljd6i()) {
                return hicDZW;
            }
            if (n1vNRFSdRjljd6i.jAM6dcNA() != 6) {
                return d3penA().eszJ2B0a(hicDZW);
            }
            XbU7b xbU7b2 = hicDZW.aXYSYCVY;
            XbU7b xbU7b3 = hicDZW.zDWsfFRp[0];
            if (xbU7b2.rjljd6i() || !xbU7b3.oZ7qYn()) {
                return d3penA().eszJ2B0a(hicDZW);
            }
            XbU7b xbU7b4 = this.eLbhX59K;
            XbU7b xbU7b5 = this.zDWsfFRp[0];
            XbU7b xbU7b6 = hicDZW.eLbhX59K;
            XbU7b xbU7bYxejkub = xbU7b.yxejkub();
            XbU7b xbU7bYxejkub2 = xbU7b4.yxejkub();
            XbU7b xbU7bYxejkub3 = xbU7b5.yxejkub();
            XbU7b xbU7bEszJ2B0a = n1vNRFSdRjljd6i.yxejkub().zPJpxWz(xbU7bYxejkub3).eszJ2B0a(xbU7bYxejkub2).eszJ2B0a(xbU7b4.zPJpxWz(xbU7b5));
            XbU7b xbU7bAXYSYCVY = xbU7b6.aXYSYCVY();
            XbU7b xbU7bQ1ORKN = n1vNRFSdRjljd6i.yxejkub().eszJ2B0a(xbU7bAXYSYCVY).zPJpxWz(xbU7bYxejkub3).eszJ2B0a(xbU7bYxejkub2).q1ORKN(xbU7bEszJ2B0a, xbU7bYxejkub, xbU7bYxejkub3);
            XbU7b xbU7bZPJpxWz = xbU7b2.zPJpxWz(xbU7bYxejkub3);
            XbU7b xbU7bYxejkub4 = xbU7bZPJpxWz.eszJ2B0a(xbU7bEszJ2B0a).yxejkub();
            if (xbU7bYxejkub4.rjljd6i()) {
                return xbU7bQ1ORKN.rjljd6i() ? hicDZW.d3penA() : n1vNRFSdRjljd6i.bsO5Vo();
            }
            if (xbU7bQ1ORKN.rjljd6i()) {
                return new LNd998w(n1vNRFSdRjljd6i, xbU7bQ1ORKN, n1vNRFSdRjljd6i.mTWLV().uYRSwDm());
            }
            XbU7b xbU7bZPJpxWz2 = xbU7bQ1ORKN.yxejkub().zPJpxWz(xbU7bZPJpxWz);
            XbU7b xbU7bZPJpxWz3 = xbU7bQ1ORKN.zPJpxWz(xbU7bYxejkub4).zPJpxWz(xbU7bYxejkub3);
            return new LNd998w(n1vNRFSdRjljd6i, xbU7bZPJpxWz2, xbU7bQ1ORKN.eszJ2B0a(xbU7bYxejkub4).yxejkub().q1ORKN(xbU7bEszJ2B0a, xbU7bAXYSYCVY, xbU7bZPJpxWz3), new XbU7b[]{xbU7bZPJpxWz3});
        }

        @Override // p638us.HicDZW
        public XbU7b jAM6dcNA() {
            int iZPJpxWz = zPJpxWz();
            if (iZPJpxWz != 5 && iZPJpxWz != 6) {
                return this.eLbhX59K;
            }
            XbU7b xbU7b = this.aXYSYCVY;
            XbU7b xbU7b2 = this.eLbhX59K;
            if (n84TFkA9() || xbU7b.rjljd6i()) {
                return xbU7b2;
            }
            XbU7b xbU7bZPJpxWz = xbU7b2.eszJ2B0a(xbU7b).zPJpxWz(xbU7b);
            if (6 == iZPJpxWz) {
                XbU7b xbU7b3 = this.zDWsfFRp[0];
                if (!xbU7b3.oZ7qYn()) {
                    return xbU7bZPJpxWz.zDWsfFRp(xbU7b3);
                }
            }
            return xbU7bZPJpxWz;
        }

        @Override // p638us.HicDZW
        public HicDZW mK94T() {
            if (!n84TFkA9()) {
                XbU7b xbU7b = this.aXYSYCVY;
                if (!xbU7b.rjljd6i()) {
                    int iZPJpxWz = zPJpxWz();
                    if (iZPJpxWz == 0) {
                        return new LNd998w(this.eszJ2B0a, xbU7b, this.eLbhX59K.eszJ2B0a(xbU7b));
                    }
                    if (iZPJpxWz == 1) {
                        return new LNd998w(this.eszJ2B0a, xbU7b, this.eLbhX59K.eszJ2B0a(xbU7b), new XbU7b[]{this.zDWsfFRp[0]});
                    }
                    if (iZPJpxWz == 5) {
                        return new LNd998w(this.eszJ2B0a, xbU7b, this.eLbhX59K.aXYSYCVY());
                    }
                    if (iZPJpxWz != 6) {
                        throw new IllegalStateException("unsupported coordinate system");
                    }
                    XbU7b xbU7b2 = this.eLbhX59K;
                    XbU7b xbU7b3 = this.zDWsfFRp[0];
                    return new LNd998w(this.eszJ2B0a, xbU7b, xbU7b2.eszJ2B0a(xbU7b3), new XbU7b[]{xbU7b3});
                }
            }
            return this;
        }

        @Override // p638us.HicDZW
        public boolean oZ7qYn() {
            XbU7b xbU7bUYRSwDm = uYRSwDm();
            if (xbU7bUYRSwDm.rjljd6i()) {
                return false;
            }
            XbU7b xbU7bYxejkub = yxejkub();
            int iZPJpxWz = zPJpxWz();
            if (iZPJpxWz == 5 || iZPJpxWz == 6) {
                return xbU7bYxejkub.rtsRj() != xbU7bUYRSwDm.rtsRj();
            }
            return xbU7bYxejkub.zDWsfFRp(xbU7bUYRSwDm).rtsRj();
        }

        @Override // p638us.HicDZW
        public HicDZW zDWsfFRp() {
            return new LNd998w(null, osx7Pl0E(), dUI84());
        }

        public LNd998w(p638us.N1vNRFSd n1vNRFSd, XbU7b xbU7b, XbU7b xbU7b2, XbU7b[] xbU7bArr) {
            super(n1vNRFSd, xbU7b, xbU7b2, xbU7bArr);
        }
    }

    public class MY3jR implements VI3TfJlk {
        public final /* synthetic */ boolean aXYSYCVY;
        public final /* synthetic */ boolean eszJ2B0a;

        public MY3jR(boolean z10, boolean z11) {
            this.eszJ2B0a = z10;
            this.aXYSYCVY = z11;
        }

        @Override // p638us.VI3TfJlk
        public Gyx10a eszJ2B0a(Gyx10a gyx10a) {
            JmXmcSi jmXmcSi = gyx10a instanceof JmXmcSi ? (JmXmcSi) gyx10a : null;
            if (jmXmcSi == null) {
                jmXmcSi = new JmXmcSi();
            }
            if (!jmXmcSi.aXYSYCVY()) {
                if (!jmXmcSi.eszJ2B0a()) {
                    if (!this.eszJ2B0a && !HicDZW.this.wtGiK9b()) {
                        jmXmcSi.ivfTYNl();
                        return jmXmcSi;
                    }
                    jmXmcSi.zDWsfFRp();
                }
                if (this.aXYSYCVY && !jmXmcSi.eLbhX59K()) {
                    if (!HicDZW.this.jdF33N()) {
                        jmXmcSi.ivfTYNl();
                        return jmXmcSi;
                    }
                    jmXmcSi.osx7Pl0E();
                }
            }
            return jmXmcSi;
        }
    }

    public static class N1vNRFSd extends RFQ3AA8 {
        public N1vNRFSd(p638us.N1vNRFSd n1vNRFSd, XbU7b xbU7b, XbU7b xbU7b2) {
            super(n1vNRFSd, xbU7b, xbU7b2);
        }

        public XbU7b aNB31q() {
            XbU7b[] xbU7bArr = this.zDWsfFRp;
            XbU7b xbU7b = xbU7bArr[1];
            if (xbU7b != null) {
                return xbU7b;
            }
            XbU7b xbU7bMyMyVU = myMyVU(xbU7bArr[0], null);
            xbU7bArr[1] = xbU7bMyMyVU;
            return xbU7bMyMyVU;
        }

        @Override // p638us.HicDZW
        public HicDZW ceTXybVl(int i10) {
            XbU7b xbU7bYxejkub;
            if (i10 < 0) {
                throw new IllegalArgumentException("'e' cannot be negative");
            }
            if (i10 == 0 || n84TFkA9()) {
                return this;
            }
            if (i10 == 1) {
                return d3penA();
            }
            p638us.N1vNRFSd n1vNRFSdRjljd6i = rjljd6i();
            XbU7b xbU7bJAM6dcNA = this.eLbhX59K;
            if (xbU7bJAM6dcNA.rjljd6i()) {
                return n1vNRFSdRjljd6i.bsO5Vo();
            }
            int iJAM6dcNA = n1vNRFSdRjljd6i.jAM6dcNA();
            XbU7b xbU7bYxejkub2 = n1vNRFSdRjljd6i.yxejkub();
            XbU7b xbU7bZPJpxWz = this.aXYSYCVY;
            XbU7b[] xbU7bArr = this.zDWsfFRp;
            int i11 = 0;
            XbU7b xbU7bUYRSwDm = xbU7bArr.length < 1 ? n1vNRFSdRjljd6i.uYRSwDm(p638us.LNd998w.aXYSYCVY) : xbU7bArr[0];
            if (!xbU7bUYRSwDm.oZ7qYn() && iJAM6dcNA != 0) {
                if (iJAM6dcNA == 1) {
                    xbU7bYxejkub = xbU7bUYRSwDm.yxejkub();
                    xbU7bZPJpxWz = xbU7bZPJpxWz.zPJpxWz(xbU7bUYRSwDm);
                    xbU7bJAM6dcNA = xbU7bJAM6dcNA.zPJpxWz(xbU7bYxejkub);
                } else if (iJAM6dcNA == 2) {
                    xbU7bYxejkub = null;
                } else {
                    if (iJAM6dcNA != 4) {
                        throw new IllegalStateException("unsupported coordinate system");
                    }
                    xbU7bYxejkub2 = aNB31q();
                }
                xbU7bYxejkub2 = myMyVU(xbU7bUYRSwDm, xbU7bYxejkub);
            }
            while (i11 < i10) {
                if (xbU7bJAM6dcNA.rjljd6i()) {
                    return n1vNRFSdRjljd6i.bsO5Vo();
                }
                XbU7b xbU7bFIz14cTt = fIz14cTt(xbU7bZPJpxWz.yxejkub());
                XbU7b xbU7bM7KrVcu = m7KrVcu(xbU7bJAM6dcNA);
                XbU7b xbU7bZPJpxWz2 = xbU7bM7KrVcu.zPJpxWz(xbU7bJAM6dcNA);
                XbU7b xbU7bM7KrVcu2 = m7KrVcu(xbU7bZPJpxWz.zPJpxWz(xbU7bZPJpxWz2));
                XbU7b xbU7bM7KrVcu3 = m7KrVcu(xbU7bZPJpxWz2.yxejkub());
                if (!xbU7bYxejkub2.rjljd6i()) {
                    xbU7bFIz14cTt = xbU7bFIz14cTt.eszJ2B0a(xbU7bYxejkub2);
                    xbU7bYxejkub2 = m7KrVcu(xbU7bM7KrVcu3.zPJpxWz(xbU7bYxejkub2));
                }
                XbU7b xbU7bJAM6dcNA2 = xbU7bFIz14cTt.yxejkub().jAM6dcNA(m7KrVcu(xbU7bM7KrVcu2));
                xbU7bJAM6dcNA = xbU7bFIz14cTt.zPJpxWz(xbU7bM7KrVcu2.jAM6dcNA(xbU7bJAM6dcNA2)).jAM6dcNA(xbU7bM7KrVcu3);
                xbU7bUYRSwDm = xbU7bUYRSwDm.oZ7qYn() ? xbU7bM7KrVcu : xbU7bM7KrVcu.zPJpxWz(xbU7bUYRSwDm);
                i11++;
                xbU7bZPJpxWz = xbU7bJAM6dcNA2;
            }
            if (iJAM6dcNA == 0) {
                XbU7b xbU7bDUI84 = xbU7bUYRSwDm.dUI84();
                XbU7b xbU7bYxejkub3 = xbU7bDUI84.yxejkub();
                return new N1vNRFSd(n1vNRFSdRjljd6i, xbU7bZPJpxWz.zPJpxWz(xbU7bYxejkub3), xbU7bJAM6dcNA.zPJpxWz(xbU7bYxejkub3.zPJpxWz(xbU7bDUI84)));
            }
            if (iJAM6dcNA == 1) {
                return new N1vNRFSd(n1vNRFSdRjljd6i, xbU7bZPJpxWz.zPJpxWz(xbU7bUYRSwDm), xbU7bJAM6dcNA, new XbU7b[]{xbU7bUYRSwDm.zPJpxWz(xbU7bUYRSwDm.yxejkub())});
            }
            if (iJAM6dcNA == 2) {
                return new N1vNRFSd(n1vNRFSdRjljd6i, xbU7bZPJpxWz, xbU7bJAM6dcNA, new XbU7b[]{xbU7bUYRSwDm});
            }
            if (iJAM6dcNA == 4) {
                return new N1vNRFSd(n1vNRFSdRjljd6i, xbU7bZPJpxWz, xbU7bJAM6dcNA, new XbU7b[]{xbU7bUYRSwDm, xbU7bYxejkub2});
            }
            throw new IllegalStateException("unsupported coordinate system");
        }

        @Override // p638us.HicDZW
        public HicDZW d3penA() {
            XbU7b xbU7bJAM6dcNA;
            XbU7b xbU7bZPJpxWz;
            if (n84TFkA9()) {
                return this;
            }
            p638us.N1vNRFSd n1vNRFSdRjljd6i = rjljd6i();
            XbU7b xbU7b = this.eLbhX59K;
            if (xbU7b.rjljd6i()) {
                return n1vNRFSdRjljd6i.bsO5Vo();
            }
            int iJAM6dcNA = n1vNRFSdRjljd6i.jAM6dcNA();
            XbU7b xbU7b2 = this.aXYSYCVY;
            if (iJAM6dcNA == 0) {
                XbU7b xbU7bZDWsfFRp = fIz14cTt(xbU7b2.yxejkub()).eszJ2B0a(rjljd6i().yxejkub()).zDWsfFRp(m7KrVcu(xbU7b));
                XbU7b xbU7bJAM6dcNA2 = xbU7bZDWsfFRp.yxejkub().jAM6dcNA(m7KrVcu(xbU7b2));
                return new N1vNRFSd(n1vNRFSdRjljd6i, xbU7bJAM6dcNA2, xbU7bZDWsfFRp.zPJpxWz(xbU7b2.jAM6dcNA(xbU7bJAM6dcNA2)).jAM6dcNA(xbU7b));
            }
            if (iJAM6dcNA == 1) {
                XbU7b xbU7b3 = this.zDWsfFRp[0];
                boolean zOZ7qYn = xbU7b3.oZ7qYn();
                XbU7b xbU7bYxejkub = n1vNRFSdRjljd6i.yxejkub();
                if (!xbU7bYxejkub.rjljd6i() && !zOZ7qYn) {
                    xbU7bYxejkub = xbU7bYxejkub.zPJpxWz(xbU7b3.yxejkub());
                }
                XbU7b xbU7bEszJ2B0a = xbU7bYxejkub.eszJ2B0a(fIz14cTt(xbU7b2.yxejkub()));
                XbU7b xbU7bZPJpxWz2 = zOZ7qYn ? xbU7b : xbU7b.zPJpxWz(xbU7b3);
                XbU7b xbU7bYxejkub2 = zOZ7qYn ? xbU7b.yxejkub() : xbU7bZPJpxWz2.zPJpxWz(xbU7b);
                XbU7b xbU7bYdGaB1bU = ydGaB1bU(xbU7b2.zPJpxWz(xbU7bYxejkub2));
                XbU7b xbU7bJAM6dcNA3 = xbU7bEszJ2B0a.yxejkub().jAM6dcNA(m7KrVcu(xbU7bYdGaB1bU));
                XbU7b xbU7bM7KrVcu = m7KrVcu(xbU7bZPJpxWz2);
                XbU7b xbU7bZPJpxWz3 = xbU7bJAM6dcNA3.zPJpxWz(xbU7bM7KrVcu);
                XbU7b xbU7bM7KrVcu2 = m7KrVcu(xbU7bYxejkub2);
                return new N1vNRFSd(n1vNRFSdRjljd6i, xbU7bZPJpxWz3, xbU7bYdGaB1bU.jAM6dcNA(xbU7bJAM6dcNA3).zPJpxWz(xbU7bEszJ2B0a).jAM6dcNA(m7KrVcu(xbU7bM7KrVcu2.yxejkub())), new XbU7b[]{m7KrVcu(zOZ7qYn ? m7KrVcu(xbU7bM7KrVcu2) : xbU7bM7KrVcu.yxejkub()).zPJpxWz(xbU7bZPJpxWz2)});
            }
            if (iJAM6dcNA != 2) {
                if (iJAM6dcNA == 4) {
                    return sVizei(true);
                }
                throw new IllegalStateException("unsupported coordinate system");
            }
            XbU7b xbU7b4 = this.zDWsfFRp[0];
            boolean zOZ7qYn2 = xbU7b4.oZ7qYn();
            XbU7b xbU7bYxejkub3 = xbU7b.yxejkub();
            XbU7b xbU7bYxejkub4 = xbU7bYxejkub3.yxejkub();
            XbU7b xbU7bYxejkub5 = n1vNRFSdRjljd6i.yxejkub();
            XbU7b xbU7bUTIfLNK0 = xbU7bYxejkub5.uTIfLNK0();
            if (xbU7bUTIfLNK0.oyaOvpOs().equals(BigInteger.valueOf(3L))) {
                XbU7b xbU7bYxejkub6 = zOZ7qYn2 ? xbU7b4 : xbU7b4.yxejkub();
                xbU7bJAM6dcNA = fIz14cTt(xbU7b2.eszJ2B0a(xbU7bYxejkub6).zPJpxWz(xbU7b2.jAM6dcNA(xbU7bYxejkub6)));
                xbU7bZPJpxWz = xbU7bYxejkub3.zPJpxWz(xbU7b2);
            } else {
                XbU7b xbU7bFIz14cTt = fIz14cTt(xbU7b2.yxejkub());
                if (zOZ7qYn2) {
                    xbU7bJAM6dcNA = xbU7bFIz14cTt.eszJ2B0a(xbU7bYxejkub5);
                } else if (xbU7bYxejkub5.rjljd6i()) {
                    xbU7bJAM6dcNA = xbU7bFIz14cTt;
                } else {
                    XbU7b xbU7bYxejkub7 = xbU7b4.yxejkub().yxejkub();
                    if (xbU7bUTIfLNK0.eLbhX59K() < xbU7bYxejkub5.eLbhX59K()) {
                        xbU7bJAM6dcNA = xbU7bFIz14cTt.jAM6dcNA(xbU7bYxejkub7.zPJpxWz(xbU7bUTIfLNK0));
                    } else {
                        xbU7bYxejkub5 = xbU7bYxejkub7.zPJpxWz(xbU7bYxejkub5);
                        xbU7bJAM6dcNA = xbU7bFIz14cTt.eszJ2B0a(xbU7bYxejkub5);
                    }
                }
                xbU7bZPJpxWz = xbU7b2.zPJpxWz(xbU7bYxejkub3);
            }
            XbU7b xbU7bYdGaB1bU2 = ydGaB1bU(xbU7bZPJpxWz);
            XbU7b xbU7bJAM6dcNA4 = xbU7bJAM6dcNA.yxejkub().jAM6dcNA(m7KrVcu(xbU7bYdGaB1bU2));
            XbU7b xbU7bJAM6dcNA5 = xbU7bYdGaB1bU2.jAM6dcNA(xbU7bJAM6dcNA4).zPJpxWz(xbU7bJAM6dcNA).jAM6dcNA(sgXstV(xbU7bYxejkub4));
            XbU7b xbU7bM7KrVcu3 = m7KrVcu(xbU7b);
            if (!zOZ7qYn2) {
                xbU7bM7KrVcu3 = xbU7bM7KrVcu3.zPJpxWz(xbU7b4);
            }
            return new N1vNRFSd(n1vNRFSdRjljd6i, xbU7bJAM6dcNA4, xbU7bJAM6dcNA5, new XbU7b[]{xbU7bM7KrVcu3});
        }

        @Override // p638us.HicDZW
        public HicDZW egsKh() {
            if (!n84TFkA9()) {
                XbU7b xbU7b = this.eLbhX59K;
                if (!xbU7b.rjljd6i()) {
                    p638us.N1vNRFSd n1vNRFSdRjljd6i = rjljd6i();
                    int iJAM6dcNA = n1vNRFSdRjljd6i.jAM6dcNA();
                    if (iJAM6dcNA != 0) {
                        return iJAM6dcNA != 4 ? d3penA().eszJ2B0a(this) : sVizei(false).eszJ2B0a(this);
                    }
                    XbU7b xbU7b2 = this.aXYSYCVY;
                    XbU7b xbU7bM7KrVcu = m7KrVcu(xbU7b);
                    XbU7b xbU7bYxejkub = xbU7bM7KrVcu.yxejkub();
                    XbU7b xbU7bEszJ2B0a = fIz14cTt(xbU7b2.yxejkub()).eszJ2B0a(rjljd6i().yxejkub());
                    XbU7b xbU7bJAM6dcNA = fIz14cTt(xbU7b2).zPJpxWz(xbU7bYxejkub).jAM6dcNA(xbU7bEszJ2B0a.yxejkub());
                    if (xbU7bJAM6dcNA.rjljd6i()) {
                        return rjljd6i().bsO5Vo();
                    }
                    XbU7b xbU7bDUI84 = xbU7bJAM6dcNA.zPJpxWz(xbU7bM7KrVcu).dUI84();
                    XbU7b xbU7bZPJpxWz = xbU7bJAM6dcNA.zPJpxWz(xbU7bDUI84).zPJpxWz(xbU7bEszJ2B0a);
                    XbU7b xbU7bJAM6dcNA2 = xbU7bYxejkub.yxejkub().zPJpxWz(xbU7bDUI84).jAM6dcNA(xbU7bZPJpxWz);
                    XbU7b xbU7bEszJ2B0a2 = xbU7bJAM6dcNA2.jAM6dcNA(xbU7bZPJpxWz).zPJpxWz(xbU7bZPJpxWz.eszJ2B0a(xbU7bJAM6dcNA2)).eszJ2B0a(xbU7b2);
                    return new N1vNRFSd(n1vNRFSdRjljd6i, xbU7bEszJ2B0a2, xbU7b2.jAM6dcNA(xbU7bEszJ2B0a2).zPJpxWz(xbU7bJAM6dcNA2).jAM6dcNA(xbU7b));
                }
            }
            return this;
        }

        /*  JADX ERROR: Type inference failed
            jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 5381. Try increasing type updates limit count.
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
            */
        @Override // p638us.HicDZW
        public p638us.HicDZW eszJ2B0a(p638us.HicDZW r19) {
            /*
                Method dump skipped, instruction units count: 538
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: us.HicDZW.N1vNRFSd.eszJ2B0a(us.HicDZW):us.HicDZW");
        }

        @Override // p638us.HicDZW
        public HicDZW f4bPf(HicDZW hicDZW) {
            if (this == hicDZW) {
                return egsKh();
            }
            if (n84TFkA9()) {
                return hicDZW;
            }
            if (hicDZW.n84TFkA9()) {
                return d3penA();
            }
            XbU7b xbU7b = this.eLbhX59K;
            if (xbU7b.rjljd6i()) {
                return hicDZW;
            }
            p638us.N1vNRFSd n1vNRFSdRjljd6i = rjljd6i();
            int iJAM6dcNA = n1vNRFSdRjljd6i.jAM6dcNA();
            if (iJAM6dcNA != 0) {
                return iJAM6dcNA != 4 ? d3penA().eszJ2B0a(hicDZW) : sVizei(false).eszJ2B0a(hicDZW);
            }
            XbU7b xbU7b2 = this.aXYSYCVY;
            XbU7b xbU7b3 = hicDZW.aXYSYCVY;
            XbU7b xbU7b4 = hicDZW.eLbhX59K;
            XbU7b xbU7bJAM6dcNA = xbU7b3.jAM6dcNA(xbU7b2);
            XbU7b xbU7bJAM6dcNA2 = xbU7b4.jAM6dcNA(xbU7b);
            if (xbU7bJAM6dcNA.rjljd6i()) {
                return xbU7bJAM6dcNA2.rjljd6i() ? egsKh() : this;
            }
            XbU7b xbU7bYxejkub = xbU7bJAM6dcNA.yxejkub();
            XbU7b xbU7bJAM6dcNA3 = xbU7bYxejkub.zPJpxWz(m7KrVcu(xbU7b2).eszJ2B0a(xbU7b3)).jAM6dcNA(xbU7bJAM6dcNA2.yxejkub());
            if (xbU7bJAM6dcNA3.rjljd6i()) {
                return n1vNRFSdRjljd6i.bsO5Vo();
            }
            XbU7b xbU7bDUI84 = xbU7bJAM6dcNA3.zPJpxWz(xbU7bJAM6dcNA).dUI84();
            XbU7b xbU7bZPJpxWz = xbU7bJAM6dcNA3.zPJpxWz(xbU7bDUI84).zPJpxWz(xbU7bJAM6dcNA2);
            XbU7b xbU7bJAM6dcNA4 = m7KrVcu(xbU7b).zPJpxWz(xbU7bYxejkub).zPJpxWz(xbU7bJAM6dcNA).zPJpxWz(xbU7bDUI84).jAM6dcNA(xbU7bZPJpxWz);
            XbU7b xbU7bEszJ2B0a = xbU7bJAM6dcNA4.jAM6dcNA(xbU7bZPJpxWz).zPJpxWz(xbU7bZPJpxWz.eszJ2B0a(xbU7bJAM6dcNA4)).eszJ2B0a(xbU7b3);
            return new N1vNRFSd(n1vNRFSdRjljd6i, xbU7bEszJ2B0a, xbU7b2.jAM6dcNA(xbU7bEszJ2B0a).zPJpxWz(xbU7bJAM6dcNA4).jAM6dcNA(xbU7b));
        }

        public XbU7b fIz14cTt(XbU7b xbU7b) {
            return m7KrVcu(xbU7b).eszJ2B0a(xbU7b);
        }

        public XbU7b m7KrVcu(XbU7b xbU7b) {
            return xbU7b.eszJ2B0a(xbU7b);
        }

        @Override // p638us.HicDZW
        public HicDZW mK94T() {
            if (n84TFkA9()) {
                return this;
            }
            p638us.N1vNRFSd n1vNRFSdRjljd6i = rjljd6i();
            return n1vNRFSdRjljd6i.jAM6dcNA() != 0 ? new N1vNRFSd(n1vNRFSdRjljd6i, this.aXYSYCVY, this.eLbhX59K.uTIfLNK0(), this.zDWsfFRp) : new N1vNRFSd(n1vNRFSdRjljd6i, this.aXYSYCVY, this.eLbhX59K.uTIfLNK0());
        }

        public XbU7b myMyVU(XbU7b xbU7b, XbU7b xbU7b2) {
            XbU7b xbU7bYxejkub = rjljd6i().yxejkub();
            if (xbU7bYxejkub.rjljd6i() || xbU7b.oZ7qYn()) {
                return xbU7bYxejkub;
            }
            if (xbU7b2 == null) {
                xbU7b2 = xbU7b.yxejkub();
            }
            XbU7b xbU7bYxejkub2 = xbU7b2.yxejkub();
            XbU7b xbU7bUTIfLNK0 = xbU7bYxejkub.uTIfLNK0();
            return xbU7bUTIfLNK0.eLbhX59K() < xbU7bYxejkub.eLbhX59K() ? xbU7bYxejkub2.zPJpxWz(xbU7bUTIfLNK0).uTIfLNK0() : xbU7bYxejkub2.zPJpxWz(xbU7bYxejkub);
        }

        @Override // p638us.HicDZW
        public XbU7b rtsRj(int i10) {
            return (i10 == 1 && 4 == zPJpxWz()) ? aNB31q() : super.rtsRj(i10);
        }

        public N1vNRFSd sVizei(boolean z10) {
            XbU7b xbU7b = this.aXYSYCVY;
            XbU7b xbU7b2 = this.eLbhX59K;
            XbU7b xbU7b3 = this.zDWsfFRp[0];
            XbU7b xbU7bANB31q = aNB31q();
            XbU7b xbU7bEszJ2B0a = fIz14cTt(xbU7b.yxejkub()).eszJ2B0a(xbU7bANB31q);
            XbU7b xbU7bM7KrVcu = m7KrVcu(xbU7b2);
            XbU7b xbU7bZPJpxWz = xbU7bM7KrVcu.zPJpxWz(xbU7b2);
            XbU7b xbU7bM7KrVcu2 = m7KrVcu(xbU7b.zPJpxWz(xbU7bZPJpxWz));
            XbU7b xbU7bJAM6dcNA = xbU7bEszJ2B0a.yxejkub().jAM6dcNA(m7KrVcu(xbU7bM7KrVcu2));
            XbU7b xbU7bM7KrVcu3 = m7KrVcu(xbU7bZPJpxWz.yxejkub());
            XbU7b xbU7bJAM6dcNA2 = xbU7bEszJ2B0a.zPJpxWz(xbU7bM7KrVcu2.jAM6dcNA(xbU7bJAM6dcNA)).jAM6dcNA(xbU7bM7KrVcu3);
            XbU7b xbU7bM7KrVcu4 = z10 ? m7KrVcu(xbU7bM7KrVcu3.zPJpxWz(xbU7bANB31q)) : null;
            if (!xbU7b3.oZ7qYn()) {
                xbU7bM7KrVcu = xbU7bM7KrVcu.zPJpxWz(xbU7b3);
            }
            return new N1vNRFSd(rjljd6i(), xbU7bJAM6dcNA, xbU7bJAM6dcNA2, new XbU7b[]{xbU7bM7KrVcu, xbU7bM7KrVcu4});
        }

        public XbU7b sgXstV(XbU7b xbU7b) {
            return ydGaB1bU(m7KrVcu(xbU7b));
        }

        public XbU7b ydGaB1bU(XbU7b xbU7b) {
            return m7KrVcu(m7KrVcu(xbU7b));
        }

        @Override // p638us.HicDZW
        public HicDZW zDWsfFRp() {
            return new N1vNRFSd(null, osx7Pl0E(), dUI84());
        }

        public N1vNRFSd(p638us.N1vNRFSd n1vNRFSd, XbU7b xbU7b, XbU7b xbU7b2, XbU7b[] xbU7bArr) {
            super(n1vNRFSd, xbU7b, xbU7b2, xbU7bArr);
        }
    }

    public static abstract class RFQ3AA8 extends HicDZW {
        public RFQ3AA8(p638us.N1vNRFSd n1vNRFSd, XbU7b xbU7b, XbU7b xbU7b2) {
            super(n1vNRFSd, xbU7b, xbU7b2);
        }

        @Override // p638us.HicDZW
        public boolean oZ7qYn() {
            return dUI84().rtsRj();
        }

        @Override // p638us.HicDZW
        public boolean wtGiK9b() {
            XbU7b xbU7b = this.aXYSYCVY;
            XbU7b xbU7b2 = this.eLbhX59K;
            XbU7b xbU7bYxejkub = this.eszJ2B0a.yxejkub();
            XbU7b xbU7bMTWLV = this.eszJ2B0a.mTWLV();
            XbU7b xbU7bYxejkub2 = xbU7b2.yxejkub();
            int iZPJpxWz = zPJpxWz();
            if (iZPJpxWz != 0) {
                if (iZPJpxWz == 1) {
                    XbU7b xbU7b3 = this.zDWsfFRp[0];
                    if (!xbU7b3.oZ7qYn()) {
                        XbU7b xbU7bYxejkub3 = xbU7b3.yxejkub();
                        XbU7b xbU7bZPJpxWz = xbU7b3.zPJpxWz(xbU7bYxejkub3);
                        xbU7bYxejkub2 = xbU7bYxejkub2.zPJpxWz(xbU7b3);
                        xbU7bYxejkub = xbU7bYxejkub.zPJpxWz(xbU7bYxejkub3);
                        xbU7bMTWLV = xbU7bMTWLV.zPJpxWz(xbU7bZPJpxWz);
                    }
                } else {
                    if (iZPJpxWz != 2 && iZPJpxWz != 3 && iZPJpxWz != 4) {
                        throw new IllegalStateException("unsupported coordinate system");
                    }
                    XbU7b xbU7b4 = this.zDWsfFRp[0];
                    if (!xbU7b4.oZ7qYn()) {
                        XbU7b xbU7bYxejkub4 = xbU7b4.yxejkub();
                        XbU7b xbU7bYxejkub5 = xbU7bYxejkub4.yxejkub();
                        XbU7b xbU7bZPJpxWz2 = xbU7bYxejkub4.zPJpxWz(xbU7bYxejkub5);
                        xbU7bYxejkub = xbU7bYxejkub.zPJpxWz(xbU7bYxejkub5);
                        xbU7bMTWLV = xbU7bMTWLV.zPJpxWz(xbU7bZPJpxWz2);
                    }
                }
            }
            return xbU7bYxejkub2.equals(xbU7b.yxejkub().eszJ2B0a(xbU7bYxejkub).zPJpxWz(xbU7b).eszJ2B0a(xbU7bMTWLV));
        }

        @Override // p638us.HicDZW
        public HicDZW z3luKc(HicDZW hicDZW) {
            return hicDZW.n84TFkA9() ? this : eszJ2B0a(hicDZW.mK94T());
        }

        public RFQ3AA8(p638us.N1vNRFSd n1vNRFSd, XbU7b xbU7b, XbU7b xbU7b2, XbU7b[] xbU7bArr) {
            super(n1vNRFSd, xbU7b, xbU7b2, xbU7bArr);
        }
    }

    public HicDZW(p638us.N1vNRFSd n1vNRFSd, XbU7b xbU7b, XbU7b xbU7b2) {
        this(n1vNRFSd, xbU7b, xbU7b2, uTIfLNK0(n1vNRFSd));
    }

    public static XbU7b[] uTIfLNK0(p638us.N1vNRFSd n1vNRFSd) {
        int iJAM6dcNA = n1vNRFSd == null ? 0 : n1vNRFSd.jAM6dcNA();
        if (iJAM6dcNA == 0 || iJAM6dcNA == 5) {
            return osx7Pl0E;
        }
        XbU7b xbU7bUYRSwDm = n1vNRFSd.uYRSwDm(p638us.LNd998w.aXYSYCVY);
        if (iJAM6dcNA != 1 && iJAM6dcNA != 2) {
            if (iJAM6dcNA == 3) {
                return new XbU7b[]{xbU7bUYRSwDm, xbU7bUYRSwDm, xbU7bUYRSwDm};
            }
            if (iJAM6dcNA == 4) {
                return new XbU7b[]{xbU7bUYRSwDm, n1vNRFSd.yxejkub()};
            }
            if (iJAM6dcNA != 6) {
                throw new IllegalArgumentException("unknown coordinate system");
            }
        }
        return new XbU7b[]{xbU7bUYRSwDm};
    }

    public void aXYSYCVY() {
        if (!bsO5Vo()) {
            throw new IllegalStateException("point not in normal form");
        }
    }

    public boolean bsO5Vo() {
        int iZPJpxWz = zPJpxWz();
        return iZPJpxWz == 0 || iZPJpxWz == 5 || n84TFkA9() || this.zDWsfFRp[0].oZ7qYn();
    }

    public boolean c1pvtY() {
        return oyaOvpOs(false, false);
    }

    public HicDZW ceTXybVl(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("'e' cannot be negative");
        }
        HicDZW hicDZWD3penA = this;
        while (true) {
            i10--;
            if (i10 < 0) {
                return hicDZWD3penA;
            }
            hicDZWD3penA = hicDZWD3penA.d3penA();
        }
    }

    public abstract HicDZW d3penA();

    public XbU7b dUI84() {
        aXYSYCVY();
        return jAM6dcNA();
    }

    public HicDZW eImdmIyv(BigInteger bigInteger) {
        return rjljd6i().sMxPLer().eszJ2B0a(this, bigInteger);
    }

    public HicDZW eLbhX59K(XbU7b xbU7b, XbU7b xbU7b2) {
        return rjljd6i().rjljd6i(uYRSwDm().zPJpxWz(xbU7b), yxejkub().zPJpxWz(xbU7b2));
    }

    public HicDZW eTQUrp() {
        int iZPJpxWz;
        if (!n84TFkA9() && (iZPJpxWz = zPJpxWz()) != 0 && iZPJpxWz != 5) {
            XbU7b xbU7bRtsRj = rtsRj(0);
            if (!xbU7bRtsRj.oZ7qYn()) {
                if (this.eszJ2B0a == null) {
                    throw new IllegalStateException("Detached points must be in affine coordinates");
                }
                XbU7b xbU7bGA0EO = this.eszJ2B0a.gA0EO(Gyx10a.zDWsfFRp());
                return nyeBEo(xbU7bRtsRj.zPJpxWz(xbU7bGA0EO).dUI84().zPJpxWz(xbU7bGA0EO));
            }
        }
        return this;
    }

    public HicDZW egsKh() {
        return f4bPf(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof HicDZW) {
            return ivfTYNl((HicDZW) obj);
        }
        return false;
    }

    public abstract HicDZW eszJ2B0a(HicDZW hicDZW);

    public abstract HicDZW f4bPf(HicDZW hicDZW);

    public HicDZW fk0tr(XbU7b xbU7b) {
        return n84TFkA9() ? this : rjljd6i().zPJpxWz(uYRSwDm(), yxejkub().zPJpxWz(xbU7b), mTWLV());
    }

    public HicDZW gA0EO(XbU7b xbU7b) {
        return n84TFkA9() ? this : rjljd6i().zPJpxWz(uYRSwDm().zPJpxWz(xbU7b), yxejkub(), mTWLV());
    }

    public int hashCode() {
        p638us.N1vNRFSd n1vNRFSdRjljd6i = rjljd6i();
        int i10 = n1vNRFSdRjljd6i == null ? 0 : ~n1vNRFSdRjljd6i.hashCode();
        if (n84TFkA9()) {
            return i10;
        }
        HicDZW hicDZWETQUrp = eTQUrp();
        return (i10 ^ (hicDZWETQUrp.rJCQt16().hashCode() * 17)) ^ (hicDZWETQUrp.jAM6dcNA().hashCode() * 257);
    }

    public boolean ivfTYNl(HicDZW hicDZW) {
        HicDZW hicDZWETQUrp;
        if (hicDZW == null) {
            return false;
        }
        p638us.N1vNRFSd n1vNRFSdRjljd6i = rjljd6i();
        p638us.N1vNRFSd n1vNRFSdRjljd6i2 = hicDZW.rjljd6i();
        boolean z10 = n1vNRFSdRjljd6i == null;
        boolean z11 = n1vNRFSdRjljd6i2 == null;
        boolean zN84TFkA9 = n84TFkA9();
        boolean zN84TFkA10 = hicDZW.n84TFkA9();
        if (zN84TFkA9 || zN84TFkA10) {
            return zN84TFkA9 && zN84TFkA10 && (z10 || z11 || n1vNRFSdRjljd6i.uTIfLNK0(n1vNRFSdRjljd6i2));
        }
        if (z10 && z11) {
            hicDZWETQUrp = this;
        } else if (z10) {
            hicDZW = hicDZW.eTQUrp();
            hicDZWETQUrp = this;
        } else if (z11) {
            hicDZWETQUrp = eTQUrp();
        } else {
            if (!n1vNRFSdRjljd6i.uTIfLNK0(n1vNRFSdRjljd6i2)) {
                return false;
            }
            HicDZW[] hicDZWArr = {this, n1vNRFSdRjljd6i.mK94T(hicDZW)};
            n1vNRFSdRjljd6i.nyeBEo(hicDZWArr);
            hicDZWETQUrp = hicDZWArr[0];
            hicDZW = hicDZWArr[1];
        }
        return hicDZWETQUrp.rJCQt16().equals(hicDZW.rJCQt16()) && hicDZWETQUrp.jAM6dcNA().equals(hicDZW.jAM6dcNA());
    }

    public XbU7b jAM6dcNA() {
        return this.eLbhX59K;
    }

    public boolean jdF33N() {
        BigInteger bigIntegerEImdmIyv;
        return p638us.LNd998w.aXYSYCVY.equals(this.eszJ2B0a.rJCQt16()) || (bigIntegerEImdmIyv = this.eszJ2B0a.eImdmIyv()) == null || p638us.RFQ3AA8.rJCQt16(this, bigIntegerEImdmIyv).n84TFkA9();
    }

    public abstract HicDZW mK94T();

    public final XbU7b[] mTWLV() {
        return this.zDWsfFRp;
    }

    public boolean n84TFkA9() {
        if (this.aXYSYCVY == null || this.eLbhX59K == null) {
            return true;
        }
        XbU7b[] xbU7bArr = this.zDWsfFRp;
        return xbU7bArr.length > 0 && xbU7bArr[0].rjljd6i();
    }

    public HicDZW nyeBEo(XbU7b xbU7b) {
        int iZPJpxWz = zPJpxWz();
        if (iZPJpxWz != 1) {
            if (iZPJpxWz == 2 || iZPJpxWz == 3 || iZPJpxWz == 4) {
                XbU7b xbU7bYxejkub = xbU7b.yxejkub();
                return eLbhX59K(xbU7bYxejkub, xbU7bYxejkub.zPJpxWz(xbU7b));
            }
            if (iZPJpxWz != 6) {
                throw new IllegalStateException("not a projective coordinate system");
            }
        }
        return eLbhX59K(xbU7b, xbU7b);
    }

    public abstract boolean oZ7qYn();

    public XbU7b osx7Pl0E() {
        aXYSYCVY();
        return rJCQt16();
    }

    public boolean oyaOvpOs(boolean z10, boolean z11) {
        if (n84TFkA9()) {
            return true;
        }
        return !((JmXmcSi) rjljd6i().jdF33N(this, "bc_validity", new MY3jR(z10, z11))).aXYSYCVY();
    }

    public byte[] q1ORKN(boolean z10) {
        if (n84TFkA9()) {
            return new byte[1];
        }
        HicDZW hicDZWETQUrp = eTQUrp();
        byte[] bArrIvfTYNl = hicDZWETQUrp.rJCQt16().ivfTYNl();
        if (z10) {
            byte[] bArr = new byte[bArrIvfTYNl.length + 1];
            bArr[0] = (byte) (hicDZWETQUrp.oZ7qYn() ? 3 : 2);
            System.arraycopy(bArrIvfTYNl, 0, bArr, 1, bArrIvfTYNl.length);
            return bArr;
        }
        byte[] bArrIvfTYNl2 = hicDZWETQUrp.jAM6dcNA().ivfTYNl();
        byte[] bArr2 = new byte[bArrIvfTYNl.length + bArrIvfTYNl2.length + 1];
        bArr2[0] = 4;
        System.arraycopy(bArrIvfTYNl, 0, bArr2, 1, bArrIvfTYNl.length);
        System.arraycopy(bArrIvfTYNl2, 0, bArr2, bArrIvfTYNl.length + 1, bArrIvfTYNl2.length);
        return bArr2;
    }

    public final HicDZW qLLw0g() {
        return eTQUrp().zDWsfFRp();
    }

    public XbU7b rJCQt16() {
        return this.aXYSYCVY;
    }

    public p638us.N1vNRFSd rjljd6i() {
        return this.eszJ2B0a;
    }

    public XbU7b rtsRj(int i10) {
        if (i10 < 0) {
            return null;
        }
        XbU7b[] xbU7bArr = this.zDWsfFRp;
        if (i10 >= xbU7bArr.length) {
            return null;
        }
        return xbU7bArr[i10];
    }

    public boolean sMxPLer() {
        return oyaOvpOs(false, true);
    }

    public String toString() {
        if (n84TFkA9()) {
            return "INF";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append('(');
        stringBuffer.append(uYRSwDm());
        stringBuffer.append(',');
        stringBuffer.append(yxejkub());
        for (int i10 = 0; i10 < this.zDWsfFRp.length; i10++) {
            stringBuffer.append(',');
            stringBuffer.append(this.zDWsfFRp[i10]);
        }
        stringBuffer.append(')');
        return stringBuffer.toString();
    }

    public final XbU7b uYRSwDm() {
        return this.aXYSYCVY;
    }

    public abstract boolean wtGiK9b();

    public final XbU7b yxejkub() {
        return this.eLbhX59K;
    }

    public abstract HicDZW z3luKc(HicDZW hicDZW);

    public abstract HicDZW zDWsfFRp();

    public int zPJpxWz() {
        p638us.N1vNRFSd n1vNRFSd = this.eszJ2B0a;
        if (n1vNRFSd == null) {
            return 0;
        }
        return n1vNRFSd.jAM6dcNA();
    }

    public HicDZW(p638us.N1vNRFSd n1vNRFSd, XbU7b xbU7b, XbU7b xbU7b2, XbU7b[] xbU7bArr) {
        this.ivfTYNl = null;
        this.eszJ2B0a = n1vNRFSd;
        this.aXYSYCVY = xbU7b;
        this.eLbhX59K = xbU7b2;
        this.zDWsfFRp = xbU7bArr;
    }
}
