package muq3905x;

import com.google.android.exoplayer2.ANa7XE;
import com.google.android.exoplayer2.LzHtV;
import com.google.android.exoplayer2.S9Hj6Bxi;
import com.paytm.network.utils.RedirectTrail;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZQB7k implements LksRT6, ay2txtgj.GMtmhHQ.AAnYcst {
    public byte[] bBHqyf;
    public boolean ca3iT;
    public final Db8eU7XV fdmP9GD;
    public final ay2txtgj.I1KGSb0S gmzPK;
    public final LzHtV i2VlO;
    public final ay2txtgj.NUIvmoc njNibPNp;
    public final long pz7TsV;
    public final ay2txtgj.SFMiYa.MY3jR vo5p9AUA;
    public final EY5bX.MY3jR xINpNt2d;
    public int xnFvJEz;
    public final ay2txtgj.ItX6BnZf zYD7SXW6;
    public final boolean zigsCJW;
    public final ArrayList vskcqLTQ = new ArrayList();
    public final ay2txtgj.GMtmhHQ dNE3s = new ay2txtgj.GMtmhHQ("SingleSampleMediaPeriod");

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst implements FsJiNjAN {
        public boolean aXYSYCVY;
        public int eszJ2B0a;

        public AAnYcst() {
        }

        @Override // muq3905x.FsJiNjAN
        public void aXYSYCVY() throws IOException {
            ZQB7k zQB7k = ZQB7k.this;
            if (zQB7k.zigsCJW) {
                return;
            }
            zQB7k.dNE3s.zPJpxWz();
        }

        @Override // muq3905x.FsJiNjAN
        public int eLbhX59K(ANa7XE aNa7XE, btej7.W7Cnq5 w7Cnq5, int i10) {
            ivfTYNl();
            ZQB7k zQB7k = ZQB7k.this;
            boolean z10 = zQB7k.ca3iT;
            if (z10 && zQB7k.bBHqyf == null) {
                this.eszJ2B0a = 2;
            }
            int i11 = this.eszJ2B0a;
            if (i11 == 2) {
                w7Cnq5.rjljd6i(4);
                return -4;
            }
            if ((i10 & 2) != 0 || i11 == 0) {
                aNa7XE.aXYSYCVY = zQB7k.i2VlO;
                this.eszJ2B0a = 1;
                return -5;
            }
            if (!z10) {
                return -3;
            }
            t3jmd7k.MY3jR.ivfTYNl(zQB7k.bBHqyf);
            w7Cnq5.rjljd6i(1);
            w7Cnq5.xINpNt2d = 0L;
            if ((i10 & 4) == 0) {
                w7Cnq5.oyaOvpOs(ZQB7k.this.xnFvJEz);
                ByteBuffer byteBuffer = w7Cnq5.gmzPK;
                ZQB7k zQB7k2 = ZQB7k.this;
                byteBuffer.put(zQB7k2.bBHqyf, 0, zQB7k2.xnFvJEz);
            }
            if ((i10 & 1) == 0) {
                this.eszJ2B0a = 2;
            }
            return -4;
        }

        @Override // muq3905x.FsJiNjAN
        public boolean eszJ2B0a() {
            return ZQB7k.this.ca3iT;
        }

        public final void ivfTYNl() {
            if (this.aXYSYCVY) {
                return;
            }
            ZQB7k.this.xINpNt2d.oZ7qYn(t3jmd7k.XR9Xco.rjljd6i(ZQB7k.this.i2VlO.ca3iT), ZQB7k.this.i2VlO, 0, null, 0L);
            this.aXYSYCVY = true;
        }

        public void osx7Pl0E() {
            if (this.eszJ2B0a == 2) {
                this.eszJ2B0a = 1;
            }
        }

        @Override // muq3905x.FsJiNjAN
        public int zDWsfFRp(long j10) {
            ivfTYNl();
            if (j10 <= 0 || this.eszJ2B0a == 2) {
                return 0;
            }
            this.eszJ2B0a = 2;
            return 1;
        }
    }

    public ZQB7k(ay2txtgj.NUIvmoc nUIvmoc, ay2txtgj.SFMiYa.MY3jR mY3jR, ay2txtgj.I1KGSb0S i1KGSb0S, LzHtV lzHtV, long j10, ay2txtgj.ItX6BnZf itX6BnZf, EY5bX.MY3jR mY3jR2, boolean z10) {
        this.njNibPNp = nUIvmoc;
        this.vo5p9AUA = mY3jR;
        this.gmzPK = i1KGSb0S;
        this.i2VlO = lzHtV;
        this.pz7TsV = j10;
        this.zYD7SXW6 = itX6BnZf;
        this.xINpNt2d = mY3jR2;
        this.zigsCJW = z10;
        this.fdmP9GD = new Db8eU7XV(new DrXCNOo9(lzHtV));
    }

    @Override // muq3905x.LksRT6, muq3905x.Kuh1mAB7
    public long aXYSYCVY() {
        return this.ca3iT ? Long.MIN_VALUE : 0L;
    }

    @Override // ay2txtgj.GMtmhHQ.AAnYcst
    /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
    public void zPJpxWz(RFQ3AA8 rfq3aa8, long j10, long j11, boolean z10) {
        ay2txtgj.RNKsLmd rNKsLmd = rfq3aa8.eLbhX59K;
        JmXmcSi jmXmcSi = new JmXmcSi(rfq3aa8.eszJ2B0a, rfq3aa8.aXYSYCVY, rNKsLmd.mTWLV(), rNKsLmd.rJCQt16(), j10, j11, rNKsLmd.yxejkub());
        this.zYD7SXW6.eszJ2B0a(rfq3aa8.eszJ2B0a);
        this.xINpNt2d.zPJpxWz(jmXmcSi, 1, -1, null, 0, null, 0L, this.pz7TsV);
    }

    @Override // muq3905x.LksRT6, muq3905x.Kuh1mAB7
    public boolean eszJ2B0a(long j10) {
        if (this.ca3iT || this.dNE3s.rjljd6i() || this.dNE3s.oZ7qYn()) {
            return false;
        }
        ay2txtgj.SFMiYa sFMiYaEszJ2B0a = this.vo5p9AUA.eszJ2B0a();
        ay2txtgj.I1KGSb0S i1KGSb0S = this.gmzPK;
        if (i1KGSb0S != null) {
            sFMiYaEszJ2B0a.zDWsfFRp(i1KGSb0S);
        }
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.njNibPNp, sFMiYaEszJ2B0a);
        this.xINpNt2d.mTWLV(new JmXmcSi(rfq3aa8.eszJ2B0a, this.njNibPNp, this.dNE3s.uYRSwDm(rfq3aa8, this, this.zYD7SXW6.aXYSYCVY(1))), 1, -1, this.i2VlO, 0, null, 0L, this.pz7TsV);
        return true;
    }

    @Override // muq3905x.LksRT6, muq3905x.Kuh1mAB7
    public boolean ivfTYNl() {
        return this.dNE3s.rjljd6i();
    }

    @Override // muq3905x.LksRT6
    public Db8eU7XV mTWLV() {
        return this.fdmP9GD;
    }

    @Override // muq3905x.LksRT6
    public void oZ7qYn(LksRT6.MY3jR mY3jR, long j10) {
        mY3jR.dUI84(this);
    }

    @Override // muq3905x.LksRT6
    public long qLLw0g() {
        return -9223372036854775807L;
    }

    public void rJCQt16() {
        this.dNE3s.q1ORKN();
    }

    @Override // muq3905x.LksRT6
    public long rjljd6i(long j10) {
        for (int i10 = 0; i10 < this.vskcqLTQ.size(); i10++) {
            ((AAnYcst) this.vskcqLTQ.get(i10)).osx7Pl0E();
        }
        return j10;
    }

    @Override // ay2txtgj.GMtmhHQ.AAnYcst
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void q1ORKN(RFQ3AA8 rfq3aa8, long j10, long j11) {
        this.xnFvJEz = (int) rfq3aa8.eLbhX59K.yxejkub();
        this.bBHqyf = (byte[]) t3jmd7k.MY3jR.ivfTYNl(rfq3aa8.zDWsfFRp);
        this.ca3iT = true;
        ay2txtgj.RNKsLmd rNKsLmd = rfq3aa8.eLbhX59K;
        JmXmcSi jmXmcSi = new JmXmcSi(rfq3aa8.eszJ2B0a, rfq3aa8.aXYSYCVY, rNKsLmd.mTWLV(), rNKsLmd.rJCQt16(), j10, j11, this.xnFvJEz);
        this.zYD7SXW6.eszJ2B0a(rfq3aa8.eszJ2B0a);
        this.xINpNt2d.q1ORKN(jmXmcSi, 1, -1, this.i2VlO, 0, null, 0L, this.pz7TsV);
    }

    @Override // ay2txtgj.GMtmhHQ.AAnYcst
    /* JADX INFO: renamed from: uYRSwDm, reason: merged with bridge method [inline-methods] */
    public ay2txtgj.GMtmhHQ.RFQ3AA8 jAM6dcNA(RFQ3AA8 rfq3aa8, long j10, long j11, IOException iOException, int i10) {
        ay2txtgj.GMtmhHQ.RFQ3AA8 rfq3aa8DUI84;
        ay2txtgj.RNKsLmd rNKsLmd = rfq3aa8.eLbhX59K;
        JmXmcSi jmXmcSi = new JmXmcSi(rfq3aa8.eszJ2B0a, rfq3aa8.aXYSYCVY, rNKsLmd.mTWLV(), rNKsLmd.rJCQt16(), j10, j11, rNKsLmd.yxejkub());
        long jELbhX59K = this.zYD7SXW6.eLbhX59K(new ay2txtgj.ItX6BnZf.MY3jR(jmXmcSi, new H8UuVVi(1, -1, this.i2VlO, 0, null, 0L, t3jmd7k.YcaGN.rD35B(this.pz7TsV)), iOException, i10));
        boolean z10 = jELbhX59K == -9223372036854775807L || i10 >= this.zYD7SXW6.aXYSYCVY(1);
        if (this.zigsCJW && z10) {
            t3jmd7k.O5Z56VT6.zPJpxWz("SingleSampleMediaPeriod", "Loading failed, treating as end-of-stream.", iOException);
            this.ca3iT = true;
            rfq3aa8DUI84 = ay2txtgj.GMtmhHQ.osx7Pl0E;
        } else {
            rfq3aa8DUI84 = jELbhX59K != -9223372036854775807L ? ay2txtgj.GMtmhHQ.dUI84(false, jELbhX59K) : ay2txtgj.GMtmhHQ.dUI84;
        }
        ay2txtgj.GMtmhHQ.RFQ3AA8 rfq3aa9 = rfq3aa8DUI84;
        boolean zELbhX59K = rfq3aa9.eLbhX59K();
        this.xINpNt2d.uYRSwDm(jmXmcSi, 1, -1, this.i2VlO, 0, null, 0L, this.pz7TsV, iOException, !zELbhX59K);
        if (!zELbhX59K) {
            this.zYD7SXW6.eszJ2B0a(rfq3aa8.eszJ2B0a);
        }
        return rfq3aa9;
    }

    @Override // muq3905x.LksRT6
    public long yxejkub(nr8mxeqi.Gyx10a[] gyx10aArr, boolean[] zArr, FsJiNjAN[] fsJiNjANArr, boolean[] zArr2, long j10) {
        for (int i10 = 0; i10 < gyx10aArr.length; i10++) {
            FsJiNjAN fsJiNjAN = fsJiNjANArr[i10];
            if (fsJiNjAN != null && (gyx10aArr[i10] == null || !zArr[i10])) {
                this.vskcqLTQ.remove(fsJiNjAN);
                fsJiNjANArr[i10] = null;
            }
            if (fsJiNjANArr[i10] == null && gyx10aArr[i10] != null) {
                AAnYcst aAnYcst = new AAnYcst();
                this.vskcqLTQ.add(aAnYcst);
                fsJiNjANArr[i10] = aAnYcst;
                zArr2[i10] = true;
            }
        }
        return j10;
    }

    @Override // muq3905x.LksRT6, muq3905x.Kuh1mAB7
    public long zDWsfFRp() {
        return (this.ca3iT || this.dNE3s.rjljd6i()) ? Long.MIN_VALUE : 0L;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements ay2txtgj.GMtmhHQ.N1vNRFSd {
        public final ay2txtgj.NUIvmoc aXYSYCVY;
        public final ay2txtgj.RNKsLmd eLbhX59K;
        public final long eszJ2B0a = JmXmcSi.eszJ2B0a();
        public byte[] zDWsfFRp;

        public RFQ3AA8(ay2txtgj.NUIvmoc nUIvmoc, ay2txtgj.SFMiYa sFMiYa) {
            this.aXYSYCVY = nUIvmoc;
            this.eLbhX59K = new ay2txtgj.RNKsLmd(sFMiYa);
        }

        @Override // ay2txtgj.GMtmhHQ.N1vNRFSd
        public void eszJ2B0a() {
            this.eLbhX59K.jAM6dcNA();
            try {
                this.eLbhX59K.aXYSYCVY(this.aXYSYCVY);
                int i10 = 0;
                while (i10 != -1) {
                    int iYxejkub = (int) this.eLbhX59K.yxejkub();
                    byte[] bArr = this.zDWsfFRp;
                    if (bArr == null) {
                        this.zDWsfFRp = new byte[RedirectTrail.MAX_SERIALIZED_LEN];
                    } else if (iYxejkub == bArr.length) {
                        this.zDWsfFRp = Arrays.copyOf(bArr, bArr.length * 2);
                    }
                    ay2txtgj.RNKsLmd rNKsLmd = this.eLbhX59K;
                    byte[] bArr2 = this.zDWsfFRp;
                    i10 = rNKsLmd.read(bArr2, iYxejkub, bArr2.length - iYxejkub);
                }
            } finally {
                ay2txtgj.Gyx10a.eszJ2B0a(this.eLbhX59K);
            }
        }

        @Override // ay2txtgj.GMtmhHQ.N1vNRFSd
        public void eLbhX59K() {
        }
    }

    @Override // muq3905x.LksRT6
    public void oyaOvpOs() {
    }

    @Override // muq3905x.LksRT6, muq3905x.Kuh1mAB7
    public void eLbhX59K(long j10) {
    }

    @Override // muq3905x.LksRT6
    public void n84TFkA9(long j10, boolean z10) {
    }

    @Override // muq3905x.LksRT6
    public long rtsRj(long j10, S9Hj6Bxi s9Hj6Bxi) {
        return j10;
    }
}
