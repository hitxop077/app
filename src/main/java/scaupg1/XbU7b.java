package scaupg1;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class XbU7b extends Handler {
    public final Looper eszJ2B0a;

    public XbU7b(Looper looper) {
        super(looper);
        this.eszJ2B0a = Looper.getMainLooper();
    }

    public XbU7b(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.eszJ2B0a = Looper.getMainLooper();
    }
}
