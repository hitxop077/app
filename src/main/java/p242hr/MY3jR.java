package p242hr;

import java.math.BigInteger;
import java.util.Enumeration;
import java.util.Hashtable;
import p211gr.JmXmcSi;
import p638us.H8UuVVi;
import p638us.N1vNRFSd;
import p725xr.GU39Hcg;
import p725xr.HicDZW;
import p725xr.JQAVH;
import wt.AXWzg4r;
import xt.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MY3jR {
    public static HicDZW eszJ2B0a = new C1403MY3jR();
    public static final Hashtable aXYSYCVY = new Hashtable();
    public static final Hashtable eLbhX59K = new Hashtable();
    public static final Hashtable zDWsfFRp = new Hashtable();

    /* JADX INFO: renamed from: hr.MY3jR$MY3jR, reason: collision with other inner class name */
    public static class C1403MY3jR extends HicDZW {
        @Override // p725xr.HicDZW
        public N1vNRFSd createCurve() {
            return MY3jR.ivfTYNl(new N1vNRFSd.XbU7b(MY3jR.dUI84("F1FD178C0B3AD58F10126DE8CE42435B3961ADBCABC8CA6DE8FCF353D86E9C03"), MY3jR.dUI84("F1FD178C0B3AD58F10126DE8CE42435B3961ADBCABC8CA6DE8FCF353D86E9C00"), MY3jR.dUI84("EE353FCA5428A9300D4ABA754A44C00FDFEC0C9AE4B1A1803075ED967B7BB73F"), MY3jR.dUI84("F1FD178C0B3AD58F10126DE8CE42435B53DC67E140D2BF941FFDD459C6D655E1"), BigInteger.valueOf(1L), true));
        }

        @Override // p725xr.HicDZW
        public GU39Hcg createParameters() {
            N1vNRFSd n1vNRFSdCreateCurve = createCurve();
            return new GU39Hcg(n1vNRFSdCreateCurve, MY3jR.zDWsfFRp(n1vNRFSdCreateCurve, "04B6B3D4C356C139EB31183D4749D423958C27D2DCAF98B70164C97A2DD98F5CFF6142E0F7C8B204911F9271F0F3ECEF8C2701C307E8E4C9E183115A1554062CFB"), n1vNRFSdCreateCurve.eImdmIyv(), n1vNRFSdCreateCurve.rJCQt16(), null);
        }
    }

    static {
        osx7Pl0E("FRP256v1", AAnYcst.eszJ2B0a, eszJ2B0a);
    }

    public static BigInteger dUI84(String str) {
        return new BigInteger(1, XbU7b.aXYSYCVY(str));
    }

    public static GU39Hcg oZ7qYn(String str) {
        JmXmcSi jmXmcSiUYRSwDm = uYRSwDm(str);
        if (jmXmcSiUYRSwDm == null) {
            return null;
        }
        return zPJpxWz(jmXmcSiUYRSwDm);
    }

    public static void osx7Pl0E(String str, JmXmcSi jmXmcSi, HicDZW hicDZW) {
        aXYSYCVY.put(AXWzg4r.oZ7qYn(str), jmXmcSi);
        zDWsfFRp.put(jmXmcSi, str);
        eLbhX59K.put(jmXmcSi, hicDZW);
    }

    public static String q1ORKN(JmXmcSi jmXmcSi) {
        return (String) zDWsfFRp.get(jmXmcSi);
    }

    public static HicDZW qLLw0g(JmXmcSi jmXmcSi) {
        return (HicDZW) eLbhX59K.get(jmXmcSi);
    }

    public static HicDZW rjljd6i(String str) {
        JmXmcSi jmXmcSiUYRSwDm = uYRSwDm(str);
        if (jmXmcSiUYRSwDm == null) {
            return null;
        }
        return qLLw0g(jmXmcSiUYRSwDm);
    }

    public static Enumeration uTIfLNK0() {
        return zDWsfFRp.elements();
    }

    public static JmXmcSi uYRSwDm(String str) {
        return (JmXmcSi) aXYSYCVY.get(AXWzg4r.oZ7qYn(str));
    }

    public static JQAVH zDWsfFRp(N1vNRFSd n1vNRFSd, String str) {
        JQAVH jqavh = new JQAVH(n1vNRFSd, XbU7b.aXYSYCVY(str));
        H8UuVVi.eLbhX59K(jqavh.zDWsfFRp());
        return jqavh;
    }

    public static GU39Hcg zPJpxWz(JmXmcSi jmXmcSi) {
        HicDZW hicDZWQLLw0g = qLLw0g(jmXmcSi);
        if (hicDZWQLLw0g == null) {
            return null;
        }
        return hicDZWQLLw0g.getParameters();
    }

    public static N1vNRFSd ivfTYNl(N1vNRFSd n1vNRFSd) {
        return n1vNRFSd;
    }
}
