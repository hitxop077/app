package p548rt;

import Ms.LNd998w;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public class XbU7b implements AlgorithmParameterSpec {
    public static final XbU7b gmzPK;
    public static final XbU7b vo5p9AUA;
    public static Map xINpNt2d;
    public static final XbU7b zYD7SXW6;
    public final String njNibPNp;

    static {
        XbU7b xbU7b = new XbU7b(LNd998w.xINpNt2d);
        vo5p9AUA = xbU7b;
        XbU7b xbU7b2 = new XbU7b(LNd998w.fdmP9GD);
        gmzPK = xbU7b2;
        XbU7b xbU7b3 = new XbU7b(LNd998w.vskcqLTQ);
        zYD7SXW6 = xbU7b3;
        HashMap map = new HashMap();
        xINpNt2d = map;
        map.put("kyber512", xbU7b);
        xINpNt2d.put("kyber768", xbU7b2);
        xINpNt2d.put("kyber1024", xbU7b3);
    }

    public XbU7b(LNd998w lNd998w) {
        this.njNibPNp = AXWzg4r.q1ORKN(lNd998w.aXYSYCVY());
    }

    public static XbU7b eszJ2B0a(String str) {
        return (XbU7b) xINpNt2d.get(AXWzg4r.oZ7qYn(str));
    }
}
