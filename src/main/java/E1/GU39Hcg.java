package E1;

import C1.SFMiYa;
import android.content.Context;
import android.os.Handler;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public class GU39Hcg implements LNd998w.MY3jR, D1.RFQ3AA8 {
    public static GU39Hcg osx7Pl0E;
    public final D1.N1vNRFSd aXYSYCVY;
    public final D1.AAnYcst eLbhX59K;
    public float eszJ2B0a = 0.0f;
    public RFQ3AA8 ivfTYNl;
    public D1.LNd998w zDWsfFRp;

    public GU39Hcg(D1.N1vNRFSd n1vNRFSd, D1.AAnYcst aAnYcst) {
        this.aXYSYCVY = n1vNRFSd;
        this.eLbhX59K = aAnYcst;
    }

    public static GU39Hcg ivfTYNl() {
        if (osx7Pl0E == null) {
            osx7Pl0E = new GU39Hcg(new D1.N1vNRFSd(), new D1.AAnYcst());
        }
        return osx7Pl0E;
    }

    @Override // E1.LNd998w.MY3jR
    public void a(boolean z10) {
        if (z10) {
            I1.MY3jR.mTWLV().rJCQt16();
        } else {
            I1.MY3jR.mTWLV().yxejkub();
        }
    }

    public final RFQ3AA8 aXYSYCVY() {
        if (this.ivfTYNl == null) {
            this.ivfTYNl = RFQ3AA8.ivfTYNl();
        }
        return this.ivfTYNl;
    }

    public void dUI84() {
        I1.MY3jR.mTWLV().rtsRj();
        AAnYcst.uYRSwDm().uTIfLNK0();
        this.zDWsfFRp.ivfTYNl();
    }

    public void eLbhX59K(Context context) {
        this.zDWsfFRp = this.aXYSYCVY.eszJ2B0a(new Handler(), context, this.eLbhX59K.eszJ2B0a(), this);
    }

    @Override // D1.RFQ3AA8
    public void eszJ2B0a(float f10) {
        this.eszJ2B0a = f10;
        Iterator it2 = aXYSYCVY().eszJ2B0a().iterator();
        while (it2.hasNext()) {
            ((SFMiYa) it2.next()).n84TFkA9().aXYSYCVY(f10);
        }
    }

    public void osx7Pl0E() {
        AAnYcst.uYRSwDm().zDWsfFRp(this);
        AAnYcst.uYRSwDm().q1ORKN();
        I1.MY3jR.mTWLV().rJCQt16();
        this.zDWsfFRp.zDWsfFRp();
    }

    public float zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
