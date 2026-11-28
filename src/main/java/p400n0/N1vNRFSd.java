package p400n0;

import a4dh7ol.GU39Hcg;
import a4dh7ol.Lx1jI;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import x5f8mmu.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class N1vNRFSd {
    public final VI3TfJlk aXYSYCVY;
    public Task eLbhX59K = null;
    public final Executor eszJ2B0a;
    public static final Map zDWsfFRp = new HashMap();
    public static final Executor ivfTYNl = new VVpVRy();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements OnSuccessListener, OnFailureListener, a4dh7ol.N1vNRFSd {
        public final CountDownLatch eszJ2B0a;

        public AAnYcst() {
            this.eszJ2B0a = new CountDownLatch(1);
        }

        @Override // a4dh7ol.N1vNRFSd
        public void aXYSYCVY() {
            this.eszJ2B0a.countDown();
        }

        public boolean eszJ2B0a(long j10, TimeUnit timeUnit) {
            return this.eszJ2B0a.await(j10, timeUnit);
        }

        @Override // com.google.android.gms.tasks.OnFailureListener
        public void onFailure(Exception exc) {
            this.eszJ2B0a.countDown();
        }

        @Override // com.google.android.gms.tasks.OnSuccessListener
        public void onSuccess(Object obj) {
            this.eszJ2B0a.countDown();
        }
    }

    public N1vNRFSd(Executor executor, VI3TfJlk vI3TfJlk) {
        this.eszJ2B0a = executor;
        this.aXYSYCVY = vI3TfJlk;
    }

    public static Object eLbhX59K(Task task, long j10, TimeUnit timeUnit) throws ExecutionException, TimeoutException {
        AAnYcst aAnYcst = new AAnYcst();
        Executor executor = ivfTYNl;
        task.rjljd6i(executor, aAnYcst);
        task.osx7Pl0E(executor, aAnYcst);
        task.aXYSYCVY(executor, aAnYcst);
        if (!aAnYcst.eszJ2B0a(j10, timeUnit)) {
            throw new TimeoutException("Task await timed out.");
        }
        if (task.jAM6dcNA()) {
            return task.uYRSwDm();
        }
        throw new ExecutionException(task.uTIfLNK0());
    }

    public static /* synthetic */ Task eszJ2B0a(N1vNRFSd n1vNRFSd, boolean z10, com.google.firebase.remoteconfig.internal.AAnYcst aAnYcst, Void r10) {
        if (z10) {
            n1vNRFSd.qLLw0g(aAnYcst);
        } else {
            n1vNRFSd.getClass();
        }
        return Lx1jI.osx7Pl0E(aAnYcst);
    }

    public static synchronized N1vNRFSd oZ7qYn(Executor executor, VI3TfJlk vI3TfJlk) {
        String strAXYSYCVY;
        Map map;
        try {
            strAXYSYCVY = vI3TfJlk.aXYSYCVY();
            map = zDWsfFRp;
            if (!map.containsKey(strAXYSYCVY)) {
                map.put(strAXYSYCVY, new N1vNRFSd(executor, vI3TfJlk));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (N1vNRFSd) map.get(strAXYSYCVY);
    }

    public com.google.firebase.remoteconfig.internal.AAnYcst dUI84(long j10) {
        synchronized (this) {
            try {
                Task task = this.eLbhX59K;
                if (task == null || !task.jAM6dcNA()) {
                    try {
                        return (com.google.firebase.remoteconfig.internal.AAnYcst) eLbhX59K(ivfTYNl(), j10, TimeUnit.SECONDS);
                    } catch (InterruptedException | ExecutionException | TimeoutException unused) {
                        return null;
                    }
                }
                return (com.google.firebase.remoteconfig.internal.AAnYcst) this.eLbhX59K.uYRSwDm();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public synchronized Task ivfTYNl() {
        try {
            Task task = this.eLbhX59K;
            if (task == null || (task.rJCQt16() && !this.eLbhX59K.jAM6dcNA())) {
                Executor executor = this.eszJ2B0a;
                final VI3TfJlk vI3TfJlk = this.aXYSYCVY;
                Objects.requireNonNull(vI3TfJlk);
                this.eLbhX59K = Lx1jI.eLbhX59K(executor, new Callable() { // from class: n0.AAnYcst
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return vI3TfJlk.zDWsfFRp();
                    }
                });
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.eLbhX59K;
    }

    public com.google.firebase.remoteconfig.internal.AAnYcst osx7Pl0E() {
        return dUI84(5L);
    }

    public final synchronized void qLLw0g(com.google.firebase.remoteconfig.internal.AAnYcst aAnYcst) {
        this.eLbhX59K = Lx1jI.osx7Pl0E(aAnYcst);
    }

    public Task rjljd6i(com.google.firebase.remoteconfig.internal.AAnYcst aAnYcst) {
        return zPJpxWz(aAnYcst, true);
    }

    public void zDWsfFRp() {
        synchronized (this) {
            this.eLbhX59K = Lx1jI.osx7Pl0E(null);
        }
        this.aXYSYCVY.eszJ2B0a();
    }

    public Task zPJpxWz(final com.google.firebase.remoteconfig.internal.AAnYcst aAnYcst, final boolean z10) {
        return Lx1jI.eLbhX59K(this.eszJ2B0a, new Callable() { // from class: n0.RFQ3AA8
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.njNibPNp.aXYSYCVY.ivfTYNl(aAnYcst);
            }
        }).oyaOvpOs(this.eszJ2B0a, new GU39Hcg() { // from class: n0.LNd998w
            @Override // a4dh7ol.GU39Hcg
            public final Task eszJ2B0a(Object obj) {
                return N1vNRFSd.eszJ2B0a(this.eszJ2B0a, z10, aAnYcst, (Void) obj);
            }
        });
    }
}
