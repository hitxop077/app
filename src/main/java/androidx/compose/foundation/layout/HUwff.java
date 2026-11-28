package androidx.compose.foundation.layout;

import androidx.compose.runtime.AWBQ0Hz;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HUwff implements ANa7XE {
    public final String aXYSYCVY;
    public final androidx.compose.runtime.FjjWA4N eLbhX59K;

    public HUwff(QLaNltKD qLaNltKD, String str) {
        this.aXYSYCVY = str;
        this.eLbhX59K = AWBQ0Hz.ivfTYNl(qLaNltKD, null, 2, null);
    }

    @Override // androidx.compose.foundation.layout.ANa7XE
    public int aXYSYCVY(fxz8mb.LNd998w lNd998w) {
        return ivfTYNl().zDWsfFRp();
    }

    @Override // androidx.compose.foundation.layout.ANa7XE
    public int eLbhX59K(fxz8mb.LNd998w lNd998w, fxz8mb.AXWzg4r aXWzg4r) {
        return ivfTYNl().eLbhX59K();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof HUwff) {
            return Intrinsics.areEqual(ivfTYNl(), ((HUwff) obj).ivfTYNl());
        }
        return false;
    }

    @Override // androidx.compose.foundation.layout.ANa7XE
    public int eszJ2B0a(fxz8mb.LNd998w lNd998w, fxz8mb.AXWzg4r aXWzg4r) {
        return ivfTYNl().aXYSYCVY();
    }

    public int hashCode() {
        return this.aXYSYCVY.hashCode();
    }

    public final QLaNltKD ivfTYNl() {
        return (QLaNltKD) this.eLbhX59K.getValue();
    }

    public final void osx7Pl0E(QLaNltKD qLaNltKD) {
        this.eLbhX59K.setValue(qLaNltKD);
    }

    public String toString() {
        return this.aXYSYCVY + "(left=" + ivfTYNl().aXYSYCVY() + ", top=" + ivfTYNl().zDWsfFRp() + ", right=" + ivfTYNl().eLbhX59K() + ", bottom=" + ivfTYNl().eszJ2B0a() + ')';
    }

    @Override // androidx.compose.foundation.layout.ANa7XE
    public int zDWsfFRp(fxz8mb.LNd998w lNd998w) {
        return ivfTYNl().eszJ2B0a();
    }
}
