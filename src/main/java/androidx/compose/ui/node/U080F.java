package androidx.compose.ui.node;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class U080F {
    public final SFMiYa aXYSYCVY;
    public final SFMiYa eszJ2B0a;

    public U080F(boolean z10) {
        this.eszJ2B0a = new SFMiYa(z10);
        this.aXYSYCVY = new SFMiYa(z10);
    }

    public final boolean dUI84(boolean z10) {
        return (z10 ? this.eszJ2B0a : this.aXYSYCVY).zDWsfFRp();
    }

    public final void eLbhX59K(EY5bX eY5bX, boolean z10) {
        if (z10) {
            this.eszJ2B0a.eszJ2B0a(eY5bX);
            this.aXYSYCVY.eszJ2B0a(eY5bX);
        } else {
            if (this.eszJ2B0a.aXYSYCVY(eY5bX)) {
                return;
            }
            this.aXYSYCVY.eszJ2B0a(eY5bX);
        }
    }

    public final boolean ivfTYNl(EY5bX eY5bX, boolean z10) {
        boolean zAXYSYCVY = this.eszJ2B0a.aXYSYCVY(eY5bX);
        if (z10) {
            return zAXYSYCVY;
        }
        return zAXYSYCVY || this.aXYSYCVY.aXYSYCVY(eY5bX);
    }

    public final boolean oZ7qYn() {
        return !osx7Pl0E();
    }

    public final boolean osx7Pl0E() {
        return this.aXYSYCVY.zDWsfFRp() && this.eszJ2B0a.zDWsfFRp();
    }

    public final boolean rjljd6i(EY5bX eY5bX) {
        return this.aXYSYCVY.osx7Pl0E(eY5bX) || this.eszJ2B0a.osx7Pl0E(eY5bX);
    }

    public final boolean zDWsfFRp(EY5bX eY5bX) {
        return this.eszJ2B0a.aXYSYCVY(eY5bX) || this.aXYSYCVY.aXYSYCVY(eY5bX);
    }
}
