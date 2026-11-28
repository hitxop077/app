package p428ns;

import java.security.spec.AlgorithmParameterSpec;
import p211gr.JmXmcSi;
import p304js.MY3jR;
import p334kr.AAnYcst;

/* JADX INFO: loaded from: classes5.dex */
public class XbU7b implements AlgorithmParameterSpec {
    public final JmXmcSi gmzPK;
    public final JmXmcSi njNibPNp;
    public final JmXmcSi vo5p9AUA;

    public XbU7b(JmXmcSi jmXmcSi, JmXmcSi jmXmcSi2) {
        this(jmXmcSi, jmXmcSi2, null);
    }

    public static JmXmcSi eszJ2B0a(String str) {
        if (str.indexOf("12-512") > 0) {
            return MY3jR.zDWsfFRp;
        }
        return str.indexOf("12-256") > 0 ? MY3jR.eLbhX59K : p334kr.MY3jR.mTWLV;
    }

    public static JmXmcSi zDWsfFRp(String str) {
        return AAnYcst.uYRSwDm(str);
    }

    public JmXmcSi aXYSYCVY() {
        return this.vo5p9AUA;
    }

    public JmXmcSi eLbhX59K() {
        return this.gmzPK;
    }

    public JmXmcSi ivfTYNl() {
        return this.njNibPNp;
    }

    public XbU7b(JmXmcSi jmXmcSi, JmXmcSi jmXmcSi2, JmXmcSi jmXmcSi3) {
        this.njNibPNp = jmXmcSi;
        this.vo5p9AUA = jmXmcSi2;
        this.gmzPK = jmXmcSi3;
    }

    public XbU7b(String str) {
        this(zDWsfFRp(str), eszJ2B0a(str), null);
    }
}
