package p610u;

import android.os.Bundle;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import p579t.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RFQ3AA8 implements AAnYcst, MY3jR {
    public final int aXYSYCVY;
    public final TimeUnit eLbhX59K;
    public final N1vNRFSd eszJ2B0a;
    public CountDownLatch ivfTYNl;
    public final Object zDWsfFRp = new Object();
    public boolean osx7Pl0E = false;

    public RFQ3AA8(N1vNRFSd n1vNRFSd, int i10, TimeUnit timeUnit) {
        this.eszJ2B0a = n1vNRFSd;
        this.aXYSYCVY = i10;
        this.eLbhX59K = timeUnit;
    }

    @Override // p610u.MY3jR
    public void eszJ2B0a(String str, Bundle bundle) {
        synchronized (this.zDWsfFRp) {
            try {
                W7Cnq5.osx7Pl0E().rjljd6i("Logging event " + str + " to Firebase Analytics with params " + bundle);
                this.ivfTYNl = new CountDownLatch(1);
                this.osx7Pl0E = false;
                this.eszJ2B0a.eszJ2B0a(str, bundle);
                W7Cnq5.osx7Pl0E().rjljd6i("Awaiting app exception callback from Analytics...");
                try {
                    if (this.ivfTYNl.await(this.aXYSYCVY, this.eLbhX59K)) {
                        this.osx7Pl0E = true;
                        W7Cnq5.osx7Pl0E().rjljd6i("App exception callback received from Analytics listener.");
                    } else {
                        W7Cnq5.osx7Pl0E().qLLw0g("Timeout exceeded while awaiting app exception callback from Analytics listener.");
                    }
                } catch (InterruptedException unused) {
                    W7Cnq5.osx7Pl0E().zDWsfFRp("Interrupted while awaiting app exception callback from Analytics listener.");
                }
                this.ivfTYNl = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p610u.AAnYcst
    public void jAM6dcNA(String str, Bundle bundle) {
        CountDownLatch countDownLatch = this.ivfTYNl;
        if (countDownLatch != null && "_ae".equals(str)) {
            countDownLatch.countDown();
        }
    }
}
