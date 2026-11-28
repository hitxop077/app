package tf9n8a5;

import android.net.ConnectivityManager;
import android.net.Network;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicLongArray;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class EY5bX extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ int aXYSYCVY;
    public final /* synthetic */ CountDownLatch eLbhX59K;
    public final /* synthetic */ AtomicLongArray eszJ2B0a;

    public EY5bX(AtomicLongArray atomicLongArray, int i10, CountDownLatch countDownLatch) {
        this.eszJ2B0a = atomicLongArray;
        this.aXYSYCVY = i10;
        this.eLbhX59K = countDownLatch;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network net2) {
        Intrinsics.checkNotNullParameter(net2, "net");
        this.eszJ2B0a.set(this.aXYSYCVY, net2.getNetworkHandle());
        this.eLbhX59K.countDown();
    }
}
