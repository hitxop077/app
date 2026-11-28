package f5zilcb;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import com.google.android.gms.common.ConnectionResult;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class XbU7b {
    public static int aXYSYCVY = 9;
    public static VaiTyLF eLbhX59K = null;
    public static final Object eszJ2B0a = new Object();
    public static Executor ivfTYNl = null;
    public static boolean osx7Pl0E = false;
    public static HandlerThread zDWsfFRp;

    public static HandlerThread aXYSYCVY() {
        synchronized (eszJ2B0a) {
            try {
                HandlerThread handlerThread = zDWsfFRp;
                if (handlerThread != null) {
                    return handlerThread;
                }
                HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", aXYSYCVY);
                zDWsfFRp = handlerThread2;
                handlerThread2.start();
                return zDWsfFRp;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static XbU7b eszJ2B0a(Context context) {
        synchronized (eszJ2B0a) {
            try {
                if (eLbhX59K == null) {
                    eLbhX59K = new VaiTyLF(context.getApplicationContext(), osx7Pl0E ? aXYSYCVY().getLooper() : context.getMainLooper(), ivfTYNl);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return eLbhX59K;
    }

    public abstract ConnectionResult eLbhX59K(KpPYc30 kpPYc30, ServiceConnection serviceConnection, String str, Executor executor);

    public abstract void ivfTYNl(KpPYc30 kpPYc30, ServiceConnection serviceConnection, String str);

    public final void zDWsfFRp(String str, String str2, int i10, ServiceConnection serviceConnection, String str3, boolean z10) {
        ivfTYNl(new KpPYc30(str, str2, 4225, z10), serviceConnection, str3);
    }
}
