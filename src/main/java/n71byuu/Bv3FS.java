package n71byuu;

import androidx.camera.core.impl.H8UuVVi;
import androidx.camera.core.impl.IMpOqqn;
import androidx.camera.core.impl.Jg4Z0Io9;
import androidx.camera.core.impl.JmXmcSi;
import androidx.camera.core.impl.JnxaAci;
import androidx.camera.core.impl.LksRT6;
import androidx.camera.core.impl.PGzD6265;
import androidx.camera.core.impl.RkdvoZ;
import androidx.camera.core.impl.XR9Xco;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class Bv3FS implements PGzD6265 {
    public final JnxaAci aXYSYCVY;
    public final long eLbhX59K;
    public final PGzD6265 eszJ2B0a;

    public Bv3FS(JnxaAci jnxaAci, PGzD6265 pGzD6265) {
        this(pGzD6265, jnxaAci, -1L);
    }

    @Override // androidx.camera.core.impl.PGzD6265
    public JnxaAci aXYSYCVY() {
        return this.aXYSYCVY;
    }

    @Override // androidx.camera.core.impl.PGzD6265
    public XR9Xco dUI84() {
        PGzD6265 pGzD6265 = this.eszJ2B0a;
        return pGzD6265 != null ? pGzD6265.dUI84() : XR9Xco.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.PGzD6265
    public IMpOqqn eLbhX59K() {
        PGzD6265 pGzD6265 = this.eszJ2B0a;
        return pGzD6265 != null ? pGzD6265.eLbhX59K() : IMpOqqn.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.PGzD6265
    public long eszJ2B0a() {
        PGzD6265 pGzD6265 = this.eszJ2B0a;
        if (pGzD6265 != null) {
            return pGzD6265.eszJ2B0a();
        }
        long j10 = this.eLbhX59K;
        if (j10 != -1) {
            return j10;
        }
        throw new IllegalStateException("No timestamp is available.");
    }

    @Override // androidx.camera.core.impl.PGzD6265
    public H8UuVVi ivfTYNl() {
        PGzD6265 pGzD6265 = this.eszJ2B0a;
        return pGzD6265 != null ? pGzD6265.ivfTYNl() : H8UuVVi.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.PGzD6265
    public Jg4Z0Io9 oZ7qYn() {
        PGzD6265 pGzD6265 = this.eszJ2B0a;
        return pGzD6265 != null ? pGzD6265.oZ7qYn() : Jg4Z0Io9.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.PGzD6265
    public RkdvoZ osx7Pl0E() {
        PGzD6265 pGzD6265 = this.eszJ2B0a;
        return pGzD6265 != null ? pGzD6265.osx7Pl0E() : RkdvoZ.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.PGzD6265
    public JmXmcSi qLLw0g() {
        PGzD6265 pGzD6265 = this.eszJ2B0a;
        return pGzD6265 != null ? pGzD6265.qLLw0g() : JmXmcSi.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.PGzD6265
    public LksRT6 rjljd6i() {
        PGzD6265 pGzD6265 = this.eszJ2B0a;
        return pGzD6265 != null ? pGzD6265.rjljd6i() : LksRT6.UNKNOWN;
    }

    public Bv3FS(JnxaAci jnxaAci, long j10) {
        this(null, jnxaAci, j10);
    }

    public Bv3FS(PGzD6265 pGzD6265, JnxaAci jnxaAci, long j10) {
        this.eszJ2B0a = pGzD6265;
        this.aXYSYCVY = jnxaAci;
        this.eLbhX59K = j10;
    }
}
