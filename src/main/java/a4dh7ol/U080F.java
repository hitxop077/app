package a4dh7ol;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class U080F implements VI3TfJlk {
    public final CountDownLatch eszJ2B0a = new CountDownLatch(1);

    public /* synthetic */ U080F(SFMiYa sFMiYa) {
    }

    @Override // a4dh7ol.N1vNRFSd
    public final void aXYSYCVY() {
        this.eszJ2B0a.countDown();
    }

    public final boolean eLbhX59K(long j10, TimeUnit timeUnit) {
        return this.eszJ2B0a.await(j10, timeUnit);
    }

    public final void eszJ2B0a() throws InterruptedException {
        this.eszJ2B0a.await();
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        this.eszJ2B0a.countDown();
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        this.eszJ2B0a.countDown();
    }
}
