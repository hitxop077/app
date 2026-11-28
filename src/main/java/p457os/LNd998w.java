package p457os;

import hby71.NwCF.cGjUweLtXwkulA;
import java.util.HashMap;
import java.util.Map;
import p120ds.MY3jR;
import p181fs.RFQ3AA8;
import p211gr.JmXmcSi;
import p211gr.ROakya;
import p486pr.SFMiYa;
import p696wr.AAnYcst;

/* JADX INFO: loaded from: classes5.dex */
public abstract class LNd998w {
    public static Map eszJ2B0a = new HashMap();
    public static Map aXYSYCVY = new HashMap();

    public static String aXYSYCVY(JmXmcSi jmXmcSi) {
        String str = (String) eszJ2B0a.get(jmXmcSi);
        return str != null ? str : jmXmcSi.d3penA();
    }

    public static AAnYcst eszJ2B0a(String str) {
        if (aXYSYCVY.containsKey(str)) {
            return (AAnYcst) aXYSYCVY.get(str);
        }
        throw new IllegalArgumentException("unknown digest: " + str);
    }

    static {
        eszJ2B0a.put(SFMiYa.qCP0O, "MD2");
        eszJ2B0a.put(SFMiYa.e13FQ6, "MD4");
        eszJ2B0a.put(SFMiYa.ajI4U, "MD5");
        Map map = eszJ2B0a;
        JmXmcSi jmXmcSi = p273is.AAnYcst.rjljd6i;
        map.put(jmXmcSi, "SHA-1");
        Map map2 = eszJ2B0a;
        JmXmcSi jmXmcSi2 = p427nr.AAnYcst.osx7Pl0E;
        map2.put(jmXmcSi2, "SHA-224");
        Map map3 = eszJ2B0a;
        JmXmcSi jmXmcSi3 = p427nr.AAnYcst.eLbhX59K;
        map3.put(jmXmcSi3, "SHA-256");
        Map map4 = eszJ2B0a;
        JmXmcSi jmXmcSi4 = p427nr.AAnYcst.zDWsfFRp;
        map4.put(jmXmcSi4, "SHA-384");
        Map map5 = eszJ2B0a;
        JmXmcSi jmXmcSi5 = p427nr.AAnYcst.ivfTYNl;
        map5.put(jmXmcSi5, "SHA-512");
        eszJ2B0a.put(p427nr.AAnYcst.dUI84, "SHA-512(224)");
        eszJ2B0a.put(p427nr.AAnYcst.oZ7qYn, "SHA-512(256)");
        eszJ2B0a.put(p546rr.AAnYcst.eLbhX59K, "RIPEMD-128");
        Map map6 = eszJ2B0a;
        JmXmcSi jmXmcSi6 = p546rr.AAnYcst.aXYSYCVY;
        String str = cGjUweLtXwkulA.vWDzcbl;
        map6.put(jmXmcSi6, str);
        eszJ2B0a.put(p546rr.AAnYcst.zDWsfFRp, "RIPEMD-128");
        eszJ2B0a.put(MY3jR.zDWsfFRp, "RIPEMD-128");
        eszJ2B0a.put(MY3jR.eLbhX59K, str);
        eszJ2B0a.put(p334kr.MY3jR.aXYSYCVY, "GOST3411");
        eszJ2B0a.put(Zr.MY3jR.dUI84, "Tiger");
        eszJ2B0a.put(MY3jR.ivfTYNl, "Whirlpool");
        Map map7 = eszJ2B0a;
        JmXmcSi jmXmcSi7 = p427nr.AAnYcst.rjljd6i;
        map7.put(jmXmcSi7, "SHA3-224");
        Map map8 = eszJ2B0a;
        JmXmcSi jmXmcSi8 = p427nr.AAnYcst.zPJpxWz;
        map8.put(jmXmcSi8, "SHA3-256");
        Map map9 = eszJ2B0a;
        JmXmcSi jmXmcSi9 = p427nr.AAnYcst.qLLw0g;
        map9.put(jmXmcSi9, "SHA3-384");
        Map map10 = eszJ2B0a;
        JmXmcSi jmXmcSi10 = p427nr.AAnYcst.q1ORKN;
        map10.put(jmXmcSi10, "SHA3-512");
        eszJ2B0a.put(p427nr.AAnYcst.uTIfLNK0, "SHAKE128");
        eszJ2B0a.put(p427nr.AAnYcst.uYRSwDm, "SHAKE256");
        eszJ2B0a.put(p396mr.AAnYcst.dhljW, "SM3");
        Map map11 = eszJ2B0a;
        JmXmcSi jmXmcSi11 = RFQ3AA8.ydGaB1bU;
        map11.put(jmXmcSi11, "BLAKE3-256");
        aXYSYCVY.put("SHA-1", new AAnYcst(jmXmcSi, ROakya.vo5p9AUA));
        aXYSYCVY.put("SHA-224", new AAnYcst(jmXmcSi2));
        aXYSYCVY.put("SHA224", new AAnYcst(jmXmcSi2));
        aXYSYCVY.put("SHA-256", new AAnYcst(jmXmcSi3));
        aXYSYCVY.put("SHA256", new AAnYcst(jmXmcSi3));
        aXYSYCVY.put("SHA-384", new AAnYcst(jmXmcSi4));
        aXYSYCVY.put("SHA384", new AAnYcst(jmXmcSi4));
        aXYSYCVY.put("SHA-512", new AAnYcst(jmXmcSi5));
        aXYSYCVY.put("SHA512", new AAnYcst(jmXmcSi5));
        aXYSYCVY.put("SHA3-224", new AAnYcst(jmXmcSi7));
        aXYSYCVY.put("SHA3-256", new AAnYcst(jmXmcSi8));
        aXYSYCVY.put("SHA3-384", new AAnYcst(jmXmcSi9));
        aXYSYCVY.put("SHA3-512", new AAnYcst(jmXmcSi10));
        aXYSYCVY.put("BLAKE3-256", new AAnYcst(jmXmcSi11));
    }
}
