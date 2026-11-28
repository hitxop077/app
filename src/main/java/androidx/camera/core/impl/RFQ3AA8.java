package androidx.camera.core.impl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class RFQ3AA8 extends HUwff {
    public final AfGFIA eLbhX59K;

    public RFQ3AA8(AfGFIA afGFIA, SiyNFU siyNFU) {
        super(afGFIA);
        this.eLbhX59K = afGFIA;
    }

    @Override // androidx.camera.core.impl.HUwff, nuw20tz.VVpVRy
    public kh5243.N1vNRFSd bsO5Vo(boolean z10) {
        return !irvr1b.XR9Xco.aXYSYCVY(null, 6) ? z4yzqcs.SFMiYa.uYRSwDm(new IllegalStateException("Torch is not supported")) : this.eLbhX59K.bsO5Vo(z10);
    }

    @Override // androidx.camera.core.impl.HUwff, nuw20tz.VVpVRy
    public kh5243.N1vNRFSd osx7Pl0E(float f10) {
        return !irvr1b.XR9Xco.aXYSYCVY(null, 0) ? z4yzqcs.SFMiYa.uYRSwDm(new IllegalStateException("Zoom is not supported")) : this.eLbhX59K.osx7Pl0E(f10);
    }

    @Override // androidx.camera.core.impl.HUwff, nuw20tz.VVpVRy
    public kh5243.N1vNRFSd rjljd6i(int i10) {
        return !irvr1b.XR9Xco.aXYSYCVY(null, 7) ? z4yzqcs.SFMiYa.uYRSwDm(new IllegalStateException("ExposureCompensation is not supported")) : this.eLbhX59K.rjljd6i(i10);
    }

    @Override // androidx.camera.core.impl.HUwff, nuw20tz.VVpVRy
    public kh5243.N1vNRFSd uYRSwDm(nuw20tz.UjGBKKw ujGBKKw) {
        nuw20tz.UjGBKKw ujGBKKwEszJ2B0a = irvr1b.XR9Xco.eszJ2B0a(null, ujGBKKw);
        return ujGBKKwEszJ2B0a == null ? z4yzqcs.SFMiYa.uYRSwDm(new IllegalStateException("FocusMetering is not supported")) : this.eLbhX59K.uYRSwDm(ujGBKKwEszJ2B0a);
    }

    @Override // androidx.camera.core.impl.HUwff, nuw20tz.VVpVRy
    public kh5243.N1vNRFSd zDWsfFRp(float f10) {
        return !irvr1b.XR9Xco.aXYSYCVY(null, 0) ? z4yzqcs.SFMiYa.uYRSwDm(new IllegalStateException("Zoom is not supported")) : this.eLbhX59K.zDWsfFRp(f10);
    }
}
