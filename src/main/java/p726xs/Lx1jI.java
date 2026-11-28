package p726xs;

import java.math.BigInteger;
import java.security.SecureRandom;
import p638us.HicDZW;
import p638us.LNd998w;
import p638us.N1vNRFSd;
import p638us.W7Cnq5;
import p638us.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class Lx1jI extends N1vNRFSd.RFQ3AA8 {
    public SFMiYa rjljd6i;
    public static final BigInteger zPJpxWz = VVpVRy.oZ7qYn;
    public static final XbU7b[] qLLw0g = {new VVpVRy(LNd998w.aXYSYCVY)};

    public class MY3jR extends p638us.MY3jR {
        public final /* synthetic */ int[] aXYSYCVY;
        public final /* synthetic */ int eszJ2B0a;

        public MY3jR(int i10, int[] iArr) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = iArr;
        }

        private HicDZW zDWsfFRp(int[] iArr, int[] iArr2) {
            return Lx1jI.this.zPJpxWz(new VVpVRy(iArr), new VVpVRy(iArr2), Lx1jI.qLLw0g);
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

    public Lx1jI() {
        super(zPJpxWz);
        this.rjljd6i = new SFMiYa(this, null, null);
        this.aXYSYCVY = uYRSwDm(new BigInteger(1, xt.XbU7b.aXYSYCVY("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFAC70")));
        this.eLbhX59K = uYRSwDm(new BigInteger(1, xt.XbU7b.aXYSYCVY("B4E134D3FB59EB8BAB57274904664D5AF50388BA")));
        this.zDWsfFRp = new BigInteger(1, xt.XbU7b.aXYSYCVY("0100000000000000000000351EE786A818F3A1A16B"));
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
        Bv3FS.zPJpxWz(secureRandom, iArrZDWsfFRp);
        return new VVpVRy(iArrZDWsfFRp);
    }

    @Override // p638us.N1vNRFSd
    public int n84TFkA9() {
        return zPJpxWz.bitLength();
    }

    @Override // p638us.N1vNRFSd
    public W7Cnq5 osx7Pl0E(HicDZW[] hicDZWArr, int i10, int i11) {
        int[] iArr = new int[i11 * 10];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            HicDZW hicDZW = hicDZWArr[i10 + i13];
            Cs.N1vNRFSd.eLbhX59K(((VVpVRy) hicDZW.uYRSwDm()).dUI84, 0, iArr, i12);
            Cs.N1vNRFSd.eLbhX59K(((VVpVRy) hicDZW.yxejkub()).dUI84, 0, iArr, i12 + 5);
            i12 += 10;
        }
        return new MY3jR(i11, iArr);
    }

    @Override // p638us.N1vNRFSd
    public HicDZW rjljd6i(XbU7b xbU7b, XbU7b xbU7b2) {
        return new SFMiYa(this, xbU7b, xbU7b2);
    }

    @Override // p638us.N1vNRFSd
    public XbU7b uYRSwDm(BigInteger bigInteger) {
        return new VVpVRy(bigInteger);
    }

    @Override // p638us.N1vNRFSd
    public N1vNRFSd zDWsfFRp() {
        return new Lx1jI();
    }

    @Override // p638us.N1vNRFSd
    public HicDZW zPJpxWz(XbU7b xbU7b, XbU7b xbU7b2, XbU7b[] xbU7bArr) {
        return new SFMiYa(this, xbU7b, xbU7b2, xbU7bArr);
    }
}
