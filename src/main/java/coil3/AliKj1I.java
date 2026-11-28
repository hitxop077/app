package coil3;

import android.content.Context;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AliKj1I {
    public static final AliKj1I eszJ2B0a = new AliKj1I();
    public static final /* synthetic */ AtomicReference aXYSYCVY = new AtomicReference(null);

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        NUIvmoc eszJ2B0a(Context context);
    }

    public static final NUIvmoc eszJ2B0a(Context context) {
        AliKj1I aliKj1I = eszJ2B0a;
        Object obj = aliKj1I.aXYSYCVY().get();
        NUIvmoc nUIvmoc = obj instanceof NUIvmoc ? (NUIvmoc) obj : null;
        return nUIvmoc == null ? aliKj1I.eLbhX59K(context) : nUIvmoc;
    }

    public final /* synthetic */ AtomicReference aXYSYCVY() {
        return aXYSYCVY;
    }

    public final NUIvmoc eLbhX59K(Context context) {
        NUIvmoc nUIvmoc;
        AtomicReference atomicReferenceAXYSYCVY = aXYSYCVY();
        NUIvmoc nUIvmocEszJ2B0a = null;
        while (true) {
            Object obj = atomicReferenceAXYSYCVY.get();
            if (obj instanceof NUIvmoc) {
                nUIvmoc = nUIvmocEszJ2B0a;
                nUIvmocEszJ2B0a = (NUIvmoc) obj;
            } else {
                if (nUIvmocEszJ2B0a == null) {
                    MY3jR mY3jR = obj instanceof MY3jR ? (MY3jR) obj : null;
                    if (mY3jR == null || (nUIvmocEszJ2B0a = mY3jR.eszJ2B0a(context)) == null) {
                        MY3jR mY3jREszJ2B0a = ZKBAd.eszJ2B0a(context);
                        nUIvmocEszJ2B0a = mY3jREszJ2B0a != null ? mY3jREszJ2B0a.eszJ2B0a(context) : GMtmhHQ.eszJ2B0a.eszJ2B0a(context);
                    }
                }
                nUIvmoc = nUIvmocEszJ2B0a;
            }
            if (androidx.camera.view.H8UuVVi.eszJ2B0a(atomicReferenceAXYSYCVY, obj, nUIvmocEszJ2B0a)) {
                Intrinsics.checkNotNull(nUIvmocEszJ2B0a, "null cannot be cast to non-null type coil3.ImageLoader");
                return nUIvmocEszJ2B0a;
            }
            nUIvmocEszJ2B0a = nUIvmoc;
        }
    }
}
