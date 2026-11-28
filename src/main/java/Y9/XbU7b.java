package Y9;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XbU7b extends Handler {
    public final int aXYSYCVY;
    public final RFQ3AA8 eLbhX59K;
    public final HicDZW eszJ2B0a;
    public boolean zDWsfFRp;

    public XbU7b(RFQ3AA8 rfq3aa8, Looper looper, int i10) {
        super(looper);
        this.eLbhX59K = rfq3aa8;
        this.aXYSYCVY = i10;
        this.eszJ2B0a = new HicDZW();
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            SystemClock.uptimeMillis();
            this.eszJ2B0a.eszJ2B0a();
            synchronized (this) {
                this.eszJ2B0a.eszJ2B0a();
            }
            this.zDWsfFRp = false;
        } catch (Throwable th2) {
            this.zDWsfFRp = false;
            throw th2;
        }
    }
}
