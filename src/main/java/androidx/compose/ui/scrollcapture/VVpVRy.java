package androidx.compose.ui.scrollcapture;

import androidx.compose.ui.layout.Jg4Z0Io9;
import fxz8mb.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VVpVRy {
    public final int aXYSYCVY;
    public final VI3TfJlk eLbhX59K;
    public final androidx.compose.ui.semantics.SFMiYa eszJ2B0a;
    public final Jg4Z0Io9 zDWsfFRp;

    public VVpVRy(androidx.compose.ui.semantics.SFMiYa sFMiYa, int i10, VI3TfJlk vI3TfJlk, Jg4Z0Io9 jg4Z0Io9) {
        this.eszJ2B0a = sFMiYa;
        this.aXYSYCVY = i10;
        this.eLbhX59K = vI3TfJlk;
        this.zDWsfFRp = jg4Z0Io9;
    }

    public final int aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final androidx.compose.ui.semantics.SFMiYa eLbhX59K() {
        return this.eszJ2B0a;
    }

    public final Jg4Z0Io9 eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "ScrollCaptureCandidate(node=" + this.eszJ2B0a + ", depth=" + this.aXYSYCVY + ", viewportBoundsInWindow=" + this.eLbhX59K + ", coordinates=" + this.zDWsfFRp + ')';
    }

    public final VI3TfJlk zDWsfFRp() {
        return this.eLbhX59K;
    }
}
