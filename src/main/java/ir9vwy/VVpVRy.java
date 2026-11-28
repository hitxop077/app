package ir9vwy;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class VVpVRy extends Handler {
    public final Looper eszJ2B0a;

    public VVpVRy(Looper looper) {
        super(looper);
        this.eszJ2B0a = Looper.getMainLooper();
    }

    public VVpVRy(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.eszJ2B0a = Looper.getMainLooper();
    }
}
