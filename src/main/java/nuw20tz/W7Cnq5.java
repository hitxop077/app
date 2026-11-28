package nuw20tz;

import android.graphics.Matrix;
import androidx.camera.core.impl.JnxaAci;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 extends VaiTyLF {
    public final long aXYSYCVY;
    public final int eLbhX59K;
    public final JnxaAci eszJ2B0a;
    public final int ivfTYNl;
    public final Matrix zDWsfFRp;

    public W7Cnq5(JnxaAci jnxaAci, long j10, int i10, Matrix matrix, int i11) {
        if (jnxaAci == null) {
            throw new NullPointerException("Null tagBundle");
        }
        this.eszJ2B0a = jnxaAci;
        this.aXYSYCVY = j10;
        this.eLbhX59K = i10;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransformMatrix");
        }
        this.zDWsfFRp = matrix;
        this.ivfTYNl = i11;
    }

    @Override // nuw20tz.VaiTyLF, nuw20tz.Q5YIo
    public JnxaAci aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // nuw20tz.VaiTyLF
    public Matrix dUI84() {
        return this.zDWsfFRp;
    }

    @Override // nuw20tz.VaiTyLF, nuw20tz.Q5YIo
    public int eLbhX59K() {
        return this.ivfTYNl;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof VaiTyLF) {
            VaiTyLF vaiTyLF = (VaiTyLF) obj;
            if (this.eszJ2B0a.equals(vaiTyLF.aXYSYCVY()) && this.aXYSYCVY == vaiTyLF.eszJ2B0a() && this.eLbhX59K == vaiTyLF.ivfTYNl() && this.zDWsfFRp.equals(vaiTyLF.dUI84()) && this.ivfTYNl == vaiTyLF.eLbhX59K()) {
                return true;
            }
        }
        return false;
    }

    @Override // nuw20tz.VaiTyLF, nuw20tz.Q5YIo
    public long eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        int iHashCode = (this.eszJ2B0a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.aXYSYCVY;
        return ((((((iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ this.eLbhX59K) * 1000003) ^ this.zDWsfFRp.hashCode()) * 1000003) ^ this.ivfTYNl;
    }

    @Override // nuw20tz.VaiTyLF, nuw20tz.Q5YIo
    public int ivfTYNl() {
        return this.eLbhX59K;
    }

    public String toString() {
        return "ImmutableImageInfo{tagBundle=" + this.eszJ2B0a + ", timestamp=" + this.aXYSYCVY + ", rotationDegrees=" + this.eLbhX59K + ", sensorToBufferTransformMatrix=" + this.zDWsfFRp + ", flashState=" + this.ivfTYNl + "}";
    }
}
