package androidx.compose.ui.tooling;

import kotlin.Unit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VVpVRy {
    public final Object aXYSYCVY = new Object();
    public Throwable eszJ2B0a;

    public final void aXYSYCVY() {
        synchronized (this.aXYSYCVY) {
            Throwable th2 = this.eszJ2B0a;
            if (th2 != null) {
                this.eszJ2B0a = null;
                throw th2;
            }
        }
    }

    public final void eszJ2B0a(Throwable th2) {
        synchronized (this.aXYSYCVY) {
            this.eszJ2B0a = th2;
            Unit unit = Unit.INSTANCE;
        }
    }
}
