package p638us;

import Cs.SFMiYa;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Collections;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Random;
import java.util.Set;
import org.bouncycastle.crypto.Gyx10a;
import wt.HicDZW;
import wt.U080F;

/* JADX INFO: loaded from: classes5.dex */
public abstract class N1vNRFSd {
    public p638us.XbU7b aXYSYCVY;
    public p638us.XbU7b eLbhX59K;
    public Bs.MY3jR eszJ2B0a;
    public BigInteger ivfTYNl;
    public BigInteger zDWsfFRp;
    public int osx7Pl0E = 0;
    public p755ys.MY3jR dUI84 = null;
    public GU39Hcg oZ7qYn = null;

    public static abstract class AAnYcst extends N1vNRFSd {
        public BigInteger[] rjljd6i;

        public AAnYcst(int i10, int i11, int i12, int i13) {
            super(egsKh(i10, i11, i12, i13));
            this.rjljd6i = null;
            if (U080F.zDWsfFRp("org.bouncycastle.ec.disable")) {
                throw new UnsupportedOperationException("F2M disabled by \"org.bouncycastle.ec.disable\"");
            }
            if (U080F.zDWsfFRp("org.bouncycastle.ec.disable_f2m")) {
                throw new UnsupportedOperationException("F2M disabled by \"org.bouncycastle.ec.disable_f2m\"");
            }
        }

        public static BigInteger d3penA(SecureRandom secureRandom, int i10) {
            BigInteger bigIntegerIvfTYNl;
            do {
                bigIntegerIvfTYNl = wt.AAnYcst.ivfTYNl(i10, secureRandom);
            } while (bigIntegerIvfTYNl.signum() <= 0);
            return bigIntegerIvfTYNl;
        }

        public static Bs.MY3jR egsKh(int i10, int i11, int i12, int i13) {
            if (i10 <= U080F.aXYSYCVY("org.bouncycastle.ec.max_f2m_field_size", 1142)) {
                return Bs.AAnYcst.eszJ2B0a((i12 | i13) == 0 ? new int[]{0, i11, i10} : new int[]{0, i11, i12, i13, i10});
            }
            throw new IllegalArgumentException("field size out of range: " + i10);
        }

