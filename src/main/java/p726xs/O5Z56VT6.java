package p726xs;

import java.math.BigInteger;
import java.security.SecureRandom;
import p638us.HicDZW;
import p638us.LNd998w;
import p638us.N1vNRFSd;
import p638us.W7Cnq5;
import p638us.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class O5Z56VT6 extends N1vNRFSd.RFQ3AA8 {
    public Jg4Z0Io9 rjljd6i;
    public static final BigInteger zPJpxWz = JmXmcSi.oZ7qYn;
    public static final XbU7b[] qLLw0g = {new JmXmcSi(LNd998w.aXYSYCVY)};

    public class MY3jR extends p638us.MY3jR {
        public final /* synthetic */ int[] aXYSYCVY;
        public final /* synthetic */ int eszJ2B0a;

        public MY3jR(int i10, int[] iArr) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = iArr;
        }

        private HicDZW zDWsfFRp(int[] iArr, int[] iArr2) {
            return O5Z56VT6.this.zPJpxWz(new JmXmcSi(iArr), new JmXmcSi(iArr2), O5Z56VT6.qLLw0g);
        }

        @Override // p638us.W7Cnq5
        public int aXYSYCVY() {
            return this.eszJ2B0a;
        }

        @Override // p638us.W7Cnq5
        public HicDZW eLbhX59K(int i10) {
            int[] iArrOZ7qYn = Cs.XbU7b.oZ7qYn();
            int[] iArrOZ7qYn2 = Cs.XbU7b.oZ7qYn();
            int i11 = i10 * 12;
            for (int i12 = 0; i12 < 6; i12++) {
                int[] iArr = this.aXYSYCVY;
                iArrOZ7qYn[i12] = iArr[i11 + i12];
                iArrOZ7qYn2[i12] = iArr[6 + i11 + i12];
            }
            return zDWsfFRp(iArrOZ7qYn, iArrOZ7qYn2);
        }

        @Override // p638us.W7Cnq5
        public HicDZW eszJ2B0a(int i10) {
            int[] iArrOZ7qYn = Cs.XbU7b.oZ7qYn();
            int[] iArrOZ7qYn2 = Cs.XbU7b.oZ7qYn();
            int i11 = 0;
            for (int i12 = 0; i12 < this.eszJ2B0a; i12++) {
                int i13 = ((i12 ^ i10) - 1) >> 31;
                for (int i14 = 0; i14 < 6; i14++) {
                    int i15 = iArrOZ7qYn[i14];
                    int[] iArr = this.aXYSYCVY;
                    iArrOZ7qYn[i14] = i15 ^ (iArr[i11 + i14] & i13);
                    iArrOZ7qYn2[i14] = iArrOZ7qYn2[i14] ^ (iArr[(i11 + 6) + i14] & i13);
                }
                i11 += 12;
            }
            return zDWsfFRp(iArrOZ7qYn, iArrOZ7qYn2);
        }
    }

    public O5Z56VT6() {
        super(zPJpxWz);
        this.rjljd6i = new Jg4Z0Io9(this, null, null);
        this.aXYSYCVY = uYRSwDm(new BigInteger(1, xt.XbU7b.aXYSYCVY("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFC")));
        this.eLbhX59K = uYRSwDm(new BigInteger(1, xt.XbU7b.aXYSYCVY("64210519E59C80E70FA7E9AB72243049FEB8DEECC146B9B1")));
        this.zDWsfFRp = new BigInteger(1, xt.XbU7b.aXYSYCVY("FFFFFFFFFFFFFFFFFFFFFFFF99DEF836146BC9B1B4D22831"));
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
        int[] iArrOZ7qYn = Cs.XbU7b.oZ7qYn();
        AXWzg4r.qLLw0g(secureRandom, iArrOZ7qYn);
        return new JmXmcSi(iArrOZ7qYn);
    }

    @Override // p638us.N1vNRFSd
    public int n84TFkA9() {
        return zPJpxWz.bitLength();
    }

    @Override // p638us.N1vNRFSd
    public W7Cnq5 osx7Pl0E(HicDZW[] hicDZWArr, int i10, int i11) {
        int[] iArr = new int[i11 * 12];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            HicDZW hicDZW = hicDZWArr[i10 + i13];
            Cs.XbU7b.ivfTYNl(((JmXmcSi) hicDZW.uYRSwDm()).dUI84, 0, iArr, i12);
            Cs.XbU7b.ivfTYNl(((JmXmcSi) hicDZW.yxejkub()).dUI84, 0, iArr, i12 + 6);
            i12 += 12;
        }
        return new MY3jR(i11, iArr);
    }

    @Override // p638us.N1vNRFSd
    public HicDZW rjljd6i(XbU7b xbU7b, XbU7b xbU7b2) {
        return new Jg4Z0Io9(this, xbU7b, xbU7b2);
    }

    @Override // p638us.N1vNRFSd
    public XbU7b uYRSwDm(BigInteger bigInteger) {
        return new JmXmcSi(bigInteger);
    }

    @Override // p638us.N1vNRFSd
    public N1vNRFSd zDWsfFRp() {
        return new O5Z56VT6();
    }

    @Override // p638us.N1vNRFSd
    public HicDZW zPJpxWz(XbU7b xbU7b, XbU7b xbU7b2, XbU7b[] xbU7bArr) {
        return new Jg4Z0Io9(this, xbU7b, xbU7b2, xbU7bArr);
    }
}
