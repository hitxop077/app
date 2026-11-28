package n31mu2;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class VVpVRy extends Bv3FS {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public long aXYSYCVY = 1;
        public final OutputConfiguration eszJ2B0a;

        public MY3jR(OutputConfiguration outputConfiguration) {
            this.eszJ2B0a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Objects.equals(this.eszJ2B0a, mY3jR.eszJ2B0a) && this.aXYSYCVY == mY3jR.aXYSYCVY;
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() ^ 31;
            return Long.hashCode(this.aXYSYCVY) ^ ((iHashCode << 5) - iHashCode);
        }
    }

    public VVpVRy(int i10, Surface surface) {
        this(new MY3jR(new OutputConfiguration(i10, surface)));
    }

    public static VVpVRy q1ORKN(OutputConfiguration outputConfiguration) {
        return new VVpVRy(new MY3jR(outputConfiguration));
    }

    @Override // n31mu2.Bv3FS, n31mu2.Lx1jI, n31mu2.JQAVH.MY3jR
    public String aXYSYCVY() {
        return null;
    }

    @Override // n31mu2.Bv3FS, n31mu2.Lx1jI, n31mu2.JQAVH.MY3jR
    public void ivfTYNl(long j10) {
        ((MY3jR) this.eszJ2B0a).aXYSYCVY = j10;
    }

    @Override // n31mu2.Bv3FS, n31mu2.Lx1jI, n31mu2.JQAVH.MY3jR
    public Object oZ7qYn() {
        wodoxfe.HicDZW.eszJ2B0a(this.eszJ2B0a instanceof MY3jR);
        return ((MY3jR) this.eszJ2B0a).eszJ2B0a;
    }

    @Override // n31mu2.Bv3FS, n31mu2.Lx1jI, n31mu2.JQAVH.MY3jR
    public void osx7Pl0E(String str) {
        ((OutputConfiguration) oZ7qYn()).setPhysicalCameraId(str);
    }

    public VVpVRy(Object obj) {
        super(obj);
    }
}
