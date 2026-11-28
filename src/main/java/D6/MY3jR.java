package D6;

import G6.XR9Xco;
import M6.LNd998w;
import android.net.Uri;
import androidx.camera.view.PreviewView;
import androidx.lifecycle.RkdvoZ;
import com.paytm.scannerx.camera.RFQ3AA8;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface MY3jR {
    public static final C0028MY3jR eszJ2B0a = C0028MY3jR.eszJ2B0a;

    /* JADX INFO: renamed from: D6.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0028MY3jR {
        public static volatile H6.MY3jR aXYSYCVY;
        public static final /* synthetic */ C0028MY3jR eszJ2B0a = new C0028MY3jR();

        public final void aXYSYCVY(XR9Xco component) {
            Intrinsics.checkNotNullParameter(component, "component");
            if (aXYSYCVY != null) {
                return;
            }
            synchronized (this) {
                if (aXYSYCVY != null) {
                    return;
                }
                aXYSYCVY = new H6.MY3jR(component);
                Unit unit = Unit.INSTANCE;
            }
        }

        public final MY3jR eszJ2B0a() {
            H6.MY3jR mY3jR = aXYSYCVY;
            if (mY3jR != null) {
                return mY3jR;
            }
            throw new IllegalStateException("PaytmScanner is not initialized yet. Did you forget to call `init()`?");
        }
    }

    Object aXYSYCVY(Uri uri, LNd998w.RFQ3AA8 rfq3aa8, Continuation continuation);

    void dUI84(RkdvoZ rkdvoZ, PreviewView previewView);

    void eLbhX59K();

    RFQ3AA8 eszJ2B0a();

    void ivfTYNl(AAnYcst aAnYcst);

    void osx7Pl0E(int i10, int i11);

    AAnYcst zDWsfFRp();
}
