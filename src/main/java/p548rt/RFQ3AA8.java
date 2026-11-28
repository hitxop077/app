package p548rt;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 implements AlgorithmParameterSpec {
    public static final RFQ3AA8 gmzPK;
    public static final RFQ3AA8 vo5p9AUA;
    public static Map xINpNt2d;
    public static final RFQ3AA8 zYD7SXW6;
    public final String njNibPNp;

    static {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(Ls.RFQ3AA8.zDWsfFRp);
        vo5p9AUA = rfq3aa8;
        RFQ3AA8 rfq3aa9 = new RFQ3AA8(Ls.RFQ3AA8.ivfTYNl);
        gmzPK = rfq3aa9;
        RFQ3AA8 rfq3aa10 = new RFQ3AA8(Ls.RFQ3AA8.osx7Pl0E);
        zYD7SXW6 = rfq3aa10;
        HashMap map = new HashMap();
        xINpNt2d = map;
        map.put("dilithium2", rfq3aa8);
        xINpNt2d.put("dilithium3", rfq3aa9);
        xINpNt2d.put("dilithium5", rfq3aa10);
    }

    public RFQ3AA8(Ls.RFQ3AA8 rfq3aa8) {
        this.njNibPNp = AXWzg4r.q1ORKN(rfq3aa8.aXYSYCVY());
    }

    public static RFQ3AA8 eszJ2B0a(String str) {
        return (RFQ3AA8) xINpNt2d.get(AXWzg4r.oZ7qYn(str));
    }
}
