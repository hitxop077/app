package nuw20tz;

import android.graphics.Matrix;
import android.graphics.Rect;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Lx1jI extends Wl27nX2.GU39Hcg {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final Rect eszJ2B0a;
    public final Matrix ivfTYNl;
    public final boolean osx7Pl0E;
    public final boolean zDWsfFRp;

    public Lx1jI(Rect rect, int i10, int i11, boolean z10, Matrix matrix, boolean z11) {
        if (rect == null) {
            throw new NullPointerException("Null getCropRect");
        }
        this.eszJ2B0a = rect;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = z10;
        if (matrix == null) {
            throw new NullPointerException("Null getSensorToBufferTransform");
        }
        this.ivfTYNl = matrix;
        this.osx7Pl0E = z11;
    }

    @Override // nuw20tz.Wl27nX2.GU39Hcg
    public int aXYSYCVY() {
        return this.aXYSYCVY;
    }

    @Override // nuw20tz.Wl27nX2.GU39Hcg
    public Matrix eLbhX59K() {
        return this.ivfTYNl;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Wl27nX2.GU39Hcg) {
            Wl27nX2.GU39Hcg gU39Hcg = (Wl27nX2.GU39Hcg) obj;
            if (this.eszJ2B0a.equals(gU39Hcg.eszJ2B0a()) && this.aXYSYCVY == gU39Hcg.aXYSYCVY() && this.eLbhX59K == gU39Hcg.zDWsfFRp() && this.zDWsfFRp == gU39Hcg.ivfTYNl() && this.ivfTYNl.equals(gU39Hcg.eLbhX59K()) && this.osx7Pl0E == gU39Hcg.osx7Pl0E()) {
                return true;
            }
        }
        return false;
    }

    @Override // nuw20tz.Wl27nX2.GU39Hcg
    public Rect eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return ((((((((((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY) * 1000003) ^ this.eLbhX59K) * 1000003) ^ (this.zDWsfFRp ? 1231 : 1237)) * 1000003) ^ this.ivfTYNl.hashCode()) * 1000003) ^ (this.osx7Pl0E ? 1231 : 1237);
    }

    @Override // nuw20tz.Wl27nX2.GU39Hcg
    public boolean ivfTYNl() {
        return this.zDWsfFRp;
    }

    @Override // nuw20tz.Wl27nX2.GU39Hcg
    public boolean osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public String toString() {
        return "TransformationInfo{getCropRect=" + this.eszJ2B0a + ", getRotationDegrees=" + this.aXYSYCVY + ", getTargetRotation=" + this.eLbhX59K + ", hasCameraTransform=" + this.zDWsfFRp + ", getSensorToBufferTransform=" + this.ivfTYNl + ", isMirroring=" + this.osx7Pl0E + "}";
    }

    @Override // nuw20tz.Wl27nX2.GU39Hcg
    public int zDWsfFRp() {
        return this.eLbhX59K;
    }
}
