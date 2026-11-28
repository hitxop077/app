package Ya;

import Sa.N1vNRFSd;
import androidx.camera.view.H8UuVVi;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ju.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public enum AAnYcst implements RFQ3AA8 {
    CANCELLED;

    public static void deferredRequest(AtomicReference<RFQ3AA8> atomicReference, AtomicLong atomicLong, long j10) {
        RFQ3AA8 rfq3aa8 = atomicReference.get();
        if (rfq3aa8 != null) {
            rfq3aa8.request(j10);
            return;
        }
        if (validate(j10)) {
            p269io.reactivex.rxjava3.internal.util.RFQ3AA8.eszJ2B0a(atomicLong, j10);
            RFQ3AA8 rfq3aa9 = atomicReference.get();
            if (rfq3aa9 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    rfq3aa9.request(andSet);
                }
            }
        }
    }

    public static boolean deferredSetOnce(AtomicReference<RFQ3AA8> atomicReference, AtomicLong atomicLong, RFQ3AA8 rfq3aa8) {
        if (!setOnce(atomicReference, rfq3aa8)) {
            return false;
        }
        long andSet = atomicLong.getAndSet(0L);
        if (andSet == 0) {
            return true;
        }
        rfq3aa8.request(andSet);
        return true;
    }

    public static boolean replace(AtomicReference<RFQ3AA8> atomicReference, RFQ3AA8 rfq3aa8) {
        RFQ3AA8 rfq3aa9;
        do {
            rfq3aa9 = atomicReference.get();
            if (rfq3aa9 == CANCELLED) {
                if (rfq3aa8 == null) {
                    return false;
                }
                rfq3aa8.cancel();
                return false;
            }
        } while (!H8UuVVi.eszJ2B0a(atomicReference, rfq3aa9, rfq3aa8));
        return true;
    }

    public static void reportMoreProduced(long j10) {
        Za.MY3jR.mTWLV(new N1vNRFSd("More produced than requested: " + j10));
    }

    public static void reportSubscriptionSet() {
        Za.MY3jR.mTWLV(new N1vNRFSd("Subscription already set!"));
    }

    public static boolean set(AtomicReference<RFQ3AA8> atomicReference, RFQ3AA8 rfq3aa8) {
        RFQ3AA8 rfq3aa9;
        do {
            rfq3aa9 = atomicReference.get();
            if (rfq3aa9 == CANCELLED) {
                if (rfq3aa8 == null) {
                    return false;
                }
                rfq3aa8.cancel();
                return false;
            }
        } while (!H8UuVVi.eszJ2B0a(atomicReference, rfq3aa9, rfq3aa8));
        if (rfq3aa9 == null) {
            return true;
        }
        rfq3aa9.cancel();
        return true;
    }

    public static boolean setOnce(AtomicReference<RFQ3AA8> atomicReference, RFQ3AA8 rfq3aa8) {
        Objects.requireNonNull(rfq3aa8, "s is null");
        if (H8UuVVi.eszJ2B0a(atomicReference, null, rfq3aa8)) {
            return true;
        }
        rfq3aa8.cancel();
        if (atomicReference.get() == CANCELLED) {
            return false;
        }
        reportSubscriptionSet();
        return false;
    }

    public static boolean validate(RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9) {
        if (rfq3aa9 == null) {
            Za.MY3jR.mTWLV(new NullPointerException("next is null"));
            return false;
        }
        if (rfq3aa8 == null) {
            return true;
        }
        rfq3aa9.cancel();
        reportSubscriptionSet();
        return false;
    }

    public static boolean cancel(AtomicReference<RFQ3AA8> atomicReference) {
        RFQ3AA8 andSet;
        RFQ3AA8 rfq3aa8 = atomicReference.get();
        AAnYcst aAnYcst = CANCELLED;
        if (rfq3aa8 == aAnYcst || (andSet = atomicReference.getAndSet(aAnYcst)) == aAnYcst) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.cancel();
        return true;
    }

    public static boolean validate(long j10) {
        if (j10 > 0) {
            return true;
        }
        Za.MY3jR.mTWLV(new IllegalArgumentException("n > 0 required but it was " + j10));
        return false;
    }

    public static boolean setOnce(AtomicReference<RFQ3AA8> atomicReference, RFQ3AA8 rfq3aa8, long j10) {
        if (!setOnce(atomicReference, rfq3aa8)) {
            return false;
        }
        rfq3aa8.request(j10);
        return true;
    }

    @Override // ju.RFQ3AA8
    public void cancel() {
    }

    @Override // ju.RFQ3AA8
    public void request(long j10) {
    }
}
