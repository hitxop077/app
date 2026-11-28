package n31mu2;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class SFMiYa extends VVpVRy {
    public SFMiYa(int i10, Surface surface) {
        this(new OutputConfiguration(i10, surface));
    }

    public static SFMiYa uTIfLNK0(OutputConfiguration outputConfiguration) {
        return new SFMiYa(outputConfiguration);
    }

    @Override // n31mu2.VVpVRy, n31mu2.Bv3FS, n31mu2.Lx1jI, n31mu2.JQAVH.MY3jR
    public /* bridge */ /* synthetic */ String aXYSYCVY() {
        return super.aXYSYCVY();
    }

    @Override // n31mu2.U080F, n31mu2.JQAVH.MY3jR
    public void dUI84(int i10) {
        ((OutputConfiguration) oZ7qYn()).setMirrorMode(i10);
    }

    @Override // n31mu2.Bv3FS, n31mu2.Lx1jI, n31mu2.JQAVH.MY3jR
    public /* bridge */ /* synthetic */ void eLbhX59K() {
        super.eLbhX59K();
    }

    @Override // n31mu2.U080F
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // n31mu2.Bv3FS, n31mu2.U080F, n31mu2.JQAVH.MY3jR
    public /* bridge */ /* synthetic */ void eszJ2B0a(Surface surface) {
        super.eszJ2B0a(surface);
    }

    @Override // n31mu2.Lx1jI, n31mu2.U080F, n31mu2.JQAVH.MY3jR
    public /* bridge */ /* synthetic */ Surface getSurface() {
        return super.getSurface();
    }

    @Override // n31mu2.U080F
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // n31mu2.VVpVRy, n31mu2.Bv3FS, n31mu2.Lx1jI, n31mu2.JQAVH.MY3jR
    public void ivfTYNl(long j10) {
        ((OutputConfiguration) oZ7qYn()).setDynamicRangeProfile(j10);
    }

    @Override // n31mu2.VVpVRy, n31mu2.Bv3FS, n31mu2.Lx1jI, n31mu2.JQAVH.MY3jR
    public Object oZ7qYn() {
        wodoxfe.HicDZW.eszJ2B0a(this.eszJ2B0a instanceof OutputConfiguration);
        return this.eszJ2B0a;
    }

    @Override // n31mu2.VVpVRy, n31mu2.Bv3FS, n31mu2.Lx1jI, n31mu2.JQAVH.MY3jR
    public /* bridge */ /* synthetic */ void osx7Pl0E(String str) {
        super.osx7Pl0E(str);
    }

    @Override // n31mu2.U080F, n31mu2.JQAVH.MY3jR
    public void zDWsfFRp(long j10) {
        if (j10 == -1) {
            return;
        }
        ((OutputConfiguration) oZ7qYn()).setStreamUseCase(j10);
    }

    public SFMiYa(Object obj) {
        super(obj);
    }
}
