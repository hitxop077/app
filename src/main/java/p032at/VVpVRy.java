package p032at;

import org.bouncycastle.crypto.LksRT6;
import p211gr.JmXmcSi;

/* JADX INFO: loaded from: classes5.dex */
public final class VVpVRy {
    public final int aXYSYCVY;
    public final JmXmcSi dUI84;
    public final int eLbhX59K;
    public final XR9Xco eszJ2B0a;
    public final int ivfTYNl;
    public final int osx7Pl0E;
    public final int zDWsfFRp;

    public VVpVRy(JmXmcSi jmXmcSi) {
        if (jmXmcSi == null) {
            throw new NullPointerException("treeDigest == null");
        }
        this.dUI84 = jmXmcSi;
        LksRT6 lksRT6EszJ2B0a = XbU7b.eszJ2B0a(jmXmcSi);
        int iOZ7qYn = IMpOqqn.oZ7qYn(lksRT6EszJ2B0a);
        this.aXYSYCVY = iOZ7qYn;
        this.eLbhX59K = 16;
        int iCeil = (int) Math.ceil(((double) (iOZ7qYn * 8)) / ((double) IMpOqqn.yxejkub(16)));
        this.ivfTYNl = iCeil;
        int iFloor = ((int) Math.floor(IMpOqqn.yxejkub((16 - 1) * iCeil) / IMpOqqn.yxejkub(16))) + 1;
        this.osx7Pl0E = iFloor;
        int i10 = iCeil + iFloor;
        this.zDWsfFRp = i10;
        Bv3FS bv3FSELbhX59K = Bv3FS.eLbhX59K(lksRT6EszJ2B0a.getAlgorithmName(), iOZ7qYn, 16, i10);
        this.eszJ2B0a = bv3FSELbhX59K;
        if (bv3FSELbhX59K != null) {
            return;
        }
        throw new IllegalArgumentException("cannot find OID for digest algorithm: " + lksRT6EszJ2B0a.getAlgorithmName());
    }

    public JmXmcSi aXYSYCVY() {
        return this.dUI84;
    }

    public int eLbhX59K() {
        return this.aXYSYCVY;
    }

    public int eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public int zDWsfFRp() {
        return this.eLbhX59K;
    }
}
