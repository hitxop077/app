package rygu31;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class XbU7b implements LNd998w {
    public int dUI84;
    public int osx7Pl0E;
    public VI3TfJlk zDWsfFRp;
    public LNd998w eszJ2B0a = null;
    public boolean aXYSYCVY = false;
    public boolean eLbhX59K = false;
    public MY3jR ivfTYNl = MY3jR.UNKNOWN;
    public int oZ7qYn = 1;
    public W7Cnq5 rjljd6i = null;
    public boolean zPJpxWz = false;
    public List qLLw0g = new ArrayList();
    public List q1ORKN = new ArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public XbU7b(VI3TfJlk vI3TfJlk) {
        this.zDWsfFRp = vI3TfJlk;
    }

    public void aXYSYCVY(LNd998w lNd998w) {
        this.qLLw0g.add(lNd998w);
        if (this.zPJpxWz) {
            lNd998w.eszJ2B0a(lNd998w);
        }
    }

    public void eLbhX59K() {
        this.q1ORKN.clear();
        this.qLLw0g.clear();
        this.zPJpxWz = false;
        this.dUI84 = 0;
        this.eLbhX59K = false;
        this.aXYSYCVY = false;
    }

    @Override // rygu31.LNd998w
    public void eszJ2B0a(LNd998w lNd998w) {
        Iterator it2 = this.q1ORKN.iterator();
        while (it2.hasNext()) {
            if (!((XbU7b) it2.next()).zPJpxWz) {
                return;
            }
        }
        this.eLbhX59K = true;
        LNd998w lNd998w2 = this.eszJ2B0a;
        if (lNd998w2 != null) {
            lNd998w2.eszJ2B0a(this);
        }
        if (this.aXYSYCVY) {
            this.zDWsfFRp.eszJ2B0a(this);
            return;
        }
        XbU7b xbU7b = null;
        int i10 = 0;
        for (XbU7b xbU7b2 : this.q1ORKN) {
            if (!(xbU7b2 instanceof W7Cnq5)) {
                i10++;
                xbU7b = xbU7b2;
            }
        }
        if (xbU7b != null && i10 == 1 && xbU7b.zPJpxWz) {
            W7Cnq5 w7Cnq5 = this.rjljd6i;
            if (w7Cnq5 != null) {
                if (!w7Cnq5.zPJpxWz) {
                    return;
                } else {
                    this.osx7Pl0E = this.oZ7qYn * w7Cnq5.dUI84;
                }
            }
            zDWsfFRp(xbU7b.dUI84 + this.osx7Pl0E);
        }
        LNd998w lNd998w3 = this.eszJ2B0a;
        if (lNd998w3 != null) {
            lNd998w3.eszJ2B0a(this);
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.zDWsfFRp.aXYSYCVY.bsO5Vo());
        sb2.append(p497q7.SFMiYa.COLON);
        sb2.append(this.ivfTYNl);
        sb2.append("(");
        sb2.append(this.zPJpxWz ? Integer.valueOf(this.dUI84) : "unresolved");
        sb2.append(") <t=");
        sb2.append(this.q1ORKN.size());
        sb2.append(":d=");
        sb2.append(this.qLLw0g.size());
        sb2.append(">");
        return sb2.toString();
    }

    public void zDWsfFRp(int i10) {
        if (this.zPJpxWz) {
            return;
        }
        this.zPJpxWz = true;
        this.dUI84 = i10;
        for (LNd998w lNd998w : this.qLLw0g) {
            lNd998w.eszJ2B0a(lNd998w);
        }
    }
}
