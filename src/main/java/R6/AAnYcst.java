package R6;

import M6.LNd998w;
import X6.Jg4Z0Io9;
import android.net.Uri;
import androidx.lifecycle.RkdvoZ;
import com.paytm.scanosaur.camera.core.RFQ3AA8;
import com.paytm.scanosaur.camera.view.CameraPreviewView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface AAnYcst {
    public static final MY3jR eszJ2B0a = MY3jR.eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static volatile AAnYcst aXYSYCVY;
        public static final /* synthetic */ MY3jR eszJ2B0a = new MY3jR();

        public final void aXYSYCVY(Jg4Z0Io9 scanosaurComponent) {
            Intrinsics.checkNotNullParameter(scanosaurComponent, "scanosaurComponent");
            synchronized (this) {
                try {
                    if (aXYSYCVY == null) {
                        aXYSYCVY = new Y6.MY3jR(scanosaurComponent);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final boolean eLbhX59K() {
            return aXYSYCVY != null;
        }

        public final AAnYcst eszJ2B0a() {
            AAnYcst aAnYcst = aXYSYCVY;
            if (aAnYcst != null) {
                return aAnYcst;
            }
            throw new IllegalStateException("Scanosaur is not initialized. Init it with Scanosaur#init() first.");
        }
    }

    Object aXYSYCVY(Uri uri, LNd998w.RFQ3AA8 rfq3aa8, Continuation continuation);

    void dUI84(R6.MY3jR mY3jR);

    void eLbhX59K();

    RFQ3AA8 eszJ2B0a();

    boolean ivfTYNl();

    void oZ7qYn(boolean z10);

    void osx7Pl0E(RkdvoZ rkdvoZ, CameraPreviewView cameraPreviewView);

    R6.MY3jR zDWsfFRp();
}
