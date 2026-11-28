package p4g65ppv;

import android.os.CancellationSignal;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd {
    public MY3jR aXYSYCVY;
    public Object eLbhX59K;
    public boolean eszJ2B0a;
    public boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void onCancel();
    }

    public Object aXYSYCVY() {
        Object obj;
        synchronized (this) {
            try {
                if (this.eLbhX59K == null) {
                    CancellationSignal cancellationSignal = new CancellationSignal();
                    this.eLbhX59K = cancellationSignal;
                    if (this.eszJ2B0a) {
                        cancellationSignal.cancel();
                    }
                }
                obj = this.eLbhX59K;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }

    public void eLbhX59K(MY3jR mY3jR) {
        synchronized (this) {
            try {
                zDWsfFRp();
                if (this.aXYSYCVY == mY3jR) {
                    return;
                }
                this.aXYSYCVY = mY3jR;
                if (this.eszJ2B0a && mY3jR != null) {
                    mY3jR.onCancel();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void eszJ2B0a() {
        synchronized (this) {
            try {
                if (this.eszJ2B0a) {
                    return;
                }
                this.eszJ2B0a = true;
                this.zDWsfFRp = true;
                MY3jR mY3jR = this.aXYSYCVY;
                Object obj = this.eLbhX59K;
                if (mY3jR != null) {
                    try {
                        mY3jR.onCancel();
                    } catch (Throwable th2) {
                        synchronized (this) {
                            this.zDWsfFRp = false;
                            notifyAll();
                            throw th2;
                        }
                    }
                }
                if (obj != null) {
                    ((CancellationSignal) obj).cancel();
                }
                synchronized (this) {
                    this.zDWsfFRp = false;
                    notifyAll();
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void zDWsfFRp() {
        while (this.zDWsfFRp) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }
}
