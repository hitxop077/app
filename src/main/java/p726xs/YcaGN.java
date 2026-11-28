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
public class YcaGN extends N1vNRFSd.RFQ3AA8 {
    public FsJiNjAN rjljd6i;
    public static final BigInteger zPJpxWz = BgOcqi.oZ7qYn;
    public static final XbU7b[] qLLw0g = {new BgOcqi(LNd998w.aXYSYCVY)};

    public class MY3jR extends p638us.MY3jR {
        public final /* synthetic */ int[] aXYSYCVY;
        public final /* synthetic */ int eszJ2B0a;

        public MY3jR(int i10, int[] iArr) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = iArr;
        }

        private HicDZW zDWsfFRp(int[] iArr, int[] iArr2) {
            return YcaGN.this.zPJpxWz(new BgOcqi(iArr), new BgOcqi(iArr2), YcaGN.qLLw0g);
        }

        @Override // p638us.W7Cnq5
        public int aXYSYCVY() {
            return this.eszJ2B0a;
        }

        @Override // p638us.W7Cnq5
        public HicDZW eLbhX59K(int i10) {
            int[] iArrQ1ORKN = SFMiYa.q1ORKN(17);
            int[] iArrQ1ORKN2 = SFMiYa.q1ORKN(17);
            int i11 = i10 * 34;
            for (int i12 = 0; i12 < 17; i12++) {
                int i13 = iArrQ1ORKN[i12];
                int[] iArr = this.aXYSYCVY;
                iArrQ1ORKN[i12] = i13 ^ iArr[i11 + i12];
                iArrQ1ORKN2[i12] = iArrQ1ORKN2[i12] ^ iArr[(i11 + 17) + i12];
            }
            return zDWsfFRp(iArrQ1ORKN, iArrQ1ORKN2);
        }

        @Override // p638us.W7Cnq5
        public HicDZW eszJ2B0a(int i10) {
            int[] iArrQ1ORKN = SFMiYa.q1ORKN(17);
            int[] iArrQ1ORKN2 = SFMiYa.q1ORKN(17);
            int i11 = 0;
            for (int i12 = 0; i12 < this.eszJ2B0a; i12++) {
                int i13 = ((i12 ^ i10) - 1) >> 31;
                for (int i14 = 0; i14 < 17; i14++) {
                    int i15 = iArrQ1ORKN[i14];
                    int[] iArr = this.aXYSYCVY;
                    iArrQ1ORKN[i14] = i15 ^ (iArr[i11 + i14] & i13);
                    iArrQ1ORKN2[i14] = iArrQ1ORKN2[i14] ^ (iArr[(i11 + 17) + i14] & i13);
                }
                i11 += 34;
            }
            return zDWsfFRp(iArrQ1ORKN, iArrQ1ORKN2);
        }
    }

    public YcaGN() {
        super(zPJpxWz);
        this.rjljd6i = new FsJiNjAN(this, null, null);
        this.aXYSYCVY = uYRSwDm(new BigInteger(1, xt.XbU7b.aXYSYCVY("01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFC")));
        this.eLbhX59K = uYRSwDm(new BigInteger(1, xt.XbU7b.aXYSYCVY("0051953EB9618E1C9A1F929A21A0B68540EEA2DA725B99B315F3B8B489918EF109E156193951EC7E937B1652C0BD3BB1BF073573DF883D2C34F1EF451FD46B503F00")));
        this.zDWsfFRp = new BigInteger(1, xt.XbU7b.aXYSYCVY("01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFA51868783BF2F966B7FCC0148F709A5D03BB5C9B8899C47AEBB6FB71E91386409"));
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
        int[] iArrQ1ORKN = SFMiYa.q1ORKN(17);
        CWlPQz9u.q1ORKN(secureRandom, iArrQ1ORKN);
        return new BgOcqi(iArrQ1ORKN);
    }

    @Override // p638us.N1vNRFSd
    public int n84TFkA9() {
        return zPJpxWz.bitLength();
    }

    @Override // p638us.N1vNRFSd
    public W7Cnq5 osx7Pl0E(HicDZW[] hicDZWArr, int i10, int i11) {
        int[] iArr = new int[i11 * 34];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            HicDZW hicDZW = hicDZWArr[i10 + i13];
            SFMiYa.qLLw0g(17, ((BgOcqi) hicDZW.uYRSwDm()).dUI84, 0, iArr, i12);
            SFMiYa.qLLw0g(17, ((BgOcqi) hicDZW.yxejkub()).dUI84, 0, iArr, i12 + 17);
            i12 += 34;
        }
        return new MY3jR(i11, iArr);
    }

    @Override // p638us.N1vNRFSd
    public HicDZW rjljd6i(XbU7b xbU7b, XbU7b xbU7b2) {
        return new FsJiNjAN(this, xbU7b, xbU7b2);
    }

    @Override // p638us.N1vNRFSd
    public XbU7b uYRSwDm(BigInteger bigInteger) {
        return new BgOcqi(bigInteger);
    }

    @Override // p638us.N1vNRFSd
    public N1vNRFSd zDWsfFRp() {
        return new YcaGN();
    }

    @Override // p638us.N1vNRFSd
    public HicDZW zPJpxWz(XbU7b xbU7b, XbU7b xbU7b2, XbU7b[] xbU7bArr) {
        return new FsJiNjAN(this, xbU7b, xbU7b2, xbU7bArr);
    }
}
