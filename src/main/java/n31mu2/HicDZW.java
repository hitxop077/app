package n31mu2;

import android.hardware.camera2.params.InputConfiguration;
import android.os.Build;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HicDZW {
    public final RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends MY3jR {
        public AAnYcst(Object obj) {
            super(obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements RFQ3AA8 {
        public final InputConfiguration eszJ2B0a;

        public MY3jR(Object obj) {
            this.eszJ2B0a = (InputConfiguration) obj;
        }

        @Override // n31mu2.HicDZW.RFQ3AA8
        public Object aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof RFQ3AA8) {
                return Objects.equals(this.eszJ2B0a, ((RFQ3AA8) obj).aXYSYCVY());
            }
            return false;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return this.eszJ2B0a.toString();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        Object aXYSYCVY();
    }

    public HicDZW(RFQ3AA8 rfq3aa8) {
        this.eszJ2B0a = rfq3aa8;
    }

    public static HicDZW aXYSYCVY(Object obj) {
        if (obj == null) {
            return null;
        }
        return Build.VERSION.SDK_INT >= 31 ? new HicDZW(new AAnYcst(obj)) : new HicDZW(new MY3jR(obj));
    }

    public boolean equals(Object obj) {
        if (obj instanceof HicDZW) {
            return this.eszJ2B0a.equals(((HicDZW) obj).eszJ2B0a);
        }
        return false;
    }

    public Object eszJ2B0a() {
        return this.eszJ2B0a.aXYSYCVY();
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public String toString() {
        return this.eszJ2B0a.toString();
    }
}