        public synchronized BigInteger[] ceTXybVl() {
            try {
                if (this.rjljd6i == null) {
                    this.rjljd6i = AXWzg4r.dUI84(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return this.rjljd6i;
        }

        @Override // p638us.N1vNRFSd
        public boolean eTQUrp(BigInteger bigInteger) {
            return bigInteger != null && bigInteger.signum() >= 0 && bigInteger.bitLength() <= n84TFkA9();
        }

        public boolean f4bPf() {
            if (this.zDWsfFRp == null || this.ivfTYNl == null || !this.eLbhX59K.oZ7qYn()) {
                return false;
            }
            return this.aXYSYCVY.rjljd6i() || this.aXYSYCVY.oZ7qYn();
        }

        @Override // p638us.N1vNRFSd
        public p638us.XbU7b gA0EO(SecureRandom secureRandom) {
            int iN84TFkA9 = n84TFkA9();
            return uYRSwDm(d3penA(secureRandom, iN84TFkA9)).zPJpxWz(uYRSwDm(d3penA(secureRandom, iN84TFkA9)));
        }

        public p638us.XbU7b myMyVU(p638us.XbU7b xbU7b) {
            p638us.XbU7b xbU7bEszJ2B0a;
            us.XbU7b.MY3jR mY3jR = (us.XbU7b.MY3jR) xbU7b;
            boolean zBsO5Vo = mY3jR.bsO5Vo();
            if (zBsO5Vo && mY3jR.sMxPLer() != 0) {
                return null;
            }
            int iN84TFkA9 = n84TFkA9();
            if ((iN84TFkA9 & 1) != 0) {
                p638us.XbU7b xbU7bN84TFkA9 = mY3jR.n84TFkA9();
                if (zBsO5Vo || xbU7bN84TFkA9.yxejkub().eszJ2B0a(xbU7bN84TFkA9).eszJ2B0a(xbU7b).rjljd6i()) {
                    return xbU7bN84TFkA9;
                }
                return null;
            }
            if (xbU7b.rjljd6i()) {
                return xbU7b;
            }
            p638us.XbU7b xbU7bUYRSwDm = uYRSwDm(p638us.LNd998w.eszJ2B0a);
            Random random = new Random();
            do {
                p638us.XbU7b xbU7bUYRSwDm2 = uYRSwDm(new BigInteger(iN84TFkA9, random));
                p638us.XbU7b xbU7bEszJ2B0a2 = xbU7b;
                xbU7bEszJ2B0a = xbU7bUYRSwDm;
                for (int i10 = 1; i10 < iN84TFkA9; i10++) {
                    p638us.XbU7b xbU7bYxejkub = xbU7bEszJ2B0a2.yxejkub();
                    xbU7bEszJ2B0a = xbU7bEszJ2B0a.yxejkub().eszJ2B0a(xbU7bYxejkub.zPJpxWz(xbU7bUYRSwDm2));
                    xbU7bEszJ2B0a2 = xbU7bYxejkub.eszJ2B0a(xbU7b);
                }
                if (!xbU7bEszJ2B0a2.rjljd6i()) {
                    return null;
                }
            } while (xbU7bEszJ2B0a.yxejkub().eszJ2B0a(xbU7bEszJ2B0a).rjljd6i());
            return xbU7bEszJ2B0a;
        }

        @Override // p638us.N1vNRFSd
        public HicDZW oZ7qYn(BigInteger bigInteger, BigInteger bigInteger2) {
            p638us.XbU7b xbU7bUYRSwDm = uYRSwDm(bigInteger);
            p638us.XbU7b xbU7bUYRSwDm2 = uYRSwDm(bigInteger2);
            int iJAM6dcNA = jAM6dcNA();
            if (iJAM6dcNA == 5 || iJAM6dcNA == 6) {
                if (!xbU7bUYRSwDm.rjljd6i()) {
                    xbU7bUYRSwDm2 = xbU7bUYRSwDm2.zDWsfFRp(xbU7bUYRSwDm).eszJ2B0a(xbU7bUYRSwDm);
                } else if (!xbU7bUYRSwDm2.yxejkub().equals(mTWLV())) {
                    throw new IllegalArgumentException();
                }
            }
            return rjljd6i(xbU7bUYRSwDm, xbU7bUYRSwDm2);
        }

        @Override // p638us.N1vNRFSd
        public HicDZW q1ORKN(int i10, BigInteger bigInteger) {
            p638us.XbU7b xbU7bEszJ2B0a;
            p638us.XbU7b xbU7bUYRSwDm = uYRSwDm(bigInteger);
            if (xbU7bUYRSwDm.rjljd6i()) {
                xbU7bEszJ2B0a = mTWLV().uYRSwDm();
            } else {
                p638us.XbU7b xbU7bMyMyVU = myMyVU(xbU7bUYRSwDm.yxejkub().dUI84().zPJpxWz(mTWLV()).eszJ2B0a(yxejkub()).eszJ2B0a(xbU7bUYRSwDm));
                if (xbU7bMyMyVU != null) {
                    if (xbU7bMyMyVU.rtsRj() != (i10 == 1)) {
                        xbU7bMyMyVU = xbU7bMyMyVU.aXYSYCVY();
                    }
                    int iJAM6dcNA = jAM6dcNA();
                    xbU7bEszJ2B0a = (iJAM6dcNA == 5 || iJAM6dcNA == 6) ? xbU7bMyMyVU.eszJ2B0a(xbU7bUYRSwDm) : xbU7bMyMyVU.zPJpxWz(xbU7bUYRSwDm);
                } else {
                    xbU7bEszJ2B0a = null;
                }
            }
            if (xbU7bEszJ2B0a != null) {
                return rjljd6i(xbU7bUYRSwDm, xbU7bEszJ2B0a);
            }
            throw new IllegalArgumentException("Invalid point compression");
        }
    }

    public class LNd998w {
        public p755ys.MY3jR aXYSYCVY;
        public GU39Hcg eLbhX59K;
        public int eszJ2B0a;

        public LNd998w(int i10, p755ys.MY3jR mY3jR, GU39Hcg gU39Hcg) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = mY3jR;
            this.eLbhX59K = gU39Hcg;
        }

        public LNd998w aXYSYCVY(p755ys.MY3jR mY3jR) {
            this.aXYSYCVY = mY3jR;
            return this;
        }

        public N1vNRFSd eszJ2B0a() {
            if (!N1vNRFSd.this.fk0tr(this.eszJ2B0a)) {
                throw new IllegalStateException("unsupported coordinate system");
            }
            N1vNRFSd n1vNRFSdZDWsfFRp = N1vNRFSd.this.zDWsfFRp();
            if (n1vNRFSdZDWsfFRp == N1vNRFSd.this) {
                throw new IllegalStateException("implementation returned current curve");
            }
            synchronized (n1vNRFSdZDWsfFRp) {
                n1vNRFSdZDWsfFRp.osx7Pl0E = this.eszJ2B0a;
                n1vNRFSdZDWsfFRp.dUI84 = this.aXYSYCVY;
                n1vNRFSdZDWsfFRp.oZ7qYn = this.eLbhX59K;
            }
            return n1vNRFSdZDWsfFRp;
        }
    }

    public class MY3jR extends p638us.MY3jR {
        public final /* synthetic */ int aXYSYCVY;
        public final /* synthetic */ byte[] eLbhX59K;
        public final /* synthetic */ int eszJ2B0a;

        public MY3jR(int i10, int i11, byte[] bArr) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            this.eLbhX59K = bArr;
        }

        @Override // p638us.W7Cnq5
        public int aXYSYCVY() {
            return this.eszJ2B0a;
        }

        @Override // p638us.W7Cnq5
        public HicDZW eLbhX59K(int i10) {
            int i11 = this.aXYSYCVY;
            byte[] bArr = new byte[i11];
            byte[] bArr2 = new byte[i11];
            int i12 = i10 * i11 * 2;
            int i13 = 0;
            while (true) {
                int i14 = this.aXYSYCVY;
                if (i13 >= i14) {
                    return zDWsfFRp(bArr, bArr2);
                }
                byte[] bArr3 = this.eLbhX59K;
                bArr[i13] = bArr3[i12 + i13];
                bArr2[i13] = bArr3[i14 + i12 + i13];
                i13++;
            }
        }

        @Override // p638us.W7Cnq5
        public HicDZW eszJ2B0a(int i10) {
            int i11;
            int i12 = this.aXYSYCVY;
            byte[] bArr = new byte[i12];
            byte[] bArr2 = new byte[i12];
            int i13 = 0;
            for (int i14 = 0; i14 < this.eszJ2B0a; i14++) {
                int i15 = ((i14 ^ i10) - 1) >> 31;
                int i16 = 0;
                while (true) {
                    i11 = this.aXYSYCVY;
                    if (i16 < i11) {
                        byte b10 = bArr[i16];
                        byte[] bArr3 = this.eLbhX59K;
                        bArr[i16] = (byte) (b10 ^ (bArr3[i13 + i16] & i15));
                        bArr2[i16] = (byte) ((bArr3[(i11 + i13) + i16] & i15) ^ bArr2[i16]);
                        i16++;
                    }
                }
                i13 += i11 * 2;
            }
            return zDWsfFRp(bArr, bArr2);
        }

        public final HicDZW zDWsfFRp(byte[] bArr, byte[] bArr2) {
            N1vNRFSd n1vNRFSd = N1vNRFSd.this;
            return n1vNRFSd.rjljd6i(n1vNRFSd.uYRSwDm(new BigInteger(1, bArr)), N1vNRFSd.this.uYRSwDm(new BigInteger(1, bArr2)));
        }
    }

