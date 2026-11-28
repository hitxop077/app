package sctyryv;

import android.graphics.Typeface;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class MY3jR {
    public final Executor aXYSYCVY;
    public final W7Cnq5.RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Runnable {
        public final /* synthetic */ W7Cnq5.RFQ3AA8 njNibPNp;
        public final /* synthetic */ int vo5p9AUA;

        public AAnYcst(W7Cnq5.RFQ3AA8 rfq3aa8, int i10) {
            this.njNibPNp = rfq3aa8;
            this.vo5p9AUA = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.njNibPNp.eszJ2B0a(this.vo5p9AUA);
        }
    }

    /* JADX INFO: renamed from: sctyryv.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class RunnableC2241MY3jR implements Runnable {
        public final /* synthetic */ W7Cnq5.RFQ3AA8 njNibPNp;
        public final /* synthetic */ Typeface vo5p9AUA;

        public RunnableC2241MY3jR(W7Cnq5.RFQ3AA8 rfq3aa8, Typeface typeface) {
            this.njNibPNp = rfq3aa8;
            this.vo5p9AUA = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.njNibPNp.aXYSYCVY(this.vo5p9AUA);
        }
    }

    public MY3jR(W7Cnq5.RFQ3AA8 rfq3aa8, Executor executor) {
        this.eszJ2B0a = rfq3aa8;
        this.aXYSYCVY = executor;
    }

    public void aXYSYCVY(XbU7b.N1vNRFSd n1vNRFSd) {
        if (n1vNRFSd.eszJ2B0a()) {
            eLbhX59K(n1vNRFSd.eszJ2B0a);
        } else {
            eszJ2B0a(n1vNRFSd.aXYSYCVY);
        }
    }

    public final void eLbhX59K(Typeface typeface) {
        this.aXYSYCVY.execute(new RunnableC2241MY3jR(this.eszJ2B0a, typeface));
    }

    public final void eszJ2B0a(int i10) {
        this.aXYSYCVY.execute(new AAnYcst(this.eszJ2B0a, i10));
    }
}
