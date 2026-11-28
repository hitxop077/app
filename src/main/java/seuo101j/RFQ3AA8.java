package seuo101j;

import android.opengl.EGLSurface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 extends W7Cnq5 {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final EGLSurface eszJ2B0a;

    public RFQ3AA8(EGLSurface eGLSurface, int i10, int i11) {
        if (eGLSurface == null) {
            throw new NullPointerException("Null eglSurface");
        }
        this.eszJ2B0a = eGLSurface;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
    }

    @Override // seuo101j.W7Cnq5
    public int aXYSYCVY() {
        return this.eLbhX59K;
    }

    @Override // seuo101j.W7Cnq5
    public int eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof W7Cnq5) {
            W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
            if (this.eszJ2B0a.equals(w7Cnq5.eszJ2B0a()) && this.aXYSYCVY == w7Cnq5.eLbhX59K() && this.eLbhX59K == w7Cnq5.aXYSYCVY()) {
                return true;
            }
        }
        return false;
    }

    @Override // seuo101j.W7Cnq5
    public EGLSurface eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return ((((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY) * 1000003) ^ this.eLbhX59K;
    }

    public String toString() {
        return "OutputSurface{eglSurface=" + this.eszJ2B0a + ", width=" + this.aXYSYCVY + ", height=" + this.eLbhX59K + "}";
    }
}