    /* JADX INFO: renamed from: us.N1vNRFSd$N1vNRFSd, reason: collision with other inner class name */
    public static class C2289N1vNRFSd extends AAnYcst {
        public int q1ORKN;
        public int qLLw0g;
        public int uTIfLNK0;
        public HicDZW.LNd998w uYRSwDm;
        public int zPJpxWz;

        /* JADX INFO: renamed from: us.N1vNRFSd$N1vNRFSd$MY3jR */
        public class MY3jR extends p638us.MY3jR {
            public final /* synthetic */ int aXYSYCVY;
            public final /* synthetic */ long[] eLbhX59K;
            public final /* synthetic */ int eszJ2B0a;
            public final /* synthetic */ int[] zDWsfFRp;

            public MY3jR(int i10, int i11, long[] jArr, int[] iArr) {
                this.eszJ2B0a = i10;
                this.aXYSYCVY = i11;
                this.eLbhX59K = jArr;
                this.zDWsfFRp = iArr;
            }

            @Override // p638us.W7Cnq5
            public int aXYSYCVY() {
                return this.eszJ2B0a;
            }

            @Override // p638us.W7Cnq5
            public HicDZW eLbhX59K(int i10) {
                long[] jArrUTIfLNK0 = SFMiYa.uTIfLNK0(this.aXYSYCVY);
                long[] jArrUTIfLNK1 = SFMiYa.uTIfLNK0(this.aXYSYCVY);
                int i11 = i10 * this.aXYSYCVY * 2;
                int i12 = 0;
                while (true) {
                    int i13 = this.aXYSYCVY;
                    if (i12 >= i13) {
                        return zDWsfFRp(jArrUTIfLNK0, jArrUTIfLNK1);
                    }
                    long[] jArr = this.eLbhX59K;
                    jArrUTIfLNK0[i12] = jArr[i11 + i12];
                    jArrUTIfLNK1[i12] = jArr[i13 + i11 + i12];
                    i12++;
                }
            }

            @Override // p638us.W7Cnq5
            public HicDZW eszJ2B0a(int i10) {
                int i11;
                long[] jArrUTIfLNK0 = SFMiYa.uTIfLNK0(this.aXYSYCVY);
                long[] jArrUTIfLNK1 = SFMiYa.uTIfLNK0(this.aXYSYCVY);
                int i12 = 0;
                for (int i13 = 0; i13 < this.eszJ2B0a; i13++) {
                    long j10 = ((i13 ^ i10) - 1) >> 31;
                    int i14 = 0;
                    while (true) {
                        i11 = this.aXYSYCVY;
                        if (i14 < i11) {
                            long j11 = jArrUTIfLNK0[i14];
                            long[] jArr = this.eLbhX59K;
                            jArrUTIfLNK0[i14] = j11 ^ (jArr[i12 + i14] & j10);
                            jArrUTIfLNK1[i14] = jArrUTIfLNK1[i14] ^ (jArr[(i11 + i12) + i14] & j10);
                            i14++;
                        }
                    }
                    i12 += i11 * 2;
                }
                return zDWsfFRp(jArrUTIfLNK0, jArrUTIfLNK1);
            }

