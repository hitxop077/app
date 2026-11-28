package p254i8;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class IMpOqqn {
    public static IMpOqqn aXYSYCVY;
    public Context eszJ2B0a;

    public IMpOqqn(Context context) {
        this.eszJ2B0a = context;
    }

    public static void aXYSYCVY(Context context) {
        synchronized (XR9Xco.class) {
            try {
                if (aXYSYCVY == null) {
                    IMpOqqn iMpOqqn = new IMpOqqn(context);
                    aXYSYCVY = iMpOqqn;
                    iMpOqqn.eszJ2B0a = context;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static IMpOqqn eszJ2B0a() {
        IMpOqqn iMpOqqn = aXYSYCVY;
        if (iMpOqqn != null) {
            return iMpOqqn;
        }
        throw new O5Z56VT6("You need to call init() at least once to create the singleton");
    }

    public final RkdvoZ eLbhX59K() {
        return new RkdvoZ(new I1KGSb0S(this.eszJ2B0a));
    }
}
