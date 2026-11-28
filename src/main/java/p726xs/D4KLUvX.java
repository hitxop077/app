package p726xs;

import java.math.BigInteger;
import net.one97.storefront.utils.SFConstants;
import p638us.GU39Hcg;
import p638us.HicDZW;
import p638us.LNd998w;
import p638us.LksRT6;
import p638us.N1vNRFSd;
import p638us.W7Cnq5;
import p638us.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class D4KLUvX extends N1vNRFSd.AAnYcst {
    public static final XbU7b[] qLLw0g = {new IJQvNt(LNd998w.aXYSYCVY)};
    public KpPYc30 zPJpxWz;

    public class MY3jR extends p638us.MY3jR {
        public final /* synthetic */ long[] aXYSYCVY;
        public final /* synthetic */ int eszJ2B0a;

        public MY3jR(int i10, long[] jArr) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = jArr;
        }

        private HicDZW zDWsfFRp(long[] jArr, long[] jArr2) {
            return D4KLUvX.this.zPJpxWz(new IJQvNt(jArr), new IJQvNt(jArr2), D4KLUvX.qLLw0g);
        }

        @Override // p638us.W7Cnq5
        public int aXYSYCVY() {
            return this.eszJ2B0a;
        }

        @Override // p638us.W7Cnq5
        public HicDZW eLbhX59K(int i10) {
            long[] jArrRjljd6i = Cs.XbU7b.rjljd6i();
            long[] jArrRjljd6i2 = Cs.XbU7b.rjljd6i();
            int i11 = i10 * 6;
            for (int i12 = 0; i12 < 3; i12++) {
                long[] jArr = this.aXYSYCVY;
                jArrRjljd6i[i12] = jArr[i11 + i12];
                jArrRjljd6i2[i12] = jArr[3 + i11 + i12];
            }
            return zDWsfFRp(jArrRjljd6i, jArrRjljd6i2);
        }

        @Override // p638us.W7Cnq5
        public HicDZW eszJ2B0a(int i10) {
            long[] jArrRjljd6i = Cs.XbU7b.rjljd6i();
            long[] jArrRjljd6i2 = Cs.XbU7b.rjljd6i();
            int i11 = 0;
            for (int i12 = 0; i12 < this.eszJ2B0a; i12++) {
                long j10 = ((i12 ^ i10) - 1) >> 31;
                for (int i13 = 0; i13 < 3; i13++) {
                    long j11 = jArrRjljd6i[i13];
                    long[] jArr = this.aXYSYCVY;
                    jArrRjljd6i[i13] = j11 ^ (jArr[i11 + i13] & j10);
                    jArrRjljd6i2[i13] = jArrRjljd6i2[i13] ^ (jArr[(i11 + 3) + i13] & j10);
                }
                i11 += 6;
            }
            return zDWsfFRp(jArrRjljd6i, jArrRjljd6i2);
        }
    }

    public D4KLUvX() {
        super(SFConstants.STATIC_COMBO_48_RATIO_WIDTH, 3, 6, 7);
        this.zPJpxWz = new KpPYc30(this, null, null);
        XbU7b xbU7bUYRSwDm = uYRSwDm(BigInteger.valueOf(1L));
        this.aXYSYCVY = xbU7bUYRSwDm;
        this.eLbhX59K = xbU7bUYRSwDm;
        this.zDWsfFRp = new BigInteger(1, xt.XbU7b.aXYSYCVY("04000000000000000000020108A2E0CC0D99F8A5EF"));
        this.ivfTYNl = BigInteger.valueOf(2L);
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
        return SFConstants.STATIC_COMBO_48_RATIO_WIDTH;
    }

    @Override // p638us.N1vNRFSd
    public W7Cnq5 osx7Pl0E(HicDZW[] hicDZWArr, int i10, int i11) {
        long[] jArr = new long[i11 * 6];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            HicDZW hicDZW = hicDZWArr[i10 + i13];
            Cs.XbU7b.osx7Pl0E(((IJQvNt) hicDZW.uYRSwDm()).dUI84, 0, jArr, i12);
            Cs.XbU7b.osx7Pl0E(((IJQvNt) hicDZW.yxejkub()).dUI84, 0, jArr, i12 + 3);
            i12 += 6;
        }
        return new MY3jR(i11, jArr);
    }

    @Override // p638us.N1vNRFSd
    public HicDZW rjljd6i(XbU7b xbU7b, XbU7b xbU7b2) {
        return new KpPYc30(this, xbU7b, xbU7b2);
    }

    @Override // p638us.N1vNRFSd
    public XbU7b uYRSwDm(BigInteger bigInteger) {
        return new IJQvNt(bigInteger);
    }

    @Override // p638us.N1vNRFSd
    public N1vNRFSd zDWsfFRp() {
        return new D4KLUvX();
    }

    @Override // p638us.N1vNRFSd
    public HicDZW zPJpxWz(XbU7b xbU7b, XbU7b xbU7b2, XbU7b[] xbU7bArr) {
        return new KpPYc30(this, xbU7b, xbU7b2, xbU7bArr);
    }
}
