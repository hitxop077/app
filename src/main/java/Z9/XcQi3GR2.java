package Z9;

import android.os.Process;
import klo.yui.bnm.NativeInteractor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class XcQi3GR2 {
    public static final String aXYSYCVY;
    public static final String eLbhX59K;
    public static final String eszJ2B0a;

    static {
        NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
        eszJ2B0a = nativeInteractor.getSecure();
        aXYSYCVY = nativeInteractor.getUser();
        eLbhX59K = nativeInteractor.getResultValue();
    }

    public static final int eszJ2B0a() {
        return Process.myUid() / 100000;
    }
}
