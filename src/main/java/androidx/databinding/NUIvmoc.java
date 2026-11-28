package androidx.databinding;

import androidx.lifecycle.RkdvoZ;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class NUIvmoc extends WeakReference {
    public final int aXYSYCVY;
    public Object eLbhX59K;
    public final VVpVRy eszJ2B0a;

    public NUIvmoc(VI3TfJlk vI3TfJlk, int i10, VVpVRy vVpVRy, ReferenceQueue referenceQueue) {
        super(vI3TfJlk, referenceQueue);
        this.aXYSYCVY = i10;
        this.eszJ2B0a = vVpVRy;
    }

    public Object aXYSYCVY() {
        return this.eLbhX59K;
    }

    public void eLbhX59K(RkdvoZ rkdvoZ) {
        this.eszJ2B0a.eszJ2B0a(rkdvoZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VI3TfJlk eszJ2B0a() {
        VI3TfJlk vI3TfJlk = (VI3TfJlk) get();
        if (vI3TfJlk == null) {
            ivfTYNl();
        }
        return vI3TfJlk;
    }

    public boolean ivfTYNl() {
        boolean z10;
        Object obj = this.eLbhX59K;
        if (obj != null) {
            this.eszJ2B0a.aXYSYCVY(obj);
            z10 = true;
        } else {
            z10 = false;
        }
        this.eLbhX59K = null;
        return z10;
    }

    public void zDWsfFRp(Object obj) {
        ivfTYNl();
        this.eLbhX59K = obj;
        if (obj != null) {
            this.eszJ2B0a.eLbhX59K(obj);
        }
    }
}
