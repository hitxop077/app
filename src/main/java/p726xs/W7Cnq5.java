package p726xs;

import java.math.BigInteger;
import java.security.SecureRandom;
import p638us.HicDZW;
import p638us.LNd998w;
import p638us.N1vNRFSd;
import p638us.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class W7Cnq5 extends N1vNRFSd.RFQ3AA8 {
    public JQAVH rjljd6i;
    public static final BigInteger zPJpxWz = HicDZW.oZ7qYn;
    public static final XbU7b[] qLLw0g = {new HicDZW(LNd998w.aXYSYCVY)};

    public class MY3jR extends p638us.MY3jR {
        public final /* synthetic */ int[] aXYSYCVY;
        public final /* synthetic */ int eszJ2B0a;

        public MY3jR(int i10, int[] iArr) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = iArr;
        }

        private HicDZW zDWsfFRp(int[] iArr, int[] iArr2) {
            return W7Cnq5.this.zPJpxWz(new HicDZW(iArr), new HicDZW(iArr2), W7Cnq5.qLLw0g);
        }

        @Override // p638us.W7Cnq5
        public int aXYSYCVY() {
            return this.eszJ2B0a;
        }

        @Override // p638us.W7Cnq5
        public HicDZW eLbhX59K(int i10) {
            int[] iArrZDWsfFRp = Cs.N1vNRFSd.zDWsfFRp();
            int[] iArrZDWsfFRp2 = Cs.N1vNRFSd.zDWsfFRp();
            int i11 = i10 * 10;
            for (int i12 = 0; i12 < 5; i12++) {
                int[] iArr = this.aXYSYCVY;
                iArrZDWsfFRp[i12] = iArr[i11 + i12];
                iArrZDWsfFRp2[i12] = iArr[5 + i11 + i12];
            }
            return zDWsfFRp(iArrZDWsfFRp, iArrZDWsfFRp2);
        }

        @Override // p638us.W7Cnq5
        public HicDZW eszJ2B0a(int i10) {
            int[] iArrZDWsfFRp = Cs.N1vNRFSd.zDWsfFRp();
            int[] iArrZDWsfFRp2 = Cs.N1vNRFSd.zDWsfFRp();
            int i11 = 0;
            for (int i12 = 0; i12 < this.eszJ2B0a; i12++) {
                int i13 = ((i12 ^ i10) - 1) >> 31;
                for (int i14 = 0; i14 < 5; i14++) {
                    int i15 = iArrZDWsfFRp[i14];
                    int[] iArr = this.aXYSYCVY;
                    iArrZDWsfFRp[i14] = i15 ^ (iArr[i11 + i14] & i13);
                    iArrZDWsfFRp2[i14] = iArrZDWsfFRp2[i14] ^ (iArr[(i11 + 5) + i14] & i13);
                }
                i11 += 10;
            }
            return zDWsfFRp(iArrZDWsfFRp, iArrZDWsfFRp2);
        }
    }

    public W7Cnq5() {
        super(zPJpxWz);
        this.rjljd6i = new JQAVH(this, null, null);
        this.aXYSYCVY = uYRSwDm(new BigInteger(1, xt.XbU7b.aXYSYCVY("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF7FFFFFFC")));
        this.eLbhX59K = uYRSwDm(new BigInteger(1, xt.XbU7b.aXYSYCVY("1C97BEFC54BD7A8B65ACF89F81D4D4ADC565FA45")));
        this.zDWsfFRp = new BigInteger(1, xt.XbU7b.aXYSYCVY("0100000000000000000001F4C8F927AED3CA752257"));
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
        int[] iArrZDWsfFRp = Cs.N1vNRFSd.zDWsfFRp();
        GU39Hcg.zPJpxWz(secureRandom, iArrZDWsfFRp);
        return new HicDZW(iArrZDWsfFRp);
    }

    @Override // p638us.N1vNRFSd
    public int n84TFkA9() {
        return zPJpxWz.bitLength();
    }

    @Override // p638us.N1vNRFSd
    public p638us.W7Cnq5 osx7Pl0E(HicDZW[] hicDZWArr, int i10, int i11) {
        int[] iArr = new int[i11 * 10];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            HicDZW hicDZW = hicDZWArr[i10 + i13];
            Cs.N1vNRFSd.eLbhX59K(((HicDZW) hicDZW.uYRSwDm()).dUI84, 0, iArr, i12);
            Cs.N1vNRFSd.eLbhX59K(((HicDZW) hicDZW.yxejkub()).dUI84, 0, iArr, i12 + 5);
            i12 += 10;
        }
        return new MY3jR(i11, iArr);
    }

    @Override // p638us.N1vNRFSd
    public HicDZW rjljd6i(XbU7b xbU7b, XbU7b xbU7b2) {
        return new JQAVH(this, xbU7b, xbU7b2);
    }

    @Override // p638us.N1vNRFSd
    public XbU7b uYRSwDm(BigInteger bigInteger) {
        return new HicDZW(bigInteger);
    }

    @Override // p638us.N1vNRFSd
    public N1vNRFSd zDWsfFRp() {
        return new W7Cnq5();
    }

    @Override // p638us.N1vNRFSd
    public HicDZW zPJpxWz(XbU7b xbU7b, XbU7b xbU7b2, XbU7b[] xbU7bArr) {
        return new JQAVH(this, xbU7b, xbU7b2, xbU7bArr);
    }
}
