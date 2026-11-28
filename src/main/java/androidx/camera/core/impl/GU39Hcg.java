package androidx.camera.core.impl;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GU39Hcg extends B7egvu {
    public final Handler aXYSYCVY;
    public final Executor eszJ2B0a;

    public GU39Hcg(Executor executor, Handler handler) {
        if (executor == null) {
            throw new NullPointerException("Null cameraExecutor");
        }
        this.eszJ2B0a = executor;
        if (handler == null) {
            throw new NullPointerException("Null schedulerHandler");
        }
        this.aXYSYCVY = handler;
    }

    @Override // androidx.camera.core.impl.B7egvu
    public Executor aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // androidx.camera.core.impl.B7egvu
    public Handler eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof B7egvu) {
            B7egvu b7egvu = (B7egvu) obj;
            if (this.eszJ2B0a.equals(b7egvu.aXYSYCVY()) && this.aXYSYCVY.equals(b7egvu.eLbhX59K())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "CameraThreadConfig{cameraExecutor=" + this.eszJ2B0a + ", schedulerHandler=" + this.aXYSYCVY + "}";
    }
}
