package y3uvzdrw;

import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR extends Thread {
    public final WeakReference njNibPNp;
    public final long vo5p9AUA;
    public final CountDownLatch gmzPK = new CountDownLatch(1);
    public boolean zYD7SXW6 = false;

    public MY3jR(AdvertisingIdClient advertisingIdClient, long j10) {
        this.njNibPNp = new WeakReference(advertisingIdClient);
        this.vo5p9AUA = j10;
        start();
    }

    public final void eszJ2B0a() {
        AdvertisingIdClient advertisingIdClient = (AdvertisingIdClient) this.njNibPNp.get();
        if (advertisingIdClient != null) {
            advertisingIdClient.eLbhX59K();
            this.zYD7SXW6 = true;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            if (this.gmzPK.await(this.vo5p9AUA, TimeUnit.MILLISECONDS)) {
                return;
            }
            eszJ2B0a();
        } catch (InterruptedException unused) {
            eszJ2B0a();
        }
    }
}
