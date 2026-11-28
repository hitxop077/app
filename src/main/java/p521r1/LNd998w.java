package p521r1;

import com.google.zxing.Bv3FS;
import p095d1.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w extends GU39Hcg {
    public LNd998w(MY3jR mY3jR) {
        super(mY3jR);
    }

    @Override // p521r1.JQAVH
    public String zDWsfFRp() throws Bv3FS {
        if (eLbhX59K().uYRSwDm() < 48) {
            throw Bv3FS.getNotFoundInstance();
        }
        StringBuilder sb2 = new StringBuilder();
        osx7Pl0E(sb2, 8);
        int iOsx7Pl0E = aXYSYCVY().osx7Pl0E(48, 2);
        sb2.append("(393");
        sb2.append(iOsx7Pl0E);
        sb2.append(')');
        int iOsx7Pl0E2 = aXYSYCVY().osx7Pl0E(50, 10);
        if (iOsx7Pl0E2 / 100 == 0) {
            sb2.append('0');
        }
        if (iOsx7Pl0E2 / 10 == 0) {
            sb2.append('0');
        }
        sb2.append(iOsx7Pl0E2);
        sb2.append(aXYSYCVY().eLbhX59K(60, null).aXYSYCVY());
        return sb2.toString();
    }
}
