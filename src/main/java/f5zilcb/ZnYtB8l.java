package f5zilcb;

import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class ZnYtB8l {
    public boolean aXYSYCVY;
    public final /* synthetic */ RFQ3AA8 eLbhX59K;
    public Object eszJ2B0a;

    public ZnYtB8l(RFQ3AA8 rfq3aa8, Object obj) {
        Objects.requireNonNull(rfq3aa8);
        this.eLbhX59K = rfq3aa8;
        this.eszJ2B0a = obj;
        this.aXYSYCVY = false;
    }

    public final void aXYSYCVY() {
        Object obj;
        synchronized (this) {
            try {
                obj = this.eszJ2B0a;
                if (this.aXYSYCVY) {
                    new StringBuilder(toString().length() + 47);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (obj != null) {
            eszJ2B0a(obj);
        }
        synchronized (this) {
            this.aXYSYCVY = true;
        }
        eLbhX59K();
    }

    public final void eLbhX59K() {
        zDWsfFRp();
        RFQ3AA8 rfq3aa8 = this.eLbhX59K;
        synchronized (rfq3aa8.oFBLnx7()) {
            rfq3aa8.oFBLnx7().remove(this);
        }
    }

    public abstract void eszJ2B0a(Object obj);

    public final void zDWsfFRp() {
        synchronized (this) {
            this.eszJ2B0a = null;
        }
    }
}
