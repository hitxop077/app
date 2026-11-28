package Jt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class W7Cnq5 implements It.RFQ3AA8 {
    public It.LNd998w aXYSYCVY;
    public It.RFQ3AA8 dUI84;
    public MY3jR eLbhX59K;
    public It.GU39Hcg eszJ2B0a;
    public It.Bv3FS ivfTYNl;
    public It.N1vNRFSd oZ7qYn;
    public Object osx7Pl0E;
    public boolean qLLw0g;
    public JQAVH rjljd6i;
    public It.HicDZW zDWsfFRp;
    public HicDZW zPJpxWz;

    public W7Cnq5(It.LNd998w lNd998w, It.GU39Hcg gU39Hcg, MY3jR mY3jR, It.HicDZW hicDZW, It.Bv3FS bv3FS, Object obj, It.RFQ3AA8 rfq3aa8, boolean z10, JQAVH jqavh, HicDZW hicDZW2) {
        this.eszJ2B0a = gU39Hcg;
        this.aXYSYCVY = lNd998w;
        this.eLbhX59K = mY3jR;
        this.zDWsfFRp = hicDZW;
        this.ivfTYNl = bv3FS;
        this.osx7Pl0E = obj;
        this.dUI84 = rfq3aa8;
        this.qLLw0g = z10;
        this.rjljd6i = jqavh;
        this.zPJpxWz = hicDZW2;
    }

    @Override // It.RFQ3AA8
    public void aXYSYCVY(It.AAnYcst aAnYcst) {
        It.Bv3FS bv3FS = (It.Bv3FS) aAnYcst;
        if (bv3FS.osx7Pl0E() != null) {
            this.zPJpxWz.oyaOvpOs(bv3FS.osx7Pl0E().dUI84());
            this.zPJpxWz.rJCQt16(bv3FS.osx7Pl0E().ivfTYNl());
            this.zPJpxWz.n84TFkA9(bv3FS.osx7Pl0E().uYRSwDm());
            this.zPJpxWz.jAM6dcNA(bv3FS.osx7Pl0E().zDWsfFRp());
            this.zPJpxWz.uYRSwDm(this.zDWsfFRp.dUI84());
            this.zPJpxWz.rtsRj(bv3FS.osx7Pl0E().q1ORKN());
            this.zPJpxWz.eImdmIyv(Boolean.valueOf(bv3FS.osx7Pl0E().rJCQt16()));
            this.zPJpxWz.c1pvtY(Boolean.valueOf(bv3FS.osx7Pl0E().mTWLV()));
            this.zPJpxWz.sMxPLer(Boolean.valueOf(bv3FS.osx7Pl0E().yxejkub()));
            if (bv3FS.osx7Pl0E().oZ7qYn() != null) {
                this.zPJpxWz.mTWLV(bv3FS.osx7Pl0E().oZ7qYn().intValue());
            }
            if (bv3FS.osx7Pl0E().eLbhX59K() != null) {
                this.rjljd6i.eLbhX59K(bv3FS.osx7Pl0E().eLbhX59K());
                try {
                    this.eszJ2B0a.eszJ2B0a(bv3FS.osx7Pl0E().eLbhX59K());
                    if (this.zDWsfFRp.oyaOvpOs()) {
                        this.eszJ2B0a.clear();
                    }
                } catch (Rt.N1vNRFSd e10) {
                    try {
                        this.aXYSYCVY.rJCQt16();
                    } catch (Rt.AAnYcst unused) {
                    }
                    eszJ2B0a(aAnYcst, e10);
                    return;
                }
            }
        }
        this.ivfTYNl.aXYSYCVY.uYRSwDm(aAnYcst.eszJ2B0a(), null);
        this.ivfTYNl.aXYSYCVY.yxejkub();
        this.ivfTYNl.aXYSYCVY.jAM6dcNA(this.aXYSYCVY);
        if (this.qLLw0g) {
            this.eLbhX59K.gA0EO();
        }
        if (this.dUI84 != null) {
            this.ivfTYNl.zPJpxWz(this.osx7Pl0E);
            this.dUI84.aXYSYCVY(this.ivfTYNl);
        }
        if (this.oZ7qYn != null) {
            try {
                this.oZ7qYn.zDWsfFRp(this.qLLw0g, this.eLbhX59K.bsO5Vo()[this.eLbhX59K.n84TFkA9()].aXYSYCVY());
            } catch (Throwable unused2) {
            }
        }
    }

    public void eLbhX59K() {
        It.Bv3FS bv3FS = new It.Bv3FS(this.aXYSYCVY.getClientId());
        bv3FS.oZ7qYn(this);
        bv3FS.zPJpxWz(this);
        if (!this.aXYSYCVY.getClientId().equals("")) {
            this.eszJ2B0a.eszJ2B0a(this.aXYSYCVY.getClientId());
            if (this.zDWsfFRp.oyaOvpOs()) {
                this.eszJ2B0a.clear();
            }
        }
        try {
            this.eLbhX59K.mTWLV(this.zDWsfFRp, bv3FS);
        } catch (Rt.AAnYcst e10) {
            eszJ2B0a(bv3FS, e10);
        }
    }

    @Override // It.RFQ3AA8
    public void eszJ2B0a(It.AAnYcst aAnYcst, Throwable th2) {
        int length = this.eLbhX59K.bsO5Vo().length;
        int iN84TFkA9 = this.eLbhX59K.n84TFkA9() + 1;
        if (iN84TFkA9 < length) {
            this.eLbhX59K.ceTXybVl(iN84TFkA9);
            try {
                eLbhX59K();
                return;
            } catch (Rt.N1vNRFSd e10) {
                eszJ2B0a(aAnYcst, e10);
                return;
            }
        }
        this.ivfTYNl.aXYSYCVY.uYRSwDm(null, th2 instanceof Rt.AAnYcst ? (Rt.AAnYcst) th2 : new Rt.AAnYcst(th2));
        this.ivfTYNl.aXYSYCVY.yxejkub();
        this.ivfTYNl.aXYSYCVY.jAM6dcNA(this.aXYSYCVY);
        if (this.dUI84 != null) {
            this.ivfTYNl.zPJpxWz(this.osx7Pl0E);
            this.dUI84.eszJ2B0a(this.ivfTYNl, th2);
        }
    }

    public void zDWsfFRp(It.N1vNRFSd n1vNRFSd) {
        this.oZ7qYn = n1vNRFSd;
    }
}
