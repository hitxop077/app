package net.one97.paytm.phoenix.util;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Q5YIo {
    public final boolean aXYSYCVY;
    public final boolean eszJ2B0a;

    public Q5YIo(boolean z10, boolean z11) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11;
    }

    public final boolean aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q5YIo)) {
            return false;
        }
        Q5YIo q5YIo = (Q5YIo) obj;
        return this.eszJ2B0a == q5YIo.eszJ2B0a && this.aXYSYCVY == q5YIo.aXYSYCVY;
    }

    public final boolean eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.eszJ2B0a) * 31) + Boolean.hashCode(this.aXYSYCVY);
    }

    public String toString() {
        return "SettingValues(releaseValue=" + this.eszJ2B0a + ", nonReleaseValue=" + this.aXYSYCVY + ")";
    }
}
