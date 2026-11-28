package p727y;

import C.W7Cnq5;
import java.io.File;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class N1vNRFSd {
    public static final AAnYcst eLbhX59K = new AAnYcst();
    public RFQ3AA8 aXYSYCVY;
    public final W7Cnq5 eszJ2B0a;

    public N1vNRFSd(W7Cnq5 w7Cnq5) {
        this.eszJ2B0a = w7Cnq5;
        this.aXYSYCVY = eLbhX59K;
    }

    public byte[] aXYSYCVY() {
        return this.aXYSYCVY.eszJ2B0a();
    }

    public void dUI84(long j10, String str) {
        this.aXYSYCVY.eLbhX59K(j10, str);
    }

    public String eLbhX59K() {
        return this.aXYSYCVY.ivfTYNl();
    }

    public void eszJ2B0a() {
        this.aXYSYCVY.aXYSYCVY();
    }

    public final void ivfTYNl(String str) {
        this.aXYSYCVY.zDWsfFRp();
        this.aXYSYCVY = eLbhX59K;
        if (str == null) {
            return;
        }
        osx7Pl0E(zDWsfFRp(str), 65536);
    }

    public void osx7Pl0E(File file, int i10) {
        this.aXYSYCVY = new GU39Hcg(file, i10);
    }

    public final File zDWsfFRp(String str) {
        return this.eszJ2B0a.rJCQt16(str, "userlog");
    }

    public N1vNRFSd(W7Cnq5 w7Cnq5, String str) {
        this(w7Cnq5);
        ivfTYNl(str);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RFQ3AA8 {
        public AAnYcst() {
        }

        @Override // p727y.RFQ3AA8
        public byte[] eszJ2B0a() {
            return null;
        }

        @Override // p727y.RFQ3AA8
        public String ivfTYNl() {
            return null;
        }

        @Override // p727y.RFQ3AA8
        public void aXYSYCVY() {
        }

        @Override // p727y.RFQ3AA8
        public void zDWsfFRp() {
        }

        @Override // p727y.RFQ3AA8
        public void eLbhX59K(long j10, String str) {
        }
    }
}
