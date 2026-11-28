package M0;

import K0.LNd998w;
import L0.RFQ3AA8;
import f5zilcb.Lx1jI;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR implements LNd998w {
    public static final MY3jR zDWsfFRp = new C0116MY3jR().eszJ2B0a();
    public final Executor aXYSYCVY;
    public final AtomicReference eszJ2B0a = new AtomicReference();
    public final String eLbhX59K = "taser_tflite_gocrlatin_mbv2_scriptid_aksara_layout_gcn_mobile";

    /* JADX INFO: renamed from: M0.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C0116MY3jR {
        public Executor eszJ2B0a;

        public MY3jR eszJ2B0a() {
            return new MY3jR(this.eszJ2B0a, "taser_tflite_gocrlatin_mbv2_scriptid_aksara_layout_gcn_mobile");
        }
    }

    public MY3jR(Executor executor, String str) {
        this.aXYSYCVY = executor;
    }

    @Override // K0.LNd998w
    public final String aXYSYCVY() {
        return true != zDWsfFRp() ? "play-services-mlkit-text-recognition" : "text-recognition";
    }

    @Override // K0.LNd998w
    public final String dUI84() {
        return "optional-module-text-latin";
    }

    @Override // K0.LNd998w
    public final String eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof MY3jR) {
            return Lx1jI.eszJ2B0a(this.aXYSYCVY, ((MY3jR) obj).aXYSYCVY);
        }
        return false;
    }

    @Override // K0.LNd998w
    public final Executor eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.aXYSYCVY);
    }

    @Override // K0.LNd998w
    public final String ivfTYNl() {
        return "en";
    }

    @Override // K0.LNd998w
    public final int oZ7qYn() {
        return zDWsfFRp() ? 24317 : 24306;
    }

    @Override // K0.LNd998w
    public final int osx7Pl0E() {
        return 1;
    }

    @Override // K0.LNd998w
    public final String rjljd6i() {
        return true != zDWsfFRp() ? "com.google.android.gms.vision.ocr" : "com.google.mlkit.dynamite.text.latin";
    }

    @Override // K0.LNd998w
    public final boolean zDWsfFRp() {
        return RFQ3AA8.eszJ2B0a(this.eszJ2B0a, "com.google.mlkit.dynamite.text.latin");
    }
}
