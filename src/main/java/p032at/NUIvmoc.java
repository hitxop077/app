package p032at;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.crypto.LksRT6;
import p211gr.JmXmcSi;
import p427nr.AAnYcst;
import wt.HicDZW;

/* JADX INFO: loaded from: classes5.dex */
public final class NUIvmoc {
    public static final Map ivfTYNl;
    public final H8UuVVi aXYSYCVY;
    public final int eLbhX59K;
    public final XR9Xco eszJ2B0a;
    public final int zDWsfFRp;

    static {
        HashMap map = new HashMap();
        Integer numIvfTYNl = HicDZW.ivfTYNl(1);
        JmXmcSi jmXmcSi = AAnYcst.eLbhX59K;
        map.put(numIvfTYNl, new NUIvmoc(20, 2, jmXmcSi));
        map.put(HicDZW.ivfTYNl(2), new NUIvmoc(20, 4, jmXmcSi));
        map.put(HicDZW.ivfTYNl(3), new NUIvmoc(40, 2, jmXmcSi));
        map.put(HicDZW.ivfTYNl(4), new NUIvmoc(40, 4, jmXmcSi));
        map.put(HicDZW.ivfTYNl(5), new NUIvmoc(40, 8, jmXmcSi));
        map.put(HicDZW.ivfTYNl(6), new NUIvmoc(60, 3, jmXmcSi));
        map.put(HicDZW.ivfTYNl(7), new NUIvmoc(60, 6, jmXmcSi));
        map.put(HicDZW.ivfTYNl(8), new NUIvmoc(60, 12, jmXmcSi));
        Integer numIvfTYNl2 = HicDZW.ivfTYNl(9);
        JmXmcSi jmXmcSi2 = AAnYcst.ivfTYNl;
        map.put(numIvfTYNl2, new NUIvmoc(20, 2, jmXmcSi2));
        map.put(HicDZW.ivfTYNl(10), new NUIvmoc(20, 4, jmXmcSi2));
        map.put(HicDZW.ivfTYNl(11), new NUIvmoc(40, 2, jmXmcSi2));
        map.put(HicDZW.ivfTYNl(12), new NUIvmoc(40, 4, jmXmcSi2));
        map.put(HicDZW.ivfTYNl(13), new NUIvmoc(40, 8, jmXmcSi2));
        map.put(HicDZW.ivfTYNl(14), new NUIvmoc(60, 3, jmXmcSi2));
        map.put(HicDZW.ivfTYNl(15), new NUIvmoc(60, 6, jmXmcSi2));
        map.put(HicDZW.ivfTYNl(16), new NUIvmoc(60, 12, jmXmcSi2));
        Integer numIvfTYNl3 = HicDZW.ivfTYNl(17);
        JmXmcSi jmXmcSi3 = AAnYcst.uTIfLNK0;
        map.put(numIvfTYNl3, new NUIvmoc(20, 2, jmXmcSi3));
        map.put(HicDZW.ivfTYNl(18), new NUIvmoc(20, 4, jmXmcSi3));
        map.put(HicDZW.ivfTYNl(19), new NUIvmoc(40, 2, jmXmcSi3));
        map.put(HicDZW.ivfTYNl(20), new NUIvmoc(40, 4, jmXmcSi3));
        map.put(HicDZW.ivfTYNl(21), new NUIvmoc(40, 8, jmXmcSi3));
        map.put(HicDZW.ivfTYNl(22), new NUIvmoc(60, 3, jmXmcSi3));
        map.put(HicDZW.ivfTYNl(23), new NUIvmoc(60, 6, jmXmcSi3));
        map.put(HicDZW.ivfTYNl(24), new NUIvmoc(60, 12, jmXmcSi3));
        Integer numIvfTYNl4 = HicDZW.ivfTYNl(25);
        JmXmcSi jmXmcSi4 = AAnYcst.uYRSwDm;
        map.put(numIvfTYNl4, new NUIvmoc(20, 2, jmXmcSi4));
        map.put(HicDZW.ivfTYNl(26), new NUIvmoc(20, 4, jmXmcSi4));
        map.put(HicDZW.ivfTYNl(27), new NUIvmoc(40, 2, jmXmcSi4));
        map.put(HicDZW.ivfTYNl(28), new NUIvmoc(40, 4, jmXmcSi4));
        map.put(HicDZW.ivfTYNl(29), new NUIvmoc(40, 8, jmXmcSi4));
        map.put(HicDZW.ivfTYNl(30), new NUIvmoc(60, 3, jmXmcSi4));
        map.put(HicDZW.ivfTYNl(31), new NUIvmoc(60, 6, jmXmcSi4));
        map.put(HicDZW.ivfTYNl(32), new NUIvmoc(60, 12, jmXmcSi4));
        ivfTYNl = Collections.unmodifiableMap(map);
    }

    public NUIvmoc(int i10, int i11, JmXmcSi jmXmcSi) {
        this.eLbhX59K = i10;
        this.zDWsfFRp = i11;
        this.aXYSYCVY = new H8UuVVi(zPJpxWz(i10, i11), jmXmcSi);
        this.eszJ2B0a = LNd998w.eLbhX59K(ivfTYNl(), osx7Pl0E(), dUI84(), eLbhX59K(), eszJ2B0a(), i11);
    }

    public static NUIvmoc rjljd6i(int i10) {
        return (NUIvmoc) ivfTYNl.get(HicDZW.ivfTYNl(i10));
    }

    public static int zPJpxWz(int i10, int i11) {
        if (i10 < 2) {
            throw new IllegalArgumentException("totalHeight must be > 1");
        }
        if (i10 % i11 != 0) {
            throw new IllegalArgumentException("layers must divide totalHeight without remainder");
        }
        int i12 = i10 / i11;
        if (i12 != 1) {
            return i12;
        }
        throw new IllegalArgumentException("height / layers must be greater than 1");
    }

    public int aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public int dUI84() {
        return this.aXYSYCVY.zPJpxWz();
    }

    public int eLbhX59K() {
        return this.aXYSYCVY.zDWsfFRp();
    }

    public int eszJ2B0a() {
        return this.eLbhX59K;
    }

    public String ivfTYNl() {
        return this.aXYSYCVY.osx7Pl0E();
    }

    public H8UuVVi oZ7qYn() {
        return this.aXYSYCVY;
    }

    public int osx7Pl0E() {
        return this.aXYSYCVY.oZ7qYn();
    }

    public XR9Xco zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public NUIvmoc(int i10, int i11, LksRT6 lksRT6) {
        this(i10, i11, XbU7b.eLbhX59K(lksRT6.getAlgorithmName()));
    }
}
