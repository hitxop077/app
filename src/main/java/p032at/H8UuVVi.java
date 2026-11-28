package p032at;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.crypto.LksRT6;
import p211gr.JmXmcSi;
import p427nr.AAnYcst;
import wt.HicDZW;

/* JADX INFO: loaded from: classes5.dex */
public final class H8UuVVi {
    public static final Map rjljd6i;
    public final int aXYSYCVY;
    public final int dUI84;
    public final int eLbhX59K;
    public final XR9Xco eszJ2B0a;
    public final int ivfTYNl;
    public final VVpVRy oZ7qYn;
    public final String osx7Pl0E;
    public final JmXmcSi zDWsfFRp;

    static {
        HashMap map = new HashMap();
        Integer numIvfTYNl = HicDZW.ivfTYNl(1);
        JmXmcSi jmXmcSi = AAnYcst.eLbhX59K;
        map.put(numIvfTYNl, new H8UuVVi(10, jmXmcSi));
        map.put(HicDZW.ivfTYNl(2), new H8UuVVi(16, jmXmcSi));
        map.put(HicDZW.ivfTYNl(3), new H8UuVVi(20, jmXmcSi));
        Integer numIvfTYNl2 = HicDZW.ivfTYNl(4);
        JmXmcSi jmXmcSi2 = AAnYcst.ivfTYNl;
        map.put(numIvfTYNl2, new H8UuVVi(10, jmXmcSi2));
        map.put(HicDZW.ivfTYNl(5), new H8UuVVi(16, jmXmcSi2));
        map.put(HicDZW.ivfTYNl(6), new H8UuVVi(20, jmXmcSi2));
        Integer numIvfTYNl3 = HicDZW.ivfTYNl(7);
        JmXmcSi jmXmcSi3 = AAnYcst.uTIfLNK0;
        map.put(numIvfTYNl3, new H8UuVVi(10, jmXmcSi3));
        map.put(HicDZW.ivfTYNl(8), new H8UuVVi(16, jmXmcSi3));
        map.put(HicDZW.ivfTYNl(9), new H8UuVVi(20, jmXmcSi3));
        Integer numIvfTYNl4 = HicDZW.ivfTYNl(10);
        JmXmcSi jmXmcSi4 = AAnYcst.uYRSwDm;
        map.put(numIvfTYNl4, new H8UuVVi(10, jmXmcSi4));
        map.put(HicDZW.ivfTYNl(11), new H8UuVVi(16, jmXmcSi4));
        map.put(HicDZW.ivfTYNl(12), new H8UuVVi(20, jmXmcSi4));
        rjljd6i = Collections.unmodifiableMap(map);
    }

    public H8UuVVi(int i10, JmXmcSi jmXmcSi) {
        if (i10 < 2) {
            throw new IllegalArgumentException("height must be >= 2");
        }
        if (jmXmcSi == null) {
            throw new NullPointerException("digest == null");
        }
        this.aXYSYCVY = i10;
        this.eLbhX59K = eszJ2B0a();
        String strAXYSYCVY = XbU7b.aXYSYCVY(jmXmcSi);
        this.osx7Pl0E = strAXYSYCVY;
        this.zDWsfFRp = jmXmcSi;
        VVpVRy vVpVRy = new VVpVRy(jmXmcSi);
        this.oZ7qYn = vVpVRy;
        int iELbhX59K = vVpVRy.eLbhX59K();
        this.dUI84 = iELbhX59K;
        int iZDWsfFRp = vVpVRy.zDWsfFRp();
        this.ivfTYNl = iZDWsfFRp;
        this.eszJ2B0a = N1vNRFSd.eLbhX59K(strAXYSYCVY, iELbhX59K, iZDWsfFRp, vVpVRy.eszJ2B0a(), i10);
    }

    public static H8UuVVi qLLw0g(int i10) {
        return (H8UuVVi) rjljd6i.get(HicDZW.ivfTYNl(i10));
    }

    public int aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public JmXmcSi dUI84() {
        return this.zDWsfFRp;
    }

    public int eLbhX59K() {
        return this.eLbhX59K;
    }

    public final int eszJ2B0a() {
        int i10 = 2;
        while (true) {
            int i11 = this.aXYSYCVY;
            if (i10 > i11) {
                throw new IllegalStateException("should never happen...");
            }
            if ((i11 - i10) % 2 == 0) {
                return i10;
            }
            i10++;
        }
    }

    public XR9Xco ivfTYNl() {
        return this.eszJ2B0a;
    }

    public int oZ7qYn() {
        return this.dUI84;
    }

    public String osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public Lx1jI rjljd6i() {
        return new Lx1jI(this.oZ7qYn);
    }

    public int zDWsfFRp() {
        return this.oZ7qYn.eszJ2B0a();
    }

    public int zPJpxWz() {
        return this.ivfTYNl;
    }

    public H8UuVVi(int i10, LksRT6 lksRT6) {
        this(i10, XbU7b.eLbhX59K(lksRT6.getAlgorithmName()));
    }
}
