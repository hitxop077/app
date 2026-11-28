package p548rt;

import Ns.AAnYcst;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public class LNd998w implements AlgorithmParameterSpec {
    public static final LNd998w gmzPK;
    public static final LNd998w vo5p9AUA;
    public static Map zYD7SXW6;
    public final String njNibPNp;

    static {
        LNd998w lNd998w = new LNd998w(AAnYcst.zYD7SXW6);
        vo5p9AUA = lNd998w;
        LNd998w lNd998w2 = new LNd998w(AAnYcst.xINpNt2d);
        gmzPK = lNd998w2;
        HashMap map = new HashMap();
        zYD7SXW6 = map;
        map.put("falcon-512", lNd998w);
        zYD7SXW6.put("falcon-1024", lNd998w2);
    }

    public LNd998w(AAnYcst aAnYcst) {
        this.njNibPNp = AXWzg4r.q1ORKN(aAnYcst.aXYSYCVY());
    }

    public static LNd998w eszJ2B0a(String str) {
        return (LNd998w) zYD7SXW6.get(AXWzg4r.oZ7qYn(str));
    }
}
