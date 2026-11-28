package p548rt;

import Js.RFQ3AA8;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR implements AlgorithmParameterSpec {
    public static final MY3jR gmzPK;
    public static final MY3jR vo5p9AUA;
    public static Map xINpNt2d;
    public static final MY3jR zYD7SXW6;
    public final String njNibPNp;

    static {
        MY3jR mY3jR = new MY3jR(RFQ3AA8.i2VlO);
        vo5p9AUA = mY3jR;
        MY3jR mY3jR2 = new MY3jR(RFQ3AA8.zigsCJW);
        gmzPK = mY3jR2;
        MY3jR mY3jR3 = new MY3jR(RFQ3AA8.ca3iT);
        zYD7SXW6 = mY3jR3;
        HashMap map = new HashMap();
        xINpNt2d = map;
        map.put("bike128", mY3jR);
        xINpNt2d.put("bike192", mY3jR2);
        xINpNt2d.put("bike256", mY3jR3);
    }

    public MY3jR(RFQ3AA8 rfq3aa8) {
        this.njNibPNp = rfq3aa8.eszJ2B0a();
    }

    public static MY3jR eszJ2B0a(String str) {
        return (MY3jR) xINpNt2d.get(AXWzg4r.oZ7qYn(str));
    }
}
