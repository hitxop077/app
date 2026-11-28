package p396mr;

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
    public static HicDZW eszJ2B0a = new C1567MY3jR();
    public static HicDZW aXYSYCVY = new AAnYcst();
    public static final Hashtable eLbhX59K = new Hashtable();
    public static final Hashtable zDWsfFRp = new Hashtable();
    public static final Hashtable ivfTYNl = new Hashtable();

    public static class AAnYcst extends HicDZW {
        @Override // p725xr.HicDZW
        public N1vNRFSd createCurve() {
            return MY3jR.ivfTYNl(new N1vNRFSd.XbU7b(MY3jR.dUI84("BDB6F4FE3E8B1D9E0DA8C0D46F4C318CEFE4AFE3B6B8551F"), MY3jR.dUI84("BB8E5E8FBC115E139FE6A814FE48AAA6F0ADA1AA5DF91985"), MY3jR.dUI84("1854BEBDC31B21B7AEFC80AB0ECD10D5B1B3308E6DBF11C1"), MY3jR.dUI84("BDB6F4FE3E8B1D9E0DA8C0D40FC962195DFAE76F56564677"), BigInteger.valueOf(1L), true));
        }

        @Override // p725xr.HicDZW
        public GU39Hcg createParameters() {
            N1vNRFSd curve = getCurve();
            return new GU39Hcg(curve, MY3jR.zDWsfFRp(curve, "044AD5F7048DE709AD51236DE65E4D4B482C836DC6E410664002BB3A02D4AAADACAE24817A4CA3A1B014B5270432DB27D2"), curve.eImdmIyv(), curve.rJCQt16(), null);
        }
    }

    /* JADX INFO: renamed from: mr.MY3jR$MY3jR, reason: collision with other inner class name */
    public static class C1567MY3jR extends HicDZW {
        @Override // p725xr.HicDZW
        public N1vNRFSd createCurve() {
            return MY3jR.ivfTYNl(new N1vNRFSd.XbU7b(MY3jR.dUI84("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFF"), MY3jR.dUI84("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFC"), MY3jR.dUI84("28E9FA9E9D9F5E344D5A9E4BCF6509A7F39789F515AB8F92DDBCBD414D940E93"), MY3jR.dUI84("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFF7203DF6B21C6052B53BBF40939D54123"), BigInteger.valueOf(1L), true));
        }

        @Override // p725xr.HicDZW
        public GU39Hcg createParameters() {
            N1vNRFSd curve = getCurve();
            return new GU39Hcg(curve, MY3jR.zDWsfFRp(curve, "0432C4AE2C1F1981195F9904466A39C9948FE30BBFF2660BE1715A4589334C74C7BC3736A2F4F6779C59BDCEE36B692153D0A9877CC62A474002DF32E52139F0A0"), curve.eImdmIyv(), curve.rJCQt16(), null);
        }
    }

    static {
        osx7Pl0E("wapip192v1", p396mr.AAnYcst.d3penA, aXYSYCVY);
        osx7Pl0E("wapi192v1", p396mr.AAnYcst.f4bPf, aXYSYCVY);
        osx7Pl0E("sm2p256v1", p396mr.AAnYcst.fk0tr, eszJ2B0a);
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
        eLbhX59K.put(AXWzg4r.oZ7qYn(str), jmXmcSi);
        ivfTYNl.put(jmXmcSi, str);
        zDWsfFRp.put(jmXmcSi, hicDZW);
    }

    public static String q1ORKN(JmXmcSi jmXmcSi) {
        return (String) ivfTYNl.get(jmXmcSi);
    }

    public static HicDZW qLLw0g(JmXmcSi jmXmcSi) {
        return (HicDZW) zDWsfFRp.get(jmXmcSi);
    }

    public static HicDZW rjljd6i(String str) {
        JmXmcSi jmXmcSiUYRSwDm = uYRSwDm(str);
        if (jmXmcSiUYRSwDm == null) {
            return null;
        }
        return qLLw0g(jmXmcSiUYRSwDm);
    }

    public static Enumeration uTIfLNK0() {
        return ivfTYNl.elements();
    }

    public static JmXmcSi uYRSwDm(String str) {
        return (JmXmcSi) eLbhX59K.get(AXWzg4r.oZ7qYn(str));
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
