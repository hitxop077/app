package p276j0;

import p094d0.MY3jR;
import qszy7qz.GU39Hcg;
import qszy7qz.HicDZW;
import qszy7qz.JQAVH;
import qszy7qz.LNd998w;
import qszy7qz.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst {
    public static final MY3jR zDWsfFRp = MY3jR.ivfTYNl();
    public final Q.AAnYcst aXYSYCVY;
    public HicDZW eLbhX59K;
    public final String eszJ2B0a;

    public AAnYcst(Q.AAnYcst aAnYcst, String str) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = aAnYcst;
    }

    public void aXYSYCVY(p307k0.HicDZW hicDZW) {
        if (eszJ2B0a()) {
            this.eLbhX59K.aXYSYCVY(LNd998w.osx7Pl0E(hicDZW));
        } else {
            zDWsfFRp.zPJpxWz("Unable to dispatch event because Flg Transport is not available");
        }
    }

    public final boolean eszJ2B0a() {
        if (this.eLbhX59K == null) {
            JQAVH jqavh = (JQAVH) this.aXYSYCVY.get();
            if (jqavh != null) {
                this.eLbhX59K = jqavh.eszJ2B0a(this.eszJ2B0a, p307k0.HicDZW.class, RFQ3AA8.aXYSYCVY("proto"), new GU39Hcg() { // from class: j0.MY3jR
                    @Override // qszy7qz.GU39Hcg
                    public final Object apply(Object obj) {
                        return ((p307k0.HicDZW) obj).mTWLV();
                    }
                });
            } else {
                zDWsfFRp.zPJpxWz("Flg TransportFactory is not available at the moment");
            }
        }
        return this.eLbhX59K != null;
    }
}
