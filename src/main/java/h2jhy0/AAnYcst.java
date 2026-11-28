package h2jhy0;

import android.os.CancellationSignal;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AAnYcst {
    public CancellationSignal aXYSYCVY;
    public p4g65ppv.N1vNRFSd eLbhX59K;
    public final RFQ3AA8 eszJ2B0a = new MY3jR();

    /* JADX INFO: renamed from: h2jhy0.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C1390AAnYcst {
        public static CancellationSignal aXYSYCVY() {
            return new CancellationSignal();
        }

        public static void eszJ2B0a(CancellationSignal cancellationSignal) {
            cancellationSignal.cancel();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements RFQ3AA8 {
        public MY3jR() {
        }

        @Override // h2jhy0.AAnYcst.RFQ3AA8
        public CancellationSignal aXYSYCVY() {
            return C1390AAnYcst.aXYSYCVY();
        }

        @Override // h2jhy0.AAnYcst.RFQ3AA8
        public p4g65ppv.N1vNRFSd eszJ2B0a() {
            return new p4g65ppv.N1vNRFSd();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        CancellationSignal aXYSYCVY();

        p4g65ppv.N1vNRFSd eszJ2B0a();
    }

    public CancellationSignal aXYSYCVY() {
        if (this.aXYSYCVY == null) {
            this.aXYSYCVY = this.eszJ2B0a.aXYSYCVY();
        }
        return this.aXYSYCVY;
    }

    public p4g65ppv.N1vNRFSd eLbhX59K() {
        if (this.eLbhX59K == null) {
            this.eLbhX59K = this.eszJ2B0a.eszJ2B0a();
        }
        return this.eLbhX59K;
    }

    public void eszJ2B0a() {
        CancellationSignal cancellationSignal = this.aXYSYCVY;
        if (cancellationSignal != null) {
            try {
                C1390AAnYcst.eszJ2B0a(cancellationSignal);
            } catch (NullPointerException unused) {
            }
            this.aXYSYCVY = null;
        }
        p4g65ppv.N1vNRFSd n1vNRFSd = this.eLbhX59K;
        if (n1vNRFSd != null) {
            try {
                n1vNRFSd.eszJ2B0a();
            } catch (NullPointerException unused2) {
            }
            this.eLbhX59K = null;
        }
    }
}
