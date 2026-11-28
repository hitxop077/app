package bcbyb2;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZT9LCB5 implements Runnable {
    public final /* synthetic */ AtomicReference njNibPNp;
    public final /* synthetic */ QFe8e vo5p9AUA;

    public ZT9LCB5(QFe8e qFe8e, AtomicReference atomicReference) {
        this.njNibPNp = atomicReference;
        this.vo5p9AUA = qFe8e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.njNibPNp) {
            try {
                try {
                    this.njNibPNp.set(Integer.valueOf(this.vo5p9AUA.eLbhX59K().sMxPLer(this.vo5p9AUA.uYRSwDm().jdF33N(), Qq2TyU2J.sVizei)));
                    this.njNibPNp.notify();
                } catch (Throwable th2) {
                    this.njNibPNp.notify();
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
