package p726xs;

import Cs.VVpVRy;
import java.math.BigInteger;
import p638us.GU39Hcg;
import p638us.HicDZW;
import p638us.LNd998w;
import p638us.LksRT6;
import p638us.N1vNRFSd;
import p638us.W7Cnq5;
import p638us.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class IGWlX extends N1vNRFSd.AAnYcst {
    public static final XbU7b[] qLLw0g = {new B7jyquGm(LNd998w.aXYSYCVY)};
    public Wl27nX2 zPJpxWz;

    public class MY3jR extends p638us.MY3jR {
        public final /* synthetic */ long[] aXYSYCVY;
        public final /* synthetic */ int eszJ2B0a;

        public MY3jR(int i10, long[] jArr) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = jArr;
        }

        private HicDZW zDWsfFRp(long[] jArr, long[] jArr2) {
            return IGWlX.this.zPJpxWz(new B7jyquGm(jArr), new B7jyquGm(jArr2), IGWlX.qLLw0g);
        }

        @Override // p638us.W7Cnq5
        public int aXYSYCVY() {
            return this.eszJ2B0a;
        }

        @Override // p638us.W7Cnq5
        public HicDZW eLbhX59K(int i10) {
            long[] jArrELbhX59K = VVpVRy.eLbhX59K();
            long[] jArrELbhX59K2 = VVpVRy.eLbhX59K();
            int i11 = i10 * 18;
            for (int i12 = 0; i12 < 9; i12++) {
                long[] jArr = this.aXYSYCVY;
                jArrELbhX59K[i12] = jArr[i11 + i12];
                jArrELbhX59K2[i12] = jArr[9 + i11 + i12];
            }
            return zDWsfFRp(jArrELbhX59K, jArrELbhX59K2);
        }

        @Override // p638us.W7Cnq5
        public HicDZW eszJ2B0a(int i10) {
            long[] jArrELbhX59K = VVpVRy.eLbhX59K();
            long[] jArrELbhX59K2 = VVpVRy.eLbhX59K();
            int i11 = 0;
            for (int i12 = 0; i12 < this.eszJ2B0a; i12++) {
                long j10 = ((i12 ^ i10) - 1) >> 31;
                for (int i13 = 0; i13 < 9; i13++) {
                    long j11 = jArrELbhX59K[i13];
                    long[] jArr = this.aXYSYCVY;
                    jArrELbhX59K[i13] = j11 ^ (jArr[i11 + i13] & j10);
                    jArrELbhX59K2[i13] = jArrELbhX59K2[i13] ^ (jArr[(i11 + 9) + i13] & j10);
                }
                i11 += 18;
            }
            return zDWsfFRp(jArrELbhX59K, jArrELbhX59K2);
        }
    }

    public IGWlX() {
        super(571, 2, 5, 10);
        this.zPJpxWz = new Wl27nX2(this, null, null);
        this.aXYSYCVY = uYRSwDm(BigInteger.valueOf(0L));
        this.eLbhX59K = uYRSwDm(BigInteger.valueOf(1L));
        this.zDWsfFRp = new BigInteger(1, xt.XbU7b.aXYSYCVY("020000000000000000000000000000000000000000000000000000000000000000000000131850E1F19A63E4B391A8DB917F4138B630D84BE5D639381E91DEB45CFE778F637C1001"));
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
        return 571;
    }

    @Override // p638us.N1vNRFSd
    public W7Cnq5 osx7Pl0E(HicDZW[] hicDZWArr, int i10, int i11) {
        long[] jArr = new long[i11 * 18];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            HicDZW hicDZW = hicDZWArr[i10 + i13];
            VVpVRy.eszJ2B0a(((B7jyquGm) hicDZW.uYRSwDm()).dUI84, 0, jArr, i12);
            VVpVRy.eszJ2B0a(((B7jyquGm) hicDZW.yxejkub()).dUI84, 0, jArr, i12 + 9);
            i12 += 18;
        }
        return new MY3jR(i11, jArr);
    }

    @Override // p638us.N1vNRFSd
    public HicDZW rjljd6i(XbU7b xbU7b, XbU7b xbU7b2) {
        return new Wl27nX2(this, xbU7b, xbU7b2);
    }

    @Override // p638us.N1vNRFSd
    public XbU7b uYRSwDm(BigInteger bigInteger) {
        return new B7jyquGm(bigInteger);
    }

    @Override // p638us.N1vNRFSd
    public N1vNRFSd zDWsfFRp() {
        return new IGWlX();
    }

    @Override // p638us.N1vNRFSd
    public HicDZW zPJpxWz(XbU7b xbU7b, XbU7b xbU7b2, XbU7b[] xbU7bArr) {
        return new Wl27nX2(this, xbU7b, xbU7b2, xbU7bArr);
    }
}
