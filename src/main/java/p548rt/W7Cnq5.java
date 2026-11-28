package p548rt;

import Ss.AAnYcst;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public class W7Cnq5 implements AlgorithmParameterSpec {
    public static final W7Cnq5 fdmP9GD;
    public static final W7Cnq5 gmzPK;
    public static Map pz7TsV;
    public static final W7Cnq5 vo5p9AUA;
    public static final W7Cnq5 vskcqLTQ;
    public static final W7Cnq5 xINpNt2d;
    public static final W7Cnq5 zYD7SXW6;
    public final String njNibPNp;

    static {
        W7Cnq5 w7Cnq5 = new W7Cnq5(AAnYcst.gmzPK);
        vo5p9AUA = w7Cnq5;
        W7Cnq5 w7Cnq6 = new W7Cnq5(AAnYcst.zYD7SXW6);
        gmzPK = w7Cnq6;
        W7Cnq5 w7Cnq7 = new W7Cnq5(AAnYcst.xINpNt2d);
        zYD7SXW6 = w7Cnq7;
        W7Cnq5 w7Cnq8 = new W7Cnq5(AAnYcst.fdmP9GD);
        xINpNt2d = w7Cnq8;
        W7Cnq5 w7Cnq9 = new W7Cnq5(AAnYcst.vskcqLTQ);
        fdmP9GD = w7Cnq9;
        W7Cnq5 w7Cnq10 = new W7Cnq5(AAnYcst.pz7TsV);
        vskcqLTQ = w7Cnq10;
        HashMap map = new HashMap();
        pz7TsV = map;
        map.put("ntruhps2048509", w7Cnq5);
        pz7TsV.put("ntruhps2048677", w7Cnq6);
        pz7TsV.put("ntruhps4096821", w7Cnq7);
        pz7TsV.put("ntruhps40961229", w7Cnq8);
        pz7TsV.put("ntruhrss701", w7Cnq9);
        pz7TsV.put("ntruhrss1373", w7Cnq10);
    }

    public W7Cnq5(AAnYcst aAnYcst) {
        this.njNibPNp = aAnYcst.eszJ2B0a();
    }

    public static W7Cnq5 eszJ2B0a(String str) {
        return (W7Cnq5) pz7TsV.get(AXWzg4r.oZ7qYn(str));
    }
}
