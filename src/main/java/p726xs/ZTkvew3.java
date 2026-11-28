package p726xs;

import java.math.BigInteger;
import p638us.HicDZW;
import p638us.LNd998w;
import p638us.N1vNRFSd;
import p638us.W7Cnq5;
import p638us.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class ZTkvew3 extends N1vNRFSd.AAnYcst {
    public static final XbU7b[] qLLw0g = {new ECK8f(LNd998w.aXYSYCVY)};
    public ZQB7k zPJpxWz;

    public class MY3jR extends p638us.MY3jR {
        public final /* synthetic */ long[] aXYSYCVY;
        public final /* synthetic */ int eszJ2B0a;

        public MY3jR(int i10, long[] jArr) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = jArr;
        }

        private HicDZW zDWsfFRp(long[] jArr, long[] jArr2) {
            return ZTkvew3.this.zPJpxWz(new ECK8f(jArr), new ECK8f(jArr2), ZTkvew3.qLLw0g);
        }

        @Override // p638us.W7Cnq5
        public int aXYSYCVY() {
            return this.eszJ2B0a;
        }

        @Override // p638us.W7Cnq5
        public HicDZW eLbhX59K(int i10) {
            long[] jArrDUI84 = Cs.LNd998w.dUI84();
            long[] jArrDUI85 = Cs.LNd998w.dUI84();
            int i11 = i10 * 4;
            for (int i12 = 0; i12 < 2; i12++) {
                long[] jArr = this.aXYSYCVY;
                jArrDUI84[i12] = jArr[i11 + i12];
                jArrDUI85[i12] = jArr[2 + i11 + i12];
            }
            return zDWsfFRp(jArrDUI84, jArrDUI85);
        }

        @Override // p638us.W7Cnq5
        public HicDZW eszJ2B0a(int i10) {
            long[] jArrDUI84 = Cs.LNd998w.dUI84();
            long[] jArrDUI85 = Cs.LNd998w.dUI84();
            int i11 = 0;
            for (int i12 = 0; i12 < this.eszJ2B0a; i12++) {
                long j10 = ((i12 ^ i10) - 1) >> 31;
                for (int i13 = 0; i13 < 2; i13++) {
                    long j11 = jArrDUI84[i13];
                    long[] jArr = this.aXYSYCVY;
                    jArrDUI84[i13] = j11 ^ (jArr[i11 + i13] & j10);
                    jArrDUI85[i13] = jArrDUI85[i13] ^ (jArr[(i11 + 2) + i13] & j10);
                }
                i11 += 4;
            }
            return zDWsfFRp(jArrDUI84, jArrDUI85);
        }
    }

    public ZTkvew3() {
        super(113, 9, 0, 0);
        this.zPJpxWz = new ZQB7k(this, null, null);
        this.aXYSYCVY = uYRSwDm(new BigInteger(1, xt.XbU7b.aXYSYCVY("003088250CA6E7C7FE649CE85820F7")));
        this.eLbhX59K = uYRSwDm(new BigInteger(1, xt.XbU7b.aXYSYCVY("00E8BEE4D3E2260744188BE0E9C723")));
        this.zDWsfFRp = new BigInteger(1, xt.XbU7b.aXYSYCVY("0100000000000000D9CCEC8A39E56F"));
        this.ivfTYNl = BigInteger.valueOf(2L);
        this.osx7Pl0E = 6;
    }

    @Override // p638us.N1vNRFSd
    public HicDZW bsO5Vo() {
        return this.zPJpxWz;
    }

    @Override // us.N1vNRFSd.AAnYcst
    public boolean f4bPf() {
        return false;
    }

    @Override // p638us.N1vNRFSd
    public boolean fk0tr(int i10) {
        return i10 == 6;
    }

    @Override // p638us.N1vNRFSd
    public int n84TFkA9() {
        return 113;
    }

    @Override // p638us.N1vNRFSd
    public W7Cnq5 osx7Pl0E(HicDZW[] hicDZWArr, int i10, int i11) {
        long[] jArr = new long[i11 * 4];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            HicDZW hicDZW = hicDZWArr[i10 + i13];
            Cs.LNd998w.zDWsfFRp(((ECK8f) hicDZW.uYRSwDm()).dUI84, 0, jArr, i12);
            Cs.LNd998w.zDWsfFRp(((ECK8f) hicDZW.yxejkub()).dUI84, 0, jArr, i12 + 2);
            i12 += 4;
        }
        return new MY3jR(i11, jArr);
    }

    @Override // p638us.N1vNRFSd
    public HicDZW rjljd6i(XbU7b xbU7b, XbU7b xbU7b2) {
        return new ZQB7k(this, xbU7b, xbU7b2);
    }

    @Override // p638us.N1vNRFSd
    public XbU7b uYRSwDm(BigInteger bigInteger) {
        return new ECK8f(bigInteger);
    }

    @Override // p638us.N1vNRFSd
    public N1vNRFSd zDWsfFRp() {
        return new ZTkvew3();
    }

    @Override // p638us.N1vNRFSd
    public HicDZW zPJpxWz(XbU7b xbU7b, XbU7b xbU7b2, XbU7b[] xbU7bArr) {
        return new ZQB7k(this, xbU7b, xbU7b2, xbU7bArr);
    }
}
