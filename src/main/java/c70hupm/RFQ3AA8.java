package c70hupm;

import nxhfvpq.GU39Hcg;
import vdb0zgj.LNd998w;
import vdb0zgj.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class RFQ3AA8 implements AAnYcst, LNd998w {
    public int aXYSYCVY;
    public Object dUI84;
    public GU39Hcg eLbhX59K;
    public final N1vNRFSd eszJ2B0a;
    public int zDWsfFRp = -1;
    public int ivfTYNl = -1;
    public float osx7Pl0E = 0.0f;

    public RFQ3AA8(N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = n1vNRFSd;
    }

    @Override // vdb0zgj.LNd998w
    public void aXYSYCVY(nxhfvpq.N1vNRFSd n1vNRFSd) {
        if (n1vNRFSd instanceof GU39Hcg) {
            this.eLbhX59K = (GU39Hcg) n1vNRFSd;
        } else {
            this.eLbhX59K = null;
        }
    }

    @Override // c70hupm.AAnYcst
    public void apply() {
        this.eLbhX59K.mdZSo(this.aXYSYCVY);
        int i10 = this.zDWsfFRp;
        if (i10 != -1) {
            this.eLbhX59K.hdY4U1I(i10);
            return;
        }
        int i11 = this.ivfTYNl;
        if (i11 != -1) {
            this.eLbhX59K.q621agW(i11);
        } else {
            this.eLbhX59K.wsnPLH(this.osx7Pl0E);
        }
    }

    public RFQ3AA8 dUI84(Object obj) {
        this.zDWsfFRp = this.eszJ2B0a.zDWsfFRp(obj);
        this.ivfTYNl = -1;
        this.osx7Pl0E = 0.0f;
        return this;
    }

    @Override // vdb0zgj.LNd998w
    public void eLbhX59K(Object obj) {
        this.dUI84 = obj;
    }

    @Override // c70hupm.AAnYcst, vdb0zgj.LNd998w
    public nxhfvpq.N1vNRFSd eszJ2B0a() {
        if (this.eLbhX59K == null) {
            this.eLbhX59K = new GU39Hcg();
        }
        return this.eLbhX59K;
    }

    @Override // vdb0zgj.LNd998w
    public Object getKey() {
        return this.dUI84;
    }

    public RFQ3AA8 ivfTYNl(Object obj) {
        this.zDWsfFRp = -1;
        this.ivfTYNl = this.eszJ2B0a.zDWsfFRp(obj);
        this.osx7Pl0E = 0.0f;
        return this;
    }

    public void osx7Pl0E(int i10) {
        this.aXYSYCVY = i10;
    }

    @Override // vdb0zgj.LNd998w
    public AAnYcst zDWsfFRp() {
        return null;
    }
}
