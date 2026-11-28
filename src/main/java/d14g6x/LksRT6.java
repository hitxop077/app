package d14g6x;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LksRT6 {
    public final Handler aXYSYCVY = new Handler(Looper.getMainLooper(), new MY3jR());
    public boolean eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((Jg4Z0Io9) message.obj).eszJ2B0a();
            return true;
        }
    }

    public synchronized void eszJ2B0a(Jg4Z0Io9 jg4Z0Io9, boolean z10) {
        try {
            if (this.eszJ2B0a || z10) {
                this.aXYSYCVY.obtainMessage(1, jg4Z0Io9).sendToTarget();
            } else {
                this.eszJ2B0a = true;
                jg4Z0Io9.eszJ2B0a();
                this.eszJ2B0a = false;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
