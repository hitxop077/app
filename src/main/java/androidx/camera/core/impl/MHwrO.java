package androidx.camera.core.impl;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MHwrO {
    public static final Xad7syi aXYSYCVY = Xad7syi.aXYSYCVY();
    public static final MHwrO eLbhX59K = new MHwrO();
    public final IGWlX eszJ2B0a = IGWlX.oZ7qYn(aXYSYCVY);

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements Sk4GIh.MY3jR {
        public final wodoxfe.MY3jR eszJ2B0a;

        public MY3jR(wodoxfe.MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        @Override // androidx.camera.core.impl.Sk4GIh.MY3jR
        public void eszJ2B0a(Object obj) {
            this.eszJ2B0a.accept(obj);
        }

        @Override // androidx.camera.core.impl.Sk4GIh.MY3jR
        public void onError(Throwable th2) {
            nuw20tz.BcXKTU.zDWsfFRp("ObserverToConsumerAdapter", "Unexpected error in Observable", th2);
        }
    }

    public static MHwrO aXYSYCVY() {
        return eLbhX59K;
    }

    public void eLbhX59K(Executor executor, wodoxfe.MY3jR mY3jR) {
        this.eszJ2B0a.eLbhX59K(executor, new MY3jR(mY3jR));
    }

    public Xad7syi eszJ2B0a() {
        try {
            return (Xad7syi) this.eszJ2B0a.aXYSYCVY().get();
        } catch (InterruptedException | ExecutionException e10) {
            throw new AssertionError("Unexpected error in QuirkSettings StateObservable", e10);
        }
    }

    public void zDWsfFRp(Xad7syi xad7syi) {
        this.eszJ2B0a.dUI84(xad7syi);
    }
}
