package vdb0zgj;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import nxhfvpq.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class N1vNRFSd {
    public static final Integer osx7Pl0E = 0;
    public int ivfTYNl;
    public final vdb0zgj.MY3jR zDWsfFRp;
    public HashMap eszJ2B0a = new HashMap();
    public HashMap aXYSYCVY = new HashMap();
    public HashMap eLbhX59K = new HashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        LEFT,
        RIGHT,
        START,
        END,
        TOP,
        BOTTOM
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        LEFT_TO_LEFT,
        LEFT_TO_RIGHT,
        RIGHT_TO_LEFT,
        RIGHT_TO_RIGHT,
        START_TO_START,
        START_TO_END,
        END_TO_START,
        END_TO_END,
        TOP_TO_TOP,
        TOP_TO_BOTTOM,
        BOTTOM_TO_TOP,
        BOTTOM_TO_BOTTOM,
        BASELINE_TO_BASELINE,
        BASELINE_TO_TOP,
        BASELINE_TO_BOTTOM,
        CENTER_HORIZONTALLY,
        CENTER_VERTICALLY,
        CIRCULAR_CONSTRAINT
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        HORIZONTAL_CHAIN,
        VERTICAL_CHAIN,
        ALIGN_HORIZONTALLY,
        ALIGN_VERTICALLY,
        BARRIER,
        LAYER,
        FLOW
    }

    public N1vNRFSd() {
        vdb0zgj.MY3jR mY3jR = new vdb0zgj.MY3jR(this);
        this.zDWsfFRp = mY3jR;
        this.ivfTYNl = 0;
        this.eszJ2B0a.put(osx7Pl0E, mY3jR);
    }

    public c70hupm.MY3jR aXYSYCVY(Object obj, AAnYcst aAnYcst) {
        vdb0zgj.MY3jR mY3jRELbhX59K = eLbhX59K(obj);
        if (mY3jRELbhX59K.zDWsfFRp() == null || !(mY3jRELbhX59K.zDWsfFRp() instanceof c70hupm.MY3jR)) {
            c70hupm.MY3jR mY3jR = new c70hupm.MY3jR(this);
            mY3jR.fIz14cTt(aAnYcst);
            mY3jRELbhX59K.nyeBEo(mY3jR);
        }
        return (c70hupm.MY3jR) mY3jRELbhX59K.zDWsfFRp();
    }

    public N1vNRFSd dUI84(vdb0zgj.AAnYcst aAnYcst) {
        return qLLw0g(aAnYcst);
    }

    public vdb0zgj.MY3jR eLbhX59K(Object obj) {
        LNd998w lNd998wIvfTYNl = (LNd998w) this.eszJ2B0a.get(obj);
        if (lNd998wIvfTYNl == null) {
            lNd998wIvfTYNl = ivfTYNl(obj);
            this.eszJ2B0a.put(obj, lNd998wIvfTYNl);
            lNd998wIvfTYNl.eLbhX59K(obj);
        }
        if (lNd998wIvfTYNl instanceof vdb0zgj.MY3jR) {
            return (vdb0zgj.MY3jR) lNd998wIvfTYNl;
        }
        return null;
    }

    public void eszJ2B0a(nxhfvpq.XbU7b xbU7b) {
        vdb0zgj.RFQ3AA8 rfq3aa8;
        JQAVH jqavhANB31q;
        JQAVH jqavhANB31q2;
        xbU7b.hykDcAq();
        this.zDWsfFRp.rJCQt16().osx7Pl0E(this, xbU7b, 0);
        this.zDWsfFRp.yxejkub().osx7Pl0E(this, xbU7b, 1);
        for (Object obj : this.aXYSYCVY.keySet()) {
            JQAVH jqavhANB31q3 = ((vdb0zgj.RFQ3AA8) this.aXYSYCVY.get(obj)).aNB31q();
            if (jqavhANB31q3 != null) {
                LNd998w lNd998wELbhX59K = (LNd998w) this.eszJ2B0a.get(obj);
                if (lNd998wELbhX59K == null) {
                    lNd998wELbhX59K = eLbhX59K(obj);
                }
                lNd998wELbhX59K.aXYSYCVY(jqavhANB31q3);
            }
        }
        for (Object obj2 : this.eszJ2B0a.keySet()) {
            LNd998w lNd998w = (LNd998w) this.eszJ2B0a.get(obj2);
            if (lNd998w != this.zDWsfFRp && (lNd998w.zDWsfFRp() instanceof vdb0zgj.RFQ3AA8) && (jqavhANB31q2 = ((vdb0zgj.RFQ3AA8) lNd998w.zDWsfFRp()).aNB31q()) != null) {
                LNd998w lNd998wELbhX59K2 = (LNd998w) this.eszJ2B0a.get(obj2);
                if (lNd998wELbhX59K2 == null) {
                    lNd998wELbhX59K2 = eLbhX59K(obj2);
                }
                lNd998wELbhX59K2.aXYSYCVY(jqavhANB31q2);
            }
        }
        Iterator it2 = this.eszJ2B0a.keySet().iterator();
        while (it2.hasNext()) {
            LNd998w lNd998w2 = (LNd998w) this.eszJ2B0a.get(it2.next());
            if (lNd998w2 != this.zDWsfFRp) {
                nxhfvpq.N1vNRFSd n1vNRFSdEszJ2B0a = lNd998w2.eszJ2B0a();
                n1vNRFSdEszJ2B0a.pfHToxF(lNd998w2.getKey().toString());
                n1vNRFSdEszJ2B0a.xtDvlagA(null);
                if (lNd998w2.zDWsfFRp() instanceof c70hupm.RFQ3AA8) {
                    lNd998w2.apply();
                }
                xbU7b.eLbhX59K(n1vNRFSdEszJ2B0a);
            } else {
                lNd998w2.aXYSYCVY(xbU7b);
            }
        }
        Iterator it3 = this.aXYSYCVY.keySet().iterator();
        while (it3.hasNext()) {
            vdb0zgj.RFQ3AA8 rfq3aa9 = (vdb0zgj.RFQ3AA8) this.aXYSYCVY.get(it3.next());
            if (rfq3aa9.aNB31q() != null) {
                Iterator it4 = rfq3aa9.qCP0O.iterator();
                while (it4.hasNext()) {
                    rfq3aa9.aNB31q().eLbhX59K(((LNd998w) this.eszJ2B0a.get(it4.next())).eszJ2B0a());
                }
                rfq3aa9.apply();
            } else {
                rfq3aa9.apply();
            }
        }
        Iterator it5 = this.eszJ2B0a.keySet().iterator();
        while (it5.hasNext()) {
            LNd998w lNd998w3 = (LNd998w) this.eszJ2B0a.get(it5.next());
            if (lNd998w3 != this.zDWsfFRp && (lNd998w3.zDWsfFRp() instanceof vdb0zgj.RFQ3AA8) && (jqavhANB31q = (rfq3aa8 = (vdb0zgj.RFQ3AA8) lNd998w3.zDWsfFRp()).aNB31q()) != null) {
                for (Object obj3 : rfq3aa8.qCP0O) {
                    LNd998w lNd998w4 = (LNd998w) this.eszJ2B0a.get(obj3);
                    if (lNd998w4 != null) {
                        jqavhANB31q.eLbhX59K(lNd998w4.eszJ2B0a());
                    } else if (obj3 instanceof LNd998w) {
                        jqavhANB31q.eLbhX59K(((LNd998w) obj3).eszJ2B0a());
                    } else {
                        PrintStream printStream = System.out;
                        Objects.toString(obj3);
                        printStream.getClass();
                    }
                }
                lNd998w3.apply();
            }
        }
        for (Object obj4 : this.eszJ2B0a.keySet()) {
            LNd998w lNd998w5 = (LNd998w) this.eszJ2B0a.get(obj4);
            lNd998w5.apply();
            nxhfvpq.N1vNRFSd n1vNRFSdEszJ2B0a2 = lNd998w5.eszJ2B0a();
            if (n1vNRFSdEszJ2B0a2 != null && obj4 != null) {
                n1vNRFSdEszJ2B0a2.yxejkub = obj4.toString();
            }
        }
    }

    public vdb0zgj.MY3jR ivfTYNl(Object obj) {
        return new vdb0zgj.MY3jR(this);
    }

    public void oZ7qYn(Object obj, Object obj2) {
        vdb0zgj.MY3jR mY3jRELbhX59K = eLbhX59K(obj);
        if (mY3jRELbhX59K != null) {
            mY3jRELbhX59K.gA0EO(obj2);
        }
    }

    public c70hupm.RFQ3AA8 osx7Pl0E(Object obj, int i10) {
        vdb0zgj.MY3jR mY3jRELbhX59K = eLbhX59K(obj);
        if (mY3jRELbhX59K.zDWsfFRp() == null || !(mY3jRELbhX59K.zDWsfFRp() instanceof c70hupm.RFQ3AA8)) {
            c70hupm.RFQ3AA8 rfq3aa8 = new c70hupm.RFQ3AA8(this);
            rfq3aa8.osx7Pl0E(i10);
            rfq3aa8.eLbhX59K(obj);
            mY3jRELbhX59K.nyeBEo(rfq3aa8);
        }
        return (c70hupm.RFQ3AA8) mY3jRELbhX59K.zDWsfFRp();
    }

    public void q1ORKN(String str, String str2) {
        ArrayList arrayList;
        vdb0zgj.MY3jR mY3jRELbhX59K = eLbhX59K(str);
        if (mY3jRELbhX59K != null) {
            mY3jRELbhX59K.jdF33N(str2);
            if (this.eLbhX59K.containsKey(str2)) {
                arrayList = (ArrayList) this.eLbhX59K.get(str2);
            } else {
                arrayList = new ArrayList();
                this.eLbhX59K.put(str2, arrayList);
            }
            arrayList.add(str);
        }
    }

    public N1vNRFSd qLLw0g(vdb0zgj.AAnYcst aAnYcst) {
        this.zDWsfFRp.wtGiK9b(aAnYcst);
        return this;
    }

    public LNd998w rjljd6i(Object obj) {
        return (LNd998w) this.eszJ2B0a.get(obj);
    }

    public N1vNRFSd uTIfLNK0(vdb0zgj.AAnYcst aAnYcst) {
        this.zDWsfFRp.fk0tr(aAnYcst);
        return this;
    }

    public c70hupm.RFQ3AA8 uYRSwDm(Object obj) {
        return osx7Pl0E(obj, 1);
    }

    public N1vNRFSd yxejkub(vdb0zgj.AAnYcst aAnYcst) {
        return uTIfLNK0(aAnYcst);
    }

    public int zDWsfFRp(Object obj) {
        if (obj instanceof Float) {
            return ((Float) obj).intValue();
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        return 0;
    }

    public void zPJpxWz() {
        this.aXYSYCVY.clear();
        this.eLbhX59K.clear();
    }
}
