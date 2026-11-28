package muq3905x;

import android.net.Uri;
import android.os.Handler;
import com.google.android.exoplayer2.ANa7XE;
import com.google.android.exoplayer2.IGWlX;
import com.google.android.exoplayer2.LzHtV;
import com.google.android.exoplayer2.S9Hj6Bxi;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class UvR31Td implements LksRT6, l1vhbl.JQAVH, ay2txtgj.GMtmhHQ.AAnYcst, ay2txtgj.GMtmhHQ.XbU7b, BgOcqi.LNd998w {
    public static final Map kTQyJgB = f4bPf();
    public static final LzHtV qfNLGfG = new LzHtV.AAnYcst().rrOpSI("icy").pXVfQS("application/x-icy").gA0EO();
    public boolean aunfN;
    public l1vhbl.XR9Xco c7YX1WU9;
    public final RNKsLmd ca3iT;
    public final String dNE3s;
    public final com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR fdmP9GD;
    public final com.google.android.exoplayer2.drm.XbU7b gmzPK;
    public boolean gzG2nSGx;
    public boolean hPPIn;
    public final long i2VlO;
    public int iAc5tE;
    public boolean jac3rpKK;
    public boolean jjhZYMmG;
    public IcyHeaders lw3QOa;
    public N1vNRFSd lxTJQA;
    public boolean mmRtg;
    public boolean nhkrxQ;
    public final Uri njNibPNp;
    public final ay2txtgj.AAnYcst pz7TsV;
    public long rNBr2J6;
    public boolean tEbMphw;
    public final ay2txtgj.SFMiYa vo5p9AUA;
    public final AAnYcst vskcqLTQ;
    public int vzUOf;
    public boolean xDFeab8G;
    public final EY5bX.MY3jR xINpNt2d;
    public LksRT6.MY3jR ytgMq;
    public final ay2txtgj.ItX6BnZf zYD7SXW6;
    public final ay2txtgj.GMtmhHQ zigsCJW = new ay2txtgj.GMtmhHQ("ProgressiveMediaPeriod");
    public final t3jmd7k.W7Cnq5 bBHqyf = new t3jmd7k.W7Cnq5();
    public final Runnable xnFvJEz = new Runnable() { // from class: muq3905x.I1KGSb0S
        @Override // java.lang.Runnable
        public final void run() {
            this.njNibPNp.sVizei();
        }
    };
    public final Runnable cOkM2 = new Runnable() { // from class: muq3905x.UjGBKKw
        @Override // java.lang.Runnable
        public final void run() {
            UvR31Td.sMxPLer(this.njNibPNp);
        }
    };
    public final Handler sRtu3PUY = t3jmd7k.YcaGN.n84TFkA9();
    public LNd998w[] kEFka3 = new LNd998w[0];
    public BgOcqi[] qLTwSRg = new BgOcqi[0];
    public long gWHlGdCk = -9223372036854775807L;
    public long tsE7SX = -1;
    public long unpHX = -9223372036854775807L;
    public int egwiL = 1;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void qLLw0g(long j10, boolean z10, boolean z11);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public final boolean aXYSYCVY;
        public final int eszJ2B0a;

        public LNd998w(int i10, boolean z10) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = z10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && LNd998w.class == obj.getClass()) {
                LNd998w lNd998w = (LNd998w) obj;
                if (this.eszJ2B0a == lNd998w.eszJ2B0a && this.aXYSYCVY == lNd998w.aXYSYCVY) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.eszJ2B0a * 31) + (this.aXYSYCVY ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR implements ay2txtgj.GMtmhHQ.N1vNRFSd, AXWzg4r.MY3jR {
        public final Uri aXYSYCVY;
        public final ay2txtgj.RNKsLmd eLbhX59K;
        public final l1vhbl.JQAVH ivfTYNl;
        public volatile boolean oZ7qYn;
        public final t3jmd7k.W7Cnq5 osx7Pl0E;
        public l1vhbl.LksRT6 uTIfLNK0;
        public boolean uYRSwDm;
        public final RNKsLmd zDWsfFRp;
        public long zPJpxWz;
        public final l1vhbl.Jg4Z0Io9 dUI84 = new l1vhbl.Jg4Z0Io9();
        public boolean rjljd6i = true;
        public long q1ORKN = -1;
        public final long eszJ2B0a = JmXmcSi.eszJ2B0a();
        public ay2txtgj.NUIvmoc qLLw0g = zPJpxWz(0);

        public MY3jR(Uri uri, ay2txtgj.SFMiYa sFMiYa, RNKsLmd rNKsLmd, l1vhbl.JQAVH jqavh, t3jmd7k.W7Cnq5 w7Cnq5) {
            this.aXYSYCVY = uri;
            this.eLbhX59K = new ay2txtgj.RNKsLmd(sFMiYa);
            this.zDWsfFRp = rNKsLmd;
            this.ivfTYNl = jqavh;
            this.osx7Pl0E = w7Cnq5;
        }

        @Override // muq3905x.AXWzg4r.MY3jR
        public void aXYSYCVY(t3jmd7k.ZKBAd zKBAd) {
            long jMax = !this.uYRSwDm ? this.zPJpxWz : Math.max(UvR31Td.this.sgXstV(), this.zPJpxWz);
            int iEszJ2B0a = zKBAd.eszJ2B0a();
            l1vhbl.LksRT6 lksRT6 = (l1vhbl.LksRT6) t3jmd7k.MY3jR.ivfTYNl(this.uTIfLNK0);
            lksRT6.eLbhX59K(zKBAd, iEszJ2B0a);
            lksRT6.osx7Pl0E(jMax, 1, iEszJ2B0a, 0, null);
            this.uYRSwDm = true;
        }

        @Override // ay2txtgj.GMtmhHQ.N1vNRFSd
        public void eLbhX59K() {
            this.oZ7qYn = true;
        }

        /* JADX WARN: Bottom block not found for handler: all -> 0x0025 */
        @Override // ay2txtgj.GMtmhHQ.N1vNRFSd
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void eszJ2B0a() {
            /*
                Method dump skipped, instruction units count: 274
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: muq3905x.UvR31Td.MY3jR.eszJ2B0a():void");
        }

        public final void qLLw0g(long j10, long j11) {
            this.dUI84.eszJ2B0a = j10;
            this.zPJpxWz = j11;
            this.rjljd6i = true;
            this.uYRSwDm = false;
        }

        public final ay2txtgj.NUIvmoc zPJpxWz(long j10) {
            return new ay2txtgj.NUIvmoc.AAnYcst().oZ7qYn(this.aXYSYCVY).dUI84(j10).osx7Pl0E(UvR31Td.this.dNE3s).aXYSYCVY(6).ivfTYNl(UvR31Td.kTQyJgB).eszJ2B0a();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd {
        public final boolean[] aXYSYCVY;
        public final boolean[] eLbhX59K;
        public final Db8eU7XV eszJ2B0a;
        public final boolean[] zDWsfFRp;

        public N1vNRFSd(Db8eU7XV db8eU7XV, boolean[] zArr) {
            this.eszJ2B0a = db8eU7XV;
            this.aXYSYCVY = zArr;
            int i10 = db8eU7XV.njNibPNp;
            this.eLbhX59K = new boolean[i10];
            this.zDWsfFRp = new boolean[i10];
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 implements FsJiNjAN {
        public final int eszJ2B0a;

        public RFQ3AA8(int i10) {
            this.eszJ2B0a = i10;
        }

        @Override // muq3905x.FsJiNjAN
        public void aXYSYCVY() throws IOException {
            UvR31Td.this.yiLiUsMh(this.eszJ2B0a);
        }

        @Override // muq3905x.FsJiNjAN
        public int eLbhX59K(ANa7XE aNa7XE, btej7.W7Cnq5 w7Cnq5, int i10) {
            return UvR31Td.this.wZvYQ(this.eszJ2B0a, aNa7XE, w7Cnq5, i10);
        }

        @Override // muq3905x.FsJiNjAN
        public boolean eszJ2B0a() {
            return UvR31Td.this.fIz14cTt(this.eszJ2B0a);
        }

        @Override // muq3905x.FsJiNjAN
        public int zDWsfFRp(long j10) {
            return UvR31Td.this.dhljW(this.eszJ2B0a, j10);
        }
    }

    public UvR31Td(Uri uri, ay2txtgj.SFMiYa sFMiYa, RNKsLmd rNKsLmd, com.google.android.exoplayer2.drm.XbU7b xbU7b, com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR mY3jR, ay2txtgj.ItX6BnZf itX6BnZf, EY5bX.MY3jR mY3jR2, AAnYcst aAnYcst, ay2txtgj.AAnYcst aAnYcst2, String str, int i10) {
        this.njNibPNp = uri;
        this.vo5p9AUA = sFMiYa;
        this.gmzPK = xbU7b;
        this.fdmP9GD = mY3jR;
        this.zYD7SXW6 = itX6BnZf;
        this.xINpNt2d = mY3jR2;
        this.vskcqLTQ = aAnYcst;
        this.pz7TsV = aAnYcst2;
        this.dNE3s = str;
        this.i2VlO = i10;
        this.ca3iT = rNKsLmd;
    }

    public static Map f4bPf() {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        return Collections.unmodifiableMap(map);
    }

    public static /* synthetic */ void sMxPLer(UvR31Td uvR31Td) {
        if (uvR31Td.xDFeab8G) {
            return;
        }
        ((LksRT6.MY3jR) t3jmd7k.MY3jR.ivfTYNl(uvR31Td.ytgMq)).osx7Pl0E(uvR31Td);
    }

    public final boolean aNB31q() {
        return this.gWHlGdCk != -9223372036854775807L;
    }

    @Override // muq3905x.LksRT6, muq3905x.Kuh1mAB7
    public long aXYSYCVY() {
        long jSgXstV;
        egsKh();
        boolean[] zArr = this.lxTJQA.aXYSYCVY;
        if (this.jjhZYMmG) {
            return Long.MIN_VALUE;
        }
        if (aNB31q()) {
            return this.gWHlGdCk;
        }
        if (this.aunfN) {
            int length = this.qLTwSRg.length;
            jSgXstV = Long.MAX_VALUE;
            for (int i10 = 0; i10 < length; i10++) {
                if (zArr[i10] && !this.qLTwSRg[i10].wtGiK9b()) {
                    jSgXstV = Math.min(jSgXstV, this.qLTwSRg[i10].oyaOvpOs());
                }
            }
        } else {
            jSgXstV = Long.MAX_VALUE;
        }
        if (jSgXstV == LongCompanionObject.MAX_VALUE) {
            jSgXstV = sgXstV();
        }
        return jSgXstV == Long.MIN_VALUE ? this.rNBr2J6 : jSgXstV;
    }

    public void akPTh9t() {
        if (this.gzG2nSGx) {
            for (BgOcqi bgOcqi : this.qLTwSRg) {
                bgOcqi.ceTXybVl();
            }
        }
        this.zigsCJW.uTIfLNK0(this);
        this.sRtu3PUY.removeCallbacksAndMessages(null);
        this.ytgMq = null;
        this.xDFeab8G = true;
    }

    public final boolean baBvqf() {
        return this.tEbMphw || aNB31q();
    }

    @Override // ay2txtgj.GMtmhHQ.AAnYcst
    /* JADX INFO: renamed from: bzHsCEa, reason: merged with bridge method [inline-methods] */
    public void q1ORKN(MY3jR mY3jR, long j10, long j11) {
        l1vhbl.XR9Xco xR9Xco;
        if (this.unpHX == -9223372036854775807L && (xR9Xco = this.c7YX1WU9) != null) {
            boolean zZDWsfFRp = xR9Xco.zDWsfFRp();
            long jSgXstV = sgXstV();
            long j12 = jSgXstV == Long.MIN_VALUE ? 0L : jSgXstV + 10000;
            this.unpHX = j12;
            this.vskcqLTQ.qLLw0g(j12, zZDWsfFRp, this.jac3rpKK);
        }
        ay2txtgj.RNKsLmd rNKsLmd = mY3jR.eLbhX59K;
        JmXmcSi jmXmcSi = new JmXmcSi(mY3jR.eszJ2B0a, mY3jR.qLLw0g, rNKsLmd.mTWLV(), rNKsLmd.rJCQt16(), j10, j11, rNKsLmd.yxejkub());
        this.zYD7SXW6.eszJ2B0a(mY3jR.eszJ2B0a);
        this.xINpNt2d.q1ORKN(jmXmcSi, 1, -1, null, 0, null, mY3jR.zPJpxWz, this.unpHX);
        d3penA(mY3jR);
        this.jjhZYMmG = true;
        ((LksRT6.MY3jR) t3jmd7k.MY3jR.ivfTYNl(this.ytgMq)).osx7Pl0E(this);
    }

    public final boolean ceTXybVl(MY3jR mY3jR, int i10) {
        l1vhbl.XR9Xco xR9Xco;
        if (this.tsE7SX != -1 || ((xR9Xco = this.c7YX1WU9) != null && xR9Xco.rjljd6i() != -9223372036854775807L)) {
            this.iAc5tE = i10;
            return true;
        }
        if (this.gzG2nSGx && !baBvqf()) {
            this.mmRtg = true;
            return false;
        }
        this.tEbMphw = this.gzG2nSGx;
        this.rNBr2J6 = 0L;
        this.iAc5tE = 0;
        for (BgOcqi bgOcqi : this.qLTwSRg) {
            bgOcqi.sgXstV();
        }
        mY3jR.qLLw0g(0L, 0L);
        return true;
    }

    public final void d3penA(MY3jR mY3jR) {
        if (this.tsE7SX == -1) {
            this.tsE7SX = mY3jR.q1ORKN;
        }
    }

    @Override // muq3905x.BgOcqi.LNd998w
    public void dUI84(LzHtV lzHtV) {
        this.sRtu3PUY.post(this.xnFvJEz);
    }

    public int dhljW(int i10, long j10) throws Throwable {
        if (baBvqf()) {
            return 0;
        }
        m7KrVcu(i10);
        BgOcqi bgOcqi = this.qLTwSRg[i10];
        int iEImdmIyv = bgOcqi.eImdmIyv(j10, this.jjhZYMmG);
        bgOcqi.hOK23P5(iEImdmIyv);
        if (iEImdmIyv == 0) {
            rrOpSI(i10);
        }
        return iEImdmIyv;
    }

    public final void egsKh() {
        t3jmd7k.MY3jR.osx7Pl0E(this.gzG2nSGx);
        t3jmd7k.MY3jR.ivfTYNl(this.lxTJQA);
        t3jmd7k.MY3jR.ivfTYNl(this.c7YX1WU9);
    }

    @Override // muq3905x.LksRT6, muq3905x.Kuh1mAB7
    public boolean eszJ2B0a(long j10) {
        if (this.jjhZYMmG || this.zigsCJW.oZ7qYn() || this.mmRtg) {
            return false;
        }
        if (this.gzG2nSGx && this.vzUOf == 0) {
            return false;
        }
        boolean zIvfTYNl = this.bBHqyf.ivfTYNl();
        if (this.zigsCJW.rjljd6i()) {
            return zIvfTYNl;
        }
        pXVfQS();
        return true;
    }

    public boolean fIz14cTt(int i10) {
        return !baBvqf() && this.qLTwSRg[i10].jdF33N(this.jjhZYMmG);
    }

    @Override // ay2txtgj.GMtmhHQ.AAnYcst
    /* JADX INFO: renamed from: gOqrBax, reason: merged with bridge method [inline-methods] */
    public void zPJpxWz(MY3jR mY3jR, long j10, long j11, boolean z10) {
        ay2txtgj.RNKsLmd rNKsLmd = mY3jR.eLbhX59K;
        JmXmcSi jmXmcSi = new JmXmcSi(mY3jR.eszJ2B0a, mY3jR.qLLw0g, rNKsLmd.mTWLV(), rNKsLmd.rJCQt16(), j10, j11, rNKsLmd.yxejkub());
        this.zYD7SXW6.eszJ2B0a(mY3jR.eszJ2B0a);
        this.xINpNt2d.zPJpxWz(jmXmcSi, 1, -1, null, 0, null, mY3jR.zPJpxWz, this.unpHX);
        if (z10) {
            return;
        }
        d3penA(mY3jR);
        for (BgOcqi bgOcqi : this.qLTwSRg) {
            bgOcqi.sgXstV();
        }
        if (this.vzUOf > 0) {
            ((LksRT6.MY3jR) t3jmd7k.MY3jR.ivfTYNl(this.ytgMq)).osx7Pl0E(this);
        }
    }

    public void hOK23P5() throws IOException {
        this.zigsCJW.qLLw0g(this.zYD7SXW6.aXYSYCVY(this.egwiL));
    }

    public final void htsFy(l1vhbl.XR9Xco xR9Xco) {
        this.c7YX1WU9 = this.lw3QOa == null ? xR9Xco : new l1vhbl.XR9Xco.AAnYcst(-9223372036854775807L);
        this.unpHX = xR9Xco.rjljd6i();
        boolean z10 = this.tsE7SX == -1 && xR9Xco.rjljd6i() == -9223372036854775807L;
        this.jac3rpKK = z10;
        this.egwiL = z10 ? 7 : 1;
        this.vskcqLTQ.qLLw0g(this.unpHX, xR9Xco.zDWsfFRp(), this.jac3rpKK);
        if (this.gzG2nSGx) {
            return;
        }
        sVizei();
    }

    @Override // muq3905x.LksRT6, muq3905x.Kuh1mAB7
    public boolean ivfTYNl() {
        return this.zigsCJW.rjljd6i() && this.bBHqyf.zDWsfFRp();
    }

    @Override // ay2txtgj.GMtmhHQ.AAnYcst
    /* JADX INFO: renamed from: jNLC3lHE, reason: merged with bridge method [inline-methods] */
    public ay2txtgj.GMtmhHQ.RFQ3AA8 jAM6dcNA(MY3jR mY3jR, long j10, long j11, IOException iOException, int i10) {
        MY3jR mY3jR2;
        ay2txtgj.GMtmhHQ.RFQ3AA8 rfq3aa8DUI84;
        d3penA(mY3jR);
        ay2txtgj.RNKsLmd rNKsLmd = mY3jR.eLbhX59K;
        JmXmcSi jmXmcSi = new JmXmcSi(mY3jR.eszJ2B0a, mY3jR.qLLw0g, rNKsLmd.mTWLV(), rNKsLmd.rJCQt16(), j10, j11, rNKsLmd.yxejkub());
        long jELbhX59K = this.zYD7SXW6.eLbhX59K(new ay2txtgj.ItX6BnZf.MY3jR(jmXmcSi, new H8UuVVi(1, -1, null, 0, null, t3jmd7k.YcaGN.rD35B(mY3jR.zPJpxWz), t3jmd7k.YcaGN.rD35B(this.unpHX)), iOException, i10));
        if (jELbhX59K == -9223372036854775807L) {
            rfq3aa8DUI84 = ay2txtgj.GMtmhHQ.dUI84;
            mY3jR2 = mY3jR;
        } else {
            int iMyMyVU = myMyVU();
            mY3jR2 = mY3jR;
            rfq3aa8DUI84 = ceTXybVl(mY3jR2, iMyMyVU) ? ay2txtgj.GMtmhHQ.dUI84(iMyMyVU > this.iAc5tE, jELbhX59K) : ay2txtgj.GMtmhHQ.osx7Pl0E;
        }
        boolean zELbhX59K = rfq3aa8DUI84.eLbhX59K();
        this.xINpNt2d.uYRSwDm(jmXmcSi, 1, -1, null, 0, null, mY3jR2.zPJpxWz, this.unpHX, iOException, !zELbhX59K);
        if (!zELbhX59K) {
            this.zYD7SXW6.eszJ2B0a(mY3jR2.eszJ2B0a);
        }
        return rfq3aa8DUI84;
    }

    public final l1vhbl.LksRT6 kOOHmYh(LNd998w lNd998w) {
        int length = this.qLTwSRg.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (lNd998w.equals(this.kEFka3[i10])) {
                return this.qLTwSRg[i10];
            }
        }
        BgOcqi bgOcqiQLLw0g = BgOcqi.qLLw0g(this.pz7TsV, this.gmzPK, this.fdmP9GD);
        bgOcqiQLLw0g.rrOpSI(this);
        int i11 = length + 1;
        LNd998w[] lNd998wArr = (LNd998w[]) Arrays.copyOf(this.kEFka3, i11);
        lNd998wArr[length] = lNd998w;
        this.kEFka3 = (LNd998w[]) t3jmd7k.YcaGN.qLLw0g(lNd998wArr);
        BgOcqi[] bgOcqiArr = (BgOcqi[]) Arrays.copyOf(this.qLTwSRg, i11);
        bgOcqiArr[length] = bgOcqiQLLw0g;
        this.qLTwSRg = (BgOcqi[]) t3jmd7k.YcaGN.qLLw0g(bgOcqiArr);
        return bgOcqiQLLw0g;
    }

    public final void m7KrVcu(int i10) {
        egsKh();
        N1vNRFSd n1vNRFSd = this.lxTJQA;
        boolean[] zArr = n1vNRFSd.zDWsfFRp;
        if (zArr[i10]) {
            return;
        }
        LzHtV lzHtVELbhX59K = n1vNRFSd.eszJ2B0a.aXYSYCVY(i10).eLbhX59K(0);
        this.xINpNt2d.oZ7qYn(t3jmd7k.XR9Xco.rjljd6i(lzHtVELbhX59K.ca3iT), lzHtVELbhX59K, 0, null, this.rNBr2J6);
        zArr[i10] = true;
    }

    @Override // muq3905x.LksRT6
    public Db8eU7XV mTWLV() {
        egsKh();
        return this.lxTJQA.eszJ2B0a;
    }

    public final int myMyVU() {
        int iETQUrp = 0;
        for (BgOcqi bgOcqi : this.qLTwSRg) {
            iETQUrp += bgOcqi.eTQUrp();
        }
        return iETQUrp;
    }

    @Override // muq3905x.LksRT6
    public void n84TFkA9(long j10, boolean z10) {
        egsKh();
        if (aNB31q()) {
            return;
        }
        boolean[] zArr = this.lxTJQA.eLbhX59K;
        int length = this.qLTwSRg.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.qLTwSRg[i10].yxejkub(j10, z10, zArr[i10]);
        }
    }

    @Override // muq3905x.LksRT6
    public void oZ7qYn(LksRT6.MY3jR mY3jR, long j10) {
        this.ytgMq = mY3jR;
        this.bBHqyf.ivfTYNl();
        pXVfQS();
    }

    public final boolean oqgjooY(boolean[] zArr, long j10) {
        int length = this.qLTwSRg.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (!this.qLTwSRg[i10].fIz14cTt(j10, false) && (zArr[i10] || !this.aunfN)) {
                return false;
            }
        }
        return true;
    }

    @Override // l1vhbl.JQAVH
    public void osx7Pl0E(final l1vhbl.XR9Xco xR9Xco) {
        this.sRtu3PUY.post(new Runnable() { // from class: muq3905x.QChIE25g
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.htsFy(xR9Xco);
            }
        });
    }

    @Override // muq3905x.LksRT6
    public void oyaOvpOs() throws IOException {
        hOK23P5();
        if (this.jjhZYMmG && !this.gzG2nSGx) {
            throw IGWlX.createForMalformedContainer("Loading finished before preparation is complete.", null);
        }
    }

    public final void pXVfQS() {
        MY3jR mY3jR = new MY3jR(this.njNibPNp, this.vo5p9AUA, this.ca3iT, this, this.bBHqyf);
        if (this.gzG2nSGx) {
            t3jmd7k.MY3jR.osx7Pl0E(aNB31q());
            long j10 = this.unpHX;
            if (j10 != -9223372036854775807L && this.gWHlGdCk > j10) {
                this.jjhZYMmG = true;
                this.gWHlGdCk = -9223372036854775807L;
                return;
            }
            mY3jR.qLLw0g(((l1vhbl.XR9Xco) t3jmd7k.MY3jR.ivfTYNl(this.c7YX1WU9)).eLbhX59K(this.gWHlGdCk).eszJ2B0a.aXYSYCVY, this.gWHlGdCk);
            for (BgOcqi bgOcqi : this.qLTwSRg) {
                bgOcqi.sVizei(this.gWHlGdCk);
            }
            this.gWHlGdCk = -9223372036854775807L;
        }
        this.iAc5tE = myMyVU();
        this.xINpNt2d.mTWLV(new JmXmcSi(mY3jR.eszJ2B0a, mY3jR.qLLw0g, this.zigsCJW.uYRSwDm(mY3jR, this, this.zYD7SXW6.aXYSYCVY(this.egwiL))), 1, -1, null, 0, null, mY3jR.zPJpxWz, this.unpHX);
    }

    @Override // muq3905x.LksRT6
    public long qLLw0g() {
        if (!this.tEbMphw) {
            return -9223372036854775807L;
        }
        if (!this.jjhZYMmG && myMyVU() <= this.iAc5tE) {
            return -9223372036854775807L;
        }
        this.tEbMphw = false;
        return this.rNBr2J6;
    }

    @Override // l1vhbl.JQAVH
    public l1vhbl.LksRT6 rJCQt16(int i10, int i11) {
        return kOOHmYh(new LNd998w(i10, false));
    }

    @Override // muq3905x.LksRT6
    public long rjljd6i(long j10) {
        egsKh();
        boolean[] zArr = this.lxTJQA.aXYSYCVY;
        if (!this.c7YX1WU9.zDWsfFRp()) {
            j10 = 0;
        }
        int i10 = 0;
        this.tEbMphw = false;
        this.rNBr2J6 = j10;
        if (aNB31q()) {
            this.gWHlGdCk = j10;
            return j10;
        }
        if (this.egwiL == 7 || !oqgjooY(zArr, j10)) {
            this.mmRtg = false;
            this.gWHlGdCk = j10;
            this.jjhZYMmG = false;
            if (this.zigsCJW.rjljd6i()) {
                BgOcqi[] bgOcqiArr = this.qLTwSRg;
                int length = bgOcqiArr.length;
                while (i10 < length) {
                    bgOcqiArr[i10].mTWLV();
                    i10++;
                }
                this.zigsCJW.ivfTYNl();
                return j10;
            }
            this.zigsCJW.osx7Pl0E();
            BgOcqi[] bgOcqiArr2 = this.qLTwSRg;
            int length2 = bgOcqiArr2.length;
            while (i10 < length2) {
                bgOcqiArr2[i10].sgXstV();
                i10++;
            }
        }
        return j10;
    }

    public final void rrOpSI(int i10) {
        egsKh();
        boolean[] zArr = this.lxTJQA.aXYSYCVY;
        if (this.mmRtg && zArr[i10]) {
            if (this.qLTwSRg[i10].jdF33N(false)) {
                return;
            }
            this.gWHlGdCk = 0L;
            this.mmRtg = false;
            this.tEbMphw = true;
            this.rNBr2J6 = 0L;
            this.iAc5tE = 0;
            for (BgOcqi bgOcqi : this.qLTwSRg) {
                bgOcqi.sgXstV();
            }
            ((LksRT6.MY3jR) t3jmd7k.MY3jR.ivfTYNl(this.ytgMq)).osx7Pl0E(this);
        }
    }

    @Override // muq3905x.LksRT6
    public long rtsRj(long j10, S9Hj6Bxi s9Hj6Bxi) {
        egsKh();
        if (!this.c7YX1WU9.zDWsfFRp()) {
            return 0L;
        }
        l1vhbl.XR9Xco.MY3jR mY3jRELbhX59K = this.c7YX1WU9.eLbhX59K(j10);
        return s9Hj6Bxi.eszJ2B0a(j10, mY3jRELbhX59K.eszJ2B0a.eszJ2B0a, mY3jRELbhX59K.aXYSYCVY.eszJ2B0a);
    }

    public final void sVizei() {
        if (this.xDFeab8G || this.gzG2nSGx || !this.nhkrxQ || this.c7YX1WU9 == null) {
            return;
        }
        for (BgOcqi bgOcqi : this.qLTwSRg) {
            if (bgOcqi.mK94T() == null) {
                return;
            }
        }
        this.bBHqyf.eLbhX59K();
        int length = this.qLTwSRg.length;
        DrXCNOo9[] drXCNOo9Arr = new DrXCNOo9[length];
        boolean[] zArr = new boolean[length];
        for (int i10 = 0; i10 < length; i10++) {
            LzHtV lzHtVGA0EO = (LzHtV) t3jmd7k.MY3jR.ivfTYNl(this.qLTwSRg[i10].mK94T());
            String str = lzHtVGA0EO.ca3iT;
            boolean zQ1ORKN = t3jmd7k.XR9Xco.q1ORKN(str);
            boolean z10 = zQ1ORKN || t3jmd7k.XR9Xco.yxejkub(str);
            zArr[i10] = z10;
            this.aunfN = z10 | this.aunfN;
            IcyHeaders icyHeaders = this.lw3QOa;
            if (icyHeaders != null) {
                if (zQ1ORKN || this.kEFka3[i10].aXYSYCVY) {
                    Metadata metadata = lzHtVGA0EO.i2VlO;
                    lzHtVGA0EO = lzHtVGA0EO.aXYSYCVY().jNLC3lHE(metadata == null ? new Metadata(icyHeaders) : metadata.eszJ2B0a(icyHeaders)).gA0EO();
                }
                if (zQ1ORKN && lzHtVGA0EO.fdmP9GD == -1 && lzHtVGA0EO.vskcqLTQ == -1 && icyHeaders.njNibPNp != -1) {
                    lzHtVGA0EO = lzHtVGA0EO.aXYSYCVY().z3luKc(icyHeaders.njNibPNp).gA0EO();
                }
            }
            drXCNOo9Arr[i10] = new DrXCNOo9(Integer.toString(i10), lzHtVGA0EO.eLbhX59K(this.gmzPK.zDWsfFRp(lzHtVGA0EO)));
        }
        this.lxTJQA = new N1vNRFSd(new Db8eU7XV(drXCNOo9Arr), zArr);
        this.gzG2nSGx = true;
        ((LksRT6.MY3jR) t3jmd7k.MY3jR.ivfTYNl(this.ytgMq)).dUI84(this);
    }

    public final long sgXstV() {
        long jMax = Long.MIN_VALUE;
        for (BgOcqi bgOcqi : this.qLTwSRg) {
            jMax = Math.max(jMax, bgOcqi.oyaOvpOs());
        }
        return jMax;
    }

    @Override // ay2txtgj.GMtmhHQ.XbU7b
    public void uTIfLNK0() {
        for (BgOcqi bgOcqi : this.qLTwSRg) {
            bgOcqi.f4bPf();
        }
        this.ca3iT.release();
    }

    @Override // l1vhbl.JQAVH
    public void uYRSwDm() {
        this.nhkrxQ = true;
        this.sRtu3PUY.post(this.xnFvJEz);
    }

    public int wZvYQ(int i10, ANa7XE aNa7XE, btej7.W7Cnq5 w7Cnq5, int i11) {
        if (baBvqf()) {
            return -3;
        }
        m7KrVcu(i10);
        int iD3penA = this.qLTwSRg[i10].d3penA(aNa7XE, w7Cnq5, i11, this.jjhZYMmG);
        if (iD3penA == -3) {
            rrOpSI(i10);
        }
        return iD3penA;
    }

    public l1vhbl.LksRT6 ydGaB1bU() {
        return kOOHmYh(new LNd998w(0, true));
    }

    public void yiLiUsMh(int i10) throws IOException {
        this.qLTwSRg[i10].fk0tr();
        hOK23P5();
    }

    @Override // muq3905x.LksRT6
    public long yxejkub(nr8mxeqi.Gyx10a[] gyx10aArr, boolean[] zArr, FsJiNjAN[] fsJiNjANArr, boolean[] zArr2, long j10) {
        nr8mxeqi.Gyx10a gyx10a;
        egsKh();
        N1vNRFSd n1vNRFSd = this.lxTJQA;
        Db8eU7XV db8eU7XV = n1vNRFSd.eszJ2B0a;
        boolean[] zArr3 = n1vNRFSd.eLbhX59K;
        int i10 = this.vzUOf;
        int i11 = 0;
        for (int i12 = 0; i12 < gyx10aArr.length; i12++) {
            FsJiNjAN fsJiNjAN = fsJiNjANArr[i12];
            if (fsJiNjAN != null && (gyx10aArr[i12] == null || !zArr[i12])) {
                int i13 = ((RFQ3AA8) fsJiNjAN).eszJ2B0a;
                t3jmd7k.MY3jR.osx7Pl0E(zArr3[i13]);
                this.vzUOf--;
                zArr3[i13] = false;
                fsJiNjANArr[i12] = null;
            }
        }
        boolean z10 = !this.hPPIn ? j10 == 0 : i10 != 0;
        for (int i14 = 0; i14 < gyx10aArr.length; i14++) {
            if (fsJiNjANArr[i14] == null && (gyx10a = gyx10aArr[i14]) != null) {
                t3jmd7k.MY3jR.osx7Pl0E(gyx10a.length() == 1);
                t3jmd7k.MY3jR.osx7Pl0E(gyx10a.aXYSYCVY(0) == 0);
                int iELbhX59K = db8eU7XV.eLbhX59K(gyx10a.osx7Pl0E());
                t3jmd7k.MY3jR.osx7Pl0E(!zArr3[iELbhX59K]);
                this.vzUOf++;
                zArr3[iELbhX59K] = true;
                fsJiNjANArr[i14] = new RFQ3AA8(iELbhX59K);
                zArr2[i14] = true;
                if (!z10) {
                    BgOcqi bgOcqi = this.qLTwSRg[iELbhX59K];
                    z10 = (bgOcqi.fIz14cTt(j10, true) || bgOcqi.sMxPLer() == 0) ? false : true;
                }
            }
        }
        if (this.vzUOf == 0) {
            this.mmRtg = false;
            this.tEbMphw = false;
            if (this.zigsCJW.rjljd6i()) {
                BgOcqi[] bgOcqiArr = this.qLTwSRg;
                int length = bgOcqiArr.length;
                while (i11 < length) {
                    bgOcqiArr[i11].mTWLV();
                    i11++;
                }
                this.zigsCJW.ivfTYNl();
            } else {
                BgOcqi[] bgOcqiArr2 = this.qLTwSRg;
                int length2 = bgOcqiArr2.length;
                while (i11 < length2) {
                    bgOcqiArr2[i11].sgXstV();
                    i11++;
                }
            }
        } else if (z10) {
            j10 = rjljd6i(j10);
            while (i11 < fsJiNjANArr.length) {
                if (fsJiNjANArr[i11] != null) {
                    zArr2[i11] = true;
                }
                i11++;
            }
        }
        this.hPPIn = true;
        return j10;
    }

    @Override // muq3905x.LksRT6, muq3905x.Kuh1mAB7
    public long zDWsfFRp() {
        if (this.vzUOf == 0) {
            return Long.MIN_VALUE;
        }
        return aXYSYCVY();
    }

    @Override // muq3905x.LksRT6, muq3905x.Kuh1mAB7
    public void eLbhX59K(long j10) {
    }
}
