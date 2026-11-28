package Sr;

import Or.RkdvoZ;
import Or.YcaGN;

/* JADX INFO: loaded from: classes5.dex */
public abstract class JmXmcSi {
    public static org.bouncycastle.crypto.VVpVRy aXYSYCVY(String str, Or.U080F u080f, boolean z10) {
        return new Dr.AAnYcst(str, Dr.MY3jR.eszJ2B0a(u080f.aXYSYCVY().aXYSYCVY()), u080f, ivfTYNl(z10));
    }

    public static org.bouncycastle.crypto.VVpVRy eLbhX59K(String str, RkdvoZ rkdvoZ, boolean z10) {
        return new Dr.AAnYcst(str, Dr.MY3jR.aXYSYCVY(rkdvoZ.aXYSYCVY().eszJ2B0a()), rkdvoZ, ivfTYNl(z10));
    }

    public static org.bouncycastle.crypto.VVpVRy eszJ2B0a(String str, int i10, org.bouncycastle.crypto.JQAVH jqavh, boolean z10) {
        return new Dr.AAnYcst(str, i10, jqavh, ivfTYNl(z10));
    }

    public static org.bouncycastle.crypto.SFMiYa ivfTYNl(boolean z10) {
        return z10 ? org.bouncycastle.crypto.SFMiYa.SIGNING : org.bouncycastle.crypto.SFMiYa.VERIFYING;
    }

    public static org.bouncycastle.crypto.VVpVRy zDWsfFRp(String str, YcaGN ycaGN, boolean z10) {
        return new Dr.AAnYcst(str, Dr.MY3jR.eszJ2B0a(ycaGN.aXYSYCVY().aXYSYCVY()), ycaGN, ivfTYNl(z10));
    }
}
