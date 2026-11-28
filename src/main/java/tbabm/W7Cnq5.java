package tbabm;

import android.view.Surface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class W7Cnq5 extends caylqlz.VVpVRy {
    public final boolean isSurfaceValid;
    public final int surfaceIdentityHashCode;

    public W7Cnq5(Throwable th2, caylqlz.SFMiYa sFMiYa, Surface surface) {
        super(th2, sFMiYa);
        this.surfaceIdentityHashCode = System.identityHashCode(surface);
        this.isSurfaceValid = surface == null || surface.isValid();
    }
}
