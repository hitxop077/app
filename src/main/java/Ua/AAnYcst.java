package Ua;

import androidx.camera.view.H8UuVVi;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public enum AAnYcst implements Ra.RFQ3AA8 {
    DISPOSED;

    public static boolean dispose(AtomicReference<Ra.RFQ3AA8> atomicReference) {
        Ra.RFQ3AA8 andSet;
        Ra.RFQ3AA8 rfq3aa8 = atomicReference.get();
        AAnYcst aAnYcst = DISPOSED;
        if (rfq3aa8 == aAnYcst || (andSet = atomicReference.getAndSet(aAnYcst)) == aAnYcst) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.dispose();
        return true;
    }

    public static boolean isDisposed(Ra.RFQ3AA8 rfq3aa8) {
        return rfq3aa8 == DISPOSED;
    }

    public static boolean replace(AtomicReference<Ra.RFQ3AA8> atomicReference, Ra.RFQ3AA8 rfq3aa8) {
        Ra.RFQ3AA8 rfq3aa9;
        do {
            rfq3aa9 = atomicReference.get();
            if (rfq3aa9 == DISPOSED) {
                if (rfq3aa8 == null) {
                    return false;
                }
                rfq3aa8.dispose();
                return false;
            }
        } while (!H8UuVVi.eszJ2B0a(atomicReference, rfq3aa9, rfq3aa8));
        return true;
    }

    public static void reportDisposableSet() {
        Za.MY3jR.mTWLV(new Sa.N1vNRFSd("Disposable already set!"));
    }

    public static boolean set(AtomicReference<Ra.RFQ3AA8> atomicReference, Ra.RFQ3AA8 rfq3aa8) {
        Ra.RFQ3AA8 rfq3aa9;
        do {
            rfq3aa9 = atomicReference.get();
            if (rfq3aa9 == DISPOSED) {
                if (rfq3aa8 == null) {
                    return false;
                }
                rfq3aa8.dispose();
                return false;
            }
        } while (!H8UuVVi.eszJ2B0a(atomicReference, rfq3aa9, rfq3aa8));
        if (rfq3aa9 == null) {
            return true;
        }
        rfq3aa9.dispose();
        return true;
    }

    public static boolean setOnce(AtomicReference<Ra.RFQ3AA8> atomicReference, Ra.RFQ3AA8 rfq3aa8) {
        Objects.requireNonNull(rfq3aa8, "d is null");
        if (H8UuVVi.eszJ2B0a(atomicReference, null, rfq3aa8)) {
            return true;
        }
        rfq3aa8.dispose();
        if (atomicReference.get() == DISPOSED) {
            return false;
        }
        reportDisposableSet();
        return false;
    }

    public static boolean trySet(AtomicReference<Ra.RFQ3AA8> atomicReference, Ra.RFQ3AA8 rfq3aa8) {
        if (H8UuVVi.eszJ2B0a(atomicReference, null, rfq3aa8)) {
            return true;
        }
        if (atomicReference.get() != DISPOSED) {
            return false;
        }
        rfq3aa8.dispose();
        return false;
    }

    public static boolean validate(Ra.RFQ3AA8 rfq3aa8, Ra.RFQ3AA8 rfq3aa9) {
        if (rfq3aa9 == null) {
            Za.MY3jR.mTWLV(new NullPointerException("next is null"));
            return false;
        }
        if (rfq3aa8 == null) {
            return true;
        }
        rfq3aa9.dispose();
        reportDisposableSet();
        return false;
    }

    @Override // Ra.RFQ3AA8
    public boolean isDisposed() {
        return true;
    }

    @Override // Ra.RFQ3AA8
    public void dispose() {
    }
}