            public final HicDZW zDWsfFRp(long[] jArr, long[] jArr2) {
                return C2289N1vNRFSd.this.rjljd6i(new us.XbU7b.RFQ3AA8(C2289N1vNRFSd.this.zPJpxWz, this.zDWsfFRp, new U080F(jArr)), new us.XbU7b.RFQ3AA8(C2289N1vNRFSd.this.zPJpxWz, this.zDWsfFRp, new U080F(jArr2)));
            }
        }

        public C2289N1vNRFSd(int i10, int i11, int i12, int i13, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
            super(i10, i11, i12, i13);
            this.zPJpxWz = i10;
            this.qLLw0g = i11;
            this.q1ORKN = i12;
            this.uTIfLNK0 = i13;
            this.zDWsfFRp = bigInteger3;
            this.ivfTYNl = bigInteger4;
            this.uYRSwDm = new HicDZW.LNd998w(this, null, null);
            this.aXYSYCVY = uYRSwDm(bigInteger);
            this.eLbhX59K = uYRSwDm(bigInteger2);
            this.osx7Pl0E = 6;
        }

        @Override // p638us.N1vNRFSd
        public HicDZW bsO5Vo() {
            return this.uYRSwDm;
        }

        @Override // p638us.N1vNRFSd
        public GU39Hcg dUI84() {
            return f4bPf() ? new LksRT6() : super.dUI84();
        }

        @Override // p638us.N1vNRFSd
        public boolean fk0tr(int i10) {
            return i10 == 0 || i10 == 1 || i10 == 6;
        }

        @Override // p638us.N1vNRFSd
        public int n84TFkA9() {
            return this.zPJpxWz;
        }

        @Override // p638us.N1vNRFSd
        public W7Cnq5 osx7Pl0E(HicDZW[] hicDZWArr, int i10, int i11) {
            int i12 = (this.zPJpxWz + 63) >>> 6;
            int[] iArr = ydGaB1bU() ? new int[]{this.qLLw0g} : new int[]{this.qLLw0g, this.q1ORKN, this.uTIfLNK0};
            long[] jArr = new long[i11 * i12 * 2];
            int i13 = 0;
            for (int i14 = 0; i14 < i11; i14++) {
                HicDZW hicDZW = hicDZWArr[i10 + i14];
                ((us.XbU7b.RFQ3AA8) hicDZW.uYRSwDm()).zPJpxWz.uTIfLNK0(jArr, i13);
                int i15 = i13 + i12;
                ((us.XbU7b.RFQ3AA8) hicDZW.yxejkub()).zPJpxWz.uTIfLNK0(jArr, i15);
                i13 = i15 + i12;
            }
            return new MY3jR(i11, i12, jArr, iArr);
        }

        @Override // p638us.N1vNRFSd
        public HicDZW rjljd6i(p638us.XbU7b xbU7b, p638us.XbU7b xbU7b2) {
            return new HicDZW.LNd998w(this, xbU7b, xbU7b2);
        }

        @Override // p638us.N1vNRFSd
        public p638us.XbU7b uYRSwDm(BigInteger bigInteger) {
            if (bigInteger != null && bigInteger.signum() >= 0) {
                int iBitLength = bigInteger.bitLength();
                int i10 = this.zPJpxWz;
                if (iBitLength <= i10) {
                    int i11 = this.q1ORKN;
                    int i12 = this.uTIfLNK0;
                    return new us.XbU7b.RFQ3AA8(i10, (i11 | i12) == 0 ? new int[]{this.qLLw0g} : new int[]{this.qLLw0g, i11, i12}, new U080F(bigInteger));
                }
            }
            throw new IllegalArgumentException("x value invalid in F2m field element");
        }

        public boolean ydGaB1bU() {
            return this.q1ORKN == 0 && this.uTIfLNK0 == 0;
        }

        @Override // p638us.N1vNRFSd
        public N1vNRFSd zDWsfFRp() {
            return new C2289N1vNRFSd(this.zPJpxWz, this.qLLw0g, this.q1ORKN, this.uTIfLNK0, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl);
        }

        @Override // p638us.N1vNRFSd
        public HicDZW zPJpxWz(p638us.XbU7b xbU7b, p638us.XbU7b xbU7b2, p638us.XbU7b[] xbU7bArr) {
            return new HicDZW.LNd998w(this, xbU7b, xbU7b2, xbU7bArr);
        }

        public C2289N1vNRFSd(int i10, int i11, int i12, int i13, p638us.XbU7b xbU7b, p638us.XbU7b xbU7b2, BigInteger bigInteger, BigInteger bigInteger2) {
            super(i10, i11, i12, i13);
            this.zPJpxWz = i10;
            this.qLLw0g = i11;
            this.q1ORKN = i12;
            this.uTIfLNK0 = i13;
            this.zDWsfFRp = bigInteger;
            this.ivfTYNl = bigInteger2;
            this.uYRSwDm = new HicDZW.LNd998w(this, null, null);
            this.aXYSYCVY = xbU7b;
            this.eLbhX59K = xbU7b2;
            this.osx7Pl0E = 6;
        }

