package Ra;

import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface RFQ3AA8 {
    static RFQ3AA8 dUI84(Ta.MY3jR mY3jR) {
        Objects.requireNonNull(mY3jR, "action is null");
        return new MY3jR(mY3jR);
    }

    static RFQ3AA8 eszJ2B0a() {
        return Ua.RFQ3AA8.INSTANCE;
    }

    static RFQ3AA8 oZ7qYn(Runnable runnable) {
        Objects.requireNonNull(runnable, "run is null");
        return new XbU7b(runnable);
    }

    static RFQ3AA8 osx7Pl0E() {
        return oZ7qYn(Va.MY3jR.aXYSYCVY);
    }

    void dispose();

    boolean isDisposed();
}
