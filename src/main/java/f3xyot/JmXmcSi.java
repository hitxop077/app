package f3xyot;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class JmXmcSi implements RFQ3AA8, bdf11f7.MY3jR.AAnYcst {
    public final boolean aXYSYCVY;
    public final bdf11f7.MY3jR dUI84;
    public final List eLbhX59K = new ArrayList();
    public final String eszJ2B0a;
    public final bdf11f7.MY3jR ivfTYNl;
    public final bdf11f7.MY3jR osx7Pl0E;
    public final gvghbx0k.AXWzg4r.MY3jR zDWsfFRp;

    public JmXmcSi(qj7xas.AAnYcst aAnYcst, gvghbx0k.AXWzg4r aXWzg4r) {
        this.eszJ2B0a = aXWzg4r.eLbhX59K();
        this.aXYSYCVY = aXWzg4r.dUI84();
        this.zDWsfFRp = aXWzg4r.osx7Pl0E();
        bdf11f7.LNd998w lNd998wEszJ2B0a = aXWzg4r.ivfTYNl().eszJ2B0a();
        this.ivfTYNl = lNd998wEszJ2B0a;
        bdf11f7.LNd998w lNd998wEszJ2B0a2 = aXWzg4r.aXYSYCVY().eszJ2B0a();
        this.osx7Pl0E = lNd998wEszJ2B0a2;
        bdf11f7.LNd998w lNd998wEszJ2B0a3 = aXWzg4r.zDWsfFRp().eszJ2B0a();
        this.dUI84 = lNd998wEszJ2B0a3;
        aAnYcst.rjljd6i(lNd998wEszJ2B0a);
        aAnYcst.rjljd6i(lNd998wEszJ2B0a2);
        aAnYcst.rjljd6i(lNd998wEszJ2B0a3);
        lNd998wEszJ2B0a.eszJ2B0a(this);
        lNd998wEszJ2B0a2.eszJ2B0a(this);
        lNd998wEszJ2B0a3.eszJ2B0a(this);
    }

    public bdf11f7.MY3jR eLbhX59K() {
        return this.osx7Pl0E;
    }

    public void eszJ2B0a(bdf11f7.MY3jR.AAnYcst aAnYcst) {
        this.eLbhX59K.add(aAnYcst);
    }

    @Override // bdf11f7.MY3jR.AAnYcst
    public void osx7Pl0E() {
        for (int i10 = 0; i10 < this.eLbhX59K.size(); i10++) {
            ((bdf11f7.MY3jR.AAnYcst) this.eLbhX59K.get(i10)).osx7Pl0E();
        }
    }

    public boolean qLLw0g() {
        return this.aXYSYCVY;
    }

    public bdf11f7.MY3jR rjljd6i() {
        return this.ivfTYNl;
    }

    public bdf11f7.MY3jR zDWsfFRp() {
        return this.dUI84;
    }

    public gvghbx0k.AXWzg4r.MY3jR zPJpxWz() {
        return this.zDWsfFRp;
    }

    @Override // f3xyot.RFQ3AA8
    public void dUI84(List list, List list2) {
    }
}
