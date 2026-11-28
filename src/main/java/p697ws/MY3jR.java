package p697ws;

import Cs.GU39Hcg;
import java.math.BigInteger;
import java.security.SecureRandom;
import p638us.HicDZW;
import p638us.LNd998w;
import p638us.N1vNRFSd;
import p638us.W7Cnq5;
import p638us.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR extends N1vNRFSd.RFQ3AA8 {
    public LNd998w rjljd6i;
    public static final BigInteger zPJpxWz = RFQ3AA8.oZ7qYn;
    public static final XbU7b[] qLLw0g = {new RFQ3AA8(LNd998w.aXYSYCVY)};

    /* JADX INFO: renamed from: ws.MY3jR$MY3jR, reason: collision with other inner class name */
    public class C2323MY3jR extends p638us.MY3jR {
        public final /* synthetic */ int[] aXYSYCVY;
        public final /* synthetic */ int eszJ2B0a;

        public C2323MY3jR(int i10, int[] iArr) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = iArr;
        }

        private HicDZW zDWsfFRp(int[] iArr, int[] iArr2) {
            return MY3jR.this.zPJpxWz(new RFQ3AA8(iArr), new RFQ3AA8(iArr2), MY3jR.qLLw0g);
        }

        @Override // p638us.W7Cnq5
        public int aXYSYCVY() {
            return this.eszJ2B0a;
        }

        @Override // p638us.W7Cnq5
        public HicDZW eLbhX59K(int i10) {
            int[] iArrRjljd6i = GU39Hcg.rjljd6i();
            int[] iArrRjljd6i2 = GU39Hcg.rjljd6i();
            int i11 = i10 * 16;
            for (int i12 = 0; i12 < 8; i12++) {
                int[] iArr = this.aXYSYCVY;
                iArrRjljd6i[i12] = iArr[i11 + i12];
                iArrRjljd6i2[i12] = iArr[8 + i11 + i12];
            }
            return zDWsfFRp(iArrRjljd6i, iArrRjljd6i2);
        }

        @Override // p638us.W7Cnq5
        public HicDZW eszJ2B0a(int i10) {
            int[] iArrRjljd6i = GU39Hcg.rjljd6i();
            int[] iArrRjljd6i2 = GU39Hcg.rjljd6i();
            int i11 = 0;
            for (int i12 = 0; i12 < this.eszJ2B0a; i12++) {
                int i13 = ((i12 ^ i10) - 1) >> 31;
                for (int i14 = 0; i14 < 8; i14++) {
                    int i15 = iArrRjljd6i[i14];
                    int[] iArr = this.aXYSYCVY;
                    iArrRjljd6i[i14] = i15 ^ (iArr[i11 + i14] & i13);
                    iArrRjljd6i2[i14] = iArrRjljd6i2[i14] ^ (iArr[(i11 + 8) + i14] & i13);
                }
                i11 += 16;
            }
            return zDWsfFRp(iArrRjljd6i, iArrRjljd6i2);
        }
    }

    public MY3jR() {
        super(zPJpxWz);
        this.rjljd6i = new LNd998w(this, null, null);
        this.aXYSYCVY = uYRSwDm(new BigInteger(1, xt.XbU7b.aXYSYCVY("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFC")));
        this.eLbhX59K = uYRSwDm(new BigInteger(1, xt.XbU7b.aXYSYCVY("28E9FA9E9D9F5E344D5A9E4BCF6509A7F39789F515AB8F92DDBCBD414D940E93")));
        this.zDWsfFRp = new BigInteger(1, xt.XbU7b.aXYSYCVY("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFF7203DF6B21C6052B53BBF40939D54123"));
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
        int[] iArrRjljd6i = GU39Hcg.rjljd6i();
        AAnYcst.qLLw0g(secureRandom, iArrRjljd6i);
        return new RFQ3AA8(iArrRjljd6i);
    }

    @Override // p638us.N1vNRFSd
    public int n84TFkA9() {
        return zPJpxWz.bitLength();
    }

    @Override // p638us.N1vNRFSd
    public W7Cnq5 osx7Pl0E(HicDZW[] hicDZWArr, int i10, int i11) {
        int[] iArr = new int[i11 * 16];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            HicDZW hicDZW = hicDZWArr[i10 + i13];
            GU39Hcg.osx7Pl0E(((RFQ3AA8) hicDZW.uYRSwDm()).dUI84, 0, iArr, i12);
            GU39Hcg.osx7Pl0E(((RFQ3AA8) hicDZW.yxejkub()).dUI84, 0, iArr, i12 + 8);
            i12 += 16;
        }
        return new C2323MY3jR(i11, iArr);
    }

    @Override // p638us.N1vNRFSd
    public HicDZW rjljd6i(XbU7b xbU7b, XbU7b xbU7b2) {
        return new LNd998w(this, xbU7b, xbU7b2);
    }

    @Override // p638us.N1vNRFSd
    public XbU7b uYRSwDm(BigInteger bigInteger) {
        return new RFQ3AA8(bigInteger);
    }

    @Override // p638us.N1vNRFSd
    public N1vNRFSd zDWsfFRp() {
        return new MY3jR();
    }

    @Override // p638us.N1vNRFSd
    public HicDZW zPJpxWz(XbU7b xbU7b, XbU7b xbU7b2, XbU7b[] xbU7bArr) {
        return new LNd998w(this, xbU7b, xbU7b2, xbU7bArr);
    }
}
