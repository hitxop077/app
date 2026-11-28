package coil;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR {
    public static N1vNRFSd aXYSYCVY;
    public static final MY3jR eszJ2B0a = new MY3jR();

    public static final N1vNRFSd eszJ2B0a(Context context) {
        N1vNRFSd n1vNRFSd = aXYSYCVY;
        return n1vNRFSd == null ? eszJ2B0a.aXYSYCVY(context) : n1vNRFSd;
    }

    public final synchronized N1vNRFSd aXYSYCVY(Context context) {
        N1vNRFSd n1vNRFSd = aXYSYCVY;
        if (n1vNRFSd != null) {
            return n1vNRFSd;
        }
        context.getApplicationContext();
        N1vNRFSd n1vNRFSdEszJ2B0a = XbU7b.eszJ2B0a(context);
        aXYSYCVY = n1vNRFSdEszJ2B0a;
        return n1vNRFSdEszJ2B0a;
    }
}
