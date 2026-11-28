package Si;

import android.os.Handler;
import android.os.HandlerThread;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class GU39Hcg {
    public final Handler aXYSYCVY;
    public final p195gb.N1vNRFSd eLbhX59K;
    public final HandlerThread eszJ2B0a;
    public final QLaNltKD zDWsfFRp;

    public GU39Hcg() {
        HandlerThread handlerThread = new HandlerThread("PhoenixHandler");
        handlerThread.start();
        this.eszJ2B0a = handlerThread;
        Handler handler = new Handler(handlerThread.getLooper());
        this.aXYSYCVY = handler;
        p195gb.N1vNRFSd n1vNRFSdOZ7qYn = p195gb.W7Cnq5.oZ7qYn(handler, null, 1, null);
        this.eLbhX59K = n1vNRFSdOZ7qYn;
        this.zDWsfFRp = YcaGN.eszJ2B0a(n1vNRFSdOZ7qYn);
    }

    public final QLaNltKD aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final void eszJ2B0a() {
        this.eszJ2B0a.quitSafely();
    }
}