        public C2289N1vNRFSd(int i10, int i11, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
            this(i10, i11, 0, 0, bigInteger, bigInteger2, bigInteger3, bigInteger4);
        }
    }

    public static abstract class RFQ3AA8 extends N1vNRFSd {
        public RFQ3AA8(BigInteger bigInteger) {
            super(Bs.AAnYcst.aXYSYCVY(bigInteger));
        }

        public static BigInteger egsKh(SecureRandom secureRandom, BigInteger bigInteger) {
            while (true) {
                BigInteger bigIntegerIvfTYNl = wt.AAnYcst.ivfTYNl(bigInteger.bitLength(), secureRandom);
                if (bigIntegerIvfTYNl.signum() > 0 && bigIntegerIvfTYNl.compareTo(bigInteger) < 0) {
                    return bigIntegerIvfTYNl;
                }
            }
        }

        @Override // p638us.N1vNRFSd
        public boolean eTQUrp(BigInteger bigInteger) {
            return bigInteger != null && bigInteger.signum() >= 0 && bigInteger.compareTo(oyaOvpOs().aXYSYCVY()) < 0;
        }

        @Override // p638us.N1vNRFSd
        public p638us.XbU7b gA0EO(SecureRandom secureRandom) {
            BigInteger bigIntegerAXYSYCVY = oyaOvpOs().aXYSYCVY();
            return uYRSwDm(egsKh(secureRandom, bigIntegerAXYSYCVY)).zPJpxWz(uYRSwDm(egsKh(secureRandom, bigIntegerAXYSYCVY)));
        }

        @Override // p638us.N1vNRFSd
        public HicDZW q1ORKN(int i10, BigInteger bigInteger) {
            p638us.XbU7b xbU7bUYRSwDm = uYRSwDm(bigInteger);
            p638us.XbU7b xbU7bUYRSwDm2 = xbU7bUYRSwDm.yxejkub().eszJ2B0a(this.aXYSYCVY).zPJpxWz(xbU7bUYRSwDm).eszJ2B0a(this.eLbhX59K).uYRSwDm();
            if (xbU7bUYRSwDm2 == null) {
                throw new IllegalArgumentException("Invalid point compression");
            }
            if (xbU7bUYRSwDm2.rtsRj() != (i10 == 1)) {
                xbU7bUYRSwDm2 = xbU7bUYRSwDm2.uTIfLNK0();
            }
            return rjljd6i(xbU7bUYRSwDm, xbU7bUYRSwDm2);
        }
    }

    public static class XbU7b extends RFQ3AA8 {
        public static final Set q1ORKN = Collections.synchronizedSet(new HashSet());
        public static final wt.AAnYcst.MY3jR uTIfLNK0 = new wt.AAnYcst.MY3jR();
        public HicDZW.N1vNRFSd qLLw0g;
        public BigInteger rjljd6i;
        public BigInteger zPJpxWz;

        public XbU7b(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5) {
            this(bigInteger, bigInteger2, bigInteger3, bigInteger4, bigInteger5, false);
        }

        @Override // p638us.N1vNRFSd
        public HicDZW bsO5Vo() {
            return this.qLLw0g;
        }

        @Override // p638us.N1vNRFSd
        public boolean fk0tr(int i10) {
            return i10 == 0 || i10 == 1 || i10 == 2 || i10 == 4;
        }

        @Override // p638us.N1vNRFSd
        public HicDZW mK94T(HicDZW hicDZW) {
            int iJAM6dcNA;
            return (this == hicDZW.rjljd6i() || jAM6dcNA() != 2 || hicDZW.n84TFkA9() || !((iJAM6dcNA = hicDZW.rjljd6i().jAM6dcNA()) == 2 || iJAM6dcNA == 3 || iJAM6dcNA == 4)) ? super.mK94T(hicDZW) : new HicDZW.N1vNRFSd(this, uYRSwDm(hicDZW.aXYSYCVY.oyaOvpOs()), uYRSwDm(hicDZW.eLbhX59K.oyaOvpOs()), new p638us.XbU7b[]{uYRSwDm(hicDZW.zDWsfFRp[0].oyaOvpOs())});
        }

        @Override // p638us.N1vNRFSd
        public int n84TFkA9() {
            return this.rjljd6i.bitLength();
        }

        @Override // p638us.N1vNRFSd
        public HicDZW rjljd6i(p638us.XbU7b xbU7b, p638us.XbU7b xbU7b2) {
            return new HicDZW.N1vNRFSd(this, xbU7b, xbU7b2);
        }

