package nhyo99;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst extends RkdvoZ {
    public final irvr1b.XbU7b aXYSYCVY;
    public final Matrix dUI84;
    public final int eLbhX59K;
    public final Object eszJ2B0a;
    public final Rect ivfTYNl;
    public final androidx.camera.core.impl.PGzD6265 oZ7qYn;
    public final int osx7Pl0E;
    public final Size zDWsfFRp;

    public AAnYcst(Object obj, irvr1b.XbU7b xbU7b, int i10, Size size, Rect rect, int i11, Matrix matrix, androidx.camera.core.impl.PGzD6265 pGzD6265) {
        if (obj == null) {
            throw new NullPointerException("Null data");
        }
        this.eszJ2B0a = obj;
        this.aXYSYCVY = xbU7b;
        this.eLbhX59K = i10;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.zDWsfFRp = size;
        if (rect == null) {
            throw new NullPointerException("Null cropRect");
        }
        this.ivfTYNl = rect;
        this.osx7Pl0E = i11;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransform");
        }
        this.dUI84 = matrix;
        if (pGzD6265 == null) {
            throw new NullPointerException("Null cameraCaptureResult");
        }
        this.oZ7qYn = pGzD6265;
    }

    @Override // nhyo99.RkdvoZ
    public Rect aXYSYCVY() {
        return this.ivfTYNl;
    }

    @Override // nhyo99.RkdvoZ
    public Matrix dUI84() {
        return this.dUI84;
    }

    @Override // nhyo99.RkdvoZ
    public Object eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        irvr1b.XbU7b xbU7b;
        if (obj == this) {
            return true;
        }
        if (obj instanceof RkdvoZ) {
            RkdvoZ rkdvoZ = (RkdvoZ) obj;
            if (this.eszJ2B0a.equals(rkdvoZ.eLbhX59K()) && ((xbU7b = this.aXYSYCVY) != null ? xbU7b.equals(rkdvoZ.zDWsfFRp()) : rkdvoZ.zDWsfFRp() == null) && this.eLbhX59K == rkdvoZ.ivfTYNl() && this.zDWsfFRp.equals(rkdvoZ.oZ7qYn()) && this.ivfTYNl.equals(rkdvoZ.aXYSYCVY()) && this.osx7Pl0E == rkdvoZ.osx7Pl0E() && this.dUI84.equals(rkdvoZ.dUI84()) && this.oZ7qYn.equals(rkdvoZ.eszJ2B0a())) {
                return true;
            }
        }
        return false;
    }

    @Override // nhyo99.RkdvoZ
    public androidx.camera.core.impl.PGzD6265 eszJ2B0a() {
        return this.oZ7qYn;
    }

    public int hashCode() {
        int iHashCode = (this.eszJ2B0a.hashCode() ^ 1000003) * 1000003;
        irvr1b.XbU7b xbU7b = this.aXYSYCVY;
        return ((((((((((((iHashCode ^ (xbU7b == null ? 0 : xbU7b.hashCode())) * 1000003) ^ this.eLbhX59K) * 1000003) ^ this.zDWsfFRp.hashCode()) * 1000003) ^ this.ivfTYNl.hashCode()) * 1000003) ^ this.osx7Pl0E) * 1000003) ^ this.dUI84.hashCode()) * 1000003) ^ this.oZ7qYn.hashCode();
    }

    @Override // nhyo99.RkdvoZ
    public int ivfTYNl() {
        return this.eLbhX59K;
    }

    @Override // nhyo99.RkdvoZ
    public Size oZ7qYn() {
        return this.zDWsfFRp;
    }

    @Override // nhyo99.RkdvoZ
    public int osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public String toString() {
        return "Packet{data=" + this.eszJ2B0a + ", exif=" + this.aXYSYCVY + ", format=" + this.eLbhX59K + ", size=" + this.zDWsfFRp + ", cropRect=" + this.ivfTYNl + ", rotationDegrees=" + this.osx7Pl0E + ", sensorToBufferTransform=" + this.dUI84 + ", cameraCaptureResult=" + this.oZ7qYn + "}";
    }

    @Override // nhyo99.RkdvoZ
    public irvr1b.XbU7b zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
