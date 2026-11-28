package I1;

import C1.SFMiYa;
import E1.N1vNRFSd;
import H1.GU39Hcg;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes8.dex */
public class AAnYcst {
    public boolean rjljd6i;
    public final HashMap eszJ2B0a = new HashMap();
    public final HashMap aXYSYCVY = new HashMap();
    public final HashMap eLbhX59K = new HashMap();
    public final HashSet zDWsfFRp = new HashSet();
    public final HashSet ivfTYNl = new HashSet();
    public final HashSet osx7Pl0E = new HashSet();
    public final HashMap dUI84 = new HashMap();
    public final Map oZ7qYn = new WeakHashMap();

    public static class MY3jR {
        public final ArrayList aXYSYCVY = new ArrayList();
        public final N1vNRFSd eszJ2B0a;

        public MY3jR(N1vNRFSd n1vNRFSd, String str) {
            this.eszJ2B0a = n1vNRFSd;
            aXYSYCVY(str);
        }

        public void aXYSYCVY(String str) {
            this.aXYSYCVY.add(str);
        }

        public ArrayList eLbhX59K() {
            return this.aXYSYCVY;
        }

        public N1vNRFSd eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    public final String aXYSYCVY(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        if (osx7Pl0E(view).booleanValue()) {
            return "noWindowFocus";
        }
        HashSet hashSet = new HashSet();
        while (view != null) {
            String strEszJ2B0a = GU39Hcg.eszJ2B0a(view);
            if (strEszJ2B0a != null) {
                return strEszJ2B0a;
            }
            hashSet.add(view);
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        this.zDWsfFRp.addAll(hashSet);
        return null;
    }

    public String dUI84(String str) {
        return (String) this.dUI84.get(str);
    }

    public void eLbhX59K() {
        this.eszJ2B0a.clear();
        this.aXYSYCVY.clear();
        this.eLbhX59K.clear();
        this.zDWsfFRp.clear();
        this.ivfTYNl.clear();
        this.osx7Pl0E.clear();
        this.dUI84.clear();
        this.rjljd6i = false;
    }

    public View eszJ2B0a(String str) {
        return (View) this.eLbhX59K.get(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ivfTYNl(N1vNRFSd n1vNRFSd, SFMiYa sFMiYa) {
        View view = (View) n1vNRFSd.eLbhX59K().get();
        if (view == null) {
            return;
        }
        MY3jR mY3jR = (MY3jR) this.aXYSYCVY.get(view);
        if (mY3jR != null) {
            mY3jR.aXYSYCVY(sFMiYa.zDWsfFRp());
        } else {
            this.aXYSYCVY.put(view, new MY3jR(n1vNRFSd, sFMiYa.zDWsfFRp()));
        }
    }

    public HashSet oZ7qYn() {
        return this.osx7Pl0E;
    }

    public final Boolean osx7Pl0E(View view) {
        if (view.hasWindowFocus()) {
            this.oZ7qYn.remove(view);
            return Boolean.FALSE;
        }
        if (this.oZ7qYn.containsKey(view)) {
            return (Boolean) this.oZ7qYn.get(view);
        }
        Map map = this.oZ7qYn;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    public void q1ORKN() {
        this.rjljd6i = true;
    }

    public String qLLw0g(View view) {
        if (this.eszJ2B0a.size() == 0) {
            return null;
        }
        String str = (String) this.eszJ2B0a.get(view);
        if (str != null) {
            this.eszJ2B0a.remove(view);
        }
        return str;
    }

    public MY3jR rjljd6i(View view) {
        MY3jR mY3jR = (MY3jR) this.aXYSYCVY.get(view);
        if (mY3jR != null) {
            this.aXYSYCVY.remove(view);
        }
        return mY3jR;
    }

    public LNd998w uTIfLNK0(View view) {
        if (this.zDWsfFRp.contains(view)) {
            return LNd998w.PARENT_VIEW;
        }
        return this.rjljd6i ? LNd998w.OBSTRUCTION_VIEW : LNd998w.UNDERLYING_VIEW;
    }

    public void uYRSwDm() {
        E1.RFQ3AA8 rfq3aa8IvfTYNl = E1.RFQ3AA8.ivfTYNl();
        if (rfq3aa8IvfTYNl != null) {
            for (SFMiYa sFMiYa : rfq3aa8IvfTYNl.eszJ2B0a()) {
                View viewUYRSwDm = sFMiYa.uYRSwDm();
                if (sFMiYa.rtsRj()) {
                    String strZDWsfFRp = sFMiYa.zDWsfFRp();
                    if (viewUYRSwDm != null) {
                        String strAXYSYCVY = aXYSYCVY(viewUYRSwDm);
                        if (strAXYSYCVY == null) {
                            this.ivfTYNl.add(strZDWsfFRp);
                            this.eszJ2B0a.put(viewUYRSwDm, strZDWsfFRp);
                            zDWsfFRp(sFMiYa);
                        } else if (strAXYSYCVY != "noWindowFocus") {
                            this.osx7Pl0E.add(strZDWsfFRp);
                            this.eLbhX59K.put(strZDWsfFRp, viewUYRSwDm);
                            this.dUI84.put(strZDWsfFRp, strAXYSYCVY);
                        }
                    } else {
                        this.osx7Pl0E.add(strZDWsfFRp);
                        this.dUI84.put(strZDWsfFRp, "noAdView");
                    }
                }
            }
        }
    }

    public boolean yxejkub(View view) {
        if (!this.oZ7qYn.containsKey(view)) {
            return true;
        }
        this.oZ7qYn.put(view, Boolean.TRUE);
        return false;
    }

    public final void zDWsfFRp(SFMiYa sFMiYa) {
        Iterator it2 = sFMiYa.mTWLV().iterator();
        while (it2.hasNext()) {
            ivfTYNl((N1vNRFSd) it2.next(), sFMiYa);
        }
    }

    public HashSet zPJpxWz() {
        return this.ivfTYNl;
    }
}
