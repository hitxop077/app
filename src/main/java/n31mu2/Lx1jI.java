package n31mu2;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class Lx1jI extends U080F {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public String aXYSYCVY;
        public boolean eLbhX59K;
        public final OutputConfiguration eszJ2B0a;
        public long zDWsfFRp = 1;

        public MY3jR(OutputConfiguration outputConfiguration) {
            this.eszJ2B0a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Objects.equals(this.eszJ2B0a, mY3jR.eszJ2B0a) && this.eLbhX59K == mY3jR.eLbhX59K && this.zDWsfFRp == mY3jR.zDWsfFRp && Objects.equals(this.aXYSYCVY, mY3jR.aXYSYCVY);
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() ^ 31;
            int i10 = (this.eLbhX59K ? 1 : 0) ^ ((iHashCode << 5) - iHashCode);
            int i11 = (i10 << 5) - i10;
            String str = this.aXYSYCVY;
            int iHashCode2 = (str == null ? 0 : str.hashCode()) ^ i11;
            return Long.hashCode(this.zDWsfFRp) ^ ((iHashCode2 << 5) - iHashCode2);
        }
    }

    public Lx1jI(int i10, Surface surface) {
        this(new MY3jR(new OutputConfiguration(i10, surface)));
    }

    public static Lx1jI zPJpxWz(OutputConfiguration outputConfiguration) {
        return new Lx1jI(new MY3jR(outputConfiguration));
    }

    @Override // n31mu2.JQAVH.MY3jR
    public String aXYSYCVY() {
        return ((MY3jR) this.eszJ2B0a).aXYSYCVY;
    }

    @Override // n31mu2.JQAVH.MY3jR
    public void eLbhX59K() {
        ((MY3jR) this.eszJ2B0a).eLbhX59K = true;
    }

    @Override // n31mu2.U080F, n31mu2.JQAVH.MY3jR
    public Surface getSurface() {
        return ((OutputConfiguration) oZ7qYn()).getSurface();
    }

    @Override // n31mu2.JQAVH.MY3jR
    public void ivfTYNl(long j10) {
        ((MY3jR) this.eszJ2B0a).zDWsfFRp = j10;
    }

    @Override // n31mu2.JQAVH.MY3jR
    public Object oZ7qYn() {
        wodoxfe.HicDZW.eszJ2B0a(this.eszJ2B0a instanceof MY3jR);
        return ((MY3jR) this.eszJ2B0a).eszJ2B0a;
    }

    @Override // n31mu2.JQAVH.MY3jR
    public void osx7Pl0E(String str) {
        ((MY3jR) this.eszJ2B0a).aXYSYCVY = str;
    }

    @Override // n31mu2.U080F
    public boolean rjljd6i() {
        return ((MY3jR) this.eszJ2B0a).eLbhX59K;
    }

    public Lx1jI(Object obj) {
        super(obj);
    }
}
