package p427nr;

import java.util.Enumeration;
import java.util.Hashtable;
import p211gr.JmXmcSi;
import p516qr.AAnYcst;
import p516qr.RFQ3AA8;
import p725xr.GU39Hcg;
import p725xr.HicDZW;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MY3jR {
    public static final Hashtable eszJ2B0a = new Hashtable();
    public static final Hashtable aXYSYCVY = new Hashtable();

    static {
        eszJ2B0a("B-571", RFQ3AA8.fk0tr);
        eszJ2B0a("B-409", RFQ3AA8.jdF33N);
        eszJ2B0a("B-283", RFQ3AA8.uYRSwDm);
        eszJ2B0a("B-233", RFQ3AA8.oyaOvpOs);
        eszJ2B0a("B-163", RFQ3AA8.q1ORKN);
        eszJ2B0a("K-571", RFQ3AA8.gA0EO);
        eszJ2B0a("K-409", RFQ3AA8.wtGiK9b);
        eszJ2B0a("K-283", RFQ3AA8.uTIfLNK0);
        eszJ2B0a("K-233", RFQ3AA8.rtsRj);
        eszJ2B0a("K-163", RFQ3AA8.aXYSYCVY);
        eszJ2B0a("P-521", RFQ3AA8.nyeBEo);
        eszJ2B0a("P-384", RFQ3AA8.eTQUrp);
        eszJ2B0a("P-256", RFQ3AA8.egsKh);
        eszJ2B0a("P-224", RFQ3AA8.mK94T);
        eszJ2B0a("P-192", RFQ3AA8.z3luKc);
    }

    public static GU39Hcg aXYSYCVY(String str) {
        JmXmcSi jmXmcSiDUI84 = dUI84(str);
        if (jmXmcSiDUI84 != null) {
            return AAnYcst.q1ORKN(jmXmcSiDUI84);
        }
        return null;
    }

    public static JmXmcSi dUI84(String str) {
        return (JmXmcSi) eszJ2B0a.get(AXWzg4r.q1ORKN(str));
    }

    public static HicDZW eLbhX59K(String str) {
        JmXmcSi jmXmcSiDUI84 = dUI84(str);
        if (jmXmcSiDUI84 != null) {
            return AAnYcst.uTIfLNK0(jmXmcSiDUI84);
        }
        return null;
    }

    public static void eszJ2B0a(String str, JmXmcSi jmXmcSi) {
        eszJ2B0a.put(str, jmXmcSi);
        aXYSYCVY.put(jmXmcSi, str);
    }

    public static String ivfTYNl(JmXmcSi jmXmcSi) {
        return (String) aXYSYCVY.get(jmXmcSi);
    }

    public static Enumeration osx7Pl0E() {
        return eszJ2B0a.keys();
    }

    public static GU39Hcg zDWsfFRp(JmXmcSi jmXmcSi) {
        if (aXYSYCVY.containsKey(jmXmcSi)) {
            return AAnYcst.q1ORKN(jmXmcSi);
        }
        return null;
    }
}
