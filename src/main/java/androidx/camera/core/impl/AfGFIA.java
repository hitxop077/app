package androidx.camera.core.impl;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface AfGFIA extends nuw20tz.VVpVRy {
    public static final AfGFIA eszJ2B0a = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface LNd998w {
        void aXYSYCVY();

        void eszJ2B0a(List list);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class MY3jR implements l0cqwz.Bv3FS {
        public MY3jR() {
        }

        @Override // l0cqwz.Bv3FS
        public kh5243.N1vNRFSd aXYSYCVY() {
            return z4yzqcs.SFMiYa.mTWLV(null);
        }

        @Override // l0cqwz.Bv3FS
        public kh5243.N1vNRFSd eszJ2B0a() {
            return z4yzqcs.SFMiYa.mTWLV(null);
        }
    }

    void aXYSYCVY(EzDLb.AAnYcst aAnYcst);

    void eszJ2B0a();

    kh5243.N1vNRFSd ivfTYNl(List list, int i10, int i11);

    void oZ7qYn(D4KLUvX d4KLUvX);

    D4KLUvX qLLw0g();

    default kh5243.N1vNRFSd uTIfLNK0(int i10, int i11) {
        return z4yzqcs.SFMiYa.mTWLV(new MY3jR());
    }

    void yxejkub();

    void zPJpxWz(int i10);

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class RFQ3AA8 extends Exception {
        private AXWzg4r mCameraCaptureFailure;

        public RFQ3AA8(AXWzg4r aXWzg4r) {
            this.mCameraCaptureFailure = aXWzg4r;
        }

        public AXWzg4r getCameraCaptureFailure() {
            return this.mCameraCaptureFailure;
        }

        public RFQ3AA8(AXWzg4r aXWzg4r, Throwable th2) {
            super(th2);
            this.mCameraCaptureFailure = aXWzg4r;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements AfGFIA {
        @Override // nuw20tz.VVpVRy
        public kh5243.N1vNRFSd bsO5Vo(boolean z10) {
            return z4yzqcs.SFMiYa.mTWLV(null);
        }

        @Override // androidx.camera.core.impl.AfGFIA
        public kh5243.N1vNRFSd ivfTYNl(List list, int i10, int i11) {
            return z4yzqcs.SFMiYa.mTWLV(Collections.EMPTY_LIST);
        }

        @Override // nuw20tz.VVpVRy
        public kh5243.N1vNRFSd osx7Pl0E(float f10) {
            return z4yzqcs.SFMiYa.mTWLV(null);
        }

        @Override // androidx.camera.core.impl.AfGFIA
        public D4KLUvX qLLw0g() {
            return null;
        }

        @Override // nuw20tz.VVpVRy
        public kh5243.N1vNRFSd rjljd6i(int i10) {
            return z4yzqcs.SFMiYa.mTWLV(0);
        }

        @Override // nuw20tz.VVpVRy
        public kh5243.N1vNRFSd uYRSwDm(nuw20tz.UjGBKKw ujGBKKw) {
            return z4yzqcs.SFMiYa.mTWLV(nuw20tz.QChIE25g.aXYSYCVY());
        }

        @Override // nuw20tz.VVpVRy
        public kh5243.N1vNRFSd zDWsfFRp(float f10) {
            return z4yzqcs.SFMiYa.mTWLV(null);
        }

        @Override // androidx.camera.core.impl.AfGFIA
        public void eszJ2B0a() {
        }

        @Override // androidx.camera.core.impl.AfGFIA
        public void yxejkub() {
        }

        @Override // androidx.camera.core.impl.AfGFIA
        public void aXYSYCVY(EzDLb.AAnYcst aAnYcst) {
        }

        @Override // androidx.camera.core.impl.AfGFIA
        public void oZ7qYn(D4KLUvX d4KLUvX) {
        }

        @Override // androidx.camera.core.impl.AfGFIA
        public void zPJpxWz(int i10) {
        }
    }

    default void dUI84() {
    }

    default void eLbhX59K() {
    }

    default void q1ORKN(nuw20tz.B7egvu.JQAVH jqavh) {
    }
}
