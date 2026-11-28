package p726xs;

import Cs.Lx1jI;
import java.math.BigInteger;
import p497q7.SFMiYa;
import p638us.GU39Hcg;
import p638us.HicDZW;
import p638us.LNd998w;
import p638us.LksRT6;
import p638us.N1vNRFSd;
import p638us.W7Cnq5;
import p638us.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class MNBnd extends N1vNRFSd.AAnYcst {
    public static final XbU7b[] qLLw0g = {new C7hy1o(LNd998w.aXYSYCVY)};
    public XaeRKn zPJpxWz;

    public class MY3jR extends p638us.MY3jR {
        public final /* synthetic */ long[] aXYSYCVY;
        public final /* synthetic */ int eszJ2B0a;

        public MY3jR(int i10, long[] jArr) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = jArr;
        }

        private HicDZW zDWsfFRp(long[] jArr, long[] jArr2) {
            return MNBnd.this.zPJpxWz(new C7hy1o(jArr), new C7hy1o(jArr2), MNBnd.qLLw0g);
        }

        @Override // p638us.W7Cnq5
        public int aXYSYCVY() {
            return this.eszJ2B0a;
        }

        @Override // p638us.W7Cnq5
        public HicDZW eLbhX59K(int i10) {
            long[] jArrELbhX59K = Lx1jI.eLbhX59K();
            long[] jArrELbhX59K2 = Lx1jI.eLbhX59K();
            int i11 = i10 * 14;
            for (int i12 = 0; i12 < 7; i12++) {
                long[] jArr = this.aXYSYCVY;
                jArrELbhX59K[i12] = jArr[i11 + i12];
                jArrELbhX59K2[i12] = jArr[7 + i11 + i12];
            }
            return zDWsfFRp(jArrELbhX59K, jArrELbhX59K2);
        }

        @Override // p638us.W7Cnq5
        public HicDZW eszJ2B0a(int i10) {
            long[] jArrELbhX59K = Lx1jI.eLbhX59K();
            long[] jArrELbhX59K2 = Lx1jI.eLbhX59K();
            int i11 = 0;
            for (int i12 = 0; i12 < this.eszJ2B0a; i12++) {
                long j10 = ((i12 ^ i10) - 1) >> 31;
                for (int i13 = 0; i13 < 7; i13++) {
                    long j11 = jArrELbhX59K[i13];
                    long[] jArr = this.aXYSYCVY;
                    jArrELbhX59K[i13] = j11 ^ (jArr[i11 + i13] & j10);
                    jArrELbhX59K2[i13] = jArrELbhX59K2[i13] ^ (jArr[(i11 + 7) + i13] & j10);
                }
                i11 += 14;
            }
            return zDWsfFRp(jArrELbhX59K, jArrELbhX59K2);
        }
    }

    public MNBnd() {
        super(SFMiYa.ERROR_CODE_409, 87, 0, 0);
        this.zPJpxWz = new XaeRKn(this, null, null);
        this.aXYSYCVY = uYRSwDm(BigInteger.valueOf(0L));
        this.eLbhX59K = uYRSwDm(BigInteger.valueOf(1L));
        this.zDWsfFRp = new BigInteger(1, xt.XbU7b.aXYSYCVY("7FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFE5F83B2D4EA20400EC4557D5ED3E3E7CA5B4B5C83B8E01E5FCF"));
        this.ivfTYNl = BigInteger.valueOf(4L);
        this.osx7Pl0E = 6;
    }

    @Override // p638us.N1vNRFSd
    public HicDZW bsO5Vo() {
        return this.zPJpxWz;
    }

    @Override // p638us.N1vNRFSd
    public GU39Hcg dUI84() {
        return new LksRT6();
    }

    @Override // us.N1vNRFSd.AAnYcst
    public boolean f4bPf() {
        return true;
    }

    @Override // p638us.N1vNRFSd
    public boolean fk0tr(int i10) {
        return i10 == 6;
    }

    @Override // p638us.N1vNRFSd
    public int n84TFkA9() {
        return SFMiYa.ERROR_CODE_409;
    }

    @Override // p638us.N1vNRFSd
    public W7Cnq5 osx7Pl0E(HicDZW[] hicDZWArr, int i10, int i11) {
        long[] jArr = new long[i11 * 14];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            HicDZW hicDZW = hicDZWArr[i10 + i13];
            Lx1jI.eszJ2B0a(((C7hy1o) hicDZW.uYRSwDm()).dUI84, 0, jArr, i12);
            Lx1jI.eszJ2B0a(((C7hy1o) hicDZW.yxejkub()).dUI84, 0, jArr, i12 + 7);
            i12 += 14;
        }
        return new MY3jR(i11, jArr);
    }

    @Override // p638us.N1vNRFSd
    public HicDZW rjljd6i(XbU7b xbU7b, XbU7b xbU7b2) {
        return new XaeRKn(this, xbU7b, xbU7b2);
    }

    @Override // p638us.N1vNRFSd
    public XbU7b uYRSwDm(BigInteger bigInteger) {
        return new C7hy1o(bigInteger);
    }

    @Override // p638us.N1vNRFSd
    public N1vNRFSd zDWsfFRp() {
        return new MNBnd();
    }

    @Override // p638us.N1vNRFSd
    public HicDZW zPJpxWz(XbU7b xbU7b, XbU7b xbU7b2, XbU7b[] xbU7bArr) {
        return new XaeRKn(this, xbU7b, xbU7b2, xbU7bArr);
    }
}
