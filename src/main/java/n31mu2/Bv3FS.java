package n31mu2;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class Bv3FS extends Lx1jI {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public String aXYSYCVY;
        public long eLbhX59K = 1;
        public final OutputConfiguration eszJ2B0a;

        public MY3jR(OutputConfiguration outputConfiguration) {
            this.eszJ2B0a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Objects.equals(this.eszJ2B0a, mY3jR.eszJ2B0a) && this.eLbhX59K == mY3jR.eLbhX59K && Objects.equals(this.aXYSYCVY, mY3jR.aXYSYCVY);
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() ^ 31;
            int i10 = (iHashCode << 5) - iHashCode;
            String str = this.aXYSYCVY;
            int iHashCode2 = (str == null ? 0 : str.hashCode()) ^ i10;
            return Long.hashCode(this.eLbhX59K) ^ ((iHashCode2 << 5) - iHashCode2);
        }
    }

    public Bv3FS(int i10, Surface surface) {
        this(new MY3jR(new OutputConfiguration(i10, surface)));
    }

    public static Bv3FS qLLw0g(OutputConfiguration outputConfiguration) {
        return new Bv3FS(new MY3jR(outputConfiguration));
    }

    @Override // n31mu2.Lx1jI, n31mu2.JQAVH.MY3jR
    public String aXYSYCVY() {
        return ((MY3jR) this.eszJ2B0a).aXYSYCVY;
    }

    @Override // n31mu2.Lx1jI, n31mu2.JQAVH.MY3jR
    public void eLbhX59K() {
        ((OutputConfiguration) oZ7qYn()).enableSurfaceSharing();
    }

    @Override // n31mu2.U080F, n31mu2.JQAVH.MY3jR
    public void eszJ2B0a(Surface surface) {
        ((OutputConfiguration) oZ7qYn()).addSurface(surface);
    }

    @Override // n31mu2.Lx1jI, n31mu2.JQAVH.MY3jR
    public void ivfTYNl(long j10) {
        ((MY3jR) this.eszJ2B0a).eLbhX59K = j10;
    }

    @Override // n31mu2.Lx1jI, n31mu2.JQAVH.MY3jR
    public Object oZ7qYn() {
        wodoxfe.HicDZW.eszJ2B0a(this.eszJ2B0a instanceof MY3jR);
        return ((MY3jR) this.eszJ2B0a).eszJ2B0a;
    }

    @Override // n31mu2.Lx1jI, n31mu2.JQAVH.MY3jR
    public void osx7Pl0E(String str) {
        ((MY3jR) this.eszJ2B0a).aXYSYCVY = str;
    }

    @Override // n31mu2.Lx1jI, n31mu2.U080F
    public final boolean rjljd6i() {
        throw new AssertionError("isSurfaceSharingEnabled() should not be called on API >= 26");
    }

    public Bv3FS(Object obj) {
        super(obj);
    }
}
