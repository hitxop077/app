package p548rt;

import Ps.LNd998w;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public class N1vNRFSd implements AlgorithmParameterSpec {
    public static final N1vNRFSd gmzPK;
    public static final N1vNRFSd vo5p9AUA;
    public static Map xINpNt2d;
    public static final N1vNRFSd zYD7SXW6;
    public final String njNibPNp;

    static {
        N1vNRFSd n1vNRFSd = new N1vNRFSd(LNd998w.cOkM2);
        vo5p9AUA = n1vNRFSd;
        N1vNRFSd n1vNRFSd2 = new N1vNRFSd(LNd998w.sRtu3PUY);
        gmzPK = n1vNRFSd2;
        N1vNRFSd n1vNRFSd3 = new N1vNRFSd(LNd998w.ytgMq);
        zYD7SXW6 = n1vNRFSd3;
        HashMap map = new HashMap();
        xINpNt2d = map;
        map.put("hqc128", n1vNRFSd);
        xINpNt2d.put("hqc192", n1vNRFSd2);
        xINpNt2d.put("hqc256", n1vNRFSd3);
    }

    public N1vNRFSd(LNd998w lNd998w) {
        this.njNibPNp = lNd998w.eszJ2B0a();
    }

    public static N1vNRFSd eszJ2B0a(String str) {
        return (N1vNRFSd) xINpNt2d.get(AXWzg4r.oZ7qYn(str));
    }
}
