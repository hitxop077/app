package qphrm;

import android.graphics.Typeface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR extends XbU7b {
    public final InterfaceC2210MY3jR aXYSYCVY;
    public boolean eLbhX59K;
    public final Typeface eszJ2B0a;

    /* JADX INFO: renamed from: qphrm.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC2210MY3jR {
        void eszJ2B0a(Typeface typeface);
    }

    public MY3jR(InterfaceC2210MY3jR interfaceC2210MY3jR, Typeface typeface) {
        this.eszJ2B0a = typeface;
        this.aXYSYCVY = interfaceC2210MY3jR;
    }

    @Override // qphrm.XbU7b
    public void aXYSYCVY(Typeface typeface, boolean z10) {
        zDWsfFRp(typeface);
    }

    public void eLbhX59K() {
        this.eLbhX59K = true;
    }

    @Override // qphrm.XbU7b
    public void eszJ2B0a(int i10) {
        zDWsfFRp(this.eszJ2B0a);
    }

    public final void zDWsfFRp(Typeface typeface) {
        if (this.eLbhX59K) {
            return;
        }
        this.aXYSYCVY.eszJ2B0a(typeface);
    }
}
