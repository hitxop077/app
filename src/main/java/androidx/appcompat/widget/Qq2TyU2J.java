package androidx.appcompat.widget;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Qq2TyU2J {
    public int eszJ2B0a = 0;
    public int aXYSYCVY = 0;
    public int eLbhX59K = Integer.MIN_VALUE;
    public int zDWsfFRp = Integer.MIN_VALUE;
    public int ivfTYNl = 0;
    public int osx7Pl0E = 0;
    public boolean dUI84 = false;
    public boolean oZ7qYn = false;

    public int aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public void dUI84(int i10, int i11) {
        this.eLbhX59K = i10;
        this.zDWsfFRp = i11;
        this.oZ7qYn = true;
        if (this.dUI84) {
            if (i11 != Integer.MIN_VALUE) {
                this.eszJ2B0a = i11;
            }
            if (i10 != Integer.MIN_VALUE) {
                this.aXYSYCVY = i10;
                return;
            }
            return;
        }
        if (i10 != Integer.MIN_VALUE) {
            this.eszJ2B0a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.aXYSYCVY = i11;
        }
    }

    public int eLbhX59K() {
        return this.aXYSYCVY;
    }

    public int eszJ2B0a() {
        return this.dUI84 ? this.eszJ2B0a : this.aXYSYCVY;
    }

    public void ivfTYNl(int i10, int i11) {
        this.oZ7qYn = false;
        if (i10 != Integer.MIN_VALUE) {
            this.ivfTYNl = i10;
            this.eszJ2B0a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.osx7Pl0E = i11;
            this.aXYSYCVY = i11;
        }
    }

    public void osx7Pl0E(boolean z10) {
        if (z10 == this.dUI84) {
            return;
        }
        this.dUI84 = z10;
        if (!this.oZ7qYn) {
            this.eszJ2B0a = this.ivfTYNl;
            this.aXYSYCVY = this.osx7Pl0E;
            return;
        }
        if (z10) {
            int i10 = this.zDWsfFRp;
            if (i10 == Integer.MIN_VALUE) {
                i10 = this.ivfTYNl;
            }
            this.eszJ2B0a = i10;
            int i11 = this.eLbhX59K;
            if (i11 == Integer.MIN_VALUE) {
                i11 = this.osx7Pl0E;
            }
            this.aXYSYCVY = i11;
            return;
        }
        int i12 = this.eLbhX59K;
        if (i12 == Integer.MIN_VALUE) {
            i12 = this.ivfTYNl;
        }
        this.eszJ2B0a = i12;
        int i13 = this.zDWsfFRp;
        if (i13 == Integer.MIN_VALUE) {
            i13 = this.osx7Pl0E;
        }
        this.aXYSYCVY = i13;
    }

    public int zDWsfFRp() {
        return this.dUI84 ? this.aXYSYCVY : this.eszJ2B0a;
    }
}
