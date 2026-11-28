package nuw20tz;

import android.view.Surface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JQAVH extends Wl27nX2.W7Cnq5 {
    public final Surface aXYSYCVY;
    public final int eszJ2B0a;

    public JQAVH(int i10, Surface surface) {
        this.eszJ2B0a = i10;
        if (surface == null) {
            throw new NullPointerException("Null surface");
        }
        this.aXYSYCVY = surface;
    }

    @Override // nuw20tz.Wl27nX2.W7Cnq5
    public Surface aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Wl27nX2.W7Cnq5) {
            Wl27nX2.W7Cnq5 w7Cnq5 = (Wl27nX2.W7Cnq5) obj;
            if (this.eszJ2B0a == w7Cnq5.eszJ2B0a() && this.aXYSYCVY.equals(w7Cnq5.aXYSYCVY())) {
                return true;
            }
        }
        return false;
    }

    @Override // nuw20tz.Wl27nX2.W7Cnq5
    public int eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return ((this.eszJ2B0a ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "Result{resultCode=" + this.eszJ2B0a + ", surface=" + this.aXYSYCVY + "}";
    }
}