        @Override // p638us.N1vNRFSd
        public p638us.XbU7b uYRSwDm(BigInteger bigInteger) {
            if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(this.rjljd6i) >= 0) {
                throw new IllegalArgumentException("x value invalid for Fp field element");
            }
            return new us.XbU7b.LNd998w(this.rjljd6i, this.zPJpxWz, bigInteger);
        }

        @Override // p638us.N1vNRFSd
        public N1vNRFSd zDWsfFRp() {
            return new XbU7b(this.rjljd6i, this.zPJpxWz, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl);
        }

        @Override // p638us.N1vNRFSd
        public HicDZW zPJpxWz(p638us.XbU7b xbU7b, p638us.XbU7b xbU7b2, p638us.XbU7b[] xbU7bArr) {
            return new HicDZW.N1vNRFSd(this, xbU7b, xbU7b2, xbU7bArr);
        }

        public XbU7b(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5, boolean z10) {
            super(bigInteger);
            if (z10) {
                this.rjljd6i = bigInteger;
                q1ORKN.add(bigInteger);
            } else {
                if (!q1ORKN.contains(bigInteger)) {
                    wt.AAnYcst.MY3jR mY3jR = uTIfLNK0;
                    if (!mY3jR.aXYSYCVY(bigInteger)) {
                        int iAXYSYCVY = U080F.aXYSYCVY("org.bouncycastle.ec.fp_max_size", 1042);
                        int iAXYSYCVY2 = U080F.aXYSYCVY("org.bouncycastle.ec.fp_certainty", 100);
                        int iBitLength = bigInteger.bitLength();
                        if (iAXYSYCVY < iBitLength) {
                            throw new IllegalArgumentException("Fp q value out of range");
                        }
                        if (p608ts.MY3jR.eLbhX59K(bigInteger) || !p608ts.MY3jR.osx7Pl0E(bigInteger, Gyx10a.zDWsfFRp(), N1vNRFSd.c1pvtY(iBitLength, iAXYSYCVY2))) {
                            throw new IllegalArgumentException("Fp q value not prime");
                        }
                        mY3jR.eszJ2B0a(bigInteger);
                    }
                }
                this.rjljd6i = bigInteger;
            }
            this.zPJpxWz = us.XbU7b.LNd998w.n84TFkA9(bigInteger);
            this.qLLw0g = new HicDZW.N1vNRFSd(this, null, null);
            this.aXYSYCVY = uYRSwDm(bigInteger2);
            this.eLbhX59K = uYRSwDm(bigInteger3);
            this.zDWsfFRp = bigInteger4;
            this.ivfTYNl = bigInteger5;
            this.osx7Pl0E = 4;
        }

        public XbU7b(BigInteger bigInteger, BigInteger bigInteger2, p638us.XbU7b xbU7b, p638us.XbU7b xbU7b2, BigInteger bigInteger3, BigInteger bigInteger4) {
            super(bigInteger);
            this.rjljd6i = bigInteger;
            this.zPJpxWz = bigInteger2;
            this.qLLw0g = new HicDZW.N1vNRFSd(this, null, null);
            this.aXYSYCVY = xbU7b;
            this.eLbhX59K = xbU7b2;
            this.zDWsfFRp = bigInteger3;
            this.ivfTYNl = bigInteger4;
            this.osx7Pl0E = 4;
        }
    }

    public N1vNRFSd(Bs.MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }

    public static int c1pvtY(int i10, int i11) {
        if (i10 >= 1536) {
            if (i11 <= 100) {
                return 3;
            }
            if (i11 <= 128) {
                return 4;
            }
            return ((i11 - 127) / 2) + 4;
        }
        if (i10 >= 1024) {
            if (i11 <= 100) {
                return 4;
            }
            if (i11 <= 112) {
                return 5;
            }
            return ((i11 - 111) / 2) + 5;
        }
        if (i10 < 512) {
            if (i11 <= 80) {
                return 40;
            }
            return ((i11 - 79) / 2) + 40;
        }
        if (i11 <= 80) {
            return 5;
        }
        if (i11 <= 100) {
            return 7;
        }
        return ((i11 - 99) / 2) + 7;
    }

    public void aXYSYCVY(HicDZW hicDZW) {
        if (hicDZW == null || this != hicDZW.rjljd6i()) {
            throw new IllegalArgumentException("'point' must be non-null and on this curve");
        }
    }

    public abstract HicDZW bsO5Vo();

    public GU39Hcg dUI84() {
        p755ys.MY3jR mY3jR = this.dUI84;
        return mY3jR instanceof p755ys.LNd998w ? new SFMiYa(this, (p755ys.LNd998w) mY3jR) : new Jg4Z0Io9();
    }

    public BigInteger eImdmIyv() {
        return this.zDWsfFRp;
    }

