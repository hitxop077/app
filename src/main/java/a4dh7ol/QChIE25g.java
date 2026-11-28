package a4dh7ol;

import android.app.Activity;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class QChIE25g extends Task {
    public boolean eLbhX59K;
    public Object ivfTYNl;
    public Exception osx7Pl0E;
    public volatile boolean zDWsfFRp;
    public final Object eszJ2B0a = new Object();
    public final Qq2TyU2J aXYSYCVY = new Qq2TyU2J();

    @Override // com.google.android.gms.tasks.Task
    public final Task aXYSYCVY(Executor executor, N1vNRFSd n1vNRFSd) {
        this.aXYSYCVY.eszJ2B0a(new H8UuVVi(executor, n1vNRFSd));
        wtGiK9b();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnCompleteListener(OnCompleteListener onCompleteListener) {
        this.aXYSYCVY.eszJ2B0a(new RkdvoZ(JQAVH.eszJ2B0a, onCompleteListener));
        wtGiK9b();
        return this;
    }

    public final void bsO5Vo(Object obj) {
        synchronized (this.eszJ2B0a) {
            nyeBEo();
            this.eLbhX59K = true;
            this.ivfTYNl = obj;
        }
        this.aXYSYCVY.aXYSYCVY(this);
    }

    public final boolean c1pvtY(Exception exc) {
        f5zilcb.VVpVRy.uYRSwDm(exc, "Exception must not be null");
        synchronized (this.eszJ2B0a) {
            try {
                if (this.eLbhX59K) {
                    return false;
                }
                this.eLbhX59K = true;
                this.osx7Pl0E = exc;
                this.aXYSYCVY.aXYSYCVY(this);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task dUI84(Activity activity, OnSuccessListener onSuccessListener) {
        ItX6BnZf itX6BnZf = new ItX6BnZf(JQAVH.eszJ2B0a, onSuccessListener);
        this.aXYSYCVY.eszJ2B0a(itX6BnZf);
        UjGBKKw.q1ORKN(activity).uTIfLNK0(itX6BnZf);
        wtGiK9b();
        return this;
    }

    public final boolean eImdmIyv(Object obj) {
        synchronized (this.eszJ2B0a) {
            try {
                if (this.eLbhX59K) {
                    return false;
                }
                this.eLbhX59K = true;
                this.ivfTYNl = obj;
                this.aXYSYCVY.aXYSYCVY(this);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task eLbhX59K(Executor executor, OnCompleteListener onCompleteListener) {
        this.aXYSYCVY.eszJ2B0a(new RkdvoZ(executor, onCompleteListener));
        wtGiK9b();
        return this;
    }

    public final void eTQUrp() {
        if (this.zDWsfFRp) {
            throw new CancellationException("Task is already canceled.");
        }
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task eszJ2B0a(N1vNRFSd n1vNRFSd) {
        aXYSYCVY(JQAVH.eszJ2B0a, n1vNRFSd);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task ivfTYNl(OnFailureListener onFailureListener) {
        osx7Pl0E(JQAVH.eszJ2B0a, onFailureListener);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean jAM6dcNA() {
        boolean z10;
        synchronized (this.eszJ2B0a) {
            try {
                z10 = false;
                if (this.eLbhX59K && !this.zDWsfFRp && this.osx7Pl0E == null) {
                    z10 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    public final void mK94T() {
        f5zilcb.VVpVRy.jAM6dcNA(this.eLbhX59K, "Task is not yet complete");
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean mTWLV() {
        return this.zDWsfFRp;
    }

    public final void n84TFkA9(Exception exc) {
        f5zilcb.VVpVRy.uYRSwDm(exc, "Exception must not be null");
        synchronized (this.eszJ2B0a) {
            nyeBEo();
            this.eLbhX59K = true;
            this.osx7Pl0E = exc;
        }
        this.aXYSYCVY.aXYSYCVY(this);
    }

    public final void nyeBEo() {
        if (this.eLbhX59K) {
            throw LNd998w.of(this);
        }
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task oZ7qYn(OnSuccessListener onSuccessListener) {
        rjljd6i(JQAVH.eszJ2B0a, onSuccessListener);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task osx7Pl0E(Executor executor, OnFailureListener onFailureListener) {
        this.aXYSYCVY.eszJ2B0a(new PGzD6265(executor, onFailureListener));
        wtGiK9b();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task oyaOvpOs(Executor executor, GU39Hcg gU39Hcg) {
        QChIE25g qChIE25g = new QChIE25g();
        this.aXYSYCVY.eszJ2B0a(new ZKBAd(executor, gU39Hcg, qChIE25g));
        wtGiK9b();
        return qChIE25g;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task q1ORKN(Executor executor, RFQ3AA8 rfq3aa8) {
        QChIE25g qChIE25g = new QChIE25g();
        this.aXYSYCVY.eszJ2B0a(new Jg4Z0Io9(executor, rfq3aa8, qChIE25g));
        wtGiK9b();
        return qChIE25g;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task qLLw0g(Executor executor, RFQ3AA8 rfq3aa8) {
        QChIE25g qChIE25g = new QChIE25g();
        this.aXYSYCVY.eszJ2B0a(new AXWzg4r(executor, rfq3aa8, qChIE25g));
        wtGiK9b();
        return qChIE25g;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean rJCQt16() {
        boolean z10;
        synchronized (this.eszJ2B0a) {
            z10 = this.eLbhX59K;
        }
        return z10;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task rjljd6i(Executor executor, OnSuccessListener onSuccessListener) {
        this.aXYSYCVY.eszJ2B0a(new ItX6BnZf(executor, onSuccessListener));
        wtGiK9b();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task rtsRj(GU39Hcg gU39Hcg) {
        Executor executor = JQAVH.eszJ2B0a;
        QChIE25g qChIE25g = new QChIE25g();
        this.aXYSYCVY.eszJ2B0a(new ZKBAd(executor, gU39Hcg, qChIE25g));
        wtGiK9b();
        return qChIE25g;
    }

    public final boolean sMxPLer() {
        synchronized (this.eszJ2B0a) {
            try {
                if (this.eLbhX59K) {
                    return false;
                }
                this.eLbhX59K = true;
                this.zDWsfFRp = true;
                this.aXYSYCVY.aXYSYCVY(this);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.tasks.Task
    public final Exception uTIfLNK0() {
        Exception exc;
        synchronized (this.eszJ2B0a) {
            exc = this.osx7Pl0E;
        }
        return exc;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Object uYRSwDm() {
        Object obj;
        synchronized (this.eszJ2B0a) {
            try {
                mK94T();
                eTQUrp();
                Exception exc = this.osx7Pl0E;
                if (exc != null) {
                    throw new W7Cnq5(exc);
                }
                obj = this.ivfTYNl;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }

    public final void wtGiK9b() {
        synchronized (this.eszJ2B0a) {
            try {
                if (this.eLbhX59K) {
                    this.aXYSYCVY.aXYSYCVY(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.tasks.Task
    public final Object yxejkub(Class cls) {
        Object obj;
        synchronized (this.eszJ2B0a) {
            try {
                mK94T();
                eTQUrp();
                if (cls.isInstance(this.osx7Pl0E)) {
                    throw ((Throwable) cls.cast(this.osx7Pl0E));
                }
                Exception exc = this.osx7Pl0E;
                if (exc != null) {
                    throw new W7Cnq5(exc);
                }
                obj = this.ivfTYNl;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task zDWsfFRp(Activity activity, OnFailureListener onFailureListener) {
        PGzD6265 pGzD6265 = new PGzD6265(JQAVH.eszJ2B0a, onFailureListener);
        this.aXYSYCVY.eszJ2B0a(pGzD6265);
        UjGBKKw.q1ORKN(activity).uTIfLNK0(pGzD6265);
        wtGiK9b();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task zPJpxWz(RFQ3AA8 rfq3aa8) {
        return qLLw0g(JQAVH.eszJ2B0a, rfq3aa8);
    }
}
