package androidx.camera.core.impl;

import java.util.Collection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface QChIE25g extends nuw20tz.Bv3FS, nuw20tz.Sk4GIh.RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        RELEASED(false),
        RELEASING(true),
        CLOSED(false),
        PENDING_OPEN(false),
        CLOSING(true),
        OPENING(true),
        OPEN(true),
        CONFIGURED(true);

        private final boolean mHoldsCameraSlot;

        MY3jR(boolean z10) {
            this.mHoldsCameraSlot = z10;
        }

        public boolean holdsCameraSlot() {
            return this.mHoldsCameraSlot;
        }
    }

    @Override // nuw20tz.Bv3FS
    default nuw20tz.AXWzg4r aXYSYCVY() {
        return osx7Pl0E();
    }

    default boolean dUI84() {
        return aXYSYCVY().eszJ2B0a() == 0;
    }

    Sk4GIh eLbhX59K();

    @Override // nuw20tz.Bv3FS
    default nuw20tz.VVpVRy eszJ2B0a() {
        return qLLw0g();
    }

    default boolean jAM6dcNA() {
        return true;
    }

    UjGBKKw osx7Pl0E();

    default GMtmhHQ q1ORKN() {
        return Qq2TyU2J.eszJ2B0a();
    }

    AfGFIA qLLw0g();

    kh5243.N1vNRFSd release();

    void uYRSwDm(Collection collection);

    void yxejkub(Collection collection);

    default void rjljd6i() {
    }

    default void oZ7qYn(GMtmhHQ gMtmhHQ) {
    }

    default void uTIfLNK0(boolean z10) {
    }

    default void zPJpxWz(boolean z10) {
    }
}
