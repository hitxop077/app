package p269io.reactivex.rxjava3.internal.util;

import androidx.camera.view.H8UuVVi;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class N1vNRFSd {
    public static final Throwable eszJ2B0a = new MY3jR();

    public static NullPointerException aXYSYCVY(String str) {
        return new NullPointerException(zDWsfFRp(str));
    }

    public static Object eLbhX59K(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw aXYSYCVY(str);
    }

    public static boolean eszJ2B0a(AtomicReference atomicReference, Throwable th2) {
        Throwable th3;
        do {
            th3 = (Throwable) atomicReference.get();
            if (th3 == eszJ2B0a) {
                return false;
            }
        } while (!H8UuVVi.eszJ2B0a(atomicReference, th3, th3 == null ? th2 : new Sa.MY3jR(th3, th2)));
        return true;
    }

    public static Throwable ivfTYNl(AtomicReference atomicReference) {
        Throwable th2 = (Throwable) atomicReference.get();
        Throwable th3 = eszJ2B0a;
        return th2 != th3 ? (Throwable) atomicReference.getAndSet(th3) : th2;
    }

    public static RuntimeException osx7Pl0E(Throwable th2) {
        if (th2 instanceof Error) {
            throw ((Error) th2);
        }
        return th2 instanceof RuntimeException ? (RuntimeException) th2 : new RuntimeException(th2);
    }

    public static String zDWsfFRp(String str) {
        return str + " Null values are generally not allowed in 3.x operators and sources.";
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Throwable {
        private static final long serialVersionUID = -4649703670690200604L;

        public MY3jR() {
            super("No further exceptions");
        }

        @Override // java.lang.Throwable
        public Throwable fillInStackTrace() {
            return this;
        }
    }
}
