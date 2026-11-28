package p726xs;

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
public class HUx1xD extends N1vNRFSd.AAnYcst {
    public static final XbU7b[] qLLw0g = {new FtzTzIH2(LNd998w.aXYSYCVY)};
    public HTDmd zPJpxWz;

    public class MY3jR extends p638us.MY3jR {
        public final /* synthetic */ long[] aXYSYCVY;
        public final /* synthetic */ int eszJ2B0a;

        public MY3jR(int i10, long[] jArr) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = jArr;
        }

        private HicDZW zDWsfFRp(long[] jArr, long[] jArr2) {
            return HUx1xD.this.zPJpxWz(new FtzTzIH2(jArr), new FtzTzIH2(jArr2), HUx1xD.qLLw0g);
        }

        @Override // p638us.W7Cnq5
        public int aXYSYCVY() {
            return this.eszJ2B0a;
        }

        @Override // p638us.W7Cnq5
        public HicDZW eLbhX59K(int i10) {
            long[] jArrELbhX59K = Cs.HicDZW.eLbhX59K();
            long[] jArrELbhX59K2 = Cs.HicDZW.eLbhX59K();
            int i11 = i10 * 10;
            for (int i12 = 0; i12 < 5; i12++) {
                long[] jArr = this.aXYSYCVY;
                jArrELbhX59K[i12] = jArr[i11 + i12];
                jArrELbhX59K2[i12] = jArr[5 + i11 + i12];
            }
            return zDWsfFRp(jArrELbhX59K, jArrELbhX59K2);
        }

        @Override // p638us.W7Cnq5
        public HicDZW eszJ2B0a(int i10) {
            long[] jArrELbhX59K = Cs.HicDZW.eLbhX59K();
            long[] jArrELbhX59K2 = Cs.HicDZW.eLbhX59K();
            int i11 = 0;
            for (int i12 = 0; i12 < this.eszJ2B0a; i12++) {
                long j10 = ((i12 ^ i10) - 1) >> 31;
                for (int i13 = 0; i13 < 5; i13++) {
                    long j11 = jArrELbhX59K[i13];
                    long[] jArr = this.aXYSYCVY;
                    jArrELbhX59K[i13] = j11 ^ (jArr[i11 + i13] & j10);
                    jArrELbhX59K2[i13] = jArrELbhX59K2[i13] ^ (jArr[(i11 + 5) + i13] & j10);
                }
                i11 += 10;
            }
            return zDWsfFRp(jArrELbhX59K, jArrELbhX59K2);
        }
    }

    public HUx1xD() {
        super(SFMiYa.FINISH_ACTIVITY, 5, 7, 12);
        this.zPJpxWz = new HTDmd(this, null, null);
        this.aXYSYCVY = uYRSwDm(BigInteger.valueOf(0L));
        this.eLbhX59K = uYRSwDm(BigInteger.valueOf(1L));
        this.zDWsfFRp = new BigInteger(1, xt.XbU7b.aXYSYCVY("01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFE9AE2ED07577265DFF7F94451E061E163C61"));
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
        return SFMiYa.FINISH_ACTIVITY;
    }

    @Override // p638us.N1vNRFSd
    public W7Cnq5 osx7Pl0E(HicDZW[] hicDZWArr, int i10, int i11) {
        long[] jArr = new long[i11 * 10];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            HicDZW hicDZW = hicDZWArr[i10 + i13];
            Cs.HicDZW.eszJ2B0a(((FtzTzIH2) hicDZW.uYRSwDm()).dUI84, 0, jArr, i12);
            Cs.HicDZW.eszJ2B0a(((FtzTzIH2) hicDZW.yxejkub()).dUI84, 0, jArr, i12 + 5);
            i12 += 10;
        }
        return new MY3jR(i11, jArr);
    }

    @Override // p638us.N1vNRFSd
    public HicDZW rjljd6i(XbU7b xbU7b, XbU7b xbU7b2) {
        return new HTDmd(this, xbU7b, xbU7b2);
    }

    @Override // p638us.N1vNRFSd
    public XbU7b uYRSwDm(BigInteger bigInteger) {
        return new FtzTzIH2(bigInteger);
    }

    @Override // p638us.N1vNRFSd
    public N1vNRFSd zDWsfFRp() {
        return new HUx1xD();
    }

    @Override // p638us.N1vNRFSd
    public HicDZW zPJpxWz(XbU7b xbU7b, XbU7b xbU7b2, XbU7b[] xbU7bArr) {
        return new HTDmd(this, xbU7b, xbU7b2, xbU7bArr);
    }
}
