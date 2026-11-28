package p032at;

import Er.IMpOqqn;
import Er.ItX6BnZf;
import Er.ZKBAd;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.crypto.LksRT6;
import p211gr.JmXmcSi;
import p427nr.AAnYcst;

/* JADX INFO: loaded from: classes5.dex */
public abstract class XbU7b {
    public static Map eszJ2B0a = new HashMap();
    public static Map aXYSYCVY = new HashMap();

    static {
        Map map = eszJ2B0a;
        JmXmcSi jmXmcSi = AAnYcst.eLbhX59K;
        map.put("SHA-256", jmXmcSi);
        Map map2 = eszJ2B0a;
        JmXmcSi jmXmcSi2 = AAnYcst.ivfTYNl;
        map2.put("SHA-512", jmXmcSi2);
        Map map3 = eszJ2B0a;
        JmXmcSi jmXmcSi3 = AAnYcst.uTIfLNK0;
        map3.put("SHAKE128", jmXmcSi3);
        Map map4 = eszJ2B0a;
        JmXmcSi jmXmcSi4 = AAnYcst.uYRSwDm;
        map4.put("SHAKE256", jmXmcSi4);
        aXYSYCVY.put(jmXmcSi, "SHA-256");
        aXYSYCVY.put(jmXmcSi2, "SHA-512");
        aXYSYCVY.put(jmXmcSi3, "SHAKE128");
        aXYSYCVY.put(jmXmcSi4, "SHAKE256");
    }

    public static String aXYSYCVY(JmXmcSi jmXmcSi) {
        String str = (String) aXYSYCVY.get(jmXmcSi);
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("unrecognized digest oid: " + jmXmcSi);
    }

    public static JmXmcSi eLbhX59K(String str) {
        JmXmcSi jmXmcSi = (JmXmcSi) eszJ2B0a.get(str);
        if (jmXmcSi != null) {
            return jmXmcSi;
        }
        throw new IllegalArgumentException("unrecognized digest name: " + str);
    }

    public static LksRT6 eszJ2B0a(JmXmcSi jmXmcSi) {
        if (jmXmcSi.mTWLV(AAnYcst.eLbhX59K)) {
            return new IMpOqqn();
        }
        if (jmXmcSi.mTWLV(AAnYcst.ivfTYNl)) {
            return new ItX6BnZf();
        }
        if (jmXmcSi.mTWLV(AAnYcst.uTIfLNK0)) {
            return new ZKBAd(128);
        }
        if (jmXmcSi.mTWLV(AAnYcst.uYRSwDm)) {
            return new ZKBAd(256);
        }
        throw new IllegalArgumentException("unrecognized digest OID: " + jmXmcSi);
    }
}
