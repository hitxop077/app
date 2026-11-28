package a4dh7ol;

import com.google.android.gms.tasks.Task;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Qq2TyU2J {
    public Queue aXYSYCVY;
    public boolean eLbhX59K;
    public final Object eszJ2B0a = new Object();

    public final void aXYSYCVY(Task task) {
        EY5bX eY5bX;
        synchronized (this.eszJ2B0a) {
            if (this.aXYSYCVY != null && !this.eLbhX59K) {
                this.eLbhX59K = true;
                while (true) {
                    synchronized (this.eszJ2B0a) {
                        try {
                            eY5bX = (EY5bX) this.aXYSYCVY.poll();
                            if (eY5bX == null) {
                                this.eLbhX59K = false;
                                return;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    eY5bX.eLbhX59K(task);
                }
            }
        }
    }

    public final void eszJ2B0a(EY5bX eY5bX) {
        synchronized (this.eszJ2B0a) {
            try {
                if (this.aXYSYCVY == null) {
                    this.aXYSYCVY = new ArrayDeque();
                }
                this.aXYSYCVY.add(eY5bX);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
