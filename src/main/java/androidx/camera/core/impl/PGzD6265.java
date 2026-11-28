package androidx.camera.core.impl;

import android.hardware.camera2.CaptureResult;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface PGzD6265 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements PGzD6265 {
        public static PGzD6265 q1ORKN() {
            return new MY3jR();
        }

        @Override // androidx.camera.core.impl.PGzD6265
        public JnxaAci aXYSYCVY() {
            return JnxaAci.aXYSYCVY();
        }

        @Override // androidx.camera.core.impl.PGzD6265
        public XR9Xco dUI84() {
            return XR9Xco.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.PGzD6265
        public IMpOqqn eLbhX59K() {
            return IMpOqqn.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.PGzD6265
        public long eszJ2B0a() {
            return -1L;
        }

        @Override // androidx.camera.core.impl.PGzD6265
        public H8UuVVi ivfTYNl() {
            return H8UuVVi.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.PGzD6265
        public Jg4Z0Io9 oZ7qYn() {
            return Jg4Z0Io9.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.PGzD6265
        public RkdvoZ osx7Pl0E() {
            return RkdvoZ.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.PGzD6265
        public JmXmcSi qLLw0g() {
            return JmXmcSi.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.PGzD6265
        public LksRT6 rjljd6i() {
            return LksRT6.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.PGzD6265
        public CaptureResult zPJpxWz() {
            return null;
        }
    }

    JnxaAci aXYSYCVY();

    XR9Xco dUI84();

    IMpOqqn eLbhX59K();

    long eszJ2B0a();

    H8UuVVi ivfTYNl();

    Jg4Z0Io9 oZ7qYn();

    RkdvoZ osx7Pl0E();

    JmXmcSi qLLw0g();

    LksRT6 rjljd6i();

    default void zDWsfFRp(irvr1b.GU39Hcg.AAnYcst aAnYcst) {
        aAnYcst.dUI84(eLbhX59K());
    }

    default CaptureResult zPJpxWz() {
        return null;
    }
}
