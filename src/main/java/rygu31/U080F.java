package rygu31;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class U080F {
    public static int dUI84;
    public int aXYSYCVY;
    public int zDWsfFRp;
    public ArrayList eszJ2B0a = new ArrayList();
    public boolean eLbhX59K = false;
    public ArrayList ivfTYNl = null;
    public int osx7Pl0E = -1;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR {
        public int aXYSYCVY;
        public int dUI84;
        public int eLbhX59K;
        public WeakReference eszJ2B0a;
        public int ivfTYNl;
        public int osx7Pl0E;
        public int zDWsfFRp;

        public MY3jR(nxhfvpq.N1vNRFSd n1vNRFSd, olb60wb.LNd998w lNd998w, int i10) {
            this.eszJ2B0a = new WeakReference(n1vNRFSd);
            this.aXYSYCVY = lNd998w.eImdmIyv(n1vNRFSd.sVizei);
            this.eLbhX59K = lNd998w.eImdmIyv(n1vNRFSd.m7KrVcu);
            this.zDWsfFRp = lNd998w.eImdmIyv(n1vNRFSd.rrOpSI);
            this.ivfTYNl = lNd998w.eImdmIyv(n1vNRFSd.hOK23P5);
            this.osx7Pl0E = lNd998w.eImdmIyv(n1vNRFSd.yiLiUsMh);
            this.dUI84 = i10;
        }
    }

    public U080F(int i10) {
        int i11 = dUI84;
        dUI84 = i11 + 1;
        this.aXYSYCVY = i11;
        this.zDWsfFRp = i10;
    }

    public void aXYSYCVY(ArrayList arrayList) {
        int size = this.eszJ2B0a.size();
        if (this.osx7Pl0E != -1 && size > 0) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                U080F u080f = (U080F) arrayList.get(i10);
                if (this.osx7Pl0E == u080f.aXYSYCVY) {
                    dUI84(this.zDWsfFRp, u080f);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public void dUI84(int i10, U080F u080f) {
        for (nxhfvpq.N1vNRFSd n1vNRFSd : this.eszJ2B0a) {
            u080f.eszJ2B0a(n1vNRFSd);
            if (i10 == 0) {
                n1vNRFSd.sxIF4R1 = u080f.eLbhX59K();
            } else {
                n1vNRFSd.hFmLjv = u080f.eLbhX59K();
            }
        }
        this.osx7Pl0E = u080f.aXYSYCVY;
    }

    public int eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean eszJ2B0a(nxhfvpq.N1vNRFSd n1vNRFSd) {
        if (this.eszJ2B0a.contains(n1vNRFSd)) {
            return false;
        }
        this.eszJ2B0a.add(n1vNRFSd);
        return true;
    }

    public final String ivfTYNl() {
        int i10 = this.zDWsfFRp;
        if (i10 == 0) {
            return "Horizontal";
        }
        if (i10 == 1) {
            return "Vertical";
        }
        return i10 == 2 ? "Both" : SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN;
    }

    public void oZ7qYn(boolean z10) {
        this.eLbhX59K = z10;
    }

    public int osx7Pl0E(olb60wb.LNd998w lNd998w, int i10) {
        if (this.eszJ2B0a.size() == 0) {
            return 0;
        }
        return zPJpxWz(lNd998w, this.eszJ2B0a, i10);
    }

    public void rjljd6i(int i10) {
        this.zDWsfFRp = i10;
    }

    public String toString() {
        String str = ivfTYNl() + " [" + this.aXYSYCVY + "] <";
        Iterator it2 = this.eszJ2B0a.iterator();
        while (it2.hasNext()) {
            str = str + " " + ((nxhfvpq.N1vNRFSd) it2.next()).bsO5Vo();
        }
        return str + " >";
    }

    public int zDWsfFRp() {
        return this.zDWsfFRp;
    }

    public final int zPJpxWz(olb60wb.LNd998w lNd998w, ArrayList arrayList, int i10) {
        int iEImdmIyv;
        int iEImdmIyv2;
        nxhfvpq.XbU7b xbU7b = (nxhfvpq.XbU7b) ((nxhfvpq.N1vNRFSd) arrayList.get(0)).ydGaB1bU();
        lNd998w.gA0EO();
        xbU7b.dUI84(lNd998w, false);
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            ((nxhfvpq.N1vNRFSd) arrayList.get(i11)).dUI84(lNd998w, false);
        }
        if (i10 == 0 && xbU7b.e0iijGfH > 0) {
            nxhfvpq.AAnYcst.aXYSYCVY(xbU7b, lNd998w, arrayList, 0);
        }
        if (i10 == 1 && xbU7b.fJF5ikJ > 0) {
            nxhfvpq.AAnYcst.aXYSYCVY(xbU7b, lNd998w, arrayList, 1);
        }
        try {
            lNd998w.eTQUrp();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        this.ivfTYNl = new ArrayList();
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            this.ivfTYNl.add(new MY3jR((nxhfvpq.N1vNRFSd) arrayList.get(i12), lNd998w, i10));
        }
        if (i10 == 0) {
            iEImdmIyv = lNd998w.eImdmIyv(xbU7b.sVizei);
            iEImdmIyv2 = lNd998w.eImdmIyv(xbU7b.rrOpSI);
            lNd998w.gA0EO();
        } else {
            iEImdmIyv = lNd998w.eImdmIyv(xbU7b.m7KrVcu);
            iEImdmIyv2 = lNd998w.eImdmIyv(xbU7b.hOK23P5);
            lNd998w.gA0EO();
        }
        return iEImdmIyv2 - iEImdmIyv;
    }
}
