package J0;

import a4dh7ol.Lx1jI;
import androidx.lifecycle.I1KGSb0S;
import androidx.lifecycle.LksRT6;
import androidx.lifecycle.VI3TfJlk;
import com.google.android.gms.internal.mlkit_vision_common.TcB7WRNu;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import f5zilcb.VVpVRy;
import java.io.Closeable;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class N1vNRFSd implements Closeable, LksRT6, AutoCloseable {
    public static final f5zilcb.W7Cnq5 fdmP9GD = new f5zilcb.W7Cnq5("MobileVisionBase", "");
    public final a4dh7ol.AAnYcst gmzPK;
    public final AtomicBoolean njNibPNp = new AtomicBoolean(false);
    public final B0.XbU7b vo5p9AUA;
    public final Task xINpNt2d;
    public final Executor zYD7SXW6;

    public N1vNRFSd(B0.XbU7b xbU7b, Executor executor) {
        this.vo5p9AUA = xbU7b;
        a4dh7ol.AAnYcst aAnYcst = new a4dh7ol.AAnYcst();
        this.gmzPK = aAnYcst;
        this.zYD7SXW6 = executor;
        xbU7b.eLbhX59K();
        this.xINpNt2d = xbU7b.eszJ2B0a(executor, new Callable() { // from class: J0.W7Cnq5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                f5zilcb.W7Cnq5 w7Cnq5 = N1vNRFSd.fdmP9GD;
                return null;
            }
        }, aAnYcst.aXYSYCVY()).ivfTYNl(new OnFailureListener() { // from class: J0.GU39Hcg
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                N1vNRFSd.fdmP9GD.zDWsfFRp("MobileVisionBase", "Error preloading model resource", exc);
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, D0.MY3jR
    @I1KGSb0S(VI3TfJlk.MY3jR.ON_DESTROY)
    public synchronized void close() {
        if (this.njNibPNp.getAndSet(true)) {
            return;
        }
        this.gmzPK.eszJ2B0a();
        this.vo5p9AUA.ivfTYNl(this.zYD7SXW6);
    }

    public synchronized Task dUI84(final I0.MY3jR mY3jR) {
        VVpVRy.uYRSwDm(mY3jR, "InputImage can not be null");
        if (this.njNibPNp.get()) {
            return Lx1jI.ivfTYNl(new p699x0.MY3jR("This detector is already closed!", 14));
        }
        if (mY3jR.uTIfLNK0() < 32 || mY3jR.rjljd6i() < 32) {
            return Lx1jI.ivfTYNl(new p699x0.MY3jR("InputImage width and height should be at least 32!", 3));
        }
        return this.vo5p9AUA.eszJ2B0a(this.zYD7SXW6, new Callable() { // from class: J0.XbU7b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.njNibPNp.oZ7qYn(mY3jR);
            }
        }, this.gmzPK.aXYSYCVY());
    }

    public final /* synthetic */ Object oZ7qYn(I0.MY3jR mY3jR) {
        TcB7WRNu tcB7WRNuOZ7qYn = TcB7WRNu.oZ7qYn("detectorTaskWithResource#run");
        tcB7WRNuOZ7qYn.ivfTYNl();
        try {
            Object objRjljd6i = this.vo5p9AUA.rjljd6i(mY3jR);
            tcB7WRNuOZ7qYn.close();
            return objRjljd6i;
        } catch (Throwable th2) {
            try {
                tcB7WRNuOZ7qYn.close();
            } catch (Throwable th3) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                } catch (Exception unused) {
                }
            }
            throw th2;
        }
    }
}
