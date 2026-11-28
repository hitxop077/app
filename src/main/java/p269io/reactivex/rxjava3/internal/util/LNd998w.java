package p269io.reactivex.rxjava3.internal.util;

import Ra.RFQ3AA8;
import Sa.N1vNRFSd;
import Ua.AAnYcst;
import Za.MY3jR;
import androidx.camera.view.H8UuVVi;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class LNd998w {
    public static void aXYSYCVY(Class cls) {
        MY3jR.mTWLV(new N1vNRFSd(eszJ2B0a(cls.getName())));
    }

    public static boolean eLbhX59K(AtomicReference atomicReference, RFQ3AA8 rfq3aa8, Class cls) {
        Objects.requireNonNull(rfq3aa8, "next is null");
        if (H8UuVVi.eszJ2B0a(atomicReference, null, rfq3aa8)) {
            return true;
        }
        rfq3aa8.dispose();
        if (atomicReference.get() == AAnYcst.DISPOSED) {
            return false;
        }
        aXYSYCVY(cls);
        return false;
    }

    public static String eszJ2B0a(String str) {
        return "It is not allowed to subscribe with a(n) " + str + " multiple times. Please create a fresh instance of " + str + " and subscribe that to the target source instead.";
    }
}
