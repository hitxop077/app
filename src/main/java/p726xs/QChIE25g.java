package p726xs;

import Cs.SFMiYa;
import java.math.BigInteger;
import java.security.SecureRandom;
import p638us.HicDZW;
import p638us.LNd998w;
import p638us.N1vNRFSd;
import p638us.W7Cnq5;
import p638us.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class QChIE25g extends N1vNRFSd.RFQ3AA8 {
    public QLaNltKD rjljd6i;
    public static final BigInteger zPJpxWz = O0DWnU.oZ7qYn;
    public static final XbU7b[] qLLw0g = {new O0DWnU(LNd998w.aXYSYCVY)};

    public class MY3jR extends p638us.MY3jR {
        public final /* synthetic */ int[] aXYSYCVY;
        public final /* synthetic */ int eszJ2B0a;

        public MY3jR(int i10, int[] iArr) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = iArr;
        }

        private HicDZW zDWsfFRp(int[] iArr, int[] iArr2) {
            return QChIE25g.this.zPJpxWz(new O0DWnU(iArr), new O0DWnU(iArr2), QChIE25g.qLLw0g);
        }

        @Override // p638us.W7Cnq5
        public int aXYSYCVY() {
            return this.eszJ2B0a;
        }

        @Override // p638us.W7Cnq5
        public HicDZW eLbhX59K(int i10) {
            int[] iArrQ1ORKN = SFMiYa.q1ORKN(12);
            int[] iArrQ1ORKN2 = SFMiYa.q1ORKN(12);
            int i11 = i10 * 24;
            for (int i12 = 0; i12 < 12; i12++) {
                int[] iArr = this.aXYSYCVY;
                iArrQ1ORKN[i12] = iArr[i11 + i12];
                iArrQ1ORKN2[i12] = iArr[i11 + 12 + i12];
            }
            return zDWsfFRp(iArrQ1ORKN, iArrQ1ORKN2);
        }

        @Override // p638us.W7Cnq5
        public HicDZW eszJ2B0a(int i10) {
            int[] iArrQ1ORKN = SFMiYa.q1ORKN(12);
            int[] iArrQ1ORKN2 = SFMiYa.q1ORKN(12);
            int i11 = 0;
            for (int i12 = 0; i12 < this.eszJ2B0a; i12++) {
                int i13 = ((i12 ^ i10) - 1) >> 31;
                for (int i14 = 0; i14 < 12; i14++) {
                    int i15 = iArrQ1ORKN[i14];
                    int[] iArr = this.aXYSYCVY;
                    iArrQ1ORKN[i14] = i15 ^ (iArr[i11 + i14] & i13);
                    iArrQ1ORKN2[i14] = iArrQ1ORKN2[i14] ^ (iArr[(i11 + 12) + i14] & i13);
                }
                i11 += 24;
            }
            return zDWsfFRp(iArrQ1ORKN, iArrQ1ORKN2);
        }
    }

    public QChIE25g() {
        super(zPJpxWz);
        this.rjljd6i = new QLaNltKD(this, null, null);
        this.aXYSYCVY = uYRSwDm(new BigInteger(1, xt.XbU7b.aXYSYCVY("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFF0000000000000000FFFFFFFC")));
        this.eLbhX59K = uYRSwDm(new BigInteger(1, xt.XbU7b.aXYSYCVY("B3312FA7E23EE7E4988E056BE3F82D19181D9C6EFE8141120314088F5013875AC656398D8A2ED19D2A85C8EDD3EC2AEF")));
        this.zDWsfFRp = new BigInteger(1, xt.XbU7b.aXYSYCVY("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFC7634D81F4372DDF581A0DB248B0A77AECEC196ACCC52973"));
        this.ivfTYNl = BigInteger.valueOf(1L);
        this.osx7Pl0E = 2;
    }

    @Override // p638us.N1vNRFSd
    public HicDZW bsO5Vo() {
        return this.rjljd6i;
    }

    @Override // p638us.N1vNRFSd
    public boolean fk0tr(int i10) {
        return i10 == 2;
    }

    @Override // us.N1vNRFSd.RFQ3AA8, p638us.N1vNRFSd
    public XbU7b gA0EO(SecureRandom secureRandom) {
        int[] iArrQ1ORKN = SFMiYa.q1ORKN(12);
        UvR31Td.q1ORKN(secureRandom, iArrQ1ORKN);
        return new O0DWnU(iArrQ1ORKN);
    }

    @Override // p638us.N1vNRFSd
    public int n84TFkA9() {
        return zPJpxWz.bitLength();
    }

    @Override // p638us.N1vNRFSd
    public W7Cnq5 osx7Pl0E(HicDZW[] hicDZWArr, int i10, int i11) {
        int[] iArr = new int[i11 * 24];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            HicDZW hicDZW = hicDZWArr[i10 + i13];
            SFMiYa.qLLw0g(12, ((O0DWnU) hicDZW.uYRSwDm()).dUI84, 0, iArr, i12);
            SFMiYa.qLLw0g(12, ((O0DWnU) hicDZW.yxejkub()).dUI84, 0, iArr, i12 + 12);
            i12 += 24;
        }
        return new MY3jR(i11, iArr);
    }

    @Override // p638us.N1vNRFSd
    public HicDZW rjljd6i(XbU7b xbU7b, XbU7b xbU7b2) {
        return new QLaNltKD(this, xbU7b, xbU7b2);
    }

    @Override // p638us.N1vNRFSd
    public XbU7b uYRSwDm(BigInteger bigInteger) {
        return new O0DWnU(bigInteger);
    }

    @Override // p638us.N1vNRFSd
    public N1vNRFSd zDWsfFRp() {
        return new QChIE25g();
    }

    @Override // p638us.N1vNRFSd
    public HicDZW zPJpxWz(XbU7b xbU7b, XbU7b xbU7b2, XbU7b[] xbU7bArr) {
        return new QLaNltKD(this, xbU7b, xbU7b2, xbU7bArr);
    }
}
