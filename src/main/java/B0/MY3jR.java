package B0;

import java.lang.ref.ReferenceQueue;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR {
    public final ReferenceQueue eszJ2B0a = new ReferenceQueue();
    public final Set aXYSYCVY = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: B0.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface InterfaceC0009MY3jR {
        void eszJ2B0a();
    }

    public static MY3jR eszJ2B0a() {
        MY3jR mY3jR = new MY3jR();
        mY3jR.aXYSYCVY(mY3jR, new Runnable() { // from class: B0.U080F
            @Override // java.lang.Runnable
            public final void run() {
            }
        });
        final ReferenceQueue referenceQueue = mY3jR.eszJ2B0a;
        final Set set = mY3jR.aXYSYCVY;
        Thread thread = new Thread(new Runnable() { // from class: B0.VI3TfJlk
            @Override // java.lang.Runnable
            public final void run() {
                ReferenceQueue referenceQueue2 = referenceQueue;
                while (!set.isEmpty()) {
                    try {
                        ((NUIvmoc) referenceQueue2.remove()).eszJ2B0a();
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }, "MlKitCleaner");
        thread.setDaemon(true);
        thread.start();
        return mY3jR;
    }

    public InterfaceC0009MY3jR aXYSYCVY(Object obj, Runnable runnable) {
        NUIvmoc nUIvmoc = new NUIvmoc(obj, this.eszJ2B0a, this.aXYSYCVY, runnable, null);
        this.aXYSYCVY.add(nUIvmoc);
        return nUIvmoc;
    }
}
