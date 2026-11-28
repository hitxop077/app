package su;

import retrofit2.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class N1vNRFSd {
    public final Throwable aXYSYCVY;
    public final ZKBAd eszJ2B0a;

    public N1vNRFSd(ZKBAd zKBAd, Throwable th2) {
        this.eszJ2B0a = zKBAd;
        this.aXYSYCVY = th2;
    }

    public static N1vNRFSd aXYSYCVY(ZKBAd zKBAd) {
        if (zKBAd != null) {
            return new N1vNRFSd(zKBAd, null);
        }
        throw new NullPointerException("response == null");
    }

    public static N1vNRFSd eszJ2B0a(Throwable th2) {
        if (th2 != null) {
            return new N1vNRFSd(null, th2);
        }
        throw new NullPointerException("error == null");
    }
}
