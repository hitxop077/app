package muq3905x;

import android.os.Looper;
import com.google.android.exoplayer2.FgkUs1;
import com.google.android.exoplayer2.HUx1xD;
import w071tq0.CPitRVD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class O0DWnU extends muq3905x.MY3jR implements UvR31Td.AAnYcst {
    public boolean jAM6dcNA;
    public long mTWLV;
    public final HUx1xD oZ7qYn;
    public final com.google.android.exoplayer2.drm.XbU7b q1ORKN;
    public final RNKsLmd.MY3jR qLLw0g;
    public boolean rJCQt16;
    public final HUx1xD.GU39Hcg rjljd6i;
    public ay2txtgj.I1KGSb0S rtsRj;
    public final ay2txtgj.ItX6BnZf uTIfLNK0;
    public final int uYRSwDm;
    public boolean yxejkub;
    public final ay2txtgj.SFMiYa.MY3jR zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements IMpOqqn.MY3jR {
        public RNKsLmd.MY3jR aXYSYCVY;
        public Object dUI84;
        public zy642j.Gyx10a eLbhX59K;
        public final ay2txtgj.SFMiYa.MY3jR eszJ2B0a;
        public int ivfTYNl;
        public String osx7Pl0E;
        public ay2txtgj.ItX6BnZf zDWsfFRp;

        public AAnYcst(ay2txtgj.SFMiYa.MY3jR mY3jR, final l1vhbl.VVpVRy vVpVRy) {
            this(mY3jR, new RNKsLmd.MY3jR() { // from class: muq3905x.QLaNltKD
                @Override // muq3905x.RNKsLmd.MY3jR
                public final RNKsLmd eszJ2B0a(CPitRVD cPitRVD) {
                    return O0DWnU.AAnYcst.zDWsfFRp(vVpVRy, cPitRVD);
                }
            });
        }

        public static /* synthetic */ RNKsLmd zDWsfFRp(l1vhbl.VVpVRy vVpVRy, CPitRVD cPitRVD) {
            return new RFQ3AA8(vVpVRy);
        }

        @Override // muq3905x.IMpOqqn.MY3jR
        /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
        public AAnYcst aXYSYCVY(ay2txtgj.ItX6BnZf itX6BnZf) {
            if (itX6BnZf == null) {
                itX6BnZf = new ay2txtgj.RkdvoZ();
            }
            this.zDWsfFRp = itX6BnZf;
            return this;
        }

        @Override // muq3905x.IMpOqqn.MY3jR
        /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
        public O0DWnU eLbhX59K(HUx1xD hUx1xD) {
            t3jmd7k.MY3jR.ivfTYNl(hUx1xD.vo5p9AUA);
            HUx1xD.GU39Hcg gU39Hcg = hUx1xD.vo5p9AUA;
            boolean z10 = false;
            boolean z11 = gU39Hcg.oZ7qYn == null && this.dUI84 != null;
            if (gU39Hcg.ivfTYNl == null && this.osx7Pl0E != null) {
                z10 = true;
            }
            if (z11 && z10) {
                hUx1xD = hUx1xD.aXYSYCVY().osx7Pl0E(this.dUI84).aXYSYCVY(this.osx7Pl0E).eszJ2B0a();
            } else if (z11) {
                hUx1xD = hUx1xD.aXYSYCVY().osx7Pl0E(this.dUI84).eszJ2B0a();
            } else if (z10) {
                hUx1xD = hUx1xD.aXYSYCVY().aXYSYCVY(this.osx7Pl0E).eszJ2B0a();
            }
            HUx1xD hUx1xD2 = hUx1xD;
            return new O0DWnU(hUx1xD2, this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K.eszJ2B0a(hUx1xD2), this.zDWsfFRp, this.ivfTYNl, null);
        }

        @Override // muq3905x.IMpOqqn.MY3jR
        /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
        public AAnYcst eszJ2B0a(zy642j.Gyx10a gyx10a) {
            if (gyx10a == null) {
                gyx10a = new com.google.android.exoplayer2.drm.RFQ3AA8();
            }
            this.eLbhX59K = gyx10a;
            return this;
        }

        public AAnYcst(ay2txtgj.SFMiYa.MY3jR mY3jR, RNKsLmd.MY3jR mY3jR2) {
            this(mY3jR, mY3jR2, new com.google.android.exoplayer2.drm.RFQ3AA8(), new ay2txtgj.RkdvoZ(), 1048576);
        }

        public AAnYcst(ay2txtgj.SFMiYa.MY3jR mY3jR, RNKsLmd.MY3jR mY3jR2, zy642j.Gyx10a gyx10a, ay2txtgj.ItX6BnZf itX6BnZf, int i10) {
            this.eszJ2B0a = mY3jR;
            this.aXYSYCVY = mY3jR2;
            this.eLbhX59K = gyx10a;
            this.zDWsfFRp = itX6BnZf;
            this.ivfTYNl = i10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends O5Z56VT6 {
        public MY3jR(O0DWnU o0DWnU, FgkUs1 fgkUs1) {
            super(fgkUs1);
        }

        @Override // muq3905x.O5Z56VT6, com.google.android.exoplayer2.FgkUs1
        public FgkUs1.AAnYcst qLLw0g(int i10, FgkUs1.AAnYcst aAnYcst, boolean z10) {
            super.qLLw0g(i10, aAnYcst, z10);
            aAnYcst.fdmP9GD = true;
            return aAnYcst;
        }

        @Override // muq3905x.O5Z56VT6, com.google.android.exoplayer2.FgkUs1
        public FgkUs1.LNd998w rtsRj(int i10, FgkUs1.LNd998w lNd998w, long j10) {
            super.rtsRj(i10, lNd998w, j10);
            lNd998w.ca3iT = true;
            return lNd998w;
        }
    }

    public /* synthetic */ O0DWnU(HUx1xD hUx1xD, ay2txtgj.SFMiYa.MY3jR mY3jR, RNKsLmd.MY3jR mY3jR2, com.google.android.exoplayer2.drm.XbU7b xbU7b, ay2txtgj.ItX6BnZf itX6BnZf, int i10, MY3jR mY3jR3) {
        this(hUx1xD, mY3jR, mY3jR2, xbU7b, itX6BnZf, i10);
    }

    @Override // muq3905x.IMpOqqn
    public HUx1xD aXYSYCVY() {
        return this.oZ7qYn;
    }

    @Override // muq3905x.MY3jR
    public void c1pvtY(ay2txtgj.I1KGSb0S i1KGSb0S) {
        this.rtsRj = i1KGSb0S;
        this.q1ORKN.dUI84();
        this.q1ORKN.eszJ2B0a((Looper) t3jmd7k.MY3jR.ivfTYNl(Looper.myLooper()), bsO5Vo());
        eTQUrp();
    }

    public final void eTQUrp() {
        FgkUs1 zTkvew3 = new ZTkvew3(this.mTWLV, this.rJCQt16, false, this.jAM6dcNA, null, this.oZ7qYn);
        if (this.yxejkub) {
            zTkvew3 = new MY3jR(this, zTkvew3);
        }
        eImdmIyv(zTkvew3);
    }

    @Override // muq3905x.IMpOqqn
    public LksRT6 eszJ2B0a(IMpOqqn.AAnYcst aAnYcst, ay2txtgj.AAnYcst aAnYcst2, long j10) {
        ay2txtgj.SFMiYa sFMiYaEszJ2B0a = this.zPJpxWz.eszJ2B0a();
        ay2txtgj.I1KGSb0S i1KGSb0S = this.rtsRj;
        if (i1KGSb0S != null) {
            sFMiYaEszJ2B0a.zDWsfFRp(i1KGSb0S);
        }
        return new UvR31Td(this.rjljd6i.eszJ2B0a, sFMiYaEszJ2B0a, this.qLLw0g.eszJ2B0a(bsO5Vo()), this.q1ORKN, rJCQt16(aAnYcst), this.uTIfLNK0, rtsRj(aAnYcst), this, aAnYcst2, this.rjljd6i.ivfTYNl, this.uYRSwDm);
    }

    @Override // muq3905x.MY3jR
    public void mK94T() {
        this.q1ORKN.release();
    }

    @Override // muq3905x.IMpOqqn
    public void oZ7qYn(LksRT6 lksRT6) {
        ((UvR31Td) lksRT6).akPTh9t();
    }

    @Override // muq3905x.UvR31Td.AAnYcst
    public void qLLw0g(long j10, boolean z10, boolean z11) {
        if (j10 == -9223372036854775807L) {
            j10 = this.mTWLV;
        }
        if (!this.yxejkub && this.mTWLV == j10 && this.rJCQt16 == z10 && this.jAM6dcNA == z11) {
            return;
        }
        this.mTWLV = j10;
        this.rJCQt16 = z10;
        this.jAM6dcNA = z11;
        this.yxejkub = false;
        eTQUrp();
    }

    public O0DWnU(HUx1xD hUx1xD, ay2txtgj.SFMiYa.MY3jR mY3jR, RNKsLmd.MY3jR mY3jR2, com.google.android.exoplayer2.drm.XbU7b xbU7b, ay2txtgj.ItX6BnZf itX6BnZf, int i10) {
        this.rjljd6i = (HUx1xD.GU39Hcg) t3jmd7k.MY3jR.ivfTYNl(hUx1xD.vo5p9AUA);
        this.oZ7qYn = hUx1xD;
        this.zPJpxWz = mY3jR;
        this.qLLw0g = mY3jR2;
        this.q1ORKN = xbU7b;
        this.uTIfLNK0 = itX6BnZf;
        this.uYRSwDm = i10;
        this.yxejkub = true;
        this.mTWLV = -9223372036854775807L;
    }

    @Override // muq3905x.IMpOqqn
    public void osx7Pl0E() {
    }
}
