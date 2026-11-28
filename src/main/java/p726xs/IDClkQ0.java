package p726xs;

import Cs.GU39Hcg;
import easypay.manager.Constants;
import java.math.BigInteger;
import p638us.HicDZW;
import p638us.LNd998w;
import p638us.LksRT6;
import p638us.N1vNRFSd;
import p638us.W7Cnq5;
import p638us.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class IDClkQ0 extends N1vNRFSd.AAnYcst {
    public static final XbU7b[] qLLw0g = {new IvVqPzQ(LNd998w.aXYSYCVY)};
    public PI2oT3rO zPJpxWz;

    public class MY3jR extends p638us.MY3jR {
        public final /* synthetic */ long[] aXYSYCVY;
        public final /* synthetic */ int eszJ2B0a;

        public MY3jR(int i10, long[] jArr) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = jArr;
        }

        private HicDZW zDWsfFRp(long[] jArr, long[] jArr2) {
            return IDClkQ0.this.zPJpxWz(new IvVqPzQ(jArr), new IvVqPzQ(jArr2), IDClkQ0.qLLw0g);
        }

        @Override // p638us.W7Cnq5
        public int aXYSYCVY() {
            return this.eszJ2B0a;
        }

        @Override // p638us.W7Cnq5
        public HicDZW eLbhX59K(int i10) {
            long[] jArrZPJpxWz = GU39Hcg.zPJpxWz();
            long[] jArrZPJpxWz2 = GU39Hcg.zPJpxWz();
            int i11 = i10 * 8;
            for (int i12 = 0; i12 < 4; i12++) {
                long[] jArr = this.aXYSYCVY;
                jArrZPJpxWz[i12] = jArr[i11 + i12];
                jArrZPJpxWz2[i12] = jArr[4 + i11 + i12];
            }
            return zDWsfFRp(jArrZPJpxWz, jArrZPJpxWz2);
        }

        @Override // p638us.W7Cnq5
        public HicDZW eszJ2B0a(int i10) {
            long[] jArrZPJpxWz = GU39Hcg.zPJpxWz();
            long[] jArrZPJpxWz2 = GU39Hcg.zPJpxWz();
            int i11 = 0;
            for (int i12 = 0; i12 < this.eszJ2B0a; i12++) {
                long j10 = ((i12 ^ i10) - 1) >> 31;
                for (int i13 = 0; i13 < 4; i13++) {
                    long j11 = jArrZPJpxWz[i13];
                    long[] jArr = this.aXYSYCVY;
                    jArrZPJpxWz[i13] = j11 ^ (jArr[i11 + i13] & j10);
                    jArrZPJpxWz2[i13] = jArrZPJpxWz2[i13] ^ (jArr[(i11 + 4) + i13] & j10);
                }
                i11 += 8;
            }
            return zDWsfFRp(jArrZPJpxWz, jArrZPJpxWz2);
        }
    }

    public IDClkQ0() {
        super(239, Constants.ACTION_INCORRECT_OTP, 0, 0);
        this.zPJpxWz = new PI2oT3rO(this, null, null);
        this.aXYSYCVY = uYRSwDm(BigInteger.valueOf(0L));
        this.eLbhX59K = uYRSwDm(BigInteger.valueOf(1L));
        this.zDWsfFRp = new BigInteger(1, xt.XbU7b.aXYSYCVY("2000000000000000000000000000005A79FEC67CB6E91F1C1DA800E478A5"));
        this.ivfTYNl = BigInteger.valueOf(4L);
        this.osx7Pl0E = 6;
    }

    @Override // p638us.N1vNRFSd
    public HicDZW bsO5Vo() {
        return this.zPJpxWz;
    }

    @Override // p638us.N1vNRFSd
    public p638us.GU39Hcg dUI84() {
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
        return 239;
    }

    @Override // p638us.N1vNRFSd
    public W7Cnq5 osx7Pl0E(HicDZW[] hicDZWArr, int i10, int i11) {
        long[] jArr = new long[i11 * 8];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            HicDZW hicDZW = hicDZWArr[i10 + i13];
            GU39Hcg.dUI84(((IvVqPzQ) hicDZW.uYRSwDm()).dUI84, 0, jArr, i12);
            GU39Hcg.dUI84(((IvVqPzQ) hicDZW.yxejkub()).dUI84, 0, jArr, i12 + 4);
            i12 += 8;
        }
        return new MY3jR(i11, jArr);
    }

    @Override // p638us.N1vNRFSd
    public HicDZW rjljd6i(XbU7b xbU7b, XbU7b xbU7b2) {
        return new PI2oT3rO(this, xbU7b, xbU7b2);
    }

    @Override // p638us.N1vNRFSd
    public XbU7b uYRSwDm(BigInteger bigInteger) {
        return new IvVqPzQ(bigInteger);
    }

    @Override // p638us.N1vNRFSd
    public N1vNRFSd zDWsfFRp() {
        return new IDClkQ0();
    }

    @Override // p638us.N1vNRFSd
    public HicDZW zPJpxWz(XbU7b xbU7b, XbU7b xbU7b2, XbU7b[] xbU7bArr) {
        return new PI2oT3rO(this, xbU7b, xbU7b2, xbU7bArr);
    }
}
