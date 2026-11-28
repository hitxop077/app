package p726xs;

import Cs.W7Cnq5;
import java.math.BigInteger;
import java.security.SecureRandom;
import p638us.HicDZW;
import p638us.LNd998w;
import p638us.N1vNRFSd;
import p638us.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class XR9Xco extends N1vNRFSd.RFQ3AA8 {
    public RkdvoZ rjljd6i;
    public static final BigInteger zPJpxWz = LksRT6.oZ7qYn;
    public static final XbU7b[] qLLw0g = {new LksRT6(LNd998w.aXYSYCVY)};

    public class MY3jR extends p638us.MY3jR {
        public final /* synthetic */ int[] aXYSYCVY;
        public final /* synthetic */ int eszJ2B0a;

        public MY3jR(int i10, int[] iArr) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = iArr;
        }

        private HicDZW zDWsfFRp(int[] iArr, int[] iArr2) {
            return XR9Xco.this.zPJpxWz(new LksRT6(iArr), new LksRT6(iArr2), XR9Xco.qLLw0g);
        }

        @Override // p638us.W7Cnq5
        public int aXYSYCVY() {
            return this.eszJ2B0a;
        }

        @Override // p638us.W7Cnq5
        public HicDZW eLbhX59K(int i10) {
            int[] iArrDUI84 = W7Cnq5.dUI84();
            int[] iArrDUI85 = W7Cnq5.dUI84();
            int i11 = 0;
            for (int i12 = 0; i12 < this.eszJ2B0a; i12++) {
                int i13 = ((i12 ^ i10) - 1) >> 31;
                for (int i14 = 0; i14 < 7; i14++) {
                    int i15 = iArrDUI84[i14];
                    int[] iArr = this.aXYSYCVY;
                    iArrDUI84[i14] = i15 ^ (iArr[i11 + i14] & i13);
                    iArrDUI85[i14] = iArrDUI85[i14] ^ (iArr[(i11 + 7) + i14] & i13);
                }
                i11 += 14;
            }
            return zDWsfFRp(iArrDUI84, iArrDUI85);
        }

        @Override // p638us.W7Cnq5
        public HicDZW eszJ2B0a(int i10) {
            int[] iArrDUI84 = W7Cnq5.dUI84();
            int[] iArrDUI85 = W7Cnq5.dUI84();
            int i11 = 0;
            for (int i12 = 0; i12 < this.eszJ2B0a; i12++) {
                int i13 = ((i12 ^ i10) - 1) >> 31;
                for (int i14 = 0; i14 < 7; i14++) {
                    int i15 = iArrDUI84[i14];
                    int[] iArr = this.aXYSYCVY;
                    iArrDUI84[i14] = i15 ^ (iArr[i11 + i14] & i13);
                    iArrDUI85[i14] = iArrDUI85[i14] ^ (iArr[(i11 + 7) + i14] & i13);
                }
                i11 += 14;
            }
            return zDWsfFRp(iArrDUI84, iArrDUI85);
        }
    }

    public XR9Xco() {
        super(zPJpxWz);
        this.rjljd6i = new RkdvoZ(this, null, null);
        this.aXYSYCVY = uYRSwDm(LNd998w.eszJ2B0a);
        this.eLbhX59K = uYRSwDm(BigInteger.valueOf(5L));
        this.zDWsfFRp = new BigInteger(1, xt.XbU7b.aXYSYCVY("010000000000000000000000000001DCE8D2EC6184CAF0A971769FB1F7"));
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
        int[] iArrDUI84 = W7Cnq5.dUI84();
        H8UuVVi.zPJpxWz(secureRandom, iArrDUI84);
        return new LksRT6(iArrDUI84);
    }

    @Override // p638us.N1vNRFSd
    public int n84TFkA9() {
        return zPJpxWz.bitLength();
    }

    @Override // p638us.N1vNRFSd
    public p638us.W7Cnq5 osx7Pl0E(HicDZW[] hicDZWArr, int i10, int i11) {
        int[] iArr = new int[i11 * 14];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            HicDZW hicDZW = hicDZWArr[i10 + i13];
            W7Cnq5.ivfTYNl(((LksRT6) hicDZW.uYRSwDm()).dUI84, 0, iArr, i12);
            W7Cnq5.ivfTYNl(((LksRT6) hicDZW.yxejkub()).dUI84, 0, iArr, i12 + 7);
            i12 += 14;
        }
        return new MY3jR(i11, iArr);
    }

    @Override // p638us.N1vNRFSd
    public HicDZW rjljd6i(XbU7b xbU7b, XbU7b xbU7b2) {
        return new RkdvoZ(this, xbU7b, xbU7b2);
    }

    @Override // p638us.N1vNRFSd
    public XbU7b uYRSwDm(BigInteger bigInteger) {
        return new LksRT6(bigInteger);
    }

    @Override // p638us.N1vNRFSd
    public N1vNRFSd zDWsfFRp() {
        return new XR9Xco();
    }

    @Override // p638us.N1vNRFSd
    public HicDZW zPJpxWz(XbU7b xbU7b, XbU7b xbU7b2, XbU7b[] xbU7bArr) {
        return new RkdvoZ(this, xbU7b, xbU7b2, xbU7bArr);
    }
}