    public void eLbhX59K(HicDZW[] hicDZWArr, int i10, int i11) {
        if (hicDZWArr == null) {
            throw new IllegalArgumentException("'points' cannot be null");
        }
        if (i10 < 0 || i11 < 0 || i10 > hicDZWArr.length - i11) {
            throw new IllegalArgumentException("invalid range specified for 'points'");
        }
        for (int i12 = 0; i12 < i11; i12++) {
            HicDZW hicDZW = hicDZWArr[i10 + i12];
            if (hicDZW != null && this != hicDZW.rjljd6i()) {
                throw new IllegalArgumentException("'points' entries must be null or on this curve");
            }
        }
    }

    public abstract boolean eTQUrp(BigInteger bigInteger);

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof N1vNRFSd) && uTIfLNK0((N1vNRFSd) obj);
        }
        return true;
    }

    public abstract boolean fk0tr(int i10);

    public abstract p638us.XbU7b gA0EO(SecureRandom secureRandom);

    public int hashCode() {
        return (oyaOvpOs().hashCode() ^ HicDZW.eLbhX59K(yxejkub().oyaOvpOs().hashCode(), 8)) ^ HicDZW.eLbhX59K(mTWLV().oyaOvpOs().hashCode(), 16);
    }

    public synchronized LNd998w ivfTYNl() {
        return new LNd998w(this.osx7Pl0E, this.dUI84, this.oZ7qYn);
    }

    public int jAM6dcNA() {
        return this.osx7Pl0E;
    }

    public Gyx10a jdF33N(HicDZW hicDZW, String str, VI3TfJlk vI3TfJlk) {
        Hashtable hashtable;
        Gyx10a gyx10aEszJ2B0a;
        aXYSYCVY(hicDZW);
        synchronized (hicDZW) {
            try {
                hashtable = hicDZW.ivfTYNl;
                if (hashtable == null) {
                    hashtable = new Hashtable(4);
                    hicDZW.ivfTYNl = hashtable;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        synchronized (hashtable) {
            try {
                Gyx10a gyx10a = (Gyx10a) hashtable.get(str);
                gyx10aEszJ2B0a = vI3TfJlk.eszJ2B0a(gyx10a);
                if (gyx10aEszJ2B0a != gyx10a) {
                    hashtable.put(str, gyx10aEszJ2B0a);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return gyx10aEszJ2B0a;
    }

    public HicDZW mK94T(HicDZW hicDZW) {
        if (this == hicDZW.rjljd6i()) {
            return hicDZW;
        }
        if (hicDZW.n84TFkA9()) {
            return bsO5Vo();
        }
        HicDZW hicDZWETQUrp = hicDZW.eTQUrp();
        return oZ7qYn(hicDZWETQUrp.rJCQt16().oyaOvpOs(), hicDZWETQUrp.jAM6dcNA().oyaOvpOs());
    }

    public p638us.XbU7b mTWLV() {
        return this.eLbhX59K;
    }

    public abstract int n84TFkA9();

    public void nyeBEo(HicDZW[] hicDZWArr) {
        wtGiK9b(hicDZWArr, 0, hicDZWArr.length, null);
    }

    public HicDZW oZ7qYn(BigInteger bigInteger, BigInteger bigInteger2) {
        return rjljd6i(uYRSwDm(bigInteger), uYRSwDm(bigInteger2));
    }

    public W7Cnq5 osx7Pl0E(HicDZW[] hicDZWArr, int i10, int i11) {
        int iN84TFkA9 = (n84TFkA9() + 7) >>> 3;
        byte[] bArr = new byte[i11 * iN84TFkA9 * 2];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            HicDZW hicDZW = hicDZWArr[i10 + i13];
            byte[] byteArray = hicDZW.uYRSwDm().oyaOvpOs().toByteArray();
            byte[] byteArray2 = hicDZW.yxejkub().oyaOvpOs().toByteArray();
            int i14 = 1;
            int i15 = byteArray.length > iN84TFkA9 ? 1 : 0;
            int length = byteArray.length - i15;
            if (byteArray2.length <= iN84TFkA9) {
                i14 = 0;
            }
            int length2 = byteArray2.length - i14;
            int i16 = i12 + iN84TFkA9;
            System.arraycopy(byteArray, i15, bArr, i16 - length, length);
            i12 = i16 + iN84TFkA9;
            System.arraycopy(byteArray2, i14, bArr, i12 - length2, length2);
        }
        return new MY3jR(i11, iN84TFkA9, bArr);
    }

    public Bs.MY3jR oyaOvpOs() {
        return this.eszJ2B0a;
    }

    public abstract HicDZW q1ORKN(int i10, BigInteger bigInteger);

    public HicDZW qLLw0g(byte[] bArr) {
        HicDZW hicDZWBsO5Vo;
        int iN84TFkA9 = (n84TFkA9() + 7) / 8;
        byte b10 = bArr[0];
        if (b10 != 0) {
            if (b10 == 2 || b10 == 3) {
                if (bArr.length != iN84TFkA9 + 1) {
                    throw new IllegalArgumentException("Incorrect length for compressed encoding");
                }
                hicDZWBsO5Vo = q1ORKN(b10 & 1, wt.AAnYcst.rjljd6i(bArr, 1, iN84TFkA9));
                if (!hicDZWBsO5Vo.oyaOvpOs(true, true)) {
                    throw new IllegalArgumentException("Invalid point");
                }
            } else if (b10 != 4) {
                if (b10 != 6 && b10 != 7) {
                    throw new IllegalArgumentException("Invalid point encoding 0x" + Integer.toString(b10, 16));
                }
                if (bArr.length != (iN84TFkA9 * 2) + 1) {
                    throw new IllegalArgumentException("Incorrect length for hybrid encoding");
                }
                BigInteger bigIntegerRjljd6i = wt.AAnYcst.rjljd6i(bArr, 1, iN84TFkA9);
                BigInteger bigIntegerRjljd6i2 = wt.AAnYcst.rjljd6i(bArr, iN84TFkA9 + 1, iN84TFkA9);
                if (bigIntegerRjljd6i2.testBit(0) != (b10 == 7)) {
                    throw new IllegalArgumentException("Inconsistent Y coordinate in hybrid encoding");
                }
                hicDZWBsO5Vo = z3luKc(bigIntegerRjljd6i, bigIntegerRjljd6i2);
            } else {
                if (bArr.length != (iN84TFkA9 * 2) + 1) {
                    throw new IllegalArgumentException("Incorrect length for uncompressed encoding");
                }
                hicDZWBsO5Vo = z3luKc(wt.AAnYcst.rjljd6i(bArr, 1, iN84TFkA9), wt.AAnYcst.rjljd6i(bArr, iN84TFkA9 + 1, iN84TFkA9));
            }
        } else {
            if (bArr.length != 1) {
                throw new IllegalArgumentException("Incorrect length for infinity encoding");
            }
            hicDZWBsO5Vo = bsO5Vo();
        }
        if (b10 == 0 || !hicDZWBsO5Vo.n84TFkA9()) {
            return hicDZWBsO5Vo;
        }
        throw new IllegalArgumentException("Invalid infinity encoding");
    }

    public BigInteger rJCQt16() {
        return this.ivfTYNl;
    }

    public abstract HicDZW rjljd6i(p638us.XbU7b xbU7b, p638us.XbU7b xbU7b2);

    public p755ys.MY3jR rtsRj() {
        return this.dUI84;
    }

    public GU39Hcg sMxPLer() {
        if (this.oZ7qYn == null) {
            this.oZ7qYn = dUI84();
        }
        return this.oZ7qYn;
    }

    public boolean uTIfLNK0(N1vNRFSd n1vNRFSd) {
        if (this != n1vNRFSd) {
            return n1vNRFSd != null && oyaOvpOs().equals(n1vNRFSd.oyaOvpOs()) && yxejkub().oyaOvpOs().equals(n1vNRFSd.yxejkub().oyaOvpOs()) && mTWLV().oyaOvpOs().equals(n1vNRFSd.mTWLV().oyaOvpOs());
        }
        return true;
    }

    public abstract p638us.XbU7b uYRSwDm(BigInteger bigInteger);

    public void wtGiK9b(HicDZW[] hicDZWArr, int i10, int i11, p638us.XbU7b xbU7b) {
        eLbhX59K(hicDZWArr, i10, i11);
        int iJAM6dcNA = jAM6dcNA();
        if (iJAM6dcNA == 0 || iJAM6dcNA == 5) {
            if (xbU7b != null) {
                throw new IllegalArgumentException("'iso' not valid for affine coordinates");
            }
            return;
        }
        p638us.XbU7b[] xbU7bArr = new p638us.XbU7b[i11];
        int[] iArr = new int[i11];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            int i14 = i10 + i13;
            HicDZW hicDZW = hicDZWArr[i14];
            if (hicDZW != null && (xbU7b != null || !hicDZW.bsO5Vo())) {
                xbU7bArr[i12] = hicDZW.rtsRj(0);
                iArr[i12] = i14;
                i12++;
            }
        }
        if (i12 == 0) {
            return;
        }
        p638us.RFQ3AA8.mTWLV(xbU7bArr, 0, i12, xbU7b);
        for (int i15 = 0; i15 < i12; i15++) {
            int i16 = iArr[i15];
            hicDZWArr[i16] = hicDZWArr[i16].nyeBEo(xbU7bArr[i15]);
        }
    }

    public p638us.XbU7b yxejkub() {
        return this.aXYSYCVY;
    }

    public HicDZW z3luKc(BigInteger bigInteger, BigInteger bigInteger2) {
        HicDZW hicDZWOZ7qYn = oZ7qYn(bigInteger, bigInteger2);
        if (hicDZWOZ7qYn.sMxPLer()) {
            return hicDZWOZ7qYn;
        }
        throw new IllegalArgumentException("Invalid point coordinates");
    }

    public abstract N1vNRFSd zDWsfFRp();

    public abstract HicDZW zPJpxWz(p638us.XbU7b xbU7b, p638us.XbU7b xbU7b2, p638us.XbU7b[] xbU7bArr);
}
